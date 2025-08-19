package com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback;

import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class SimpleOperateListenerWrapper extends SimpleOperateListener {
    public final AbsAsyncApiHandler apiHandler;

    public SimpleOperateListenerWrapper(AbsAsyncApiHandler apiHandler) {
        Intrinsics.checkNotNullParameter(apiHandler, "apiHandler");
        this.apiHandler = apiHandler;
    }

    @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
    public void onCommonError(BaseOperateResult operateResult) {
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        AbsAsyncApiHandler absAsyncApiHandler = this.apiHandler;
        absAsyncApiHandler.callbackData(absAsyncApiHandler.buildCommonError(operateResult));
    }
}
