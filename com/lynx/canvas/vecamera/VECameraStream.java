package com.lynx.canvas.vecamera;

import X.C1764870vv0;
import X.C1765010vvE;
import X.C1765020vvF;
import X.C2317461Fgj;
import X.InterfaceC1764980vvB;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonCamera;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonSettingsService;
import com.lynx.canvas.camera.CameraContext;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.entities.VENormalTouchEvent;
import com.ss.android.vesdk.entities.VETouchEvent;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public class VECameraStream extends CameraContext implements InterfaceC1764980vvB {
    public static boolean LIZLLL = true;
    public static boolean LJ = true;
    public final C1764870vv0 LIZIZ;
    public volatile long LIZJ;

    public static native void nativeHandleAudioSample(long j, ByteBuffer byteBuffer, int i);

    public static native void nativeHandleDownloadStickerResult(long j, String str, long j2, int i, String str2);

    public static native void nativeHandleMessageFromEffect(long j, int i, int i2, int i3, String str);

    public VECameraStream(C1764870vv0 c1764870vv0) {
        super(c1764870vv0);
        this.LIZIZ = c1764870vv0;
    }

    public synchronized void setNativePtr(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set native ptr to ");
        sb.append(j);
        KryptonLLog.i("VECameraStream", StringBuilderCache.release(sb));
        this.LIZJ = j;
    }

    public int setStickerWithFilePath(String str) {
        C1764870vv0 c1764870vv0 = this.LIZIZ;
        c1764870vv0.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setStickerWithFilePath ");
        sb.append(str);
        KryptonLLog.i("KryptonVECamera", StringBuilderCache.release(sb));
        if (c1764870vv0.LIZ()) {
            if (c1764870vv0.LJ.getEffectControl() == null) {
                KryptonLLog.e("KryptonVECamera", "no effect sticker ctrl");
                return -1;
            }
            c1764870vv0.LJIIJ = new VEEffectFilterParam();
            VECameraCapture vECameraCapture = c1764870vv0.LIZLLL;
            if (vECameraCapture != null) {
                vECameraCapture.switchToNormalCamera();
            }
            if (str != null && str.length() > 0) {
                c1764870vv0.LJIIJ.effectPath = str;
            } else {
                c1764870vv0.LJIIJ.effectPath = "";
            }
            c1764870vv0.LJIIJ.stickerTag = "";
            int iLJIJJLI = c1764870vv0.LJ.getEffectControl().LJIJJLI(c1764870vv0.LJIIJ);
            if (iLJIJJLI != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("switch effect error: ");
                sb2.append(iLJIJJLI);
                KryptonLLog.e("KryptonVECamera", StringBuilderCache.release(sb2));
                return iLJIJJLI;
            }
            KryptonLLog.i("KryptonVECamera", "use sticker success");
            return iLJIJJLI;
        }
        return -1;
    }

    @Override // X.InterfaceC1764980vvB
    public final synchronized void LIZ(int i, ByteBuffer byteBuffer) {
        if (this.LIZJ != 0 && i > 0) {
            nativeHandleAudioSample(this.LIZJ, byteBuffer, i);
        }
    }

    public static void LIZLLL(String str, boolean z) {
        if (z) {
            LIZLLL = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("module ");
            sb.append(str);
            sb.append(" in ");
            sb.append("vecamera_type1_list");
            sb.append(", force use TYPE1");
            KryptonLLog.i("VECameraStream", StringBuilderCache.release(sb));
        } else {
            LIZLLL = false;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("module ");
            sb2.append(str);
            sb2.append(" not in ");
            sb2.append("vecamera_type1_list");
            sb2.append(", use TYPE2");
            KryptonLLog.i("VECameraStream", StringBuilderCache.release(sb2));
        }
        LJ = false;
    }

    public void downloadSticker(String str, long j) {
        C1764870vv0 c1764870vv0 = this.LIZIZ;
        if (c1764870vv0.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download sticker ");
            sb.append(str);
            sb.append(" with task id ");
            sb.append(j);
            KryptonLLog.i("KryptonVECamera", StringBuilderCache.release(sb));
            if (C1765010vvE.LJIIJJI == null) {
                synchronized (C1765010vvE.class) {
                    if (C1765010vvE.LJIIJJI == null) {
                        C1765010vvE.LJIIJJI = new C1765010vvE();
                    }
                }
            }
            C1765010vvE c1765010vvE = C1765010vvE.LJIIJJI;
            InterfaceC1764980vvB interfaceC1764980vvB = c1764870vv0.LJFF;
            c1765010vvE.getClass();
            C1765020vvF c1765020vvF = new C1765020vvF(str, j, interfaceC1764980vvB);
            ((ConcurrentHashMap) C1765010vvE.LJIIL).put(c1765020vvF.LIZIZ, c1765020vvF);
            c1765010vvE.LIZIZ.fetchEffect(str, new C2317461Fgj(c1765010vvE, j, str));
        }
    }

    @Override // X.InterfaceC1764980vvB
    public final synchronized void LIZIZ(int i, long j, String str, String str2) {
        if (this.LIZJ != 0) {
            nativeHandleDownloadStickerResult(this.LIZJ, str, j, i, str2);
        }
    }

    @Override // X.InterfaceC1764980vvB
    public final synchronized void LIZJ(int i, int i2, int i3, String str) {
        if (this.LIZJ != 0) {
            nativeHandleMessageFromEffect(this.LIZJ, i, i2, i3, str);
        }
    }

    public void sendMessageToEffect(int i, int i2, int i3, String str) {
        C1764870vv0 c1764870vv0 = this.LIZIZ;
        if (c1764870vv0.LIZ()) {
            if (c1764870vv0.LJ.getEffectControl() != null) {
                KryptonLLog.w("KryptonVECamera", "no effect config ctrl");
            } else {
                KryptonLLog.d("KryptonVECamera", String.format("send message to effect 0x%x %d %d %s", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), str));
                c1764870vv0.LJ.getEffectControl().LIZJ(i, i2, i3, str);
            }
        }
    }

    public static void requestVECamera(KryptonApp kryptonApp, long j, String str, String str2, String str3) {
        KryptonCamera.Config config = new KryptonCamera.Config();
        config.faceMode = str;
        config.resolution = str2;
        config.LIZ = str3;
        if (C1765010vvE.LJIIJJI == null) {
            synchronized (C1765010vvE.class) {
                if (C1765010vvE.LJIIJJI == null) {
                    C1765010vvE.LJIIJJI = new C1765010vvE();
                }
            }
        }
        C1765010vvE.LJIIJJI.LIZ(kryptonApp);
        C1764870vv0 c1764870vv0 = new C1764870vv0(kryptonApp.LIZIZ, LIZLLL);
        if (!c1764870vv0.requestWithConfig(config)) {
            KryptonLLog.e("CameraContext", "ve-camera init with config error");
            CameraContext.nativeOnCameraErrorCallback(j, "ve-camera init with config error");
            return;
        }
        if (LJ) {
            KryptonSettingsService kryptonSettingsService = (KryptonSettingsService) kryptonApp.LIZIZ(KryptonSettingsService.class);
            if (kryptonSettingsService == null) {
                KryptonLLog.i("VECameraStream", "no settings service, force use TYPE1");
            } else {
                String str4 = Build.MODEL;
                String lowerCase = str4.toLowerCase();
                Object objObjectValueForKey = kryptonSettingsService.objectValueForKey("vecamera_type1_list", null);
                if (objObjectValueForKey instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objObjectValueForKey;
                    int i = 0;
                    while (true) {
                        if (i < jSONArray.length()) {
                            if (JSONArrayProtectorUtils.getString(jSONArray, i).equals(lowerCase)) {
                                LIZLLL(str4, true);
                                break;
                            } else {
                                continue;
                                i++;
                            }
                        } else {
                            LIZLLL(str4, false);
                            break;
                        }
                    }
                } else if (objObjectValueForKey instanceof Collection) {
                    LIZLLL(str4, ((Collection) objObjectValueForKey).contains(lowerCase));
                } else {
                    KryptonLLog.i("VECameraStream", "get vecamera_type1_list result type error, force use TYPE1");
                }
            }
        }
        VECameraStream vECameraStream = new VECameraStream(c1764870vv0);
        c1764870vv0.LJFF = vECameraStream;
        CameraContext.nativeOnCameraCallback(j, vECameraStream, c1764870vv0.LIZIZ, c1764870vv0.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ve-camera ");
        sb.append(str);
        sb.append(" ");
        sb.append(str2);
        sb.append(" success");
        KryptonLLog.i("VECameraStream", StringBuilderCache.release(sb));
    }

    public void dispatchTouchEvent(int i, float f, float f2, String str, int i2) {
        VENormalTouchEvent.NormalTouchEventType normalTouchEventType;
        C1764870vv0 c1764870vv0 = this.LIZIZ;
        if (c1764870vv0.LIZ()) {
            if (c1764870vv0.LJ.getEffectControl() != null) {
                KryptonLLog.w("KryptonVECamera", "no slam ctrl");
                return;
            }
            KryptonLLog.d("KryptonVECamera", String.format("dispatch touch event %d %d %.4f %.4f %s %d", Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2), str, Integer.valueOf(i2)));
            if (str.equals("touchstart")) {
                normalTouchEventType = VENormalTouchEvent.NormalTouchEventType.BEGAN;
            } else if (str.equals("touchend")) {
                normalTouchEventType = VENormalTouchEvent.NormalTouchEventType.ENDED;
            } else if (str.equals("touchmove")) {
                normalTouchEventType = VENormalTouchEvent.NormalTouchEventType.MOVED;
            } else if (str.equals("touchcancel")) {
                normalTouchEventType = VENormalTouchEvent.NormalTouchEventType.CANCELED;
            } else {
                KryptonLLog.w("KryptonVECamera", "touch event type error");
                return;
            }
            c1764870vv0.LJ.getEffectControl().LJIIJJI(VETouchEvent.LIZ(i, normalTouchEventType, f, f2, 1.0f, 1.0f, i2));
        }
    }
}
