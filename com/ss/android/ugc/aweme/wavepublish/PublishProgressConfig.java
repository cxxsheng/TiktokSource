package com.ss.android.ugc.aweme.wavepublish;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class PublishProgressConfig {

    @SerializedName("auth_key")
    public final int authKey;

    @SerializedName("auth_key_xi_gua")
    public final int authKeyXiGua;
    public final int compile;

    @SerializedName("cover_crop_upload")
    public final int coverCropUpload;

    @SerializedName("cover_edit_upload")
    public int coverEditUpload;

    @SerializedName("cover_text_upload")
    public final int coverTextUpload;

    @SerializedName("create_aweme")
    public final int createAweme;
    public final int upload;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.compile), Integer.valueOf(this.authKey), Integer.valueOf(this.authKeyXiGua), Integer.valueOf(this.upload), Integer.valueOf(this.coverCropUpload), Integer.valueOf(this.coverTextUpload), Integer.valueOf(this.coverEditUpload), Integer.valueOf(this.createAweme)};
    }

    public final PublishProgressConfig copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        return new PublishProgressConfig(i, i2, i3, i4, i5, i6, i7, i8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PublishProgressConfig) {
            return CheckNpe.checkEqual(((PublishProgressConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PublishProgressConfig:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getAuthKey() {
        return this.authKey;
    }

    public final int getAuthKeyXiGua() {
        return this.authKeyXiGua;
    }

    public final int getCompile() {
        return this.compile;
    }

    public final int getCoverCropUpload() {
        return this.coverCropUpload;
    }

    public final int getCoverEditUpload() {
        return this.coverEditUpload;
    }

    public final int getCoverTextUpload() {
        return this.coverTextUpload;
    }

    public final int getCreateAweme() {
        return this.createAweme;
    }

    public final int getUpload() {
        return this.upload;
    }

    public PublishProgressConfig() {
        this(59, 1, 61, 36, 1, 1, 1, 1);
    }

    public final void setCoverEditUpload(int i) {
        this.coverEditUpload = i;
    }

    public PublishProgressConfig(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.compile = i;
        this.authKey = i2;
        this.authKeyXiGua = i3;
        this.upload = i4;
        this.coverCropUpload = i5;
        this.coverTextUpload = i6;
        this.coverEditUpload = i7;
        this.createAweme = i8;
    }
}
