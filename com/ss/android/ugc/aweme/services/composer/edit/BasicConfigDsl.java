package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import com.ss.ugc.aweme.sticker.NormalizedLocation;
import com.ss.ugc.aweme.sticker.NormalizedSize;
import com.ss.ugc.aweme.sticker.StickerOffsetFromCanvas;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class BasicConfigDsl extends BasicConfigCompat {
    public static final Parcelable.Creator<BasicConfigDsl> CREATOR = new Creator();
    public boolean interactive = true;

    public static final class Creator implements Parcelable.Creator<BasicConfigDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicConfigDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new BasicConfigDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicConfigDsl[] newArray(int i) {
            return new BasicConfigDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.BasicConfigCompat, com.ss.ugc.aweme.sticker.BasicConfig, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final boolean getInteractive() {
        return this.interactive;
    }

    public final GestureSupport gesture(Function1<? super GestureSupport, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        GestureSupport gestureSupport = getGestureSupport();
        init.invoke(gestureSupport);
        return gestureSupport;
    }

    public final NormalizedLocation location(Function1<? super NormalizedLocation, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        NormalizedLocation location = getLocation();
        init.invoke(location);
        return location;
    }

    public final void setInteractive(boolean z) {
        this.interactive = z;
        getGestureSupport().setTap(z);
    }

    public final StickerOffsetFromCanvas offset(Function1<? super StickerOffsetFromCanvas, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        StickerOffsetFromCanvas stickerOffsetFromCanvas = new StickerOffsetFromCanvas(0.0f, 0.0f);
        init.invoke(stickerOffsetFromCanvas);
        setStickeroffsetfromcanvas(stickerOffsetFromCanvas);
        return stickerOffsetFromCanvas;
    }

    public final NormalizedSize size(Function1<? super NormalizedSize, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        NormalizedSize normalizedSize = new NormalizedSize(-1.0f, -1.0f);
        init.invoke(normalizedSize);
        setNormalizedSize(normalizedSize);
        return normalizedSize;
    }
}
