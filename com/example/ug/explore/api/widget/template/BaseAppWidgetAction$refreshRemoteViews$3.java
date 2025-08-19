package com.example.ug.explore.api.widget.template;

import X.C464620I3t;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.example.ug.explore.api.widget.AppWidgetKey;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.example.ug.explore.api.widget.template.BaseAppWidgetAction$refreshRemoteViews$3", f = "BaseAppWidgetAction.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BaseAppWidgetAction$refreshRemoteViews$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bundle $bundle;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ AppWidgetKey $key;
    public final /* synthetic */ int[] $widgetIds;
    public int label;
    public final /* synthetic */ BaseAppWidgetAction this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAppWidgetAction$refreshRemoteViews$3(Context context, int[] iArr, BaseAppWidgetAction baseAppWidgetAction, AppWidgetKey appWidgetKey, Bundle bundle, Continuation<? super BaseAppWidgetAction$refreshRemoteViews$3> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$widgetIds = iArr;
        this.this$0 = baseAppWidgetAction;
        this.$key = appWidgetKey;
        this.$bundle = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseAppWidgetAction$refreshRemoteViews$3(this.$context, this.$widgetIds, this.this$0, this.$key, this.$bundle, continuation);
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
            AppWidgetManager.getInstance(this.$context);
            int[] iArr = this.$widgetIds;
            BaseAppWidgetAction baseAppWidgetAction = this.this$0;
            Context context = this.$context;
            AppWidgetKey appWidgetKey = this.$key;
            Bundle bundle = this.$bundle;
            for (int i : iArr) {
                RemoteViews remoteViewsLJIJJ = baseAppWidgetAction.LJIJJ(context, appWidgetKey, i, bundle);
                if (remoteViewsLJIJJ != null) {
                    C464620I3t.LJ(i, remoteViewsLJIJJ, appWidgetKey);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
