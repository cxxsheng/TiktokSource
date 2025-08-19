package com.ss.android.ugc.aweme.simkit.model.builder;

import com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo;

/* loaded from: classes36.dex */
public class DashItemBuilder {
    public final SimDataBuilder builder;
    public SimDashVideoInfo dashVideoInfo;

    public SimDataBuilder setUpToBuilder() {
        this.builder.set(this);
        return this.builder;
    }

    public DashItemBuilder setDashVideoInfo(SimDashVideoInfo simDashVideoInfo) {
        this.dashVideoInfo = simDashVideoInfo;
        return this;
    }

    public DashItemBuilder(SimDataBuilder simDataBuilder) {
        this.builder = simDataBuilder;
    }
}
