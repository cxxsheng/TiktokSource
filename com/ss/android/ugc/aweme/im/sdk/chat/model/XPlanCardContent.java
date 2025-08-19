package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0FEA;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class XPlanCardContent extends BaseContent {

    @SerializedName("event")
    public EventMode event;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("installed_desc")
    public String installedDesc = "";

    @SerializedName("uninstall_desc")
    public String unInstallDesc = "";

    @SerializedName("source_title")
    public String sourceTitle = "";

    @SerializedName("hint")
    public String hint = "";

    public final EventMode getEvent() {
        return this.event;
    }

    public final String getHint() {
        return this.hint;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getInstalledDesc() {
        return this.installedDesc;
    }

    public final String getSourceTitle() {
        return this.sourceTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUnInstallDesc() {
        return this.unInstallDesc;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        String strLIZ;
        if (TextUtils.isEmpty(this.hint)) {
            strLIZ = C0FEA.LIZ(R.string.__res_0x7f114d40);
        } else {
            strLIZ = this.hint;
            Intrinsics.checkNotNull(strLIZ);
        }
        this.msgHint = strLIZ;
    }

    public final void setEvent(EventMode eventMode) {
        this.event = eventMode;
    }

    public final void setHint(String str) {
        this.hint = str;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setInstalledDesc(String str) {
        this.installedDesc = str;
    }

    public final void setSourceTitle(String str) {
        this.sourceTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUnInstallDesc(String str) {
        this.unInstallDesc = str;
    }
}
