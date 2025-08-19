package com.bytedance.im.core.internal.db.schema;

import com.bytedance.im.core.db.model.DbSchema;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SplitInfoDbSchemaProvider extends BaseDbSchemaProvider {
    @Override // X.InterfaceC20443014sD
    public final DbSchema LLLIIL() {
        return getIMDBManager().d.getDbSchema();
    }

    @Override // com.bytedance.im.core.internal.db.schema.BaseDbSchemaProvider
    public final ISQLiteDatabase getDatabase() {
        return getIMDBManager().d.LLJLLL(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitInfoDbSchemaProvider(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }
}
