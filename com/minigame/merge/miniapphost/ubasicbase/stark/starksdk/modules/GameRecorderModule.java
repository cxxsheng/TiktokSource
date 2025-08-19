package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C0JFO;
import X.C1267430iyg;
import X.C1799440wol;
import X.C1799490woq;
import X.C1799500wor;
import X.C1799540wov;
import X.C1799890wpU;
import X.C1803860wvt;
import X.C472370IXo;
import X.C496360JRv;
import X.InterfaceC1793710wfW;
import android.app.Activity;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.base.GRecorderSDK;
import com.bytedance.grecorder.muxer.AndroidMP4Muxer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.util.ClipUtils;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.monitor.UcMonitor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class GameRecorderModule implements IBridgeModule {
    public final C1799540wov LIZ;
    public final Activity LIZIZ;
    public final BdpAppContext LIZJ;

    public void onUnityCloseEvent() {
        C1799540wov c1799540wov = this.LIZ;
        if (c1799540wov != null) {
            c1799540wov.LIZIZ();
        }
    }

    @UNBridgeMethod(sync = true)
    public long getRecordDuration() {
        AndroidMP4Muxer androidMP4Muxer = this.LIZ.LIZIZ;
        if (androidMP4Muxer == null) {
            BdpLogger.e("JavaGameRecorder", "mMuxer is null");
            return 0L;
        }
        return androidMP4Muxer.getVideoPresentationTimeMs();
    }

    @UNBridgeMethod
    public void stopRecord() {
        BdpLogger.d("GameRecorderModule", "GameRecordModule.stopRecord");
        this.LIZ.LJIIJ();
    }

    @UNBridgeMethod(sync = true)
    public boolean getGameRecorderEnabled() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameRecordModule.getGameRecorderEnabled - enabled: ");
        sb.append(C1799540wov.LJI());
        BdpLogger.d("GameRecorderModule", StringBuilderCache.release(sb));
        return C1799540wov.LJI();
    }

    @UNBridgeMethod(sync = true)
    public boolean initGameRecorder(@UNBridgeParam UNBridgeContext uNBridgeContext) throws JSONException {
        BdpLogger.d("GameRecorderModule", "GameRecorderModule - initGameRecorder");
        boolean zLJ = this.LIZ.LJ(this.LIZIZ, this.LIZJ);
        if (zLJ) {
            BdpLogger.d("GameRecorderModule", "GameRecorderModule - initGameRecorder succeed");
            uNBridgeContext.callBackResult(new HashMap());
            return zLJ;
        }
        BdpLogger.e("GameRecorderModule", "GameRecorderModule - initGameRecorder failed");
        uNBridgeContext.callBackFailed(-1, "init failed");
        return zLJ;
    }

    public void onStarkUnitySDKInitFinishEvent(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStarkUnitySDKInitFinishEvent - config: ");
        sb.append(str);
        BdpLogger.d("GameRecorderModule", StringBuilderCache.release(sb));
        VersionsModule versionsModule = C0JFO.LJI;
        if (versionsModule != null) {
            if (versionsModule.getUnitySDKVersionMajor() < 3 || (C0JFO.LJI.getUnitySDKVersionMajor() == 3 && C0JFO.LJI.getUnitySDKVersionMinor() < 4)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("need init game recorder - current UnitySDKVersion: ");
                sb2.append(C0JFO.LJI.getUnitySDKVersionMajor());
                sb2.append(".");
                sb2.append(C0JFO.LJI.getUnitySDKVersionMinor());
                BdpLogger.d("GameRecorderModule", StringBuilderCache.release(sb2));
                this.LIZ.LJ(this.LIZIZ, this.LIZJ);
            }
        }
    }

    @UNBridgeMethod(sync = true)
    public boolean setGameRecorderEnabled(@UNBridgeParam("enabled") boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameRecordModule.setGameRecorderEnabled - enabled: ");
        sb.append(z);
        BdpLogger.d("GameRecorderModule", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setEnabled: ");
        sb2.append(z);
        BdpLogger.i("JavaGameRecorder", StringBuilderCache.release(sb2));
        C472370IXo.LIZJ(0, Boolean.valueOf(z), "gameRecorderEnabled");
        if (!z) {
            C1799540wov c1799540wov = C1799540wov.LJIL;
            if (c1799540wov.LJII) {
                c1799540wov.LJIIJ();
            }
        }
        return C1799540wov.LJI();
    }

    @UNBridgeMethod
    public void shareVideo(@UNBridgeParam("isClipped") boolean z) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameRecordModule.shareVideo - isClipped: ");
        sb.append(z);
        BdpLogger.d("GameRecorderModule", StringBuilderCache.release(sb));
        if (z) {
            C1799540wov c1799540wov = this.LIZ;
            c1799540wov.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shareClippedVideo, path: ");
            sb2.append(c1799540wov.LIZJ());
            BdpLogger.d("JavaGameRecorder", StringBuilderCache.release(sb2));
            BdpAppContext bdpAppContext = c1799540wov.LJIJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(c1799540wov.LIZLLL());
            sb3.append(File.separator);
            sb3.append("merged.mp4");
            C1799440wol.LIZ(bdpAppContext, StringBuilderCache.release(sb3), c1799540wov.LJIJI);
            return;
        }
        C1799540wov c1799540wov2 = this.LIZ;
        c1799540wov2.getClass();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("shareVideo, path: ");
        sb4.append(c1799540wov2.LIZJ());
        BdpLogger.d("JavaGameRecorder", StringBuilderCache.release(sb4));
        C1799440wol.LIZ(c1799540wov2.LJIJ, c1799540wov2.LIZJ(), c1799540wov2.LJIJI);
    }

    @UNBridgeMethod
    public void startRecord(@UNBridgeParam("isRecordAudio") boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameRecordModule.startRecord - isRecordAudio: ");
        sb.append(z);
        BdpLogger.d("GameRecorderModule", StringBuilderCache.release(sb));
        C1799540wov c1799540wov = this.LIZ;
        synchronized (c1799540wov) {
            BdpAppContext bdpAppContext = c1799540wov.LJIJ;
            if (bdpAppContext != null) {
                if (!((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniAppPermissions.SCREEN_RECORD, true)) {
                    C1799540wov.LIZ(C1799500wor.LJIILJJIL);
                    return;
                }
                if (!C1799540wov.LJI()) {
                    C1799540wov.LIZ(C1799500wor.LIZLLL);
                    return;
                }
                if (!GRecorderSDK.isSupportRecord()) {
                    C1799540wov.LIZ(C1799500wor.LJIILIIL);
                    return;
                }
                if (!c1799540wov.LJIIIZ) {
                    C1799540wov.LIZ(C1799500wor.LJ);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("startRecord - tid: ");
                Looper looperMyLooper = Looper.myLooper();
                Objects.requireNonNull(looperMyLooper);
                sb2.append(ThreadMethodProxy.getLooperThread(looperMyLooper).getId());
                sb2.append(", mIsStart: ");
                sb2.append(c1799540wov.LJII);
                BdpLogger.d("JavaGameRecorder", StringBuilderCache.release(sb2));
                synchronized (c1799540wov.LJIILLIIL) {
                    if (!c1799540wov.LJII) {
                        c1799540wov.LJII = true;
                        c1799540wov.LJIIIIZZ = false;
                        if (c1799540wov.LJIIJ != z) {
                            c1799540wov.LJIIJ = z;
                            c1799540wov.LJIIIZ();
                        }
                        if (c1799540wov.LJIIJ) {
                            c1799540wov.LIZLLL.enableUnityVoice();
                        } else {
                            c1799540wov.LIZLLL.disableUnityVoice();
                        }
                        c1799540wov.LIZLLL.startRecord();
                    }
                }
            }
        }
    }

    public GameRecorderModule(Activity activity, BdpAppContext bdpAppContext) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameRecorderModule construct, activity: ");
        sb.append(activity);
        BdpLogger.d("GameRecorderModule", StringBuilderCache.release(sb));
        this.LIZIZ = activity;
        this.LIZJ = bdpAppContext;
        this.LIZ = C1799540wov.LJIL;
    }

    @UNBridgeMethod
    public void setCustomKeyFrameInterval(@UNBridgeParam UNBridgeContext uNBridgeContext, @UNBridgeParam("interval") int i) throws JSONException {
        BdpLogger.d("GameRecorderModule", "GameRecorderModule - initGameRecorder");
        this.LIZ.getClass();
        if (i == -1) {
            GRecorderSDK.customKeyFrameIntervalUs = -1L;
        } else if (i > 0) {
            GRecorderSDK.customKeyFrameIntervalUs = i * 1000;
        }
        uNBridgeContext.callBackResult(new HashMap());
    }

    @UNBridgeMethod
    public void clipVideo(@UNBridgeParam("videoPath") final String str, @UNBridgeParam("timeRanges") JSONArray jSONArray) {
        ArrayList arrayList;
        if (jSONArray == null) {
            return;
        }
        int i = 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clipVideo - videoPath: ");
        sb.append(str);
        sb.append(", timeRanges: ");
        sb.append(jSONArray.toString());
        BdpLogger.d("GameRecorderModule", StringBuilderCache.release(sb));
        try {
            arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i2);
                int i3 = JSONObjectProtectorUtils.getInt(jSONObject, "start");
                int i4 = JSONObjectProtectorUtils.getInt(jSONObject, "end");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("i: ");
                sb2.append(i2);
                sb2.append(", startTime: ");
                sb2.append(i3);
                sb2.append(", endTime: ");
                sb2.append(i4);
                BdpLogger.d("GameRecorderModule", StringBuilderCache.release(sb2));
                arrayList.add(new C1799890wpU(i3 / 1000.0f, i4 / 1000.0f));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("timeRanges size: ");
            sb3.append(arrayList.size());
            BdpLogger.d("GameRecorderModule", StringBuilderCache.release(sb3));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.gam134", "patiran3", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            arrayList = null;
        }
        C1799540wov c1799540wov = this.LIZ;
        c1799540wov.getClass();
        if (!C1267430iyg.LIZ(str)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append(" not exists");
            BdpLogger.e("JavaGameRecorder", StringBuilderCache.release(sb4));
            C1799500wor c1799500wor = C1799500wor.LJFF;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str);
            sb5.append(" not exists");
            c1799500wor.LIZIZ = StringBuilderCache.release(sb5);
            C1799540wov.LJII(c1799500wor);
            return;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(c1799540wov.LIZLLL());
            sb6.append(File.separator);
            sb6.append("merged.mp4");
            final String strRelease = StringBuilderCache.release(sb6);
            final C1799490woq c1799490woq = new C1799490woq(c1799540wov, jCurrentTimeMillis);
            if (arrayList.size() == 0) {
                BdpLogger.e("VideoClipUtils", "timeRanges is null");
                return;
            }
            BdpLogger.i("VideoClipUtils", String.format("clip video - inputVideoPath: %s, outputVideoPath: %s, totalTimeRanges: %d", str, strRelease, Integer.valueOf(arrayList.size())));
            final ArrayList arrayList2 = new ArrayList();
            StringBuilder sb7 = new StringBuilder("timeRanges size: ");
            sb7.append(arrayList.size());
            sb7.append("\n");
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                C1799890wpU c1799890wpU = (C1799890wpU) arrayList.get(i5);
                sb7.append("i: ");
                sb7.append(i5);
                sb7.append(", before: ");
                sb7.append(c1799890wpU.LIZ);
                sb7.append(", after: ");
                sb7.append(c1799890wpU.LIZIZ);
                sb7.append("\n");
            }
            BdpLogger.d("VideoClipUtils", sb7.toString());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1799890wpU c1799890wpU2 = (C1799890wpU) it.next();
                ClipUtils.ClipParams clipParams = new ClipUtils.ClipParams();
                clipParams.startTime = Math.max(c1799890wpU2.LIZ, 0.0d);
                double dMax = Math.max(c1799890wpU2.LIZIZ, 0.0d);
                clipParams.endTime = dMax;
                if (dMax > clipParams.startTime) {
                    arrayList2.add(clipParams);
                } else {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("ignore clip, startTime: ");
                    sb8.append(clipParams.startTime);
                    sb8.append(", endTime: ");
                    sb8.append(clipParams.endTime);
                    BdpLogger.w("VideoClipUtils", StringBuilderCache.release(sb8));
                }
                i = 1;
            }
            Object[] objArr = new Object[i];
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("clipDirectly - videoPath: ");
            sb9.append(str);
            sb9.append(", outPath: ");
            sb9.append(strRelease);
            sb9.append(", clipParams: ");
            sb9.append(arrayList2.size());
            objArr[0] = StringBuilderCache.release(sb9);
            BdpLogger.i("VideoClipUtils", objArr);
            C1803860wvt c1803860wvt = new C1803860wvt(new InterfaceC1793710wfW() { // from class: X.0wop
                @Override // X.InterfaceC1793710wfW
                public final Object fun() {
                    List list = arrayList2;
                    String str2 = str;
                    String str3 = strRelease;
                    InterfaceC1793700wfV interfaceC1793700wfV = c1799490woq;
                    try {
                        C1793690wfU.LIZ(list);
                        String strClip = ClipUtils.clip(str2, str3, list);
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("clip success, outPath: ");
                        sb10.append(strClip);
                        BdpLogger.i("VideoClipUtils", StringBuilderCache.release(sb10));
                        if (interfaceC1793700wfV != null) {
                            ((C1799490woq) interfaceC1793700wfV).LIZ(strClip);
                            return null;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.mi.me.min1.ubasicbase.sta.sta2.rec1.ut.vid103", "lam107dir9", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("clip error: ");
                        sb11.append(e2.getMessage());
                        BdpLogger.e("VideoClipUtils", StringBuilderCache.release(sb11));
                        if (interfaceC1793700wfV != null) {
                            String message = e2.getMessage();
                            C1799490woq c1799490woq2 = (C1799490woq) interfaceC1793700wfV;
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append("clip failed, errMsg: ");
                            sb12.append(message);
                            BdpLogger.d("JavaGameRecorder", StringBuilderCache.release(sb12));
                            UcMonitor.LIZIZ(c1799490woq2.LIZIZ.LJIJ.getAppInfo(), "VideoClipFailed", null, null, null);
                            C1799540wov c1799540wov2 = c1799490woq2.LIZIZ;
                            C1799500wor c1799500wor2 = C1799500wor.LJII;
                            c1799500wor2.LIZIZ = message;
                            c1799540wov2.getClass();
                            C1799540wov.LJII(c1799500wor2);
                        }
                    }
                    return null;
                }
            });
            c1803860wvt.LIZ = ThreadPools.longIO();
            c1803860wvt.LIZ(null);
            return;
        }
        BdpLogger.e("JavaGameRecorder", "no time ranges");
        C1799500wor c1799500wor2 = C1799500wor.LJFF;
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(str);
        sb10.append(" not exists");
        c1799500wor2.LIZIZ = StringBuilderCache.release(sb10);
        C1799540wov.LJII(c1799500wor2);
    }

    @UNBridgeMethod
    public void setVideoResolution(@UNBridgeParam UNBridgeContext uNBridgeContext, @UNBridgeParam("width") int i, @UNBridgeParam("height") int i2) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameRecorderModule - setVideoResolution - width: ");
        sb.append(i);
        sb.append(", height: ");
        sb.append(i2);
        BdpLogger.d("GameRecorderModule", StringBuilderCache.release(sb));
        C1799540wov c1799540wov = this.LIZ;
        if (!c1799540wov.LJIIIZ) {
            BdpLogger.e("JavaGameRecorder", "setVideoResolution - GameRecorder not init");
        } else if (i <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setVideoResolution - invalid width: ");
            sb2.append(i);
            BdpLogger.e("JavaGameRecorder", StringBuilderCache.release(sb2));
        } else if (i2 <= 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setVideoResolution - invalid height: ");
            sb3.append(i2);
            BdpLogger.e("JavaGameRecorder", StringBuilderCache.release(sb3));
        } else {
            int iLJIIIIZZ = C496360JRv.LJIIIIZZ(c1799540wov.LIZ);
            int iLJI = C496360JRv.LJI(c1799540wov.LIZ);
            if (iLJIIIIZZ > 0 && i > iLJIIIIZZ) {
                i = iLJIIIIZZ;
            }
            if (iLJI > 0 && i2 > iLJI) {
                i2 = iLJI;
            }
            if (i % 2 == 1) {
                i++;
            }
            if (i2 % 2 == 1) {
                i2++;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("setVideoResolution - width: ");
            sb4.append(i);
            sb4.append(", height: ");
            sb4.append(i2);
            sb4.append(", screenWidth: ");
            sb4.append(iLJIIIIZZ);
            sb4.append(", screenHeight: ");
            sb4.append(iLJI);
            BdpLogger.i("JavaGameRecorder", StringBuilderCache.release(sb4));
            c1799540wov.LJFF = i;
            c1799540wov.LJI = i2;
            c1799540wov.LJIIIZ();
        }
        uNBridgeContext.callBackResult(new HashMap());
    }
}
