package com.elbakian.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.elbakian.game.screens.ScreenGame;
import com.elbakian.game.screens.ScreenMenu;
import com.elbakian.game.screens.ScreenRestart;
import com.elbakian.game.screens.ScreenWin;

public class MyGdxGame extends Game {

	public SpriteBatch batch;
	public OrthographicCamera camera;
	public static final int SCR_WIDTH = 1280;
	public static final int SCR_HEIGHT = 720;
	public ScreenGame screenGame;
	public ScreenMenu screenMenu;
	public ScreenRestart screenRestart;
	public ScreenWin screenWin;

	@Override
	public void create() {
		batch = new SpriteBatch();
		camera = new OrthographicCamera();
		camera.setToOrtho(false, SCR_WIDTH, SCR_HEIGHT);

		screenMenu = new ScreenMenu(this);
		screenGame = new ScreenGame(this);
		screenRestart = new ScreenRestart(this);
		screenWin = new ScreenWin(this);
		setScreen(screenMenu);
	}


	@Override
	public void dispose() {
		screenMenu.dispose();
		screenGame.dispose();
		screenRestart.dispose();
		screenWin.dispose();
		batch.dispose();
	}
}
