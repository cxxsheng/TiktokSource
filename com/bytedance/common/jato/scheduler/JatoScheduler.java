package com.bytedance.common.jato.scheduler;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.common.jato.util.DeviceInfoUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class JatoScheduler {
    public static JatoScheduler sInstance;
    public AtomicBoolean mIsInit = new AtomicBoolean(false);

    public static synchronized JatoScheduler getInstance() {
        if (sInstance == null) {
            sInstance = new JatoScheduler();
        }
        return sInstance;
    }

    public void init(Context context) {
        init(context, 0);
    }

    public void init(Context context, int i) {
        if (this.mIsInit.compareAndSet(false, true) && SchedulerNativeHolder.ensureInited()) {
            int i2 = context.getApplicationInfo().targetSdkVersion;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ByteHookLancet_init(new ByteHook.ConfigBuilder().build());
            if (DeviceInfoUtils.isEmulator() || DeviceInfoUtils.isEmulatorTrans2Arm()) {
                i |= 1088;
            }
            SchedulerNativeHolder.nativeInit(i2, i, context);
        }
    }
}
