package com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback;

import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import java.lang.Enum;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class ExtendDataFetchListenerWrapper<T, E extends Enum<E>> extends ExtendDataFetchListener<T, E> {
    public final AbsAsyncApiHandler LIZ;

    public ExtendDataFetchListenerWrapper(AbsAsyncApiHandler apiHandler) {
        Intrinsics.checkNotNullParameter(apiHandler, "apiHandler");
        this.LIZ = apiHandler;
    }

    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
    public void onCommonError(ExtendDataFetchResult<T, E> operateResult) {
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        AbsAsyncApiHandler absAsyncApiHandler = this.LIZ;
        absAsyncApiHandler.callbackData(absAsyncApiHandler.buildCommonError(operateResult));
    }
}
