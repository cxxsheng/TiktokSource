package com.ss.android.ugc.aweme.utils;

import X.C1285280jRT;
import X.C1285320jRX;
import X.C821330W3s;
import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.utils.PrivacyMonitor$monitorRequest$1", f = "PrivacyMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class PrivacyMonitor$monitorRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C821330W3s $data;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyMonitor$monitorRequest$1(C821330W3s c821330W3s, Continuation<? super PrivacyMonitor$monitorRequest$1> continuation) {
        super(2, continuation);
        this.$data = c821330W3s;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrivacyMonitor$monitorRequest$1(this.$data, continuation);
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
            C821330W3s c821330W3s = this.$data;
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("type", c821330W3s.LIZJ);
            eventJsonBuilderNewBuilder.addValuePair("dataType", Integer.valueOf(c821330W3s.LIZLLL));
            eventJsonBuilderNewBuilder.addValuePair("errCode", Integer.valueOf(c821330W3s.LJ));
            eventJsonBuilderNewBuilder.addValuePair(BgAudioManagerClient.API_CALLBACK_ERRMSG, c821330W3s.LJFF);
            Map<String, String> map = c821330W3s.LJI;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    eventJsonBuilderNewBuilder.addValuePair(entry.getKey(), entry.getValue());
                }
            }
            C1285320jRX c1285320jRXLIZ = C1285280jRT.LIZ();
            c1285320jRXLIZ.LIZ = c821330W3s.LIZ;
            c1285320jRXLIZ.LIZJ = eventJsonBuilderNewBuilder.build();
            c1285320jRXLIZ.LIZIZ = c821330W3s.LIZIZ;
            ApmAgent.monitorEvent(new C1285280jRT(c1285320jRXLIZ));
            C821330W3s c821330W3s2 = this.$data;
            EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder2.addValuePair(Scene.SCENE_SERVICE, c821330W3s2.LIZ);
            eventJsonBuilderNewBuilder2.addValuePair("type", c821330W3s2.LIZJ);
            eventJsonBuilderNewBuilder2.addValuePair("data_type", Integer.valueOf(c821330W3s2.LIZLLL));
            eventJsonBuilderNewBuilder2.addValuePair("err_code", Integer.valueOf(c821330W3s2.LJ));
            eventJsonBuilderNewBuilder2.addValuePair("err_msg", c821330W3s2.LJFF);
            boolean z = true;
            if (c821330W3s2.LIZIZ != 1) {
                z = false;
            }
            String str = "success";
            eventJsonBuilderNewBuilder2.addValuePair("success", Boolean.valueOf(z));
            Map<String, String> map2 = c821330W3s2.LJI;
            if (map2 != null) {
                for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                    eventJsonBuilderNewBuilder2.addValuePair(entry2.getKey(), entry2.getValue());
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("awe_privacy_monitor_event", eventJsonBuilderNewBuilder2.build(), "com.ss.android.ugc.aweme.utils.PrivacyMonitor", "com.ss.android.ugc.aweme.utils.PrivacyMonitor", "monitorMobEvent", "(Lcom/ss/android/ugc/aweme/privacy/model/PrivacyMonitorData;)V", "0");
            String str2 = this.$data.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\n                type：");
            sb.append(this.$data.LIZJ);
            sb.append("\n                status：");
            if (this.$data.LIZIZ == 0) {
                str = "fail";
            }
            sb.append(str);
            sb.append("\n                dataType: ");
            sb.append(this.$data.LIZLLL);
            sb.append("\n                errCode：");
            sb.append(this.$data.LJ);
            sb.append("\n                errMsg：");
            sb.append(this.$data.LJFF);
            sb.append("\n            ");
            CrashlyticsWrapper.log(str2, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
