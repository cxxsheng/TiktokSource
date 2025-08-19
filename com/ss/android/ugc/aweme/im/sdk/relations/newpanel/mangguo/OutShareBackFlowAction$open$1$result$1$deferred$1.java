package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo;

import X.C097E;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.OutShareApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.OutShareBackFlowAction$open$1$result$1$deferred$1", f = "MangoOutShareBackFlowAction.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class OutShareBackFlowAction$open$1$result$1$deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
    public final /* synthetic */ String $shareSecUid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutShareBackFlowAction$open$1$result$1$deferred$1(String str, Continuation<? super OutShareBackFlowAction$open$1$result$1$deferred$1> continuation) {
        super(2, continuation);
        this.$shareSecUid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OutShareBackFlowAction$open$1$result$1$deferred$1(this.$shareSecUid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, (Continuation<Object>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.new24.man3.OutShareBackFlowAction$open$1$result$1$deferred$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            obj2 = e;
        }
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        OutShareApi.LIZ.getClass();
        OutShareApi value = OutShareApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C097E c097e = new C097E(this.$shareSecUid, CollectionsKt__CollectionsKt.mutableListOf("hide_reflow", "from_is_blocked", "to_is_blocked"));
        this.label = 1;
        Object settingInfo = value.getSettingInfo(c097e, this);
        obj2 = settingInfo;
        if (settingInfo == coroutine_suspended) {
            return coroutine_suspended;
        }
        return obj2;
    }
}
