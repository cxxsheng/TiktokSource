package com.ss.android.ugc.aweme.homepage.syncmsg;

import X.C1AS5;
import X.C852660XQf;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS102S1000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class SyncMsgLocalDataHelper {
    public final Lazy LIZ;

    public SyncMsgLocalDataHelper(String repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS102S1000000_1(repo, 12));
    }

    public final void LIZIZ(C852660XQf msg) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str = msg.LIZIZ() + '_' + msg.LIZLLL();
        try {
            Keva keva = (Keva) this.LIZ.getValue();
            GsonUtil.LIZ.getClass();
            keva.storeString(str, GsonUtil.LIZIZ(msg));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.syn1.syn7", "sasyms", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1AS5.LIZIZ.LIZIZ("HomeSyncMsgLocalDataHelper", "saveSyncMsg", thM1869exceptionOrNullimpl);
        }
    }

    public final String LIZ(int i, String res) {
        Intrinsics.checkNotNullParameter(res, "res");
        Keva keva = (Keva) this.LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('_');
        sb.append(res);
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void LIZJ(int i, String res, JSONObject localMsgJson) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(localMsgJson, "localMsgJson");
        try {
            if (localMsgJson.optInt("act") != 2) {
                localMsgJson.put("act", 2);
                ((Keva) this.LIZ.getValue()).storeString(i + '_' + res, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(localMsgJson));
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.syn1.syn7", "ulocmsact1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1AS5.LIZIZ.LIZIZ("HomeSyncMsgLocalDataHelper", "saveSyncMsg", thM1869exceptionOrNullimpl);
        }
    }
}
