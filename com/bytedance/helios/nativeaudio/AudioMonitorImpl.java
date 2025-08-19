package com.bytedance.helios.nativeaudio;

import X.AbstractC1247170iS0;
import X.C1247360iSJ;
import X.C1247580iSf;
import X.C1247770iSy;
import X.C1247950iTG;
import X.C471460IUb;
import X.HandlerThreadC1247410iSO;
import X.InterfaceC1247450iSS;
import android.text.TextUtils;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.helios.api.consumer.AnchorExtra;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.helios.sdk.anchor.FloatingViewMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes21.dex */
public class AudioMonitorImpl implements InterfaceC1247450iSS {
    public static final /* synthetic */ int LIZIZ = 0;
    public final List<PrivacyEventLegacy> LIZ = new CopyOnWriteArrayList();

    public static String LIZLLL(int i) {
        return i != 0 ? i != 1 ? "Unknown" : "AAudio" : "OpenSLES";
    }

    public static native void startMonitor(AudioMonitorCallback audioMonitorCallback, boolean z, int i);

    @Override // X.InterfaceC1247450iSS
    public final List<PrivacyEventLegacy> LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1247450iSS
    public final void LIZ() {
        ((CopyOnWriteArrayList) this.LIZ).clear();
    }

    static {
        ByteHook.init();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("nativeaudio");
    }

    public final void LIZJ() {
        C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", "startMonitor: ");
        startMonitor(new Callback(), true, 32);
        synchronized (C1247360iSJ.LIZJ) {
            RenamedArrayMap<String, InterfaceC1247450iSS> renamedArrayMap = new RenamedArrayMap<>(C1247360iSJ.LIZ);
            renamedArrayMap.put("nar", this);
            C1247360iSJ.LIZ = renamedArrayMap;
        }
    }

    public class Callback implements AudioMonitorCallback {
        public Callback() {
        }

        public void onClosed(long j, int i, String str) {
            PrivacyEventLegacy privacyEventLegacy;
            Iterator it = ((CopyOnWriteArrayList) AudioMonitorImpl.this.LIZ).iterator();
            while (true) {
                if (it.hasNext()) {
                    privacyEventLegacy = (PrivacyEventLegacy) it.next();
                    if (privacyEventLegacy.f7557Y == j && TextUtils.equals(privacyEventLegacy.M, AudioMonitorImpl.LIZLLL(i))) {
                        break;
                    }
                } else {
                    privacyEventLegacy = null;
                    break;
                }
            }
            if (privacyEventLegacy != null) {
                String str2 = privacyEventLegacy.f7555O;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("\n");
                sb.append(str);
                privacyEventLegacy.f7555O = StringBuilderCache.release(sb);
                privacyEventLegacy.L0 = 1;
                privacyEventLegacy.R = AbstractC1247170iS0.LIZLLL[(((!privacyEventLegacy.Q ? 1 : 0) ^ 1) << 1) | ((!C1247950iTG.LJIILIIL.LJ() ? 1 : 0) ^ 1)];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(AudioMonitorImpl.LIZLLL(i));
                sb2.append("Close");
                privacyEventLegacy.L = StringBuilderCache.release(sb2);
                if (i == 0) {
                    privacyEventLegacy.K = 100497;
                } else {
                    privacyEventLegacy.K = 100499;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("monitorTrigger factors=nar_close calledTime=");
                sb3.append(privacyEventLegacy.U);
                sb3.append(" runtimeObjHashcode=");
                sb3.append(j);
                sb3.append(" eventCurrentPageHashCode=");
                sb3.append(privacyEventLegacy.S);
                sb3.append(" type=");
                sb3.append(i);
                sb3.append(" msg=");
                sb3.append(str);
                C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", StringBuilderCache.release(sb3));
                C1247580iSf.LIZIZ(privacyEventLegacy);
                AudioMonitorImpl audioMonitorImpl = AudioMonitorImpl.this;
                int size = ((CopyOnWriteArrayList) audioMonitorImpl.LIZ).size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        PrivacyEventLegacy privacyEventLegacy2 = (PrivacyEventLegacy) ((CopyOnWriteArrayList) audioMonitorImpl.LIZ).get(size);
                        if (privacyEventLegacy2.f7557Y == j && TextUtils.equals(privacyEventLegacy2.M, AudioMonitorImpl.LIZLLL(i))) {
                            ((CopyOnWriteArrayList) audioMonitorImpl.LIZ).remove(size);
                        }
                    } else {
                        return;
                    }
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("monitorTrigger factors=nar_close no pair event! runtimeObjHashcode=");
                sb4.append(j);
                sb4.append(" type=");
                sb4.append(i);
                sb4.append(" msg=");
                sb4.append(str);
                C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", StringBuilderCache.release(sb4));
            }
        }

        public void onOpened(long j, int i, String str) {
            String str2;
            int i2 = AudioMonitorImpl.LIZIZ;
            boolean z = !C1247950iTG.LJIILIIL.LJ();
            List<C471460IUb> allEvents = FloatingViewMonitor.INSTANCE.getAllEvents();
            final PrivacyEventLegacy privacyEventLegacy = new PrivacyEventLegacy();
            privacyEventLegacy.f7554J = "nar";
            privacyEventLegacy.L0 = 0;
            privacyEventLegacy.f7556X = "SensitiveApiException";
            privacyEventLegacy.L1 = "NativeAudioRecord";
            privacyEventLegacy.M = AudioMonitorImpl.LIZLLL(i);
            privacyEventLegacy.L = "Open";
            privacyEventLegacy.f7557Y = j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioMonitorImpl.java:\n");
            String[] strArrSplit = str.split("\n");
            StringBuilder sb2 = new StringBuilder();
            for (String str3 : strArrSplit) {
                if (!str3.contains("libart.so")) {
                    sb2.append(str3);
                    sb2.append("\n");
                }
            }
            sb.append(sb2.toString());
            privacyEventLegacy.f7555O = StringBuilderCache.release(sb);
            privacyEventLegacy.Q = !z;
            if (z) {
                str2 = "FORE_START";
            } else {
                str2 = "BACK_START";
            }
            privacyEventLegacy.R = str2;
            privacyEventLegacy.H0 = ThreadMethodProxy.currentThread().getName();
            C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
            privacyEventLegacy.S = c1247950iTG.LIZLLL();
            privacyEventLegacy.P = c1247950iTG.LIZJ();
            int i3 = c1247950iTG.LJFF;
            if (i3 == 0) {
                i3 = c1247950iTG.LJIIJ;
            }
            privacyEventLegacy.T = i3;
            privacyEventLegacy.U = System.currentTimeMillis();
            AnchorExtra anchorExtra = new AnchorExtra(0, 0L, new HashSet(0), new HashSet(0));
            anchorExtra.getFloatingViewEvents().addAll(allEvents);
            anchorExtra.getHistoryFloatingViewEvents().addAll(allEvents);
            privacyEventLegacy.x1 = anchorExtra;
            privacyEventLegacy.b2.add("audio");
            HandlerThreadC1247410iSO.LJ().postDelayed(new Runnable(privacyEventLegacy) { // from class: X.0iSD
                public CallbackRunnable _d_p;
                public final PrivacyEventLegacy a;

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC1248690iUS abstractC1248690iUS = C1247580iSf.LIZLLL;
                    if (abstractC1248690iUS != null) {
                        List<C1249210iVI> jsbEvents = abstractC1248690iUS.getJsbEvents();
                        if (jsbEvents.size() > 0) {
                            PrivacyEventLegacy privacyEventLegacy2 = this.a;
                            privacyEventLegacy2.C1 = "jsb";
                            privacyEventLegacy2.H1 = jsbEvents;
                            return;
                        }
                        this.a.C1 = "";
                    }
                }

                {
                    this.a = privacyEventLegacy;
                }
            }, HeliosEnvImpl.get().LJIIL.LJIIJJI().LIZJ());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("monitorTrigger factors=nar_open calledTime=");
            sb3.append(privacyEventLegacy.U);
            sb3.append(" runtimeObjHashcode=");
            sb3.append(j);
            sb3.append(" eventCurrentPageHashCode=");
            sb3.append(privacyEventLegacy.S);
            sb3.append(" type=");
            sb3.append(i);
            sb3.append(" msg=");
            sb3.append(str);
            C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", StringBuilderCache.release(sb3));
            ((CopyOnWriteArrayList) AudioMonitorImpl.this.LIZ).add(privacyEventLegacy);
            if (i == 0) {
                privacyEventLegacy.K = 100496;
            } else {
                privacyEventLegacy.K = 100498;
            }
            C1247580iSf.LIZIZ(privacyEventLegacy);
        }
    }
}
