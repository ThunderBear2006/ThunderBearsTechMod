package com.thunderbear.techmod;

import dev.puzzleshq.puzzleloader.cosmic.game.GameRegistries;
import dev.puzzleshq.puzzleloader.loader.mod.entrypoint.common.ModInit;
import dev.puzzleshq.puzzleloader.loader.mod.entrypoint.common.PostModInit;
import dev.puzzleshq.puzzleloader.loader.mod.entrypoint.common.PreModInit;
import io.github.puzzle.cosmic.impl.event.EventLoadingQueue;
import net.neoforged.bus.api.SubscribeEvent;

public class Main implements ModInit, PreModInit, PostModInit {

    public Main() {
        GameRegistries.COSMIC_EVENT_BUS.register(this);
    }

    @Override
    public void onPreInit() { }

    @Override
    public void onInit() {
        Constants.LOGGER.info("Hello from {}", Main.class);
    }

    @Override
    public void onPostInit() {

    }

    @SubscribeEvent
    public void onEvent(EventLoadingQueue event) {

    }
}
