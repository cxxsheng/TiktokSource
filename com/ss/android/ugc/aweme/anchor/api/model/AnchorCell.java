package com.ss.android.ugc.aweme.anchor.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorIcon;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AnchorCell implements Parcelable {
    public static final Parcelable.Creator<AnchorCell> CREATOR = new Parcelable.Creator<AnchorCell>() { // from class: X.0zy1
        @Override // android.os.Parcelable.Creator
        public final AnchorCell[] newArray(int i) {
            return new AnchorCell[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AnchorCell createFromParcel(Parcel parcel) {
            AnchorIcon anchorIconCreateFromParcel;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                anchorIconCreateFromParcel = null;
            } else {
                anchorIconCreateFromParcel = AnchorIcon.CREATOR.createFromParcel(parcel);
            }
            AnchorIcon anchorIcon = anchorIconCreateFromParcel;
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new AnchorCell(string, anchorIcon, string2, string3, string4, string5, i, z);
        }
    };

    @SerializedName("id")
    public String a;

    @SerializedName("icon")
    public AnchorIcon b;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String c;

    @SerializedName("sub_title")
    public String d;

    @SerializedName("schema_url")
    public String e;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String f;
    public int g;
    public boolean h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        AnchorIcon anchorIcon = this.b;
        if (anchorIcon == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            anchorIcon.writeToParcel(dest, i);
        }
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
        dest.writeInt(this.g);
        dest.writeInt(this.h ? 1 : 0);
    }

    public final AnchorIcon LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.d;
    }

    public final String LIZJ() {
        return this.c;
    }

    public final String LIZLLL() {
        return this.e;
    }

    public final String getExtra() {
        return this.f;
    }

    public final String getId() {
        return this.a;
    }

    public AnchorCell() {
        this(null, null, null, null, null, null, -100, false);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            str = "";
        }
        return Integer.valueOf(str).hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof AnchorCell) {
            return TextUtils.equals(this.a, ((AnchorCell) obj).a);
        }
        return false;
    }

    public AnchorCell(String str, AnchorIcon anchorIcon, String str2, String str3, String str4, String str5, int i, boolean z) {
        this.a = str;
        this.b = anchorIcon;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = i;
        this.h = z;
    }
}
