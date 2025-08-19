package com.ss.android.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.EffectSdkExtra;
import com.ss.android.ugc.aweme.sticker.PlDataBean;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class EffectSdkExtra implements Parcelable, Serializable {
    public static final Parcelable.Creator<EffectSdkExtra> CREATOR = new Parcelable.Creator<EffectSdkExtra>() { // from class: X.1FDT
        @Override // android.os.Parcelable.Creator
        public final EffectSdkExtra[] newArray(int i) {
            return new EffectSdkExtra[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EffectSdkExtra createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EffectSdkExtra(PlDataBean.CREATOR.createFromParcel(parcel));
        }
    };

    /* renamed from: pl, reason: collision with root package name */
    @SerializedName("pl")
    public PlDataBean f12751pl;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.f12751pl.writeToParcel(dest, i);
    }

    public final PlDataBean getPl() {
        return this.f12751pl;
    }

    public EffectSdkExtra() {
        this(new PlDataBean(new ArrayList(), null, null, true, true, 0, 2, 5, -1, -1, -1, -1, 0, 0));
    }

    public final void setPl(PlDataBean plDataBean) {
        Intrinsics.checkNotNullParameter(plDataBean, "<set-?>");
        this.f12751pl = plDataBean;
    }

    public EffectSdkExtra(PlDataBean pl2) {
        Intrinsics.checkNotNullParameter(pl2, "pl");
        this.f12751pl = pl2;
    }
}
