package com.bytedance.bdp.app.miniapp.container;

/* loaded from: classes4.dex */
public interface IMiniAppContainer {

    public enum DisplayState {
        FULL_SCREEN,
        SPLIT_SCREEN
    }

    DisplayState getDisplayState();

    void offsetContainerView(float f);
}
