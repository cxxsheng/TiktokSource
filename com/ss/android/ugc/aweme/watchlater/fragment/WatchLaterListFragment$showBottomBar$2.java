package com.ss.android.ugc.aweme.watchlater.fragment;

import X.C1499105n8;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragment$showBottomBar$2", f = "WatchLaterListFragment.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class WatchLaterListFragment$showBottomBar$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ WatchLaterListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterListFragment$showBottomBar$2(WatchLaterListFragment watchLaterListFragment, Continuation<? super WatchLaterListFragment$showBottomBar$2> continuation) {
        super(2, continuation);
        this.this$0 = watchLaterListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchLaterListFragment$showBottomBar$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Integer> nextLiveData2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            WatchLaterListFragment$showBottomBar$2$finishCount$1 watchLaterListFragment$showBottomBar$2$finishCount$1 = new WatchLaterListFragment$showBottomBar$2$finishCount$1(null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, watchLaterListFragment$showBottomBar$2$finishCount$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int iIntValue = ((Number) obj).intValue();
        WatchLaterListFragment watchLaterListFragment = this.this$0;
        watchLaterListFragment.B = iIntValue;
        C1499105n8 c1499105n8GV = watchLaterListFragment.GV();
        if (c1499105n8GV != null && (nextLiveData2 = c1499105n8GV.s) != null) {
            nextLiveData2.setValue(Boxing.boxInt(this.this$0.B));
        }
        if (iIntValue > 0) {
            C1499105n8 c1499105n8GV2 = this.this$0.GV();
            if (c1499105n8GV2 == null || (nextLiveData = c1499105n8GV2.b) == null || !Intrinsics.areEqual(nextLiveData.getValue(), Boxing.boxBoolean(true))) {
                RelativeLayout relativeLayout = this.this$0.x;
                if (relativeLayout != null) {
                    ViewExtensionsKt.LJIIIIZZ(relativeLayout);
                }
                TextView textView = this.this$0.y;
                if (textView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("最近看完（");
                    sb.append(iIntValue);
                    sb.append((char) 65289);
                    textView.setText(StringBuilderCache.release(sb));
                }
            }
        } else {
            RelativeLayout relativeLayout2 = this.this$0.x;
            if (relativeLayout2 != null) {
                ViewExtensionsKt.makeGone(relativeLayout2);
            }
        }
        return Unit.INSTANCE;
    }
}
