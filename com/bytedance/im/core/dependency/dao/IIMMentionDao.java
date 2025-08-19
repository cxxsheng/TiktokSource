package com.bytedance.im.core.dependency.dao;

import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.model.Message;
import com.coremedia.iso.boxes.UserBox;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMMentionDao {
    int LJIIL();

    Map<String, List<Message>> LLILZ(List<String> list, Map<String, Long> map, boolean z);

    boolean delete(String str);

    boolean deleteAll(String str);

    boolean deleteAll(List<String> list);

    boolean deleteAllMessage(List<String> list);

    String getCreator();

    TableSchema getTableSchema();

    List<Message> getUnreadSelfMentionedMsg(String str, long j);

    Map<String, List<Message>> getUnreadSelfMentionedMsgMap(List<String> list, Map<String, Long> map);

    boolean upsert(Message message);

    /* renamed from: com.bytedance.im.core.dependency.dao.IIMMentionDao$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static TableSchema $default$getTableSchema(IIMMentionDao iIMMentionDao) {
            return new TableSchema("", Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap(), "");
        }

        public static Map $default$getUnreadSelfMentionedForConversationList(IIMMentionDao iIMMentionDao, List list, Map map, boolean z) {
            return new HashMap(0);
        }
    }

    public enum DBMentionColumn implements MarkDb {
        COLUMN_UUID(UserBox.TYPE, "TEXT PRIMARY KEY"),
        COLUMN_CONVERSATION_ID("conversation_id", "TEXT NOT NULL"),
        COLUMN_IDS_STR("ids_str", "TEXT"),
        COLUMN_SENDER_ID("sender_id", "BIGINT"),
        COLUMN_CREATED_TIME("created_time", "INTEGER");

        public final String key;
        public final String type;

        DBMentionColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }
}
