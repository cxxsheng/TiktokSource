package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.sticker.StickersConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class StickersConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<StickersConfig> CREATOR = new Parcelable.Creator<StickersConfig>() { // from class: X.0G9F
        @Override // android.os.Parcelable.Creator
        public final StickersConfig[] newArray(int i) {
            return new StickersConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StickersConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(StickersConfig.class.getClassLoader()));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(parcel.readParcelable(StickersConfig.class.getClassLoader()));
            }
            int i5 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList3.add(parcel.readParcelable(StickersConfig.class.getClassLoader()));
            }
            int i7 = parcel.readInt();
            ArrayList arrayList4 = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList4.add(parcel.readParcelable(StickersConfig.class.getClassLoader()));
            }
            int i9 = parcel.readInt();
            ArrayList arrayList5 = new ArrayList(i9);
            for (int i10 = 0; i10 != i9; i10++) {
                arrayList5.add(parcel.readParcelable(StickersConfig.class.getClassLoader()));
            }
            int i11 = parcel.readInt();
            ArrayList arrayList6 = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList6.add(parcel.readParcelable(StickersConfig.class.getClassLoader()));
            }
            int i13 = parcel.readInt();
            ArrayList arrayList7 = new ArrayList(i13);
            for (int i14 = 0; i14 != i13; i14++) {
                arrayList7.add(parcel.readParcelable(StickersConfig.class.getClassLoader()));
            }
            int i15 = parcel.readInt();
            ArrayList arrayList8 = new ArrayList(i15);
            for (int i16 = 0; i16 != i15; i16++) {
                arrayList8.add(parcel.readParcelable(StickersConfig.class.getClassLoader()));
            }
            return new StickersConfig(arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7, arrayList8);
        }
    };

    @SerializedName("custom_sticker")
    public List<CustomStickerConfig> customSticker;

    @SerializedName("hashtag_sticker")
    public List<HashtagStickerConfig> hashtagSticker;

    @SerializedName("info_sticker")
    public List<InfoStickerConfig> infoSticker;

    @SerializedName("lyric_sticker")
    public List<LyricStickerConfig> lyricSticker;

    @SerializedName("mention_sticker")
    public List<MentionStickerConfig> mentionSticker;

    @SerializedName("poi_sticker")
    public List<PoiStickerConfig> poiSticker;

    @SerializedName("quick_flash_sticker")
    public List<QuickFlashStickerConfig> quickFlashSticker;

    @SerializedName("text_sticker")
    public List<TextStickerConfig> textSticker;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<InfoStickerConfig> list = this.infoSticker;
        dest.writeInt(list.size());
        Iterator<InfoStickerConfig> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        List<TextStickerConfig> list2 = this.textSticker;
        dest.writeInt(list2.size());
        Iterator<TextStickerConfig> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeParcelable(it2.next(), i);
        }
        List<HashtagStickerConfig> list3 = this.hashtagSticker;
        dest.writeInt(list3.size());
        Iterator<HashtagStickerConfig> it3 = list3.iterator();
        while (it3.hasNext()) {
            dest.writeParcelable(it3.next(), i);
        }
        List<MentionStickerConfig> list4 = this.mentionSticker;
        dest.writeInt(list4.size());
        Iterator<MentionStickerConfig> it4 = list4.iterator();
        while (it4.hasNext()) {
            dest.writeParcelable(it4.next(), i);
        }
        List<CustomStickerConfig> list5 = this.customSticker;
        dest.writeInt(list5.size());
        Iterator<CustomStickerConfig> it5 = list5.iterator();
        while (it5.hasNext()) {
            dest.writeParcelable(it5.next(), i);
        }
        List<PoiStickerConfig> list6 = this.poiSticker;
        dest.writeInt(list6.size());
        Iterator<PoiStickerConfig> it6 = list6.iterator();
        while (it6.hasNext()) {
            dest.writeParcelable(it6.next(), i);
        }
        List<LyricStickerConfig> list7 = this.lyricSticker;
        dest.writeInt(list7.size());
        Iterator<LyricStickerConfig> it7 = list7.iterator();
        while (it7.hasNext()) {
            dest.writeParcelable(it7.next(), i);
        }
        List<QuickFlashStickerConfig> list8 = this.quickFlashSticker;
        dest.writeInt(list8.size());
        Iterator<QuickFlashStickerConfig> it8 = list8.iterator();
        while (it8.hasNext()) {
            dest.writeParcelable(it8.next(), i);
        }
    }

    public final List<CustomStickerConfig> getCustomSticker() {
        return this.customSticker;
    }

    public final List<HashtagStickerConfig> getHashtagSticker() {
        return this.hashtagSticker;
    }

    public final List<InfoStickerConfig> getInfoSticker() {
        return this.infoSticker;
    }

    public final List<LyricStickerConfig> getLyricSticker() {
        return this.lyricSticker;
    }

    public final List<MentionStickerConfig> getMentionSticker() {
        return this.mentionSticker;
    }

    public final List<PoiStickerConfig> getPoiSticker() {
        return this.poiSticker;
    }

    public final List<QuickFlashStickerConfig> getQuickFlashSticker() {
        return this.quickFlashSticker;
    }

    public final List<TextStickerConfig> getTextSticker() {
        return this.textSticker;
    }

    public StickersConfig() {
        this(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
    }

    public final void setCustomSticker(List<CustomStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.customSticker = list;
    }

    public final void setHashtagSticker(List<HashtagStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hashtagSticker = list;
    }

    public final void setInfoSticker(List<InfoStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.infoSticker = list;
    }

    public final void setLyricSticker(List<LyricStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.lyricSticker = list;
    }

    public final void setMentionSticker(List<MentionStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mentionSticker = list;
    }

    public final void setPoiSticker(List<PoiStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.poiSticker = list;
    }

    public final void setQuickFlashSticker(List<QuickFlashStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.quickFlashSticker = list;
    }

    public final void setTextSticker(List<TextStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textSticker = list;
    }

    public StickersConfig(List<InfoStickerConfig> infoSticker, List<TextStickerConfig> textSticker, List<HashtagStickerConfig> hashtagSticker, List<MentionStickerConfig> mentionSticker, List<CustomStickerConfig> customSticker, List<PoiStickerConfig> poiSticker, List<LyricStickerConfig> lyricSticker, List<QuickFlashStickerConfig> quickFlashSticker) {
        Intrinsics.checkNotNullParameter(infoSticker, "infoSticker");
        Intrinsics.checkNotNullParameter(textSticker, "textSticker");
        Intrinsics.checkNotNullParameter(hashtagSticker, "hashtagSticker");
        Intrinsics.checkNotNullParameter(mentionSticker, "mentionSticker");
        Intrinsics.checkNotNullParameter(customSticker, "customSticker");
        Intrinsics.checkNotNullParameter(poiSticker, "poiSticker");
        Intrinsics.checkNotNullParameter(lyricSticker, "lyricSticker");
        Intrinsics.checkNotNullParameter(quickFlashSticker, "quickFlashSticker");
        this.infoSticker = infoSticker;
        this.textSticker = textSticker;
        this.hashtagSticker = hashtagSticker;
        this.mentionSticker = mentionSticker;
        this.customSticker = customSticker;
        this.poiSticker = poiSticker;
        this.lyricSticker = lyricSticker;
        this.quickFlashSticker = quickFlashSticker;
    }
}
