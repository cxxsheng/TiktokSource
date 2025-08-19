package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StickerDsl extends StickersConfigCompat {
    public static final Parcelable.Creator<StickerDsl> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<StickerDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StickerDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new StickerDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StickerDsl[] newArray(int i) {
            return new StickerDsl[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.StickersConfigCompat, com.ss.ugc.aweme.sticker.StickersConfig, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final CustomStickerConfigCompat customSticker(Function1<? super CustomStickerConfigDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CustomStickerConfigDsl customStickerConfigDsl = new CustomStickerConfigDsl();
        init.invoke(customStickerConfigDsl);
        getCustomSticker().add(customStickerConfigDsl);
        return customStickerConfigDsl;
    }

    public final HashTagStickerConfigCompat hashTagSticker(Function1<? super HashTagStickerConfigDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        HashTagStickerConfigDsl hashTagStickerConfigDsl = new HashTagStickerConfigDsl();
        init.invoke(hashTagStickerConfigDsl);
        getHashtagSticker().add(hashTagStickerConfigDsl);
        return hashTagStickerConfigDsl;
    }

    public final InfoStickerConfigCompat infoSticker(Function1<? super InfoStickerConfigDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        InfoStickerConfigDsl infoStickerConfigDsl = new InfoStickerConfigDsl();
        init.invoke(infoStickerConfigDsl);
        getInfoSticker().add(infoStickerConfigDsl);
        return infoStickerConfigDsl;
    }

    public final LyricStickerConfigCompat lyricSticker(Function1<? super LyricStickerConfigDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        LyricStickerConfigDsl lyricStickerConfigDsl = new LyricStickerConfigDsl();
        init.invoke(lyricStickerConfigDsl);
        getLyricSticker().add(lyricStickerConfigDsl);
        return lyricStickerConfigDsl;
    }

    public final MentionStickerConfigCompat mentionSticker(Function1<? super MentionStickerConfigDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        MentionStickerConfigDsl mentionStickerConfigDsl = new MentionStickerConfigDsl();
        init.invoke(mentionStickerConfigDsl);
        getMentionSticker().add(mentionStickerConfigDsl);
        return mentionStickerConfigDsl;
    }

    public final PoiStickerConfigCompat poiSticker(Function1<? super PoiStickerConfigDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PoiStickerConfigDsl poiStickerConfigDsl = new PoiStickerConfigDsl();
        init.invoke(poiStickerConfigDsl);
        getPoiSticker().add(poiStickerConfigDsl);
        return poiStickerConfigDsl;
    }

    public final TextStickerConfigCompat textSticker(Function1<? super TextStickerConfigDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        TextStickerConfigDsl textStickerConfigDsl = new TextStickerConfigDsl();
        init.invoke(textStickerConfigDsl);
        getTextSticker().add(textStickerConfigDsl);
        return textStickerConfigDsl;
    }
}
