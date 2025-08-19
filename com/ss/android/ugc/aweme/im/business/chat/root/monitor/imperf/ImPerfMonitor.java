package com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf;

import X.C16GM;
import X.C1710920uVz;
import X.C1723450uqC;
import X.C1728090uxg;
import X.C1728100uxh;
import X.C1728540uyP;
import X.C1737730vDE;
import X.C1737750vDG;
import X.C1737760vDH;
import X.C1737820vDN;
import X.C1737970vDc;
import X.C1866520yYx;
import X.C1866710yZG;
import X.C19527011Ld;
import X.C961210b0m;
import X.InterfaceC1737870vDS;
import X.InterfaceC1737920vDX;
import X.InterfaceC1866480yYt;
import X.RunnableC1715740udl;
import Y.ACallableS4S2200000_34;
import android.app.Activity;
import android.os.Handler;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity;
import com.ss.android.ugc.aweme.im.business.chat.root.HalfChatRoomActivity;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImChatFpsThreshold;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import com.ss.android.ugc.aweme.im.service.model.ThreadInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import com.ss.android.ugc.im.fps.ImEnterChatDrawListDetailExperiment;
import com.ss.android.ugc.im.performer.ImReportUseJarvisExperiment;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class ImPerfMonitor {
    public static final Map<String, ImPerfData> LIZ = new LinkedHashMap();
    public static final Map<EnterChatParamsV2, C1737820vDN> LIZIZ = new LinkedHashMap();
    public static final Map<EnterChatParamsV2, Long> LIZJ = new LinkedHashMap();
    public static String LIZLLL = "";
    public static InterfaceC1737920vDX LJ;

    public static final class ImPerfData {
        public C1737970vDc LIZJ;
        public FpsTracer LIZLLL;
        public FpsTracer LJ;
        public final HashMap<String, String> LIZ = new HashMap<>();
        public final C1737730vDE LIZIZ = new C1737730vDE();
        public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((ImPerfMonitor$ImPerfData$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor$ImPerfData$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ImPerfMonitor$ImPerfData$handler$2_invoke");
                return transmitHandler;
            }
        });
        public final RunnableC1715740udl LJI = new Runnable() { // from class: X.0udl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FpsTracer fpsTracer = this.a.LIZLLL;
                if (fpsTracer != null) {
                    fpsTracer.stop();
                }
            }
        };

        public final C1737730vDE LIZ() {
            return this.LIZIZ;
        }

        public final HashMap<String, String> LIZIZ() {
            return this.LIZ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:328:0x0aab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(java.lang.String r31, java.lang.String r32, int r33, long r34, int r36, long r37, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r39, X.C19527011Ld r40) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor.LJII(java.lang.String, java.lang.String, int, long, int, long, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, X.11Ld):void");
    }

    public static String LJIIZILJ() {
        Activity activityLIZ = C1728540uyP.LIZ();
        if (activityLIZ instanceof HalfChatRoomActivity) {
            return "2";
        }
        if (activityLIZ instanceof ChatRoomActivity) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static long LJJ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return LJIJ(conversationId).LIZIZ.LIZJ;
    }

    public static boolean LJIIIZ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (conversationId.length() == 0) {
            conversationId = LIZLLL;
        }
        if (LJIJ(conversationId).LIZIZ.LIZJ > 0) {
            return true;
        }
        return false;
    }

    public static ImPerfData LJIJ(String str) {
        Map<String, ImPerfData> map = LIZ;
        ImPerfData imPerfData = (ImPerfData) ((LinkedHashMap) map).get(str);
        if (imPerfData == null) {
            LIZLLL = str;
            ImPerfData imPerfData2 = new ImPerfData();
            map.put(str, imPerfData2);
            return imPerfData2;
        }
        return imPerfData;
    }

    public static void LIZJ(String str) {
        if (str == null) {
            return;
        }
        ImPerfData imPerfDataLJIJ = LJIJ(str);
        C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
        if (c1737730vDE.LIZJ > 0) {
            C1728100uxh c1728100uxh = c1737730vDE.LJIIZILJ;
            if (c1728100uxh.LIZIZ == 0) {
                c1728100uxh.LIZIZ = System.currentTimeMillis();
                C1728100uxh c1728100uxh2 = imPerfDataLJIJ.LIZIZ.LJIIZILJ;
                long j = c1728100uxh2.LIZIZ;
                long j2 = c1728100uxh2.LIZ;
                if (j >= j2) {
                    imPerfDataLJIJ.LIZ.put("fragment_build_duration", String.valueOf(j - j2));
                }
            }
        }
    }

    public static void LJ(String str) {
        if (str == null) {
            return;
        }
        ImPerfData imPerfDataLJIJ = LJIJ(str);
        C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
        if (c1737730vDE.LIZJ > 0) {
            C1728100uxh c1728100uxh = c1737730vDE.LJIIZILJ;
            if (c1728100uxh.LIZ == 0) {
                c1728100uxh.LIZ = System.currentTimeMillis();
                C1737730vDE c1737730vDE2 = imPerfDataLJIJ.LIZIZ;
                long j = c1737730vDE2.LJIIZILJ.LIZ;
                long j2 = c1737730vDE2.LIZJ;
                if (j > j2) {
                    imPerfDataLJIJ.LIZ.put("click_2_before_fragment_build_duration", String.valueOf(j - j2));
                }
            }
        }
    }

    public static void LJIIJJI(String str) {
        if (str == null) {
            return;
        }
        ImPerfData imPerfDataLJIJ = LJIJ(str);
        C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
        if (c1737730vDE.LIZJ > 0) {
            C1728100uxh c1728100uxh = c1737730vDE.LJIIZILJ;
            if (c1728100uxh.LIZJ == 0) {
                c1728100uxh.LIZJ = System.currentTimeMillis();
                C1728100uxh c1728100uxh2 = imPerfDataLJIJ.LIZIZ.LJIIZILJ;
                long j = c1728100uxh2.LIZJ;
                long j2 = c1728100uxh2.LIZIZ;
                if (j >= j2) {
                    imPerfDataLJIJ.LIZ.put("fragment_build_2_commit_duration", String.valueOf(j - j2));
                }
            }
        }
    }

    public static void LJIILIIL(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ImPerfData imPerfDataLJIJ = LJIJ(conversationId);
        if (imPerfDataLJIJ.LIZIZ.LIZJ > 0) {
            IMLog.i("ImLog_Perf", "enterChatOnRefresh");
            imPerfDataLJIJ.LIZIZ.LJIIZILJ.LJIIIZ = System.currentTimeMillis();
        }
    }

    public static void LJIIL(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ImPerfData imPerfDataLJIJ = LJIJ(conversationId);
        C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
        if (c1737730vDE.LIZJ > 0 && c1737730vDE.LJIIZILJ.LJIIJ == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterChatOnGetData cid ");
            sb.append(conversationId);
            IMLog.i("ImLog_Perf", StringBuilderCache.release(sb));
            imPerfDataLJIJ.LIZIZ.LJIIZILJ.LJIIJ = System.currentTimeMillis();
            C1728100uxh c1728100uxh = imPerfDataLJIJ.LIZIZ.LJIIZILJ;
            long j = c1728100uxh.LJIIIIZZ;
            if (j > 0) {
                long j2 = c1728100uxh.LJIIJ;
                if (j2 >= j) {
                    long j3 = j2 - j;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("the duration resume_2_refresh_data ");
                    sb2.append(j3);
                    IMLog.i("ImLog_Perf", StringBuilderCache.release(sb2));
                    imPerfDataLJIJ.LIZ.put("fragment_resume_2_refresh_data_duration", String.valueOf(j3));
                }
            }
            C1728100uxh c1728100uxh2 = imPerfDataLJIJ.LIZIZ.LJIIZILJ;
            long j4 = c1728100uxh2.LJIIJ;
            if (j4 > c1728100uxh2.LJIIIZ) {
                imPerfDataLJIJ.LIZ.put("msg_query_refresh_2_get_data_duration", String.valueOf(j4 - j4));
            }
        }
    }

    public static void LIZ(JSONObject jSONObject, C1728100uxh c1728100uxh) throws JSONException {
        if (c1728100uxh.LJIILJJIL) {
            jSONObject.put("has_wait_for_sdk", true);
            jSONObject.put("wait_for_sdk_init_msg_preload_timeout", c1728100uxh.LJIJJ);
            jSONObject.put("wait_for_sdk_register_timeout", c1728100uxh.LJIILLIIL);
            jSONObject.put("wait_for_sdk_init_msg_timeout", c1728100uxh.LJIJ);
            jSONObject.put("wait_for_sdk_register_time", c1728100uxh.LJIILL);
            jSONObject.put("wait_for_sdk_init_msg_time", c1728100uxh.LJIIZILJ);
            return;
        }
        jSONObject.put("has_wait_for_sdk", false);
    }

    public static void LIZIZ(String str, String str2) {
        if (str == null) {
            return;
        }
        ImPerfData imPerfDataLJIJ = LJIJ(str);
        if (Intrinsics.areEqual(str2, "bind")) {
            C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
            if (c1737730vDE.LJIL == 0) {
                c1737730vDE.LJIL = System.currentTimeMillis();
            }
        }
        if (Intrinsics.areEqual(str2, "show")) {
            imPerfDataLJIJ.LIZIZ.LJIL = 0L;
        }
    }

    public static void LIZLLL(long j, String str) {
        if (str == null) {
            return;
        }
        ImPerfData imPerfDataLJIJ = LJIJ(str);
        C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
        if (c1737730vDE.LIZJ > 0) {
            C1728100uxh c1728100uxh = c1737730vDE.LJIIZILJ;
            if (c1728100uxh.LJ == 0) {
                c1728100uxh.LJ = j;
                long j2 = c1728100uxh.LIZLLL;
                if (j >= j2) {
                    imPerfDataLJIJ.LIZ.put("fragment_on_create_2_create_view_duration", String.valueOf(j - j2));
                }
            }
        }
    }

    public static void LJFF(String from, String conversationId) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChatCancelTrace from=");
        sb.append(from);
        IMLog.i("ImLog_Perf", StringBuilderCache.release(sb));
        LJIJ(conversationId).LIZIZ.LJIIJ = true;
    }

    public static void LJIIIIZZ(int i, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ImPerfData imPerfDataLJIJ = LJIJ(conversationId);
        if (imPerfDataLJIJ.LIZIZ.LIZJ > 0) {
            imPerfDataLJIJ.LIZ.put("msg_status_when_init", String.valueOf(i));
            if (imPerfDataLJIJ.LIZIZ.LJIIZILJ.LJIIJ == 0) {
                imPerfDataLJIJ.LIZ.put("msg_has_refresh_when_init", "0");
            } else {
                imPerfDataLJIJ.LIZ.put("msg_has_refresh_when_init", ProfileManager.VERSION);
            }
        }
    }

    public static void LJIJJ(String str, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        if (str == null) {
            return;
        }
        ImPerfData imPerfDataLJIJ = LJIJ(str);
        synchronized (imPerfDataLJIJ) {
            C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
            if (c1737730vDE.LIZIZ > 0) {
                if (c1737730vDE.LJIJJ == null) {
                    imPerfDataLJIJ.LIZIZ.LJIJJ = new ArrayList();
                }
                List<String> list = imPerfDataLJIJ.LIZIZ.LJIJJ;
                if (list != null) {
                    list.add(preloadScene.toString());
                }
            }
        }
    }

    public static void LJJI(SessionInfo sessionInfo, long j) {
        SingleSessionInfo singleSessionInfo;
        IMAdLog imAdLog;
        String creativeId;
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (imAdLog = singleSessionInfo.getImAdLog()) != null && (creativeId = imAdLog.getCreativeId()) != null && creativeId.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("custom_page_open_duration", Long.valueOf(j));
            linkedHashMap.put("conversation_id", sessionInfo.getConversationId());
            PlatformAbility.LIZIZ.getAdQuickCommon().LIZ(imAdLog.getCreativeId(), linkedHashMap);
        }
    }

    public static void LJIIJ(String from, String conversationId) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ImPerfData imPerfDataLJIJ = LJIJ(conversationId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChatOnCreate this.enterChat.startTs=");
        sb.append(imPerfDataLJIJ.LIZIZ.LIZJ);
        sb.append(" from=");
        sb.append(from);
        IMLog.i("ImLog_Perf", StringBuilderCache.release(sb));
        C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
        if (c1737730vDE.LIZJ > 0) {
            c1737730vDE.LJFF = System.currentTimeMillis();
        } else {
            if (ActivityStack.getActivityStack().length > 1) {
                return;
            }
            imPerfDataLJIJ.LIZIZ.LIZJ = System.currentTimeMillis();
            imPerfDataLJIJ.LIZIZ.LJFF = System.currentTimeMillis();
        }
    }

    public static void LJIJI(long j, String str) {
        if (str == null) {
            return;
        }
        ImPerfData imPerfDataLJIJ = LJIJ(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChatOnResume cid: ");
        sb.append(str);
        IMLog.i("ImLog_Perf", StringBuilderCache.release(sb));
        C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
        if (c1737730vDE.LIZJ > 0) {
            C1728100uxh c1728100uxh = c1737730vDE.LJIIZILJ;
            if (c1728100uxh.LJIIIIZZ == 0) {
                c1728100uxh.LJIIIIZZ = j;
                long j2 = c1728100uxh.LJII;
                if (j >= j2) {
                    imPerfDataLJIJ.LIZ.put("fragment_on_resume_duration", String.valueOf(j - j2));
                }
            }
        }
    }

    public static void LJIL(C1737730vDE c1737730vDE, int i) throws JSONException {
        if (c1737730vDE.LJJI == null) {
            c1737730vDE.LJJI = new LinkedHashMap();
        }
        JSONObject jSONObject = new JSONObject();
        ImThreadPoolExecutor imThreadPoolExecutorLJFF = ImThreadManager.LJFF();
        if (imThreadPoolExecutorLJFF instanceof ThreadPoolExecutor) {
            jSONObject.put("io_poolSize", imThreadPoolExecutorLJFF.getPoolSize());
            jSONObject.put("io_activeCount", imThreadPoolExecutorLJFF.getActiveCount());
            jSONObject.put("io_queueSize", imThreadPoolExecutorLJFF.getQueue().size());
        }
        ImThreadPoolExecutor imThreadPoolExecutorLIZ = ImThreadManager.LIZ();
        if (imThreadPoolExecutorLIZ instanceof ThreadPoolExecutor) {
            jSONObject.put("bg_pooSize", imThreadPoolExecutorLIZ.getPoolSize());
            jSONObject.put("bg_activeCount", imThreadPoolExecutorLIZ.getActiveCount());
            jSONObject.put("bg_queueSize", imThreadPoolExecutorLIZ.getQueue().size());
        }
        Map<Integer, JSONObject> map = c1737730vDE.LJJI;
        if (map != null) {
            map.put(Integer.valueOf(i), jSONObject);
        }
    }

    @JvmStatic
    public static final void LJIILJJIL(long j, EnterChatParamsV2 enterChatParamsV2, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Map<EnterChatParamsV2, C1737820vDN> map = LIZIZ;
        C1737820vDN c1737820vDN = new C1737820vDN();
        c1737820vDN.LIZ = j;
        c1737820vDN.LIZIZ = scene;
        map.put(enterChatParamsV2, c1737820vDN);
    }

    public static void LJIJJLI(long j, String lifeCycleName, String conversationId) {
        Intrinsics.checkNotNullParameter(lifeCycleName, "lifeCycleName");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        LJIJ(conversationId).LIZ.put(lifeCycleName, String.valueOf(j));
        LIZLLL = conversationId;
    }

    @JvmStatic
    public static final void LJIILL(long j, EnterChatParamsV2 enterChatParamsV2, String str) {
        long jLongValue;
        if (str == null) {
            return;
        }
        ImPerfData imPerfDataLJIJ = LJIJ(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChatStartTrace conversationId = ");
        sb.append(str);
        IMLog.i("ImLog_Perf", StringBuilderCache.release(sb));
        imPerfDataLJIJ.LIZIZ.LJJIFFI();
        if (enterChatParamsV2 != null) {
            C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
            Long lRemove = LIZJ.remove(enterChatParamsV2);
            if (lRemove != null) {
                jLongValue = lRemove.longValue();
            } else {
                jLongValue = 0;
            }
            c1737730vDE.LIZIZ = jLongValue;
            imPerfDataLJIJ.LIZIZ.LIZ = LIZIZ.remove(enterChatParamsV2);
        }
        C1866520yYx.LIZ(new ALambdaS918S0100000_34(imPerfDataLJIJ, 663));
        imPerfDataLJIJ.LIZIZ.LIZJ = j;
        if (ImReportUseJarvisExperiment.LIZ()) {
            InterfaceC1737920vDX interfaceC1737920vDX = LJ;
            if (interfaceC1737920vDX != null) {
                interfaceC1737920vDX.stop();
            }
            if (ImReportUseJarvisExperiment.LIZIZ().LIZ() && new SecureRandom().nextInt(1000) < ImReportUseJarvisExperiment.LIZIZ().LIZJ()) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC1866480yYt perfOpt = platformAbility.getPerfOpt();
                platformAbility.getPerfOpt().LJIIL();
                C16GM c16gmLJJIJLIJ = perfOpt.LJJIJLIJ(10503);
                LJ = c16gmLJJIJLIJ;
                if (c16gmLJJIJLIJ != null) {
                    c16gmLJJIJLIJ.start();
                }
            }
        }
    }

    @JvmStatic
    public static final void LJIILLIIL(String str, String str2, Map<String, String> map, long j, ThreadInfo threadInfo) {
        boolean z;
        if (str == null) {
            return;
        }
        ImPerfData imPerfDataLJIJ = LJIJ(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChatStartTrace conversationId = ");
        sb.append(str);
        IMLog.i("ImLog_Perf", StringBuilderCache.release(sb));
        C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
        c1737730vDE.LJIIIIZZ = str2;
        c1737730vDE.LJI = str;
        c1737730vDE.LJII = threadInfo;
        if (map != null) {
            String str3 = map.get("enter_from");
            String str4 = map.get("enter_method");
            if (str3 != null && str3.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C1737730vDE c1737730vDE2 = imPerfDataLJIJ.LIZIZ;
                c1737730vDE2.getClass();
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                c1737730vDE2.LJIILL = str3;
            }
            if (str4 != null && str4.length() > 0) {
                C1737730vDE c1737730vDE3 = imPerfDataLJIJ.LIZIZ;
                c1737730vDE3.getClass();
                Intrinsics.checkNotNullParameter(str4, "<set-?>");
                c1737730vDE3.LJIILLIIL = str4;
            }
            if (j > 0) {
                imPerfDataLJIJ.LIZIZ.LJIILIIL = true;
            }
        }
    }

    public static void LJI(final String from, final String conversationId, final int i, long j, final int i2, final SessionInfo sessionInfo, final long j2, Boolean bool, final C19527011Ld c19527011Ld) {
        boolean z;
        int iLIZJ;
        String str;
        String str2;
        String str3;
        final long jCurrentTimeMillis = j;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        IMLog.i("Chat enterPageEnd");
        C1737730vDE c1737730vDE = LJIJ(conversationId).LIZIZ;
        if (LJ != null) {
            z = true;
        } else {
            z = false;
        }
        c1737730vDE.LJIIJJI = z;
        List list = null;
        if (ImReportUseJarvisExperiment.LIZ()) {
            InterfaceC1737920vDX interfaceC1737920vDX = LJ;
            if (interfaceC1737920vDX != null) {
                interfaceC1737920vDX.stop();
            }
            LJ = null;
        }
        if (((Boolean) ImEnterChatDrawListDetailExperiment.LIZIZ.getValue()).booleanValue()) {
            ImDropMonitor.LJIIJ = true;
            list = CollectionsKt___CollectionsKt.toList(ImDropMonitor.LIZIZ);
        }
        Map holder = MapsKt__MapsKt.emptyMap();
        try {
            holder = MapsKt__MapsKt.toMap(c1737730vDE.LJIIIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.mon.imperf.imp19", "enterChatEndTrace", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (C1737750vDG.LJFF) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (C1737750vDG.LIZLLL > 0) {
                C1737750vDG.LJIIIZ.put(C1737750vDG.LIZJ("draw"), String.valueOf(jElapsedRealtime - C1737750vDG.LIZLLL));
            }
            if (C1737750vDG.LIZ > 0) {
                C1737750vDG.LJIIIZ.put(C1737750vDG.LIZJ("total"), String.valueOf(jElapsedRealtime - C1737750vDG.LIZ));
            }
            Map<String, String> map = C1737750vDG.LJIIIZ;
            String str4 = "true";
            if (C1737750vDG.LJ) {
                str = "true";
            } else {
                str = "false";
            }
            map.put("is_cold_boot", str);
            if (C1737750vDG.LJI) {
                str2 = "true";
            } else {
                str2 = "false";
            }
            map.put("is_rips", str2);
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
            if (conversationLJII != null) {
                if (!conversationLJII.isGroupChat()) {
                    str4 = "false";
                }
                map.put("is_group", str4);
            }
            map.put("chat_list_layout", String.valueOf(C1737750vDG.LJII));
            C1866710yZG.LJFF("rips_activity_time_chat_room", map);
            Map<String, String> logExtras = sessionInfo.getLogExtras();
            if (logExtras != null) {
                str3 = logExtras.get("unread_message_cnt");
                if (str3 == null) {
                    str3 = "0";
                }
            } else {
                str3 = "";
            }
            ImTask.callInBackground("TimeMonitor-mobVHTech", new ACallableS4S2200000_34(list, conversationId, str3, holder, 2));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : holder.entrySet()) {
                ((Number) entry.getKey()).intValue();
                C1710920uVz c1710920uVz = (C1710920uVz) entry.getValue();
                int i3 = c1710920uVz.LIZ;
                int i4 = c1710920uVz.LIZJ;
                int i5 = c1710920uVz.LIZLLL;
                Pair pair = (Pair) linkedHashMap2.get(Integer.valueOf(i3));
                Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i3));
                if (pair == null) {
                    linkedHashMap2.put(Integer.valueOf(i3), new Pair(Integer.valueOf(i4), Integer.valueOf(i5)));
                    linkedHashMap.put(Integer.valueOf(i3), 1);
                } else if (num != null) {
                    linkedHashMap2.put(Integer.valueOf(i3), new Pair(Integer.valueOf(((Number) pair.getFirst()).intValue() + i4), Integer.valueOf(((Number) pair.getSecond()).intValue() + i5)));
                    linkedHashMap.put(Integer.valueOf(i3), Integer.valueOf(num.intValue() + 1));
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                int iIntValue = ((Number) entry2.getKey()).intValue();
                int iIntValue2 = ((Number) entry2.getValue()).intValue();
                Pair pair2 = (Pair) linkedHashMap2.get(Integer.valueOf(iIntValue));
                if (pair2 != null) {
                    int iIntValue3 = ((Number) pair2.getFirst()).intValue() / iIntValue2;
                    int iIntValue4 = ((Number) pair2.getSecond()).intValue() / iIntValue2;
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        Map<String, String> map2 = C1737750vDG.LJIIJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("rips_nhc_");
                        sb.append(iIntValue);
                        map2.put(StringBuilderCache.release(sb), String.valueOf(iIntValue3));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("rips_nhb_");
                        sb2.append(iIntValue);
                        map2.put(StringBuilderCache.release(sb2), String.valueOf(iIntValue4));
                    } else {
                        Map<String, String> map3 = C1737750vDG.LJIIJ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("rips_hc_");
                        sb3.append(iIntValue);
                        map3.put(StringBuilderCache.release(sb3), String.valueOf(iIntValue3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("rips_hb_");
                        sb4.append(iIntValue);
                        map3.put(StringBuilderCache.release(sb4), String.valueOf(iIntValue4));
                    }
                }
            }
            if (c19527011Ld != null) {
                InterfaceC1737870vDS.LIZ.LIZ(c19527011Ld.LIZ, c19527011Ld.LIZIZ());
            }
        }
        C1737750vDG.LJ = false;
        C1737750vDG.LJFF = false;
        final ImPerfData imPerfDataLJIJ = LJIJ(sessionInfo.getConversationId());
        final ImPerfData imPerfDataLJIJ2 = LJIJ(sessionInfo.getConversationId());
        if (imPerfDataLJIJ2.LIZJ == null) {
            imPerfDataLJIJ2.LIZJ = new C1737970vDc();
        }
        if (imPerfDataLJIJ2.LIZLLL == null) {
            FpsTracer fpsTracer = new FpsTracer("chat_room_x");
            fpsTracer.setDropFrameCallback(new FpsTracer.IDropFrameCallback() { // from class: X.0vDL
                @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
                public final void LIZ(JSONObject jSONObject) {
                    C1737970vDc c1737970vDc = imPerfDataLJIJ2.LIZJ;
                    if (c1737970vDc != null) {
                        Intrinsics.checkNotNull(jSONObject);
                        C1737970vDc.LIZ(c1737970vDc, jSONObject, "chat_room_x", sessionInfo, 0, false, 24);
                    }
                }
            });
            imPerfDataLJIJ2.LIZLLL = fpsTracer;
        }
        if (imPerfDataLJIJ2.LJ == null) {
            FpsTracer fpsTracer2 = new FpsTracer("chat_room");
            fpsTracer2.setDropFrameCallback(new FpsTracer.IDropFrameCallback() { // from class: X.0uz9
                @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
                public final void LIZ(JSONObject jSONObject) {
                    C1737970vDc c1737970vDc = imPerfDataLJIJ2.LIZJ;
                    if (c1737970vDc != null) {
                        Intrinsics.checkNotNull(jSONObject);
                        C1737970vDc.LIZ(c1737970vDc, jSONObject, "chat_room", sessionInfo, 0, true, 8);
                    }
                }
            });
            imPerfDataLJIJ2.LJ = fpsTracer2;
        }
        ((Handler) imPerfDataLJIJ.LJFF.getValue()).post(new Runnable() { // from class: X.0uzE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FpsTracer fpsTracer3 = imPerfDataLJIJ.LIZLLL;
                if (fpsTracer3 != null) {
                    fpsTracer3.start();
                }
                FpsTracer fpsTracer4 = imPerfDataLJIJ.LJ;
                if (fpsTracer4 != null) {
                    fpsTracer4.start();
                }
            }
        });
        Handler handler = (Handler) imPerfDataLJIJ.LJFF.getValue();
        RunnableC1715740udl runnableC1715740udl = imPerfDataLJIJ.LJI;
        C961210b0m c961210b0m = (C961210b0m) ImChatFpsThreshold.LIZIZ.getValue();
        if (c961210b0m != null) {
            iLIZJ = c961210b0m.LIZJ();
        } else {
            iLIZJ = 10;
        }
        handler.postDelayed(runnableC1715740udl, iLIZJ * 1000);
        if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getOuterPushService().LJI() != null && C1737760vDH.LJFF > 0 && C1737760vDH.LJIIL) {
            C1737760vDH.LJIIIIZZ = SystemClock.uptimeMillis() - C1737760vDH.LJFF;
            C1737760vDH.LIZJ = -1L;
            C1737760vDH.LIZLLL = -1L;
            C1737760vDH.LJ = -1L;
            C1737760vDH.LJFF = -1L;
            final long jCurrentTimeMillis2 = System.currentTimeMillis() - PlatformAbility.LIZIZ.getBootLog().LIZIZ();
            ImTask.callInBackground("IMMsgPushMonitor_endChatRoom", new Callable() { // from class: X.0vDF
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String str5;
                    Pair[] pairArr = new Pair[10];
                    pairArr[0] = TuplesKt.to("duration", String.valueOf(C1737760vDH.LJI + C1737760vDH.LJII + C1737760vDH.LJIIIIZZ));
                    pairArr[1] = TuplesKt.to("before_router", String.valueOf(C1737760vDH.LJI));
                    pairArr[2] = TuplesKt.to("end_router", String.valueOf(C1737760vDH.LJII));
                    pairArr[3] = TuplesKt.to("did_appear", String.valueOf(C1737760vDH.LJIIIIZZ));
                    pairArr[4] = TuplesKt.to("start_im", String.valueOf(C1737760vDH.LJIIIZ));
                    pairArr[5] = TuplesKt.to("from_app_start_to_deep_act", String.valueOf(C1737760vDH.LJIIJ - PlatformAbility.LIZIZ.getBootLog().LIZIZ()));
                    pairArr[6] = TuplesKt.to("from_deep_to_chat_activity", String.valueOf(C1737760vDH.LJIIJJI));
                    if (C1737760vDH.LJIIL) {
                        str5 = ProfileManager.VERSION;
                    } else {
                        str5 = "0";
                    }
                    pairArr[7] = TuplesKt.to("is_cold_launch", str5);
                    pairArr[8] = TuplesKt.to("duration_cold", String.valueOf(jCurrentTimeMillis2));
                    pairArr[9] = TuplesKt.to("enter_type", C1737760vDH.LIZIZ);
                    C1866710yZG.LJFF("start_im_with_outer_push", MapsKt__MapsKt.mapOf(pairArr));
                    return Unit.INSTANCE;
                }
            });
        }
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (C1728090uxg.LJI == 0) {
            C1728090uxg.LJI = System.currentTimeMillis();
        }
        ImTask.callInBackground("HolderInfo_enterChatEndTrace", new Callable() { // from class: X.0vDM
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                ImPerfMonitor.LJII(from, conversationId, i, jCurrentTimeMillis, i2, j2, sessionInfo, c19527011Ld);
                return Unit.INSTANCE;
            }
        });
    }
}
