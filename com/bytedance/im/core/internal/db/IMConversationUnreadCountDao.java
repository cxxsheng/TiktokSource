package com.bytedance.im.core.internal.db;

import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationUnreadCountInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationUnreadCountDao extends SingleDaoProvider implements IIMConversationUnreadCountDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final boolean LJJJJIZL(Conversation conversation) {
        return true;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final void buildBatchConvUnreadCountInfo(ICursor iCursor, Map<String, ConversationUnreadCountInfo> map) {
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final void buildSingleConvUnreadCountInfo(ICursor iCursor, ConversationUnreadCountInfo conversationUnreadCountInfo) {
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final boolean clearTableData() {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final boolean deleteUnreadCount(String str) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final String getCreator() {
        return "";
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final String[] getIndexCreator() {
        return new String[0];
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final ConversationUnreadCountInfo.ConversationUnreadCount queryUnreadCountByCidAndType(String str, ConversationUnreadCountInfo.ConversationUnreadCountType conversationUnreadCountType) {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final ConversationUnreadCountInfo queryUnreadCountInfoByCid(String str) {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final Map<String, ConversationUnreadCountInfo> queryUnreadCountInfoByCidList(List<String> list) {
        return new LinkedHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationUnreadCountDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }
}
