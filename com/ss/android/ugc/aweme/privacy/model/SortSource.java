package com.ss.android.ugc.aweme.privacy.model;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes45.dex */
public interface SortSource {
    SelectType defaultSelectUser();

    SortType getSortType();

    Object getSortUser(Continuation<? super List<String>> continuation);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SelectType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SelectType[] $VALUES;
        public static final SelectType SELECT;
        public static final SelectType UNSELECT;
        public static final SelectType UNSET;

        public static EnumEntries<SelectType> getEntries() {
            return $ENTRIES;
        }

        public static SelectType[] values() {
            return (SelectType[]) $VALUES.clone();
        }

        static {
            SelectType selectType = new SelectType("SELECT", 0);
            SELECT = selectType;
            SelectType selectType2 = new SelectType("UNSELECT", 1);
            UNSELECT = selectType2;
            SelectType selectType3 = new SelectType("UNSET", 2);
            UNSET = selectType3;
            SelectType[] selectTypeArr = {selectType, selectType2, selectType3};
            $VALUES = selectTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(selectTypeArr);
        }

        public static SelectType valueOf(String str) {
            return (SelectType) Enum.valueOf(SelectType.class, str);
        }

        public SelectType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SortType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SortType[] $VALUES;
        public static final SortType BOTTOM;
        public static final SortType NORMAL;
        public static final SortType TOP;

        public static EnumEntries<SortType> getEntries() {
            return $ENTRIES;
        }

        public static SortType[] values() {
            return (SortType[]) $VALUES.clone();
        }

        static {
            SortType sortType = new SortType("TOP", 0);
            TOP = sortType;
            SortType sortType2 = new SortType("NORMAL", 1);
            NORMAL = sortType2;
            SortType sortType3 = new SortType("BOTTOM", 2);
            BOTTOM = sortType3;
            SortType[] sortTypeArr = {sortType, sortType2, sortType3};
            $VALUES = sortTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sortTypeArr);
        }

        public static SortType valueOf(String str) {
            return (SortType) Enum.valueOf(SortType.class, str);
        }

        public SortType(String str, int i) {
        }
    }

    public static final class DefaultImpls {
        public static SortType getSortType(SortSource sortSource) {
            return SortType.NORMAL;
        }
    }
}
