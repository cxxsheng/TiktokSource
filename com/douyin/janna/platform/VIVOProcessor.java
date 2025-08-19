package com.douyin.janna.platform;

import X.AbstractC20163113oA;
import X.C1282260jMb;
import X.C1290030jZ8;
import X.C20037413Ll;
import X.C20163213oB;
import X.C20163713oG;
import X.C20165513oY;
import X.C20165713oa;
import X.C468450IIm;
import X.C624302Ow;
import X.InterfaceC20165613oZ;
import X.InterfaceC20165913oc;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Looper;
import android.os.PowerManager;
import android.util.Log;
import android.view.Choreographer;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.douyin.janna.api.CapabilityType;
import com.douyin.janna.platform.VIVOProcessor;
import com.douyin.janna.utils.RomUtils;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public final class VIVOProcessor extends AbstractC20163113oA {
    public Method LJIJ;
    public final List<String> LJIJI;
    public final List<String> LJIJJ;
    public final Map<Integer, String> LJIJJLI;
    public final Map<String, Integer> LJIL;
    public final C20163213oB LJJ;
    public final C20163713oG LJJI;

    @Override // X.AbstractC20163113oA
    public final void LJIIJJI() {
    }

    @Override // X.AbstractC20163113oA
    public final int LIZLLL() {
        return this.LJ;
    }

    @Override // X.AbstractC20163113oA
    public final float LIZJ() {
        int iLLJJIII;
        C20165513oY c20165513oYLIZ = C20165513oY.LIZ();
        if (c20165513oYLIZ.LIZIZ) {
            iLLJJIII = -2740;
        } else {
            iLLJJIII = c20165513oYLIZ.LIZ.LLJJIII();
        }
        this.LIZLLL = iLLJJIII / 10.0f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current temp:");
        sb.append(this.LIZLLL);
        C1282260jMb.LIZ("VIVOProcessor", StringBuilderCache.release(sb));
        return this.LIZLLL;
    }

    public final void LJIJJLI() {
        try {
            Class cls = Integer.TYPE;
            this.LJIJ = C624302Ow.LIZ(Choreographer.class, cls, Surface.class, String.class, cls);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getVivoFrameRateMethod, method=");
            sb.append(this.LJIJ);
            C1282260jMb.LIZ("VIVOProcessor", StringBuilderCache.release(sb));
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getVivoFrameRateMethod exception:");
            sb2.append(Log.getStackTraceString(e));
            C1282260jMb.LIZIZ("VIVOProcessor", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.AbstractC20163113oA
    public final void LJIIIIZZ() {
        String str;
        boolean zLLJJI;
        ((HashSet) this.LJII).add(CapabilityType.SET_REFRESH_RATE);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "VIVOProcessor_initCapability");
            transmitHandler.post(new Runnable() { // from class: X.13oJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIJJLI();
                    VIVOProcessor vIVOProcessor = this.a;
                    if (vIVOProcessor.LJIJ != null) {
                        ((HashSet) vIVOProcessor.LJII).add(CapabilityType.SET_FPS);
                        ((HashSet) this.a.LJII).add(CapabilityType.CANCEL_FPS);
                    }
                }
            });
        } else {
            LJIJJLI();
            if (this.LJIJ != null) {
                ((HashSet) this.LJII).add(CapabilityType.SET_FPS);
                ((HashSet) this.LJII).add(CapabilityType.CANCEL_FPS);
            }
        }
        if (this.LIZ.getPackageName().contains("aweme")) {
            str = "01a47bdb69ebc382f39cfcc8040b0389e38539041d635bc48f72ef68f657db73";
        } else {
            str = "";
        }
        C20165513oY c20165513oYLIZ = C20165513oY.LIZ();
        if (c20165513oYLIZ.LIZIZ) {
            if (c20165513oYLIZ.LIZ == null) {
                c20165513oYLIZ.LIZ = C20165713oa.LLJJ();
            }
            C20165713oa c20165713oa = c20165513oYLIZ.LIZ;
            if (c20165713oa == null) {
                zLLJJI = false;
            } else {
                zLLJJI = c20165713oa.LLJJI(str);
                c20165513oYLIZ.LIZIZ = !zLLJJI;
            }
        } else {
            zLLJJI = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register vivo libra:");
        sb.append(zLLJJI);
        C1282260jMb.LIZ("VIVOProcessor", StringBuilderCache.release(sb));
        if (zLLJJI) {
            C20165513oY c20165513oYLIZ2 = C20165513oY.LIZ();
            if (!c20165513oYLIZ2.LIZIZ && ((HashMap) c20165513oYLIZ2.LIZ.e).containsKey("getShellTemp")) {
                ((HashSet) this.LJII).add(CapabilityType.GET_PHONE_TEMP);
                C1282260jMb.LIZ("VIVOProcessor", "support fun getShellTemp");
            }
            C20165513oY c20165513oYLIZ3 = C20165513oY.LIZ();
            if (!c20165513oYLIZ3.LIZIZ && ((HashMap) c20165513oYLIZ3.LIZ.d).containsKey("TRL")) {
                ((HashSet) this.LJII).add(CapabilityType.RECEIVE_THERMAL_STATUS_INFO);
                C1282260jMb.LIZ("VIVOProcessor", "support event thermal risk");
            }
            C20165513oY c20165513oYLIZ4 = C20165513oY.LIZ();
            if (!c20165513oYLIZ4.LIZIZ && ((HashMap) c20165513oYLIZ4.LIZ.d).containsKey("TA")) {
                ((HashSet) this.LJII).add(CapabilityType.RECEIVE_POWER_INFO);
                C1282260jMb.LIZ("VIVOProcessor", "support event power abnormal");
            }
        }
        this.LIZJ = true;
        LJIIJ(new C20037413Ll(0, null));
    }

    @Override // X.AbstractC20163113oA
    public final int LIZ(String str) {
        return LJIILIIL(str, 0);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.13oB] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.13oG] */
    public VIVOProcessor(Context context) {
        super(context);
        this.LJIJI = new ArrayList();
        this.LJIJJ = new ArrayList();
        this.LJIJJLI = new HashMap<Integer, String>() { // from class: com.douyin.janna.platform.VIVOProcessor.1
            {
                put(1, "ST");
                put(13, "ADP");
            }
        };
        this.LJIL = new HashMap<String, Integer>() { // from class: com.douyin.janna.platform.VIVOProcessor.2
            {
                put("ST", 1);
                put("ADP", 13);
            }
        };
        this.LJJ = new InterfaceC20165913oc() { // from class: X.13oB
            @Override // X.InterfaceC20165913oc
            public final void LIZ(int i, String str, Bundle bundle) {
                String string;
                VIVOProcessor vIVOProcessor = this.LIZ;
                vIVOProcessor.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call back event = ");
                sb.append(str);
                sb.append(", arg = ");
                sb.append(i);
                C1282260jMb.LIZ("VIVOProcessor", StringBuilderCache.release(sb));
                if (bundle != null) {
                    for (String str2 : bundle.keySet()) {
                        Object obj = bundle.get(str2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str2);
                        sb2.append(" = ");
                        if (obj != null) {
                            string = obj.toString();
                        } else {
                            string = "null";
                        }
                        sb2.append(string);
                        C1282260jMb.LIZ("VIVOProcessor", StringBuilderCache.release(sb2));
                    }
                }
                Integer num = (Integer) ((HashMap) vIVOProcessor.LJIL).get(str);
                if (num != null) {
                    if (num.intValue() == 1) {
                        int i2 = vIVOProcessor.LJ;
                        if (i <= -2740) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("error temp : ");
                            sb3.append(i * 0.1f);
                            C1282260jMb.LIZ("VIVOProcessor", StringBuilderCache.release(sb3));
                            vIVOProcessor.LJ = 0;
                        }
                        float f = i * 0.1f;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("ome thermal temperature : ");
                        sb4.append(f);
                        sb4.append(" 摄氏度");
                        C1282260jMb.LIZ("VIVOProcessor", StringBuilderCache.release(sb4));
                        vIVOProcessor.LIZLLL = f;
                        if (f > 46.0f) {
                            vIVOProcessor.LJ = 5;
                        } else if (f > 43.0f && f <= 46.0f) {
                            vIVOProcessor.LJ = 4;
                        } else if (f > 40.0f && f <= 43.0f) {
                            vIVOProcessor.LJ = 3;
                        } else if (f > 37.0f && f <= 40.0f) {
                            vIVOProcessor.LJ = 2;
                        } else if (f > 35.0f && f <= 37.0f) {
                            vIVOProcessor.LJ = 1;
                        } else {
                            vIVOProcessor.LJ = 0;
                        }
                        if (i2 != vIVOProcessor.LJ) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("on receive thermal status changed,status:");
                            sb5.append(vIVOProcessor.LJ);
                            C1282260jMb.LIZ("VIVOProcessor", StringBuilderCache.release(sb5));
                            int i3 = vIVOProcessor.LJ;
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("thermal_status", i3);
                            bundle2.putFloat("thermal_temp", vIVOProcessor.LIZJ());
                            vIVOProcessor.LJIIJ(new C20037413Ll(1, bundle2));
                            return;
                        }
                        return;
                    }
                    if (num.intValue() != 13) {
                        return;
                    }
                    C1282260jMb.LIZ("VIVOProcessor", "on receive device power");
                }
            }
        };
        this.LJJI = new InterfaceC20165913oc() { // from class: X.13oG
            @Override // X.InterfaceC20165913oc
            public final void LIZ(int i, String str, Bundle bundle) {
                VIVOProcessor vIVOProcessor = this.LIZ;
                vIVOProcessor.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call back event = ");
                sb.append(str);
                sb.append(", arg = ");
                sb.append(i);
                C1282260jMb.LIZ("VIVOProcessor", StringBuilderCache.release(sb));
                if (bundle != null) {
                    for (String str2 : bundle.keySet()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str2);
                        sb2.append(" = ");
                        sb2.append(bundle.getDouble(str2));
                        C1282260jMb.LIZ("VIVOProcessor", StringBuilderCache.release(sb2));
                    }
                }
                Integer num = (Integer) ((HashMap) vIVOProcessor.LJIL).get(str);
                if (num != null && num.intValue() == 10) {
                    C1282260jMb.LIZ("VIVOProcessor", "on receive device power");
                }
            }
        };
    }

    @Override // X.AbstractC20163113oA
    public final int LJIILIIL(String str, int i) {
        if (this.LJIJ != null) {
            return 0;
        }
        return -1;
    }

    public static void LJIL(List list, InterfaceC20165913oc interfaceC20165913oc) {
        List<String> listLLJJIJI;
        String string;
        if (list != null && !((ArrayList) list).isEmpty()) {
            C20165513oY c20165513oYLIZ = C20165513oY.LIZ();
            if (c20165513oYLIZ.LIZIZ) {
                listLLJJIJI = null;
            } else {
                listLLJJIJI = c20165513oYLIZ.LIZ.LLJJIJI(list, interfaceC20165913oc);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerEvent=");
            if (listLLJJIJI == null) {
                string = "null";
            } else {
                string = listLLJJIJI.toString();
            }
            sb.append(string);
            StringBuilderCache.release(sb);
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.13oC] */
    @Override // X.AbstractC20163113oA
    public final void LJIIL(InterfaceC20165613oZ interfaceC20165613oZ, List<Integer> list) {
        super.LJIIL(interfaceC20165613oZ, list);
        if (list.contains(11)) {
            if (this.LJIILJJIL == null) {
                this.LJIILJJIL = (PowerManager) this.LIZ.getSystemService("power");
            }
            if (this.LJIILJJIL != null && this.LJIILL == null) {
                IntentFilter intentFilter = new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED");
                this.LJIILL = new BroadcastReceiver() { // from class: X.13oC
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public final void LIZ(Intent intent) {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground()) {
                            if (intent != null) {
                                if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                    PlayerJatoHelper.onReceiverReceive();
                                }
                            } else {
                                return;
                            }
                        } else if (intent == null) {
                            return;
                        }
                        if ("android.os.action.POWER_SAVE_MODE_CHANGED".equals(intent.getAction())) {
                            AbstractC20163113oA abstractC20163113oA = this;
                            abstractC20163113oA.LJFF = abstractC20163113oA.LJIILJJIL.isPowerSaveMode() ? 1 : 0;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("oem power save mode changed:");
                            sb.append(this.LJFF);
                            C1282260jMb.LIZIZ("BaseProcessor", StringBuilderCache.release(sb));
                            AbstractC20163113oA abstractC20163113oA2 = this;
                            abstractC20163113oA2.LJIIJ(AbstractC20163113oA.LIZIZ(abstractC20163113oA2.LJFF));
                        }
                    }
                };
                this.LJFF = this.LJIILJJIL.isPowerSaveMode() ? 1 : 0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get oem power save mode:");
                sb.append(this.LJFF);
                C1282260jMb.LIZIZ("BaseProcessor", StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZ, this.LJIILL, intentFilter);
            }
            int i = this.LJFF;
            if (i == 1) {
                interfaceC20165613oZ.onEvent(AbstractC20163113oA.LIZIZ(i));
            }
        }
        boolean z = false;
        boolean z2 = false;
        for (Integer num : list) {
            Object obj = ((HashMap) this.LJIJJLI).get(num);
            if (obj != null) {
                ((ArrayList) this.LJIJI).add(obj);
                z = true;
            } else if (num.intValue() == 10) {
                ((ArrayList) this.LJIJJ).add("TA");
                z2 = true;
            }
        }
        if (z) {
            LJIL(this.LJIJI, this.LJJ);
        }
        if (z2) {
            LJIL(this.LJIJJ, this.LJJI);
        }
    }

    @Override // X.AbstractC20163113oA
    public final void LJIILL(Surface surface, float f) {
        String str;
        String str2;
        if (surface == null) {
            C1282260jMb.LIZ("VIVOProcessor", "SetVivoFrameRate use default surface");
            synchronized (this.LJIIL.a) {
                WeakReference<Activity> weakReference = this.LJIIJJI;
                if (weakReference != null && weakReference.get() != null) {
                    surface = RomUtils.LIZ(this.LJIIJJI.get());
                }
            }
        }
        if (surface != null) {
            if (surface.isValid()) {
                WeakReference<Surface> weakReference2 = this.LJIILLIIL;
                if (weakReference2 != null && weakReference2.get() != null && this.LJIILLIIL.get() == surface && f == this.LJIIZILJ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("already SetVivoFrameRate fps:");
                    sb.append(f);
                    sb.append(", surface:");
                    sb.append(surface);
                    C1282260jMb.LIZ("VIVOProcessor", StringBuilderCache.release(sb));
                    return;
                }
                if (f == 0.0f && C1290030jZ8.LIZ.LIZJ) {
                    f = C468450IIm.LIZIZ("debug.janna.default", 0);
                }
                int i = (int) f;
                Method method = this.LJIJ;
                if (method != null) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, Choreographer.getInstance(), new Object[]{Integer.valueOf(i), surface, null, 0});
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SetVivoFrameRate fps ");
                        sb2.append(i);
                        sb2.append(",surface:");
                        sb2.append(surface);
                        sb2.append(",reason:");
                        sb2.append((String) null);
                        sb2.append(",flag:");
                        sb2.append(0);
                        C1282260jMb.LIZ("VIVOProcessor", StringBuilderCache.release(sb2));
                    } catch (Exception e) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("SetVivoFrameRate  exception:");
                        sb3.append(e.getMessage());
                        C1282260jMb.LIZIZ("VIVOProcessor", StringBuilderCache.release(sb3));
                    }
                } else {
                    C1282260jMb.LIZ("VIVOProcessor", "SetVivoFrameRate fail, method null");
                }
                this.LJIILLIIL = new WeakReference<>(surface);
                this.LJIIZILJ = f;
                return;
            }
            str = ",surface invalid";
        } else {
            str = ",surface null";
        }
        WeakReference<Surface> weakReference3 = this.LJIILLIIL;
        if (weakReference3 == null || weakReference3.get() == null) {
            str2 = ",lastSurface null";
        } else if (!this.LJIILLIIL.get().isValid()) {
            str2 = ",lastSurface invalid";
            this.LJIILLIIL = null;
        } else {
            str2 = ",lastSurface valid";
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("not SetVivoFrameRate , fps:");
        sb4.append(f);
        sb4.append(str);
        sb4.append(str2);
        C1282260jMb.LIZ("VIVOProcessor", StringBuilderCache.release(sb4));
    }
}
