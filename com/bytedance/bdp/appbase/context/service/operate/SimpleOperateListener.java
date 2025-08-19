package com.bytedance.bdp.appbase.context.service.operate;

import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class SimpleOperateListener implements BaseOperateListener<BaseOperateResult> {
    public abstract void onCommonError(BaseOperateResult baseOperateResult);

    public abstract void onSuccess();

    @Override // com.bytedance.bdp.appbase.context.service.operate.BaseOperateListener
    public void onCompleted(BaseOperateResult operateResult) {
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        if (operateResult.isSuccess()) {
            onSuccess();
        } else {
            onCommonError(operateResult);
        }
    }
}
