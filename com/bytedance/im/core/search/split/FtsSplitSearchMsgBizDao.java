package com.bytedance.im.core.search.split;

import android.content.ContentValues;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS160S0400000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes37.dex */
public final class FtsSplitSearchMsgBizDao extends FtsSplitBaseDao {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBFTSSearchMsgBizColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBFTSSearchMsgBizColumn[] $VALUES;
        public static final DBFTSSearchMsgBizColumn COLUMN_AWEME_TYPE;
        public static final DBFTSSearchMsgBizColumn COLUMN_CONVERSATION_ID;
        public static final DBFTSSearchMsgBizColumn COLUMN_CREATED_TIME;
        public static final DBFTSSearchMsgBizColumn COLUMN_MSG_UUID;
        public static final DBFTSSearchMsgBizColumn COLUMN_ORDER_INDEX;
        public static final DBFTSSearchMsgBizColumn COLUMN_SEARCH_CONTENT;
        public static final DBFTSSearchMsgBizColumn COLUMN_TYPE;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBFTSSearchMsgBizColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBFTSSearchMsgBizColumn[] values() {
            return (DBFTSSearchMsgBizColumn[]) $VALUES.clone();
        }

        static {
            DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn = new DBFTSSearchMsgBizColumn("COLUMN_MSG_UUID", 0, "msg_uuid", "TEXT PRIMARY KEY");
            COLUMN_MSG_UUID = dBFTSSearchMsgBizColumn;
            DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn2 = new DBFTSSearchMsgBizColumn("COLUMN_SEARCH_CONTENT", 1, "search_content", "TEXT");
            COLUMN_SEARCH_CONTENT = dBFTSSearchMsgBizColumn2;
            DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn3 = new DBFTSSearchMsgBizColumn("COLUMN_CONVERSATION_ID", 2, "conversation_id", "TEXT");
            COLUMN_CONVERSATION_ID = dBFTSSearchMsgBizColumn3;
            DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn4 = new DBFTSSearchMsgBizColumn("COLUMN_ORDER_INDEX", 3, "order_index", "INTEGER");
            COLUMN_ORDER_INDEX = dBFTSSearchMsgBizColumn4;
            DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn5 = new DBFTSSearchMsgBizColumn("COLUMN_CREATED_TIME", 4, "created_time", "INTEGER");
            COLUMN_CREATED_TIME = dBFTSSearchMsgBizColumn5;
            DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn6 = new DBFTSSearchMsgBizColumn("COLUMN_TYPE", 5, "type", "INTEGER");
            COLUMN_TYPE = dBFTSSearchMsgBizColumn6;
            DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn7 = new DBFTSSearchMsgBizColumn("COLUMN_AWEME_TYPE", 6, "aweme_type", "INTEGER");
            COLUMN_AWEME_TYPE = dBFTSSearchMsgBizColumn7;
            DBFTSSearchMsgBizColumn[] dBFTSSearchMsgBizColumnArr = {dBFTSSearchMsgBizColumn, dBFTSSearchMsgBizColumn2, dBFTSSearchMsgBizColumn3, dBFTSSearchMsgBizColumn4, dBFTSSearchMsgBizColumn5, dBFTSSearchMsgBizColumn6, dBFTSSearchMsgBizColumn7};
            $VALUES = dBFTSSearchMsgBizColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBFTSSearchMsgBizColumnArr);
        }

        public static DBFTSSearchMsgBizColumn valueOf(String str) {
            return (DBFTSSearchMsgBizColumn) Enum.valueOf(DBFTSSearchMsgBizColumn.class, str);
        }

        public DBFTSSearchMsgBizColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FtsSplitSearchMsgBizDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final boolean h3(String str) {
        boolean z = false;
        if (str == null || str.length() == 0) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(DBFTSSearchMsgBizColumn.COLUMN_MSG_UUID.getKey());
            sb2.append("=?");
            sb.append(StringBuilderCache.release(sb2));
            g3().delete("fts_search_msg_biz", sb.toString(), new String[]{str});
            z = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.sea.spl15.FtsSplitSearchMsgBizDao", "deleteByMsgUuid", "java/lang/Throwable", ProfileManager.VERSION);
            loge("deleteByMsgUuidFTS", th);
            IMMonitor.LIZLLL(this.imSdkContext, th);
        }
        getIMPerfMonitor().A3(System.currentTimeMillis() - jCurrentTimeMillis, "deleteByMsgUuidFTS");
        return z;
    }

    public final boolean i3(Collection<Message> collection) {
        if (!getSearchUtils().h3() || collection == null || collection.isEmpty()) {
            return true;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        try {
            g3().u3("FtsSplitSearchMsgBizDao.insertOrUpdateList", new ALambdaS160S0400000_41(CollectionsKt___CollectionsKt.filterNotNull(collection), (List<Message>) booleanRef, (Ref.BooleanRef) this, (FtsSplitSearchMsgBizDao) contentValues, (ContentValues) 5));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.sea.spl15.FtsSplitSearchMsgBizDao", "insertOrUpdateList", "java/lang/Throwable", ProfileManager.VERSION);
            loge("insertOrUpdateMsgListFTS", th);
            IMMonitor.LIZLLL(this.imSdkContext, th);
        }
        getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "insertOrUpdateMsgListFTS", null);
        return booleanRef.element;
    }
}
