package com.ss.android.ugc.aweme.services.composer.feature;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.ugc.aweme.creation.ComposerFeature;
import com.ss.ugc.aweme.creation.EditorFeature;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ComposerFeatureDSL extends ComposerFeature implements Slab {
    public static final Parcelable.Creator<ComposerFeatureDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<ComposerFeatureDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ComposerFeatureDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ComposerFeatureDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ComposerFeatureDSL[] newArray(int i) {
            return new ComposerFeatureDSL[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.ComposerFeature, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public ComposerFeatureDSL() {
        super(null);
    }

    public final EditorFeature editorFeature(Function1<? super EditorFeature, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        EditorFeature editorFeature = new EditorFeature(null);
        init.invoke(editorFeature);
        setEditorFeature(editorFeature);
        return editorFeature;
    }
}
