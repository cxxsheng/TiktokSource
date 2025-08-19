package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import X.C1750870vYQ;
import X.C1854570yFg;
import X.C1855070yGU;
import X.C1855180yGf;
import X.C2396861IlV;
import X.C2396871IlW;
import X.C3217016m;
import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatCardHintSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class IncentiveContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("button_schema")
    public String buttonSchema;

    @SerializedName("biz_card_id")
    public String cardId;

    @SerializedName("dark_ui_config")
    public final C2396871IlW darkUICustomConfig;

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("android_group_text")
    public C2396861IlV groupIncentiveCardConfig;

    @SerializedName("invite_can_cancel")
    public boolean inviteCanCancel;

    @SerializedName("light_ui_config")
    public final C2396871IlW lightUICustomConfig;

    @SerializedName("log_params")
    public final Map<String, String> logExt;

    @SerializedName("relation_id")
    public Long relationId;

    @SerializedName("android_text")
    public Map<String, C1854570yFg> singleIncentiveCardConfig;

    @SerializedName("subtitle")
    public String subtitle;

    @SerializedName("token")
    public String token;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("button")
    public String button = "";

    public static final class Companion {
    }

    public final String getButton() {
        return this.button;
    }

    public final String getButtonSchema() {
        return this.buttonSchema;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final C2396871IlW getDarkUICustomConfig() {
        return this.darkUICustomConfig;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final C2396861IlV getGroupIncentiveCardConfig() {
        return this.groupIncentiveCardConfig;
    }

    public final boolean getInviteCanCancel() {
        return this.inviteCanCancel;
    }

    public final C2396871IlW getLightUICustomConfig() {
        return this.lightUICustomConfig;
    }

    public final Map<String, String> getLogExt() {
        return this.logExt;
    }

    public final Long getRelationId() {
        return this.relationId;
    }

    public final Map<String, C1854570yFg> getSingleIncentiveCardConfig() {
        return this.singleIncentiveCardConfig;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getToken() {
        return this.token;
    }

    public final boolean fromBackFlow() {
        return Intrinsics.areEqual(this.enterFrom, "reflow");
    }

    public final boolean isInviteCard() {
        if (this.type == 13801) {
            return true;
        }
        return false;
    }

    public final boolean isPrivateCard() {
        int i = this.type;
        if (i != 13801 && i != 13802) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String checkActivityHint() {
        C1855180yGf c1855180yGf;
        if (!IncentiveChatEntranceSetting.LIZLLL()) {
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1142e7);
        }
        if (isPrivateCard() && C3217016m.LIZ()) {
            return null;
        }
        C1750870vYQ c1750870vYQ = (C1750870vYQ) C1855070yGU.LIZIZ.LJI().LJJIII().getValue();
        int type = getType();
        if (type != 13803 && type != 13804) {
            if (c1750870vYQ != null) {
                c1855180yGf = c1750870vYQ.LJ;
                if (c1750870vYQ != null) {
                    return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1142e7);
                }
                return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1142e7);
            }
        } else if (c1750870vYQ != null) {
            c1855180yGf = c1750870vYQ.LJFF;
            if ((c1750870vYQ != null && c1750870vYQ.LIZIZ(!isPrivateCard())) || (c1855180yGf != null && c1855180yGf.LJI() == 0)) {
                return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1142e7);
            }
        }
        return null;
    }

    public final void setButton(String str) {
        this.button = str;
    }

    public final void setButtonSchema(String str) {
        this.buttonSchema = str;
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setGroupIncentiveCardConfig(C2396861IlV c2396861IlV) {
        this.groupIncentiveCardConfig = c2396861IlV;
    }

    public final void setInviteCanCancel(boolean z) {
        this.inviteCanCancel = z;
    }

    public final void setRelationId(Long l) {
        this.relationId = l;
    }

    public final void setSingleIncentiveCardConfig(Map<String, C1854570yFg> map) {
        this.singleIncentiveCardConfig = map;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        String strLIZIZ;
        String strLIZ;
        Context contextLIZJ = C1740710vI2.LIZJ();
        String strCheckActivityHint = checkActivityHint();
        if (strCheckActivityHint != null) {
            return strCheckActivityHint;
        }
        switch (getType()) {
            case 13801:
                if (z) {
                    strLIZIZ = IncentiveChatCardHintSetting.LIZIZ(true, false);
                    if (strLIZIZ == null) {
                        strLIZIZ = contextLIZJ.getString(R.string.__res_0x7f1142eb);
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
                    }
                } else {
                    strLIZIZ = IncentiveChatCardHintSetting.LIZIZ(true, true);
                    if (strLIZIZ == null) {
                        strLIZIZ = contextLIZJ.getString(R.string.__res_0x7f1142ea);
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
                    }
                }
                this.msgHint = strLIZIZ;
                break;
            case 13802:
                String strLIZIZ2 = IncentiveChatCardHintSetting.LIZIZ(false, true);
                if (strLIZIZ2 == null) {
                    strLIZIZ2 = contextLIZJ.getString(R.string.__res_0x7f1142ed);
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "getString(...)");
                }
                this.msgHint = strLIZIZ2;
                break;
            case 13803:
                if (z) {
                    strLIZ = IncentiveChatCardHintSetting.LIZ(true, false);
                    if (strLIZ == null) {
                        strLIZ = contextLIZJ.getString(R.string.__res_0x7f1142e8);
                        Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
                    }
                } else {
                    strLIZ = IncentiveChatCardHintSetting.LIZ(true, true);
                    if (strLIZ == null) {
                        strLIZ = contextLIZJ.getString(R.string.__res_0x7f1142e9);
                        Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
                    }
                }
                this.msgHint = strLIZ;
                break;
            case 13804:
                String strLIZ2 = IncentiveChatCardHintSetting.LIZ(false, true);
                if (strLIZ2 == null) {
                    strLIZ2 = contextLIZJ.getString(R.string.__res_0x7f1142da);
                    Intrinsics.checkNotNullExpressionValue(strLIZ2, "getString(...)");
                }
                this.msgHint = strLIZ2;
                break;
        }
        String msgHint = this.msgHint;
        Intrinsics.checkNotNullExpressionValue(msgHint, "msgHint");
        return msgHint;
    }
}
