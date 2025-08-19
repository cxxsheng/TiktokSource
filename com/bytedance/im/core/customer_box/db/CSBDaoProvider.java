package com.bytedance.im.core.customer_box.db;

import com.bytedance.im.core.customer_box.db.dao.CSBConversationDao;
import com.bytedance.im.core.customer_box.db.dao.CSBMsgDao;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class CSBDaoProvider extends MultiInstanceBaseObject {
    public final CSBConversationDao g3() {
        return (CSBConversationDao) getInstance(CSBConversationDao.class);
    }

    public final CSBDBProxy h3() {
        return (CSBDBProxy) getInstance(CSBDBProxy.class);
    }

    public final CSBMsgDao i3() {
        return (CSBMsgDao) getInstance(CSBMsgDao.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBDaoProvider(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
