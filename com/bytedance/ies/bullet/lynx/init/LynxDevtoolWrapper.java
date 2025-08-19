package com.bytedance.ies.bullet.lynx.init;

import X.C1532730psa;
import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.lynx.init.LynxDevtoolProcessor;
import com.bytedance.ies.bullet.lynx.init.LynxDevtoolWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.devtoolwrapper.LynxDevtoolCardListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxDevtoolWrapper {
    public static final LynxDevtoolWrapper INSTANCE = new LynxDevtoolWrapper();
    public static final boolean LIZ;
    public static final List<LynxDevtoolProcessor> LIZIZ;
    public static final C1532730psa LIZJ;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0psa] */
    static {
        try {
            LIZ = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.ini.LynxDevtoolWrapper", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new AndroidRuntimeException("Just Warning: No Devtool Dependency found, add lynx_devtool if needs"));
        }
        LIZIZ = new ArrayList();
        LIZJ = new LynxDevtoolCardListener() { // from class: X.0psa
            @Override // com.lynx.devtoolwrapper.LynxDevtoolCardListener
            public final void open(String str) {
                Iterator<LynxDevtoolProcessor> it = LynxDevtoolWrapper.LIZIZ.iterator();
                while (it.hasNext() && !it.next().redirect(str)) {
                }
            }
        };
    }

    public final void addDevtoolProcessor(LynxDevtoolProcessor processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        ((ArrayList) LIZIZ).add(processor);
    }
}
