package com.ss.android.ugc.aweme.ml.impl;

import X.C131X;
import X.C131Z;
import X.C19895012m1;
import X.C19934412sN;
import X.C19944512u0;
import X.C19947012uP;
import X.C19947412uT;
import X.C19947612uV;
import X.C19948512ue;
import X.C20011913Bq;
import X.InterfaceC1095640eVb;
import X.InterfaceC19890612lJ;
import X.InterfaceC19936012sd;
import X.InterfaceC19949812ur;
import Y.ACallableS133S0200000_40;
import Y.ACallableS406S0100000_19;
import android.app.Activity;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.ml.impl.MLCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MLCommonServiceImpl extends MLCommonService {
    public static volatile MLCommonServiceImpl LJIIIZ;
    public InterfaceC19890612lJ LIZ;
    public InterfaceC19949812ur LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final long LJI = 5000;
    public boolean LJII = true;
    public boolean LJIIIIZZ = true;

    public static MLCommonServiceImpl LIZ() {
        if (LJIIIZ == null) {
            synchronized (MLCommonServiceImpl.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new MLCommonServiceImpl();
                }
            }
        }
        return LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final InterfaceC19890612lJ getAwemeAdapter() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final InterfaceC19949812ur getC2AwemeAdapter() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final String getDeviceId() {
        String serverDeviceId = TeaAgent.getServerDeviceId();
        if (serverDeviceId == null) {
            return "";
        }
        return serverDeviceId;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onAppBackQuit() {
        C19934412sN.LIZIZ = System.currentTimeMillis();
        onNotifyCommonEvent("app_back_quit", null);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void checkAndInit() {
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        AppMonitor.INSTANCE.isAppBackground();
        MLConstants.LJIIIZ();
        C20011913Bq.LIZIZ(this.LJI, new Runnable() { // from class: X.12so
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MLCommonServiceImpl mLCommonServiceImpl = this.a;
                mLCommonServiceImpl.LJ = true;
                mLCommonServiceImpl.checkNotifyAppColdStart();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void checkNotifyAppColdStart() {
        if (this.LJ && !this.LJFF && !AppMonitor.INSTANCE.isAppBackground()) {
            this.LJFF = true;
            onNotifyCommonEvent("app_cold_start", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final C131Z getEngineRunner(String serviceName) {
        Object objLIZIZ;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        C131X c131x = C19947412uT.LIZ.get(serviceName);
        if (c131x == null) {
            return null;
        }
        C19948512ue c19948512ueLIZLLL = c131x.LIZLLL("getSmartRunner", null);
        if (c19948512ueLIZLLL != null) {
            objLIZIZ = c19948512ueLIZLLL.LIZIZ("result");
        } else {
            objLIZIZ = null;
        }
        if (!(objLIZIZ instanceof C131Z)) {
            return null;
        }
        return (C131Z) objLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onFeedPreloadFinish(String str, boolean z) {
        onNotifyCommonEvent("feed_preload_finish", null);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onTaskPageVisible(String str, boolean z) {
        onNotifyCommonEvent("task_page_visible_2", null);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onC2FeedScrollDragging(String str, InterfaceC19949812ur interfaceC19949812ur) {
        setC2AwemeAdapter(interfaceC19949812ur, str);
        onC2FeedScrollDragging((Aweme) null, "homepage_square");
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onHomePageResume(String str, boolean z) {
        if (Intrinsics.areEqual("homepage_hot", str)) {
            onNotifyCommonEvent("homepage_resume", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onLoadMoreResultBack(List<? extends Aweme> list, String str) {
        C19948512ue c19948512ueLIZIZ = C19947612uV.LIZIZ(null, str);
        c19948512ueLIZIZ.LJIIJJI(list, "aweme_list");
        onNotifyCommonEvent("load_more_result_back", c19948512ueLIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public void onNotifyCommonEvent(String type, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(type, "type");
        SmartServiceManager.Companion.instance().onNotifyCommonEvent(type, c19948512ue);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void addCommonEventListener(String type, InterfaceC19936012sd listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        SmartServiceManager.Companion.instance().LIZ(type, listener);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onWindowFocusChanged(Activity activity, boolean z) {
        C19948512ue c19948512ue = new C19948512ue();
        c19948512ue.LJIIJJI(Boolean.valueOf(z), "hasFocus");
        c19948512ue.LJIIJJI(activity, "activity");
        onNotifyCommonEvent("windows_focus_changed", c19948512ue);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void removeCommonEventListener(String type, InterfaceC19936012sd listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        SmartServiceManager.Companion.instance().LIZLLL(type, listener);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void callNativeSmartServiceMethod(final C19948512ue params, final InterfaceC1095640eVb callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean zAreEqual = Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper());
        Runnable runnable = new Runnable() { // from class: X.12uQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C19953112vO.LIZIZ(params, callback);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.MLCommonServiceImpl$callNativeSmartServiceMethod$runner$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    callback.LIZ(null);
                    EnsureManager.ensureNotReachHere(th, "callNativeSmartServiceMethod safeRun error, please check!!");
                }
            }
        };
        if (zAreEqual) {
            Task.callInBackground(new ACallableS406S0100000_19(runnable, 45));
        } else {
            runnable.run();
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void getNativeSmartFeature(final C19948512ue params, final InterfaceC1095640eVb callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean zAreEqual = Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper());
        Runnable runnable = new Runnable() { // from class: X.12uR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C19953112vO.LIZJ(params, callback);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.MLCommonServiceImpl$getNativeSmartFeature$runner$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    callback.LIZ(null);
                    EnsureManager.ensureNotReachHere(th, "getNativeSmartFeature safeRun error, please check!!");
                }
            }
        };
        if (zAreEqual) {
            Task.callInBackground(new ACallableS406S0100000_19(runnable, 46));
        } else {
            runnable.run();
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService
    public final void onC2FeedScrollDragging(Aweme aweme, String str) {
        String aid;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onC2FeedScrollDragging enterType: ");
        sb.append(str);
        sb.append(" aweme:");
        String nickname = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        onNotifyCommonEvent("c2_feed_scroll_dragging", C19947612uV.LIZIZ(aweme, str));
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onC2FeedScrollIdel(Aweme aweme, String str) {
        String aid;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onC2FeedScrollIdel enterType: ");
        sb.append(str);
        sb.append(" aweme:");
        String nickname = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        onNotifyCommonEvent("c2_feed_scroll_idel", C19947612uV.LIZIZ(aweme, str));
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onPlayFinishFirst(Aweme aweme, String str) {
        String aid;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayFinish enterType: ");
        sb.append(str);
        sb.append(" aweme:");
        String nickname = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        onNotifyCommonEvent("play_finish_first", C19947612uV.LIZIZ(aweme, str));
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onPlayFirstFrame(Aweme aweme, String str) {
        String aid;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayFirstFrame enterType: ");
        sb.append(str);
        sb.append(" aweme:");
        String nickname = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        onNotifyCommonEvent("play_first_frame", C19947612uV.LIZIZ(aweme, str));
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onPlayResume(Aweme aweme, String str) {
        String aid;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayResume enterType: ");
        sb.append(str);
        sb.append(" aweme:");
        String nickname = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        onNotifyCommonEvent("play_resume", C19947612uV.LIZIZ(aweme, str));
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onPlayPrepare(Aweme aweme, String str) {
        String aid;
        String aid2;
        User author;
        MLConstants.LJIIL = System.currentTimeMillis();
        String nickname = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        MLConstants.LJIILIIL = aid;
        this.LIZJ++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayPrepare enterType: ");
        sb.append(str);
        sb.append(" aweme:");
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        sb.append(aid2);
        sb.append('-');
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        sb.append(" prepareCount:");
        sb.append(this.LIZJ);
        StringBuilderCache.release(sb);
        C19948512ue c19948512ueLIZIZ = C19947612uV.LIZIZ(aweme, str);
        if (this.LJIIIIZZ) {
            Task.callInBackground(new ACallableS133S0200000_40(this, c19948512ueLIZIZ, 3));
        } else {
            onNotifyCommonEvent("play_prepare", c19948512ueLIZIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void setAwemeAdapter(InterfaceC19890612lJ interfaceC19890612lJ, String str) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAwemeAdapter index/count:");
        Integer numValueOf2 = null;
        if (interfaceC19890612lJ != null) {
            numValueOf = Integer.valueOf(((C19895012m1) interfaceC19890612lJ).LIZJ());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append('/');
        if (interfaceC19890612lJ != null) {
            numValueOf2 = Integer.valueOf(((C19895012m1) interfaceC19890612lJ).LJ());
        }
        sb.append(numValueOf2);
        sb.append(" enterType:");
        sb.append(str);
        sb.append(" new adapter: ");
        sb.append(interfaceC19890612lJ);
        sb.append(" old:");
        sb.append(this.LIZ);
        StringBuilderCache.release(sb);
        if (!Intrinsics.areEqual(interfaceC19890612lJ, this.LIZ)) {
            this.LIZ = interfaceC19890612lJ;
        }
        if (this.LJII) {
            this.LJII = false;
            C19944512u0.LIZ(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService
    public final void setC2AwemeAdapter(InterfaceC19949812ur interfaceC19949812ur, String str) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setC2AwemeAdapter minIndex/count:");
        Integer numValueOf2 = null;
        if (interfaceC19949812ur != null) {
            numValueOf = Integer.valueOf(interfaceC19949812ur.LIZJ());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append('/');
        if (interfaceC19949812ur != null) {
            numValueOf2 = Integer.valueOf(interfaceC19949812ur.getItemCount());
        }
        sb.append(numValueOf2);
        sb.append(" enterType:");
        sb.append(str);
        sb.append(" new adapter: ");
        sb.append(interfaceC19949812ur);
        sb.append(" old:");
        sb.append(this.LIZ);
        StringBuilderCache.release(sb);
        if (!Intrinsics.areEqual(interfaceC19949812ur, this.LIZIZ) && interfaceC19949812ur != null) {
            this.LIZIZ = interfaceC19949812ur;
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onPlayPrepare(Aweme aweme, String str, InterfaceC19890612lJ interfaceC19890612lJ) {
        setAwemeAdapter(interfaceC19890612lJ, str);
        onPlayPrepare(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onHomePageStop(String str, boolean z, boolean z2) {
        if (Intrinsics.areEqual("homepage_hot", str)) {
            onNotifyCommonEvent("homepage_stop", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onHotDowngradeSwitchChanged(boolean z, int i, int i2) {
        C19947012uP.LIZIZ = z;
        C19947012uP.LIZJ = i;
        C19947012uP.LIZLLL = i2;
        C19948512ue c19948512ue = new C19948512ue();
        c19948512ue.LJIIJJI(Boolean.valueOf(z), "downgrade");
        c19948512ue.LJIIJJI(Integer.valueOf(i), "degradeFlag");
        c19948512ue.LJIIJJI(Integer.valueOf(i2), "level");
        onNotifyCommonEvent("hot_downgrade_event", c19948512ue);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onPlayPause(Aweme aweme, String str, boolean z) {
        String aid;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayPause enterType: ");
        sb.append(str);
        sb.append(" isPagePaused:");
        sb.append(z);
        sb.append(" aweme:");
        String nickname = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        sb.append(" isAppBackground:");
        sb.append(AppMonitor.INSTANCE.isAppBackground());
        StringBuilderCache.release(sb);
        C19948512ue c19948512ueLIZIZ = C19947612uV.LIZIZ(aweme, str);
        c19948512ueLIZIZ.LJIIJJI(Boolean.valueOf(z), "pauseEventIsPagePaused");
        onNotifyCommonEvent("play_pause", c19948512ueLIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onPlayStopCallPlayTime(Aweme aweme, long j, String str) {
        String aid;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayStopCallPlayTime enterType: ");
        sb.append(str);
        sb.append(" duration:");
        sb.append(j);
        sb.append(" aweme:");
        String nickname = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        sb.append(" isAppBackground:");
        sb.append(AppMonitor.INSTANCE.isAppBackground());
        StringBuilderCache.release(sb);
        C19948512ue c19948512ueLIZIZ = C19947612uV.LIZIZ(aweme, str);
        c19948512ueLIZIZ.LJIIJJI(Long.valueOf(j), "playTimeEventDuration");
        onNotifyCommonEvent("play_call_playtime", c19948512ueLIZIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean needDegrade(java.lang.String r9, com.ss.android.ugc.aweme.ml.ab.ClientAIGlobalDegradeConfig r10, com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig r11) {
        /*
            r8 = this;
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "globalConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r0 = r10.getEnable()
            r7 = 0
            if (r0 == 0) goto Le4
            int r3 = X.C19947012uP.LIZJ
            java.lang.Integer r6 = r10.getBatteryLevel()
            java.lang.String r4 = X.C19947012uP.LIZ()
            com.ss.android.ugc.aweme.ml.infra.DegradeConfig r5 = r11.getDegrade()
            r1 = 1
            if (r5 == 0) goto L2f
            boolean r0 = r5.getDisable()
            if (r0 == 0) goto La3
            r2 = 0
        L2e:
            return r2
        L2f:
            r2 = 0
            com.google.gson.JsonObject r0 = r10.getServices()
            r5 = 0
            if (r0 == 0) goto L3b
            com.google.gson.JsonElement r5 = r0.get(r9)
        L3b:
            boolean r0 = r5 instanceof com.google.gson.JsonObject
            if (r0 == 0) goto L8a
            com.google.gson.JsonObject r5 = (com.google.gson.JsonObject) r5
            if (r5 == 0) goto L8a
            java.lang.String r0 = "disable"
            com.google.gson.JsonElement r0 = r5.get(r0)
            if (r0 == 0) goto L53
            boolean r0 = r0.getAsBoolean()
            if (r0 != r1) goto L53
            r2 = 0
            return r2
        L53:
            java.lang.String r1 = "flag_level"
            boolean r0 = r5.has(r1)
            if (r0 == 0) goto L8a
            com.google.gson.JsonElement r1 = r5.get(r1)
            boolean r0 = r1 instanceof com.google.gson.JsonObject
            if (r0 == 0) goto L8a
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1
            if (r1 == 0) goto L8a
            boolean r0 = r1.has(r4)
            if (r0 == 0) goto L8a
            com.google.gson.JsonElement r0 = r1.get(r4)
            if (r0 == 0) goto L88
            boolean r2 = r0.getAsBoolean()
        L77:
            java.lang.String r0 = "battery_level"
            com.google.gson.JsonElement r0 = r5.get(r0)
            if (r0 == 0) goto Lc9
            int r0 = r0.getAsInt()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            goto Lc9
        L88:
            r2 = 0
            goto L77
        L8a:
            com.google.gson.JsonObject r0 = r10.getFlagLevel()
            boolean r0 = r0.has(r4)
            if (r0 == 0) goto Lc9
            com.google.gson.JsonObject r0 = r10.getFlagLevel()
            com.google.gson.JsonElement r0 = r0.get(r4)
            if (r0 == 0) goto Le2
            boolean r2 = r0.getAsBoolean()
            goto Lc9
        La3:
            com.google.gson.JsonObject r0 = r5.getFlagLevel()
            boolean r0 = r0.has(r4)
            if (r0 == 0) goto L2f
            com.google.gson.JsonObject r0 = r5.getFlagLevel()
            com.google.gson.JsonElement r0 = r0.get(r4)
            if (r0 == 0) goto Le0
            boolean r2 = r0.getAsBoolean()
        Lbb:
            java.lang.Integer r0 = r5.getBatteryLevel()
            if (r0 == 0) goto Lc9
            int r0 = r0.intValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        Lc9:
            if (r2 == 0) goto L2e
            if (r3 == 0) goto Ld3
            r0 = 7
            if (r3 == r0) goto Ld3
            r0 = 5
            if (r3 != r0) goto L2e
        Ld3:
            if (r6 == 0) goto L2e
            int r1 = r6.intValue()
            int r0 = X.C199923134c.LIZ()
            if (r0 <= r1) goto L2e
            return r7
        Le0:
            r2 = 0
            goto Lbb
        Le2:
            r2 = 0
            return r2
        Le4:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.impl.MLCommonServiceImpl.needDegrade(java.lang.String, com.ss.android.ugc.aweme.ml.ab.ClientAIGlobalDegradeConfig, com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig):boolean");
    }

    @Override // com.ss.android.ugc.aweme.ml.api.MLCommonService, com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public final void onPlayStop(String str, Aweme aweme, String str2) {
        String nickname;
        String aid;
        String nickname2;
        User author;
        Aweme awemeLIZ;
        User author2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayStop enterType: ");
        sb.append(str2);
        sb.append(" stopAweme:");
        sb.append(str);
        sb.append('-');
        InterfaceC19890612lJ interfaceC19890612lJ = this.LIZ;
        Aweme awemeLIZ2 = null;
        if (interfaceC19890612lJ != null && (awemeLIZ = ((C19895012m1) interfaceC19890612lJ).LIZ(str)) != null && (author2 = awemeLIZ.getAuthor()) != null) {
            nickname = author2.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" curAweme:");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname2 = author.getNickname();
        } else {
            nickname2 = null;
        }
        sb.append(nickname2);
        sb.append("  isAppBackground:");
        sb.append(AppMonitor.INSTANCE.isAppBackground());
        StringBuilderCache.release(sb);
        InterfaceC19890612lJ interfaceC19890612lJ2 = this.LIZ;
        if (interfaceC19890612lJ2 != null) {
            awemeLIZ2 = ((C19895012m1) interfaceC19890612lJ2).LIZ(str);
        }
        C19948512ue c19948512ueLIZIZ = C19947612uV.LIZIZ(awemeLIZ2, str2);
        c19948512ueLIZIZ.LJIIJJI(aweme, "stopEventCurAweme");
        onNotifyCommonEvent("play_stop", c19948512ueLIZIZ);
    }
}
