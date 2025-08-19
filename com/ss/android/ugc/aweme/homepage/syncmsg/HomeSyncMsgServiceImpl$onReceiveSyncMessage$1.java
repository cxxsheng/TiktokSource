package com.ss.android.ugc.aweme.homepage.syncmsg;

import X.C0ISJ;
import X.C1AS5;
import X.C852660XQf;
import X.InterfaceC852610XQa;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.syncmsg.HomeSyncMsgServiceImpl$onReceiveSyncMessage$1", f = "HomeSyncMsgServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class HomeSyncMsgServiceImpl$onReceiveSyncMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC852610XQa $businessMsgManager;
    public final /* synthetic */ String $dataJsonStr;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSyncMsgServiceImpl$onReceiveSyncMessage$1(String str, InterfaceC852610XQa interfaceC852610XQa, Continuation<? super HomeSyncMsgServiceImpl$onReceiveSyncMessage$1> continuation) {
        super(2, continuation);
        this.$dataJsonStr = str;
        this.$businessMsgManager = interfaceC852610XQa;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeSyncMsgServiceImpl$onReceiveSyncMessage$1(this.$dataJsonStr, this.$businessMsgManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$dataJsonStr;
            InterfaceC852610XQa interfaceC852610XQa = this.$businessMsgManager;
            try {
                GsonUtil.LIZ.getClass();
                C0ISJ c0isj = (C0ISJ) GsonUtil.LIZ(str, C0ISJ.class);
                List<C852660XQf> listLIZ = c0isj.LIZ();
                long jLIZIZ = c0isj.LIZIZ();
                if (listLIZ != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listLIZ) {
                        IntRange intRangeLIZIZ = interfaceC852610XQa.LIZIZ();
                        int first = intRangeLIZIZ.getFirst();
                        int last = intRangeLIZIZ.getLast();
                        int iLIZIZ = ((C852660XQf) obj2).LIZIZ();
                        if (first <= iLIZIZ && iLIZIZ <= last) {
                            arrayList.add(obj2);
                        }
                    }
                    interfaceC852610XQa.LIZJ(jLIZIZ, listLIZ);
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.syn1.HomeSyncMsgServiceImpl$onReceiveSyncMessage$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1AS5.LIZIZ.LIZIZ("HomeSyncMsgService", "", thM1869exceptionOrNullimpl);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
