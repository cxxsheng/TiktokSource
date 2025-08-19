package com.bytedance.im.core.internal.db.splitdb.dao;

import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.bean.ExtKeyValueVersion;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SplitDbIMConversationSettingDao extends SplitDbBaseDao {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBConversationSettingColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBConversationSettingColumn[] $VALUES;
        public static final DBConversationSettingColumn COLUMN_EXT;
        public static final DBConversationSettingColumn COLUMN_FAVORITE;
        public static final DBConversationSettingColumn COLUMN_ID;
        public static final DBConversationSettingColumn COLUMN_MUTE;
        public static final DBConversationSettingColumn COLUMN_STICK_TOP;
        public static final DBConversationSettingColumn COLUMN_VERSION;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBConversationSettingColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBConversationSettingColumn[] values() {
            return (DBConversationSettingColumn[]) $VALUES.clone();
        }

        static {
            DBConversationSettingColumn dBConversationSettingColumn = new DBConversationSettingColumn("COLUMN_ID", 0, "conversation_id", "TEXT PRIMARY KEY");
            COLUMN_ID = dBConversationSettingColumn;
            DBConversationSettingColumn dBConversationSettingColumn2 = new DBConversationSettingColumn("COLUMN_VERSION", 1, "info_version", "BIGINT");
            COLUMN_VERSION = dBConversationSettingColumn2;
            DBConversationSettingColumn dBConversationSettingColumn3 = new DBConversationSettingColumn("COLUMN_STICK_TOP", 2, "stick_top", "INTEGER");
            COLUMN_STICK_TOP = dBConversationSettingColumn3;
            DBConversationSettingColumn dBConversationSettingColumn4 = new DBConversationSettingColumn("COLUMN_MUTE", 3, "mute", "INTEGER");
            COLUMN_MUTE = dBConversationSettingColumn4;
            DBConversationSettingColumn dBConversationSettingColumn5 = new DBConversationSettingColumn("COLUMN_EXT", 4, "ext", "TEXT");
            COLUMN_EXT = dBConversationSettingColumn5;
            DBConversationSettingColumn dBConversationSettingColumn6 = new DBConversationSettingColumn("COLUMN_FAVORITE", 5, "favor", "INTEGER");
            COLUMN_FAVORITE = dBConversationSettingColumn6;
            DBConversationSettingColumn[] dBConversationSettingColumnArr = {dBConversationSettingColumn, dBConversationSettingColumn2, dBConversationSettingColumn3, dBConversationSettingColumn4, dBConversationSettingColumn5, dBConversationSettingColumn6};
            $VALUES = dBConversationSettingColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBConversationSettingColumnArr);
        }

        public static DBConversationSettingColumn valueOf(String str) {
            return (DBConversationSettingColumn) Enum.valueOf(DBConversationSettingColumn.class, str);
        }

        public DBConversationSettingColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    static {
        new Companion();
    }

    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS conversation_setting(");
        DBConversationSettingColumn[] dBConversationSettingColumnArrValues = DBConversationSettingColumn.values();
        int length = dBConversationSettingColumnArrValues.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            DBConversationSettingColumn dBConversationSettingColumn = dBConversationSettingColumnArrValues[i];
            int i3 = i2 + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(dBConversationSettingColumn.getKey());
            sb2.append(' ');
            sb2.append(dBConversationSettingColumn.getTypeAndConstraint());
            sb.append(StringBuilderCache.release(sb2));
            if (i2 < dBConversationSettingColumnArrValues.length - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            } else {
                sb.append(");");
            }
            i++;
            i2 = i3;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDbIMConversationSettingDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final boolean delete(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBConversationSettingColumn.COLUMN_ID.getKey());
        sb.append("=?");
        boolean zDelete = h3().delete("conversation_setting", StringBuilderCache.release(sb), new String[]{str});
        getReportManager().reportDBCost("SplitDbIMConversationSettingDao.delete(String)", jCurrentTimeMillis);
        return zDelete;
    }

    public final void B3(List<? extends ConversationSettingInfo> list) {
        logi("split conversation settings etx start handleMigratedConvSettingsExt");
        if (list.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        for (ConversationSettingInfo conversationSettingInfo : list) {
            if (!getSPUtils().T3(conversationSettingInfo.getConversationId())) {
                String conversationId = conversationSettingInfo.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                arrayList.add(conversationId);
                if (conversationSettingInfo.getExt() != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Map<String, String> ext = conversationSettingInfo.getExt();
                    Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
                    for (Map.Entry<String, String> entry : ext.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        Intrinsics.checkNotNull(value);
                        arrayList2.add(new ExtKeyValueVersion(key, value, 0L));
                    }
                    map.put(conversationSettingInfo.getConversationId(), arrayList2);
                    sb.append(conversationSettingInfo.getConversationId());
                    sb.append("|");
                }
            }
        }
        k3().B3(arrayList);
        if (k3().y3(map)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("split conversation settings etx migrate ");
            sb2.append((Object) sb);
            logi(StringBuilderCache.release(sb2));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                getSPUtils().u4((String) it.next());
            }
            return;
        }
        loge("split conversation setting ext migrate fail");
    }

    public final boolean C3(List<? extends ConversationSettingInfo> list) {
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        for (ConversationSettingInfo conversationSettingInfo : list) {
            String conversationId = conversationSettingInfo.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            arrayList.add(conversationId);
            if (conversationSettingInfo.getExt() != null) {
                ArrayList arrayList2 = new ArrayList();
                Map<String, String> ext = conversationSettingInfo.getExt();
                Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
                for (Map.Entry<String, String> entry : ext.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    Intrinsics.checkNotNull(value);
                    Long extVersionByKey = conversationSettingInfo.getExtVersionByKey(key);
                    Intrinsics.checkNotNullExpressionValue(extVersionByKey, "getExtVersionByKey(...)");
                    arrayList2.add(new ExtKeyValueVersion(key, value, extVersionByKey.longValue()));
                }
                map.put(conversationSettingInfo.getConversationId(), arrayList2);
                sb.append(conversationSettingInfo.getConversationId());
                sb.append("|");
            }
        }
        boolean zY3 = k3().y3(map);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("split insertOrUpdateIntoSettingExtTable ");
        sb2.append(zY3);
        sb2.append(" for convId ");
        sb2.append((Object) sb);
        logi(StringBuilderCache.release(sb2));
        return zY3;
    }

    public final Map<String, ConversationSettingInfo> getSettingInfoMap(List<String> list) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (List list2 : SplitDbBaseDao.x3(getIMClient().getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit, list)) {
            ICursor iCursor = null;
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT * FROM conversation_setting");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" WHERE ");
                sb2.append(DBConversationSettingColumn.COLUMN_ID.getKey());
                sb2.append(" IN (");
                sb.append(StringBuilderCache.release(sb2));
                sb.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list2));
                sb.append(")");
                IMConvDBProxy iMConvDBProxyH3 = h3();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
                if (iCursorX3 != null) {
                    A3(iCursorX3, linkedHashMap);
                    iCursor = iCursorX3;
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        getReportManager().reportDBCost("SplitDbIMConversationSettingDao.getSettingInfoMap(List)", jCurrentTimeMillis);
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean insertOrUpdate(com.bytedance.im.core.model.ConversationSettingInfo r15) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationSettingDao.insertOrUpdate(com.bytedance.im.core.model.ConversationSettingInfo):boolean");
    }

    public final ConversationSettingInfo z3(ICursor iCursor) {
        ConversationSettingInfo conversationSettingInfo = new ConversationSettingInfo();
        conversationSettingInfo.setConversationId(iCursor.getString(iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_ID.getKey())));
        conversationSettingInfo.setVersion(iCursor.getLong(iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_VERSION.getKey())));
        conversationSettingInfo.setStickTop(iCursor.getInt(iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_STICK_TOP.getKey())));
        conversationSettingInfo.setMute(iCursor.getInt(iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_MUTE.getKey())));
        if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && getSPUtils().T3(conversationSettingInfo.getConversationId())) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(conversationSettingInfo.getConversationId());
            Pair<Map<String, String>, Map<String, Long>> pair = k3().D3(arrayList).get(conversationSettingInfo.getConversationId());
            if (pair != null) {
                conversationSettingInfo.setExt(pair.getFirst());
                conversationSettingInfo.setExtVersionMap(pair.getSecond());
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("split error when query conversation settings ext in buildSettingInfo ");
                sb.append(conversationSettingInfo.getConversationId());
                loge(StringBuilderCache.release(sb));
                if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext)) {
                    if (getIMClient().getOptions().serializeExtOpt) {
                        conversationSettingInfo.setExtStrOpt(iCursor.getString(iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_EXT.getKey())));
                    } else {
                        conversationSettingInfo.setExtStr(iCursor.getString(iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_EXT.getKey())));
                    }
                }
            }
        } else if (getIMClient().getOptions().serializeExtOpt) {
            conversationSettingInfo.setExtStrOpt(iCursor.getString(iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_EXT.getKey())));
        } else {
            conversationSettingInfo.setExtStr(iCursor.getString(iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_EXT.getKey())));
        }
        conversationSettingInfo.setFavor(iCursor.getInt(iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_FAVORITE.getKey())));
        if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && !getSPUtils().T3(conversationSettingInfo.getConversationId())) {
            B3(CollectionsKt__CollectionsKt.arrayListOf(conversationSettingInfo));
        }
        return conversationSettingInfo;
    }

    public final void y3(ISQLiteStatement iSQLiteStatement, ConversationSettingInfo conversationSettingInfo) {
        iSQLiteStatement.clearBindings();
        int iOrdinal = DBConversationSettingColumn.COLUMN_ID.ordinal() + 1;
        String conversationId = conversationSettingInfo.getConversationId();
        String str = "";
        if (conversationId == null) {
            conversationId = "";
        }
        iSQLiteStatement.bindString(iOrdinal, conversationId);
        iSQLiteStatement.bindLong(DBConversationSettingColumn.COLUMN_VERSION.ordinal() + 1, conversationSettingInfo.getVersion());
        iSQLiteStatement.bindLong(DBConversationSettingColumn.COLUMN_STICK_TOP.ordinal() + 1, conversationSettingInfo.getStickTop());
        iSQLiteStatement.bindLong(DBConversationSettingColumn.COLUMN_MUTE.ordinal() + 1, conversationSettingInfo.getMute());
        if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext)) {
            if (getIMClient().getOptions().serializeExtOpt) {
                int iOrdinal2 = DBConversationSettingColumn.COLUMN_EXT.ordinal() + 1;
                String extStrOpt = conversationSettingInfo.getExtStrOpt();
                if (extStrOpt != null) {
                    str = extStrOpt;
                }
                iSQLiteStatement.bindString(iOrdinal2, str);
            } else {
                int iOrdinal3 = DBConversationSettingColumn.COLUMN_EXT.ordinal() + 1;
                String extStr = conversationSettingInfo.getExtStr();
                if (extStr != null) {
                    str = extStr;
                }
                iSQLiteStatement.bindString(iOrdinal3, str);
            }
        }
        iSQLiteStatement.bindLong(1 + DBConversationSettingColumn.COLUMN_FAVORITE.ordinal(), conversationSettingInfo.getFavor());
    }

    public final void A3(ICursor iCursor, Map<String, ConversationSettingInfo> map) {
        int columnIndex = iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_ID.getKey());
        int columnIndex2 = iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_VERSION.getKey());
        int columnIndex3 = iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_STICK_TOP.getKey());
        int columnIndex4 = iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_MUTE.getKey());
        int columnIndex5 = iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_EXT.getKey());
        int columnIndex6 = iCursor.getColumnIndex(DBConversationSettingColumn.COLUMN_FAVORITE.getKey());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (iCursor.moveToNext()) {
            String string = iCursor.getString(columnIndex);
            if (string != null) {
                ConversationSettingInfo conversationSettingInfo = new ConversationSettingInfo();
                conversationSettingInfo.setConversationId(string);
                conversationSettingInfo.setVersion(iCursor.getLong(columnIndex2));
                conversationSettingInfo.setStickTop(iCursor.getInt(columnIndex3));
                conversationSettingInfo.setMute(iCursor.getInt(columnIndex4));
                if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && getSPUtils().T3(string)) {
                    arrayList.add(string);
                    linkedHashMap.put(string, iCursor.getString(columnIndex5));
                } else {
                    if (getIMClient().getOptions().serializeExtOpt) {
                        conversationSettingInfo.setExtStrOpt(iCursor.getString(columnIndex5));
                    } else {
                        conversationSettingInfo.setExtStr(iCursor.getString(columnIndex5));
                    }
                    arrayList2.add(conversationSettingInfo);
                }
                conversationSettingInfo.setFavor(iCursor.getInt(columnIndex6));
                map.put(string, conversationSettingInfo);
            }
        }
        if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext)) {
            Map<String, Pair<Map<String, String>, Map<String, Long>>> mapD3 = k3().D3(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                ConversationSettingInfo conversationSettingInfo2 = (ConversationSettingInfo) ((LinkedHashMap) map).get(str);
                Pair<Map<String, String>, Map<String, Long>> pair = mapD3.get(str);
                if (pair != null && conversationSettingInfo2 != null) {
                    conversationSettingInfo2.setExt(pair.getFirst());
                    conversationSettingInfo2.setExtVersionMap(pair.getSecond());
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("split error when query conversation settings ext in buildValueList, convId: ");
                    sb.append(str);
                    loge(StringBuilderCache.release(sb));
                    if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext) && conversationSettingInfo2 != null) {
                        if (getIMClient().getOptions().serializeExtOpt) {
                            conversationSettingInfo2.setExtStrOpt((String) linkedHashMap.get(str));
                        } else {
                            conversationSettingInfo2.setExtStr((String) linkedHashMap.get(str));
                        }
                    }
                }
            }
            B3(arrayList2);
        }
    }
}
