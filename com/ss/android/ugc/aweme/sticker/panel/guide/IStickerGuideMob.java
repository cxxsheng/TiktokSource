package com.ss.android.ugc.aweme.sticker.panel.guide;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes9.dex */
public interface IStickerGuideMob {
    void LIZ(StickerGuideType stickerGuideType, Effect effect, boolean z);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StickerGuideType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StickerGuideType[] $VALUES;
        public static final StickerGuideType GIF;
        public static final StickerGuideType LOTTIE;

        public static EnumEntries<StickerGuideType> getEntries() {
            return $ENTRIES;
        }

        public static StickerGuideType[] values() {
            return (StickerGuideType[]) $VALUES.clone();
        }

        static {
            StickerGuideType stickerGuideType = new StickerGuideType("GIF", 0);
            GIF = stickerGuideType;
            StickerGuideType stickerGuideType2 = new StickerGuideType("LOTTIE", 1);
            LOTTIE = stickerGuideType2;
            StickerGuideType[] stickerGuideTypeArr = {stickerGuideType, stickerGuideType2};
            $VALUES = stickerGuideTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stickerGuideTypeArr);
        }

        public static StickerGuideType valueOf(String str) {
            return (StickerGuideType) Enum.valueOf(StickerGuideType.class, str);
        }

        public StickerGuideType(String str, int i) {
        }
    }
}
