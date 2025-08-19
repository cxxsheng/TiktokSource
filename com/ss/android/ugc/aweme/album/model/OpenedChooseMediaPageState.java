package com.ss.android.ugc.aweme.album.model;

import com.bytedance.jedi.arch.State;

/* loaded from: classes9.dex */
public abstract class OpenedChooseMediaPageState implements State {

    public static final class InSceneAnimationEnd extends OpenedChooseMediaPageState {
        public static final InSceneAnimationEnd INSTANCE = new InSceneAnimationEnd();
    }

    public static final class InSceneAnimationStarted extends OpenedChooseMediaPageState {
        public static final InSceneAnimationStarted INSTANCE = new InSceneAnimationStarted();
    }

    public static final class NoSceneAnimation extends OpenedChooseMediaPageState {
        public static final NoSceneAnimation INSTANCE = new NoSceneAnimation();
    }
}
