package com.bytedance.im.core.internal.db.splitdb;

import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMAttachmentDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationCoreDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationCoreExtDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationMemberDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationMemberReadDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationSettingDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationSettingExtDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMCopyShareMergeListDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMentionDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgKvDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgPropertyDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMShareMergeListDao;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMInfoDBProxy;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class SplitDaoProvider extends MultiInstanceBaseObject {
    public final SplitDbIMCopyShareMergeListDao g3() {
        return (SplitDbIMCopyShareMergeListDao) getInstance(SplitDbIMCopyShareMergeListDao.class);
    }

    public final IMConvDBProxy h3() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (IMConvDBProxy) iMSdkContext.LJIILJJIL(IMConvDBProxy.class);
    }

    public final IMInfoDBProxy i3() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (IMInfoDBProxy) iMSdkContext.LJIILJJIL(IMInfoDBProxy.class);
    }

    public final SplitDbIMConversationCoreExtDao j3() {
        return (SplitDbIMConversationCoreExtDao) getInstance(SplitDbIMConversationCoreExtDao.class);
    }

    public final SplitDbIMConversationSettingExtDao k3() {
        return (SplitDbIMConversationSettingExtDao) getInstance(SplitDbIMConversationSettingExtDao.class);
    }

    public final SplitDbIMAttachmentDao l3() {
        return (SplitDbIMAttachmentDao) getInstance(SplitDbIMAttachmentDao.class);
    }

    public final SplitDbIMConversationCoreDao m3() {
        return (SplitDbIMConversationCoreDao) getInstance(SplitDbIMConversationCoreDao.class);
    }

    public final SplitDbIMConversationDao n3() {
        return (SplitDbIMConversationDao) getInstance(SplitDbIMConversationDao.class);
    }

    public final SplitDbIMConversationMemberDao o3() {
        return (SplitDbIMConversationMemberDao) getInstance(SplitDbIMConversationMemberDao.class);
    }

    public final SplitDbIMConversationMemberReadDao p3() {
        return (SplitDbIMConversationMemberReadDao) getInstance(SplitDbIMConversationMemberReadDao.class);
    }

    public final SplitDbIMConversationSettingDao q3() {
        return (SplitDbIMConversationSettingDao) getInstance(SplitDbIMConversationSettingDao.class);
    }

    public final SplitDbIMMentionDao r3() {
        return (SplitDbIMMentionDao) getInstance(SplitDbIMMentionDao.class);
    }

    public final SplitDbIMMsgDao s3() {
        return (SplitDbIMMsgDao) getInstance(SplitDbIMMsgDao.class);
    }

    public final SplitDbIMMsgKvDao t3() {
        return (SplitDbIMMsgKvDao) getInstance(SplitDbIMMsgKvDao.class);
    }

    public final SplitDbIMMsgPropertyDao u3() {
        return (SplitDbIMMsgPropertyDao) getInstance(SplitDbIMMsgPropertyDao.class);
    }

    public final SplitDbIMShareMergeListDao v3() {
        return (SplitDbIMShareMergeListDao) getInstance(SplitDbIMShareMergeListDao.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDaoProvider(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
