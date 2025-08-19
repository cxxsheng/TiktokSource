package com.bytedance.im.core.dependency;

import X.C20449014tB;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.dependency.dao.IIMAttachmentDao;
import com.bytedance.im.core.dependency.dao.IIMConversationCoreDao;
import com.bytedance.im.core.dependency.dao.IIMConversationDao;
import com.bytedance.im.core.dependency.dao.IIMConversationKvDao;
import com.bytedance.im.core.dependency.dao.IIMConversationMemberDao;
import com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao;
import com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao;
import com.bytedance.im.core.dependency.dao.IIMMentionDao;
import com.bytedance.im.core.dependency.dao.IIMMsgDao;
import com.bytedance.im.core.dependency.dao.IIMMsgKvDao;
import com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao;
import com.bytedance.im.core.dependency.dao.IIMShareMergeListDao;
import com.bytedance.im.core.mi.IMSdkContext;

/* loaded from: classes37.dex */
public interface IDaoProxyImplClassService {
    C20449014tB LIZ(IMSdkContext iMSdkContext);

    IIMAttachmentDao getIMAttachmentDaoProxyClass(IIMSdkClientInternal iIMSdkClientInternal);

    IIMConversationCoreDao getIMConversationCoreDaoProxyClass(IIMSdkClientInternal iIMSdkClientInternal);

    IIMConversationDao getIMConversationDaoProxyClass(IIMSdkClientInternal iIMSdkClientInternal);

    IIMConversationKvDao getIMConversationKvDaoProxyClass(IIMSdkClientInternal iIMSdkClientInternal);

    IIMConversationMemberDao getIMConversationMemberDaoProxyClass(IIMSdkClientInternal iIMSdkClientInternal);

    IIMConversationMemberReadDao getIMConversationMemberReadDaoProxyClass(IIMSdkClientInternal iIMSdkClientInternal);

    IIMConversationSettingDao getIMConversationSettingDaoProxyClass(IIMSdkClientInternal iIMSdkClientInternal);

    IIMConversationSubInfoDao getIMConversationSubInfoDaoProxyClass(IIMSdkClientInternal iIMSdkClientInternal);

    IIMConversationUnreadCountDao getIMConversationUnreadCountDaoProxyClass(IIMSdkClientInternal iIMSdkClientInternal);

    IIMMentionDao getIMMentionDaoProxyClass(IIMSdkClientInternal iIMSdkClientInternal);

    IIMMsgDao getIMMsgDaoProxyClass(IIMSdkClientInternal iIMSdkClientInternal);

    IIMMsgKvDao getIMMsgKvDaoProxyClass(IIMSdkClientInternal iIMSdkClientInternal);

    IIMMsgPropertyDao getIMMsgPropertyDaoProxyClass(IIMSdkClientInternal iIMSdkClientInternal);

    IIMShareMergeListDao getIMShareMergeListDaoProxyClass(IIMSdkClientInternal iIMSdkClientInternal);
}
