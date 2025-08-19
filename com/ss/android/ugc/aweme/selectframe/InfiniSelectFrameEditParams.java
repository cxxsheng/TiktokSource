package com.ss.android.ugc.aweme.selectframe;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.selectframe.InfiniSelectFrameEditParams;
import com.ss.android.ugc.aweme.selectframe.InfiniSelectFrameEnterMethod;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniSelectFrameEditParams implements Parcelable {
    public static final Parcelable.Creator<InfiniSelectFrameEditParams> CREATOR = new Parcelable.Creator<InfiniSelectFrameEditParams>() { // from class: X.0Tfd
        @Override // android.os.Parcelable.Creator
        public final InfiniSelectFrameEditParams[] newArray(int i) {
            return new InfiniSelectFrameEditParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniSelectFrameEditParams createFromParcel(Parcel parcel) {
            InfiniSelectFrameEnterMethod infiniSelectFrameEnterMethodValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            CreationData creationData = (CreationData) parcel.readParcelable(InfiniSelectFrameEditParams.class.getClassLoader());
            InfiniComposer infiniComposer = (InfiniComposer) parcel.readSerializable();
            long j = parcel.readLong();
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                infiniSelectFrameEnterMethodValueOf = null;
            } else {
                infiniSelectFrameEnterMethodValueOf = InfiniSelectFrameEnterMethod.valueOf(parcel.readString());
            }
            return new InfiniSelectFrameEditParams(creationData, infiniComposer, j, string, infiniSelectFrameEnterMethodValueOf);
        }
    };
    public CreationData a;
    public final InfiniComposer b;
    public final long c;
    public final String d;
    public final InfiniSelectFrameEnterMethod e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.a, i);
        dest.writeSerializable(this.b);
        dest.writeLong(this.c);
        dest.writeString(this.d);
        InfiniSelectFrameEnterMethod infiniSelectFrameEnterMethod = this.e;
        if (infiniSelectFrameEnterMethod == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(infiniSelectFrameEnterMethod.name());
        }
    }

    public InfiniSelectFrameEditParams(CreationData creationData, InfiniComposer infiniComposer, long j, String str, InfiniSelectFrameEnterMethod infiniSelectFrameEnterMethod) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.a = creationData;
        this.b = infiniComposer;
        this.c = j;
        this.d = str;
        this.e = infiniSelectFrameEnterMethod;
    }
}
