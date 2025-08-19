package com.bytedance.im.core.dependency.dao;

import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.model.ConversationSettingInfo;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMConversationSettingDao {
    ConversationSettingInfoQueryResult LLLIIII(List<String> list, boolean z);

    boolean delete(String str);

    ConversationSettingInfo get(String str);

    String getCreator();

    Map<String, ConversationSettingInfo> getSettingInfoMap(List<String> list);

    TableSchema getTableSchema();

    boolean hasLocalMuteConversations();

    boolean insertOrUpdate(ConversationSettingInfo conversationSettingInfo);

    /* renamed from: com.bytedance.im.core.dependency.dao.IIMConversationSettingDao$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static ConversationSettingInfoQueryResult $default$getSettingInfoMapForConversationList(IIMConversationSettingDao iIMConversationSettingDao, List list, boolean z) {
            return null;
        }

        public static TableSchema $default$getTableSchema(IIMConversationSettingDao iIMConversationSettingDao) {
            return new TableSchema("", Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap(), "");
        }
    }

    public enum DBConversationSettingColumn implements MarkDb {
        COLUMN_ID("conversation_id", "TEXT PRIMARY KEY"),
        COLUMN_VERSION("info_version", "BIGINT"),
        COLUMN_STICK_TOP("stick_top", "INTEGER"),
        COLUMN_MUTE("mute", "INTEGER"),
        COLUMN_EXT("ext", "TEXT"),
        COLUMN_FAVORITE("favor", "INTEGER");

        public final String key;
        public final String type;

        DBConversationSettingColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }
}
