package com.ss.android.ugc.gamora.editor.v2.sticker.gesture;

import X.InterfaceC383470Ety;
import X.InterfaceC734820SlJ;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public interface EditStickerGestureInterceptorApi extends InterfaceC383470Ety {
    void Pw(float f, float f2, float f3);

    List<InterfaceC734820SlJ> Vo0();

    void nv0(int i, int i2);

    void ty(boolean z, GestureEventType gestureEventType, String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GestureEventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GestureEventType[] $VALUES;
        public static final GestureEventType END;
        public static final GestureEventType START;

        public static EnumEntries<GestureEventType> getEntries() {
            return $ENTRIES;
        }

        public static GestureEventType[] values() {
            return (GestureEventType[]) $VALUES.clone();
        }

        static {
            GestureEventType gestureEventType = new GestureEventType("START", 0);
            START = gestureEventType;
            GestureEventType gestureEventType2 = new GestureEventType("END", 1);
            END = gestureEventType2;
            GestureEventType[] gestureEventTypeArr = {gestureEventType, gestureEventType2};
            $VALUES = gestureEventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gestureEventTypeArr);
        }

        public static GestureEventType valueOf(String str) {
            return (GestureEventType) Enum.valueOf(GestureEventType.class, str);
        }

        public GestureEventType(String str, int i) {
        }
    }
}
