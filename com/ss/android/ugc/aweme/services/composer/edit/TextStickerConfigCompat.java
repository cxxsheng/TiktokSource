package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.sticker.StickerAlign;
import com.ss.ugc.aweme.sticker.StickerOffsetFromCanvas;
import com.ss.ugc.aweme.sticker.TextStickerConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class TextStickerConfigCompat extends TextStickerConfig {
    public static final Parcelable.Creator<TextStickerConfigCompat> CREATOR = new Creator();
    public final BasicConfigCompat _basic;
    public boolean useVE;

    public static final class Creator implements Parcelable.Creator<TextStickerConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TextStickerConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TextStickerConfigCompat((BasicConfigCompat) parcel.readParcelable(TextStickerConfigCompat.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TextStickerConfigCompat[] newArray(int i) {
            return new TextStickerConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.sticker.TextStickerConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this._basic, i);
    }

    public final boolean getUseVE() {
        return this.useVE;
    }

    public TextStickerConfigCompat() {
        this(new BasicConfigCompat());
    }

    public final boolean isForwardTextStickerType() {
        StickerOffsetFromCanvas stickeroffsetfromcanvas = getBasic().getStickeroffsetfromcanvas();
        if (stickeroffsetfromcanvas == null || (stickeroffsetfromcanvas.getX() == 0.0f && stickeroffsetfromcanvas.getY() == 0.0f)) {
            return false;
        }
        return true;
    }

    public final void setUseVE(boolean z) {
        this.useVE = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStickerConfigCompat(BasicConfigCompat _basic) {
        super(_basic, "", null, null, null, null, 0.0f, new ArrayList(), null, StickerAlign.ALIGN_CENTER, null);
        Intrinsics.checkNotNullParameter(_basic, "_basic");
        this._basic = _basic;
        setInteract(Boolean.TRUE);
        setAlign(StickerAlign.ALIGN_CENTER);
    }
}
