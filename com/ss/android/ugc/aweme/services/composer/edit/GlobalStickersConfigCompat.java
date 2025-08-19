package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.sticker.GlobalStickersConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class GlobalStickersConfigCompat extends GlobalStickersConfig {
    public static final Parcelable.Creator<GlobalStickersConfigCompat> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<GlobalStickersConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GlobalStickersConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new GlobalStickersConfigCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GlobalStickersConfigCompat[] newArray(int i) {
            return new GlobalStickersConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.sticker.GlobalStickersConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public GlobalStickersConfigCompat() {
        super(new ArrayList(), new ArrayList());
    }
}
