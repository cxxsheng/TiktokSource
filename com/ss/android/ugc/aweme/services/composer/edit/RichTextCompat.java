package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.richtext.RichText;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class RichTextCompat extends RichText {
    public static final Parcelable.Creator<RichTextCompat> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<RichTextCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RichTextCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new RichTextCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RichTextCompat[] newArray(int i) {
            return new RichTextCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.richtext.RichText, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public RichTextCompat() {
        super(new ArrayList(), null, null, null, null, null, null, null);
    }
}
