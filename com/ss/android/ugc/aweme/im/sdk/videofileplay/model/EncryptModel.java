package com.ss.android.ugc.aweme.im.sdk.videofileplay.model;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EncryptModel implements Serializable {

    @SerializedName("backup_url")
    public String backup_url;

    @SerializedName("data_size")
    public long dataSize;

    @SerializedName("expire_time")
    public long expire_time;

    @SerializedName("main_url")
    public String main_url;

    @SerializedName("new_transcode_type")
    public boolean newTranscodeType;

    @SerializedName("skey")
    public String skey;

    public final EncryptModel copy(String str, String str2, long j, long j2, boolean z, String str3) {
        return new EncryptModel(str, str2, j, j2, z, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EncryptModel)) {
            return false;
        }
        EncryptModel encryptModel = (EncryptModel) obj;
        return Intrinsics.areEqual(this.main_url, encryptModel.main_url) && Intrinsics.areEqual(this.backup_url, encryptModel.backup_url) && this.expire_time == encryptModel.expire_time && this.dataSize == encryptModel.dataSize && this.newTranscodeType == encryptModel.newTranscodeType && Intrinsics.areEqual(this.skey, encryptModel.skey);
    }

    public int hashCode() {
        String str = this.main_url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backup_url;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.expire_time;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.dataSize;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.newTranscodeType ? 1231 : 1237)) * 31;
        String str3 = this.skey;
        return i2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EncryptModel(main_url=");
        sb.append(this.main_url);
        sb.append(", backup_url=");
        sb.append(this.backup_url);
        sb.append(", expire_time=");
        sb.append(this.expire_time);
        sb.append(", dataSize=");
        sb.append(this.dataSize);
        sb.append(", newTranscodeType=");
        sb.append(this.newTranscodeType);
        sb.append(", skey=");
        sb.append(this.skey);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackup_url() {
        return this.backup_url;
    }

    public final long getDataSize() {
        return this.dataSize;
    }

    public final long getExpire_time() {
        return this.expire_time;
    }

    public final String getMain_url() {
        return this.main_url;
    }

    public final boolean getNewTranscodeType() {
        return this.newTranscodeType;
    }

    public final String getSkey() {
        return this.skey;
    }

    public final boolean isNewTranscodeType() {
        return this.newTranscodeType;
    }

    public EncryptModel() {
        this("", "", 0L, 0L, false, null);
    }

    public final String getPlayUrl() {
        String str;
        if (TextUtils.isEmpty(this.main_url)) {
            str = this.backup_url;
            if (str == null) {
                return "";
            }
        } else {
            str = this.main_url;
            if (str == null) {
                return "";
            }
        }
        return str;
    }

    public final boolean isExpired() {
        if (System.currentTimeMillis() > this.expire_time * 1000) {
            return true;
        }
        return false;
    }

    public final void setBackup_url(String str) {
        this.backup_url = str;
    }

    public final void setDataSize(long j) {
        this.dataSize = j;
    }

    public final void setExpire_time(long j) {
        this.expire_time = j;
    }

    public final void setMain_url(String str) {
        this.main_url = str;
    }

    public final void setNewTranscodeType(boolean z) {
        this.newTranscodeType = z;
    }

    public final void setSkey(String str) {
        this.skey = str;
    }

    public final String getAvaliableSkey(String str) {
        if (isNewTranscodeType()) {
            return this.skey;
        }
        return str;
    }

    public EncryptModel(String str, String str2, long j, long j2, boolean z, String str3) {
        this.main_url = str;
        this.backup_url = str2;
        this.expire_time = j;
        this.dataSize = j2;
        this.newTranscodeType = z;
        this.skey = str3;
    }
}
