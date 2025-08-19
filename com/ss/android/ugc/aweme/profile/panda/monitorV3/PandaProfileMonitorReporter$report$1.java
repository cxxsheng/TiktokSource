package com.ss.android.ugc.aweme.profile.panda.monitorV3;

import X.C1023040ccV;
import X.C19360910i4;
import X.C19361010i5;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.panda.monitorV3.PandaProfileMonitorReporter$report$1", f = "PandaProfileMonitorReporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class PandaProfileMonitorReporter$report$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C19361010i5 $monitorV3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PandaProfileMonitorReporter$report$1(C19361010i5 c19361010i5, Continuation<? super PandaProfileMonitorReporter$report$1> continuation) {
        super(2, continuation);
        this.$monitorV3 = c19361010i5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PandaProfileMonitorReporter$report$1(this.$monitorV3, continuation);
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
            try {
                C1023040ccV c1023040ccV = this.$monitorV3.LIZ;
                long j = c1023040ccV.LIZ;
                JSONObject jSONObject = new JSONObject();
                C19360910i4.LIZIZ(this.$monitorV3, j, jSONObject);
                C19360910i4.LIZJ(this.$monitorV3, j, jSONObject);
                C19360910i4.LIZLLL(this.$monitorV3, j, jSONObject);
                long jLIZ = C19360910i4.LIZ(Boxing.boxLong(c1023040ccV.LIZIZ), Boxing.boxLong(j));
                jSONObject.put("endTime", jLIZ);
                ArrayList arrayList = new ArrayList();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (JSONObjectProtectorUtils.getLong(jSONObject, next) < 0) {
                        arrayList.add(next);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONObject.remove((String) it.next());
                }
                JSONObject jSONObject2 = this.$monitorV3.LIZLLL;
                PandaLog.LIZLLL("PandaProfileMonitorReporter", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                PandaLog.LIZLLL("PandaProfileMonitorReporter", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                jSONObject2.put("duration_detail", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                jSONObject2.put("total_duration", jLIZ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_page_load_monitor_v2", jSONObject2, "com.ss.android.ugc.aweme.profile.panda.monitorV3.PandaProfileMonitorReporter", "com.ss.android.ugc.aweme.profile.panda.monitorV3.PandaProfileMonitorReporter$report$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.monitorV3.PandaProfileMonitorReporter$report$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "PandaProfileMonitorReporter");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
