package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.CustomParams;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CustomParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<CustomParams> CREATOR = new Parcelable.Creator<CustomParams>() { // from class: X.0FmE
        @Override // android.os.Parcelable.Creator
        public final CustomParams[] newArray(int i) {
            return new CustomParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CustomParams createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            LinkedHashMap linkedHashMap;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            boolean z2 = true;
            Boolean boolValueOf2 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(parcel.readString(), parcel.readSerializable());
                }
            }
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            return new CustomParams(string, boolValueOf, string2, linkedHashMap, string3, string4, string5, boolValueOf2);
        }
    };

    @SerializedName("biz_callback_args")
    public final Map<String, Serializable> bizCallbackArgs;

    @SerializedName("biz_from")
    public final String bizFrom;

    @SerializedName("failed_task_id")
    public String failedTaskId;

    @SerializedName("multi_portrait")
    public final String multiPortrait;

    @SerializedName("new_interaction")
    public final String newInteraction;

    @SerializedName("retry_scene")
    public String retryScene;

    @SerializedName("use_binary")
    public final Boolean useBinary;

    @SerializedName("with_generate_model")
    public Boolean withGenerateModel;

    public final CustomParams copy(String str, Boolean bool, String str2, Map<String, ? extends Serializable> map, String str3, String str4, String str5, Boolean bool2) {
        return new CustomParams(str, bool, str2, map, str3, str4, str5, bool2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomParams)) {
            return false;
        }
        CustomParams customParams = (CustomParams) obj;
        return Intrinsics.areEqual(this.newInteraction, customParams.newInteraction) && Intrinsics.areEqual(this.useBinary, customParams.useBinary) && Intrinsics.areEqual(this.bizFrom, customParams.bizFrom) && Intrinsics.areEqual(this.bizCallbackArgs, customParams.bizCallbackArgs) && Intrinsics.areEqual(this.multiPortrait, customParams.multiPortrait) && Intrinsics.areEqual(this.retryScene, customParams.retryScene) && Intrinsics.areEqual(this.failedTaskId, customParams.failedTaskId) && Intrinsics.areEqual(this.withGenerateModel, customParams.withGenerateModel);
    }

    public int hashCode() {
        String str = this.newInteraction;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.useBinary;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.bizFrom;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Serializable> map = this.bizCallbackArgs;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.multiPortrait;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.retryScene;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.failedTaskId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool2 = this.withGenerateModel;
        return iHashCode7 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomParams(newInteraction=");
        sb.append(this.newInteraction);
        sb.append(", useBinary=");
        sb.append(this.useBinary);
        sb.append(", bizFrom=");
        sb.append(this.bizFrom);
        sb.append(", bizCallbackArgs=");
        sb.append(this.bizCallbackArgs);
        sb.append(", multiPortrait=");
        sb.append(this.multiPortrait);
        sb.append(", retryScene=");
        sb.append(this.retryScene);
        sb.append(", failedTaskId=");
        sb.append(this.failedTaskId);
        sb.append(", withGenerateModel=");
        sb.append(this.withGenerateModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.newInteraction);
        Boolean bool = this.useBinary;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.bizFrom);
        Map<String, Serializable> map = this.bizCallbackArgs;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, Serializable> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeSerializable(entry.getValue());
            }
        }
        dest.writeString(this.multiPortrait);
        dest.writeString(this.retryScene);
        dest.writeString(this.failedTaskId);
        Boolean bool2 = this.withGenerateModel;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    public final Map<String, Serializable> getBizCallbackArgs() {
        return this.bizCallbackArgs;
    }

    public final String getBizFrom() {
        return this.bizFrom;
    }

    public final String getFailedTaskId() {
        return this.failedTaskId;
    }

    public final String getMultiPortrait() {
        return this.multiPortrait;
    }

    public final String getNewInteraction() {
        return this.newInteraction;
    }

    public final String getRetryScene() {
        return this.retryScene;
    }

    public final Boolean getUseBinary() {
        return this.useBinary;
    }

    public final Boolean getWithGenerateModel() {
        return this.withGenerateModel;
    }

    public CustomParams() {
        this("false", Boolean.FALSE, null, null, "false", null, null, null);
    }

    public final void setFailedTaskId(String str) {
        this.failedTaskId = str;
    }

    public final void setRetryScene(String str) {
        this.retryScene = str;
    }

    public final void setWithGenerateModel(Boolean bool) {
        this.withGenerateModel = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CustomParams(String str, Boolean bool, String str2, Map<String, ? extends Serializable> map, String str3, String str4, String str5, Boolean bool2) {
        this.newInteraction = str;
        this.useBinary = bool;
        this.bizFrom = str2;
        this.bizCallbackArgs = map;
        this.multiPortrait = str3;
        this.retryScene = str4;
        this.failedTaskId = str5;
        this.withGenerateModel = bool2;
    }
}
