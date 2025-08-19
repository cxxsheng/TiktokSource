package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.setting.FacialGuessCardData;
import com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class FacialGuessContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("background_dark_url")
    public String backgroundDarkUrl;

    @SerializedName("background_url")
    public String backgroundUrl;

    @SerializedName("exercise_conversation_short_id")
    public Long exerciseConversationShortId;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName("ref_dark_url")
    public String refDarkUrl;

    @SerializedName("ref_url")
    public String refUrl;

    @SerializedName("sec_answer_uid")
    public String secAnswerUid;

    @SerializedName("sec_exercise_answer_id")
    public String secExerciseAnswerId;

    @SerializedName("sec_exercise_id")
    public String secExerciseId;

    @SerializedName("sec_exercise_uid")
    public String secExerciseUid;

    public final String getBackgroundDarkUrl() {
        return this.backgroundDarkUrl;
    }

    public final String getBackgroundUrl() {
        return this.backgroundUrl;
    }

    public final Long getExerciseConversationShortId() {
        return this.exerciseConversationShortId;
    }

    public final String getPushDetail() {
        return this.pushDetail;
    }

    public final String getRefDarkUrl() {
        return this.refDarkUrl;
    }

    public final String getRefUrl() {
        return this.refUrl;
    }

    public final String getSecAnswerUid() {
        return this.secAnswerUid;
    }

    public final String getSecExerciseAnswerId() {
        return this.secExerciseAnswerId;
    }

    public final String getSecExerciseId() {
        return this.secExerciseId;
    }

    public final String getSecExerciseUid() {
        return this.secExerciseUid;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("facial_guess_game");
        sharePackageLIZ.getExtras().putSerializable("guess_facial_content", this);
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        switch (this.type) {
            case 16600:
                String shareHintText = SpringFacialSettings.LIZ().getShareHintText();
                if (shareHintText != null) {
                    return shareHintText;
                }
                return "分享「一眼认出我」挑战";
            case 16601:
                String gameHintText = SpringFacialSettings.LIZ().getGameHintText();
                if (gameHintText != null) {
                    return gameHintText;
                }
                return "参与「一眼认出我」挑战";
            case 16602:
                String resultHintText = SpringFacialSettings.LIZ().getResultHintText();
                if (resultHintText != null) {
                    return resultHintText;
                }
                return "查看「一眼认出我」挑战结果";
            default:
                return "";
        }
    }

    public final String refContent() {
        switch (this.type) {
            case 16600:
                String shareRefContent = SpringFacialSettings.LIZ().getShareRefContent();
                if (shareRefContent != null) {
                    return shareRefContent;
                }
                return "[一眼认出我 · 发起挑战]";
            case 16601:
                String gameRefContent = SpringFacialSettings.LIZ().getGameRefContent();
                if (gameRefContent != null) {
                    return gameRefContent;
                }
                return "[一眼认出我 · 参与挑战]";
            case 16602:
                String resultRefContent = SpringFacialSettings.LIZ().getResultRefContent();
                if (resultRefContent != null) {
                    return resultRefContent;
                }
                return "[一眼认出我 · 查看结果]";
            default:
                return "";
        }
    }

    public final void setBackgroundDarkUrl(String str) {
        this.backgroundDarkUrl = str;
    }

    public final void setBackgroundUrl(String str) {
        this.backgroundUrl = str;
    }

    public final void setExerciseConversationShortId(Long l) {
        this.exerciseConversationShortId = l;
    }

    public final void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public final void setRefDarkUrl(String str) {
        this.refDarkUrl = str;
    }

    public final void setRefUrl(String str) {
        this.refUrl = str;
    }

    public final void setSecAnswerUid(String str) {
        this.secAnswerUid = str;
    }

    public final void setSecExerciseAnswerId(String str) {
        this.secExerciseAnswerId = str;
    }

    public final void setSecExerciseId(String str) {
        this.secExerciseId = str;
    }

    public final void setSecExerciseUid(String str) {
        this.secExerciseUid = str;
    }

    public static final class Companion {
        public final FacialGuessContent fromSharePackage(SharePackage sharePackage) {
            FacialGuessContent facialGuessContent;
            String cardContentBg;
            String cardContentBgDark;
            String refCardBgDark;
            FacialGuessCardData share;
            FacialGuessCardData share2;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Serializable serializable = sharePackage.getExtras().getSerializable("guess_facial_content");
            String refCardBg = null;
            if (!(serializable instanceof FacialGuessContent) || (facialGuessContent = (FacialGuessContent) serializable) == null) {
                facialGuessContent = new FacialGuessContent();
                facialGuessContent.type = 16600;
                FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData != null && (share2 = facialGuessCardData.getShare()) != null) {
                    cardContentBg = share2.getCardContentBg();
                } else {
                    cardContentBg = null;
                }
                facialGuessContent.setBackgroundUrl(cardContentBg);
                FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData2 != null && (share = facialGuessCardData2.getShare()) != null) {
                    cardContentBgDark = share.getCardContentBgDark();
                } else {
                    cardContentBgDark = null;
                }
                facialGuessContent.setBackgroundDarkUrl(cardContentBgDark);
                FacialGuessMessageCard facialGuessCardData3 = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData3 != null) {
                    refCardBgDark = facialGuessCardData3.getRefCardBgDark();
                } else {
                    refCardBgDark = null;
                }
                facialGuessContent.setRefDarkUrl(refCardBgDark);
                FacialGuessMessageCard facialGuessCardData4 = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData4 != null) {
                    refCardBg = facialGuessCardData4.getRefCardBg();
                }
                facialGuessContent.setRefUrl(refCardBg);
                facialGuessContent.setPushDetail(SpringFacialSettings.LIZ().getSharePushText());
            }
            return facialGuessContent;
        }
    }
}
