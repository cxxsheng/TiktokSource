package com.bytedance.im.core.internal.db.splitdb.migrate;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MigrateProgress implements Serializable {
    public long currentMsgDbMigrateRowId;
    public boolean isConvDbMigrateFinish;
    public boolean isInfoDbMigrateFinish;
    public boolean isMsgDbMigrateFinish;
    public boolean isMsgDbMigrateHasMore;
    public boolean isMsgDbMigratePageFinish;
    public Map<Integer, Map<Integer, List<List<String>>>> migrateMsgDbConversationIdGroup;
    public Map<Integer, Long> msgDbMigrateCursorMap;
    public long nextMsgDbMigrateRowId;

    public final MigrateProgress copy(boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, Map<Integer, Long> map, boolean z5, Map<Integer, Map<Integer, List<List<String>>>> map2) {
        return new MigrateProgress(z, z2, z3, z4, j, j2, map, z5, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MigrateProgress)) {
            return false;
        }
        MigrateProgress migrateProgress = (MigrateProgress) obj;
        return this.isConvDbMigrateFinish == migrateProgress.isConvDbMigrateFinish && this.isInfoDbMigrateFinish == migrateProgress.isInfoDbMigrateFinish && this.isMsgDbMigrateFinish == migrateProgress.isMsgDbMigrateFinish && this.isMsgDbMigratePageFinish == migrateProgress.isMsgDbMigratePageFinish && this.nextMsgDbMigrateRowId == migrateProgress.nextMsgDbMigrateRowId && this.currentMsgDbMigrateRowId == migrateProgress.currentMsgDbMigrateRowId && Intrinsics.areEqual(this.msgDbMigrateCursorMap, migrateProgress.msgDbMigrateCursorMap) && this.isMsgDbMigrateHasMore == migrateProgress.isMsgDbMigrateHasMore && Intrinsics.areEqual(this.migrateMsgDbConversationIdGroup, migrateProgress.migrateMsgDbConversationIdGroup);
    }

    public int hashCode() {
        int i = (((((this.isConvDbMigrateFinish ? 1231 : 1237) * 31) + (this.isInfoDbMigrateFinish ? 1231 : 1237)) * 31) + (this.isMsgDbMigrateFinish ? 1231 : 1237)) * 31;
        int i2 = this.isMsgDbMigratePageFinish ? 1231 : 1237;
        long j = this.nextMsgDbMigrateRowId;
        int i3 = (((i + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.currentMsgDbMigrateRowId;
        int i4 = (i3 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Map<Integer, Long> map = this.msgDbMigrateCursorMap;
        int iHashCode = (((i4 + (map == null ? 0 : map.hashCode())) * 31) + (this.isMsgDbMigrateHasMore ? 1231 : 1237)) * 31;
        Map<Integer, Map<Integer, List<List<String>>>> map2 = this.migrateMsgDbConversationIdGroup;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final long getCurrentMsgDbMigrateRowId() {
        return this.currentMsgDbMigrateRowId;
    }

    public final Map<Integer, Map<Integer, List<List<String>>>> getMigrateMsgDbConversationIdGroup() {
        return this.migrateMsgDbConversationIdGroup;
    }

    public final Map<Integer, Long> getMsgDbMigrateCursorMap() {
        return this.msgDbMigrateCursorMap;
    }

    public final long getNextMsgDbMigrateRowId() {
        return this.nextMsgDbMigrateRowId;
    }

    public final boolean isConvDbMigrateFinish() {
        return this.isConvDbMigrateFinish;
    }

    public final boolean isInfoDbMigrateFinish() {
        return this.isInfoDbMigrateFinish;
    }

    public final boolean isMsgDbMigrateFinish() {
        return this.isMsgDbMigrateFinish;
    }

    public final boolean isMsgDbMigrateHasMore() {
        return this.isMsgDbMigrateHasMore;
    }

    public final boolean isMsgDbMigratePageFinish() {
        return this.isMsgDbMigratePageFinish;
    }

    public String toString() {
        String strJoinToString$default;
        StringBuilder sb = new StringBuilder("isConvDbMigrateFinish=");
        sb.append(this.isConvDbMigrateFinish);
        sb.append(", isInfoDbMigrateFinish=");
        sb.append(this.isInfoDbMigrateFinish);
        sb.append(", isMsgDbMigrateFinish=");
        sb.append(this.isMsgDbMigrateFinish);
        sb.append(", isMsgDbMigratePageFinish=");
        sb.append(this.isMsgDbMigratePageFinish);
        sb.append(", nextMsgDbMigrateRowId=");
        sb.append(this.nextMsgDbMigrateRowId);
        sb.append(", currentMsgDbMigrateRowId=");
        sb.append(this.currentMsgDbMigrateRowId);
        sb.append(", msgDbMigrateCursorMap=");
        sb.append(this.msgDbMigrateCursorMap);
        sb.append(", isMsgDbMigrateHasMore=");
        sb.append(this.isMsgDbMigrateHasMore);
        sb.append(", migrateMsgDbConversationIdGroup=[");
        Map<Integer, Map<Integer, List<List<String>>>> map = this.migrateMsgDbConversationIdGroup;
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.size());
            Iterator<Map.Entry<Integer, Map<Integer, List<List<String>>>>> it = map.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry<Integer, Map<Integer, List<List<String>>>> next = it.next();
                int iIntValue = next.getKey().intValue();
                Map<Integer, List<List<String>>> value = next.getValue();
                ArrayList arrayList2 = new ArrayList(value.size());
                Iterator<Map.Entry<Integer, List<List<String>>>> it2 = value.entrySet().iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Integer.valueOf(it2.next().getValue().size()));
                }
                int iSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(arrayList2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("db:");
                sb2.append(iIntValue);
                sb2.append('(');
                sb2.append(iSumOfInt);
                sb2.append(')');
                return StringBuilderCache.release(sb2);
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        sb.append(']');
        return sb.toString();
    }

    public final void setConvDbMigrateFinish(boolean z) {
        this.isConvDbMigrateFinish = z;
    }

    public final void setCurrentMsgDbMigrateRowId(long j) {
        this.currentMsgDbMigrateRowId = j;
    }

    public final void setInfoDbMigrateFinish(boolean z) {
        this.isInfoDbMigrateFinish = z;
    }

    public final void setMigrateMsgDbConversationIdGroup(Map<Integer, Map<Integer, List<List<String>>>> map) {
        this.migrateMsgDbConversationIdGroup = map;
    }

    public final void setMsgDbMigrateCursorMap(Map<Integer, Long> map) {
        this.msgDbMigrateCursorMap = map;
    }

    public final void setMsgDbMigrateFinish(boolean z) {
        this.isMsgDbMigrateFinish = z;
    }

    public final void setMsgDbMigrateHasMore(boolean z) {
        this.isMsgDbMigrateHasMore = z;
    }

    public final void setMsgDbMigratePageFinish(boolean z) {
        this.isMsgDbMigratePageFinish = z;
    }

    public final void setNextMsgDbMigrateRowId(long j) {
        this.nextMsgDbMigrateRowId = j;
    }

    public MigrateProgress(boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, Map<Integer, Long> map, boolean z5, Map<Integer, Map<Integer, List<List<String>>>> map2) {
        this.isConvDbMigrateFinish = z;
        this.isInfoDbMigrateFinish = z2;
        this.isMsgDbMigrateFinish = z3;
        this.isMsgDbMigratePageFinish = z4;
        this.nextMsgDbMigrateRowId = j;
        this.currentMsgDbMigrateRowId = j2;
        this.msgDbMigrateCursorMap = map;
        this.isMsgDbMigrateHasMore = z5;
        this.migrateMsgDbConversationIdGroup = map2;
    }
}
