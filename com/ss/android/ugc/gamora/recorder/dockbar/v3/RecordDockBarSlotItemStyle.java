package com.ss.android.ugc.gamora.recorder.dockbar.v3;

import android.view.ViewGroup;
import com.bytedance.dux.text.DuxTextView;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes9.dex */
public interface RecordDockBarSlotItemStyle {
    void LIZJ(ViewGroup viewGroup);

    void LIZLLL(ViewGroup viewGroup);

    LOCATION getLocation();

    public interface SingleSlotItemStyle extends RecordDockBarSlotItemStyle {
        void LIZ(SimpleDraweeView simpleDraweeView);

        void LJFF(DuxTextView duxTextView);

        SIZE getSize();

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class SIZE {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ SIZE[] $VALUES;
            public static final SIZE LARGE_56_56;
            public static final SIZE LARGE_FONT_SIZE;
            public static final SIZE NORMAL;

            public static EnumEntries<SIZE> getEntries() {
                return $ENTRIES;
            }

            public static SIZE[] values() {
                return (SIZE[]) $VALUES.clone();
            }

            static {
                SIZE size = new SIZE("NORMAL", 0);
                NORMAL = size;
                SIZE size2 = new SIZE("LARGE_56_56", 1);
                LARGE_56_56 = size2;
                SIZE size3 = new SIZE("LARGE_FONT_SIZE", 2);
                LARGE_FONT_SIZE = size3;
                SIZE[] sizeArr = {size, size2, size3};
                $VALUES = sizeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(sizeArr);
            }

            public static SIZE valueOf(String str) {
                return (SIZE) Enum.valueOf(SIZE.class, str);
            }

            public SIZE(String str, int i) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LOCATION {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LOCATION[] $VALUES;
        public static final LOCATION LEFT;
        public static final LOCATION RIGHT;

        public static EnumEntries<LOCATION> getEntries() {
            return $ENTRIES;
        }

        public static LOCATION[] values() {
            return (LOCATION[]) $VALUES.clone();
        }

        static {
            LOCATION location = new LOCATION("LEFT", 0);
            LEFT = location;
            LOCATION location2 = new LOCATION("RIGHT", 1);
            RIGHT = location2;
            LOCATION[] locationArr = {location, location2};
            $VALUES = locationArr;
            $ENTRIES = EnumEntriesKt.enumEntries(locationArr);
        }

        public static LOCATION valueOf(String str) {
            return (LOCATION) Enum.valueOf(LOCATION.class, str);
        }

        public LOCATION(String str, int i) {
        }
    }
}
