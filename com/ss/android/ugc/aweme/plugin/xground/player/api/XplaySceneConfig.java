package com.ss.android.ugc.aweme.plugin.xground.player.api;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class XplaySceneConfig {
    public final String LIZ;

    public final String getSceneName() {
        return this.LIZ;
    }

    public XplaySceneConfig(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        this.LIZ = sceneName;
    }
}
