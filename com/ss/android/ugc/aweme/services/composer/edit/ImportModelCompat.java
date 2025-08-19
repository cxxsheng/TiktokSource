package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.importmodel.ImportModel;
import com.ss.ugc.aweme.importmodel.ImportType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ImportModelCompat extends ImportModel {
    public static final Parcelable.Creator<ImportModelCompat> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<ImportModelCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImportModelCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ImportModelCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImportModelCompat[] newArray(int i) {
            return new ImportModelCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.importmodel.ImportModel, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public ImportModelCompat() {
        super(ImportType.TYPE_VIDEO, "");
    }
}
