package com.bytedance.im.core.dependency.dao;

import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.model.ConversationCoreInfo;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMConversationCoreDao {
    boolean LJJJJJL(String str, ConversationCoreInfo conversationCoreInfo);

    ConversationCoreInfoQueryResult LJLLJ(List<String> list, boolean z);

    void buildIndex();

    boolean delete(String str, boolean z);

    ConversationCoreInfo get(String str);

    List<ConversationCoreInfo> getAll(List<String> list);

    String getConsultConversationId(String str);

    Map<String, ConversationCoreInfo> getCoreInfoMap(List<String> list);

    String getCreator();

    List<String> getCreatorInvalidConIds();

    TableSchema getTableSchema();

    boolean insertOrUpdate(ConversationCoreInfo conversationCoreInfo);

    void updateCreatorUid();

    boolean updateName(String str, String str2);

    /* renamed from: com.bytedance.im.core.dependency.dao.IIMConversationCoreDao$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static ConversationCoreInfoQueryResult $default$getCoreInfoMapForConversationList(IIMConversationCoreDao iIMConversationCoreDao, List list, boolean z) {
            return null;
        }

        public static TableSchema $default$getTableSchema(IIMConversationCoreDao iIMConversationCoreDao) {
            return new TableSchema("", Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap(), "");
        }
    }

    public enum DBConversationCoreColumn implements MarkDb {
        COLUMN_ID("conversation_id", "TEXT PRIMARY KEY"),
        COLUMN_VERSION("info_version", "BIGINT"),
        COLUMN_NAME("name", "TEXT"),
        COLUMN_DESC("desc", "TEXT"),
        COLUMN_ICON("icon", "TEXT"),
        COLUMN_NOTICE("notice", "TEXT"),
        COLUMN_OWNER_ID("owner_id", "INTEGER DEFAULT -1"),
        COLUMN_SEC_OWNER("sec_owner", "TEXT"),
        COLUMN_SILENT("silent", "INTEGER DEFAULT 0"),
        COLUMN_SILENT_NORMAL_ONLY("silent_normal_only", "INTEGER DEFAULT 0"),
        COLUMN_MODE("mode", "INTEGER DEFAULT -1"),
        COLUMN_EXT("ext", "TEXT"),
        COLUMN_CREATOR_UID("creator_uid", "INTEGER DEFAULT -1"),
        COLUMN_CREATE_TIME("create_time", "INTEGER"),
        COLUMN_SILENT_SOURCE("silent_source", "INTEGER DEFAULT 0"),
        COLUMN_SILENT_UTIL_TIME("silent_util_time", "INTEGER DEFAULT 0");

        public final String key;
        public final String type;

        DBConversationCoreColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }
}
