package com.bytedance.android.ug.legacy.api.desktopguide.utils;

import X.C01AL;
import X.C1110830eu6;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS601S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.ug.legacy.api.desktopguide.utils.PitayaIntelligenceAbility$checkCanShowDesktopGuide$1", f = "PitayaIntelligenceAbility.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class PitayaIntelligenceAbility$checkCanShowDesktopGuide$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $businessName;
    public final /* synthetic */ Long $cacheTime;
    public final /* synthetic */ Function2<Boolean, SceneStrategyData, Unit> $callback;
    public final /* synthetic */ DesktopRequestData $desktopRequestData;
    public final /* synthetic */ boolean $withServerCheck;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PitayaIntelligenceAbility$checkCanShowDesktopGuide$1(DesktopRequestData desktopRequestData, Function2<? super Boolean, ? super SceneStrategyData, Unit> function2, String str, boolean z, Long l, Continuation<? super PitayaIntelligenceAbility$checkCanShowDesktopGuide$1> continuation) {
        super(2, continuation);
        this.$desktopRequestData = desktopRequestData;
        this.$callback = function2;
        this.$businessName = str;
        this.$withServerCheck = z;
        this.$cacheTime = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PitayaIntelligenceAbility$checkCanShowDesktopGuide$1(this.$desktopRequestData, this.$callback, this.$businessName, this.$withServerCheck, this.$cacheTime, continuation);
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
            final SceneStrategyData sceneStrategyData = new SceneStrategyData();
            DesktopGuideMonitorModel desktopGuideMonitorModel = DesktopGuideMonitorModel.LIZ;
            DesktopRequestData desktopRequestData = this.$desktopRequestData;
            Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
            DesktopGuideMonitorModel.LJFF.add(desktopRequestData.LIZ + '_' + desktopRequestData.getEnterFrom());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_check_count", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scene_name", desktopRequestData.LIZ), TuplesKt.to("enter_from", desktopRequestData.getEnterFrom()), TuplesKt.to("pop_type", desktopRequestData.LIZJ), TuplesKt.to("pass_control_level", desktopRequestData.LIZLLL)), "com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel", "com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel", "onDesktopGuideCheckStart", "(Lcom/bytedance/android/ug/legacy/api/desktopguide/DesktopRequestData;)V", "0");
            if (!(!C01AL.LIZ)) {
                sceneStrategyData.LJFF("framework_not_active");
                Function2<Boolean, SceneStrategyData, Unit> function2 = this.$callback;
                if (function2 != null) {
                    function2.invoke(Boxing.boxBoolean(false), sceneStrategyData);
                }
                DesktopGuideMonitorModel.LIZIZ(this.$desktopRequestData, "framework_not_active");
                return Unit.INSTANCE;
            }
            Lazy lazy = PitayaIntelligenceAbility.LIZ;
            final DesktopRequestData desktopRequestData2 = this.$desktopRequestData;
            String str = this.$businessName;
            final Function2<Boolean, SceneStrategyData, Unit> function22 = this.$callback;
            final boolean z = this.$withServerCheck;
            final Long l = this.$cacheTime;
            Function2<Boolean, DesktopRequestData, Unit> function23 = new Function2<Boolean, DesktopRequestData, Unit>() { // from class: com.bytedance.android.ug.legacy.api.desktopguide.utils.PitayaIntelligenceAbility$checkCanShowDesktopGuide$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, DesktopRequestData desktopRequestData3) {
                    DesktopRequestData desktopRequestData4;
                    String strOptString;
                    JSONObject jSONObject;
                    DesktopRequestData desktopRequestData5 = desktopRequestData3;
                    if (!bool.booleanValue()) {
                        SceneStrategyData sceneStrategyData2 = sceneStrategyData;
                        if (desktopRequestData5 == null || (jSONObject = desktopRequestData5.LJI) == null || (strOptString = jSONObject.optString("pitaya_result")) == null || StringsKt__StringsKt.isBlank(strOptString) || strOptString == null) {
                            strOptString = "pitaya_refuse_show";
                        }
                        sceneStrategyData2.LJFF(strOptString);
                        Function2<Boolean, SceneStrategyData, Unit> function24 = function22;
                        if (function24 != null) {
                            function24.invoke(Boolean.FALSE, sceneStrategyData);
                        }
                        DesktopGuideMonitorModel desktopGuideMonitorModel2 = DesktopGuideMonitorModel.LIZ;
                        DesktopGuideMonitorModel.LIZIZ(desktopRequestData2, sceneStrategyData.LIZIZ());
                    } else {
                        if (desktopRequestData5 == null) {
                            desktopRequestData4 = desktopRequestData2;
                        } else {
                            desktopRequestData4 = desktopRequestData5;
                        }
                        if (!C1110830eu6.LIZ(desktopRequestData4, null)) {
                            sceneStrategyData.LJFF("ez_home_can_not_execute");
                            Function2<Boolean, SceneStrategyData, Unit> function25 = function22;
                            if (function25 != null) {
                                function25.invoke(Boolean.FALSE, sceneStrategyData);
                            }
                            DesktopGuideMonitorModel desktopGuideMonitorModel3 = DesktopGuideMonitorModel.LIZ;
                            DesktopGuideMonitorModel.LIZIZ(desktopRequestData2, "ez_home_can_not_execute");
                        } else if (!z) {
                            Function2<Boolean, SceneStrategyData, Unit> function26 = function22;
                            if (function26 != null) {
                                function26.invoke(Boolean.TRUE, sceneStrategyData);
                            }
                            DesktopGuideMonitorModel desktopGuideMonitorModel4 = DesktopGuideMonitorModel.LIZ;
                            DesktopGuideMonitorModel.LIZIZ(desktopRequestData2, "success");
                        } else {
                            if (desktopRequestData5 == null) {
                                desktopRequestData5 = desktopRequestData2;
                            }
                            LoadResourceAbility.LIZJ(desktopRequestData5, new ALambdaS601S0200000_25((Function2) function22, (Function2<? super Boolean, ? super SceneStrategyData, Unit>) desktopRequestData2, (DesktopRequestData) 2), l);
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(desktopRequestData2, "desktopRequestData");
            PitayaIntelligenceAbility.LIZJ(desktopRequestData2, "request_check_frequency_control", str, function23);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
