package com.ss.android.ugc.aweme.trade.goods.container.view.lynx;

import X.C20825916Us;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes38.dex */
public interface LynxLoadDispatcher {
    void LIZ(C20825916Us c20825916Us);

    void release();

    void reset();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class LoadType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadType[] $VALUES;
        public static final LoadType CACHE;
        public static final LoadType NORMAL;

        public static EnumEntries<LoadType> getEntries() {
            return $ENTRIES;
        }

        public static LoadType[] values() {
            return (LoadType[]) $VALUES.clone();
        }

        static {
            LoadType loadType = new LoadType("CACHE", 0);
            CACHE = loadType;
            LoadType loadType2 = new LoadType("NORMAL", 1);
            NORMAL = loadType2;
            LoadType[] loadTypeArr = {loadType, loadType2};
            $VALUES = loadTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadTypeArr);
        }

        public static LoadType valueOf(String str) {
            return (LoadType) Enum.valueOf(LoadType.class, str);
        }

        public LoadType(String str, int i) {
        }
    }
}
