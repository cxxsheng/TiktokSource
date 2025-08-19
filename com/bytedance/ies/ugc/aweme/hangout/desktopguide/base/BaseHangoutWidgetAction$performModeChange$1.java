package com.bytedance.ies.ugc.aweme.hangout.desktopguide.base;

import X.C840820Wrt;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction$performModeChange$1", f = "BaseHangoutWidgetAction.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BaseHangoutWidgetAction$performModeChange$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public int label;
    public final /* synthetic */ BaseHangoutWidgetAction<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseHangoutWidgetAction$performModeChange$1(BaseHangoutWidgetAction<Object> baseHangoutWidgetAction, Context context, Continuation<? super BaseHangoutWidgetAction$performModeChange$1> continuation) {
        super(1, continuation);
        this.this$0 = baseHangoutWidgetAction;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BaseHangoutWidgetAction$performModeChange$1(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.i.b.clear();
            Lazy lazy = HangoutWidgetUtils.LIZ;
            AppWidgetKey appWidgetKey = this.this$0.f;
            Intrinsics.checkNotNullParameter(appWidgetKey, "<this>");
            InstallStatusUtil installStatusUtil = InstallStatusUtil.LIZ;
            Context contextLIZJ = C840820Wrt.LIZJ();
            Intrinsics.checkNotNullExpressionValue(contextLIZJ, "getAppContext(...)");
            installStatusUtil.getClass();
            int[] iArrLJ = InstallStatusUtil.LJ(contextLIZJ, appWidgetKey);
            if (iArrLJ.length != 0) {
                BaseHangoutWidgetAction<Object> baseHangoutWidgetAction = this.this$0;
                baseHangoutWidgetAction.i.LJIIJ(baseHangoutWidgetAction.g, this.$context, Arrays.copyOf(iArrLJ, iArrLJ.length));
            }
            BaseHangoutWidgetAction<Object> baseHangoutWidgetAction2 = this.this$0;
            Context context = this.$context;
            baseHangoutWidgetAction2.j.LIZIZ(true);
            AppWidgetKey appWidgetKey2 = baseHangoutWidgetAction2.f;
            Intrinsics.checkNotNullParameter(appWidgetKey2, "<this>");
            Context contextLIZJ2 = C840820Wrt.LIZJ();
            Intrinsics.checkNotNullExpressionValue(contextLIZJ2, "getAppContext(...)");
            installStatusUtil.getClass();
            int[] iArrLJ2 = InstallStatusUtil.LJ(contextLIZJ2, appWidgetKey2);
            if (iArrLJ2.length != 0) {
                baseHangoutWidgetAction2.LJJIJLIJ(context, iArrLJ2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
