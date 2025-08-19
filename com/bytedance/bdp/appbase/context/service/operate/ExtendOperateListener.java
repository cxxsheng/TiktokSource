package com.bytedance.bdp.appbase.context.service.operate;

import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import java.lang.Enum;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class ExtendOperateListener<E extends Enum<E>> implements BaseOperateListener<ExtendOperateResult<E>> {
    public abstract void onBusinessError(E e, ExtendOperateResult<E> extendOperateResult);

    public abstract void onCommonError(ExtendOperateResult<E> extendOperateResult);

    public abstract void onSuccess();

    @Override // com.bytedance.bdp.appbase.context.service.operate.BaseOperateListener
    public void onCompleted(ExtendOperateResult<E> operateResult) {
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        if (operateResult.isSuccess()) {
            onSuccess();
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
