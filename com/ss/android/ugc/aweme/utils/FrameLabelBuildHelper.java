package com.ss.android.ugc.aweme.utils;

import X.C03WI;
import X.C03X6;
import X.C03X7;
import X.C03X9;
import X.C03XA;
import X.C20011913Bq;
import Y.AConsumerS89S0100000_1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.block.BlockCheckServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.utils.FrameLabelBuildHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.random.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class FrameLabelBuildHelper {
    public static boolean LIZ;
    public static boolean LJ;
    public static ConcurrentLinkedQueue<HashMap<String, Object>> LJI;
    public static C03X6 LJII;
    public static C03X7 LJIIIIZZ;
    public static int LJIIIZ;
    public static ScheduledFuture<?> LJIIJ;
    public static boolean LIZIZ = true;
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static int LJFF = -1;
    public static final Disposable LJIIJJI = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS89S0100000_1(AFLambdaS353S0000000_1.get$arr$(440), 28));
    public static final C03XA LJIIL = C03XA.LIZ;
    public static final C03X9 LJIILIIL = new C03X9();

    public static void LIZIZ() {
        LIZ = false;
        LJ = false;
        LJIIIIZZ = new C03X7(LIZJ, LIZLLL);
        BlockCheckServiceImpl.LJI().LIZJ(LJFF);
        ScheduledFuture<?> scheduledFuture = LJIIJ;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        LJIIJ = null;
        LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.03X5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C03X7 c03x7 = FrameLabelBuildHelper.LJIIIIZZ;
                if (c03x7 != null) {
                    Queue linkedList = FrameLabelBuildHelper.LJI;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                    }
                    C03X6 c03x6 = FrameLabelBuildHelper.LJII;
                    if (c03x6 == null) {
                        c03x6 = new C03X6(1);
                    }
                    FrameLabelBuildHelper.LJII = null;
                    FrameLabelBuildHelper.LJI = null;
                    FrameLabelBuildHelper.LJIIIIZZ = null;
                    if (!linkedList.isEmpty()) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("aid", c03x7.LIZ);
                            jSONObject.put("enter_from", c03x7.LIZIZ);
                            jSONObject.put("frame_data", linkedList);
                            jSONObject.put("enable_video_sample", C03WI.LIZ().getEnableVideoSample());
                            jSONObject.put("enable_video_inner_sample", C03WI.LIZ().getEnableVideoInnerSample());
                            jSONObject.put("enable_session_sample", C03WI.LIZ().getEnableSessionSample());
                            jSONObject.put("enable_user_sample", C03WI.LIZ().getEnableUserSample());
                            jSONObject.put("fps_avg", c03x6.LIZ / c03x6.LIZJ);
                            jSONObject.put("ratio_avg", Float.valueOf(c03x6.LIZIZ / c03x6.LIZJ));
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_frame_label", jSONObject, "com.ss.android.ugc.aweme.utils.FrameLabelBuildHelper", "com.ss.android.ugc.aweme.utils.FrameLabelBuildHelper", "reportFrameLabel", "()V", "0");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fra20", "rfralab", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
        });
    }

    public static void LIZ() {
        long timeOutThreshold;
        ScheduledFuture<?> scheduledFutureSchedule;
        boolean enableVideoInnerSample = C03WI.LIZ().getEnableVideoInnerSample();
        if (enableVideoInnerSample) {
            timeOutThreshold = C03WI.LIZ().getFeedInterval();
        } else {
            timeOutThreshold = C03WI.LIZ().getTimeOutThreshold();
        }
        if (enableVideoInnerSample && Random.Default.nextInt(0, 100) >= C03WI.LIZ().getTarget()) {
            LJFF = -1;
            LJIILIIL.b = true;
        } else {
            LJFF = BlockCheckServiceImpl.LJI().LIZ("frame_label_sample", timeOutThreshold, LJIIL);
            LJIILIIL.b = false;
        }
        C03X9 c03x9 = LJIILIIL;
        c03x9.a = LJFF;
        if (timeOutThreshold <= 0) {
            C20011913Bq.LIZ(c03x9);
        } else {
            ScheduledExecutorService scheduledExecutorServiceLIZLLL = C20011913Bq.LIZLLL();
            if (scheduledExecutorServiceLIZLLL != null) {
                scheduledFutureSchedule = scheduledExecutorServiceLIZLLL.schedule(c03x9, timeOutThreshold, TimeUnit.MILLISECONDS);
            }
            LJIIJ = scheduledFutureSchedule;
        }
        scheduledFutureSchedule = null;
        LJIIJ = scheduledFutureSchedule;
    }
}
