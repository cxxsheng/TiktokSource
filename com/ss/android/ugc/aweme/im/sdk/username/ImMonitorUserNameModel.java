package com.ss.android.ugc.aweme.im.sdk.username;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ImMonitorUserNameModel implements Parcelable {
    public static final Parcelable.Creator<ImMonitorUserNameModel> CREATOR = new C445510HSg(ImMonitorUserNameModel.class);

    @SerializedName("im_user_name_sample_radio")
    public final float a;

    @SerializedName("im_user_name_type_rules")
    public final ImMonitorUserNameRuleModel b;

    @SerializedName("im_use_other_name_disable")
    public final List<String> c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImMonitorUserNameModel)) {
            return false;
        }
        ImMonitorUserNameModel imMonitorUserNameModel = (ImMonitorUserNameModel) obj;
        return Float.compare(this.a, imMonitorUserNameModel.a) == 0 && Intrinsics.areEqual(this.b, imMonitorUserNameModel.b) && Intrinsics.areEqual(this.c, imMonitorUserNameModel.c);
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.a) * 31;
        ImMonitorUserNameRuleModel imMonitorUserNameRuleModel = this.b;
        int iHashCode = (iFloatToIntBits + (imMonitorUserNameRuleModel == null ? 0 : imMonitorUserNameRuleModel.hashCode())) * 31;
        List<String> list = this.c;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImMonitorUserNameModel(radio=");
        sb.append(this.a);
        sb.append(", rules=");
        sb.append(this.b);
        sb.append(", degradedScenes=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.a);
        parcel.writeParcelable(this.b, i);
        parcel.writeStringList(this.c);
    }

    public final List<String> LIZ() {
        return this.c;
    }

    public final float LIZIZ() {
        return this.a;
    }

    public final ImMonitorUserNameRuleModel LIZJ() {
        return this.b;
    }

    public ImMonitorUserNameModel() {
        this(0.0f, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public ImMonitorUserNameModel(Parcel parcel) {
        this(0.0f, null, CollectionsKt__CollectionsKt.emptyList());
        this.a = parcel.readFloat();
        this.b = (ImMonitorUserNameRuleModel) parcel.readParcelable(ImMonitorUserNameRuleModel.class.getClassLoader());
        this.c = parcel.createStringArrayList();
    }

    public ImMonitorUserNameModel(float f, ImMonitorUserNameRuleModel imMonitorUserNameRuleModel, List<String> list) {
        this.a = f;
        this.b = imMonitorUserNameRuleModel;
        this.c = list;
    }
}
