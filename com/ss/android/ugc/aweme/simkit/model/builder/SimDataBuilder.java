package com.ss.android.ugc.aweme.simkit.model.builder;

import X.C20121713hU;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes36.dex */
public class SimDataBuilder {
    public String cover;
    public DashItemBuilder mDashItemBuilder;
    public final List<C20121713hU> mPlayItemBuilders = new ArrayList();
    public PlayerOptionsBuilder mPlayOptionsBuilder;
    public String ratio;
    public String sourceID;

    public DashItemBuilder createDashItem() {
        return new DashItemBuilder(this);
    }

    public C20121713hU createPlayItem() {
        return new C20121713hU(this);
    }

    public Builder toBuild() {
        return new Builder(this);
    }

    public PlayerOptionsBuilder playerOptions() {
        if (this.mPlayOptionsBuilder == null) {
            this.mPlayOptionsBuilder = new PlayerOptionsBuilder(this);
        }
        return this.mPlayOptionsBuilder;
    }

    public void set(PlayerOptionsBuilder playerOptionsBuilder) {
        this.mPlayOptionsBuilder = playerOptionsBuilder;
    }

    public SimDataBuilder setCover(String str) {
        this.cover = str;
        return this;
    }

    public SimDataBuilder setRatio(String str) {
        this.ratio = str;
        return this;
    }

    public SimDataBuilder setSourceID(String str) {
        this.sourceID = str;
        return this;
    }

    public void add(C20121713hU c20121713hU) {
        this.mPlayItemBuilders.add(c20121713hU);
    }

    public void set(DashItemBuilder dashItemBuilder) {
        this.mDashItemBuilder = dashItemBuilder;
    }
}
