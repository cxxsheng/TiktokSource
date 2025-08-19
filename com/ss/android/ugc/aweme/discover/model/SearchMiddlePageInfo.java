package com.ss.android.ugc.aweme.discover.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchMiddlePageInfo {
    public static final Companion Companion = new Companion();
    public static final String GENERAL_TAB_SCENE = "general";
    public static final String GOODS_TAB_SCENE = "goods";
    public static final String POI_TAB_SCENE = "poi";
    public String currentScene = GENERAL_TAB_SCENE;

    public static final class Companion {
    }

    public final String LIZ() {
        return this.currentScene;
    }

    public final void LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentScene = str;
    }
}
