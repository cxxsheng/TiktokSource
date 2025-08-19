package com.ss.android.ugc.aweme.live.livehostimpl;

import X.AbstractC276350Ala;
import X.C11KJ;
import X.C1690690tzM;
import X.C1756940viD;
import X.C19576411bj;
import X.C20135213jf;
import X.C20135513ji;
import X.C20152713mU;
import X.C459390Ht8;
import X.C662702bW;
import X.C685602fD;
import X.C924110a2w;
import X.InterfaceC20135413jh;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm6.cpu.ApmCpuManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.NativeAllocatorOptimizer;
import com.ss.android.ugc.aweme.experiment.CommitOptSceneAB;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.power.degrade.DegradeManager;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes36.dex */
public class LiveHostPerformanceHelper extends AbstractC276350Ala {
    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public Map<String, String> getHostSettings() {
        return C11KJ.LIZ().LIZ;
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void onEnterPlay() {
        C11KJ.LIZ().getClass();
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void onLiveCommonPerformanceDataUpdate() {
        C11KJ.LIZ().getClass();
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void onLiveFpsPerformanceDataUpdate() {
        C11KJ.LIZ().getClass();
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void closeAnimDelay() {
        TransmitHandler transmitHandler = C1756940viD.LIZ;
        C685602fD c685602fD = CommitOptSceneAB.LIZ;
        C1756940viD.LIZ.post(C1756940viD.LIZIZ);
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void openAnimDelay() {
        TransmitHandler transmitHandler = C1756940viD.LIZ;
        CommitOptSceneAB.LIZJ = true;
        QmiHandler.removeCallbacks2(C1756940viD.LIZ, C1756940viD.LIZIZ);
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void onEnterFullScreenClean() {
        C11KJ.LIZ().getClass();
        C20152713mU c20152713mULJI = C20152713mU.LJI();
        c20152713mULJI.f4113m.add("live_full");
        c20152713mULJI.LJIIL(C20152713mU.u);
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void onLeaveFullScreenClean() {
        C11KJ.LIZ().getClass();
        C20152713mU c20152713mULJI = C20152713mU.LJI();
        c20152713mULJI.f4113m.remove("live_full");
        c20152713mULJI.LJIIL(C20152713mU.u);
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void releaseVideoPlayer() throws JSONException {
        C11KJ.LIZ().getClass();
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).release();
        C11KJ.LIZIZ();
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void onExitPlay() {
        C11KJ c11kjLIZ = C11KJ.LIZ();
        c11kjLIZ.getClass();
        C11KJ.LIZJ(true, true);
        InterfaceC20135413jh interfaceC20135413jh = C20135213jf.LIZ().a;
        if (interfaceC20135413jh != null) {
            C20135513ji c20135513ji = (C20135513ji) interfaceC20135413jh;
            if (C19576411bj.LIZ != 0) {
                c20135513ji.LIZ(true);
            }
        }
        if (c11kjLIZ.LJ) {
            Lego.INSTANCE.toggleExecutionLevel(PageExecutionType.ACTIVITY_PAGE_CHANGE, 1);
        }
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void onLeaveRoom() {
        C11KJ c11kjLIZ = C11KJ.LIZ();
        c11kjLIZ.getClass();
        ApmCpuManager.getInstance().stopWatsonCpuMonitor();
        C20152713mU.LJI().LJIIJ(false);
        if (c11kjLIZ.LIZIZ) {
            PowerSavingMode.LIZ().LIZLLL();
        }
        if (c11kjLIZ.LIZLLL) {
            DegradeManager.LIZLLL().LIZIZ(0, 1, false);
        }
        if (c11kjLIZ.LIZJ) {
            DegradeManager.LIZLLL().LIZIZ(1, 1, false);
        }
        Lego.INSTANCE.toggleExecutionLevel(PageExecutionType.ACTIVITY_PAGE_CHANGE, 0);
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void closePeriodAnimDelay(long j) {
        TransmitHandler transmitHandler = C1756940viD.LIZ;
        C685602fD c685602fD = CommitOptSceneAB.LIZ;
        C1756940viD.LIZ.postDelayed(C1756940viD.LIZIZ, j);
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void onLiveDegrade(int i) {
        C11KJ c11kjLIZ = C11KJ.LIZ();
        if (i > 0) {
            c11kjLIZ.getClass();
            C11KJ.LIZJ(true, false);
        } else if (i == 0) {
            c11kjLIZ.getClass();
            C11KJ.LIZJ(false, false);
        } else {
            c11kjLIZ.getClass();
        }
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void onEnterRoom(Map<String, Object> map) throws NumberFormatException {
        C11KJ c11kjLIZ = C11KJ.LIZ();
        c11kjLIZ.getClass();
        try {
            if (TextUtils.isEmpty(c11kjLIZ.LJFF)) {
                if (C459390Ht8.LIZ == null) {
                    synchronized (C459390Ht8.class) {
                        if (C459390Ht8.LIZ == null) {
                            C459390Ht8.LIZ = C459390Ht8.LIZJ();
                        }
                    }
                }
                String str = C459390Ht8.LIZ;
                c11kjLIZ.LJFF = str;
                if (str != null) {
                    c11kjLIZ.LIZ.put("host_abi", str);
                }
            }
            C20152713mU.LJI().LJIIJ(true);
            int i = 8000;
            if (map != null) {
                if (map.containsKey("cpu_resident_interval") && map.get("cpu_resident_interval") != null) {
                    i = Integer.parseInt(map.get("cpu_resident_interval").toString());
                }
                if (!map.containsKey("is_from_longer_video_horizontal") || !((Boolean) map.get("is_from_longer_video_horizontal")).booleanValue()) {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).release();
                    C11KJ.LIZIZ();
                }
                if (map.containsKey("pausePowerListen") && ((Boolean) map.get("pausePowerListen")).booleanValue()) {
                    PowerSavingMode.LIZ().LIZLLL();
                    c11kjLIZ.LIZIZ = true;
                }
                if (map.containsKey("stopPowerCollection") && ((Boolean) map.get("stopPowerCollection")).booleanValue()) {
                    DegradeManager.LIZLLL().LIZIZ(1, 1, true);
                    c11kjLIZ.LIZJ = true;
                }
                if (map.containsKey("degradeHostVibration") && ((Boolean) map.get("degradeHostVibration")).booleanValue()) {
                    DegradeManager.LIZLLL().LIZIZ(0, 1, true);
                    c11kjLIZ.LIZLLL = true;
                }
                if (map.containsKey("degradeHostLegoWhenDraw")) {
                    c11kjLIZ.LJ = ((Boolean) map.get("degradeHostLegoWhenDraw")).booleanValue();
                }
                C11KJ.LIZJ(true, false);
                InterfaceC20135413jh interfaceC20135413jh = C20135213jf.LIZ().a;
                if (interfaceC20135413jh != null) {
                    C20135513ji c20135513ji = (C20135513ji) interfaceC20135413jh;
                    if (C19576411bj.LIZ != 0) {
                        c20135513ji.LIZ(true);
                    }
                }
            }
            ApmCpuManager.getInstance().startWatsonCpuMonitor(i / 1000);
            Lego.INSTANCE.toggleExecutionLevel(PageExecutionType.ACTIVITY_PAGE_CHANGE, 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.PerformanceHelper", "onEnterRoom", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void doSetExtraGraphicBuffer(Context context, int i) {
        NativeAllocatorOptimizer.doSetGUIExtraGraphicBuffer(context, i);
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void dropFrameByKita(int i, Activity activity) {
        C662702bW.LIZ(i, activity, true, false);
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public Boolean onLevelChange(String label, int i) {
        Intrinsics.checkNotNullParameter(label, "label");
        return Boolean.valueOf(C924110a2w.LIZ(label).onLevelChange(i));
    }

    @Override // X.AbstractC276350Ala, com.bytedance.android.livehostapi.platform.IHostPerformanceHelper
    public void setProperty(String label, Map<String, Object> property) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(property, "property");
        C924110a2w.LIZ(label).LIZ(property);
    }
}
