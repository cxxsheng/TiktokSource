package com.bytedance.im.core.search.split;

import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class FtsSplitSearchMsgFtsDao extends FtsSplitBaseDao {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBFTSSearchMsgNewColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBFTSSearchMsgNewColumn[] $VALUES;
        public static final DBFTSSearchMsgNewColumn COLUMN_SEARCH_CONTENT;
        public final String key;

        public static EnumEntries<DBFTSSearchMsgNewColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public static DBFTSSearchMsgNewColumn[] values() {
            return (DBFTSSearchMsgNewColumn[]) $VALUES.clone();
        }

        static {
            DBFTSSearchMsgNewColumn dBFTSSearchMsgNewColumn = new DBFTSSearchMsgNewColumn("COLUMN_SEARCH_CONTENT", 0, "search_content");
            COLUMN_SEARCH_CONTENT = dBFTSSearchMsgNewColumn;
            DBFTSSearchMsgNewColumn[] dBFTSSearchMsgNewColumnArr = {dBFTSSearchMsgNewColumn};
            $VALUES = dBFTSSearchMsgNewColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBFTSSearchMsgNewColumnArr);
        }

        public static DBFTSSearchMsgNewColumn valueOf(String str) {
            return (DBFTSSearchMsgNewColumn) Enum.valueOf(DBFTSSearchMsgNewColumn.class, str);
        }

        public DBFTSSearchMsgNewColumn(String str, int i, String str2) {
            this.key = str2;
        }
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FtsSplitSearchMsgFtsDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }
}
