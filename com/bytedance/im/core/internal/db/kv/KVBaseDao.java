package com.bytedance.im.core.internal.db.kv;

import com.bytedance.im.core.internal.db.base.IIMDBProxy;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class KVBaseDao extends SingleDaoProvider {
    @Override // com.bytedance.im.core.mi.MultiInstanceBaseObject, com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public final IMDBProxy getIMDBProxy() throws IllegalAccessException {
        throw new IllegalAccessException("KV Dao 应该使用 getKVDBProxy");
    }

    @Override // com.bytedance.im.core.mi.MultiInstanceBaseObject, com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public final /* bridge */ /* synthetic */ IIMDBProxy getIMDBProxy() {
        return getIMDBProxy();
    }

    public final IIMDBProxy x3() {
        if (enableKVSplit()) {
            return (IIMDBProxy) getInstance(KVDBProxy.class);
        }
        return super.getIMDBProxy();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KVBaseDao(IMSdkContext sdkContext) {
        super(sdkContext);
        Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
    }
}
