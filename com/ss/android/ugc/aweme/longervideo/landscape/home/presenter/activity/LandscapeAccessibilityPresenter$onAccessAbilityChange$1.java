package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C0HHR;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeAccessibilityPresenter$onAccessAbilityChange$1", f = "LandscapeAccessibilityPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LandscapeAccessibilityPresenter$onAccessAbilityChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $type;
    public int label;
    public final /* synthetic */ LandscapeAccessibilityPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeAccessibilityPresenter$onAccessAbilityChange$1(LandscapeAccessibilityPresenter landscapeAccessibilityPresenter, int i, Continuation<? super LandscapeAccessibilityPresenter$onAccessAbilityChange$1> continuation) {
        super(2, continuation);
        this.this$0 = landscapeAccessibilityPresenter;
        this.$type = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LandscapeAccessibilityPresenter$onAccessAbilityChange$1(this.this$0, this.$type, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zLIZIZ = C0HHR.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
            this.this$0.U().a.postValue(Boxing.boxBoolean(zLIZIZ));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isAccessibilityEnabled = ");
            sb.append(zLIZIZ);
            sb.append(" type = ");
            sb.append(this.$type);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
