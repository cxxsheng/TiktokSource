package com.bytedance.im.core.internal.db.splitdb.proxy;

import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMInfoDBProxy extends BaseSingleDBProxy {
    @Override // com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy
    public final DbType l3() {
        return DbType.SPLIT_INFO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMInfoDBProxy(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.proxy.BaseSingleDBProxy
    public final ISQLiteDatabase LLJLLL(boolean z) {
        return getIMDBManager().d.LLJLLL(z);
    }
}
