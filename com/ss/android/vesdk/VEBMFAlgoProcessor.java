package com.ss.android.vesdk;

import X.C1765120vvP;
import X.InterfaceC1102890ehI;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes19.dex */
public class VEBMFAlgoProcessor {
    public final Map<String, InterfaceC1102890ehI> callbacks = new HashMap();
    public final AtomicBoolean destroyed = new AtomicBoolean(false);
    public long handle;

    public static native long nativeCreate(Object obj, String str);

    public static native void nativeDeconstruct(long j);

    public static native void nativeDestroy(long j);

    public static native void nativeProcess(long j, String str, int i, String str2);

    public void deconstruct() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deconstruct handle=");
        sb.append(this.handle);
        C1765120vvP.LJI("VEBMFAlgoProcessor", StringBuilderCache.release(sb));
        long j = this.handle;
        if (j != 0) {
            nativeDeconstruct(j);
            this.handle = 0L;
        }
    }

    public synchronized void destroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy handle=");
        sb.append(this.handle);
        C1765120vvP.LJI("VEBMFAlgoProcessor", StringBuilderCache.release(sb));
        if (!this.destroyed.get()) {
            long j = this.handle;
            if (j != 0) {
                nativeDestroy(j);
                this.destroyed.set(true);
            }
        }
    }

    public synchronized int create(String str) {
        if (this.destroyed.get()) {
            C1765120vvP.LJI("VEBMFAlgoProcessor", "create fail cause by destroyed. Alloc new VEBMFAlgoProcessor please.");
            return -1;
        }
        if (this.handle == 0) {
            this.handle = nativeCreate(this, str);
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create handle=");
        sb.append(this.handle);
        C1765120vvP.LJI("VEBMFAlgoProcessor", StringBuilderCache.release(sb));
        return -1;
    }

    public void onInfo(float f, String str) {
        if ("VEBMFAlgoProcessor_destroy_called".equals(str)) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "VEBMFAlgoProcessor_onInfo_handler");
            transmitHandler.post(new Runnable() { // from class: X.0ehH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.deconstruct();
                }
            });
        } else if (this.callbacks.containsKey(str) && this.callbacks.get(str) != null) {
            this.callbacks.get(str).LIZ(f);
            this.callbacks.remove(str);
        }
    }

    public int process(String str, VEQualityScoreType vEQualityScoreType, InterfaceC1102890ehI interfaceC1102890ehI) {
        if (this.destroyed.get()) {
            return -1;
        }
        if (interfaceC1102890ehI != null && str != null) {
            if (!new File(str).exists()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("File not found: ");
                sb.append(str);
                C1765120vvP.LIZJ("VEBMFAlgoProcessor", StringBuilderCache.release(sb));
                return -100;
            }
            if (this.handle == 0 || TextUtils.isEmpty(str)) {
                return -1;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VEBMFAlgoProcessor_");
            sb2.append(String.valueOf(str.hashCode()));
            String strRelease = StringBuilderCache.release(sb2);
            this.callbacks.put(strRelease, interfaceC1102890ehI);
            nativeProcess(this.handle, str, vEQualityScoreType.ordinal(), strRelease);
            return 0;
        }
        C1765120vvP.LIZJ("VEBMFAlgoProcessor", "mediaFile/callback is null");
        return -1;
    }
}
