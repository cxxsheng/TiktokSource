package com.bytedance.ies.ugc.aweme.hangout.desktopguide.base;

import X.C464620I3t;
import android.content.Context;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction$refreshContent$1$1", f = "BaseHangoutWidgetAction.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BaseHangoutWidgetAction$refreshContent$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ T $content;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ int[] $widgetIds;
    public int label;
    public final /* synthetic */ BaseHangoutWidgetAction<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseHangoutWidgetAction$refreshContent$1$1(BaseHangoutWidgetAction<T> baseHangoutWidgetAction, Context context, T t2, int[] iArr, Continuation<? super BaseHangoutWidgetAction$refreshContent$1$1> continuation) {
        super(1, continuation);
        this.this$0 = baseHangoutWidgetAction;
        this.$context = context;
        this.$content = t2;
        this.$widgetIds = iArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BaseHangoutWidgetAction$refreshContent$1$1(this.this$0, this.$context, this.$content, this.$widgetIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.LJJIJL(this.$context)) {
                T t2 = this.$content;
                if (t2 != 0) {
                    BaseHangoutWidgetAction<T> baseHangoutWidgetAction = this.this$0;
                    BaseHangoutWidgetBridge<T> baseHangoutWidgetBridge = baseHangoutWidgetAction.i;
                    BaseHangoutWidgetAction<T> action = baseHangoutWidgetAction.g;
                    Context context = this.$context;
                    int[] widgetIds = this.$widgetIds;
                    baseHangoutWidgetBridge.getClass();
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                    for (int i : widgetIds) {
                        try {
                            objCreateFailure = baseHangoutWidgetBridge.LIZJ(action, context, i, t2);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.des.ba.bas47", "ucon2", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            baseHangoutWidgetBridge.LJFF("getContentView", thM1869exceptionOrNullimpl);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        RemoteViews remoteViews = (RemoteViews) objCreateFailure;
                        if (remoteViews != null) {
                            baseHangoutWidgetBridge.b.add(Integer.valueOf(i));
                            C464620I3t.LJ(i, remoteViews, null);
                            baseHangoutWidgetBridge.log("updateContent " + i);
                        }
                    }
                } else {
                    BaseHangoutWidgetAction<T> baseHangoutWidgetAction2 = this.this$0;
                    BaseHangoutWidgetBridge<T> baseHangoutWidgetBridge2 = baseHangoutWidgetAction2.i;
                    BaseHangoutWidgetAction<T> baseHangoutWidgetAction3 = baseHangoutWidgetAction2.g;
                    Context context2 = this.$context;
                    int[] iArr = this.$widgetIds;
                    baseHangoutWidgetBridge2.LJIIJ(baseHangoutWidgetAction3, context2, Arrays.copyOf(iArr, iArr.length));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
