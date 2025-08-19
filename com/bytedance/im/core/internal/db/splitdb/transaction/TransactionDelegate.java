package com.bytedance.im.core.internal.db.splitdb.transaction;

import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class TransactionDelegate extends MultiInstanceBaseObject {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final ISQLiteDatabase g3(String transactionTag) {
        Intrinsics.checkNotNullParameter(transactionTag, "transactionTag");
        if (getIMDBManager().o3()) {
            return null;
        }
        return getIMDBProxy().startTransaction(transactionTag);
    }

    public final void h3(ISQLiteDatabase iSQLiteDatabase, String transactionTag, boolean z) {
        Intrinsics.checkNotNullParameter(transactionTag, "transactionTag");
        if (!getIMDBManager().o3()) {
            getIMDBProxy().endTransaction2(iSQLiteDatabase, transactionTag, z);
        }
    }
}
