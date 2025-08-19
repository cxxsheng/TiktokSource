package com.bytedance.ies.ugc.aweme.hangout.feed.config;

import X.InterfaceC1067450dm8;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes36.dex */
public final class FeedScene {
    public static final /* synthetic */ int LJFF = 0;
    public final ID LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final InterfaceC1067450dm8 LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ID {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ID[] $VALUES;
        public static final ID HOMEPAGE_HANGOUT;
        public static final ID LEARNING;

        public static EnumEntries<ID> getEntries() {
            return $ENTRIES;
        }

        public static ID[] values() {
            return (ID[]) $VALUES.clone();
        }

        static {
            ID id = new ID("HOMEPAGE_HANGOUT", 0);
            HOMEPAGE_HANGOUT = id;
            ID id2 = new ID("LEARNING", 1);
            LEARNING = id2;
            ID[] idArr = {id, id2};
            $VALUES = idArr;
            $ENTRIES = EnumEntriesKt.enumEntries(idArr);
        }

        public static ID valueOf(String str) {
            return (ID) Enum.valueOf(ID.class, str);
        }

        public ID(String str, int i) {
        }
    }

    public FeedScene(ID id, String str, int i, String str2, InterfaceC1067450dm8 interfaceC1067450dm8) {
        this.LIZ = id;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = str2;
        this.LJ = interfaceC1067450dm8;
    }
}
