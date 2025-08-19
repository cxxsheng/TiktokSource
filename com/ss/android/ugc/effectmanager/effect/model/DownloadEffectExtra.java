package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class DownloadEffectExtra implements Serializable, Parcelable {
    public static final Parcelable.Creator<DownloadEffectExtra> CREATOR = new Creator();
    public String panel;

    public static final class Creator implements Parcelable.Creator<DownloadEffectExtra> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DownloadEffectExtra createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DownloadEffectExtra(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DownloadEffectExtra[] newArray(int i) {
            return new DownloadEffectExtra[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.panel);
    }

    public String getPanel() {
        return this.panel;
    }

    public DownloadEffectExtra() {
        this(null);
    }

    public void setPanel(String str) {
        this.panel = str;
    }

    public DownloadEffectExtra(String str) {
        this.panel = str;
    }
}
