package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* loaded from: classes6.dex */
public final class ChatCallContent extends BaseContent {

    @SerializedName("camera_off")
    public int cameraOff;

    @SerializedName("voip_content")
    public String content;

    @SerializedName("voip_main_title")
    public String mainTitle;

    @SerializedName("voip_status")
    public int status;

    @SerializedName("voip_sub_title")
    public String subTitle;

    public final int getCameraOff() {
        return this.cameraOff;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getMainTitle() {
        return this.mainTitle;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String strValueOf = this.content;
        String str = this.mainTitle;
        if (str != null && str.length() != 0) {
            strValueOf = String.valueOf(this.mainTitle);
        }
        if (strValueOf == null) {
            return "";
        }
        return strValueOf;
    }

    public final String getSingleContentText() {
        if (!PlatformAbility.LIZIZ.getXrtcAwemeService().LJIIIIZZ()) {
            return this.content;
        }
        String str = this.mainTitle;
        if (str != null && str.length() != 0) {
            return this.mainTitle;
        }
        return this.content;
    }

    public final boolean isNewStyle() {
        String str;
        boolean z;
        String str2 = this.mainTitle;
        if (PlatformAbility.LIZIZ.getXrtcAwemeService().LJIIIIZZ()) {
            str = "";
        } else {
            str = this.subTitle;
        }
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && str != null && str.length() != 0) {
            IMLog.e("ChatCallContent", "isNewStyle true");
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isNewStyle false mainTitle:: ");
        sb.append(str2);
        sb.append(" ,subTitle: ");
        sb.append(str);
        IMLog.e("ChatCallContent", StringBuilderCache.release(sb));
        return false;
    }

    public final void setCameraOff(int i) {
        this.cameraOff = i;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setMainTitle(String str) {
        this.mainTitle = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }
}
