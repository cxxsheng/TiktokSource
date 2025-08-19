package com.ss.android.account;

import X.AbstractC803730VYa;
import X.C0HKM;
import X.C0VP1;
import X.C0VRX;
import X.C0VY8;
import X.C0VYC;
import X.C0VYO;
import X.C0VZW;
import X.C440020H7d;
import X.C810020VjJ;
import X.InterfaceC449270Hco;
import X.InterfaceC799200VGp;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.badger.Badger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;
import com.ss.android.badger.AccountBadger;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;

/* loaded from: classes13.dex */
public class TTAccountInit {
    public static final C0VP1 LIZ;
    public static volatile TTAccountConfig LIZIZ;
    public static volatile C0VY8 LIZJ;
    public static volatile InterfaceC799200VGp LIZLLL;
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public static volatile boolean LJI;
    public static volatile boolean LJII;
    public static volatile ExecutorService LJIIIIZZ;
    public static final C0VYO LJIIIZ;

    public static Context LIZIZ() {
        if (LIZIZ == null) {
            return null;
        }
        return LIZIZ.getApplicationContext();
    }

    public static TTAccountConfig getConfig() {
        if (LIZIZ != null) {
            return LIZIZ;
        }
        throw new IllegalStateException("not init TTAccount config");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0VYO] */
    static {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0VP1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public static void LJI(Message message) {
                switch (message.what) {
                    case 2001:
                        if (!C0VZ8.f2338J) {
                            TTAccountInit.LIZIZ.isLocalTest();
                            C804750Vao.LIZ("never_call_token_init", null);
                            break;
                        }
                        break;
                    case 2002:
                        TTAccountInit.LIZIZ.isLocalTest();
                        break;
                    case 2003:
                        Object obj = message.obj;
                        if (obj != null) {
                            C0VP3 c0vp3 = new C0VP3();
                            c0vp3.LIZ = "！！重要提醒！！";
                            c0vp3.LIZIZ = obj.toString();
                            c0vp3.LIZJ = new C0VP4("我知道了", (View.OnClickListener) null, 6);
                            C0VP7.LIZ.LIZLLL(c0vp3.LIZ());
                            break;
                        }
                        break;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "TTAccountInit_<clinit>_sCheckTokenHandler");
        LIZ = (C0VP1) transmitHandler;
        LJ = false;
        LJIIIZ = new AbstractC803730VYa() { // from class: X.0VYO
        };
    }

    public static void LIZ() {
        LJIIIZ.LIZ("DoComponentReflectionStart", 0, new Pair[0]);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.account.adapter.InternalAccountAdapter").getMethod("init", Context.class), null, new Object[]{LIZIZ.getApplicationContext()});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ac.TTAccountInit", "doComponentReflectionDelay", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LJIIIZ.LIZ("DoComponentReflectionEnd", 0, new Pair[0]);
    }

    public static void LIZLLL(boolean z) {
        if (z) {
            LIZ.postDelayed(new Runnable() { // from class: X.0VYD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TTAccountInit.LIZ();
                    C0HKM.LIZIZ(InterfaceC449270Hco.class, C0VZW.LJJIIZI());
                }
            }, 5000L);
        } else {
            LIZ();
            C0HKM.LIZIZ(InterfaceC449270Hco.class, C0VZW.LJJIIZI());
        }
        if (C440020H7d.LIZJ(LIZIZ.getApplicationContext())) {
            C0VP1 c0vp1 = LIZ;
            c0vp1.sendEmptyMessageDelayed(2001, 60000L);
            c0vp1.sendEmptyMessageDelayed(2002, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            C0VRX.LIZ();
            if (C0VRX.LJJII) {
                C810020VjJ c810020VjJ = AccountBadger.a;
                if (c810020VjJ != null && c810020VjJ.isLogin()) {
                    C0VYC.LIZ("AccountBadger", "doDelayInitTask, login is true, check unfinished tasks");
                    if (AccountBadger.b.compareAndSet(false, true)) {
                        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0VXI
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    Badger.INSTANCE.checkUnfinishedTasks();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.badger.AccountBadger$doDelayInitTask$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    C0VYC.LIZJ("AccountBadger", "doDelayInitTask, checkUnfinishedTasks failed", e);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                C0VYC.LJ("AccountBadger", "doDelayInitTask, login is false, no need to check");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c2 A[Catch: all -> 0x019f, TryCatch #0 {, blocks: (B:7:0x0009, B:9:0x000d, B:11:0x000f, B:17:0x0037, B:18:0x003e, B:19:0x0040, B:21:0x00c2, B:25:0x00d0, B:27:0x00d9, B:28:0x00e7, B:30:0x00ef, B:32:0x00f9, B:33:0x0107, B:35:0x010b, B:36:0x0125, B:38:0x0129, B:39:0x0143, B:41:0x014f, B:43:0x0156, B:45:0x015e, B:46:0x0161, B:48:0x0165, B:49:0x016a, B:50:0x0179, B:52:0x017b, B:54:0x0187, B:55:0x019e, B:24:0x00cc, B:16:0x002a), top: B:60:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cc A[Catch: all -> 0x019f, TryCatch #0 {, blocks: (B:7:0x0009, B:9:0x000d, B:11:0x000f, B:17:0x0037, B:18:0x003e, B:19:0x0040, B:21:0x00c2, B:25:0x00d0, B:27:0x00d9, B:28:0x00e7, B:30:0x00ef, B:32:0x00f9, B:33:0x0107, B:35:0x010b, B:36:0x0125, B:38:0x0129, B:39:0x0143, B:41:0x014f, B:43:0x0156, B:45:0x015e, B:46:0x0161, B:48:0x0165, B:49:0x016a, B:50:0x0179, B:52:0x017b, B:54:0x0187, B:55:0x019e, B:24:0x00cc, B:16:0x002a), top: B:60:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ef A[Catch: all -> 0x019f, TryCatch #0 {, blocks: (B:7:0x0009, B:9:0x000d, B:11:0x000f, B:17:0x0037, B:18:0x003e, B:19:0x0040, B:21:0x00c2, B:25:0x00d0, B:27:0x00d9, B:28:0x00e7, B:30:0x00ef, B:32:0x00f9, B:33:0x0107, B:35:0x010b, B:36:0x0125, B:38:0x0129, B:39:0x0143, B:41:0x014f, B:43:0x0156, B:45:0x015e, B:46:0x0161, B:48:0x0165, B:49:0x016a, B:50:0x0179, B:52:0x017b, B:54:0x0187, B:55:0x019e, B:24:0x00cc, B:16:0x002a), top: B:60:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0187 A[Catch: all -> 0x019f, TryCatch #0 {, blocks: (B:7:0x0009, B:9:0x000d, B:11:0x000f, B:17:0x0037, B:18:0x003e, B:19:0x0040, B:21:0x00c2, B:25:0x00d0, B:27:0x00d9, B:28:0x00e7, B:30:0x00ef, B:32:0x00f9, B:33:0x0107, B:35:0x010b, B:36:0x0125, B:38:0x0129, B:39:0x0143, B:41:0x014f, B:43:0x0156, B:45:0x015e, B:46:0x0161, B:48:0x0165, B:49:0x016a, B:50:0x0179, B:52:0x017b, B:54:0x0187, B:55:0x019e, B:24:0x00cc, B:16:0x002a), top: B:60:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.ss.android.TTAccountConfig r8, java.util.concurrent.ExecutorService r9, X.C0VZB r10) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.account.TTAccountInit.LIZJ(com.ss.android.TTAccountConfig, java.util.concurrent.ExecutorService, X.0VZB):void");
    }
}
