package com.ss.android.ugc.aweme.im.service.model;

import X.C19912912ou;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ImageUploadLogParams implements Serializable, Parcelable {
    public static final Parcelable.Creator<ImageUploadLogParams> CREATOR = new C445510HSg(ImageUploadLogParams.class);
    public String enterFrom;
    public final String enterMethod;
    public final Map<String, String> mobParams;
    public final Map<String, String> sendMessageMobParams;
    public final Map<String, String> sendMessageResponseMobParams;
    public String uploadMethod;
    public final long userPressTime;

    public final ImageUploadLogParams copy(String uploadMethod, String enterMethod, String str, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        Intrinsics.checkNotNullParameter(uploadMethod, "uploadMethod");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return new ImageUploadLogParams(uploadMethod, enterMethod, str, map, map2, map3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageUploadLogParams)) {
            return false;
        }
        ImageUploadLogParams imageUploadLogParams = (ImageUploadLogParams) obj;
        return Intrinsics.areEqual(this.uploadMethod, imageUploadLogParams.uploadMethod) && Intrinsics.areEqual(this.enterMethod, imageUploadLogParams.enterMethod) && Intrinsics.areEqual(this.enterFrom, imageUploadLogParams.enterFrom) && Intrinsics.areEqual(this.mobParams, imageUploadLogParams.mobParams) && Intrinsics.areEqual(this.sendMessageMobParams, imageUploadLogParams.sendMessageMobParams) && Intrinsics.areEqual(this.sendMessageResponseMobParams, imageUploadLogParams.sendMessageResponseMobParams);
    }

    public int hashCode() {
        int iHashCode = ((this.uploadMethod.hashCode() * 31) + this.enterMethod.hashCode()) * 31;
        String str = this.enterFrom;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.mobParams;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.sendMessageMobParams;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.sendMessageResponseMobParams;
        return iHashCode4 + (map3 != null ? map3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageUploadLogParams(uploadMethod=");
        sb.append(this.uploadMethod);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", mobParams=");
        sb.append(this.mobParams);
        sb.append(", sendMessageMobParams=");
        sb.append(this.sendMessageMobParams);
        sb.append(", sendMessageResponseMobParams=");
        sb.append(this.sendMessageResponseMobParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uploadMethod);
        parcel.writeString(this.enterMethod);
        parcel.writeString(this.enterFrom);
        parcel.writeMap(this.mobParams);
        parcel.writeMap(this.sendMessageMobParams);
        parcel.writeMap(this.sendMessageResponseMobParams);
        parcel.writeLong(this.userPressTime);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Map<String, String> getMobParams() {
        return this.mobParams;
    }

    public final Map<String, String> getSendMessageMobParams() {
        return this.sendMessageMobParams;
    }

    public final Map<String, String> getSendMessageResponseMobParams() {
        return this.sendMessageResponseMobParams;
    }

    public final String getUploadMethod() {
        return this.uploadMethod;
    }

    public final long getUserPressTime() {
        return this.userPressTime;
    }

    public ImageUploadLogParams() {
        this("", "", null, null, null, null);
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setUploadMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uploadMethod = str;
    }

    public ImageUploadLogParams(Parcel parcel) {
        this("", "", null, null, null, null);
        this.uploadMethod = parcel.readString();
        this.enterMethod = parcel.readString();
        this.enterFrom = parcel.readString();
        this.mobParams = parcel.readHashMap(ImageUploadLogParams.class.getClassLoader());
        this.sendMessageMobParams = parcel.readHashMap(ImageUploadLogParams.class.getClassLoader());
        this.sendMessageResponseMobParams = parcel.readHashMap(ImageUploadLogParams.class.getClassLoader());
        this.userPressTime = parcel.readLong();
    }

    public ImageUploadLogParams(String uploadMethod, String enterMethod, String str, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        Intrinsics.checkNotNullParameter(uploadMethod, "uploadMethod");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.uploadMethod = uploadMethod;
        this.enterMethod = enterMethod;
        this.enterFrom = str;
        this.mobParams = map;
        this.sendMessageMobParams = map2;
        this.sendMessageResponseMobParams = map3;
        this.userPressTime = C19912912ou.LIZ();
    }
}
