package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiPatchStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiPatchStruct> CREATOR = new C445510HSg(PoiPatchStruct.class);

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extraStr;

    @SerializedName("item_patch_poi_prompt_mark")
    public int poiPromptMark;

    public PoiPatchStruct(Parcel parcel) {
        this.poiPromptMark = parcel.readInt();
        this.extraStr = parcel.readString();
    }

    public final PoiPatchStruct copy(int i, String str) {
        return new PoiPatchStruct(i, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiPatchStruct)) {
            return false;
        }
        PoiPatchStruct poiPatchStruct = (PoiPatchStruct) obj;
        return this.poiPromptMark == poiPatchStruct.poiPromptMark && Intrinsics.areEqual(this.extraStr, poiPatchStruct.extraStr);
    }

    public int hashCode() {
        int i = this.poiPromptMark * 31;
        String str = this.extraStr;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiPatchStruct(poiPromptMark=");
        sb.append(this.poiPromptMark);
        sb.append(", extraStr=");
        sb.append(this.extraStr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.poiPromptMark);
        parcel.writeString(this.extraStr);
    }

    public final String getExtraStr() {
        return this.extraStr;
    }

    public final int getPoiPromptMark() {
        return this.poiPromptMark;
    }

    public final boolean canShowTips() {
        if (this.poiPromptMark == 1) {
            return true;
        }
        return false;
    }

    public final boolean isShowByOperator() {
        if (this.poiPromptMark == 2) {
            return true;
        }
        return false;
    }

    public final void setExtraStr(String str) {
        this.extraStr = str;
    }

    public final void setPoiPromptMark(int i) {
        this.poiPromptMark = i;
    }

    public PoiPatchStruct(int i, String str) {
        this.poiPromptMark = i;
        this.extraStr = str;
    }
}
