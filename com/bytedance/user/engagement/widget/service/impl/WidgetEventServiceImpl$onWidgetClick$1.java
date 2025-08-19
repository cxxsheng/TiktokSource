package com.bytedance.user.engagement.widget.service.impl;

import android.content.Intent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl$onWidgetClick$1", f = "WidgetEventServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class WidgetEventServiceImpl$onWidgetClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $id;
    public final /* synthetic */ Intent $intent;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetEventServiceImpl$onWidgetClick$1(int i, Intent intent, Continuation<? super WidgetEventServiceImpl$onWidgetClick$1> continuation) {
        super(2, continuation);
        this.$id = i;
        this.$intent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WidgetEventServiceImpl$onWidgetClick$1(this.$id, this.$intent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws org.json.JSONException {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            if (r0 != 0) goto L82
            kotlin.ResultKt.throwOnFailure(r7)
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            X.0Hyh r1 = X.C462840Hyh.LIZ
            int r0 = r6.$id
            X.0HzF r0 = r1.LIZJ(r0)
            if (r0 == 0) goto L63
            android.content.Intent r2 = r6.$intent
            com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl r4 = com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl.a
            java.lang.String r1 = "widget_type"
            java.lang.String r0 = r0.LIZ()
            r4.add(r5, r1, r0)
            java.lang.String r0 = r2.getAction()
            java.lang.String r3 = ""
            if (r0 == 0) goto L33
            java.lang.String r3 = kotlin.jvm.internal.Intrinsics.stringPlus(r3, r3)
        L33:
            android.content.ComponentName r2 = r2.getComponent()
            if (r2 == 0) goto L47
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L77
            java.lang.String r0 = r2.flattenToString()
        L43:
            java.lang.String r3 = kotlin.jvm.internal.Intrinsics.stringPlus(r3, r0)
        L47:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L50
            java.lang.String r3 = "unknown"
        L50:
            java.lang.String r0 = "click_position"
            r4.add(r5, r0, r3)
            X.0HzT r1 = X.C463110Hz8.LIZJ()
            java.lang.String r0 = "ug_widget_click"
            r1.LIZ(r0, r5)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L74
        L63:
            int r0 = r6.$id
            java.lang.String r1 = "failed report widget click event because widgetPayloadInfo from storage is null,widget id is "
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.stringPlus(r1, r0)
            java.lang.String r0 = "WidgetEventServiceImpl"
            X.C463080Hz5.LIZIZ(r0, r1)
        L74:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L77:
            java.lang.String r1 = "-"
            java.lang.String r0 = r2.flattenToString()
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r1, r0)
            goto L43
        L82:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl$onWidgetClick$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
