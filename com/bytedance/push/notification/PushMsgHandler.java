package com.bytedance.push.notification;

import X.C0HAY;
import X.C0HK3;
import X.C0HKM;
import X.C0HUY;
import X.C0HZ3;
import X.C0HZA;
import X.C0HZB;
import X.C440770HAa;
import X.C443750HLm;
import X.C443810HLs;
import X.C447270HZa;
import X.C447790HaQ;
import X.C448250HbA;
import X.C448370HbM;
import X.C448430HbS;
import X.C448440HbT;
import X.C451270Hg2;
import X.InterfaceC440940HAr;
import X.InterfaceC448950HcI;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.client.intelligence.IFeatureCallBack;
import com.bytedance.android.service.manager.push.interfaze.IMultiProcessEventSenderService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.push.interfaze.IAccountService;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.bytedance.push.client.intelligence.FeatureCollectionHelper;
import com.bytedance.push.notification.PushMsgHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class PushMsgHandler implements InterfaceC440940HAr {
    public final C451270Hg2 LIZ;
    public final C0HK3 LIZIZ;
    public final InterfaceC448950HcI LIZJ;
    public final C447790HaQ LJFF;
    public final List<Long> LJ = new ArrayList();
    public final C448440HbT LIZLLL = new C448440HbT();

    public static String LIZ() {
        IAccountService iAccountService = C0HZ3.LJIJJLI.LIZJ().LJIJJLI;
        if (iAccountService != null) {
            String secUid = iAccountService.getSecUid();
            if (!TextUtils.isEmpty(secUid)) {
                return secUid;
            }
            return "";
        }
        return "";
    }

    /* renamed from: com.bytedance.push.notification.PushMsgHandler$5, reason: invalid class name */
    public class AnonymousClass5 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ long a;
        public final /* synthetic */ JSONObject b;
        public final /* synthetic */ Context c;

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (PushMsgHandler.this.LJ) {
                if (((ArrayList) PushMsgHandler.this.LJ).contains(Long.valueOf(this.a))) {
                    C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("duplication click:");
                    sb.append(this.b);
                    String strRelease = StringBuilderCache.release(sb);
                    c447270HZa.getClass();
                    C0HZA.LJ("Click", strRelease);
                    return;
                }
                ((ArrayList) PushMsgHandler.this.LJ).add(Long.valueOf(this.a));
                FeatureCollectionHelper.getInstance(this.c).getFeatureForEventReport(new AnonymousClass1(), "event_push_click");
            }
        }

        /* renamed from: com.bytedance.push.notification.PushMsgHandler$5$1, reason: invalid class name */
        public class AnonymousClass1 implements IFeatureCallBack {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.android.service.manager.push.client.intelligence.IFeatureCallBack
            public void onFeatureCallBack(JSONObject jSONObject) throws JSONException {
                if (jSONObject != null) {
                    try {
                        AnonymousClass5.this.b.put("client_feature", jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pus.no.PushMsgHandler$5$1", "onFeatureCallBack", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
                C447270HZa c447270HZa = c0hz3.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("push_click:");
                sb.append(AnonymousClass5.this.b);
                String strRelease = StringBuilderCache.release(sb);
                c447270HZa.getClass();
                C0HZA.LJI("Click", strRelease);
                C0HZB.LIZIZ().getClass();
                final C448370HbM c448370HbMLJIJJLI = C0HZB.LIZLLL().LJIJJLI();
                if (c448370HbMLJIJJLI != null) {
                    C447270HZa c447270HZa2 = c0hz3.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[trackClickPush]optPushClickSessionId:");
                    sb2.append(c448370HbMLJIJJLI.LIZ);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    c447270HZa2.getClass();
                    C0HZA.LJI("Click", strRelease2);
                    if (c448370HbMLJIJJLI.LIZ) {
                        boolean z = !ActivityLifecycleObserver.getIns().isBackGround();
                        C447270HZa c447270HZa3 = c0hz3.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[trackClickPush]isInForeground:");
                        sb3.append(z);
                        sb3.append(" minDelayTimeInMill:");
                        sb3.append(c448370HbMLJIJJLI.LIZIZ);
                        String strRelease3 = StringBuilderCache.release(sb3);
                        c447270HZa3.getClass();
                        C0HZA.LJI("Click", strRelease3);
                        if (z) {
                            long lastForeGroundTime = ActivityLifecycleObserver.getIns().getLastForeGroundTime();
                            long jCurrentTimeMillis = System.currentTimeMillis() - lastForeGroundTime;
                            long j = c448370HbMLJIJJLI.LIZIZ;
                            if (lastForeGroundTime > 0 && jCurrentTimeMillis >= j) {
                                j = 0;
                            }
                            AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                            PushMsgHandler.this.LJIIIIZZ(j, anonymousClass5.b);
                        } else {
                            c0hz3.LIZ.getClass();
                            C0HZA.LJI("Click", "[trackClickPush]delay report push_click until app to foreground");
                            final boolean[] zArr = {false};
                            ActivityLifecycleObserver.getIns().addObserver(new Observer() { // from class: X.0Hak
                                @Override // java.util.Observer
                                public final void update(Observable observable, Object obj) {
                                    boolean z2 = !((Boolean) obj).booleanValue();
                                    if (z2) {
                                        synchronized (zArr) {
                                            if (!zArr[0]) {
                                                C447270HZa c447270HZa4 = C0HZ3.LJIJJLI.LIZ;
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("[trackClickPush]on app status changed,isInForeGround:");
                                                sb4.append(z2);
                                                String strRelease4 = StringBuilderCache.release(sb4);
                                                c447270HZa4.getClass();
                                                C0HZA.LJI("Click", strRelease4);
                                                zArr[0] = true;
                                                PushMsgHandler.AnonymousClass5 anonymousClass52 = PushMsgHandler.AnonymousClass5.this;
                                                PushMsgHandler.this.LJIIIIZZ(c448370HbMLJIJJLI.LIZIZ, anonymousClass52.b);
                                            }
                                        }
                                        ActivityLifecycleObserver.getIns().deleteObserver(this);
                                    }
                                }
                            });
                            if (!ActivityLifecycleObserver.getIns().isBackGround()) {
                                synchronized (zArr) {
                                    if (!zArr[0]) {
                                        c0hz3.LIZ.getClass();
                                        C0HZA.LJI("Click", "[trackClickPush]report click event because app to foreground after add Observer");
                                        zArr[0] = true;
                                        AnonymousClass5 anonymousClass52 = AnonymousClass5.this;
                                        PushMsgHandler.this.LJIIIIZZ(c448370HbMLJIJJLI.LIZIZ, anonymousClass52.b);
                                    }
                                }
                            }
                            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0Ham
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    synchronized (zArr) {
                                        if (!zArr[0]) {
                                            C0HZ3.LJIJJLI.LIZ.getClass();
                                            C0HZA.LJI("Click", "[trackClickPush]backup report click after maxDelayTimeInMill");
                                            zArr[0] = true;
                                            PushMsgHandler.AnonymousClass5 anonymousClass53 = PushMsgHandler.AnonymousClass5.this;
                                            PushMsgHandler.this.LJIIIIZZ(0L, anonymousClass53.b);
                                        }
                                    }
                                }
                            }, c448370HbMLJIJJLI.LIZJ);
                        }
                    }
                }
                c0hz3.LIZ.getClass();
                C0HZA.LJI("Click", "default report push_click");
                AnonymousClass5 anonymousClass53 = AnonymousClass5.this;
                PushMsgHandler.this.LIZIZ.onEventV3("push_click", anonymousClass53.b);
                if (AnonymousClass5.this.a <= 0) {
                    C447270HZa c447270HZa4 = c0hz3.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("error ruleId:");
                    sb4.append(AnonymousClass5.this.a);
                    String strRelease4 = StringBuilderCache.release(sb4);
                    c447270HZa4.getClass();
                    C0HZA.LJ("Click", strRelease4);
                }
            }
        }

        public AnonymousClass5(long j, JSONObject jSONObject, Context context) {
            this.a = j;
            this.b = jSONObject;
            this.c = context;
        }
    }

    public PushMsgHandler(C447790HaQ c447790HaQ) {
        this.LIZ = c447790HaQ.LJIILIIL;
        this.LIZIZ = c447790HaQ.LJIIL;
        this.LIZJ = c447790HaQ.LJIIZILJ;
        this.LJFF = c447790HaQ;
    }

    public static boolean LJI(String str) {
        IAccountService iAccountService = (IAccountService) C0HKM.LIZ(IAccountService.class);
        if (iAccountService != null && !TextUtils.isEmpty(str)) {
            if (TextUtils.equals(str, LIZ())) {
                return true;
            }
            List<String> loginHistoryUids = iAccountService.getLoginHistoryUids();
            if (loginHistoryUids == null || !loginHistoryUids.contains(str)) {
                return false;
            }
            return true;
        }
        C0HZA.LIZIZ("Show", "account service is null，hasLoggedInBefore return false");
        return false;
    }

    public final C448430HbS LIZIZ(final C443810HLs c443810HLs) {
        PushBody pushBodyLJJ = c443810HLs.LJJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[handleMessageShow]delayShowIntervalInSecond:");
        sb.append(pushBodyLJJ.N);
        C0HZA.LIZIZ("PushMsgHandler", StringBuilderCache.release(sb));
        if (pushBodyLJJ.N > 0) {
            C448430HbS c448430HbS = new C448430HbS();
            c448430HbS.LIZ = false;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[handleMessageShow]delay show notification after ");
            sb2.append(pushBodyLJJ.N);
            C0HZA.LIZIZ("PushMsgHandler", StringBuilderCache.release(sb2));
            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0Hb7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LIZJ(c443810HLs);
                }
            }, pushBodyLJJ.N * 1000);
            return c448430HbS;
        }
        return LIZJ(c443810HLs);
    }

    public final C448430HbS LIZJ(C443810HLs c443810HLs) {
        PushBody pushBodyLJJ = c443810HLs.LJJ();
        C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
        if (c0hz3.LIZ().enableClientIntelligencePushShow() && pushBodyLJJ.A && pushBodyLJJ.B > ToolUtils.LJFF()) {
            C0HZA.LIZIZ("PushMsgHandler", "show push by client intelligence");
            return c0hz3.LIZ().showPushWithClientIntelligenceStrategy(c443810HLs, false);
        }
        C0HZA.LIZIZ("PushMsgHandler", "show push directly");
        if (!LJIIIZ(c443810HLs.a, pushBodyLJJ, c443810HLs.e, false, false, null, ToolUtils.LJFF())) {
            C448430HbS c448430HbS = new C448430HbS();
            c448430HbS.LIZ = false;
            return c448430HbS;
        }
        return null;
    }

    public final void LJIIIIZZ(long j, final JSONObject jSONObject) {
        C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[reportPushClickForSessionId]minDelayTimeInMill:");
        sb.append(j);
        String strRelease = StringBuilderCache.release(sb);
        c447270HZa.getClass();
        C0HZA.LJI("Click", strRelease);
        C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0Haq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0HZ3.LJIJJLI.LIZ.getClass();
                C0HZA.LJI("Click", "[reportPushClickForSessionId]report bdpush_push_click_for_session_id now");
                this.b.LIZIZ.onEventV3("bdpush_push_click_for_session_id", jSONObject);
            }
        }, j);
    }

    public final void LIZLLL(int i, String str, String str2) {
        try {
            try {
                String strLIZ = C0HZ3.LJIJJ().LIZ(i, str.getBytes(), false);
                if (strLIZ != null) {
                    str = strLIZ;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.no.PushMsgHandler", "handlePassThroughMsg", "java/lang/Exception", ProfileManager.VERSION);
                C0HZA.LIZIZ("Show", "message handler error");
            }
            LJ(str2, i, new JSONObject(str), false);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pus.no.PushMsgHandler", "handlePassThroughMsg", "org/json/JSONException", ProfileManager.VERSION);
            C0HZ3.LJIIZILJ().LJIIIIZZ("handle_pass_through_msg_exception_" + i + "_" + Log.getStackTraceString(e2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(44:0|2|(1:8)|9|(1:14)(2:11|(2:13|14)(2:26|(1:31)(1:30)))|15|(1:17)(1:25)|18|(1:57)(37:22|ef|61|(2:63|(4:65|(1:79)(1:69)|70|(1:72)))(1:80)|73|(2:75|77)|78|150|81|(2:83|85)|86|(0)|102|103|(0)(0)|107|(0)(0)|111|(0)|114|(0)|117|(0)|120|(0)|123|(0)|126|(0)|129|(0)|132|(0)|137|(0)(0)|140|(0)(0))|58|73|(0)|78|150|81|(0)|86|(0)|102|103|(0)(0)|107|(0)(0)|111|(0)|114|(0)|117|(0)|120|(0)|123|(0)|126|(0)|129|(0)|132|(0)|137|(0)(0)|140|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0355, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0356, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.b.pus.no.PushMsgHandler", "buildPushShowEventParams", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02a6 A[Catch: JSONException -> 0x0355, TryCatch #0 {JSONException -> 0x0355, blocks: (B:81:0x0223, B:83:0x023a, B:85:0x0240, B:86:0x0247, B:88:0x0276, B:92:0x0287, B:94:0x0290, B:99:0x029e, B:101:0x02a6, B:91:0x0280, B:102:0x02ac, B:107:0x02bf, B:111:0x02c9, B:114:0x02d1, B:117:0x02df, B:119:0x0316, B:120:0x031b, B:122:0x031f, B:123:0x0324, B:125:0x032a, B:126:0x0330, B:128:0x0334, B:129:0x033a, B:131:0x0342, B:132:0x034a, B:134:0x034e), top: B:150:0x0223 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0316 A[Catch: JSONException -> 0x0355, TryCatch #0 {JSONException -> 0x0355, blocks: (B:81:0x0223, B:83:0x023a, B:85:0x0240, B:86:0x0247, B:88:0x0276, B:92:0x0287, B:94:0x0290, B:99:0x029e, B:101:0x02a6, B:91:0x0280, B:102:0x02ac, B:107:0x02bf, B:111:0x02c9, B:114:0x02d1, B:117:0x02df, B:119:0x0316, B:120:0x031b, B:122:0x031f, B:123:0x0324, B:125:0x032a, B:126:0x0330, B:128:0x0334, B:129:0x033a, B:131:0x0342, B:132:0x034a, B:134:0x034e), top: B:150:0x0223 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x031f A[Catch: JSONException -> 0x0355, TryCatch #0 {JSONException -> 0x0355, blocks: (B:81:0x0223, B:83:0x023a, B:85:0x0240, B:86:0x0247, B:88:0x0276, B:92:0x0287, B:94:0x0290, B:99:0x029e, B:101:0x02a6, B:91:0x0280, B:102:0x02ac, B:107:0x02bf, B:111:0x02c9, B:114:0x02d1, B:117:0x02df, B:119:0x0316, B:120:0x031b, B:122:0x031f, B:123:0x0324, B:125:0x032a, B:126:0x0330, B:128:0x0334, B:129:0x033a, B:131:0x0342, B:132:0x034a, B:134:0x034e), top: B:150:0x0223 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x032a A[Catch: JSONException -> 0x0355, TryCatch #0 {JSONException -> 0x0355, blocks: (B:81:0x0223, B:83:0x023a, B:85:0x0240, B:86:0x0247, B:88:0x0276, B:92:0x0287, B:94:0x0290, B:99:0x029e, B:101:0x02a6, B:91:0x0280, B:102:0x02ac, B:107:0x02bf, B:111:0x02c9, B:114:0x02d1, B:117:0x02df, B:119:0x0316, B:120:0x031b, B:122:0x031f, B:123:0x0324, B:125:0x032a, B:126:0x0330, B:128:0x0334, B:129:0x033a, B:131:0x0342, B:132:0x034a, B:134:0x034e), top: B:150:0x0223 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0334 A[Catch: JSONException -> 0x0355, TryCatch #0 {JSONException -> 0x0355, blocks: (B:81:0x0223, B:83:0x023a, B:85:0x0240, B:86:0x0247, B:88:0x0276, B:92:0x0287, B:94:0x0290, B:99:0x029e, B:101:0x02a6, B:91:0x0280, B:102:0x02ac, B:107:0x02bf, B:111:0x02c9, B:114:0x02d1, B:117:0x02df, B:119:0x0316, B:120:0x031b, B:122:0x031f, B:123:0x0324, B:125:0x032a, B:126:0x0330, B:128:0x0334, B:129:0x033a, B:131:0x0342, B:132:0x034a, B:134:0x034e), top: B:150:0x0223 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0342 A[Catch: JSONException -> 0x0355, TryCatch #0 {JSONException -> 0x0355, blocks: (B:81:0x0223, B:83:0x023a, B:85:0x0240, B:86:0x0247, B:88:0x0276, B:92:0x0287, B:94:0x0290, B:99:0x029e, B:101:0x02a6, B:91:0x0280, B:102:0x02ac, B:107:0x02bf, B:111:0x02c9, B:114:0x02d1, B:117:0x02df, B:119:0x0316, B:120:0x031b, B:122:0x031f, B:123:0x0324, B:125:0x032a, B:126:0x0330, B:128:0x0334, B:129:0x033a, B:131:0x0342, B:132:0x034a, B:134:0x034e), top: B:150:0x0223 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x034e A[Catch: JSONException -> 0x0355, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0355, blocks: (B:81:0x0223, B:83:0x023a, B:85:0x0240, B:86:0x0247, B:88:0x0276, B:92:0x0287, B:94:0x0290, B:99:0x029e, B:101:0x02a6, B:91:0x0280, B:102:0x02ac, B:107:0x02bf, B:111:0x02c9, B:114:0x02d1, B:117:0x02df, B:119:0x0316, B:120:0x031b, B:122:0x031f, B:123:0x0324, B:125:0x032a, B:126:0x0330, B:128:0x0334, B:129:0x033a, B:131:0x0342, B:132:0x034a, B:134:0x034e), top: B:150:0x0223 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x023a A[Catch: JSONException -> 0x0355, TryCatch #0 {JSONException -> 0x0355, blocks: (B:81:0x0223, B:83:0x023a, B:85:0x0240, B:86:0x0247, B:88:0x0276, B:92:0x0287, B:94:0x0290, B:99:0x029e, B:101:0x02a6, B:91:0x0280, B:102:0x02ac, B:107:0x02bf, B:111:0x02c9, B:114:0x02d1, B:117:0x02df, B:119:0x0316, B:120:0x031b, B:122:0x031f, B:123:0x0324, B:125:0x032a, B:126:0x0330, B:128:0x0334, B:129:0x033a, B:131:0x0342, B:132:0x034a, B:134:0x034e), top: B:150:0x0223 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0276 A[Catch: JSONException -> 0x0355, TryCatch #0 {JSONException -> 0x0355, blocks: (B:81:0x0223, B:83:0x023a, B:85:0x0240, B:86:0x0247, B:88:0x0276, B:92:0x0287, B:94:0x0290, B:99:0x029e, B:101:0x02a6, B:91:0x0280, B:102:0x02ac, B:107:0x02bf, B:111:0x02c9, B:114:0x02d1, B:117:0x02df, B:119:0x0316, B:120:0x031b, B:122:0x031f, B:123:0x0324, B:125:0x032a, B:126:0x0330, B:128:0x0334, B:129:0x033a, B:131:0x0342, B:132:0x034a, B:134:0x034e), top: B:150:0x0223 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x029b A[PHI: r9
      0x029b: PHI (r9v3 int) = (r9v5 int), (r9v6 int) binds: [B:93:0x028e, B:96:0x0299] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x029e A[Catch: JSONException -> 0x0355, TryCatch #0 {JSONException -> 0x0355, blocks: (B:81:0x0223, B:83:0x023a, B:85:0x0240, B:86:0x0247, B:88:0x0276, B:92:0x0287, B:94:0x0290, B:99:0x029e, B:101:0x02a6, B:91:0x0280, B:102:0x02ac, B:107:0x02bf, B:111:0x02c9, B:114:0x02d1, B:117:0x02df, B:119:0x0316, B:120:0x031b, B:122:0x031f, B:123:0x0324, B:125:0x032a, B:126:0x0330, B:128:0x0334, B:129:0x033a, B:131:0x0342, B:132:0x034a, B:134:0x034e), top: B:150:0x0223 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final int r27, org.json.JSONObject r28, boolean r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.push.notification.PushMsgHandler.LJFF(int, org.json.JSONObject, boolean):void");
    }

    public final void LJ(final String str, final int i, final JSONObject jSONObject, final boolean z) throws JSONException {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            C440770HAa.LIZJ().LIZLLL(new Runnable(jSONObject, i, str, z) { // from class: X.0Hb9
                public CallbackRunnable _d_p;
                public final /* synthetic */ JSONObject a;
                public final /* synthetic */ int b;
                public final /* synthetic */ boolean c;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.d.LJFF(this.b, this.a, this.c);
                }

                {
                    this.c = z;
                }
            });
        } else {
            LJFF(i, jSONObject, z);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:4|(2:27|6)(1:7)|(3:25|8|(1:10))|23|16|(1:18)|21|22) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.b.pus.no.PushMsgHandler", "trackClickPush", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: JSONException -> 0x0042, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0042, blocks: (B:16:0x002f, B:18:0x003b), top: B:23:0x002f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(android.content.Context r12, com.bytedance.push.PushBody r13, boolean r14, org.json.JSONObject r15) {
        /*
            r11 = this;
            r3 = r13
            if (r3 == 0) goto L5d
            java.lang.String r2 = "rule_id64"
            java.lang.String r5 = "c.b.pus.no.PushMsgHandler"
            java.lang.String r4 = "1"
            if (r15 != 0) goto L12
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L25
            r9.<init>()     // Catch: java.lang.Throwable -> L25
            goto L13
        L12:
            r9 = r15
        L13:
            java.lang.String r0 = r9.optString(r2)     // Catch: java.lang.Throwable -> L23
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L2f
            long r0 = r3.c     // Catch: java.lang.Throwable -> L23
            r9.put(r2, r0)     // Catch: java.lang.Throwable -> L23
            goto L2f
        L23:
            r2 = move-exception
            goto L27
        L25:
            r2 = move-exception
            r9 = r15
        L27:
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "parseRuleId64"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r1, r4)
        L2f:
            java.lang.String r1 = "push_show_type"
            int r0 = r3.w     // Catch: org.json.JSONException -> L42
            r9.put(r1, r0)     // Catch: org.json.JSONException -> L42
            org.json.JSONObject r1 = r3.f8107t     // Catch: org.json.JSONException -> L42
            if (r1 == 0) goto L4f
            java.lang.String r0 = "ttpush_event_extra"
            r9.put(r0, r1)     // Catch: org.json.JSONException -> L42
            goto L4f
        L42:
            r2 = move-exception
            java.lang.String r1 = "trackClickPush"
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r1, r0, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
        L4f:
            long r4 = r3.b
            java.lang.String r6 = r3.d
            java.lang.String r7 = r3.f
            boolean r10 = r3.I
            r8 = r14
            r3 = r12
            r2 = r11
            r2.LJIIJ(r3, r4, r6, r7, r8, r9, r10)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.push.notification.PushMsgHandler.LJIIJJI(android.content.Context, com.bytedance.push.PushBody, boolean, org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4 A[Catch: JSONException -> 0x00f9, TRY_LEAVE, TryCatch #3 {JSONException -> 0x00f9, blocks: (B:14:0x0059, B:18:0x00ba, B:20:0x00cd, B:30:0x00ee, B:32:0x00f4, B:29:0x00e9, B:17:0x0099, B:15:0x0068), top: B:45:0x0059, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(android.content.Context r18, int r19, java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.push.notification.PushMsgHandler.LJII(android.content.Context, int, java.lang.String, java.lang.String):boolean");
    }

    public final boolean LJIIIZ(final int i, final PushBody pushBody, final boolean z, boolean z2, final boolean z3, final String str, final long j) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z4;
        if (z2 || i == 2) {
            ThreadPlus.runOnChildThread(new Runnable() { // from class: com.bytedance.push.notification.PushMsgHandler.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectOptJSONObject;
                    int iOptInt;
                    int iOptInt2;
                    String str2;
                    JSONObject jSONObjectOptJSONObject2;
                    if (pushBody != null) {
                        final JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("rule_id", pushBody.b);
                            jSONObject.put("rule_id64", pushBody.c);
                            jSONObject.put("sender", i);
                            if (i == 2 && pushBody.LIZJ() != -1) {
                                jSONObject.put("sender", pushBody.LIZJ());
                            }
                            jSONObject.put("push_sdk_version", String.valueOf(30917));
                            jSONObject.put("push_sdk_version_name", "3.9.17-rc.0-bugfix");
                            jSONObject.put("ttpush_sec_target_uid", pushBody.f);
                            jSONObject.put("local_sec_uid", PushMsgHandler.LIZ());
                            jSONObject.put("push_show_type", pushBody.w);
                            JSONObject jSONObject2 = pushBody.k;
                            if (jSONObject2 == null || (jSONObjectOptJSONObject = jSONObject2.optJSONObject("proxy_notification_info")) == null) {
                                iOptInt = -1;
                            } else {
                                iOptInt = jSONObjectOptJSONObject.optInt("origin_app", -1);
                            }
                            JSONObject jSONObject3 = pushBody.k;
                            if (jSONObject3 != null && (jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("proxy_notification_info")) != null) {
                                iOptInt2 = jSONObjectOptJSONObject2.optInt("target_app", -1);
                            } else {
                                iOptInt2 = -1;
                            }
                            if (iOptInt != -1) {
                                jSONObject.put("origin_app", iOptInt);
                            }
                            if (iOptInt2 != -1) {
                                jSONObject.put("target_app", iOptInt2);
                            }
                            if (PushMsgHandler.LJI(pushBody.f)) {
                                str2 = ProfileManager.VERSION;
                            } else {
                                str2 = "0";
                            }
                            jSONObject.put("is_self", str2);
                            jSONObject.put("client_time", ToolUtils.LJFF());
                            long j2 = j;
                            if (j2 > 0) {
                                jSONObject.put("arrive_time", j2);
                            }
                            jSONObject.put("handle_by_sdk", z);
                            jSONObject.put("message_expired", z3);
                            jSONObject.put("server_client_intelligence_push_show_mode", pushBody.C);
                            jSONObject.put("server_client_intelligence_push_show_sub_mode", pushBody.D);
                            C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
                            jSONObject.put("client_intelligence_push_show_mode", c0hz3.LIZ().getClientIntelligenceSettings().LJIIIZ);
                            jSONObject.put("client_intelligence_push_show_sub_mode", c0hz3.LIZ().getClientIntelligenceSettings().LJIIJ);
                            jSONObject.put("show_reason", str);
                            String str3 = pushBody.s;
                            if (str3 != null) {
                                jSONObject.put("push_style", str3);
                            }
                            if (!TextUtils.isEmpty(pushBody.d)) {
                                jSONObject.put("ttpush_group_id", pushBody.d);
                            }
                            JSONObject jSONObject4 = pushBody.f8107t;
                            if (jSONObject4 != null) {
                                jSONObject.put("ttpush_event_extra", jSONObject4);
                            }
                            int i6 = pushBody.E;
                            if (i6 >= 0) {
                                jSONObject.put("min_display_interval_from_last_msg", i6);
                            }
                            int i7 = pushBody.F;
                            if (i7 >= 0) {
                                jSONObject.put("min_display_interval_from_foreground", i7);
                            }
                            FeatureCollectionHelper.getInstance(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication).getFeatureForEventReport(new IFeatureCallBack() { // from class: com.bytedance.push.notification.PushMsgHandler.3.1
                                @Override // com.bytedance.android.service.manager.push.client.intelligence.IFeatureCallBack
                                public void onFeatureCallBack(JSONObject jSONObject5) throws JSONException {
                                    boolean z5;
                                    if (jSONObject5 != null) {
                                        try {
                                            jSONObject.put("client_feature", jSONObject5);
                                        } catch (JSONException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.pus.no.PushMsgHandler$3$1", "onFeatureCallBack", "org/json/JSONException", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        }
                                    }
                                    IMultiProcessEventSenderService iMultiProcessEventSenderServiceLJII = C0HZ3.LJIJJLI.LJII();
                                    if (i == 2) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    iMultiProcessEventSenderServiceLJII.onEventV3(z5, "notification_show_ug", jSONObject);
                                }
                            }, "event_notification_show_ug");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.pus.no.PushMsgHandler$3", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            });
        }
        boolean zLIZIZ = C443750HLm.LIZLLL(this.LJFF.LIZ).LIZIZ(pushBody.c);
        C0HZB.LIZIZ().getClass();
        C448250HbA c448250HbALJLJLLL = C0HZB.LIZLLL().LJLJLLL();
        if (!c448250HbALJLJLLL.LIZ) {
            C0HZA.LIZIZ("PushMsgHandler", "[needInterceptNotificationShowBecauseBlackTimeWindow] not intercept because settings.needIntercept is false");
        } else if (!pushBody.G) {
            C0HZA.LIZIZ("PushMsgHandler", "[needInterceptNotificationShowBecauseBlackTimeWindow] not intercept because pushBody.allowInterceptInBlackTimeWindow is invalid");
        } else {
            int i6 = c448250HbALJLJLLL.LIZLLL;
            if ((i6 != 0 && i6 != 1) || (i2 = c448250HbALJLJLLL.LIZIZ) < 0 || i2 > 23 || (i3 = c448250HbALJLJLLL.LIZJ) < 0 || i3 > 59 || (i4 = c448250HbALJLJLLL.LJ) < 0 || i4 > 23 || (i5 = c448250HbALJLJLLL.LJFF) < 0 || i5 > 60) {
                C0HZA.LJ("PushMsgHandler", "[needInterceptNotificationShowBecauseBlackTimeWindow] not intercept because beginTime and endTime is invalid");
            } else {
                Calendar calendar = Calendar.getInstance();
                Calendar calendar2 = Calendar.getInstance();
                calendar2.set(11, c448250HbALJLJLLL.LIZIZ);
                calendar2.set(12, c448250HbALJLJLLL.LIZJ);
                calendar2.set(13, 0);
                Calendar calendar3 = Calendar.getInstance();
                calendar3.set(11, c448250HbALJLJLLL.LJ);
                calendar3.set(12, c448250HbALJLJLLL.LJFF);
                calendar3.set(13, 0);
                if (calendar.before(calendar3)) {
                    C0HZA.LIZIZ("PushMsgHandler", "[needInterceptNotificationShowBecauseBlackTimeWindow] nowCalendar before endCalendar , reduce beginCalendar day");
                    calendar2.add(5, -c448250HbALJLJLLL.LIZLLL);
                } else {
                    C0HZA.LIZIZ("PushMsgHandler", "[needInterceptNotificationShowBecauseBlackTimeWindow] nowCalendar after endCalendar , add endCalendar day");
                    calendar3.add(5, c448250HbALJLJLLL.LIZLLL);
                }
                if (!calendar2.after(calendar3)) {
                    if (calendar.after(calendar2) && calendar.before(calendar3)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    C0HZA.LIZIZ("PushMsgHandler", String.format("[needInterceptNotificationShowBecauseBlackTimeWindow] result of add day is %b", Boolean.valueOf(z4)));
                    if (z4) {
                        long timeInMillis = calendar3.getTimeInMillis() - calendar.getTimeInMillis();
                        if (C0HUY.c == null) {
                            synchronized (C0HUY.class) {
                                if (C0HUY.c == null) {
                                    C0HUY.c = new C0HUY();
                                }
                            }
                        }
                        C0HUY c0huy = C0HUY.c;
                        long j2 = timeInMillis + 60000;
                        if (!c0huy.b.compareAndSet(false, true)) {
                            C0HZA.LIZIZ("NotificationTimer", "[startNotificationShowTask] not start new timer task because cur has exists");
                        } else {
                            C0HZA.LIZIZ("NotificationTimer", String.format("[startNotificationShowTask]handle message after %s", Long.valueOf(j2)));
                            C440770HAa.LIZJ().LJ(c0huy, j2);
                        }
                        if (zLIZIZ) {
                            C0HZA.LIZIZ("PushMsgHandler", "[showNotification] intercept notification show because cur is in black time window");
                            return false;
                        }
                    }
                }
            }
        }
        C0HZA.LIZIZ("PushMsgHandler", "[showNotification] not intercept notification show");
        long jLJ = C443750HLm.LIZLLL(this.LJFF.LIZ).LJ(pushBody.c);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showNotification] markMessageAsShown: ");
        sb.append(pushBody.b);
        sb.append(" updateMessageStatusResult:");
        sb.append(jLJ);
        sb.append(" pushBody.bdpushStr:");
        sb.append(pushBody.s);
        C0HZA.LIZIZ("PushMsgHandler", StringBuilderCache.release(sb));
        if (jLJ >= 0) {
            if (!z3) {
                C451270Hg2 c451270Hg2 = this.LIZ;
                if (c451270Hg2 != null) {
                    c451270Hg2.LIZJ(C0HAY.LIZ, i, pushBody, z, j);
                } else {
                    C0HZA.LJ("PushMsgHandler", "failed show notification because mPushReceiveHandler is null!");
                    return true;
                }
            }
            return true;
        }
        C0HZA.LJ("PushMsgHandler", "failed show notification because updateMessageStatusResult is invalid!");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(android.content.Context r10, long r11, java.lang.String r13, java.lang.String r14, boolean r15, org.json.JSONObject r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.push.notification.PushMsgHandler.LJIIJ(android.content.Context, long, java.lang.String, java.lang.String, boolean, org.json.JSONObject, boolean):void");
    }
}
