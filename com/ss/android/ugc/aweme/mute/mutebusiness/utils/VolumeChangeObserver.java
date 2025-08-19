package com.ss.android.ugc.aweme.mute.mutebusiness.utils;

import X.C0H3B;
import X.C0H3C;
import X.C0H3F;
import android.content.Context;
import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.mute.mutebusiness.experiment.VolumeReceiverExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class VolumeChangeObserver {
    public final Context LIZ;
    public C0H3C LIZIZ;
    public C0H3B LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 124));
    public boolean LJ;

    public final void LIZLLL() {
        LIZ(new ALambdaS841S0100000_10(this, 126));
    }

    public final int LIZIZ() {
        try {
            AudioManager audioManager = (AudioManager) this.LIZLLL.getValue();
            if (audioManager != null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3);
            }
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mut.mut1.ut.vol1", "gcumuvo", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("mute_open_douyin", "get current music volume fail, exception msg: " + e);
            return -1;
        }
    }

    public VolumeChangeObserver(Context context) {
        this.LIZ = context;
    }

    public final void LIZJ(C0H3F volumeChangeListener) {
        Intrinsics.checkNotNullParameter(volumeChangeListener, "volumeChangeListener");
        this.LIZIZ = volumeChangeListener;
        LIZ(new ALambdaS841S0100000_10(this, 125));
    }

    public static void LIZ(final Function0 function0) {
        System.currentTimeMillis();
        if (((Boolean) VolumeReceiverExp.LIZ.getValue()).booleanValue()) {
            LegoExecutor.INSTANCE.getUIResource().post(new Runnable() { // from class: X.0H3D
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            function0.invoke();
        }
    }
}
