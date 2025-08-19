package com.ss.android.ugc.aweme.model.router;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.router.MediumVideoRelatedParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MediumVideoRelatedParams implements Parcelable {
    public static final Parcelable.Creator<MediumVideoRelatedParams> CREATOR = new Parcelable.Creator<MediumVideoRelatedParams>() { // from class: X.10D7
        @Override // android.os.Parcelable.Creator
        public final MediumVideoRelatedParams[] newArray(int i) {
            return new MediumVideoRelatedParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MediumVideoRelatedParams createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (parcel.readInt() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (parcel.readInt() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            return new MediumVideoRelatedParams(string, z, i, z2, string2, string3, z3, z4, z5, z6, z7, z8);
        }
    };

    @SerializedName("ancestor_enter_method")
    public String a;

    @SerializedName("desc_expand")
    public boolean b;

    @SerializedName("recommend_video_style")
    public int c;

    @SerializedName("enable_tab_style_exp")
    public boolean d;

    @SerializedName("parent_video_tags")
    public String e;

    @SerializedName("enter_scene")
    public String f;

    @SerializedName("use_fixed_height")
    public boolean g;

    @SerializedName("player_fixed_height_change")
    public boolean h;

    @SerializedName("open_mix_panel")
    public boolean i;

    @SerializedName("use_night_uimode")
    public boolean j;

    @SerializedName("single_cover_with_4d3")
    public final boolean k;

    @SerializedName("is_xigua_commonbar")
    public final boolean l;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeInt(this.b ? 1 : 0);
        dest.writeInt(this.c);
        dest.writeInt(this.d ? 1 : 0);
        dest.writeString(this.e);
        dest.writeString(this.f);
        dest.writeInt(this.g ? 1 : 0);
        dest.writeInt(this.h ? 1 : 0);
        dest.writeInt(this.i ? 1 : 0);
        dest.writeInt(this.j ? 1 : 0);
        dest.writeInt(this.k ? 1 : 0);
        dest.writeInt(this.l ? 1 : 0);
    }

    public final boolean LIZ() {
        return this.h;
    }

    public final boolean LIZIZ() {
        return this.g;
    }

    public MediumVideoRelatedParams() {
        this("", true, 1, false, null, "", false, false, false, false, false, false);
    }

    public MediumVideoRelatedParams(String str, boolean z, int i, boolean z2, String str2, String enterScene, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        Intrinsics.checkNotNullParameter(enterScene, "enterScene");
        this.a = str;
        this.b = z;
        this.c = i;
        this.d = z2;
        this.e = str2;
        this.f = enterScene;
        this.g = z3;
        this.h = z4;
        this.i = z5;
        this.j = z6;
        this.k = z7;
        this.l = z8;
    }
}
