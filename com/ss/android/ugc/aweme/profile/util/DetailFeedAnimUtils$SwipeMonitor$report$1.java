package com.ss.android.ugc.aweme.profile.util;

import X.C1023020ccT;
import X.C1023040ccV;
import X.C961200b0l;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.util.DetailFeedAnimUtils$SwipeMonitor$report$1", f = "DetailFeedAnimUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class DetailFeedAnimUtils$SwipeMonitor$report$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C1023020ccT this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailFeedAnimUtils$SwipeMonitor$report$1(C1023020ccT c1023020ccT, Continuation<? super DetailFeedAnimUtils$SwipeMonitor$report$1> continuation) {
        super(2, continuation);
        this.this$0 = c1023020ccT;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DetailFeedAnimUtils$SwipeMonitor$report$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Long lBoxLong;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                C1023040ccV c1023040ccV = this.this$0.LIZIZ;
                long j = c1023040ccV.LIZ;
                C961200b0l c961200b0lLJ = c1023040ccV.LJ("on_layout_finish");
                if (c961200b0lLJ != null) {
                    lBoxLong = Boxing.boxLong(c961200b0lLJ.LIZ);
                } else {
                    lBoxLong = null;
                }
                long jLIZIZ = C1023020ccT.LIZIZ(lBoxLong, Boxing.boxLong(j));
                long jLIZIZ2 = C1023020ccT.LIZIZ(Boxing.boxLong(this.this$0.LIZIZ.LIZIZ), Boxing.boxLong(j));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("layout_finish_duration", jLIZIZ);
                jSONObject.put("total_duration", jLIZIZ2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_detail_swipe_back_load_monitor", jSONObject, "com.ss.android.ugc.aweme.profile.util.DetailFeedAnimUtils", "com.ss.android.ugc.aweme.profile.util.DetailFeedAnimUtils$SwipeMonitor$report$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.uti.DetailFeedAnimUtils$SwipeMonitor$report$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(th, "DetailFeedAnimUtils");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
