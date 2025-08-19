package com.bytedance.im.core.internal.db.splitdb.dao;

import android.content.ContentValues;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.bean.ExtKeyValueVersion;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SplitDbIMConversationCoreDao extends SplitDbBaseDao {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBConversationCoreColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBConversationCoreColumn[] $VALUES;
        public static final DBConversationCoreColumn COLUMN_CREATE_TIME;
        public static final DBConversationCoreColumn COLUMN_CREATOR_UID;
        public static final DBConversationCoreColumn COLUMN_DESC;
        public static final DBConversationCoreColumn COLUMN_EXT;
        public static final DBConversationCoreColumn COLUMN_ICON;
        public static final DBConversationCoreColumn COLUMN_ID;
        public static final DBConversationCoreColumn COLUMN_MODE;
        public static final DBConversationCoreColumn COLUMN_NAME;
        public static final DBConversationCoreColumn COLUMN_NOTICE;
        public static final DBConversationCoreColumn COLUMN_OWNER_ID;
        public static final DBConversationCoreColumn COLUMN_SEC_OWNER;
        public static final DBConversationCoreColumn COLUMN_SILENT;
        public static final DBConversationCoreColumn COLUMN_SILENT_NORMAL_ONLY;
        public static final DBConversationCoreColumn COLUMN_SILENT_SOURCE;
        public static final DBConversationCoreColumn COLUMN_SILENT_UNTIL_TIME;
        public static final DBConversationCoreColumn COLUMN_VERSION;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBConversationCoreColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBConversationCoreColumn[] values() {
            return (DBConversationCoreColumn[]) $VALUES.clone();
        }

        static {
            DBConversationCoreColumn dBConversationCoreColumn = new DBConversationCoreColumn("COLUMN_ID", 0, "conversation_id", "TEXT PRIMARY KEY");
            COLUMN_ID = dBConversationCoreColumn;
            DBConversationCoreColumn dBConversationCoreColumn2 = new DBConversationCoreColumn("COLUMN_VERSION", 1, "info_version", "BIGINT");
            COLUMN_VERSION = dBConversationCoreColumn2;
            DBConversationCoreColumn dBConversationCoreColumn3 = new DBConversationCoreColumn("COLUMN_NAME", 2, "name", "TEXT");
            COLUMN_NAME = dBConversationCoreColumn3;
            DBConversationCoreColumn dBConversationCoreColumn4 = new DBConversationCoreColumn("COLUMN_DESC", 3, "desc", "TEXT");
            COLUMN_DESC = dBConversationCoreColumn4;
            DBConversationCoreColumn dBConversationCoreColumn5 = new DBConversationCoreColumn("COLUMN_ICON", 4, "icon", "TEXT");
            COLUMN_ICON = dBConversationCoreColumn5;
            DBConversationCoreColumn dBConversationCoreColumn6 = new DBConversationCoreColumn("COLUMN_NOTICE", 5, "notice", "TEXT");
            COLUMN_NOTICE = dBConversationCoreColumn6;
            DBConversationCoreColumn dBConversationCoreColumn7 = new DBConversationCoreColumn("COLUMN_OWNER_ID", 6, "owner_id", "INTEGER DEFAULT -1");
            COLUMN_OWNER_ID = dBConversationCoreColumn7;
            DBConversationCoreColumn dBConversationCoreColumn8 = new DBConversationCoreColumn("COLUMN_SEC_OWNER", 7, "sec_owner", "TEXT");
            COLUMN_SEC_OWNER = dBConversationCoreColumn8;
            DBConversationCoreColumn dBConversationCoreColumn9 = new DBConversationCoreColumn("COLUMN_SILENT", 8, "silent", "INTEGER DEFAULT 0");
            COLUMN_SILENT = dBConversationCoreColumn9;
            DBConversationCoreColumn dBConversationCoreColumn10 = new DBConversationCoreColumn("COLUMN_SILENT_NORMAL_ONLY", 9, "silent_normal_only", "INTEGER DEFAULT 0");
            COLUMN_SILENT_NORMAL_ONLY = dBConversationCoreColumn10;
            DBConversationCoreColumn dBConversationCoreColumn11 = new DBConversationCoreColumn("COLUMN_MODE", 10, "mode", "INTEGER DEFAULT -1");
            COLUMN_MODE = dBConversationCoreColumn11;
            DBConversationCoreColumn dBConversationCoreColumn12 = new DBConversationCoreColumn("COLUMN_EXT", 11, "ext", "TEXT");
            COLUMN_EXT = dBConversationCoreColumn12;
            DBConversationCoreColumn dBConversationCoreColumn13 = new DBConversationCoreColumn("COLUMN_CREATOR_UID", 12, "creator_uid", "INTEGER DEFAULT -1");
            COLUMN_CREATOR_UID = dBConversationCoreColumn13;
            DBConversationCoreColumn dBConversationCoreColumn14 = new DBConversationCoreColumn("COLUMN_CREATE_TIME", 13, "create_time", "INTEGER");
            COLUMN_CREATE_TIME = dBConversationCoreColumn14;
            DBConversationCoreColumn dBConversationCoreColumn15 = new DBConversationCoreColumn("COLUMN_SILENT_SOURCE", 14, "silent_source", "INTEGER DEFAULT 0");
            COLUMN_SILENT_SOURCE = dBConversationCoreColumn15;
            DBConversationCoreColumn dBConversationCoreColumn16 = new DBConversationCoreColumn("COLUMN_SILENT_UNTIL_TIME", 15, "silent_until_time", "INTEGER DEFAULT 0");
            COLUMN_SILENT_UNTIL_TIME = dBConversationCoreColumn16;
            DBConversationCoreColumn[] dBConversationCoreColumnArr = {dBConversationCoreColumn, dBConversationCoreColumn2, dBConversationCoreColumn3, dBConversationCoreColumn4, dBConversationCoreColumn5, dBConversationCoreColumn6, dBConversationCoreColumn7, dBConversationCoreColumn8, dBConversationCoreColumn9, dBConversationCoreColumn10, dBConversationCoreColumn11, dBConversationCoreColumn12, dBConversationCoreColumn13, dBConversationCoreColumn14, dBConversationCoreColumn15, dBConversationCoreColumn16};
            $VALUES = dBConversationCoreColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBConversationCoreColumnArr);
        }

        public static DBConversationCoreColumn valueOf(String str) {
            return (DBConversationCoreColumn) Enum.valueOf(DBConversationCoreColumn.class, str);
        }

        public DBConversationCoreColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    static {
        new Companion();
    }

    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS conversation_core(");
        DBConversationCoreColumn[] dBConversationCoreColumnArrValues = DBConversationCoreColumn.values();
        int length = dBConversationCoreColumnArrValues.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            DBConversationCoreColumn dBConversationCoreColumn = dBConversationCoreColumnArrValues[i];
            int i3 = i2 + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(dBConversationCoreColumn.getKey());
            sb2.append(' ');
            sb2.append(dBConversationCoreColumn.getTypeAndConstraint());
            sb.append(StringBuilderCache.release(sb2));
            if (i2 < dBConversationCoreColumnArrValues.length - 1) {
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
    public SplitDbIMConversationCoreDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final boolean delete(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBConversationCoreColumn.COLUMN_ID.getKey());
        sb.append("=?");
        boolean zDelete = h3().delete("conversation_core", StringBuilderCache.release(sb), new String[]{str});
        getReportManager().reportDBCost("SplitDbIMConversationCoreDao.delete(String)", jCurrentTimeMillis);
        return zDelete;
    }

    public final void B3(List<? extends ConversationCoreInfo> list) {
        logDbFlow("split conversation core etx start handleMigratedConvCoreExt");
        if (list.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        for (ConversationCoreInfo conversationCoreInfo : list) {
            if (!getSPUtils().S3(conversationCoreInfo.getConversationId())) {
                String conversationId = conversationCoreInfo.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                arrayList.add(conversationId);
                if (conversationCoreInfo.getExt() != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Map<String, String> ext = conversationCoreInfo.getExt();
                    Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
                    for (Map.Entry<String, String> entry : ext.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        Intrinsics.checkNotNull(value);
                        arrayList2.add(new ExtKeyValueVersion(key, value, 0L));
                    }
                    map.put(conversationCoreInfo.getConversationId(), arrayList2);
                    sb.append(conversationCoreInfo.getConversationId());
                    sb.append("|");
                }
            }
        }
        j3().B3(arrayList);
        if (j3().y3(map)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("split conversation core etx migrate ");
            sb2.append((Object) sb);
            logi(StringBuilderCache.release(sb2));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                getSPUtils().t4((String) it.next());
            }
            return;
        }
        loge("split conversation core ext migrate fail");
    }

    public final boolean C3(List<? extends ConversationCoreInfo> list) {
        StringBuilder sb = new StringBuilder();
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (ConversationCoreInfo conversationCoreInfo : list) {
            String conversationId = conversationCoreInfo.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            arrayList.add(conversationId);
            if (conversationCoreInfo.getExt() != null) {
                ArrayList arrayList2 = new ArrayList();
                Map<String, String> ext = conversationCoreInfo.getExt();
                Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
                for (Map.Entry<String, String> entry : ext.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    Intrinsics.checkNotNull(value);
                    Long extVersionByKey = conversationCoreInfo.getExtVersionByKey(key);
                    Intrinsics.checkNotNullExpressionValue(extVersionByKey, "getExtVersionByKey(...)");
                    arrayList2.add(new ExtKeyValueVersion(key, value, extVersionByKey.longValue()));
                }
                map.put(conversationCoreInfo.getConversationId(), arrayList2);
                sb.append(conversationCoreInfo.getConversationId());
                sb.append("|");
            }
        }
        boolean zY3 = j3().y3(map);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("split insertOrUpdateCoreExtIntoCoreExtTable ");
        sb2.append(zY3);
        sb2.append(" for conv id : ");
        sb2.append((Object) sb);
        logi(StringBuilderCache.release(sb2));
        return zY3;
    }

    public final boolean insertOrUpdate(ConversationCoreInfo conversationCoreInfo) {
        String conversationId;
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ISQLiteDatabase iSQLiteDatabase = null;
        if (conversationCoreInfo != null) {
            conversationId = conversationCoreInfo.getConversationId();
        } else {
            conversationId = null;
        }
        if (conversationCoreInfo == null || conversationId == null || conversationId.length() == 0) {
            return false;
        }
        try {
            ISQLiteDatabase iSQLiteDatabaseT3 = h3().t3("IMConversationCoreDao.insertOrUpdate");
            try {
                if (h3().z3("conversation_core", A3(conversationCoreInfo), null) > 0) {
                    z = true;
                } else {
                    z = false;
                }
                try {
                    boolean zC3 = C3(CollectionsKt__CollectionsKt.arrayListOf(conversationCoreInfo));
                    h3().j3(iSQLiteDatabaseT3, "IMConversationCoreDao.insertOrUpdate", true);
                    if (zC3) {
                        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(conversationCoreInfo);
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListArrayListOf, 10));
                        Iterator it = arrayListArrayListOf.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((ConversationCoreInfo) it.next()).getConversationId());
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            getSPUtils().t4((String) it2.next());
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl12", "insoru", "java/lang/Throwable", ProfileManager.VERSION);
                        loge("IMConversationCoreDao.insertOrUpdate", th);
                        IMMonitor.LIZLLL(this.imSdkContext, th);
                        getReportManager().reportDBCost("SplitDbIMConversationCoreDao.insertOrUpdate(ConversationCoreInfo)", jCurrentTimeMillis);
                        return z;
                    } finally {
                        h3().j3(iSQLiteDatabaseT3, "IMConversationCoreDao.insertOrUpdate", false);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                iSQLiteDatabase = iSQLiteDatabaseT3;
                iSQLiteDatabaseT3 = iSQLiteDatabase;
                z = false;
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl12", "insoru", "java/lang/Throwable", ProfileManager.VERSION);
                loge("IMConversationCoreDao.insertOrUpdate", th);
                IMMonitor.LIZLLL(this.imSdkContext, th);
                getReportManager().reportDBCost("SplitDbIMConversationCoreDao.insertOrUpdate(ConversationCoreInfo)", jCurrentTimeMillis);
                return z;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        getReportManager().reportDBCost("SplitDbIMConversationCoreDao.insertOrUpdate(ConversationCoreInfo)", jCurrentTimeMillis);
        return z;
    }

    public final ContentValues A3(ConversationCoreInfo conversationCoreInfo) {
        ContentValues contentValues = new ContentValues();
        String key = DBConversationCoreColumn.COLUMN_ID.getKey();
        String conversationId = conversationCoreInfo.getConversationId();
        String str = "";
        if (conversationId == null) {
            conversationId = "";
        }
        contentValues.put(key, conversationId);
        contentValues.put(DBConversationCoreColumn.COLUMN_VERSION.getKey(), Long.valueOf(conversationCoreInfo.getVersion()));
        String key2 = DBConversationCoreColumn.COLUMN_NAME.getKey();
        String name = conversationCoreInfo.getName();
        if (name == null) {
            name = "";
        }
        contentValues.put(key2, name);
        String key3 = DBConversationCoreColumn.COLUMN_DESC.getKey();
        String desc = conversationCoreInfo.getDesc();
        if (desc == null) {
            desc = "";
        }
        contentValues.put(key3, desc);
        String key4 = DBConversationCoreColumn.COLUMN_ICON.getKey();
        String icon = conversationCoreInfo.getIcon();
        if (icon == null) {
            icon = "";
        }
        contentValues.put(key4, icon);
        String key5 = DBConversationCoreColumn.COLUMN_NOTICE.getKey();
        String notice = conversationCoreInfo.getNotice();
        if (notice == null) {
            notice = "";
        }
        contentValues.put(key5, notice);
        contentValues.put(DBConversationCoreColumn.COLUMN_OWNER_ID.getKey(), Long.valueOf(conversationCoreInfo.getOwner()));
        String key6 = DBConversationCoreColumn.COLUMN_SEC_OWNER.getKey();
        String secOwner = conversationCoreInfo.getSecOwner();
        if (secOwner == null) {
            secOwner = "";
        }
        contentValues.put(key6, secOwner);
        contentValues.put(DBConversationCoreColumn.COLUMN_SILENT.getKey(), Integer.valueOf(conversationCoreInfo.getSilent()));
        contentValues.put(DBConversationCoreColumn.COLUMN_SILENT_NORMAL_ONLY.getKey(), Integer.valueOf(conversationCoreInfo.getSilentNormalOnly()));
        contentValues.put(DBConversationCoreColumn.COLUMN_MODE.getKey(), Integer.valueOf(conversationCoreInfo.getMode()));
        if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext)) {
            if (getIMClient().getOptions().serializeExtOpt) {
                String key7 = DBConversationCoreColumn.COLUMN_EXT.getKey();
                String extStrOpt = conversationCoreInfo.getExtStrOpt();
                if (extStrOpt != null) {
                    str = extStrOpt;
                }
                contentValues.put(key7, str);
            } else {
                String key8 = DBConversationCoreColumn.COLUMN_EXT.getKey();
                String extStr = conversationCoreInfo.getExtStr();
                if (extStr != null) {
                    str = extStr;
                }
                contentValues.put(key8, str);
            }
        }
        contentValues.put(DBConversationCoreColumn.COLUMN_CREATOR_UID.getKey(), Long.valueOf(conversationCoreInfo.getCreatorUid()));
        contentValues.put(DBConversationCoreColumn.COLUMN_CREATE_TIME.getKey(), Long.valueOf(conversationCoreInfo.getCreateTime()));
        contentValues.put(DBConversationCoreColumn.COLUMN_SILENT_SOURCE.getKey(), Integer.valueOf(conversationCoreInfo.getSilentSource()));
        contentValues.put(DBConversationCoreColumn.COLUMN_SILENT_UNTIL_TIME.getKey(), Long.valueOf(conversationCoreInfo.getSilentUtilTime()));
        return contentValues;
    }

    public final ConversationCoreInfo y3(ICursor iCursor) {
        ConversationCoreInfo conversationCoreInfo = new ConversationCoreInfo();
        conversationCoreInfo.setConversationId(iCursor.getString(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_ID.getKey())));
        conversationCoreInfo.setVersion(iCursor.getLong(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_VERSION.getKey())));
        conversationCoreInfo.setName(iCursor.getString(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_NAME.getKey())));
        conversationCoreInfo.setIcon(iCursor.getString(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_ICON.getKey())));
        conversationCoreInfo.setDesc(iCursor.getString(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_DESC.getKey())));
        conversationCoreInfo.setNotice(iCursor.getString(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_NOTICE.getKey())));
        conversationCoreInfo.setOwner(iCursor.getLong(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_OWNER_ID.getKey())));
        conversationCoreInfo.setSecOwner(iCursor.getString(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_SEC_OWNER.getKey())));
        conversationCoreInfo.setSilent(iCursor.getInt(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_SILENT.getKey())));
        conversationCoreInfo.setSilentNormalOnly(iCursor.getInt(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_SILENT_NORMAL_ONLY.getKey())));
        conversationCoreInfo.setMode(iCursor.getInt(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_MODE.getKey())));
        if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && getSPUtils().S3(conversationCoreInfo.getConversationId())) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(conversationCoreInfo.getConversationId());
            Pair<Map<String, String>, Map<String, Long>> pair = j3().D3(arrayList).get(conversationCoreInfo.getConversationId());
            if (pair != null) {
                conversationCoreInfo.setExt(pair.getFirst());
                conversationCoreInfo.setExtVersionMap(pair.getSecond());
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("split error when query conversation core ext in buildCoreInfo, convId: ");
                sb.append(conversationCoreInfo.getConversationId());
                loge(StringBuilderCache.release(sb));
                if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext)) {
                    if (getIMClient().getOptions().serializeExtOpt) {
                        conversationCoreInfo.setExtStrOpt(iCursor.getString(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_EXT.getKey())));
                    } else {
                        conversationCoreInfo.setExtStr(iCursor.getString(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_EXT.getKey())));
                    }
                }
            }
        } else if (getIMClient().getOptions().serializeExtOpt) {
            conversationCoreInfo.setExtStrOpt(iCursor.getString(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_EXT.getKey())));
        } else {
            conversationCoreInfo.setExtStr(iCursor.getString(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_EXT.getKey())));
        }
        conversationCoreInfo.setCreatorUid(iCursor.getLong(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_CREATOR_UID.getKey())));
        conversationCoreInfo.setCreateTime(iCursor.getLong(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_CREATE_TIME.getKey())));
        conversationCoreInfo.setSilentSource(iCursor.getInt(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_SILENT_SOURCE.getKey())));
        conversationCoreInfo.setSilentUtilTime(iCursor.getLong(iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_SILENT_UNTIL_TIME.getKey())));
        if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && !getSPUtils().S3(conversationCoreInfo.getConversationId())) {
            B3(CollectionsKt__CollectionsKt.arrayListOf(conversationCoreInfo));
        }
        return conversationCoreInfo;
    }

    public final void z3(ICursor iCursor, Map<String, ConversationCoreInfo> map) {
        int columnIndex = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_ID.getKey());
        int columnIndex2 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_VERSION.getKey());
        int columnIndex3 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_NAME.getKey());
        int columnIndex4 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_ICON.getKey());
        int columnIndex5 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_DESC.getKey());
        int columnIndex6 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_NOTICE.getKey());
        int columnIndex7 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_OWNER_ID.getKey());
        int columnIndex8 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_SEC_OWNER.getKey());
        int columnIndex9 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_SILENT.getKey());
        int columnIndex10 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_SILENT_NORMAL_ONLY.getKey());
        int columnIndex11 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_MODE.getKey());
        int columnIndex12 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_EXT.getKey());
        int columnIndex13 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_CREATOR_UID.getKey());
        int columnIndex14 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_CREATE_TIME.getKey());
        int columnIndex15 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_SILENT_SOURCE.getKey());
        int columnIndex16 = iCursor.getColumnIndex(DBConversationCoreColumn.COLUMN_SILENT_UNTIL_TIME.getKey());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (iCursor.moveToNext()) {
            String string = iCursor.getString(columnIndex);
            if (string != null) {
                ConversationCoreInfo conversationCoreInfo = new ConversationCoreInfo();
                conversationCoreInfo.setConversationId(string);
                conversationCoreInfo.setVersion(iCursor.getLong(columnIndex2));
                conversationCoreInfo.setName(iCursor.getString(columnIndex3));
                conversationCoreInfo.setIcon(iCursor.getString(columnIndex4));
                conversationCoreInfo.setDesc(iCursor.getString(columnIndex5));
                conversationCoreInfo.setNotice(iCursor.getString(columnIndex6));
                conversationCoreInfo.setOwner(iCursor.getLong(columnIndex7));
                conversationCoreInfo.setSecOwner(iCursor.getString(columnIndex8));
                conversationCoreInfo.setSilent(iCursor.getInt(columnIndex9));
                conversationCoreInfo.setSilentNormalOnly(iCursor.getInt(columnIndex10));
                conversationCoreInfo.setMode(iCursor.getInt(columnIndex11));
                if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && getSPUtils().S3(conversationCoreInfo.getConversationId())) {
                    String conversationId = conversationCoreInfo.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    arrayList.add(conversationId);
                    linkedHashMap.put(string, iCursor.getString(columnIndex12));
                } else {
                    if (getIMClient().getOptions().serializeExtOpt) {
                        conversationCoreInfo.setExtStrOpt(iCursor.getString(columnIndex12));
                    } else {
                        conversationCoreInfo.setExtStr(iCursor.getString(columnIndex12));
                    }
                    arrayList2.add(conversationCoreInfo);
                }
                conversationCoreInfo.setCreatorUid(iCursor.getLong(columnIndex13));
                conversationCoreInfo.setCreateTime(iCursor.getLong(columnIndex14));
                conversationCoreInfo.setSilentSource(iCursor.getInt(columnIndex15));
                conversationCoreInfo.setSilentUtilTime(iCursor.getLong(columnIndex16));
                map.put(string, conversationCoreInfo);
            }
        }
        if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext)) {
            Map<String, Pair<Map<String, String>, Map<String, Long>>> mapD3 = j3().D3(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                ConversationCoreInfo conversationCoreInfo2 = (ConversationCoreInfo) ((LinkedHashMap) map).get(str);
                Pair<Map<String, String>, Map<String, Long>> pair = mapD3.get(str);
                if (pair != null && conversationCoreInfo2 != null) {
                    conversationCoreInfo2.setExt(pair.getFirst());
                    conversationCoreInfo2.setExtVersionMap(pair.getSecond());
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("split error when query conversation core ext in buildCoreInfoMap, convId: ");
                    sb.append(str);
                    loge(StringBuilderCache.release(sb));
                    if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext) && conversationCoreInfo2 != null) {
                        if (getIMClient().getOptions().serializeExtOpt) {
                            conversationCoreInfo2.setExtStrOpt((String) linkedHashMap.get(str));
                        } else {
                            conversationCoreInfo2.setExtStr((String) linkedHashMap.get(str));
                        }
                    }
                }
            }
            B3(arrayList2);
        }
    }
}
