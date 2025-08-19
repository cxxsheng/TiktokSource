package com.bytedance.im.core.dependency.dao;

import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.model.KvInfo;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMConversationKvDao {
    int LJIJI();

    long LJJJJI(String str);

    List<String> batchGet(List<String> list, String str);

    boolean delete(String str, String str2);

    boolean deleteKey(List<String> list);

    String get(String str, String str2);

    Map<String, Map<String, String>> getAllConversationKV(List<String> list);

    Map<String, String> getConversationAllKV(String str);

    String getCreator();

    String getIndexCreator();

    TableSchema getTableSchema();

    boolean insertOrUpdate(String str, String str2, String str3);

    int insertOrUpdateKV(String str, Map<String, String> map);

    boolean insertOrUpdateKV(String str, String str2, String str3);

    boolean insertOrUpdateKV(String str, List<KvInfo> list);

    boolean insertOrUpdateKV(Map<String, List<KvInfo>> map);

    /* renamed from: com.bytedance.im.core.dependency.dao.IIMConversationKvDao$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static long $default$getConversationKvDiskSize(IIMConversationKvDao iIMConversationKvDao, String str) {
            return 0L;
        }

        public static TableSchema $default$getTableSchema(IIMConversationKvDao iIMConversationKvDao) {
            return new TableSchema("", Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap(), "");
        }
    }

    public enum DBConversationKvColumn implements MarkDb {
        COLUMN_CONV_ID("conv_id", "TEXT"),
        COLUMN_KEY("key", "TEXT"),
        COLUMN_VALUE("value", "TEXT");

        public final String key;
        public final String type;

        DBConversationKvColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }
}
