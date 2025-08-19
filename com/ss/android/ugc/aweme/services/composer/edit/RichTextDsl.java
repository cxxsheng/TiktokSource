package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class RichTextDsl extends RichTextCompat implements Slab {
    public static final Parcelable.Creator<RichTextDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<RichTextDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RichTextDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new RichTextDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RichTextDsl[] newArray(int i) {
            return new RichTextDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.RichTextCompat, com.ss.ugc.aweme.richtext.RichText, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
