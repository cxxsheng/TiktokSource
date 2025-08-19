package com.bytedance.im.core.internal.db.base;

import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;

/* loaded from: classes37.dex */
public class IMDBProxy extends AbsDBProxy {
    @Override // com.bytedance.im.core.internal.db.base.AbsDBProxy
    public final DbType h3() {
        return DbType.SINGLE;
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final ISQLiteDatabase getDatabase() {
        return getIMDBHelper().getDatabase();
    }

    public IMDBProxy(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }
}
