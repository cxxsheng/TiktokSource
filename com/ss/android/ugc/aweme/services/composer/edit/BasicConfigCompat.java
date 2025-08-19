package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.NormalizedLocation;
import com.ss.ugc.aweme.sticker.NormalizedSize;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class BasicConfigCompat extends BasicConfig {
    public static final Parcelable.Creator<BasicConfigCompat> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<BasicConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new BasicConfigCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicConfigCompat[] newArray(int i) {
            return new BasicConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.sticker.BasicConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public BasicConfigCompat() {
        super(new NormalizedLocation(0.5f, 0.5f, 1.0f, 0.0f, null, null, null), new GestureSupport(true, true, true, true, 1, null, null), true, true, "", 0.0f, 0, 0, 0, null, null);
        setNormalizedSize(new NormalizedSize(-1.0f, -1.0f));
    }
}
