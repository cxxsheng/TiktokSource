package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes40.dex */
public class UploadAuthKeyConfigV2 implements Serializable {

    @SerializedName("inner_image_config")
    public UploadConfigV2 innerImageConfig;

    @SerializedName("public_file_config")
    public UploadConfigV2 publicFileConfig;

    @SerializedName("public_image_config")
    public UploadConfigV2 publicImageConfig;

    @SerializedName("public_image_config_v2")
    public UploadConfigV2 publicImageConfigV2;

    public int getEncryptActionType(int i) {
        return i == 0 ? 0 : 1;
    }

    public UploadConfigV2 getInnerImageConfig() {
        return this.innerImageConfig;
    }

    public UploadConfigV2 getPublicFileConfig() {
        return this.publicFileConfig;
    }

    public UploadConfigV2 getPublicImageConfig() {
        return this.publicImageConfig;
    }

    public UploadConfigV2 getPublicImageConfigV2() {
        return this.publicImageConfigV2;
    }

    public void setInnerImageConfig(UploadConfigV2 uploadConfigV2) {
        this.innerImageConfig = uploadConfigV2;
    }

    public void setPublicImageConfig(UploadConfigV2 uploadConfigV2) {
        this.publicImageConfig = uploadConfigV2;
    }

    public void setPublicImageConfigV2(UploadConfigV2 uploadConfigV2) {
        this.publicImageConfigV2 = uploadConfigV2;
    }

    public UploadConfigV2 getUploadImageConfig(int i) {
        if (i == 0) {
            return getInnerImageConfig();
        }
        return getPublicImageConfig();
    }
}
