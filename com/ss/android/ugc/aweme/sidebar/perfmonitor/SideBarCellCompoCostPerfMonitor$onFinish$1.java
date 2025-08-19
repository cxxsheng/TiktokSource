package com.ss.android.ugc.aweme.sidebar.perfmonitor;

import X.C1263420isD;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.perfmonitor.SideBarCellCompoCostPerfMonitor$onFinish$1", f = "SideBarCellCompoCostPerfMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SideBarCellCompoCostPerfMonitor$onFinish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, Map<String, Long>> $costInfosClone;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SideBarCellCompoCostPerfMonitor$onFinish$1(Map<String, ? extends Map<String, Long>> map, Continuation<? super SideBarCellCompoCostPerfMonitor$onFinish$1> continuation) {
        super(2, continuation);
        this.$costInfosClone = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SideBarCellCompoCostPerfMonitor$onFinish$1(this.$costInfosClone, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        String strCurrentShowTab;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<String, Map<String, Long>> entry : this.$costInfosClone.entrySet()) {
                JSONObject jSONObject = new JSONObject();
                Map<String, Long> value = entry.getValue();
                if (!(value instanceof Map)) {
                    value = null;
                }
                jSONObject.put("cost", value);
                jSONObject.put("business_type", entry.getKey());
                jSONArray.put(jSONObject);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("cost_infos", jSONArray);
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
                strCurrentShowTab = "unknown";
            }
            eventMapBuilderNewBuilder.appendParam("show_page", strCurrentShowTab);
            eventMapBuilderNewBuilder.appendParam("app_launch_time", C1263420isD.LIZ());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("sidebar_biz_component_cost", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.perfmonitor.SideBarCellCompoCostPerfMonitor", "com.ss.android.ugc.aweme.sidebar.perfmonitor.SideBarCellCompoCostPerfMonitor$onFinish$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
