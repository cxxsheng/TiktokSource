package com.ss.android.ugc.aweme.ml.impl.double_back;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class SmartBackExitConfig extends SmartSceneConfig {

    @SerializedName("strategy")
    public int a;

    @SerializedName("default_gap_time")
    public long b;

    @SerializedName("history_count")
    public int c;

    @SerializedName("limit_quit")
    public boolean d;

    @SerializedName("gap_time_upper")
    public long e;

    @SerializedName("quantile")
    public float f;

    @SerializedName("offset")
    public long g;

    @SerializedName("min_threshold")
    public long h;

    @SerializedName("max_threshold")
    public long i;

    @SerializedName("exit_threshold")
    public float j;

    @SerializedName("exit_offset_when_lt")
    public long k;

    @SerializedName("exit_offset_when_ge")
    public long l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("diff_limit")
    public long f11315m;

    @SerializedName("enable_exit_strategy")
    public boolean n;

    @SerializedName("exit_strategy_baseline")
    public long o;

    public final long LIZ() {
        return this.b;
    }

    public final long LIZIZ() {
        return this.f11315m;
    }

    public final boolean LIZJ() {
        return this.n;
    }

    public final long LIZLLL() {
        return this.l;
    }

    public final long LJ() {
        return this.k;
    }

    public final long LJFF() {
        return this.o;
    }

    public final float LJI() {
        return this.j;
    }

    public final long LJII() {
        return this.e;
    }

    public final int LJIIIIZZ() {
        return this.c;
    }

    public final boolean LJIIIZ() {
        return this.d;
    }

    public final long LJIIJ() {
        return this.i;
    }

    public final long LJIIJJI() {
        return this.h;
    }

    public final long LJIIL() {
        return this.g;
    }

    public final float LJIILIIL() {
        return this.f;
    }

    public final int LJIILJJIL() {
        return this.a;
    }

    public SmartBackExitConfig() {
        setScene("smart_back_exit_service");
        this.a = 1;
        this.b = 1000L;
        this.c = 5;
        this.d = true;
        this.e = 2000L;
        this.f = 1.0f;
        this.h = 500L;
        this.i = 1500L;
        this.j = 0.5f;
        this.k = 1000L;
        this.f11315m = 500L;
        this.o = 100L;
    }
}
