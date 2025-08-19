package com.ss.android.ugc.aweme.im.setting;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FacialGuessMessageCard implements Serializable {

    @SerializedName("question")
    public final FacialGuessCardData game;

    @SerializedName("ref_card_bg")
    public final String refCardBg;

    @SerializedName("ref_card_bg_dark")
    public final String refCardBgDark;

    @SerializedName("ref_card_title")
    public final String refCardTitle;

    @SerializedName("answer")
    public final FacialGuessCardData result;

    @SerializedName("share")
    public final FacialGuessCardData share;

    public final FacialGuessMessageCard copy(String str, String str2, String str3, FacialGuessCardData facialGuessCardData, FacialGuessCardData facialGuessCardData2, FacialGuessCardData facialGuessCardData3) {
        return new FacialGuessMessageCard(str, str2, str3, facialGuessCardData, facialGuessCardData2, facialGuessCardData3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FacialGuessMessageCard)) {
            return false;
        }
        FacialGuessMessageCard facialGuessMessageCard = (FacialGuessMessageCard) obj;
        return Intrinsics.areEqual(this.refCardBg, facialGuessMessageCard.refCardBg) && Intrinsics.areEqual(this.refCardBgDark, facialGuessMessageCard.refCardBgDark) && Intrinsics.areEqual(this.refCardTitle, facialGuessMessageCard.refCardTitle) && Intrinsics.areEqual(this.share, facialGuessMessageCard.share) && Intrinsics.areEqual(this.game, facialGuessMessageCard.game) && Intrinsics.areEqual(this.result, facialGuessMessageCard.result);
    }

    public int hashCode() {
        String str = this.refCardBg;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.refCardBgDark;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.refCardTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FacialGuessCardData facialGuessCardData = this.share;
        int iHashCode4 = (iHashCode3 + (facialGuessCardData == null ? 0 : facialGuessCardData.hashCode())) * 31;
        FacialGuessCardData facialGuessCardData2 = this.game;
        int iHashCode5 = (iHashCode4 + (facialGuessCardData2 == null ? 0 : facialGuessCardData2.hashCode())) * 31;
        FacialGuessCardData facialGuessCardData3 = this.result;
        return iHashCode5 + (facialGuessCardData3 != null ? facialGuessCardData3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FacialGuessMessageCard(refCardBg=");
        sb.append(this.refCardBg);
        sb.append(", refCardBgDark=");
        sb.append(this.refCardBgDark);
        sb.append(", refCardTitle=");
        sb.append(this.refCardTitle);
        sb.append(", share=");
        sb.append(this.share);
        sb.append(", game=");
        sb.append(this.game);
        sb.append(", result=");
        sb.append(this.result);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FacialGuessCardData getGame() {
        return this.game;
    }

    public final String getRefCardBg() {
        return this.refCardBg;
    }

    public final String getRefCardBgDark() {
        return this.refCardBgDark;
    }

    public final String getRefCardTitle() {
        return this.refCardTitle;
    }

    public final FacialGuessCardData getResult() {
        return this.result;
    }

    public final FacialGuessCardData getShare() {
        return this.share;
    }

    public FacialGuessMessageCard() {
        this("https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_result_ref_bg_light.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_facial_guess_ref_bg_dark_3.png", "一眼认出我", new FacialGuessCardData("https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_card_bg_light_3.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_card_bg_dark_3.png", null, "一眼认出我", "是否是真朋友，找出五官见分晓", "去看看", null, null, null, "活动已结束", "暂无参与资格", "sslocal://annie_redirect?entry=page_face_question_entry&default_schema=aweme%3A%2F%2Fhunter_lynxview%2F%3Fchannel%3Dim_commerce_reactlynx%26bundle%3Dpage_face_question_entry%2Ftemplate.js%26surl%3Dhttps%253A%252F%252Flf-dy-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252Ffe%252Fdouyin%252Fim%252Fim_commerce_reactlynx%252Fpage_face_question_entry%252Ftemplate.js%26hide_nav_bar%3D1%26should_full_screen%3D1%26enable_font_scale%3D1%26ab_params%3Dmango_face_question_fe%252Cim_mango25_recognize_sense_reverse", null, null, null, null, null, null, null, null, null, null, null, null, null, null, ImSdkSlowDbOpCostLimitSettings.DEFAULT, true, 0.66f, 1.0f, 0.15f), new FacialGuessCardData("https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_card_bg_light_3.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_card_bg_dark_3.png", null, "一眼认出我", "是否是真朋友，找出五官见分晓", "去看看", null, null, null, "挑战已失效", null, "sslocal://annie_redirect?entry=page_face_question_preview&default_schema=aweme%3A%2F%2Fhunter_lynxview%2F%3Fchannel%3Dim_commerce_reactlynx%26bundle%3Dpage_face_question_preview%2Ftemplate.js%26surl%3Dhttps%253A%252F%252Flf-dy-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252Ffe%252Fdouyin%252Fim%252Fim_commerce_reactlynx%252Fpage_face_question_preview%252Ftemplate.js%26hide_nav_bar%3D1%26should_full_screen%3D1%26enable_font_scale%3D1%26ab_params%3Dmango_face_question_fe%252Cim_mango25_recognize_sense_reverse", "待挑战", "已挑战", "群内", "人已挑战", "开始挑战", "再次挑战", null, null, null, null, null, null, null, null, ImSdkSlowDbOpCostLimitSettings.DEFAULT, true, 0.66f, 1.0f, 0.15f), new FacialGuessCardData("https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_pure_card_bg_light_3.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_face_guess_pure_card_bg_dark_3.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/tp-upfbvk/ljhwZthlaukjlkulzlp/im_ic_facial_guess_card_icon_default_3.png", "一眼认出我", "完成了挑战", "查看挑战结果", null, null, null, "结果已失效", null, "sslocal://annie_redirect?entry=page_face_question_result&default_schema=aweme%3A%2F%2Fhunter_lynxview%2F%3Fchannel%3Dim_commerce_reactlynx%26bundle%3Dpage_face_question_result%2Ftemplate.js%26surl%3Dhttps%253A%252F%252Flf-dy-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252Ffe%252Fdouyin%252Fim%252Fim_commerce_reactlynx%252Fpage_face_question_result%252Ftemplate.js%26hide_nav_bar%3D1%26should_full_screen%3D1%26enable_font_scale%3D1%26block_back_press%3D1%26ab_params%3Dmango_face_question_fe%252Cim_mango25_recognize_sense_reverse", null, null, null, null, null, null, null, null, null, null, null, null, null, null, ImSdkSlowDbOpCostLimitSettings.DEFAULT, true, 0.66f, 1.0f, 0.15f));
    }

    public FacialGuessMessageCard(String str, String str2, String str3, FacialGuessCardData facialGuessCardData, FacialGuessCardData facialGuessCardData2, FacialGuessCardData facialGuessCardData3) {
        this.refCardBg = str;
        this.refCardBgDark = str2;
        this.refCardTitle = str3;
        this.share = facialGuessCardData;
        this.game = facialGuessCardData2;
        this.result = facialGuessCardData3;
    }
}
