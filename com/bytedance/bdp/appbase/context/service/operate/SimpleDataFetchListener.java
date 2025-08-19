package com.bytedance.bdp.appbase.context.service.operate;

import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class SimpleDataFetchListener<T> implements BaseOperateListener<DataFetchResult<T>> {
    public abstract void onCommonError(DataFetchResult<T> dataFetchResult);

    public abstract void onSuccess(T t2);

    @Override // com.bytedance.bdp.appbase.context.service.operate.BaseOperateListener
    public void onCompleted(DataFetchResult<T> operateResult) {
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        if (operateResult.isSuccess()) {
            T data = operateResult.getData();
            Intrinsics.checkNotNull(data);
            onSuccess(data);
            return;
        }
        onCommonError(operateResult);
    }
}
