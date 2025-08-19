package com.ss.android.ugc.aweme.homepage.feedtabguide.pitaya;

import X.C1217490hg8;
import X.C1AS2;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.FeedTabGuideManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class FeedTabGuidePitayaManager {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static void LIZ() {
        if (LIZ.compareAndSet(false, true)) {
            C1AS2.LIZIZ.LIZLLL("FeedTabGuidePitayaManager", "ensurePitayaInit registerMessageHandler");
            PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).registerMessageHandler("feed_video_btn_guide", new PitayaMessageHandler());
        }
    }

    public static final class PitayaMessageHandler implements PTYMessageHandler {
        @Override // com.bytedance.pitaya.api.PTYMessageHandler
        public JSONObject onMessage(JSONObject message) {
            Object objCreateFailure;
            Intrinsics.checkNotNullParameter(message, "message");
            C1AS2.LIZIZ.LIZLLL("FeedTabGuidePitayaManager", "onMessage message " + message);
            try {
                objCreateFailure = (C1217490hg8) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(message), C1217490hg8.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.fee177.pit.fee178", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1AS2.LIZIZ.LIZLLL("FeedTabGuidePitayaManager", "onMessage convert json err " + ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            C1217490hg8 c1217490hg8 = (C1217490hg8) objCreateFailure;
            if (c1217490hg8 == null) {
                C1AS2.LIZIZ.LIZLLL("FeedTabGuidePitayaManager", "onMessage result is null");
                return null;
            }
            C1AS2.LIZIZ.LIZLLL("FeedTabGuidePitayaManager", "onMessage result " + c1217490hg8);
            FeedTabGuideManager feedTabGuideManager = FeedTabGuideManager.LIZ;
            FeedTabGuideManager.LIZJ(c1217490hg8);
            return null;
        }
    }
}
