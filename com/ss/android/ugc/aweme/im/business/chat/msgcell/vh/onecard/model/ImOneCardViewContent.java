package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.onecard.model;

import X.C1709480uTf;
import X.C1740710vI2;
import X.C576750Mcw;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABContentParseOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ImOneCardViewContent extends BaseContent {

    @SerializedName("app_key")
    public String appKey;

    @SerializedName("push_detail")
    public String pushDetail;
    public String validHint;

    @SerializedName("id")
    public String id = "";

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description = "";

    @SerializedName("schema")
    public String schema = "";

    @SerializedName("width")
    public String width = "";

    @SerializedName("height")
    public String height = "";

    public final String getAppKey() {
        return this.appKey;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPushDetail() {
        return this.pushDetail;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getValidHint() {
        return this.validHint;
    }

    public final String getWidth() {
        return this.width;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (ABContentParseOptExperiment.LIZ() && !TextUtils.isEmpty(this.validHint)) {
            String str = this.validHint;
            if (str == null) {
                return "";
            }
            return str;
        }
        if (getType() == 8800) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141e6, this.description);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String str2 = this.description;
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final void setAppKey(String str) {
        this.appKey = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setHeight(String str) {
        this.height = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setValidHint(String str) {
        this.validHint = str;
    }

    public final void setWidth(String str) {
        this.width = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent fillContent(Message message) {
        if (message != null && !C1709480uTf.LIZIZ(this)) {
            this.validHint = C576750Mcw.LIZ(message).getText();
        }
        super.fillContent(message);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        if (ABContentParseOptExperiment.LIZ() && !TextUtils.isEmpty(this.validHint)) {
            String str2 = this.validHint;
            if (str2 == null) {
                return "";
            }
            return str2;
        }
        if (z2 && z) {
            if (getType() == 8800) {
                String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141e7, this.description);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String str3 = this.description;
            if (str3 == null) {
                return "";
            }
            return str3;
        }
        String strWrapMsgHint = super.wrapMsgHint(z, z2, str, i, message);
        Intrinsics.checkNotNullExpressionValue(strWrapMsgHint, "wrapMsgHint(...)");
        return strWrapMsgHint;
    }
}
