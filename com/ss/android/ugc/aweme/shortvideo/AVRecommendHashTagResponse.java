package com.ss.android.ugc.aweme.shortvideo;

import X.C0U4L;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AVRecommendHashTagResponse implements Parcelable {
    public static final Parcelable.Creator<AVRecommendHashTagResponse> CREATOR = new Parcelable.Creator<AVRecommendHashTagResponse>() { // from class: X.0U2o
        @Override // android.os.Parcelable.Creator
        public final AVRecommendHashTagResponse[] newArray(int i) {
            return new AVRecommendHashTagResponse[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AVRecommendHashTagResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new AVRecommendHashTagResponse();
        }
    };

    @SerializedName("intervene_list")
    public List<? extends C0U4L> a;

    @SerializedName("need_history")
    public boolean b;

    @SerializedName("fill_history_end")
    public boolean c;

    @SerializedName("need_privacy_history")
    public boolean d;

    @SerializedName("show_privacy_count")
    public int e;

    @SerializedName("interest_group_challenge_id")
    public List<String> f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final List<C0U4L> LIZ() {
        return this.a;
    }

    public final boolean LIZIZ() {
        return this.c;
    }

    public final List<String> LIZJ() {
        return this.f;
    }

    public final boolean LIZLLL() {
        return this.b;
    }

    public final boolean LJ() {
        return this.d;
    }

    public final int LJFF() {
        return this.e;
    }

    public final void LJI(List<? extends C0U4L> list) {
        this.a = list;
    }

    public final void LJII(boolean z) {
        this.c = z;
    }

    public final void LJIIIIZZ(List<String> list) {
        this.f = list;
    }

    public final void LJIIIZ(boolean z) {
        this.b = z;
    }

    public final void LJIIJ(boolean z) {
        this.d = z;
    }

    public final void LJIIJJI(int i) {
        this.e = i;
    }
}
