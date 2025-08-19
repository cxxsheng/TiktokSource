package com.ss.android.ugc.aweme.scalpel;

import X.C0ITO;
import Y.AConsumerS114S0100000_27;
import com.bytedance.libcore.perfcollector.ScalpelMemoryPerfCollector;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS41S0001000_27;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ScalpelVideoFeedbackService {
    public static long LIZ = -1;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZ(final int i) {
        if (!AccountProxyService.userService().isLogin()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZ < 60000) {
            return;
        }
        LIZ = jCurrentTimeMillis;
        if (VideoUploadAB.LIZ()) {
            Single.just(1).observeOn(Schedulers.io()).delay(10L, TimeUnit.SECONDS).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS41S0001000_27(i, 1), 68));
        }
        C0ITO.LIZ.LIZ().post(new Runnable() { // from class: X.0irG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C1258750ikg c1258750ikg = C1258750ikg.h;
                c1258750ikg.g = String.valueOf(i);
                c1258750ikg.LJIILLIIL();
                if (C1261570ipE.LIZIZ()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("feedback_id", i);
                    jSONObject.put("feedback_channel", "video_preposition");
                    C1261570ipE.LIZLLL(C1282220jMX.LJJJJLI, System.currentTimeMillis(), jSONObject, null);
                    String strValueOf = String.valueOf(i);
                    JSONObject jSONObject2 = new JSONObject();
                    if (strValueOf == null) {
                        strValueOf = "";
                    }
                    jSONObject2.put("feedback_id", strValueOf);
                    jSONObject2.put("feedback_channel", "video_preposition");
                    ScalpelMemoryPerfCollector.LIZ.getClass();
                    jSONObject2.put("memory_level", Float.valueOf(ScalpelMemoryPerfCollector.LJ(false).LIZLLL));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("scalpel_feedback_event", jSONObject2, "com.ss.android.ugc.aweme.scalpel.ScalpelVideoFeedbackService", "com.ss.android.ugc.aweme.scalpel.ScalpelVideoFeedbackService", "sendFeedbackEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                }
            }
        });
    }
}
