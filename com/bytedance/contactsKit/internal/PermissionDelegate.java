package com.bytedance.contactsKit.internal;

import X.C0L16;
import X.C19354610h3;
import X.C19356310hK;
import X.C19440210ur;
import X.C194855115e;
import X.CallableC19440610uv;
import X.InterfaceC19356110hI;
import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import androidx.core.app.ActivityCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;

/* loaded from: classes33.dex */
public final class PermissionDelegate {
    public static final C19440210ur LIZ = C19440210ur.LIZ;

    public static void LIZIZ(C19354610h3 c19354610h3) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentTransaction fragmentTransactionCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add;
        Function1<Function1<? super Boolean, Unit>, Unit> function1 = c19354610h3.LIZIZ;
        if (function1 != null) {
            function1.invoke(new ALambdaS922S0100000_38(c19354610h3, 8));
            return;
        }
        if (C19356310hK.LIZ()) {
            LIZ(true, c19354610h3);
            return;
        }
        Activity activity = c19354610h3.LIZJ;
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(c19354610h3, 9);
        FragmentManager fragmentManager = activity.getFragmentManager();
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ReadContactsPermissionFragment");
        }
        if ((fragmentFindFragmentByTag instanceof C0L16) && fragmentFindFragmentByTag != null) {
            return;
        }
        C0L16 c0l16 = new C0L16();
        c0l16.a = aLambdaS922S0100000_38;
        try {
            FragmentManager fragmentManager2 = activity.getFragmentManager();
            if (fragmentManager2 == null || (fragmentTransactionBeginTransaction = fragmentManager2.beginTransaction()) == null || (fragmentTransactionCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add = GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentTransactionBeginTransaction, c0l16, "ReadContactsPermissionFragment")) == null) {
                return;
            }
            fragmentTransactionCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add.commitAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.contactsKit.in.PermissionDelegate", "repeinn", "java/lang/Exception", ProfileManager.VERSION);
            C194855115e.LIZIZ(e.getStackTrace().toString());
        }
    }

    public static void LIZ(boolean z, C19354610h3 c19354610h3) {
        C19440210ur.LIZJ(z);
        CallableC19440610uv callableC19440610uv = new Callable() { // from class: X.10uv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(C19440910uy.LIZIZ.LIZIZ(false));
            }
        };
        if (z) {
            LIZ.getClass();
            C19440210ur.LJ(true);
            Task.callInBackground(callableC19440610uv);
            InterfaceC19356110hI interfaceC19356110hI = c19354610h3.LIZ;
            if (interfaceC19356110hI != null) {
                interfaceC19356110hI.onSuccess();
                return;
            }
            return;
        }
        LIZ.getClass();
        C19440210ur.LJ(false);
        Task.callInBackground(callableC19440610uv);
        InterfaceC19356110hI interfaceC19356110hI2 = c19354610h3.LIZ;
        if (interfaceC19356110hI2 == null) {
            return;
        }
        ActivityCompat.shouldShowRequestPermissionRationale(c19354610h3.LIZJ, "android.permission.READ_CONTACTS");
        interfaceC19356110hI2.onFail();
    }
}
