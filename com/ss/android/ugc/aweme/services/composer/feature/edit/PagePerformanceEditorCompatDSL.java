package com.ss.android.ugc.aweme.services.composer.feature.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.performance.editor.PerformanceEditor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PagePerformanceEditorCompatDSL extends PerformanceEditor implements Slab {
    public static final Parcelable.Creator<PagePerformanceEditorCompatDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PagePerformanceEditorCompatDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePerformanceEditorCompatDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PagePerformanceEditorCompatDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagePerformanceEditorCompatDSL[] newArray(int i) {
            return new PagePerformanceEditorCompatDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.performance.editor.PerformanceEditor, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.performance.editor.PerformanceEditor, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public PagePerformanceEditorCompatDSL() {
        super(null);
    }
}
