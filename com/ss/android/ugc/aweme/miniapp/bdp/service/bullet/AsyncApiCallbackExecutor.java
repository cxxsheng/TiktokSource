package com.ss.android.ugc.aweme.miniapp.bdp.service.bullet;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.ss.android.ugc.aweme.miniapp.bdp.service.bullet.AbsCallIronManMethodMethodIDL;
import com.tt.miniapp.event.ApiInvokeEventHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class AsyncApiCallbackExecutor implements IAsyncApiCallbackExecutor {
    public final BdpAppContext LIZ;
    public final CompletionBlock<AbsCallIronManMethodMethodIDL.CallIronManMethodResultModel> LIZIZ;
    public final CallIronManMethod LIZJ;
    public final String LIZLLL;
    public final long LJ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor
    public final void executeCallback(ApiCallbackData apiCallbackData) {
        Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
        String string = apiCallbackData.toString();
        CallIronManMethod callIronManMethod = this.LIZJ;
        CompletionBlock<AbsCallIronManMethodMethodIDL.CallIronManMethodResultModel> completionBlock = this.LIZIZ;
        callIronManMethod.getClass();
        CallIronManMethod.LIZJ(string, completionBlock);
        ApiInvokeEventHelper.INSTANCE.mpApiInvoke(this.LIZ, this.LIZLLL, true, "bullet", this.LJ, apiCallbackData.getBackFgTs(), apiCallbackData.getCallbackDataJson());
    }

    public AsyncApiCallbackExecutor(BdpAppContext bdpAppContext, CompletionBlock<AbsCallIronManMethodMethodIDL.CallIronManMethodResultModel> callback, CallIronManMethod response, String mEventName, long j) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(mEventName, "mEventName");
        this.LIZ = bdpAppContext;
        this.LIZIZ = callback;
        this.LIZJ = response;
        this.LIZLLL = mEventName;
        this.LJ = j;
    }
}
