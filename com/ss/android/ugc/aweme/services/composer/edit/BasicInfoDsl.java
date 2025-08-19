package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class BasicInfoDsl extends BasicInfoCompat {
    public static final Parcelable.Creator<BasicInfoDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<BasicInfoDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicInfoDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new BasicInfoDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicInfoDsl[] newArray(int i) {
            return new BasicInfoDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.BasicInfoCompat, com.ss.ugc.aweme.EditComposerBasicInfo, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
