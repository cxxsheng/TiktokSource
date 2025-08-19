package com.ss.android.ugc.aweme.visionsearch.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes46.dex */
public interface IAdaptUiApi {
    APP LIZ();

    boolean LIZIZ();

    void LIZJ();

    String LIZLLL(int i);

    void LJ();

    void LJFF();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes33.dex */
    public static final class APP {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ APP[] $VALUES;
        public static final APP tiktok;
        public static final APP ttmain;

        public static EnumEntries<APP> getEntries() {
            return $ENTRIES;
        }

        public static APP[] values() {
            return (APP[]) $VALUES.clone();
        }

        static {
            APP app2 = new APP("tiktok", 0);
            tiktok = app2;
            APP app3 = new APP("ttmain", 1);
            ttmain = app3;
            APP[] appArr = {app2, app3};
            $VALUES = appArr;
            $ENTRIES = EnumEntriesKt.enumEntries(appArr);
        }

        public static APP valueOf(String str) {
            return (APP) Enum.valueOf(APP.class, str);
        }

        public APP(String str, int i) {
        }
    }
}
