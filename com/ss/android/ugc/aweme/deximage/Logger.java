package com.ss.android.ugc.aweme.deximage;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.deximage.Logger;
import com.ss.android.ugc.aweme.interfaces.IDexImageConfig;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.FileWriter;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class Logger {
    public static TransmitHandler LIZIZ;
    public static PthreadHandlerThreadV2 LIZJ;
    public static final Logger LIZ = new Logger();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(169));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(170));

    public static void LIZLLL() {
        if (LIZIZ != null) {
            return;
        }
        synchronized (Logger.class) {
            if (LIZIZ != null) {
                return;
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("DexImage-Logger");
            LIZJ = pthreadHandlerThreadV2;
            Intrinsics.checkNotNull(pthreadHandlerThreadV2);
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            PthreadHandlerThreadV2 pthreadHandlerThreadV22 = LIZJ;
            Intrinsics.checkNotNull(pthreadHandlerThreadV22);
            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV22.getLooper());
            QmiHandler.setName2(transmitHandler, "Logger_ensureHandler_mHandler");
            LIZIZ = transmitHandler;
            Lazy lazy = LJ;
            if (!FileHelper.LIZ((String) lazy.getValue())) {
                FileHelper.LIZJ((String) lazy.getValue(), true);
            }
        }
    }

    public static void LIZ(String str, String str2) throws IOException {
        try {
            FileWriter fileWriter = new FileWriter((String) LJ.getValue(), true);
            fileWriter.write(str + ": " + str2 + '\n');
            fileWriter.flush();
            fileWriter.close();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dex.Logger", "apl", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final void LIZIZ(final String tag, final String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ.getClass();
        Object value = LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!((IDexImageConfig) value).debug()) {
            return;
        }
        LIZLLL();
        TransmitHandler transmitHandler = LIZIZ;
        if (transmitHandler != null) {
            transmitHandler.post(new Runnable() { // from class: X.0I7g
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    Logger logger = Logger.LIZ;
                    String str = tag;
                    String str2 = msg;
                    logger.getClass();
                    Logger.LIZ(str, str2);
                }
            });
        }
    }

    public static void LIZJ(final String tag, final String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object value = LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!((IDexImageConfig) value).debug()) {
            return;
        }
        LIZLLL();
        TransmitHandler transmitHandler = LIZIZ;
        if (transmitHandler != null) {
            transmitHandler.post(new Runnable() { // from class: X.0I7h
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    Logger logger = Logger.LIZ;
                    String str = tag;
                    String str2 = msg;
                    logger.getClass();
                    Logger.LIZ(str, str2);
                }
            });
        }
    }
}
