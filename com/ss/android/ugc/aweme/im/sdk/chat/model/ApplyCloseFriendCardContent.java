package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C20549215Mh;
import X.InterfaceC576950MdG;
import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMCFConfigSetting;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public final class ApplyCloseFriendCardContent extends BaseContent {

    @SerializedName("receiver_btn_text")
    public String receiverBtnText;

    @SerializedName("receiver_btn_text_after")
    public String receiverBtnTextAfter;

    @SerializedName("receiver_btn_text_before")
    public String receiverBtnTextBefore;

    @SerializedName("receiver_cf_schema")
    public String receiverCfSchema;

    @SerializedName("receiver_sub_title")
    public String receiverSubTitle;

    @SerializedName("receiver_title")
    public String receiverTitle;

    @SerializedName("sender_btn_text")
    public String senderBtnText;

    @SerializedName("sender_btn_text_after")
    public String senderBtnTextAfter;

    @SerializedName("sender_btn_text_before")
    public String senderBtnTextBefore;

    @SerializedName("sender_cf_schema")
    public String senderCfScheme;

    @SerializedName("sender_sub_title")
    public String senderSubTitle;

    @SerializedName("sender_title")
    public String senderTitle;

    public final String getReceiverCfSchema() {
        return this.receiverCfSchema;
    }

    public final String getSenderCfScheme() {
        return this.senderCfScheme;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        super.getMsgHint();
        String msgHint = this.msgHint;
        Intrinsics.checkNotNullExpressionValue(msgHint, "msgHint");
        return msgHint;
    }

    public final boolean isApplyComplete() {
        if (this.type == 13701) {
            return true;
        }
        return false;
    }

    public final String getReceiverBtnText() {
        String strReplace$default;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC576950MdG brand = platformAbility.getBrand();
        String str = this.receiverBtnText;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "时刻", "{social_brand}", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        return brand.getString(strReplace$default, platformAbility.getBrand().getDefaultMapForMoment());
    }

    public final String getReceiverBtnTextAfter() {
        String strReplace$default;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC576950MdG brand = platformAbility.getBrand();
        String str = this.receiverBtnTextAfter;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "时刻", "{social_brand}", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        return brand.getString(strReplace$default, platformAbility.getBrand().getDefaultMapForMoment());
    }

    public final String getReceiverBtnTextBefore() {
        String strReplace$default;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC576950MdG brand = platformAbility.getBrand();
        String str = this.receiverBtnTextBefore;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "时刻", "{social_brand}", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        return brand.getString(strReplace$default, platformAbility.getBrand().getDefaultMapForMoment());
    }

    public final String getReceiverSubTitle() {
        String strReplace$default;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC576950MdG brand = platformAbility.getBrand();
        String str = this.receiverSubTitle;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "时刻", "{social_brand}", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        return brand.getString(strReplace$default, platformAbility.getBrand().getDefaultMapForMoment());
    }

    public final String getReceiverTitle() {
        String strReplace$default;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC576950MdG brand = platformAbility.getBrand();
        String str = this.receiverTitle;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "时刻", "{social_brand}", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        return brand.getString(strReplace$default, platformAbility.getBrand().getDefaultMapForMoment());
    }

    public final String getSenderBtnText() {
        String strReplace$default;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC576950MdG brand = platformAbility.getBrand();
        String str = this.senderBtnText;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "时刻", "{social_brand}", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        return brand.getString(strReplace$default, platformAbility.getBrand().getDefaultMapForMoment());
    }

    public final String getSenderBtnTextAfter() {
        String strReplace$default;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC576950MdG brand = platformAbility.getBrand();
        String str = this.senderBtnTextAfter;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "时刻", "{social_brand}", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        return brand.getString(strReplace$default, platformAbility.getBrand().getDefaultMapForMoment());
    }

    public final String getSenderBtnTextBefore() {
        String strReplace$default;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC576950MdG brand = platformAbility.getBrand();
        String str = this.senderBtnTextBefore;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "时刻", "{social_brand}", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        return brand.getString(strReplace$default, platformAbility.getBrand().getDefaultMapForMoment());
    }

    public final String getSenderSubTitle() {
        String strReplace$default;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC576950MdG brand = platformAbility.getBrand();
        String str = this.senderSubTitle;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "时刻", "{social_brand}", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        return brand.getString(strReplace$default, platformAbility.getBrand().getDefaultMapForMoment());
    }

    public final String getSenderTitle() {
        String strReplace$default;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC576950MdG brand = platformAbility.getBrand();
        String str = this.senderTitle;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "时刻", "{social_brand}", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        return brand.getString(strReplace$default, platformAbility.getBrand().getDefaultMapForMoment());
    }

    public final void setReceiverBtnText(String str) {
        this.receiverBtnText = str;
    }

    public final void setReceiverBtnTextAfter(String str) {
        this.receiverBtnTextAfter = str;
    }

    public final void setReceiverBtnTextBefore(String str) {
        this.receiverBtnTextBefore = str;
    }

    public final void setReceiverCfSchema(String str) {
        this.receiverCfSchema = str;
    }

    public final void setReceiverSubTitle(String str) {
        this.receiverSubTitle = str;
    }

    public final void setReceiverTitle(String str) {
        this.receiverTitle = str;
    }

    public final void setSenderBtnText(String str) {
        this.senderBtnText = str;
    }

    public final void setSenderBtnTextAfter(String str) {
        this.senderBtnTextAfter = str;
    }

    public final void setSenderBtnTextBefore(String str) {
        this.senderBtnTextBefore = str;
    }

    public final void setSenderCfScheme(String str) {
        this.senderCfScheme = str;
    }

    public final void setSenderSubTitle(String str) {
        this.senderSubTitle = str;
    }

    public final void setSenderTitle(String str) {
        this.senderTitle = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        Context applicationContext = PlatformAbility.LIZIZ.getApplication().getApplicationContext();
        if (isApplyComplete()) {
            String string = applicationContext.getString(R.string.__res_0x7f111dcd);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (z) {
            if (z2) {
                String strLIZJ = ((C20549215Mh) IMCFConfigSetting.LIZIZ.getValue()).LIZJ();
                if (strLIZJ != null) {
                    return strLIZJ;
                }
                String string2 = applicationContext.getString(R.string.__res_0x7f114e6d);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            String strLIZIZ = ((C20549215Mh) IMCFConfigSetting.LIZIZ.getValue()).LIZIZ();
            if (strLIZIZ != null) {
                return strLIZIZ;
            }
            String string3 = applicationContext.getString(R.string.__res_0x7f117384);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        String strLIZLLL = ((C20549215Mh) IMCFConfigSetting.LIZIZ.getValue()).LIZLLL();
        if (strLIZLLL != null) {
            return strLIZLLL;
        }
        String string4 = applicationContext.getString(R.string.__res_0x7f110651);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }
}
