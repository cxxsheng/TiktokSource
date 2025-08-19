package com.ss.android.ugc.aweme.im.group.impl.common.picker;

import X.C0LUC;
import X.C0LUE;
import X.C1841410xuS;
import Y.AComparatorS815S0100000_36;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupMemberCommonSorter implements C0LUE<IMMember> {
    public final SortType LIZ;
    public final Map<Integer, Integer> LIZIZ;
    public final AComparatorS815S0100000_36 LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SortType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SortType[] $VALUES;
        public static final SortType DEFAULT;
        public static final SortType ROLE;

        public static EnumEntries<SortType> getEntries() {
            return $ENTRIES;
        }

        public static SortType[] values() {
            return (SortType[]) $VALUES.clone();
        }

        static {
            SortType sortType = new SortType("DEFAULT", 0);
            DEFAULT = sortType;
            SortType sortType2 = new SortType("ROLE", 1);
            ROLE = sortType2;
            SortType[] sortTypeArr = {sortType, sortType2};
            $VALUES = sortTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sortTypeArr);
        }

        public static SortType valueOf(String str) {
            return (SortType) Enum.valueOf(SortType.class, str);
        }

        public SortType(String str, int i) {
        }
    }

    @Override // X.C0LUE
    public final void LIZIZ(C0LUC dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
    }

    @Override // X.C0LUE
    public final void LIZJ(C0LUC dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
    }

    public GroupMemberCommonSorter(SortType sortType) {
        Intrinsics.checkNotNullParameter(sortType, "sortType");
        this.LIZ = sortType;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Integer.valueOf(GroupRole.OWNER.getValue()), 10);
        linkedHashMap.put(Integer.valueOf(GroupRole.MANAGER.getValue()), 9);
        linkedHashMap.put(Integer.valueOf(GroupRole.ORDINARY.getValue()), 8);
        this.LIZIZ = linkedHashMap;
        this.LIZJ = new AComparatorS815S0100000_36(this, 0);
    }

    @Override // X.C0LUE
    public final List LIZ(C0LUC dataContext, List dataList) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        int i = C1841410xuS.LIZ[this.LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return CollectionsKt___CollectionsKt.sortedWith(dataList, this.LIZJ);
            }
            throw new NoWhenBranchMatchedException();
        }
        return dataList;
    }
}
