package com.ss.android.ugc.aweme.ml.impl.concentration_score;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.DegradeConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes36.dex */
public final class SmartConcentrationScoreConfig extends SmartSceneConfig {

    @SerializedName("enable_report")
    public boolean a;

    @SerializedName("report_sample_rate")
    public double b;

    @SerializedName("trigger_list_tab")
    public List<String> c;

    @SerializedName("concentration_gap")
    public long d;

    @SerializedName("concentration_gap_listen_video")
    public long e;

    @SerializedName("concentration_gap_live_feed")
    public long f;

    @SerializedName("concentration_gap_live")
    public long g;

    @SerializedName("concentration_gap_cnt")
    public int h;

    @SerializedName("enable_listen_video")
    public boolean i;

    @SerializedName("enable_live_feed")
    public boolean j;

    @SerializedName("enable_live")
    public boolean k;

    @SerializedName("enable_repeat")
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("enable_action")
    public boolean f11314m;

    @SerializedName("repeat_factor_list")
    public List<Integer> n;

    @SerializedName("use_video_duration")
    public boolean o;

    @SerializedName("video_duration_threshold")
    public long p;

    public final long LIZ() {
        return this.d;
    }

    public final int LIZIZ() {
        return this.h;
    }

    public final long LIZJ() {
        return this.e;
    }

    public final long LIZLLL() {
        return this.g;
    }

    public final long LJ() {
        return this.f;
    }

    public final boolean LJFF() {
        return this.f11314m;
    }

    public final boolean LJI() {
        return this.i;
    }

    public final boolean LJII() {
        return this.k;
    }

    public final boolean LJIIIIZZ() {
        return this.j;
    }

    public final boolean LJIIIZ() {
        return this.l;
    }

    public final boolean LJIIJ() {
        return this.a;
    }

    public final List<Integer> LJIIJJI() {
        return this.n;
    }

    public final double LJIIL() {
        return this.b;
    }

    public final List<String> LJIILIIL() {
        return this.c;
    }

    public final boolean LJIILJJIL() {
        return this.o;
    }

    public final long LJIILL() {
        return this.p;
    }

    public SmartConcentrationScoreConfig() {
        setScene("smart_concentration_score_service");
        this.runTimeGap = 1800000L;
        this.runDelay = 60000L;
        DegradeConfig degradeConfig = new DegradeConfig();
        degradeConfig.setDisable(true);
        setDegrade(degradeConfig);
        this.b = 0.1d;
        this.c = CollectionsKt__CollectionsJVMKt.listOf("homepage_hot");
        this.d = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.e = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.f = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.g = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.h = 1;
        this.n = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{5, 3, 3, 2});
        this.p = 120000L;
    }
}
