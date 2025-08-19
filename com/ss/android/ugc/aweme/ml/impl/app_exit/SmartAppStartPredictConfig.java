package com.ss.android.ugc.aweme.ml.impl.app_exit;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes36.dex */
public final class SmartAppStartPredictConfig extends SmartSceneConfig {

    @SerializedName("start_strategy")
    public int a;

    @SerializedName("span")
    public int b;

    @SerializedName("days")
    public int c;

    @SerializedName("offset")
    public int d;

    @SerializedName("days_threshold")
    public float e;

    @SerializedName("times_threshold")
    public float f;

    @SerializedName("score_threshold")
    public float g;

    @SerializedName("is_repeat")
    public boolean h;

    @SerializedName("report_rate")
    public float i;

    @SerializedName("clear_cache")
    public boolean j;

    @SerializedName("for_test")
    public boolean k;

    @SerializedName("test_times")
    public List<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("skip_today")
    public boolean f11312m;

    @SerializedName("update_when_background")
    public boolean n;

    @SerializedName("update_gap")
    public long o;

    public final boolean LIZ() {
        return this.j;
    }

    public final int LIZIZ() {
        return this.c;
    }

    public final float LIZJ() {
        return this.e;
    }

    public final boolean LIZLLL() {
        return this.k;
    }

    public final int LJ() {
        return this.d;
    }

    public final float LJFF() {
        return this.i;
    }

    public final float LJI() {
        return this.g;
    }

    public final boolean LJII() {
        return this.f11312m;
    }

    public final int LJIIIIZZ() {
        return this.b;
    }

    public final int LJIIIZ() {
        return this.a;
    }

    public final List<Integer> LJIIJ() {
        return this.l;
    }

    public final float LJIIJJI() {
        return this.f;
    }

    public final long LJIIL() {
        return this.o;
    }

    public final boolean LJIILIIL() {
        return this.n;
    }

    public final boolean LJIILJJIL() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public final String toString() {
        return super.toString();
    }

    public SmartAppStartPredictConfig() {
        setScene("smart_app_start_predict");
        this.outType = "classify";
        this.a = 1;
        this.b = 30;
        this.c = 7;
        this.d = 10;
        this.e = 0.4f;
        this.f = 0.8f;
        this.g = 0.33f;
        this.i = 1.0f;
        this.l = CollectionsKt__CollectionsKt.emptyList();
        this.o = 60000L;
    }
}
