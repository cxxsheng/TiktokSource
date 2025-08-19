package com.bytedance.bdturing.livedetect.pty;

import X.AbstractC825440WJn;
import X.C0WBQ;
import X.C0WK6;
import X.C0WL7;
import X.C0WLC;
import X.C0WLD;
import X.C0WMX;
import X.C0WMY;
import X.C825670WKk;
import X.C825680WKl;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.livedetect.LiveDetectService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYDIDCallback;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PTYSetupCallback;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PTYUIDCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYCvMat;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYErrorCode;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYSetupInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.pitaya.api.mutilinstance.PreHostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.PreHostSetupWatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class TuringPTYManager {
    public static volatile TuringPTYManager LJII;
    public int LIZ;
    public IPitayaCore LIZIZ;
    public PTYTaskResultCallback LIZJ;
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final AtomicBoolean LJFF = new AtomicBoolean(false);
    public final AtomicBoolean LJI = new AtomicBoolean(false);

    public final boolean LJ() {
        IPitayaCore iPitayaCore = this.LIZIZ;
        if (iPitayaCore != null && iPitayaCore.isReady()) {
            return true;
        }
        return false;
    }

    public static TuringPTYManager LIZIZ() {
        if (LJII == null) {
            synchronized (TuringPTYManager.class) {
                if (LJII == null) {
                    LJII = new TuringPTYManager();
                }
            }
        }
        return LJII;
    }

    public final boolean LJFF() {
        if (LJ() && this.LJI.get()) {
            return true;
        }
        return false;
    }

    public final void LJI() {
        if (this.LJFF.get()) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (LJFF() && !this.LIZLLL.get()) {
            this.LJFF.set(true);
            ThreadMethodProxy.start(new TransmitThread() { // from class: com.bytedance.bdturing.livedetect.pty.TuringPTYManager.9
                public CallbackRunnable _d_p;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        LIZLLL();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }

                public final void LIZLLL() {
                    try {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(480, 640, Bitmap.Config.ARGB_4444);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.eraseColor(ViewCompat.MEASURED_STATE_MASK);
                        ArrayList<Float> arrayList = new ArrayList<>();
                        arrayList.add(Float.valueOf(0.2f));
                        arrayList.add(Float.valueOf(0.3f));
                        arrayList.add(Float.valueOf(0.8f));
                        arrayList.add(Float.valueOf(0.8f));
                        TuringPTYManager.this.LIZJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, arrayList, new PTYTaskResultCallback() { // from class: com.bytedance.bdturing.livedetect.pty.TuringPTYManager.9.1
                            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) throws JSONException {
                                String string;
                                int i;
                                if (pTYError != null) {
                                    string = pTYError.toString();
                                } else {
                                    string = "";
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("===>preheatIn success=");
                                sb.append(z);
                                sb.append(Constants.COLON_SEPARATOR);
                                sb.append(string);
                                sb.append(":timeUse=");
                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                StringBuilderCache.release(sb);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("preheat onResult errorMsg=");
                                sb2.append(string);
                                String strRelease = StringBuilderCache.release(sb2);
                                AbstractC825440WJn request = LiveDetectService.getInstance().getRequest();
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("key", "live_preheat_result");
                                    if (z) {
                                        i = 0;
                                    } else {
                                        i = 1;
                                    }
                                    jSONObject.put("result", i);
                                    jSONObject.put("custom", strRelease);
                                    EventReport.onEvent("turing_verify_sdk", jSONObject, request);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "preheatResult", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                                if (z) {
                                    TuringPTYManager.this.LIZLLL.set(true);
                                }
                                TuringPTYManager.this.LJFF.set(false);
                            }
                        });
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("===>preheatIn end::timeUse=");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        StringBuilderCache.release(sb);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.pty.TuringPTYManager$9", "com_bytedance_bdturing_livedetect_pty_TuringPTYManager$9_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        TuringPTYManager.this.LJFF.set(false);
                    }
                }
            });
        }
    }

    public final void LJII(final String str, final C0WMX c0wmx) {
        final String str2;
        if (this.LIZIZ != null) {
            BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
            if (bdTuringConfig != null && bdTuringConfig.getRegionType() == BdTuringConfig.RegionType.REGION_BOE) {
                str2 = "live_detect_test";
            } else {
                str2 = "live_detect";
            }
            this.LIZIZ.queryPackage(str2, new PTYPackageCallback() { // from class: com.bytedance.bdturing.livedetect.pty.TuringPTYManager.3
                @Override // com.bytedance.pitaya.api.PTYPackageCallback
                public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) throws JSONException {
                    String string;
                    TuringPTYManager.this.LJI.set(z);
                    C0WMY c0wmy = c0wmx;
                    if (c0wmy != null) {
                        C0WMX c0wmx2 = (C0WMX) c0wmy;
                        if (!z) {
                            c0wmx2.LJ.LIZ((C0WK6) c0wmx2.LIZ, c0wmx2.LIZIZ, c0wmx2.LIZJ, c0wmx2.LIZLLL);
                        } else {
                            ((C825680WKl) c0wmx2.LIZJ).LIZ();
                            return;
                        }
                    } else if (z) {
                        return;
                    }
                    if (!C825670WKk.class.getName().equals(str)) {
                        if (pTYError != null) {
                            string = pTYError.toString();
                        } else {
                            string = "";
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pkg not ready:");
                        sb.append(string);
                        EventReport.LJIILL(30004, null, StringBuilderCache.release(sb));
                    }
                    if (pTYError != null && PTYErrorCode.PACKAGE_NOT_READY.getCode() == pTYError.getCode()) {
                        final TuringPTYManager turingPTYManager = TuringPTYManager.this;
                        String str3 = str2;
                        turingPTYManager.getClass();
                        try {
                            IPitayaCore iPitayaCore = turingPTYManager.LIZIZ;
                            if (iPitayaCore != null) {
                                iPitayaCore.downloadPackage(str3, new PTYPackageCallback() { // from class: com.bytedance.bdturing.livedetect.pty.TuringPTYManager.4
                                    @Override // com.bytedance.pitaya.api.PTYPackageCallback
                                    public void onResult(boolean z2, PTYError pTYError2, PTYPackageInfo pTYPackageInfo2) throws JSONException {
                                        String string2;
                                        TuringPTYManager.this.LJI.set(z2);
                                        String string3 = "";
                                        if (pTYError2 == null) {
                                            string2 = "";
                                        } else {
                                            string2 = pTYError2.toString();
                                        }
                                        if (pTYPackageInfo2 != null) {
                                            string3 = pTYPackageInfo2.toString();
                                        }
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("pkg download success:");
                                        sb2.append(z2);
                                        sb2.append(":errorMsg=");
                                        sb2.append(string2);
                                        sb2.append(":pkgInfo=");
                                        sb2.append(string3);
                                        EventReport.LJIILL(30005, null, StringBuilderCache.release(sb2));
                                    }
                                });
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.pty.TuringPTYManager", "downLoadPkg", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            });
            return;
        }
        if (c0wmx == null) {
            return;
        }
        c0wmx.LJ.LIZ((C0WK6) c0wmx.LIZ, c0wmx.LIZIZ, c0wmx.LIZJ, c0wmx.LIZLLL);
    }

    public final void LIZ(Context context, final C0WLD c0wld, final String str) throws JSONException {
        try {
            if (LJ()) {
                return;
            }
            final BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
            if (bdTuringConfig == null) {
                if (c0wld != null) {
                    ((C0WLC) c0wld).LIZ(false);
                    return;
                }
                return;
            }
            PTYSetupInfo.Builder builder = new PTYSetupInfo.Builder();
            builder.aid("3216");
            builder.channel(bdTuringConfig.getChannel());
            builder.uidCallback(new PTYUIDCallback() { // from class: com.bytedance.bdturing.livedetect.pty.TuringPTYManager.6
                @Override // com.bytedance.pitaya.api.PTYUIDCallback
                public String getUid() {
                    return "";
                }
            });
            builder.appVersion(bdTuringConfig.getAppVersion());
            builder.didCallback(new PTYDIDCallback() { // from class: com.bytedance.bdturing.livedetect.pty.TuringPTYManager.5
                @Override // com.bytedance.pitaya.api.PTYDIDCallback
                public String getDid() {
                    return bdTuringConfig.getDeviceId();
                }
            });
            builder.LJIIIIZZ = true;
            builder.LJII = 2;
            IPitayaCore core = PitayaCoreFactory.getCore("3216");
            this.LIZIZ = core;
            core.setup(context, builder.build(), new PTYSetupCallback() { // from class: com.bytedance.bdturing.livedetect.pty.TuringPTYManager.7
                @Override // com.bytedance.pitaya.api.PTYSetupCallback
                public void onResult(boolean z, PTYError pTYError) throws JSONException {
                    String string;
                    if (!z) {
                        TuringPTYManager.this.LIZ = 4;
                        if (pTYError != null) {
                            string = pTYError.toString();
                        } else {
                            string = "";
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pty setup failed:");
                        sb.append(string);
                        EventReport.LJIILL(30001, null, StringBuilderCache.release(sb));
                    }
                    TuringPTYManager turingPTYManager = TuringPTYManager.this;
                    turingPTYManager.LIZ = 5;
                    turingPTYManager.LJII(str, null);
                    C0WLD c0wld2 = c0wld;
                    if (c0wld2 != null) {
                        ((C0WLC) c0wld2).LIZ(z);
                    }
                }
            });
            this.LIZ = 3;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.pty.TuringPTYManager", "doPTYInit", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (c0wld != null) {
                ((C0WLC) c0wld).LIZ(false);
            }
        }
    }

    public final void LIZLLL(final Context context, final C0WLC c0wlc, final String str) {
        try {
            if (LJFF()) {
                this.LIZ = 6;
                if (c0wlc != null) {
                    c0wlc.LIZ(true);
                    return;
                }
                return;
            }
            if (!LJ()) {
                HostSetupWatcher hostSetupWatcher = HostSetupWatcher.INSTANCE;
                if (!hostSetupWatcher.isHostSetup()) {
                    PreHostSetupWatcher preHostSetupWatcher = PreHostSetupWatcher.INSTANCE;
                    if (!preHostSetupWatcher.isPreHostSetup()) {
                        hostSetupWatcher.registerHostSetupListener(new HostSetupListener() { // from class: com.bytedance.bdturing.livedetect.pty.TuringPTYManager.1
                            @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
                            public void onHostSetup(boolean z) throws JSONException {
                                C0WL7.LIZIZ = true;
                                if (z) {
                                    TuringPTYManager.this.LIZ(context, c0wlc, str);
                                    return;
                                }
                                EventReport.LJIIJJI(str, false);
                                C0WLD c0wld = c0wlc;
                                if (c0wld == null) {
                                    return;
                                }
                                ((C0WLC) c0wld).LIZ(false);
                            }
                        });
                        preHostSetupWatcher.registerListener(new PreHostSetupListener() { // from class: com.bytedance.bdturing.livedetect.pty.TuringPTYManager.2
                            @Override // com.bytedance.pitaya.api.mutilinstance.PreHostSetupListener
                            public void onPreHostSetup(boolean z) throws JSONException {
                                C0WL7.LIZIZ = true;
                                if (z) {
                                    TuringPTYManager.this.LIZ(context, c0wlc, str);
                                    return;
                                }
                                EventReport.LJIIJJI(str, false);
                                C0WLD c0wld = c0wlc;
                                if (c0wld == null) {
                                    return;
                                }
                                ((C0WLC) c0wld).LIZ(false);
                            }
                        });
                        this.LIZ = 1;
                        return;
                    }
                }
                LIZ(context, c0wlc, str);
                C0WL7.LIZIZ = true;
                return;
            }
            this.LIZ = 2;
            LJII(str, null);
            if (c0wlc != null) {
                c0wlc.LIZ(false);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdt.liv283.pty.TuringPTYManager", "initPTY", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            if (c0wlc != null) {
                c0wlc.LIZ(false);
            }
        }
    }

    public final void LIZJ(Bitmap bitmap, ArrayList<Float> arrayList, PTYTaskResultCallback pTYTaskResultCallback) throws JSONException {
        String str;
        if (this.LJ.get()) {
            pTYTaskResultCallback.onResult(false, null, null, null);
            return;
        }
        this.LIZJ = pTYTaskResultCallback;
        if (!LJFF()) {
            PTYTaskResultCallback pTYTaskResultCallback2 = this.LIZJ;
            if (pTYTaskResultCallback2 != null) {
                pTYTaskResultCallback2.onResult(false, null, null, null);
                return;
            }
            return;
        }
        PTYCvMat pTYCvMat = new PTYCvMat();
        pTYCvMat.setBitmap(bitmap);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("image", pTYCvMat);
            JSONArray jSONArray = new JSONArray();
            if (arrayList != null && arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    jSONArray.put(arrayList.get(i));
                }
            }
            jSONObject.put("roi", jSONArray);
            jSONObject.put("cfg", new HashMap());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.pty.TuringPTYManager", "imgIdentify", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        PTYTaskData pTYTaskData = new PTYTaskData(jSONObject);
        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
        if (bdTuringConfig != null && bdTuringConfig.getRegionType() == BdTuringConfig.RegionType.REGION_BOE) {
            str = "live_detect_test";
        } else {
            str = "live_detect";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===>PTY param:");
        sb.append(jSONObject);
        sb.append(":bizName=");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.LJ.set(true);
        try {
            this.LIZIZ.runTask(str, pTYTaskData, new PTYTaskConfig(), new PTYTaskResultCallback() { // from class: com.bytedance.bdturing.livedetect.pty.TuringPTYManager.8
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo) {
                    TuringPTYManager.this.LJ.set(false);
                    if (z) {
                        TuringPTYManager.this.LIZLLL.set(true);
                    }
                    PTYTaskResultCallback pTYTaskResultCallback3 = TuringPTYManager.this.LIZJ;
                    if (pTYTaskResultCallback3 != null) {
                        pTYTaskResultCallback3.onResult(z, pTYError, pTYTaskData2, pTYPackageInfo);
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdt.liv283.pty.TuringPTYManager", "imgIdentify", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            this.LJ.set(false);
            PTYTaskResultCallback pTYTaskResultCallback3 = this.LIZJ;
            if (pTYTaskResultCallback3 != null) {
                pTYTaskResultCallback3.onResult(false, null, null, null);
            }
        }
    }
}
