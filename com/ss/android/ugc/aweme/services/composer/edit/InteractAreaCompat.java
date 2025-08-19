package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.creation.base.InteractArea;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class InteractAreaCompat extends InteractArea {
    public static final Parcelable.Creator<InteractAreaCompat> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<InteractAreaCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InteractAreaCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new InteractAreaCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InteractAreaCompat[] newArray(int i) {
            return new InteractAreaCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.base.InteractArea, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public InteractAreaCompat() {
        super(new ArrayList());
    }
}
