package com.bytedance.widget.template;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.widget.template.BaseAppWidgetAction$refreshRemoteViews$2", f = "BaseAppWidgetAction.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BaseAppWidgetAction$refreshRemoteViews$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bundle $bundle;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ AppWidgetKey $key;
    public final /* synthetic */ int[] $widgetIds;
    public int label;
    public final /* synthetic */ BaseAppWidgetAction this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAppWidgetAction$refreshRemoteViews$2(Context context, int[] iArr, BaseAppWidgetAction baseAppWidgetAction, AppWidgetKey appWidgetKey, Bundle bundle, Continuation<? super BaseAppWidgetAction$refreshRemoteViews$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$widgetIds = iArr;
        this.this$0 = baseAppWidgetAction;
        this.$key = appWidgetKey;
        this.$bundle = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseAppWidgetAction$refreshRemoteViews$2(this.$context, this.$widgetIds, this.this$0, this.$key, this.$bundle, continuation);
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
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(this.$context);
            int[] iArr = this.$widgetIds;
            BaseAppWidgetAction baseAppWidgetAction = this.this$0;
            Context context = this.$context;
            AppWidgetKey appWidgetKey = this.$key;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                int i2 = iArr[i];
                i++;
                RemoteViews remoteViewsLIZIZ = baseAppWidgetAction.LIZIZ(context, appWidgetKey, i2);
                if (remoteViewsLIZIZ != null) {
                    appWidgetManager.updateAppWidget(i2, remoteViewsLIZIZ);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
