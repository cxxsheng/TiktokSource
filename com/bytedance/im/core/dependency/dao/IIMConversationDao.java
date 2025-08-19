package com.bytedance.im.core.dependency.dao;

import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao;
import java.util.Collections;

/* loaded from: classes37.dex */
public interface IIMConversationDao extends IIMConversationCommonDao, IIMConversationBoxDao, IIMConversationLabelDao, IIMConversationOpDao, IIMConversationUnreadDao, IIMConversationIndexDao, IIMConversationIntegrityDao, IIMConversationLastMsgDao, IIMConversationThreadDao {
    String getCreator();

    String[] getIndexCreator();

    TableSchema getTableSchema();

    void test();

    /* renamed from: com.bytedance.im.core.dependency.dao.IIMConversationDao$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$test(IIMConversationDao iIMConversationDao) {
        }

        public static TableSchema $default$getTableSchema(IIMConversationDao iIMConversationDao) {
            return new TableSchema("", Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap(), "");
        }
    }
}
