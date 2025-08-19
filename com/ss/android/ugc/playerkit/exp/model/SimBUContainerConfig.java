package com.ss.android.ugc.playerkit.exp.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SimBUContainerConfig {

    /* renamed from: default, reason: not valid java name */
    public SimBUConfig f76default = new SimBUConfig();
    public boolean enable;
    public SimBUConfig mainFeed;

    public final SimBUConfig getDefault() {
        return this.f76default;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final SimBUConfig getMainFeed() {
        return this.mainFeed;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setMainFeed(SimBUConfig simBUConfig) {
        this.mainFeed = simBUConfig;
    }

    public final void setDefault(SimBUConfig simBUConfig) {
        Intrinsics.checkNotNullParameter(simBUConfig, "<set-?>");
        this.f76default = simBUConfig;
    }
}
