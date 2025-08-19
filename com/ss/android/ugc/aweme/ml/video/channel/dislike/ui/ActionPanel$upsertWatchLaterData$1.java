package com.ss.android.ugc.aweme.ml.video.channel.dislike.ui;

import X.C2199921Awd;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jingxuan.core.api.IWatchLaterServiceJX;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.dislike.ui.ActionPanel$upsertWatchLaterData$1", f = "ActionPanel.kt", i = {0, 0, 1}, l = {335, 355}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u245", "this_$iv", "this_$iv"}, s = {"L$3", "L$4", "L$0"})
/* loaded from: classes45.dex */
public final class ActionPanel$upsertWatchLaterData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ String $enterFrom;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public final /* synthetic */ ActionPanel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionPanel$upsertWatchLaterData$1(Aweme aweme, ActionPanel actionPanel, String str, Continuation<? super ActionPanel$upsertWatchLaterData$1> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.this$0 = actionPanel;
        this.$enterFrom = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActionPanel$upsertWatchLaterData$1(this.$aweme, this.this$0, this.$enterFrom, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Aweme aweme;
        ActionPanel actionPanel;
        Object obj2;
        CallScope callScope;
        CallResult callResult;
        IWatchLaterServiceJX iWatchLaterServiceJX;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    callResult = (CallResult) this.L$1;
                    callScope = (CallScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    callResult.value = Unit.INSTANCE;
                    callScope.getCallResult();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            CallResult callResult2 = (CallResult) this.L$5;
            CallScope callScope2 = (CallScope) this.L$4;
            callScope = (CallScope) this.L$3;
            obj2 = this.L$2;
            actionPanel = (ActionPanel) this.L$1;
            aweme = (Aweme) this.L$0;
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue() && (iWatchLaterServiceJX = (IWatchLaterServiceJX) ServiceManager.get().getService(IWatchLaterServiceJX.class)) != null) {
                iWatchLaterServiceJX.startAddWatchLaterAnim(actionPanel.z, new ALambdaS835S0100000_4(actionPanel, 579));
            }
            callResult2.value = Unit.INSTANCE;
            callScope2.setHasMatched(true);
        } else {
            ResultKt.throwOnFailure(obj);
            aweme = this.$aweme;
            actionPanel = this.this$0;
            obj2 = this.$enterFrom;
            callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
        }
        if (!callScope.getHasMatched()) {
            callResult = callScope.getCallResult();
            C2199921Awd c2199921Awd = C2199921Awd.LIZIZ;
            Context context = actionPanel.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", obj2);
            linkedHashMap.put("enter_method", "hold_panel");
            linkedHashMap.put("toast_enter_method", "homepage_mediumvideo");
            this.L$0 = callScope;
            this.L$1 = callResult;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.label = 2;
            if (c2199921Awd.LIZ(context, aweme, true, true, linkedHashMap, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return Unit.INSTANCE;
    }
}
