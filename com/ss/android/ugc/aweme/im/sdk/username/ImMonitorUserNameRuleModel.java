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
public final class ImMonitorUserNameRuleModel implements Parcelable {
    public static final Parcelable.Creator<ImMonitorUserNameRuleModel> CREATOR = new C445510HSg(ImMonitorUserNameRuleModel.class);

    @SerializedName("just_nick_name")
    public final List<String> a;

    @SerializedName("just_remark_and_nick_name")
    public final List<String> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImMonitorUserNameRuleModel)) {
            return false;
        }
        ImMonitorUserNameRuleModel imMonitorUserNameRuleModel = (ImMonitorUserNameRuleModel) obj;
        return Intrinsics.areEqual(this.a, imMonitorUserNameRuleModel.a) && Intrinsics.areEqual(this.b, imMonitorUserNameRuleModel.b);
    }

    public final int hashCode() {
        List<String> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImMonitorUserNameRuleModel(onlyCanUseOriginalNameSceneList=");
        sb.append(this.a);
        sb.append(", cannotUseGroupNameSceneList=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.a);
        parcel.writeStringList(this.b);
    }

    public final List<String> LIZ() {
        return this.b;
    }

    public final List<String> LIZIZ() {
        return this.a;
    }

    public ImMonitorUserNameRuleModel() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public ImMonitorUserNameRuleModel(Parcel parcel) {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        this.a = parcel.createStringArrayList();
        this.b = parcel.createStringArrayList();
    }

    public ImMonitorUserNameRuleModel(List<String> list, List<String> list2) {
        this.a = list;
        this.b = list2;
    }
}
