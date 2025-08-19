package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.importmodel.Import;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ImportCompat extends Import {
    public static final Parcelable.Creator<ImportCompat> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<ImportCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImportCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ImportCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImportCompat[] newArray(int i) {
            return new ImportCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.importmodel.Import, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public ImportCompat() {
        super(new ArrayList(), null);
    }
}
