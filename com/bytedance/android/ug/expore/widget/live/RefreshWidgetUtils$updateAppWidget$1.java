package com.bytedance.android.ug.expore.widget.live;

import android.content.Context;
import android.widget.RemoteViews;
import com.ss.android.ugc.aweme.live.ILiveWidgetRemoteViewCallback;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ug.expore.widget.live.RefreshWidgetUtils$updateAppWidget$1", f = "RefreshWidgetUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RefreshWidgetUtils$updateAppWidget$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $autoRefresh;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ boolean $isSmall;
    public final /* synthetic */ int[] $widgetIds;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshWidgetUtils$updateAppWidget$1(int[] iArr, boolean z, boolean z2, Context context, Continuation<? super RefreshWidgetUtils$updateAppWidget$1> continuation) {
        super(2, continuation);
        this.$widgetIds = iArr;
        this.$autoRefresh = z;
        this.$isSmall = z2;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RefreshWidgetUtils$updateAppWidget$1(this.$widgetIds, this.$autoRefresh, this.$isSmall, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0fAA] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int[] iArr = this.$widgetIds;
            boolean z = this.$autoRefresh;
            boolean z2 = this.$isSmall;
            Context context = this.$context;
            for (final int i : iArr) {
                LiveOuterService.LLLLLLIL().LLIIZ(z, z2, context, new ILiveWidgetRemoteViewCallback() { // from class: X.0fAA
                    @Override // com.ss.android.ugc.aweme.live.ILiveWidgetRemoteViewCallback
                    public final void onViewCallback(RemoteViews remoteViews) {
                        int i2 = i;
                        Intrinsics.checkNotNull(remoteViews);
                        C464620I3t.LJ(i2, remoteViews, null);
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
