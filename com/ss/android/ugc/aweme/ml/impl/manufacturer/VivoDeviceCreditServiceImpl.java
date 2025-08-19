package com.ss.android.ugc.aweme.ml.impl.manufacturer;

import X.ServiceConnectionC2267621DiX;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.impl.manufacturer.VivoDeviceCreditServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.vivo.vms.services.IDeviceCreditService;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class VivoDeviceCreditServiceImpl {
    public static final Lazy<VivoDeviceCreditServiceImpl> LJI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS347S0000000_49.get$arr$(150));
    public IDeviceCreditService LIZJ;
    public boolean LIZLLL;
    public final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "vivo_device_credit_switch", 31744, false);
    public final Context LIZIZ = AppContextManager.INSTANCE.getApplicationContext();
    public int LJ = -2;
    public final ServiceConnectionC2267621DiX LJFF = new ServiceConnection() { // from class: X.1DiX
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.a.LIZJ = null;
        }

        public final void LIZ(ComponentName name, IBinder service) {
            int credit;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
            this.a.LIZJ = IDeviceCreditService.Stub.asInterface(service);
            VivoDeviceCreditServiceImpl vivoDeviceCreditServiceImpl = this.a;
            try {
                IDeviceCreditService iDeviceCreditService = vivoDeviceCreditServiceImpl.LIZJ;
                if (iDeviceCreditService != null) {
                    credit = iDeviceCreditService.getCredit();
                } else {
                    credit = vivoDeviceCreditServiceImpl.LJ;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.man2.VivoDeviceCreditServiceImpl$serviceConnection$1", "com_ss_android_ugc_aweme_ml_impl_manufacturer_VivoDeviceCreditServiceImpl$serviceConnection$1_fork_by_transmit_onServiceConnected", "java/lang/Throwable", ProfileManager.VERSION);
                credit = -1;
            }
            vivoDeviceCreditServiceImpl.LJ = credit;
            VivoDeviceCreditServiceImpl vivoDeviceCreditServiceImpl2 = this.a;
            if (vivoDeviceCreditServiceImpl2.LIZ && VivoDeviceCreditServiceImpl.LIZ() && vivoDeviceCreditServiceImpl2.LIZLLL) {
                try {
                    vivoDeviceCreditServiceImpl2.LIZIZ.unbindService(vivoDeviceCreditServiceImpl2.LJFF);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ml.im.man2.viv2", "unbser", "java/lang/Throwable", ProfileManager.VERSION);
                }
                vivoDeviceCreditServiceImpl2.LIZJ = null;
                vivoDeviceCreditServiceImpl2.LIZLLL = false;
            }
        }
    };

    public static boolean LIZ() {
        try {
            String str = Build.MANUFACTURER;
            if (str == null) {
                return false;
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = str.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "VIVO", false, 2, (Object) null)) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.man2.viv2", "gsup1", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
