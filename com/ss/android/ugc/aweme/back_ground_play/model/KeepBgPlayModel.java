package com.ss.android.ugc.aweme.back_ground_play.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.back_ground_play.model.BgPlayAbilityConfig;
import com.ss.android.ugc.aweme.back_ground_play.model.KeepBgPlayModel;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class KeepBgPlayModel implements Parcelable {
    public static final Parcelable.Creator<KeepBgPlayModel> CREATOR = new Parcelable.Creator<KeepBgPlayModel>() { // from class: X.13vI
        @Override // android.os.Parcelable.Creator
        public final KeepBgPlayModel[] newArray(int i) {
            return new KeepBgPlayModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final KeepBgPlayModel createFromParcel(Parcel parcel) {
            BgPlayAbilityConfig bgPlayAbilityConfigCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i = parcel.readInt();
            UrlModel urlModel = (UrlModel) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                bgPlayAbilityConfigCreateFromParcel = null;
            } else {
                bgPlayAbilityConfigCreateFromParcel = BgPlayAbilityConfig.CREATOR.createFromParcel(parcel);
            }
            return new KeepBgPlayModel(string, string2, string3, string4, i, urlModel, bgPlayAbilityConfigCreateFromParcel);
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final UrlModel f;
    public final BgPlayAbilityConfig g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeepBgPlayModel)) {
            return false;
        }
        KeepBgPlayModel keepBgPlayModel = (KeepBgPlayModel) obj;
        return Intrinsics.areEqual(this.a, keepBgPlayModel.a) && Intrinsics.areEqual(this.b, keepBgPlayModel.b) && Intrinsics.areEqual(this.c, keepBgPlayModel.c) && Intrinsics.areEqual(this.d, keepBgPlayModel.d) && this.e == keepBgPlayModel.e && Intrinsics.areEqual(this.f, keepBgPlayModel.f) && Intrinsics.areEqual(this.g, keepBgPlayModel.g);
    }

    public final int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        String str = this.d;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.e) * 31;
        UrlModel urlModel = this.f;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        BgPlayAbilityConfig bgPlayAbilityConfig = this.g;
        return iHashCode3 + (bgPlayAbilityConfig != null ? bgPlayAbilityConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeepBgPlayModel(aid=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", desc=");
        sb.append(this.c);
        sb.append(", coverImage=");
        sb.append(this.d);
        sb.append(", duration=");
        sb.append(this.e);
        sb.append(", originCover=");
        sb.append(this.f);
        sb.append(", bgPlayAbilityConfig=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeInt(this.e);
        dest.writeSerializable(this.f);
        BgPlayAbilityConfig bgPlayAbilityConfig = this.g;
        if (bgPlayAbilityConfig == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bgPlayAbilityConfig.writeToParcel(dest, i);
        }
    }

    public KeepBgPlayModel(String aid, String title, String desc, String str, int i, UrlModel urlModel, BgPlayAbilityConfig bgPlayAbilityConfig) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.a = aid;
        this.b = title;
        this.c = desc;
        this.d = str;
        this.e = i;
        this.f = urlModel;
        this.g = bgPlayAbilityConfig;
    }
}
