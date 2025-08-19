package com.ss.android.ugc.aweme.longervideo.landscape.mob;

import X.C090C;
import X.C097Y;
import X.C2342908zw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineStart;

/* loaded from: classes45.dex */
public final class MobDSLKt {
    public static final void LIZ(String event, Function1<? super C2342908zw, Unit> function1) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            C2342908zw c2342908zw = new C2342908zw();
            if (function1 != null) {
                function1.invoke(c2342908zw);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(event, c2342908zw.LIZ, "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobDSLKt", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobDSLKt", "mob", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", ProfileManager.VERSION);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.mob.mob31", "m", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    public static final void LIZIZ(String event, CoroutineDispatcher dispatcher, Function1<? super C2342908zw, Unit> function1) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        C097Y.LIZ(C090C.b, dispatcher, CoroutineStart.DEFAULT, new MobDSLKt$mobAsync$1(event, function1, null));
    }
}
