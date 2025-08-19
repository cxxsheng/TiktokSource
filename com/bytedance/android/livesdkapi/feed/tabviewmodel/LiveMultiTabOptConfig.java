package com.bytedance.android.livesdkapi.feed.tabviewmodel;

import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class LiveMultiTabOptConfig {
    public static final LiveMultiTabOptConfig LJFF = new LiveMultiTabOptConfig();
    public static final Lazy<LiveMultiTabOptConfig> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(579));

    @SerializedName("reuse_live_player_view")
    public boolean LIZ;

    @SerializedName("use_pre_enter_room")
    public boolean LIZIZ;

    @SerializedName("use_pre_pull_stream")
    public boolean LIZJ;

    @SerializedName("use_post_run")
    public boolean LIZLLL;

    @SerializedName("use_widget_cache")
    public boolean LJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJ;
    }
}
