package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class TopOnlineListFilterInfo extends BaseInfo {
    public static final Parcelable.Creator<TopOnlineListFilterInfo> CREATOR = new C445510HSg(TopOnlineListFilterInfo.class);

    @SerializedName("conversation_id")
    public String b;

    @SerializedName("conv_type")
    public int c;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String LIZJ() {
        return this.b;
    }

    public TopOnlineListFilterInfo() {
        this.c = 1;
    }

    public TopOnlineListFilterInfo(Parcel parcel) {
        super(parcel);
        this.c = 1;
        this.b = parcel.readString();
        this.c = parcel.readInt();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public final boolean LIZ(Object obj) {
        if (obj instanceof TopOnlineListFilterInfo) {
            TopOnlineListFilterInfo topOnlineListFilterInfo = (TopOnlineListFilterInfo) obj;
            if (Intrinsics.areEqual(this.b, topOnlineListFilterInfo.b) && this.c == topOnlineListFilterInfo.c) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public final boolean LIZIZ(Object obj) {
        if ((obj instanceof TopOnlineListFilterInfo) && Intrinsics.areEqual(this.b, ((TopOnlineListFilterInfo) obj).b)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
    }
}
