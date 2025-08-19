package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.ugc.aweme.effect.EditorEffect;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EditorEffectCompat extends EditorEffect implements Slab {
    public static final Parcelable.Creator<EditorEffectCompat> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<EditorEffectCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorEffectCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new EditorEffectCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorEffectCompat[] newArray(int i) {
            return new EditorEffectCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.effect.EditorEffect, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public EditorEffectCompat() {
        super("", null, null, null, new ArrayList());
    }
}
