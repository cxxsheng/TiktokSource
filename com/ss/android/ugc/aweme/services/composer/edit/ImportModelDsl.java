package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ImportModelDsl extends ImportModelCompat {
    public static final Parcelable.Creator<ImportModelDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<ImportModelDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImportModelDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ImportModelDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImportModelDsl[] newArray(int i) {
            return new ImportModelDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.ImportModelCompat, com.ss.ugc.aweme.importmodel.ImportModel, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
