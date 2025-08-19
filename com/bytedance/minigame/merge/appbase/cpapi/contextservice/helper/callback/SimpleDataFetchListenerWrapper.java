package com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback;

import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class SimpleDataFetchListenerWrapper<T> extends SimpleDataFetchListener<T> {
    public final AbsAsyncApiHandler apiHandler;

    public SimpleDataFetchListenerWrapper(AbsAsyncApiHandler apiHandler) {
        Intrinsics.checkNotNullParameter(apiHandler, "apiHandler");
        this.apiHandler = apiHandler;
    }

    @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
    public void onCommonError(DataFetchResult<T> operateResult) {
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        AbsAsyncApiHandler absAsyncApiHandler = this.apiHandler;
        absAsyncApiHandler.callbackData(absAsyncApiHandler.buildCommonError(operateResult));
    }
}
