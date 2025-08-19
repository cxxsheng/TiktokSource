package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag;

import X.C736840SoZ;
import X.InterfaceC383470Ety;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public interface TagPanelApi extends InterfaceC383470Ety {
    void Vg();

    void eI0(C736840SoZ c736840SoZ);

    void onGestureEvent(C736840SoZ c736840SoZ, TagStickerGestureEventType tagStickerGestureEventType);

    void uh0(C736840SoZ c736840SoZ, String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TagStickerGestureEventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TagStickerGestureEventType[] $VALUES;
        public static final TagStickerGestureEventType MOVE;
        public static final TagStickerGestureEventType REMOVE;

        public static EnumEntries<TagStickerGestureEventType> getEntries() {
            return $ENTRIES;
        }

        public static TagStickerGestureEventType[] values() {
            return (TagStickerGestureEventType[]) $VALUES.clone();
        }

        static {
            TagStickerGestureEventType tagStickerGestureEventType = new TagStickerGestureEventType("MOVE", 0);
            MOVE = tagStickerGestureEventType;
            TagStickerGestureEventType tagStickerGestureEventType2 = new TagStickerGestureEventType("REMOVE", 1);
            REMOVE = tagStickerGestureEventType2;
            TagStickerGestureEventType[] tagStickerGestureEventTypeArr = {tagStickerGestureEventType, tagStickerGestureEventType2};
            $VALUES = tagStickerGestureEventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tagStickerGestureEventTypeArr);
        }

        public static TagStickerGestureEventType valueOf(String str) {
            return (TagStickerGestureEventType) Enum.valueOf(TagStickerGestureEventType.class, str);
        }

        public TagStickerGestureEventType(String str, int i) {
        }
    }
}
