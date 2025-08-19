package com.bytedance.im.core.internal.db.schema;

import com.bytedance.im.core.db.model.DbSchema;
import com.bytedance.im.core.internal.db.splitdb.IMMessageDBHelper;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SplitMsgDbSchemaProvider extends BaseDbSchemaProvider {
    public final int a;

    @Override // X.InterfaceC20443014sD
    public final DbSchema LLLIIL() {
        IMMessageDBHelper iMMessageDBHelperL3 = getIMDBManager().l3(this.a);
        if (iMMessageDBHelperL3 != null) {
            return iMMessageDBHelperL3.getDbSchema();
        }
        return new DbSchema("", MapsKt__MapsKt.emptyMap());
    }

    @Override // com.bytedance.im.core.internal.db.schema.BaseDbSchemaProvider
    public final ISQLiteDatabase getDatabase() {
        IMMessageDBHelper iMMessageDBHelperL3 = getIMDBManager().l3(this.a);
        if (iMMessageDBHelperL3 != null) {
            return iMMessageDBHelperL3.LLJLLL(true);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitMsgDbSchemaProvider(int i, IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = i;
    }
}
