package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EditorCanvasConfigDSL extends EditorCanvasConfigCompat implements Slab {
    public static final Parcelable.Creator<EditorCanvasConfigDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<EditorCanvasConfigDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorCanvasConfigDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new EditorCanvasConfigDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorCanvasConfigDSL[] newArray(int i) {
            return new EditorCanvasConfigDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.EditorCanvasConfigCompat, com.ss.ugc.aweme.EditorCanvasConfig, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public EditorCanvasConfigDSL() {
        super(null, null, null, null, TuplesKt.to(Float.valueOf(-2.0f), Float.valueOf(-2.0f)), TuplesKt.to(Float.valueOf(-2.0f), Float.valueOf(-2.0f)), false, null, null, null, null, null);
    }
}
