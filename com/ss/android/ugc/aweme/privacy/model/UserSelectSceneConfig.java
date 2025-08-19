package com.ss.android.ugc.aweme.privacy.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class UserSelectSceneConfig {
    public final String LIZ;

    public UserSelectSceneConfig() {
        this(0);
    }

    public /* synthetic */ UserSelectSceneConfig(int i) {
        this("");
    }

    public UserSelectSceneConfig(String userSelectScene) {
        Intrinsics.checkNotNullParameter(userSelectScene, "userSelectScene");
        this.LIZ = userSelectScene;
    }
}
