package com.bytedance.bdp.appbase.context.service.operate;

import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import java.lang.Enum;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class ExtendDataFetchListener<T, E extends Enum<E>> implements BaseOperateListener<ExtendDataFetchResult<T, E>> {
    public abstract void onBusinessError(E e, ExtendDataFetchResult<T, E> extendDataFetchResult);

    public abstract void onCommonError(ExtendDataFetchResult<T, E> extendDataFetchResult);

    public abstract void onSuccess(T t2);

    @Override // com.bytedance.bdp.appbase.context.service.operate.BaseOperateListener
    public void onCompleted(ExtendDataFetchResult<T, E> operateResult) {
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        if (operateResult.isSuccess()) {
            T data = operateResult.getData();
            Intrinsics.checkNotNull(data);
            onSuccess(data);
        } else {
            if (operateResult.isCustomerBizError()) {
                Enum failType = operateResult.getFailType();
                Intrinsics.checkNotNull(failType);
                onBusinessError(failType, operateResult);
                return;
            }
            onCommonError(operateResult);
        }
    }
}
