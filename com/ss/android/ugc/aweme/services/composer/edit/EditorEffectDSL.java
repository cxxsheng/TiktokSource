package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EditorEffectDSL extends EditorEffectCompat {
    public static final Parcelable.Creator<EditorEffectDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<EditorEffectDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorEffectDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new EditorEffectDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorEffectDSL[] newArray(int i) {
            return new EditorEffectDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.EditorEffectCompat, com.ss.ugc.aweme.effect.EditorEffect, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
