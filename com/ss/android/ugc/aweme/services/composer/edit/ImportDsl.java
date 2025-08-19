package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.importmodel.ImportType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ImportDsl extends ImportCompat {
    public static final Parcelable.Creator<ImportDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<ImportDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImportDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ImportDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImportDsl[] newArray(int i) {
            return new ImportDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.ImportCompat, com.ss.ugc.aweme.importmodel.Import, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final ImportModelCompat image(Function1<? super ImportModelDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ImportModelDsl importModelDsl = new ImportModelDsl();
        init.invoke(importModelDsl);
        importModelDsl.setType(ImportType.TYPE_IMAGE);
        getContents().add(importModelDsl);
        return importModelDsl;
    }

    public final ImportModelCompat video(Function1<? super ImportModelDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ImportModelDsl importModelDsl = new ImportModelDsl();
        init.invoke(importModelDsl);
        importModelDsl.setType(ImportType.TYPE_VIDEO);
        getContents().add(importModelDsl);
        return importModelDsl;
    }
}
