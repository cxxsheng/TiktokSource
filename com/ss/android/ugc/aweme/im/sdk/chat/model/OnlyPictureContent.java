package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1712290uYC;
import X.C1740710vI2;
import X.C1900090zR6;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;

/* loaded from: classes29.dex */
public class OnlyPictureContent extends BaseContent {
    public static String onlyPictureGint = "";

    @SerializedName("compress_path")
    public String compressPath;

    @SerializedName("cover_height")
    public int height;

    @SerializedName("mime")
    public String mime;

    @SerializedName("android_filter_min_version")
    public String minVersion;

    @SerializedName("local_path")
    public String picturePath;

    @SerializedName("send_raw")
    public boolean sendRaw;

    @SerializedName("resource_url")
    public UrlModel url;

    @SerializedName("cover_width")
    public int width;

    public String getCompressPath() {
        return this.compressPath;
    }

    public int getHeight() {
        return this.height;
    }

    public String getMime() {
        return this.mime;
    }

    public String getPicturePath() {
        return this.picturePath;
    }

    public UrlModel getUrl() {
        return this.url;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isSendRaw() {
        return this.sendRaw;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        super.getMsgHint();
        return onlyPictureGint;
    }

    public Long getMinVersion() {
        return Long.valueOf(BaseContent.safelyReturnLong(this.minVersion));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        Context contextLIZJ;
        if (TextUtils.isEmpty(onlyPictureGint) && (contextLIZJ = C1740710vI2.LIZJ()) != null) {
            onlyPictureGint = contextLIZJ.getString(R.string.__res_0x7f114976);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("pic");
        Bundle extras = sharePackageLIZ.getExtras();
        if (getUrl() != null) {
            extras.putSerializable("video_cover", getUrl());
        } else {
            UrlModel urlModel = new UrlModel();
            if (C1900090zR6.LJIILL(getPicturePath())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(getPicturePath());
                urlModel.setUri(StringBuilderCache.release(sb));
            } else {
                urlModel.setUri(getPicturePath());
            }
            extras.putSerializable("video_cover", urlModel);
        }
        extras.putInt("aweme_width", getWidth());
        extras.putInt("aweme_height", getHeight());
        return sharePackageLIZ;
    }

    public void setCompressPath(String str) {
        this.compressPath = str;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setMime(String str) {
        this.mime = str;
    }

    public void setPicturePath(String str) {
        this.picturePath = str;
    }

    public void setSendRaw(boolean z) {
        this.sendRaw = z;
    }

    public void setUrl(UrlModel urlModel) {
        this.url = urlModel;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public static OnlyPictureContent obtain(PhotoParam photoParam) {
        OnlyPictureContent onlyPictureContent = new OnlyPictureContent();
        onlyPictureContent.setPicturePath(MediaHelper.INSTANCE.getAvailableUploadPath(photoParam, 2));
        onlyPictureContent.setWidth(photoParam.getWidth());
        onlyPictureContent.setHeight(photoParam.getHeight());
        onlyPictureContent.setMime(photoParam.getMime());
        return onlyPictureContent;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        if (C1712290uYC.LIZ(this, Long.valueOf(this.createdAt)) && z) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114483);
            this.msgHint = string;
            return string;
        }
        return super.wrapMsgHint(z, z2, str, i, message);
    }
}
