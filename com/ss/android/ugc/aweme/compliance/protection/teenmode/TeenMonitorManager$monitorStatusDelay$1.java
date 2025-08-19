package com.ss.android.ugc.aweme.compliance.protection.teenmode;

import X.C781580UeX;
import android.app.Activity;
import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager$monitorStatusDelay$1", f = "TeenMonitorManager.kt", i = {}, l = {491}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class TeenMonitorManager$monitorStatusDelay$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $logId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenMonitorManager$monitorStatusDelay$1(String str, Continuation<? super TeenMonitorManager$monitorStatusDelay$1> continuation) {
        super(2, continuation);
        this.$logId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TeenMonitorManager$monitorStatusDelay$1(this.$logId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v43, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            long jLIZ = C781580UeX.LIZ().LIZ();
            this.label = 1;
            if (DelayKt.delay(jLIZ, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ConcurrentHashMap<String, JSONObject> concurrentHashMap = TeenMonitorManager.LJFF;
        JSONObject jSONObjectRemove = concurrentHashMap.remove(this.$logId);
        if (TimeLockRuler.isTeenModeON() && jSONObjectRemove != null) {
            jSONObjectRemove.put("extra_process_count", concurrentHashMap.size());
            Activity[] activityStack = ActivityStack.getActivityStack();
            Intrinsics.checkNotNull(activityStack);
            if (activityStack.length == 0) {
                return Unit.INSTANCE;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = ArraysKt___ArraysKt.first(activityStack).getClass().getName();
            if (activityStack.length > 1) {
                int length = activityStack.length;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                while (i2 < length) {
                    Activity activity = activityStack[i2];
                    int i5 = i3 + 1;
                    String name = activity.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt__StringsJVMKt.endsWith$default(name, "MainActivity", false, 2, null) && i3 > i4) {
                        objectRef.element = activity.getClass().getName();
                        i4 = i3;
                    }
                    i2++;
                    i3 = i5;
                }
            }
            jSONObjectRemove.put("main_activity", objectRef.element);
            T element = objectRef.element;
            Intrinsics.checkNotNullExpressionValue(element, "element");
            Object objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) StringsKt__StringsKt.split$default((CharSequence) element, new String[]{"."}, false, 0, 6, (Object) null));
            if (!Intrinsics.areEqual(objLast, "MainActivity") && TeenMonitorManager.LIZIZ.contains(objLast)) {
                jSONObjectRemove.put("activity_illegal", false);
            } else {
                jSONObjectRemove.put("activity_illegal", true);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitor teen status category json: ");
            sb.append(jSONObjectRemove);
            ALog.i("TeenMonitorManager", StringBuilderCache.release(sb));
            T element2 = objectRef.element;
            Intrinsics.checkNotNullExpressionValue(element2, "element");
            if (!StringsKt__StringsJVMKt.endsWith$default((String) element2, "TeenMainActivity", false, 2, null)) {
                JSONObject jSONObjectPut = new JSONObject().put("logId", this.$logId);
                JSONArray jSONArray = new JSONArray();
                Activity[] activityStack2 = ActivityStack.getActivityStack();
                Intrinsics.checkNotNullExpressionValue(activityStack2, "getActivityStack(...)");
                for (Activity activity2 : activityStack2) {
                    jSONArray.put(activity2.getClass().getName());
                }
                jSONObjectPut.put("activity_list", jSONArray);
                ApmAgent.monitorEvent("teen_status_event", jSONObjectRemove, null, jSONObjectPut);
                EnsureManager.ensureNotReachHere("teen_status_error");
                if (TeenMonitorManager.LJFF.isEmpty()) {
                    T element3 = objectRef.element;
                    Intrinsics.checkNotNullExpressionValue(element3, "element");
                    if (StringsKt__StringsJVMKt.endsWith$default((String) element3, "MainActivity", false, 2, null)) {
                        boolean z = TeenMonitorManager.LIZ;
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new TeenMonitorManager$reCheckTeenStatus$1(null), 2, null);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
