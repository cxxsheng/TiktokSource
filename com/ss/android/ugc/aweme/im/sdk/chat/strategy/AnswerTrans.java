package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AnswerTrans implements Parcelable {
    public static final Parcelable.Creator<AnswerTrans> CREATOR = new C445510HSg(AnswerTrans.class);

    @SerializedName("text_url")
    public String a;

    @SerializedName("background_color")
    public List<String> b;

    @SerializedName("version")
    public String c;

    @SerializedName("background_info")
    public List<BackgroundInfo> d;

    @SerializedName("priority")
    public int e;

    @SerializedName("random_num")
    public int f;

    @SerializedName("question_list")
    public List<String> g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeStringList(this.b);
        parcel.writeString(this.c);
        parcel.writeTypedList(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeStringList(this.g);
    }

    public final List<BackgroundInfo> LIZIZ() {
        return this.d;
    }

    public final int LIZJ() {
        return this.e;
    }

    public final List<String> LIZLLL() {
        return this.g;
    }

    public final String LJ() {
        return this.a;
    }

    public final String LJFF() {
        return this.c;
    }

    public AnswerTrans() {
        this.e = 1;
        this.f = -1;
    }

    public final void LJI(List<String> list) {
        this.g = list;
    }

    public AnswerTrans(Parcel parcel) {
        this.e = 1;
        this.f = -1;
        this.a = parcel.readString();
        this.b = parcel.createStringArrayList();
        this.c = parcel.readString();
        this.d = parcel.createTypedArrayList(BackgroundInfo.CREATOR);
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.createStringArrayList();
    }

    public final String LIZ(String str) {
        boolean z;
        List<BackgroundInfo> list;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (list = this.d) != null) {
            for (BackgroundInfo backgroundInfo : list) {
                if (Intrinsics.areEqual(backgroundInfo.getId(), str)) {
                    return backgroundInfo.LIZ();
                }
            }
        }
        return null;
    }
}
