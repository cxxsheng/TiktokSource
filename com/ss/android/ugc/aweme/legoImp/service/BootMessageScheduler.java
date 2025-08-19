package com.ss.android.ugc.aweme.legoImp.service;

import X.C1268900j13;
import X.C346801Gd;
import android.os.Handler;
import android.os.Message;
import android.os.MessageQueue;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.service.BootMessageService;
import com.ss.android.ugc.aweme.qmi.QmiHandlerOptV2;
import java.lang.reflect.Field;

/* loaded from: classes21.dex */
public final class BootMessageScheduler {
    public static final Boolean LIZ = Boolean.FALSE;
    public static volatile boolean LIZIZ = false;
    public static boolean LIZJ = true;
    public static boolean LIZLLL = false;
    public static boolean LJ = false;
    public static boolean LJFF = false;
    public static boolean LJI = false;
    public static BootMessageService LJII;

    public enum WatchState {
        WATCH_INIT,
        WATCH_ACTIVITY,
        WATCH_ON_MEASURE,
        WATCH_WINDOW_FOCUS_CHANGE,
        WATCH_ON_DRAW,
        WATCH_DEEPLINK_ACTIVITY,
        WATCH_TRY_PLAY
    }

    public static void LIZJ() {
        LIZ.booleanValue();
    }

    public static BootMessageService LIZ() {
        if (LJII == null) {
            boolean z = LJ;
            boolean z2 = LJFF;
            BootMessageService.f10972t = z;
            BootMessageService.u = z2;
            BootMessageService.v = ((Number) QmiHandlerOptV2.LIZ.getValue()).intValue();
            LJII = new BootMessageService();
        }
        return LJII;
    }

    public static Message LIZIZ() throws NoSuchFieldException, SecurityException {
        Message messageObtain = null;
        if (LIZLLL) {
            BootMessageService bootMessageService = (BootMessageService) Lego.INSTANCE.getComponent(LIZ());
            Handler handler = bootMessageService.h;
            MessageQueue messageQueue = bootMessageService.e;
            if (handler == null) {
                bootMessageService.LIZLLL();
                handler = bootMessageService.h;
            }
            try {
                for (Message messageLJII = (Message) bootMessageService.LJ().get(messageQueue); messageLJII != null; messageLJII = bootMessageService.LJII(messageLJII)) {
                    if (messageLJII.what == 0 && messageLJII.getTarget() == handler) {
                        messageObtain = Message.obtain(messageLJII);
                        return messageObtain;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.boo1", "gme", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
                LIZJ();
            }
            return messageObtain;
        }
        MainLooperOptService mainLooperOptService = (MainLooperOptService) Lego.INSTANCE.getService(MainLooperOptService.class);
        Handler handler2 = mainLooperOptService.b;
        MessageQueue messageQueue2 = mainLooperOptService.d;
        try {
            Field declaredField = mainLooperOptService.z;
            if (declaredField == null) {
                declaredField = mainLooperOptService.r.getDeclaredField("mMessages");
                declaredField.setAccessible(true);
                if (C346801Gd.LIZ()) {
                    mainLooperOptService.z = declaredField;
                }
            }
            for (Message messageLJFF = (Message) declaredField.get(messageQueue2); messageLJFF != null; messageLJFF = mainLooperOptService.LJFF(messageLJFF)) {
                if (messageLJFF.what == 0 && messageLJFF.getTarget() == handler2) {
                    messageObtain = Message.obtain(messageLJFF);
                    return messageObtain;
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.se.mai2", "gme", "java/lang/Exception", ProfileManager.VERSION);
            e2.getMessage();
            LIZJ();
        }
        return messageObtain;
    }

    public static void LIZLLL(WatchState watchState) {
        int i = 1;
        LIZIZ = true;
        if (LIZLLL) {
            Lego lego = Lego.INSTANCE;
            BootMessageService bootMessageService = (BootMessageService) lego.getComponent(LIZ());
            switch (C1268900j13.LIZ[watchState.ordinal()]) {
                case 1:
                    i = 0;
                    break;
                case 2:
                    i = 2;
                    break;
                case 3:
                    i = 3;
                    break;
                case 4:
                    i = 4;
                    break;
                case 5:
                    break;
                case 6:
                    i = 5;
                    break;
                default:
                    i = -1;
                    break;
            }
            bootMessageService.getClass();
            if (i < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateState[ill1]: ");
                sb.append(bootMessageService.o);
                sb.append(" -> ");
                sb.append(i);
                StringBuilderCache.release(sb);
                LIZJ();
                return;
            }
            if (i <= bootMessageService.o) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateState[ill2]: ");
                sb2.append(bootMessageService.o);
                sb2.append(" -> ");
                sb2.append(i);
                StringBuilderCache.release(sb2);
                LIZJ();
                return;
            }
            if (!bootMessageService.p || !lego.isColdBoot() || lego.isBootFinish()) {
                return;
            }
            bootMessageService.o = i;
            bootMessageService.n[i] = false;
            return;
        }
        ((MainLooperOptService) Lego.INSTANCE.getService(MainLooperOptService.class)).LJIIIZ(watchState);
    }

    public static void LJ(View view) {
        Handler handler;
        boolean z;
        boolean z2 = true;
        LIZIZ = true;
        Handler handler2 = null;
        if (LIZLLL) {
            Lego lego = Lego.INSTANCE;
            BootMessageService bootMessageService = (BootMessageService) lego.getComponent(LIZ());
            if (bootMessageService.p && lego.isColdBoot() && !lego.isBootFinish()) {
                if (3 <= bootMessageService.o) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateWindow[f2]: ");
                    sb.append(bootMessageService.o);
                    sb.append(" -> ");
                    sb.append(3);
                    StringBuilderCache.release(sb);
                    LIZJ();
                    return;
                }
                if (bootMessageService.i == null && !bootMessageService.n[3]) {
                    View rootView = view.getRootView();
                    if (rootView == null) {
                        bootMessageService.LJIIL(512);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateWindowFocus[f4]: ");
                        sb2.append(bootMessageService.o);
                        StringBuilderCache.release(sb2);
                        LIZJ();
                        return;
                    }
                    ViewParent parent = rootView.getParent();
                    try {
                        System.currentTimeMillis();
                        Field declaredField = bootMessageService.d.getDeclaredField("mHandler");
                        declaredField.setAccessible(true);
                        Handler handler3 = (Handler) declaredField.get(parent);
                        if (handler3 != null) {
                            Handler handler4 = handler3;
                            if (BootMessageService.u) {
                                System.currentTimeMillis();
                                BootMessageService.VRIHandler vRIHandler = new BootMessageService.VRIHandler(handler3);
                                QmiHandler.setName2(vRIHandler, "BootMessageService_hookVRI_proxy");
                                BootMessageService.VRIHandler vRIHandler2 = vRIHandler;
                                vRIHandler2.LIZIZ(parent, declaredField);
                                handler4 = vRIHandler2;
                            }
                            handler2 = handler4;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.se.boo1", "hovri", "java/lang/Throwable", ProfileManager.VERSION);
                        th.getMessage();
                        LIZJ();
                    }
                    bootMessageService.i = handler2;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("updateWindowFocus[");
                    sb3.append(bootMessageService.p);
                    sb3.append("][");
                    sb3.append(BootMessageService.u);
                    sb3.append("]: ");
                    sb3.append(bootMessageService.o);
                    sb3.append(", ");
                    if (bootMessageService.i != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb3.append(z);
                    StringBuilderCache.release(sb3);
                    bootMessageService.o = 3;
                    if (bootMessageService.i == null) {
                        bootMessageService.LJIIL(1024);
                        bootMessageService.n[bootMessageService.o] = true;
                        return;
                    } else if (BootMessageService.u) {
                        bootMessageService.n[3] = true;
                        return;
                    } else {
                        bootMessageService.n[3] = false;
                        return;
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("updateWindow[f3]: ");
                if (bootMessageService.i == null) {
                    z2 = false;
                }
                sb4.append(z2);
                StringBuilderCache.release(sb4);
                LIZJ();
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("updateWindow[f1]: ");
            sb5.append(bootMessageService.o);
            sb5.append(", ");
            sb5.append(bootMessageService.p);
            sb5.append(", ");
            sb5.append(lego.isColdBoot());
            sb5.append(", ");
            sb5.append(lego.isBootFinish());
            StringBuilderCache.release(sb5);
            LIZJ();
            return;
        }
        MainLooperOptService mainLooperOptService = (MainLooperOptService) Lego.INSTANCE.getService(MainLooperOptService.class);
        if (mainLooperOptService.c == null && mainLooperOptService.h) {
            View rootView2 = view.getRootView();
            if (rootView2 == null) {
                mainLooperOptService.LJIIIIZZ(512);
            } else {
                ViewParent parent2 = rootView2.getParent();
                try {
                    Field field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(mainLooperOptService.LIZJ(), mainLooperOptService.o, new Object[]{"mHandler"});
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(mainLooperOptService.LJ(), field, new Object[]{Boolean.TRUE});
                    handler = (Handler) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(mainLooperOptService.LIZLLL(), field, new Object[]{parent2});
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.se.mai2", "hovrooimphanusedou1ref1", "java/lang/Throwable", ProfileManager.VERSION);
                    th2.getMessage();
                    LIZJ();
                    handler = null;
                }
                mainLooperOptService.c = handler;
                if (handler == null) {
                    mainLooperOptService.LJIIIIZZ(2048);
                    ViewParent parent3 = rootView2.getParent();
                    try {
                        Field declaredField2 = mainLooperOptService.o.getDeclaredField("mHandler");
                        declaredField2.setAccessible(true);
                        handler2 = (Handler) declaredField2.get(parent3);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.le.se.mai2", "hovrooimphan", "java/lang/Throwable", ProfileManager.VERSION);
                        th3.getMessage();
                        LIZJ();
                    }
                    mainLooperOptService.c = handler2;
                    if (handler2 == null) {
                        mainLooperOptService.LJIIIIZZ(1024);
                    }
                }
            }
        }
        mainLooperOptService.LJIIIZ(WatchState.WATCH_WINDOW_FOCUS_CHANGE);
    }
}
