package com.ss.android.ugc.aweme.lancet;

import X.C1220930hlg;
import android.app.Application;
import com.ss.android.ugc.aweme.interfaces.IDexImageManager;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class MiraClassLoaderLancet {
    public static volatile IDexImageManager sDexImageManager;
    public static volatile boolean sInitialized;

    public static void ensureDexImageManager() {
        if (sInitialized) {
            return;
        }
        synchronized (MiraClassLoaderLancet.class) {
            if (sInitialized) {
                return;
            }
            sInitialized = true;
            if (sDexImageManager == null) {
                sDexImageManager = PerfServiceImpl.LIZ().getDexImageManager();
            }
        }
    }

    public static void replaceApplicationRes(Application application) {
        Origin.callVoid();
        C1220930hlg.LJFF = true;
    }

    public Class<?> findClass(String str) {
        Class<?> cls = (Class) Origin.call();
        if (sDexImageManager == null) {
            ensureDexImageManager();
        } else if (str != null) {
            sDexImageManager.record(str);
            return cls;
        }
        return cls;
    }
}
