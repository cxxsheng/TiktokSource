package com.ss.android.ugc.aweme.playlet.jsb.idl_bridges;

import X.InterfaceC807990Vg2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.DetailFeedService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.model.QueryAwemeDetailParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.jsb.idl_bridges.UpdateAwemeCacheListMethod$fetchAwemeList$1", f = "UpdateAwemeCacheListMethod.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class UpdateAwemeCacheListMethod$fetchAwemeList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $awemeIds;
    public final /* synthetic */ CompletionBlock<InterfaceC807990Vg2> $callback;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateAwemeCacheListMethod$fetchAwemeList$1(String str, CompletionBlock<InterfaceC807990Vg2> completionBlock, Continuation<? super UpdateAwemeCacheListMethod$fetchAwemeList$1> continuation) {
        super(2, continuation);
        this.$awemeIds = str;
        this.$callback = completionBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateAwemeCacheListMethod$fetchAwemeList$1(this.$awemeIds, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        String imprId;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$awemeIds;
            try {
                DetailFeedManager.LIZ.getClass();
                DetailFeedService detailFeedServiceLIZ = DetailFeedManager.LIZ();
                QueryAwemeDetailParam queryAwemeDetailParam = new QueryAwemeDetailParam();
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(str);
                sb.append(']');
                queryAwemeDetailParam.LJIIIIZZ(StringBuilderCache.release(sb));
                queryAwemeDetailParam.LJIIIZ(300);
                objCreateFailure = detailFeedServiceLIZ.queryBatchAweme(queryAwemeDetailParam);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.js.id.UpdateAwemeCacheListMethod$fetchAwemeList$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            CompletionBlock<InterfaceC807990Vg2> completionBlock = this.$callback;
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                BatchDetailList batchDetailList = (BatchDetailList) objCreateFailure;
                LogPbBean logPbBean = batchDetailList.getLogPbBean();
                if (logPbBean == null || (imprId = logPbBean.getImprId()) == null) {
                    imprId = "";
                }
                List<Aweme> items = batchDetailList.getItems();
                if (items != null) {
                    for (Aweme aweme : items) {
                        aweme.setRequestId(imprId);
                        AwemeService.LJIJI().LLIIIZ(aweme);
                    }
                }
                List<Aweme> items2 = batchDetailList.getItems();
                if (items2 != null && !items2.isEmpty()) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC807990Vg2.class));
                    ((InterfaceC807990Vg2) xBaseModelCreateXModel).setCode(Boxing.boxInt(1));
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchAweme error: awemeList is empty, impr_id: ");
                    sb2.append(imprId);
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, StringBuilderCache.release(sb2), null, 4, null);
                }
            }
            CompletionBlock<InterfaceC807990Vg2> completionBlock2 = this.$callback;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("fetchAweme, error: ");
                sb3.append(thM1869exceptionOrNullimpl.getMessage());
                ALog.e("UpdateAwemeCacheListMethod", StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("fetchAweme error: ");
                sb4.append(thM1869exceptionOrNullimpl.getMessage());
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, StringBuilderCache.release(sb4), null, 4, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
