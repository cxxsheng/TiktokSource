package com.ss.ttm.player;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public class AJMediaCodecFrame implements Cloneable {
    public ByteBuffer data;
    public int flags;
    public int index;
    public long pts = -269488145;
    public int size;

    public final Object clone() {
        try {
            return (AJMediaCodecFrame) super.clone();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.AJMediaCodecFrame", "clo1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
