package com.bytedance.user.engagement.widget.service.impl;

import X.C462840Hyh;
import X.C463110Hz8;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl$onWidgetInstall$1", f = "WidgetEventServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class WidgetEventServiceImpl$onWidgetInstall$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $dialogType;
    public final /* synthetic */ int $id;
    public final /* synthetic */ String $widgetName;
    public final /* synthetic */ String $widgetSource;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetEventServiceImpl$onWidgetInstall$1(String str, String str2, String str3, int i, Continuation<? super WidgetEventServiceImpl$onWidgetInstall$1> continuation) {
        super(2, continuation);
        this.$widgetName = str;
        this.$widgetSource = str2;
        this.$dialogType = str3;
        this.$id = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WidgetEventServiceImpl$onWidgetInstall$1(this.$widgetName, this.$widgetSource, this.$dialogType, this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            JSONObject jSONObject = new JSONObject();
            WidgetEventServiceImpl widgetEventServiceImpl = WidgetEventServiceImpl.a;
            widgetEventServiceImpl.add(jSONObject, "widget_type", this.$widgetName);
            widgetEventServiceImpl.add(jSONObject, "widget_source", this.$widgetSource);
            widgetEventServiceImpl.add(jSONObject, "event_type", "show");
            widgetEventServiceImpl.add(jSONObject, "dialog_type", this.$dialogType);
            widgetEventServiceImpl.add(jSONObject, "update_time", System.currentTimeMillis());
            C463110Hz8.LIZJ().LIZ("ug_widget", jSONObject);
            C462840Hyh.LIZ.LIZIZ(this.$id, this.$widgetName, this.$widgetSource);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
