package com.bytedance.keva;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaPreloadHolder;
import java.lang.reflect.Field;
import me.ele.lancet.base.Origin;

/* loaded from: classes21.dex */
public class KevaPrivateImplLancet {
    public static Field kevaModeField;
    public static final Looper sMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
    public static boolean modeFieldInit = false;

    public KevaImpl obtain() {
        if (KevaPreloadHolder.fetchEnable && Looper.myLooper() == sMainLooper) {
            KevaImpl kevaImpl = (KevaImpl) Origin.call();
            int kevaMode = getKevaMode(kevaImpl);
            if (kevaMode != -1) {
                KevaPreloadHolder.tryPutPreloadMap(kevaImpl.name(), kevaMode);
            }
            return kevaImpl;
        }
        return (KevaImpl) Origin.call();
    }

    public static int getKevaMode(KevaImpl kevaImpl) {
        Field declaredField = kevaModeField;
        if (modeFieldInit && declaredField == null) {
            return -1;
        }
        if (declaredField == null) {
            try {
                declaredField = KevaImpl.class.getDeclaredField("mMode");
                declaredField.setAccessible(true);
                kevaModeField = declaredField;
                modeFieldInit = true;
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.kev.kev8", "gkemod1", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                modeFieldInit = true;
                return -1;
            }
        }
        try {
            return ((Integer) declaredField.get(kevaImpl)).intValue();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.kev.kev8", "gkemod1", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }
}
