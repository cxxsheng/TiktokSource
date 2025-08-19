package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0FEA;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes6.dex */
public final class ChatWallpaperCardContent extends BaseContent {

    @SerializedName("resource_url")
    public EncryptUrlModel encryptUrlModel;

    @SerializedName("object_desc")
    public String objectDesc;
    public transient String picturePath;

    @SerializedName("subject_desc")
    public String subjectDesc;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final EncryptUrlModel getEncryptUrlModel() {
        return this.encryptUrlModel;
    }

    public final String getObjectDesc() {
        return this.objectDesc;
    }

    public final String getPicturePath() {
        return this.picturePath;
    }

    public final String getSubjectDesc() {
        return this.subjectDesc;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        return C0FEA.LIZ(R.string.__res_0x7f113cf4);
    }

    public final void setEncryptUrlModel(EncryptUrlModel encryptUrlModel) {
        this.encryptUrlModel = encryptUrlModel;
    }

    public final void setObjectDesc(String str) {
        this.objectDesc = str;
    }

    public final void setPicturePath(String str) {
        this.picturePath = str;
    }

    public final void setSubjectDesc(String str) {
        this.subjectDesc = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final String getPicturePath(Message message) {
        if (!TextUtils.isEmpty(this.picturePath)) {
            return this.picturePath;
        }
        if (message != null) {
            return message.getLocalExt().get("ext_picture_local_path");
        }
        return null;
    }
}
