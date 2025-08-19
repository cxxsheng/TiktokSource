package com.ss.android.excitingvideo.model;

import X.C21465018sf;
import X.C283570AxE;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SdkAbTestParams {
    public static final /* synthetic */ int LJJIL = 0;

    @SerializedName("enable_video_preload")
    public final int LIZ;

    @SerializedName("video_resolution")
    public final String LIZIZ;

    @SerializedName("enable_hardware_decode")
    public final boolean LIZJ;

    @SerializedName("enable_hardware_decode_reward")
    public final C283570AxE<Boolean> LIZLLL;

    @SerializedName("enable_novel_video_preload")
    public final int LJ;

    @SerializedName("novel_video_preload_size")
    public final long LJFF;

    @SerializedName("video_preload_size")
    public final long LJI;

    @SerializedName("disable_ad_url_block")
    public final boolean LJII;

    @SerializedName("disable_ad_image_block")
    public final boolean LJIIIIZZ;

    @SerializedName("enable_app_ad_valid_check")
    public final boolean LJIIIZ;

    @SerializedName("enable_video_sr_reward")
    public final C283570AxE<Integer> LJIIJ;

    @SerializedName("enable_intercept_preload_event")
    public final boolean LJIIJJI;

    @SerializedName("enable_web_feedback_v2")
    public final boolean LJIIL;

    @SerializedName("enable_lynx_report_page")
    public final boolean LJIILIIL;

    @SerializedName("enable_web_dislike")
    public final boolean LJIILJJIL;

    @SerializedName("enable_feedback_change")
    public final boolean LJIILL;

    @SerializedName("enable_bit_rate_select")
    public final C283570AxE<Boolean> LJIILLIIL;

    @SerializedName("enable_video_pre_render")
    public final C283570AxE<Boolean> LJIIZILJ;

    @SerializedName("enable_fallback_exo_first")
    public final boolean LJIJ;

    @SerializedName("enable_video_engine_looper")
    public final C283570AxE<Boolean> LJIJI;

    @SerializedName("hegui_standard_cancel_modal")
    public final boolean LJIJJ;

    @SerializedName("timer_optimise")
    public final boolean LJIJJLI;

    @SerializedName("enable_live_pre_stream")
    public final boolean LJIL;

    @SerializedName("enable_feedback_event")
    public final boolean LJJ;

    @SerializedName("enable_anti_cheating")
    public final boolean LJJI;

    @SerializedName("enable_anti_cheating_labels")
    public final List<String> LJJIFFI;

    @SerializedName("disable_template_memory_cache")
    public final boolean LJJII;

    @SerializedName("disable_dynamic_js_memory_cache")
    public final boolean LJJIII;

    @SerializedName("enable_slim_ad_json")
    public final boolean LJJIIJ;

    @SerializedName("preload_strategy_type")
    public final int LJJIIJZLJL;

    @SerializedName("lynx_thread_strategy_render")
    public final Integer LJJIIZ;

    @SerializedName("enable_large_font_scale")
    public final boolean LJJIIZI;

    @SerializedName("font_scale")
    public final float LJJIJ;

    @SerializedName("enable_dislike_reason_optimize")
    public final boolean LJJIJIIJI;

    @SerializedName("enable_one_stage_coin")
    public final boolean LJJIJIIJIL;

    @SerializedName("enable_preload_ng")
    public final boolean LJJIJIL;

    @SerializedName("enable_vsync_aligned_message_loop")
    public final boolean LJJIJL;

    @SerializedName("forest_config")
    public final C21465018sf LJJIJLIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SdkAbTestParams)) {
            return false;
        }
        SdkAbTestParams sdkAbTestParams = (SdkAbTestParams) obj;
        return this.LIZ == sdkAbTestParams.LIZ && Intrinsics.areEqual(this.LIZIZ, sdkAbTestParams.LIZIZ) && this.LIZJ == sdkAbTestParams.LIZJ && Intrinsics.areEqual(this.LIZLLL, sdkAbTestParams.LIZLLL) && this.LJ == sdkAbTestParams.LJ && this.LJFF == sdkAbTestParams.LJFF && this.LJI == sdkAbTestParams.LJI && this.LJII == sdkAbTestParams.LJII && this.LJIIIIZZ == sdkAbTestParams.LJIIIIZZ && this.LJIIIZ == sdkAbTestParams.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, sdkAbTestParams.LJIIJ) && this.LJIIJJI == sdkAbTestParams.LJIIJJI && this.LJIIL == sdkAbTestParams.LJIIL && this.LJIILIIL == sdkAbTestParams.LJIILIIL && this.LJIILJJIL == sdkAbTestParams.LJIILJJIL && this.LJIILL == sdkAbTestParams.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, sdkAbTestParams.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, sdkAbTestParams.LJIIZILJ) && this.LJIJ == sdkAbTestParams.LJIJ && Intrinsics.areEqual(this.LJIJI, sdkAbTestParams.LJIJI) && this.LJIJJ == sdkAbTestParams.LJIJJ && this.LJIJJLI == sdkAbTestParams.LJIJJLI && this.LJIL == sdkAbTestParams.LJIL && this.LJJ == sdkAbTestParams.LJJ && this.LJJI == sdkAbTestParams.LJJI && Intrinsics.areEqual(this.LJJIFFI, sdkAbTestParams.LJJIFFI) && this.LJJII == sdkAbTestParams.LJJII && this.LJJIII == sdkAbTestParams.LJJIII && this.LJJIIJ == sdkAbTestParams.LJJIIJ && this.LJJIIJZLJL == sdkAbTestParams.LJJIIJZLJL && Intrinsics.areEqual(this.LJJIIZ, sdkAbTestParams.LJJIIZ) && this.LJJIIZI == sdkAbTestParams.LJJIIZI && Float.compare(this.LJJIJ, sdkAbTestParams.LJJIJ) == 0 && this.LJJIJIIJI == sdkAbTestParams.LJJIJIIJI && this.LJJIJIIJIL == sdkAbTestParams.LJJIJIIJIL && this.LJJIJIL == sdkAbTestParams.LJJIJIL && this.LJJIJL == sdkAbTestParams.LJJIJL && Intrinsics.areEqual(this.LJJIJLIJ, sdkAbTestParams.LJJIJLIJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.LIZJ;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (iHashCode + i2) * 31;
        C283570AxE<Boolean> c283570AxE = this.LIZLLL;
        int iHashCode2 = (((i3 + (c283570AxE == null ? 0 : c283570AxE.hashCode())) * 31) + this.LJ) * 31;
        long j = this.LJFF;
        int i4 = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        int i5 = (i4 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        boolean z2 = this.LJII;
        int i6 = z2;
        if (z2 != 0) {
            i6 = 1;
        }
        int i7 = (i5 + i6) * 31;
        boolean z3 = this.LJIIIIZZ;
        int i8 = z3;
        if (z3 != 0) {
            i8 = 1;
        }
        int i9 = (i7 + i8) * 31;
        boolean z4 = this.LJIIIZ;
        int i10 = z4;
        if (z4 != 0) {
            i10 = 1;
        }
        int i11 = (i9 + i10) * 31;
        C283570AxE<Integer> c283570AxE2 = this.LJIIJ;
        int iHashCode3 = (i11 + (c283570AxE2 == null ? 0 : c283570AxE2.hashCode())) * 31;
        boolean z5 = this.LJIIJJI;
        int i12 = z5;
        if (z5 != 0) {
            i12 = 1;
        }
        int i13 = (iHashCode3 + i12) * 31;
        boolean z6 = this.LJIIL;
        int i14 = z6;
        if (z6 != 0) {
            i14 = 1;
        }
        int i15 = (i13 + i14) * 31;
        boolean z7 = this.LJIILIIL;
        int i16 = z7;
        if (z7 != 0) {
            i16 = 1;
        }
        int i17 = (i15 + i16) * 31;
        boolean z8 = this.LJIILJJIL;
        int i18 = z8;
        if (z8 != 0) {
            i18 = 1;
        }
        int i19 = (i17 + i18) * 31;
        boolean z9 = this.LJIILL;
        int i20 = z9;
        if (z9 != 0) {
            i20 = 1;
        }
        int i21 = (i19 + i20) * 31;
        C283570AxE<Boolean> c283570AxE3 = this.LJIILLIIL;
        int iHashCode4 = (i21 + (c283570AxE3 == null ? 0 : c283570AxE3.hashCode())) * 31;
        C283570AxE<Boolean> c283570AxE4 = this.LJIIZILJ;
        int iHashCode5 = (iHashCode4 + (c283570AxE4 == null ? 0 : c283570AxE4.hashCode())) * 31;
        boolean z10 = this.LJIJ;
        int i22 = z10;
        if (z10 != 0) {
            i22 = 1;
        }
        int i23 = (iHashCode5 + i22) * 31;
        C283570AxE<Boolean> c283570AxE5 = this.LJIJI;
        int iHashCode6 = (i23 + (c283570AxE5 == null ? 0 : c283570AxE5.hashCode())) * 31;
        boolean z11 = this.LJIJJ;
        int i24 = z11;
        if (z11 != 0) {
            i24 = 1;
        }
        int i25 = (iHashCode6 + i24) * 31;
        boolean z12 = this.LJIJJLI;
        int i26 = z12;
        if (z12 != 0) {
            i26 = 1;
        }
        int i27 = (i25 + i26) * 31;
        boolean z13 = this.LJIL;
        int i28 = z13;
        if (z13 != 0) {
            i28 = 1;
        }
        int i29 = (i27 + i28) * 31;
        boolean z14 = this.LJJ;
        int i30 = z14;
        if (z14 != 0) {
            i30 = 1;
        }
        int i31 = (i29 + i30) * 31;
        boolean z15 = this.LJJI;
        int i32 = z15;
        if (z15 != 0) {
            i32 = 1;
        }
        int i33 = (i31 + i32) * 31;
        List<String> list = this.LJJIFFI;
        int iHashCode7 = (i33 + (list == null ? 0 : list.hashCode())) * 31;
        boolean z16 = this.LJJII;
        int i34 = z16;
        if (z16 != 0) {
            i34 = 1;
        }
        int i35 = (iHashCode7 + i34) * 31;
        boolean z17 = this.LJJIII;
        int i36 = z17;
        if (z17 != 0) {
            i36 = 1;
        }
        int i37 = (i35 + i36) * 31;
        boolean z18 = this.LJJIIJ;
        int i38 = z18;
        if (z18 != 0) {
            i38 = 1;
        }
        int i39 = (((i37 + i38) * 31) + this.LJJIIJZLJL) * 31;
        Integer num = this.LJJIIZ;
        int iHashCode8 = (i39 + (num != null ? num.hashCode() : 0)) * 31;
        boolean z19 = this.LJJIIZI;
        int i40 = z19;
        if (z19 != 0) {
            i40 = 1;
        }
        int iFloatToIntBits = (((iHashCode8 + i40) * 31) + Float.floatToIntBits(this.LJJIJ)) * 31;
        boolean z20 = this.LJJIJIIJI;
        int i41 = z20;
        if (z20 != 0) {
            i41 = 1;
        }
        int i42 = (iFloatToIntBits + i41) * 31;
        boolean z21 = this.LJJIJIIJIL;
        int i43 = z21;
        if (z21 != 0) {
            i43 = 1;
        }
        int i44 = (i42 + i43) * 31;
        boolean z22 = this.LJJIJIL;
        int i45 = z22;
        if (z22 != 0) {
            i45 = 1;
        }
        return ((((i44 + i45) * 31) + (this.LJJIJL ? 1 : 0)) * 31) + this.LJJIJLIJ.hashCode();
    }

    public final String toString() {
        return "SdkAbTestParams(enableVideoPreload=" + this.LIZ + ", videoResolution=" + this.LIZIZ + ", enableHardwareDecode=" + this.LIZJ + ", enableHardwareDecodeReward=" + this.LIZLLL + ", enableNovelVideoPreload=" + this.LJ + ", novelVideoPreloadSize=" + this.LJFF + ", videoPreloadSize=" + this.LJI + ", disableAdUrlBlock=" + this.LJII + ", disableAdImageBlock=" + this.LJIIIIZZ + ", enableAppAdValidCheck=" + this.LJIIIZ + ", enableVideoSRReward=" + this.LJIIJ + ", enableInterceptPreloadEvent=" + this.LJIIJJI + ", enableWebFeedback=" + this.LJIIL + ", enableLynxReportPage=" + this.LJIILIIL + ", enableWebDislike=" + this.LJIILJJIL + ", enableFeedbackChange=" + this.LJIILL + ", enableBitRateSelect=" + this.LJIILLIIL + ", enableVideoPreRender=" + this.LJIIZILJ + ", enableFallbackExoFirst=" + this.LJIJ + ", enableVideoEngineLooper=" + this.LJIJI + ", heguiStandardCancelModal=" + this.LJIJJ + ", enableTimerOptimise=" + this.LJIJJLI + ", enableLivePreStream=" + this.LJIL + ", enableFeedbackEvent=" + this.LJJ + ", enableAntiCheating=" + this.LJJI + ", enableAntiCheatingLabels=" + this.LJJIFFI + ", disableTemplateMemoryCache=" + this.LJJII + ", disableDynamicJsMemoryCache=" + this.LJJIII + ", enableSlimAdJson=" + this.LJJIIJ + ", preloadStrategyType=" + this.LJJIIJZLJL + ", lynxThreadStrategyRender=" + this.LJJIIZ + ", enableLargeFontScale=" + this.LJJIIZI + ", fontScale=" + this.LJJIJ + ", enableDislikeReasonOpt=" + this.LJJIJIIJI + ", enableOneStageCoin=" + this.LJJIJIIJIL + ", enablePreloadNG=" + this.LJJIJIL + ", enableVsyncAlignedMessageLoop=" + this.LJJIJL + ", forestConfig=" + this.LJJIJLIJ + ')';
    }

    public final boolean LIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZIZ() {
        return this.LJII;
    }

    public final boolean LIZJ() {
        return this.LJJI;
    }

    public final List<String> LIZLLL() {
        return this.LJJIFFI;
    }

    public final boolean LJ() {
        return this.LJIIIZ;
    }

    public final C283570AxE<Boolean> LJFF() {
        return this.LJIILLIIL;
    }

    public final boolean LJI() {
        return this.LJJIJIIJI;
    }

    public final boolean LJII() {
        return this.LJIJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIILL;
    }

    public final boolean LJIIIZ() {
        return this.LJJ;
    }

    public final boolean LJIIJ() {
        return this.LIZJ;
    }

    public final C283570AxE<Boolean> LJIIJJI() {
        return this.LIZLLL;
    }

    public final boolean LJIIL() {
        return this.LJIIJJI;
    }

    public final boolean LJIILIIL() {
        return this.LJJIIZI;
    }

    public final boolean LJIILJJIL() {
        return this.LJIL;
    }

    public final boolean LJIILL() {
        return this.LJIILIIL;
    }

    public final int LJIILLIIL() {
        return this.LJ;
    }

    public final boolean LJIIZILJ() {
        return this.LJJIJIIJIL;
    }

    public final boolean LJIJ() {
        return this.LJJIJIL;
    }

    public final boolean LJIJI() {
        return this.LJJIIJ;
    }

    public final boolean LJIJJ() {
        return this.LJIJJLI;
    }

    public final C283570AxE<Boolean> LJIJJLI() {
        return this.LJIJI;
    }

    public final C283570AxE<Boolean> LJIL() {
        return this.LJIIZILJ;
    }

    public final int LJJ() {
        return this.LIZ;
    }

    public final boolean LJJI() {
        return this.LJJIJL;
    }

    public final boolean LJJIFFI() {
        return this.LJIILJJIL;
    }

    public final boolean LJJII() {
        return this.LJIIL;
    }

    public final float LJJIII() {
        return this.LJJIJ;
    }

    public final C21465018sf LJJIIJ() {
        return this.LJJIJLIJ;
    }

    public final boolean LJJIIJZLJL() {
        return this.LJIJJ;
    }

    public final long LJJIIZ() {
        return this.LJFF;
    }

    public final int LJJIIZI() {
        return this.LJJIIJZLJL;
    }

    public final long LJJIJ() {
        return this.LJI;
    }

    public final String LJJIJIIJI() {
        return this.LIZIZ;
    }

    public final boolean getDisableDynamicJsMemoryCache() {
        return this.LJJIII;
    }

    public final boolean getDisableTemplateMemoryCache() {
        return this.LJJII;
    }

    public final Integer getLynxThreadStrategyRender() {
        return this.LJJIIZ;
    }

    public SdkAbTestParams() {
        this(0, null, false, null, 0, 0L, 0L, false, false, false, null, true, false, false, false, false, null, null, false, null, false, false, false, false, false, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"click", "realtime_click", "otherclick", "close"}), false, false, false, 0, null, false, 1.0f, false, false, false, false, new C21465018sf(false, false, false, false));
    }

    public SdkAbTestParams(int i, String str, boolean z, C283570AxE<Boolean> c283570AxE, int i2, long j, long j2, boolean z2, boolean z3, boolean z4, C283570AxE<Integer> c283570AxE2, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, C283570AxE<Boolean> c283570AxE3, C283570AxE<Boolean> c283570AxE4, boolean z10, C283570AxE<Boolean> c283570AxE5, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, List<String> list, boolean z16, boolean z17, boolean z18, int i3, Integer num, boolean z19, float f, boolean z20, boolean z21, boolean z22, boolean z23, C21465018sf forestConfig) {
        Intrinsics.checkNotNullParameter(forestConfig, "forestConfig");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = c283570AxE;
        this.LJ = i2;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = z4;
        this.LJIIJ = c283570AxE2;
        this.LJIIJJI = z5;
        this.LJIIL = z6;
        this.LJIILIIL = z7;
        this.LJIILJJIL = z8;
        this.LJIILL = z9;
        this.LJIILLIIL = c283570AxE3;
        this.LJIIZILJ = c283570AxE4;
        this.LJIJ = z10;
        this.LJIJI = c283570AxE5;
        this.LJIJJ = z11;
        this.LJIJJLI = z12;
        this.LJIL = z13;
        this.LJJ = z14;
        this.LJJI = z15;
        this.LJJIFFI = list;
        this.LJJII = z16;
        this.LJJIII = z17;
        this.LJJIIJ = z18;
        this.LJJIIJZLJL = i3;
        this.LJJIIZ = num;
        this.LJJIIZI = z19;
        this.LJJIJ = f;
        this.LJJIJIIJI = z20;
        this.LJJIJIIJIL = z21;
        this.LJJIJIL = z22;
        this.LJJIJL = z23;
        this.LJJIJLIJ = forestConfig;
    }
}
