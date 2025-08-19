package com.bytedance.user.engagement.widget.service.impl;

import X.C463080Hz5;
import X.C463110Hz8;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.common.utils.GsonUtils;
import java.util.HashMap;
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

@DebugMetadata(c = "com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl$reportWidgetStatusEvent$1", f = "WidgetEventServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class WidgetEventServiceImpl$reportWidgetStatusEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ HashMap<String, Integer> $widgetInstallSizeMap;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetEventServiceImpl$reportWidgetStatusEvent$1(HashMap<String, Integer> map, Continuation<? super WidgetEventServiceImpl$reportWidgetStatusEvent$1> continuation) {
        super(2, continuation);
        this.$widgetInstallSizeMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WidgetEventServiceImpl$reportWidgetStatusEvent$1(this.$widgetInstallSizeMap, continuation);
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
            long jCurrentTimeMillis = System.currentTimeMillis();
            SettingsServiceImpl settingsServiceImpl = SettingsServiceImpl.LIZ;
            if (jCurrentTimeMillis - settingsServiceImpl.LIZ().LLJLLIL() < settingsServiceImpl.LIZIZ().LJLIIL()) {
                C463080Hz5.LIZ("WidgetEventServiceImpl", "needn't report widget status because frequency control");
                return Unit.INSTANCE;
            }
            C463080Hz5.LIZ("WidgetEventServiceImpl", "report widget status now");
            String strLIZIZ = GsonUtils.LIZIZ(this.$widgetInstallSizeMap);
            JSONObject jSONObject = new JSONObject();
            WidgetEventServiceImpl.a.add(jSONObject, "status_map", strLIZIZ);
            C463110Hz8.LIZJ().LIZ("ug_widget_status", jSONObject);
            settingsServiceImpl.LIZ().LJIIL(jCurrentTimeMillis);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
