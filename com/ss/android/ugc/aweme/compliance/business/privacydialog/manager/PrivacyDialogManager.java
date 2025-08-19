package com.ss.android.ugc.aweme.compliance.business.privacydialog.manager;

import X.InterfaceC833600WgF;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.dialog.PrivacyPolicyDialogNew;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.inner.IPrivacyDialogBusinessInnerService;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.inner.PrivacyDialogBusinessInnerDefaultService;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.util.PrivacyDialogBusinessException;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.util.PrivacyDialogManageUtil;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.util.PrivacyDialogUIException;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS120S0110000_6;
import kotlin.jvm.internal.ALambdaS133S0110000_20;
import kotlin.jvm.internal.ALambdaS164S0101000_20;
import kotlin.jvm.internal.ALambdaS196S1100000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PrivacyDialogManager {
    public static final PrivacyDialogManager LIZ = new PrivacyDialogManager();
    public static volatile Map<String, PrivacyPolicyDialogNew> LIZIZ;
    public static final Map<InterfaceC833600WgF, String> LIZJ;
    public static volatile boolean LIZLLL;

    public final synchronized void LJI() {
        LJIIZILJ(AFLambdaS318S0000000_20.get$arr$(205));
    }

    static {
        Map<String, PrivacyPolicyDialogNew> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        LIZIZ = mapSynchronizedMap;
        Map<InterfaceC833600WgF, String> mapSynchronizedMap2 = Collections.synchronizedMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap2, "synchronizedMap(...)");
        LIZJ = mapSynchronizedMap2;
    }

    public static boolean LJII() {
        IPrivacyDialogBusinessInnerService iPrivacyDialogBusinessInnerServiceLIZ;
        SharedPreferences sharedPreferences = PrivacyDialogManageUtil.LIZ;
        boolean zEnable = false;
        try {
            ALog.i("PrivacyDialogManageUtil", String.valueOf(false));
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrivacyDialogBusinessInnerService.class, false);
            if (serviceFromMap != null) {
                iPrivacyDialogBusinessInnerServiceLIZ = (IPrivacyDialogBusinessInnerService) serviceFromMap;
            } else {
                iPrivacyDialogBusinessInnerServiceLIZ = PrivacyDialogBusinessInnerDefaultService.LIZ();
            }
            zEnable = iPrivacyDialogBusinessInnerServiceLIZ.enable();
            return zEnable;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.privacydialog.uti.PrivacyDialogManageUtil", "newPrivacyDialogEnable", "java/lang/Exception", ProfileManager.VERSION);
            return zEnable;
        }
    }

    public final synchronized void LIZ() {
        if (!LJII()) {
            return;
        }
        LJIIZILJ(AFLambdaS318S0000000_20.get$arr$(199));
        LJIILLIIL(AFLambdaS318S0000000_20.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
        LJIIZILJ(AFLambdaS318S0000000_20.get$arr$(201));
    }

    public static void LIZIZ() {
        for (Object obj : new LinkedHashMap(LIZIZ).entrySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            try {
                ((PrivacyPolicyDialogNew) ((Map.Entry) obj).getValue()).dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.privacydialog.man.PrivacyDialogManager", "dismissAllDialog", "java/lang/Exception", ProfileManager.VERSION);
                Ensure.ensureNotReachHere(new PrivacyDialogUIException("", e), "PrivacyDialogUIException");
            }
        }
    }

    public final synchronized void LJFF(Dialog dialog) {
        LJIILLIIL(new ALambdaS851S0100000_20(dialog, 299));
    }

    public final void LJIIIIZZ(PrivacyPolicyDialogNew dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LJIIZILJ(new ALambdaS837S0100000_6(dialog, 283));
    }

    public final void LJIIJ(PrivacyPolicyDialogNew dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LJIILLIIL(new ALambdaS851S0100000_20(dialog, 302));
    }

    public final synchronized PrivacyPolicyDialogNew LJIJJLI(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIL(context, null);
    }

    public final synchronized void LJ(Dialog dialog) {
        LJIILLIIL(new ALambdaS851S0100000_20(dialog, 298));
        LJIIZILJ(AFLambdaS318S0000000_20.get$arr$(204));
    }

    public final synchronized void LJIIIZ(DialogInterface dialogInterface) {
        LJIILLIIL(new ALambdaS851S0100000_20(dialogInterface, 300));
        LJIIZILJ(new ALambdaS851S0100000_20(dialogInterface, 301));
    }

    public final synchronized void LJIIJJI(PrivacyPolicyDialogNew dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LJIIZILJ(new ALambdaS837S0100000_6(dialog, 284));
        LJIILLIIL(new ALambdaS851S0100000_20(dialog, 303));
    }

    public final synchronized void LJIILL(PrivacyPolicyDialogNew dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LJIILLIIL(new ALambdaS851S0100000_20(dialog, 306));
    }

    public final synchronized void LJIILIIL(PrivacyPolicyDialogNew dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LJIIZILJ(new ALambdaS837S0100000_6(dialog, 285));
        LJIILLIIL(new ALambdaS851S0100000_20(dialog, 304));
        LJIIZILJ(new ALambdaS851S0100000_20(dialog, 305));
    }

    public final synchronized void LJIILLIIL(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            action.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.privacydialog.man.PrivacyDialogManager", "processBusinessComponentSafely", "java/lang/Throwable", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(new PrivacyDialogBusinessException("", th), "PrivacyDialogBusinessException");
        }
    }

    public final synchronized void LJIIZILJ(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            action.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.privacydialog.man.PrivacyDialogManager", "processUICodeSafely", "java/lang/Throwable", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(new PrivacyDialogUIException("", th), "PrivacyDialogUIException");
        }
    }

    public final synchronized <T> T LJIJ(Function0<? extends T> action) {
        T tInvoke;
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            tInvoke = action.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.privacydialog.man.PrivacyDialogManager", "processUIComponentSafelyWithReturn", "java/lang/Throwable", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(new PrivacyDialogUIException("", th), "PrivacyDialogUIException");
            tInvoke = null;
        }
        return tInvoke;
    }

    public static void LJIJJ(Dialog dialog) {
        if (dialog instanceof PrivacyPolicyDialogNew) {
            PrivacyPolicyDialogNew privacyPolicyDialogNew = (PrivacyPolicyDialogNew) dialog;
            if (privacyPolicyDialogNew.getMContext() != null) {
                LIZIZ.remove(String.valueOf(System.identityHashCode(privacyPolicyDialogNew.getMContext())));
                return;
            }
        }
        Iterator<Map.Entry<String, PrivacyPolicyDialogNew>> it = LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, PrivacyPolicyDialogNew> next = it.next();
            if (Intrinsics.areEqual(next.getValue(), dialog) || next.getValue() == null) {
                it.remove();
            }
        }
    }

    public static void LJIJI(InterfaceC833600WgF interfaceC833600WgF, PrivacyPolicyDialogNew privacyPolicyDialogNew) {
        if (interfaceC833600WgF != null) {
            Map<InterfaceC833600WgF, String> map = LIZJ;
            if (!map.containsKey(interfaceC833600WgF)) {
                if (privacyPolicyDialogNew != null) {
                    privacyPolicyDialogNew.registerBusinessComponent(interfaceC833600WgF);
                    map.put(interfaceC833600WgF, String.valueOf(System.identityHashCode(privacyPolicyDialogNew)));
                } else {
                    map.put(interfaceC833600WgF, null);
                }
            }
        }
    }

    public final synchronized void LIZLLL(Dialog dialog, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LJIILLIIL(new ALambdaS196S1100000_20(dialog, type, 7));
    }

    public final synchronized void LJIIL(PrivacyPolicyDialogNew dialog, Bundle bundle) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LJIILLIIL(new ALambdaS545S0200000_20(dialog, bundle, 37));
    }

    public final synchronized void LJIILJJIL(boolean z, PrivacyPolicyDialogNew dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LJIIZILJ(new ALambdaS120S0110000_6(z, dialog, 1));
        LJIILLIIL(new ALambdaS133S0110000_20(dialog, z, 7));
    }

    public final synchronized PrivacyPolicyDialogNew LJIL(Activity context, InterfaceC833600WgF interfaceC833600WgF) {
        PrivacyPolicyDialogNew privacyPolicyDialogNew;
        Intrinsics.checkNotNullParameter(context, "context");
        privacyPolicyDialogNew = (PrivacyPolicyDialogNew) LJIJ(new ALambdaS545S0200000_20(context, interfaceC833600WgF, 38));
        if (privacyPolicyDialogNew == null) {
            privacyPolicyDialogNew = null;
        }
        return privacyPolicyDialogNew;
    }

    public final synchronized void LIZJ(Dialog dialog, int i) {
        LJIIZILJ(AFLambdaS318S0000000_20.get$arr$(202));
        LJIILLIIL(new ALambdaS164S0101000_20(dialog, i, 0));
        LJIIZILJ(AFLambdaS318S0000000_20.get$arr$(203));
    }
}
