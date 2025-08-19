package com.ss.android.vesdk.internal.apiimpl;

import X.C1762670vrS;
import X.C1763460vsj;
import X.C1763970vtY;
import X.C1765120vvP;
import X.C1765520vw3;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.ttve.nativePort.TEGLGlobalContext;
import com.ss.android.vesdk.EventTrace;
import com.ss.android.vesdk.FluencyTrackingCallback;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VERecorderCommonCallBack;
import com.ss.android.vesdk.entities.VERecorderContext;
import com.ss.android.vesdk.internal.jni.TERecordBusinessJNI;
import com.ss.android.vesdk.listener.VERetCallback;
import com.ss.android.vesdk.runtime.VERuntime;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VERecorderBusiness extends C1762670vrS implements IVERecorderBusiness {
    public VERecorderCommonCallBack internalCommonCallBack;
    public final HashMap<VERecorderCommonCallBack, Long> mCommonCallbacks = new HashMap<>();
    public long mNativeHandle;

    @Override // com.ss.android.vesdk.IVERecorderBusiness
    public int release() {
        return -1;
    }

    public void finalize() {
        release();
    }

    public int pause() {
        return TERecordBusinessJNI.pause(this.mNativeHandle);
    }

    public int resume() {
        return TERecordBusinessJNI.resume(this.mNativeHandle);
    }

    public static IVERecorderBusiness newInternalInstance() {
        return new VERecorderBusiness();
    }

    public int init() {
        return init(new VERecorderContext());
    }

    public VERecorderBusiness() {
        int i;
        if (VERuntime.getInstance().isGLES3Enabled()) {
            i = 3;
        } else {
            i = 2;
        }
        TEGLGlobalContext.nativeSetGLVersion(i);
        long jCreateNativeInstance = TERecordBusinessJNI.createNativeInstance();
        this.mNativeHandle = jCreateNativeInstance;
        setNativeHandle(jCreateNativeInstance);
        createAllControl();
        VERecorderCommonCallBack vERecorderCommonCallBack = new VERecorderCommonCallBack() { // from class: X.0vrV
            @Override // com.ss.android.vesdk.VERecorderCommonCallBack
            public final void onError(int i2, int i3, double d, String str) {
                this.a.onError(i2, i3, d, str);
            }

            @Override // com.ss.android.vesdk.VERecorderCommonCallBack
            public final void onInfo(int i2, int i3, double d, String str, Object obj) {
                this.a.onInfo(i2, i3, d, str, obj);
                this.a.monitorData(i2, i3, str);
            }
        };
        this.internalCommonCallBack = vERecorderCommonCallBack;
        addCommonCallBack(vERecorderCommonCallBack);
    }

    private void _clearAllCommonCallBack() {
        synchronized (this.mCommonCallbacks) {
            for (Long l : this.mCommonCallbacks.values()) {
                if (l != null) {
                    TERecordBusinessJNI.removeCommonCallBack(this.mNativeHandle, l.longValue());
                }
            }
        }
    }

    @Override // com.ss.android.vesdk.IVERecorderBusiness
    public synchronized int stop() {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LJIIIIZZ("VERecorderBusiness", "stop fail. invalid handler.");
            return -112;
        }
        int iStop = TERecordBusinessJNI.stop(j);
        if (iStop != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("native stop fail. ret=");
            sb.append(iStop);
            C1765120vvP.LJIIIIZZ("VERecorderBusiness", StringBuilderCache.release(sb));
        }
        return iStop;
    }

    @Override // com.ss.android.vesdk.IVERecorderBusiness
    public synchronized int start() {
        long j = this.mNativeHandle;
        if (j == 0) {
            C1765120vvP.LJIIIIZZ("VERecorderBusiness", "start fail. invalid handler.");
            return -112;
        }
        int iStart = TERecordBusinessJNI.start(j);
        if (iStart != 0) {
            C1765120vvP.LJIIIIZZ("VERecorderBusiness", "native start fail. ret=" + iStart);
        }
        C1763970vtY.LJFF(0, iStart, "te_record_start_preview_ret");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iStart);
            C1765520vw3.onEvent("vesdk_event_recorder_start_preview_async", jSONObject, "business");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.in.api3.ver8", "st", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return iStart;
    }

    @Override // com.ss.android.vesdk.IVERecorderBusiness
    public int uninit() {
        int iUninit;
        _clearAllCommonCallBack();
        synchronized (this) {
            iUninit = TERecordBusinessJNI.uninit(this.mNativeHandle);
            if (iUninit != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uninit fail. ret=");
                sb.append(iUninit);
                C1765120vvP.LJIIIIZZ("VERecorderBusiness", StringBuilderCache.release(sb));
            }
            if (this.mNativeHandle != 0) {
                destroyAllControl();
                iUninit = TERecordBusinessJNI.destroyNativeInstance(this.mNativeHandle);
                this.mNativeHandle = 0L;
                if (iUninit != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("destroyNativeInstance fail. ret=");
                    sb2.append(iUninit);
                    C1765120vvP.LJIIIIZZ("VERecorderBusiness", StringBuilderCache.release(sb2));
                }
            }
        }
        return iUninit;
    }

    public static IVERecorderBusiness newInternalInstance(long j) {
        return new VERecorderBusiness(j);
    }

    @Override // com.ss.android.vesdk.IVERecorderBusiness
    public void setRecordMode(int i) {
        TERecordBusinessJNI.setRecordMode(this.mNativeHandle, i);
    }

    @Override // com.ss.android.vesdk.IVERecorderBusiness
    public int releaseGPUResources(VERetCallback vERetCallback) {
        long j = this.mNativeHandle;
        if (j != 0) {
            return TERecordBusinessJNI.nativeReleaseGPUResources(j, vERetCallback);
        }
        return -112;
    }

    public VERecorderBusiness(long j) {
        long jCreateNativeInstanceByHandle = TERecordBusinessJNI.createNativeInstanceByHandle(j);
        this.mNativeHandle = jCreateNativeInstanceByHandle;
        setNativeHandle(jCreateNativeInstanceByHandle);
    }

    @Override // com.ss.android.vesdk.IVERecorderBusiness
    public void addCommonCallBack(VERecorderCommonCallBack vERecorderCommonCallBack) {
        long jAddCommonCallBack;
        synchronized (this.mCommonCallbacks) {
            if (this.mCommonCallbacks.containsKey(vERecorderCommonCallBack)) {
                return;
            }
            synchronized (this) {
                long j = this.mNativeHandle;
                if (j != 0) {
                    jAddCommonCallBack = TERecordBusinessJNI.addCommonCallBack(j, vERecorderCommonCallBack);
                } else {
                    jAddCommonCallBack = 0;
                }
            }
            if (jAddCommonCallBack != 0) {
                synchronized (this.mCommonCallbacks) {
                    this.mCommonCallbacks.put(vERecorderCommonCallBack, Long.valueOf(jAddCommonCallBack));
                }
            }
        }
    }

    public HashMap<String, EventTrace> getEventTraceByScene(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_new_event_trace", false).booleanValue()) {
            long j = this.mNativeHandle;
            if (j != 0) {
                return TERecordBusinessJNI.getEventTraceByScene(j, str);
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.vesdk.IVERecorderBusiness
    public void removeCommonCallBack(VERecorderCommonCallBack vERecorderCommonCallBack) {
        Long l;
        synchronized (this.mCommonCallbacks) {
            if (this.mCommonCallbacks.containsKey(vERecorderCommonCallBack)) {
                l = this.mCommonCallbacks.get(vERecorderCommonCallBack);
                this.mCommonCallbacks.remove(vERecorderCommonCallBack);
            } else {
                l = null;
            }
        }
        synchronized (this) {
            if (l != null) {
                if (l.longValue() != 0) {
                    long j = this.mNativeHandle;
                    if (j != 0) {
                        TERecordBusinessJNI.removeCommonCallBack(j, l.longValue());
                    }
                }
            }
        }
    }

    @Override // com.ss.android.vesdk.IVERecorderBusiness
    public synchronized int init(VERecorderContext vERecorderContext) {
        if (this.mNativeHandle == 0) {
            C1765120vvP.LJIIIIZZ("VERecorderBusiness", "init fail. invalid handler.");
            return -112;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        TEBundle tEBundleLIZ = vERecorderContext.LIZ();
        int iInit = TERecordBusinessJNI.init(this.mNativeHandle, tEBundleLIZ.getHandle());
        if (iInit != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("native init fail. ret=");
            sb.append(iInit);
            C1765120vvP.LJIIIIZZ("VERecorderBusiness", StringBuilderCache.release(sb));
        }
        tEBundleLIZ.recycle();
        try {
            if (!C1763970vtY.LIZJ) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                C1765520vw3.onEvent("vesdk_event_recorder_init", jSONObject, "performance");
            }
            return iInit;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.in.api3.ver8", "in", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return iInit;
        }
    }

    public boolean startFluencyTracking(String str, boolean z) {
        long j = this.mNativeHandle;
        if (j != 0) {
            return TERecordBusinessJNI.startFluencyTracking(j, str, z);
        }
        return false;
    }

    public boolean stopFluencyTracking(String str, FluencyTrackingCallback fluencyTrackingCallback) {
        long j = this.mNativeHandle;
        if (j != 0) {
            return TERecordBusinessJNI.stopFluencyTracking(j, str, fluencyTrackingCallback);
        }
        return false;
    }

    public void monitorData(int i, int i2, String str) {
        long j;
        if (i == VEInfo.TE_INFO_PREVIEW_FIRST_FRAME_SCREEN) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (i2 == 0) {
                j = jCurrentTimeMillis - C1763460vsj.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("First frame of openCamera, te_preview_first_frame_screen_time = ");
                sb.append(jCurrentTimeMillis - C1763460vsj.LIZ);
                sb.append("ms, facing = ");
                sb.append(str);
                C1765120vvP.LJI("VERecorderBusiness", StringBuilderCache.release(sb));
            } else if (i2 == 1) {
                j = jCurrentTimeMillis - C1763460vsj.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("First frame of switchCamera, te_preview_switch_camera_screen_time = ");
                sb2.append(jCurrentTimeMillis - C1763460vsj.LIZIZ);
                sb2.append("ms, facing = ");
                sb2.append(str);
                C1765120vvP.LJI("VERecorderBusiness", StringBuilderCache.release(sb2));
            } else {
                j = 0;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("first frame screen cost ");
            sb3.append(j);
            sb3.append("ms, ret = ");
            sb3.append(i2);
            C1765120vvP.LJI("VERecorderBusiness", StringBuilderCache.release(sb3));
        }
    }
}
