package com.minigame.merge.miniapp.component.nativeview.video;

import X.C1CBU;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class Events$OnVideoLogicEvent extends C1CBU {
    public final Action LIZIZ;
    public final long LIZJ;
    public Bundle LIZLLL;

    public enum Action {
        START_BY_SETUP,
        START_BY_SEEK_COMPLETE,
        START_BY_UI_CONTROLS_OR_GESTURE,
        START_BY_OPERATE_CONTEXT,
        START_BY_AD_PRE,
        START_BY_AD_POST,
        RESUME_BY_PAGE,
        PAUSE_BY_PAGE,
        PAUSE_BY_OPERATE_CONTEXT,
        PAUSE_BY_BECOMING_NOISY,
        PAUSE_BY_VISIBILITY_HIDE,
        PAUSE_BY_SEEK_COMPLETE,
        PAUSE_BY_LOSS_AUDIO_FOCUS,
        PAUSE_BY_POSTER_RENDERED,
        PAUSE_BY_RENDER_START_CALLBACK,
        PAUSE_BY_UI_CONTROLS_OR_GESTURE,
        PAUSE_BY_AD_PRE,
        PAUSE_BY_AD_POST,
        STOP_BY_OPERATE_CONTEXT,
        SEEK_BY_OPERATE_CONTEXT,
        SEEK_BY_STOP,
        SEEK_BY_UI_CONTROL_OR_GESTURE,
        SET_MUTE_BY_SETUP,
        SET_MUTE_BY_RECOVER_AFTER_PREPARE_COVER,
        SET_MUTE_BY_UI_CONTROLS,
        SET_SPEED_BY_UI_CONTROLS,
        ENTER_FULLSCREEN_BY_UI_CONTROLS,
        ENTER_FULLSCREEN_BY_OPERATE_CONTEXT,
        EXIT_FULLSCREEN_BY_UI_CONTROLS,
        EXIT_FULLSCREEN_BY_BACK_BUTTON,
        EXIT_FULLSCREEN_BY_OPERATE_CONTEXT,
        EXIT_FULLSCREEN_BY_DESTROY
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Events$OnVideoLogicEvent(Action action) {
        super("logic_action");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZIZ = action;
        this.LIZJ = System.currentTimeMillis();
    }
}
