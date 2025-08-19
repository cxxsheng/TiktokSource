package com.bytedance.ies.popviewmanager;

import X.AbstractC19822712aM;
import X.C548940LYb;
import X.C548990LYg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.MobHelper$mobTriggerEnd$1$1", f = "MobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MobHelper$mobTriggerEnd$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ AbstractC19822712aM $endReason;
    public final /* synthetic */ C548940LYb $taskRunningMsg;
    public final /* synthetic */ Function2<String, HashMap<String, String>, Unit> $this_run;
    public final /* synthetic */ long $triggerPrepareTime;
    public final /* synthetic */ String $triggerTag;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MobHelper$mobTriggerEnd$1$1(String str, AbstractC19822712aM abstractC19822712aM, long j, long j2, C548940LYb c548940LYb, Function2<? super String, ? super HashMap<String, String>, Unit> function2, Continuation<? super MobHelper$mobTriggerEnd$1$1> continuation) {
        super(2, continuation);
        this.$triggerTag = str;
        this.$endReason = abstractC19822712aM;
        this.$duration = j;
        this.$triggerPrepareTime = j2;
        this.$taskRunningMsg = c548940LYb;
        this.$this_run = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MobHelper$mobTriggerEnd$1$1(this.$triggerTag, this.$endReason, this.$duration, this.$triggerPrepareTime, this.$taskRunningMsg, this.$this_run, continuation);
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
            HashMap<String, String> map = new HashMap<>();
            map.put("trigger_id", this.$triggerTag);
            map.put("end_reason", String.valueOf(this.$endReason.LIZIZ));
            map.put("duration", String.valueOf(this.$duration));
            map.put("prepare_time", String.valueOf(this.$triggerPrepareTime));
            C548940LYb c548940LYb = this.$taskRunningMsg;
            if (c548940LYb != null) {
                map.put("execute_count_when_avoid_showing", String.valueOf(c548940LYb.LIZJ));
                if (!c548940LYb.LIZ.isEmpty()) {
                    map.put("show_tasks", CollectionsKt___CollectionsKt.joinToString$default(c548940LYb.LIZ, null, null, null, 0, null, AFLambdaS367S0000000_13.get$arr$(28), 31, null));
                }
                HashMap map2 = new HashMap();
                for (Map.Entry<String, C548990LYg> entry : c548940LYb.LIZIZ.entrySet()) {
                    String key = entry.getKey();
                    C548990LYg value = entry.getValue();
                    value.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("r", String.valueOf(value.LIZJ));
                    long j = value.LIZLLL;
                    if (j > 0) {
                        linkedHashMap.put("b", String.valueOf(j));
                    }
                    map2.put(key, linkedHashMap);
                }
                try {
                    MobHelper.LIZ.getClass();
                    map.put("task_running_msg", ((Gson) MobHelper.LIZLLL.getValue()).toJson(map2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.popviewmanager.MobHelper$mobTriggerEnd$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    IExceptionHandlerKt.LIZIZ("mobTriggerEnd", e, true);
                }
            }
            this.$this_run.invoke("popview_trigger_end", map);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
