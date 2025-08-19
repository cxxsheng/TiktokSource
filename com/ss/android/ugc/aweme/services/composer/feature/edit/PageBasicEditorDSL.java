package com.ss.android.ugc.aweme.services.composer.feature.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.edit.basic.BasicEditor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PageBasicEditorDSL extends BasicEditor implements Slab {
    public static final Parcelable.Creator<PageBasicEditorDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PageBasicEditorDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageBasicEditorDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PageBasicEditorDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageBasicEditorDSL[] newArray(int i) {
            return new PageBasicEditorDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.basic.BasicEditor, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.edit.basic.BasicEditor, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public PageBasicEditorDSL() {
        super(null, false, 0, 0);
    }
}
