package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EditorResourceDSL extends EditorResourceCompat implements Slab {
    public static final Parcelable.Creator<EditorResourceDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<EditorResourceDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorResourceDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new EditorResourceDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorResourceDSL[] newArray(int i) {
            return new EditorResourceDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.EditorResourceCompat, com.ss.ugc.aweme.EditorResource, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public EditorResourceDSL() {
        super(null);
    }
}
