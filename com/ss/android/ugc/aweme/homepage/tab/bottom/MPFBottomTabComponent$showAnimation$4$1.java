package com.ss.android.ugc.aweme.homepage.tab.bottom;

import X.C2307681FEl;
import X.C853280XSp;
import X.InterfaceC2210841BXz;
import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$showAnimation$4$1", f = "MPFBottomTabComponent.kt", i = {}, l = {1488}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class MPFBottomTabComponent$showAnimation$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $bizId;
    public final /* synthetic */ InterfaceC2210841BXz $callback;
    public final /* synthetic */ C853280XSp $guideComponentParams;
    public final /* synthetic */ String $tabId;
    public int label;
    public final /* synthetic */ MPFBottomTabComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPFBottomTabComponent$showAnimation$4$1(MPFBottomTabComponent mPFBottomTabComponent, String str, String str2, InterfaceC2210841BXz interfaceC2210841BXz, C853280XSp c853280XSp, Continuation<? super MPFBottomTabComponent$showAnimation$4$1> continuation) {
        super(2, continuation);
        this.this$0 = mPFBottomTabComponent;
        this.$tabId = str;
        this.$bizId = str2;
        this.$callback = interfaceC2210841BXz;
        this.$guideComponentParams = c853280XSp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MPFBottomTabComponent$showAnimation$4$1(this.this$0, this.$tabId, this.$bizId, this.$callback, this.$guideComponentParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            long jCurrentTimeMillis = System.currentTimeMillis();
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
            MPFBottomTabComponent$showAnimation$4$1$params$1 mPFBottomTabComponent$showAnimation$4$1$params$1 = new MPFBottomTabComponent$showAnimation$4$1$params$1(this.$bizId, jCurrentTimeMillis, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, mPFBottomTabComponent$showAnimation$4$1$params$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C2307681FEl c2307681FEl = (C2307681FEl) obj;
        if (!this.this$0.LLJILLL(this.$tabId, this.$bizId, c2307681FEl)) {
            InterfaceC2210841BXz interfaceC2210841BXz = this.$callback;
            if (interfaceC2210841BXz != null) {
                interfaceC2210841BXz.onResult(false);
            }
            return Unit.INSTANCE;
        }
        MPFBottomTabComponent mPFBottomTabComponent = this.this$0;
        Intrinsics.checkNotNull(c2307681FEl);
        mPFBottomTabComponent.showAnimation(c2307681FEl, this.$guideComponentParams, this.$callback);
        return Unit.INSTANCE;
    }
}
