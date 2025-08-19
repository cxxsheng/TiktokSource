package com.ss.android.ugc.aweme.watchlater.fragment;

import X.C565030Lz8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.watchlater.network.api.WatchLaterApi;
import com.ss.android.ugc.aweme.watchlater.network.model.request.FilterType;
import com.ss.android.ugc.aweme.watchlater.network.model.response.WatchLaterCountResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragment$showBottomBar$2$finishCount$1", f = "WatchLaterListFragment.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class WatchLaterListFragment$showBottomBar$2$finishCount$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    public int label;

    public WatchLaterListFragment$showBottomBar$2$finishCount$1(Continuation<? super WatchLaterListFragment$showBottomBar$2$finishCount$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchLaterListFragment$showBottomBar$2$finishCount$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int count;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                String jSONString = FormatExtensionKtKt.toJSONString(new C565030Lz8(FilterType.ITEM_FINISH.getValue(), 0L));
                WatchLaterApi.LIZ.getClass();
                WatchLaterApi watchLaterApi = WatchLaterApi.Companion.LIZJ;
                this.label = 1;
                obj = watchLaterApi.getWatchLaterCount(jSONString, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            count = ((WatchLaterCountResponse) obj).getCount();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.fra.WatchLaterListFragment$showBottomBar$2$finishCount$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            count = 0;
        }
        return Boxing.boxInt(count);
    }
}
