package com.ss.android.ugc.aweme.poi.model;

import X.C2221908gQ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiImageUploaderStruct implements Serializable {
    public static final C2221908gQ Companion = new Object() { // from class: X.08gQ
    };

    @SerializedName("avatar_thumb")
    public final PoiImageUrlModel avatar;

    @SerializedName("sec_uid")
    public final String secUid;

    @SerializedName("type")
    public final int type;

    @SerializedName("uid")
    public final String uid;

    @SerializedName("uploader_name")
    public final String uploaderName;

    public final PoiImageUploaderStruct copy(String str, int i, PoiImageUrlModel poiImageUrlModel, String str2, String str3) {
        return new PoiImageUploaderStruct(str, i, poiImageUrlModel, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiImageUploaderStruct)) {
            return false;
        }
        PoiImageUploaderStruct poiImageUploaderStruct = (PoiImageUploaderStruct) obj;
        return Intrinsics.areEqual(this.uploaderName, poiImageUploaderStruct.uploaderName) && this.type == poiImageUploaderStruct.type && Intrinsics.areEqual(this.avatar, poiImageUploaderStruct.avatar) && Intrinsics.areEqual(this.uid, poiImageUploaderStruct.uid) && Intrinsics.areEqual(this.secUid, poiImageUploaderStruct.secUid);
    }

    public int hashCode() {
        String str = this.uploaderName;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.type) * 31;
        PoiImageUrlModel poiImageUrlModel = this.avatar;
        int iHashCode2 = (iHashCode + (poiImageUrlModel == null ? 0 : poiImageUrlModel.hashCode())) * 31;
        String str2 = this.uid;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.secUid;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiImageUploaderStruct(uploaderName=");
        sb.append(this.uploaderName);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", avatar=");
        sb.append(this.avatar);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiImageUrlModel getAvatar() {
        return this.avatar;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getUploaderName() {
        return this.uploaderName;
    }

    public PoiImageUploaderStruct() {
        this(null, 0, null, null, null);
    }

    public PoiImageUploaderStruct(String str, int i, PoiImageUrlModel poiImageUrlModel, String str2, String str3) {
        this.uploaderName = str;
        this.type = i;
        this.avatar = poiImageUrlModel;
        this.uid = str2;
        this.secUid = str3;
    }
}
