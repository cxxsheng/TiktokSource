package com.bytedance.ies.logic.model;

import X.InterfaceC2187131Ac0;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.logic.model.ProfileNaviTabModel;
import com.bytedance.ies.logic.model.ProfileNaviTabPromotionType;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ProfileNaviTabModel implements ProfileNaviTab {
    public static final Parcelable.Creator<ProfileNaviTabModel> CREATOR = new Parcelable.Creator<ProfileNaviTabModel>() { // from class: X.0T8Z
        @Override // android.os.Parcelable.Creator
        public final ProfileNaviTabModel[] newArray(int i) {
            return new ProfileNaviTabModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ProfileNaviTabModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ProfileNaviTabModel(parcel.readString(), parcel.readString(), parcel.readString(), ProfileNaviTabPromotionType.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final ProfileNaviTabPromotionType d;
    public final int e;
    public final int f;
    public final int g;
    public final ArrayList<InterfaceC2187131Ac0> h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d.name());
        dest.writeInt(this.e);
        dest.writeInt(this.f);
        dest.writeInt(this.g);
    }

    @Override // com.bytedance.ies.logic.model.ProfileNaviTab
    public final int Jt() {
        return this.e;
    }

    @Override // com.bytedance.ies.logic.model.ProfileNaviTab
    public final ProfileNaviTabPromotionType S7() {
        return this.d;
    }

    @Override // com.bytedance.ies.logic.model.ProfileNaviTab
    public final int Vl() {
        return this.f;
    }

    @Override // com.bytedance.ies.logic.model.ProfileNaviTab
    public final ArrayList<InterfaceC2187131Ac0> getChildren() {
        return this.h;
    }

    @Override // com.bytedance.ies.logic.model.ProfileNaviTab
    public final String getKey() {
        return this.a;
    }

    @Override // com.bytedance.ies.logic.model.ProfileNaviTab
    public final String getName() {
        return this.c;
    }

    @Override // com.bytedance.ies.logic.model.ProfileNaviTab
    public final String pf() {
        return this.b;
    }

    public ProfileNaviTabModel(String key, String highTab, String name, ProfileNaviTabPromotionType promotionType, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(highTab, "highTab");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(promotionType, "promotionType");
        this.a = key;
        this.b = highTab;
        this.c = name;
        this.d = promotionType;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = new ArrayList<>();
    }
}
