package com.bytedance.im.core.internal.db;

import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.mi.IMSdkContext;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationSubInfoDao extends SingleDaoProvider implements IIMConversationSubInfoDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final boolean delete(long j) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final void deleteAll() {
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final boolean deleteByParentConversationId(String str) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final void deleteClosedSubConv() {
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final ConversationSubInfo get(long j) {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final String getCreator() {
        return "";
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final boolean insertOrUpdate(ConversationSubInfo subInfo) {
        Intrinsics.checkNotNullParameter(subInfo, "subInfo");
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final List<ConversationSubInfo> getConversationSubInfoByParentConversationId(String str) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final Map<String, ConversationSubInfo> getSubInfoMap(List<Long> list) {
        return MapsKt__MapsKt.emptyMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationSubInfoDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }
}
