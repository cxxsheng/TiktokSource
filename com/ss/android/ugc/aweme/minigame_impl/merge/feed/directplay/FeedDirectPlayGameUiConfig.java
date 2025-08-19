package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedDirectPlayGameUiConfig {

    @SerializedName("top_cal_mask_show")
    public final boolean LIZ;

    @SerializedName("bottom_cal_mask_show")
    public final boolean LIZIZ;

    @SerializedName("top_deep_mask_show")
    public final boolean LIZJ;

    @SerializedName("bottom_deep_mask_show")
    public final boolean LIZLLL;

    @SerializedName("top_deep_mask_color")
    public final String LJ;

    @SerializedName("bottom_deep_mask_color")
    public final String LJFF;

    @SerializedName("top_default_mask_color")
    public final String LJI;

    @SerializedName("bottom_default_mask_color")
    public final String LJII;

    @SerializedName("top_deep_mask_alpha_arr")
    public final List<Float> LJIIIIZZ;

    @SerializedName("top_cal_mask_alpha_arr")
    public final List<Float> LJIIIZ;

    @SerializedName("top_default_mask_alpha_arr")
    public final List<Float> LJIIJ;

    @SerializedName("bottom_deep_mask_alpha_arr")
    public final List<Float> LJIIJJI;

    @SerializedName("bottom_cal_mask_alpha_arr")
    public final List<Float> LJIIL;

    @SerializedName("bottom_default_mask_alpha_arr")
    public final List<Float> LJIILIIL;

    @SerializedName("top_deep_mask_pos_arr")
    public final List<Float> LJIILJJIL;

    @SerializedName("top_cal_mask_pos_arr")
    public final List<Float> LJIILL;

    @SerializedName("top_default_mask_pos_arr")
    public final List<Float> LJIILLIIL;

    @SerializedName("bottom_deep_mask_pos_arr")
    public final List<Float> LJIIZILJ;

    @SerializedName("bottom_cal_mask_pos_arr")
    public final List<Float> LJIJ;

    @SerializedName("bottom_default_mask_pos_arr")
    public final List<Float> LJIJI;

    @SerializedName("top_deep_mask_height")
    public final int LJIJJ;

    @SerializedName("top_cal_mask_height")
    public final int LJIJJLI;

    @SerializedName("top_default_mask_height")
    public final int LJIL;

    @SerializedName("bottom_deep_mask_height")
    public final int LJJ;

    @SerializedName("bottom_cal_mask_height")
    public final int LJJI;

    @SerializedName("bottom_default_mask_height")
    public final int LJJIFFI;

    @SerializedName("negative_button_subscribe_title")
    public final String LJJII;

    @SerializedName("negative_button_unsubscribe_title")
    public final String LJJIII;

    @SerializedName("enter_button_title")
    public final String LJJIIJ;

    @SerializedName("negative_icon_url")
    public final String LJJIIJZLJL;

    @SerializedName("joy_stick_url")
    public final String LJJIIZ;

    @SerializedName("negative_button_bg_color")
    public final String LJJIIZI;

    @SerializedName("enter_button_bg_color")
    public final String LJJIJ;

    @SerializedName("negative_button_bg_alpha")
    public final float LJJIJIIJI;

    @SerializedName("enter_button_bg_alpha")
    public final float LJJIJIIJIL;

    @SerializedName("negative_button_text_color")
    public final String LJJIJIL;

    @SerializedName("enter_button_text_color")
    public final String LJJIJL;

    @SerializedName("negative_button_text_alpha")
    public final float LJJIJLIJ;

    @SerializedName("enter_button_text_alpha")
    public final float LJJIL;

    @SerializedName("aweme_game_jump_btn_text")
    public final String LJJIZ;

    @SerializedName("non_aweme_game_jump_btn_text")
    public final String LJJJ;
    public final Lazy LJJJI;
    public final Lazy LJJJIL;

    public final Object[] LJJIIJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI, Integer.valueOf(this.LJIJJ), Integer.valueOf(this.LJIJJLI), Integer.valueOf(this.LJIL), Integer.valueOf(this.LJJ), Integer.valueOf(this.LJJI), Integer.valueOf(this.LJJIFFI), this.LJJII, this.LJJIII, this.LJJIIJ, this.LJJIIJZLJL, this.LJJIIZ, this.LJJIIZI, this.LJJIJ, Float.valueOf(this.LJJIJIIJI), Float.valueOf(this.LJJIJIIJIL), this.LJJIJIL, this.LJJIJL, Float.valueOf(this.LJJIJLIJ), Float.valueOf(this.LJJIL), this.LJJIZ, this.LJJJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedDirectPlayGameUiConfig) {
            return CheckNpe.checkEqual(((FeedDirectPlayGameUiConfig) obj).LJJIIJ(), LJJIIJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJJIIJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedDirectPlayGameUiConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJJIIJ());
    }

    public final String LIZ() {
        return this.LJJIZ;
    }

    public final List<Float> LIZIZ() {
        return this.LJIIL;
    }

    public final int LIZJ() {
        return this.LJJI;
    }

    public final List<Float> LIZLLL() {
        return this.LJIJ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final List<Float> LJFF() {
        return this.LJIIJJI;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final int LJII() {
        return this.LJJ;
    }

    public final List<Float> LJIIIIZZ() {
        return this.LJIIZILJ;
    }

    public final boolean LJIIIZ() {
        return this.LIZLLL;
    }

    public final List<Float> LJIIJ() {
        return this.LJIILIIL;
    }

    public final String LJIIJJI() {
        return this.LJII;
    }

    public final int LJIIL() {
        return this.LJJIFFI;
    }

    public final List<Float> LJIILIIL() {
        return this.LJIJI;
    }

    public final float LJIILJJIL() {
        return this.LJJIJIIJIL;
    }

    public final String LJIILL() {
        return this.LJJIJ;
    }

    public final float LJIILLIIL() {
        return this.LJJIL;
    }

    public final String LJIIZILJ() {
        return this.LJJIJL;
    }

    public final String LJIJ() {
        return this.LJJIIJ;
    }

    public final String LJIJI() {
        return this.LJJIIZ;
    }

    public final float LJIJJ() {
        return this.LJJIJIIJI;
    }

    public final String LJIJJLI() {
        return this.LJJIIZI;
    }

    public final String LJIL() {
        return this.LJJII;
    }

    public final float LJJ() {
        return this.LJJIJLIJ;
    }

    public final String LJJI() {
        return this.LJJIJIL;
    }

    public final String LJJIFFI() {
        return this.LJJIII;
    }

    public final String LJJII() {
        return this.LJJIIJZLJL;
    }

    public final String LJJIII() {
        return this.LJJJ;
    }

    public final List<Float> LJJIIJZLJL() {
        return this.LJIIIZ;
    }

    public final int LJJIIZ() {
        return this.LJIJJLI;
    }

    public final List<Float> LJJIIZI() {
        return this.LJIILL;
    }

    public final boolean LJJIJ() {
        return this.LIZ;
    }

    public final List<Float> LJJIJIIJI() {
        return this.LJIIIIZZ;
    }

    public final String LJJIJIIJIL() {
        return this.LJ;
    }

    public final int LJJIJIL() {
        return this.LJIJJ;
    }

    public final List<Float> LJJIJL() {
        return this.LJIILJJIL;
    }

    public final boolean LJJIJLIJ() {
        return this.LIZJ;
    }

    public final List<Float> LJJIL() {
        return this.LJIIJ;
    }

    public final String LJJIZ() {
        return this.LJI;
    }

    public final int LJJJ() {
        return this.LJIL;
    }

    public final List<Float> LJJJI() {
        return this.LJIILLIIL;
    }

    public FeedDirectPlayGameUiConfig() {
        this(true, true, true, false, "#000000", "#161616", "#000000", "#000000", CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.34f), Float.valueOf(0.0f), Float.valueOf(0.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(0.7f), Float.valueOf(0.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.34f), Float.valueOf(0.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(0.5f)), CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f)}), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(0.65f), Float.valueOf(0.85f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(0.54545456f), Float.valueOf(1.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(0.8f), Float.valueOf(1.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(1.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(1.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(1.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(1.0f)), 48, 88, 88, 280, 254, 254, "取消订阅", "不感兴趣", "", "", "", "#FFFFFF", "#FFFFFF", 0.12f, 1.0f, "#FFFFFF", "#161823", 1.0f, 1.0f, "立即前往", "查看详情");
    }

    public FeedDirectPlayGameUiConfig(boolean z, boolean z2, boolean z3, boolean z4, String topDeepMaskColor, String bottomDeepMaskColor, String topDefaultMaskColor, String bottomDefaultMaskColor, List<Float> topDeepMaskAlphaArr, List<Float> topCalMaskAlphaArr, List<Float> topDefaultMaskAlphaArr, List<Float> bottomDeepMaskAlphaArr, List<Float> bottomCalMaskAlphaArr, List<Float> bottomDefaultMaskAlphaArr, List<Float> topDeepMaskPosArr, List<Float> topCalMaskPosArr, List<Float> topDefaultMaskPosArr, List<Float> bottomDeepMaskPosArr, List<Float> bottomCalMaskPosArr, List<Float> bottomDefaultMaskPosArr, int i, int i2, int i3, int i4, int i5, int i6, String negativeButtonSubscribedTitle, String negativeButtonUnsubscribedTitle, String enterButtonTitle, String negativeIconUrl, String joyStickUrl, String negativeButtonBgColor, String enterButtonBgColor, float f, float f2, String negativeButtonTextColor, String enterButtonTextColor, float f3, float f4, String awemeGameJumpBtnText, String nonAwemeGameJumpBtnText) {
        Intrinsics.checkNotNullParameter(topDeepMaskColor, "topDeepMaskColor");
        Intrinsics.checkNotNullParameter(bottomDeepMaskColor, "bottomDeepMaskColor");
        Intrinsics.checkNotNullParameter(topDefaultMaskColor, "topDefaultMaskColor");
        Intrinsics.checkNotNullParameter(bottomDefaultMaskColor, "bottomDefaultMaskColor");
        Intrinsics.checkNotNullParameter(topDeepMaskAlphaArr, "topDeepMaskAlphaArr");
        Intrinsics.checkNotNullParameter(topCalMaskAlphaArr, "topCalMaskAlphaArr");
        Intrinsics.checkNotNullParameter(topDefaultMaskAlphaArr, "topDefaultMaskAlphaArr");
        Intrinsics.checkNotNullParameter(bottomDeepMaskAlphaArr, "bottomDeepMaskAlphaArr");
        Intrinsics.checkNotNullParameter(bottomCalMaskAlphaArr, "bottomCalMaskAlphaArr");
        Intrinsics.checkNotNullParameter(bottomDefaultMaskAlphaArr, "bottomDefaultMaskAlphaArr");
        Intrinsics.checkNotNullParameter(topDeepMaskPosArr, "topDeepMaskPosArr");
        Intrinsics.checkNotNullParameter(topCalMaskPosArr, "topCalMaskPosArr");
        Intrinsics.checkNotNullParameter(topDefaultMaskPosArr, "topDefaultMaskPosArr");
        Intrinsics.checkNotNullParameter(bottomDeepMaskPosArr, "bottomDeepMaskPosArr");
        Intrinsics.checkNotNullParameter(bottomCalMaskPosArr, "bottomCalMaskPosArr");
        Intrinsics.checkNotNullParameter(bottomDefaultMaskPosArr, "bottomDefaultMaskPosArr");
        Intrinsics.checkNotNullParameter(negativeButtonSubscribedTitle, "negativeButtonSubscribedTitle");
        Intrinsics.checkNotNullParameter(negativeButtonUnsubscribedTitle, "negativeButtonUnsubscribedTitle");
        Intrinsics.checkNotNullParameter(enterButtonTitle, "enterButtonTitle");
        Intrinsics.checkNotNullParameter(negativeIconUrl, "negativeIconUrl");
        Intrinsics.checkNotNullParameter(joyStickUrl, "joyStickUrl");
        Intrinsics.checkNotNullParameter(negativeButtonBgColor, "negativeButtonBgColor");
        Intrinsics.checkNotNullParameter(enterButtonBgColor, "enterButtonBgColor");
        Intrinsics.checkNotNullParameter(negativeButtonTextColor, "negativeButtonTextColor");
        Intrinsics.checkNotNullParameter(enterButtonTextColor, "enterButtonTextColor");
        Intrinsics.checkNotNullParameter(awemeGameJumpBtnText, "awemeGameJumpBtnText");
        Intrinsics.checkNotNullParameter(nonAwemeGameJumpBtnText, "nonAwemeGameJumpBtnText");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = topDeepMaskColor;
        this.LJFF = bottomDeepMaskColor;
        this.LJI = topDefaultMaskColor;
        this.LJII = bottomDefaultMaskColor;
        this.LJIIIIZZ = topDeepMaskAlphaArr;
        this.LJIIIZ = topCalMaskAlphaArr;
        this.LJIIJ = topDefaultMaskAlphaArr;
        this.LJIIJJI = bottomDeepMaskAlphaArr;
        this.LJIIL = bottomCalMaskAlphaArr;
        this.LJIILIIL = bottomDefaultMaskAlphaArr;
        this.LJIILJJIL = topDeepMaskPosArr;
        this.LJIILL = topCalMaskPosArr;
        this.LJIILLIIL = topDefaultMaskPosArr;
        this.LJIIZILJ = bottomDeepMaskPosArr;
        this.LJIJ = bottomCalMaskPosArr;
        this.LJIJI = bottomDefaultMaskPosArr;
        this.LJIJJ = i;
        this.LJIJJLI = i2;
        this.LJIL = i3;
        this.LJJ = i4;
        this.LJJI = i5;
        this.LJJIFFI = i6;
        this.LJJII = negativeButtonSubscribedTitle;
        this.LJJIII = negativeButtonUnsubscribedTitle;
        this.LJJIIJ = enterButtonTitle;
        this.LJJIIJZLJL = negativeIconUrl;
        this.LJJIIZ = joyStickUrl;
        this.LJJIIZI = negativeButtonBgColor;
        this.LJJIJ = enterButtonBgColor;
        this.LJJIJIIJI = f;
        this.LJJIJIIJIL = f2;
        this.LJJIJIL = negativeButtonTextColor;
        this.LJJIJL = enterButtonTextColor;
        this.LJJIJLIJ = f3;
        this.LJJIL = f4;
        this.LJJIZ = awemeGameJumpBtnText;
        this.LJJJ = nonAwemeGameJumpBtnText;
        this.LJJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 538));
        this.LJJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 537));
    }
}
