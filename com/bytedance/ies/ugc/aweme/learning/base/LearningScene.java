package com.bytedance.ies.ugc.aweme.learning.base;

import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes33.dex */
public final class LearningScene {
    public static final /* synthetic */ int LJI = 0;
    public final ID LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final HashMap<String, String> LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ID {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ID[] $VALUES;
        public static final ID BOOK_BOTTOM_BAR;
        public static final ID BOOK_DETAIL;
        public static final ID LEARNING;
        public static final ID RECOMMEND;

        public static EnumEntries<ID> getEntries() {
            return $ENTRIES;
        }

        public static ID[] values() {
            return (ID[]) $VALUES.clone();
        }

        static {
            ID id = new ID("LEARNING", 0);
            LEARNING = id;
            ID id2 = new ID("RECOMMEND", 1);
            RECOMMEND = id2;
            ID id3 = new ID("BOOK_DETAIL", 2);
            BOOK_DETAIL = id3;
            ID id4 = new ID("BOOK_BOTTOM_BAR", 3);
            BOOK_BOTTOM_BAR = id4;
            ID[] idArr = {id, id2, id3, id4};
            $VALUES = idArr;
            $ENTRIES = EnumEntriesKt.enumEntries(idArr);
        }

        public static ID valueOf(String str) {
            return (ID) Enum.valueOf(ID.class, str);
        }

        public ID(String str, int i) {
        }
    }

    public LearningScene(ID id, String str, int i, int i2, String str2, HashMap map) {
        this.LIZ = id;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str2;
        this.LJFF = map;
    }
}
