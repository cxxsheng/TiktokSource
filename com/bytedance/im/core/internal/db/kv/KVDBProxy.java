package com.bytedance.im.core.internal.db.kv;

import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.base.AbsDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.IIMDBHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class KVDBProxy extends AbsDBProxy {
    @Override // com.bytedance.im.core.internal.db.base.AbsDBProxy
    public final DbType h3() {
        return DbType.SPLIT_KV;
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final ISQLiteDatabase getDatabase() {
        return ((IIMDBHelper) getInstance(KVDBHelper.class)).LLJLLL(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KVDBProxy(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }
}
