package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import X.C404380Fmb;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.CustomParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.SceneParam;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SceneParam implements Parcelable, Serializable {
    public static final Parcelable.Creator<SceneParam> CREATOR = new Parcelable.Creator<SceneParam>() { // from class: X.0FmF
        @Override // android.os.Parcelable.Creator
        public final SceneParam[] newArray(int i) {
            return new SceneParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SceneParam createFromParcel(Parcel parcel) {
            CustomParams customParamsCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                customParamsCreateFromParcel = null;
            } else {
                customParamsCreateFromParcel = CustomParams.CREATOR.createFromParcel(parcel);
            }
            return new SceneParam(string, string2, customParamsCreateFromParcel);
        }
    };

    @SerializedName("biz_type")
    public final String bizType;

    @SerializedName("custom_params")
    public final CustomParams customParams;

    @SerializedName("step_name")
    public final String stepName;

    public final SceneParam copy(String str, String str2, CustomParams customParams) {
        return new SceneParam(str, str2, customParams);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SceneParam)) {
            return false;
        }
        SceneParam sceneParam = (SceneParam) obj;
        return Intrinsics.areEqual(this.bizType, sceneParam.bizType) && Intrinsics.areEqual(this.stepName, sceneParam.stepName) && Intrinsics.areEqual(this.customParams, sceneParam.customParams);
    }

    public int hashCode() {
        String str = this.bizType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.stepName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CustomParams customParams = this.customParams;
        return iHashCode2 + (customParams != null ? customParams.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneParam(bizType=");
        sb.append(this.bizType);
        sb.append(", stepName=");
        sb.append(this.stepName);
        sb.append(", customParams=");
        sb.append(this.customParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.bizType);
        dest.writeString(this.stepName);
        CustomParams customParams = this.customParams;
        if (customParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            customParams.writeToParcel(dest, i);
        }
    }

    public final String getBizType() {
        return this.bizType;
    }

    public final String getBizTypeImpl() {
        return this.bizType;
    }

    public final CustomParams getCustomParamsImpl() {
        return this.customParams;
    }

    public final String getStepName() {
        return this.stepName;
    }

    public final String getStepNameImpl() {
        return this.stepName;
    }

    public SceneParam() {
        this((String) null, (String) null, (CustomParams) null);
    }

    public final Map<String, Object> getCustomParams() {
        return C404380Fmb.LIZIZ(this.customParams);
    }

    public SceneParam(String str, String str2, CustomParams customParams) {
        this.bizType = str;
        this.stepName = str2;
        this.customParams = customParams;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SceneParam(String str, String str2, Map<String, ? extends Object> map) {
        Object obj;
        String str3;
        Object obj2;
        Object obj3;
        String str4;
        Object obj4;
        Map map2;
        Object obj5;
        String str5;
        Object obj6;
        String str6;
        Object obj7;
        String str7;
        Object obj8;
        Boolean bool;
        str = str == null ? "" : str;
        str2 = str2 == null ? "" : str2;
        if (map != null) {
            obj = map.get("new_interaction");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str3 = (String) obj;
        } else {
            str3 = null;
        }
        if (map != null) {
            obj2 = map.get("use_binary");
        } else {
            obj2 = null;
        }
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        Boolean boolValueOf = Boolean.valueOf(((Boolean) obj2).booleanValue());
        if (map != null) {
            obj3 = map.get("biz_from");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof String) {
            str4 = (String) obj3;
        } else {
            str4 = null;
        }
        if (map != null) {
            obj4 = map.get("biz_callback_args");
        } else {
            obj4 = null;
        }
        if (obj4 instanceof Map) {
            map2 = (Map) obj4;
        } else {
            map2 = null;
        }
        if (map != null) {
            obj5 = map.get("multi_portrait");
        } else {
            obj5 = null;
        }
        if (obj5 instanceof String) {
            str5 = (String) obj5;
        } else {
            str5 = null;
        }
        if (map != null) {
            obj6 = map.get("retry_scene");
        } else {
            obj6 = null;
        }
        if (obj6 instanceof String) {
            str6 = (String) obj6;
        } else {
            str6 = null;
        }
        if (map != null) {
            obj7 = map.get("failed_task_id");
        } else {
            obj7 = null;
        }
        if (obj7 instanceof String) {
            str7 = (String) obj7;
        } else {
            str7 = null;
        }
        if (map != null) {
            obj8 = map.get("with_generate_model");
        } else {
            obj8 = null;
        }
        if (obj8 instanceof Boolean) {
            bool = (Boolean) obj8;
        } else {
            bool = null;
        }
        this(str, str2, new CustomParams(str3, boolValueOf, str4, map2, str5, str6, str7, bool));
    }
}
