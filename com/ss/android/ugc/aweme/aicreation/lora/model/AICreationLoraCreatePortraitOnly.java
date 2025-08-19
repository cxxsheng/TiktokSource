package com.ss.android.ugc.aweme.aicreation.lora.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationLoraCreatePortraitOnly implements Parcelable {
    public static final Parcelable.Creator<AICreationLoraCreatePortraitOnly> CREATOR = new Parcelable.Creator<AICreationLoraCreatePortraitOnly>() { // from class: X.0GPR
        @Override // android.os.Parcelable.Creator
        public final AICreationLoraCreatePortraitOnly[] newArray(int i) {
            return new AICreationLoraCreatePortraitOnly[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationLoraCreatePortraitOnly createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new AICreationLoraCreatePortraitOnly(z, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (IAIGCLoraService.Business) parcel.readParcelable(AICreationLoraCreatePortraitOnly.class.getClassLoader()), parcel.readString());
        }
    };
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final IAIGCLoraService.Business f;
    public final String g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationLoraCreatePortraitOnly)) {
            return false;
        }
        AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnly = (AICreationLoraCreatePortraitOnly) obj;
        return this.a == aICreationLoraCreatePortraitOnly.a && Intrinsics.areEqual(this.b, aICreationLoraCreatePortraitOnly.b) && Intrinsics.areEqual(this.c, aICreationLoraCreatePortraitOnly.c) && Intrinsics.areEqual(this.d, aICreationLoraCreatePortraitOnly.d) && Intrinsics.areEqual(this.e, aICreationLoraCreatePortraitOnly.e) && this.f == aICreationLoraCreatePortraitOnly.f && Intrinsics.areEqual(this.g, aICreationLoraCreatePortraitOnly.g);
    }

    public final int hashCode() {
        int iHashCode = (((this.a ? 1231 : 1237) * 31) + this.b.hashCode()) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        IAIGCLoraService.Business business = this.f;
        int iHashCode5 = (iHashCode4 + (business == null ? 0 : business.hashCode())) * 31;
        String str4 = this.g;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationLoraCreatePortraitOnly(resetModel=");
        sb.append(this.a);
        sb.append(", shootWay=");
        sb.append(this.b);
        sb.append(", enterFrom=");
        sb.append(this.c);
        sb.append(", finishBtnText=");
        sb.append(this.d);
        sb.append(", callbackKey=");
        sb.append(this.e);
        sb.append(", businessScene=");
        sb.append(this.f);
        sb.append(", retryFromModelId=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a ? 1 : 0);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeParcelable(this.f, i);
        dest.writeString(this.g);
    }

    public AICreationLoraCreatePortraitOnly(boolean z, String shootWay, String str, String str2, String str3, IAIGCLoraService.Business business, String str4) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.a = z;
        this.b = shootWay;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = business;
        this.g = str4;
    }

    public /* synthetic */ AICreationLoraCreatePortraitOnly(boolean z, String str, String str2, String str3, String str4, IAIGCLoraService.Business business, int i) {
        this(z, str, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : business, (String) null);
    }
}
