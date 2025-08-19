package com.bytedance.velivepusher.app;

import android.content.res.AssetManager;
import com.bef.effectsdk.EffectABConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class VeLiveVideoEffectManagerImpl implements VeLiveVideoEffectManagerExt {
    public final CoreAppPreviewImpl LIZ;
    public final long LIZIZ;
    public long LIZJ;
    public VeLiveVideoEffectManagerExt.VeLiveEffectListener LIZLLL;

    private native void nativeComposeNodesOperate(long j, int i, String[] strArr, String[] strArr2, int i2);

    private native void nativeComposeNodesUpdate(long j, int i, String str, String str2, float f);

    private native void nativeComposeReplaceOperate(long j, String[] strArr, int i, String[] strArr2, int i2, String[] strArr3);

    public static native int nativeConfigABBooleanValue(String str, boolean z);

    public static native int nativeConfigABFloatValue(String str, float f);

    public static native int nativeConfigABIntValue(String str, int i);

    public static native int nativeConfigABStringValue(String str, String str2);

    private native void nativeProcessDoubleClickEvent(long j, float f, float f2);

    private native void nativeProcessLongPressEvent(long j, float f, float f2);

    private native void nativeProcessPanEvent(long j, float f, float f2, float f3, float f4, float f5);

    private native void nativeProcessRotationEvent(long j, float f, float f2);

    private native void nativeProcessScaleEvent(long j, float f, float f2);

    private native void nativeProcessTouchDownEvent(long j, float f, float f2, int i);

    private native void nativeProcessTouchEvent(long j, float f, float f2);

    private native void nativeProcessTouchEventWithTouchType(long j, long j2, float f, float f2, float f3, float f4, int i, int i2);

    private native void nativeProcessTouchUpEvent(long j, float f, float f2, int i);

    private native int nativeSendEffectMsg(long j, int i, int i2, int i3, String str);

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void setEnable(boolean z, VeLivePusherDef$VeLiveVideoEffectCallback veLivePusherDef$VeLiveVideoEffectCallback) {
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void release() {
        VeLiveVideoEffectManagerExt.VeLiveEffectListener veLiveEffectListener = this.LIZLLL;
        if (veLiveEffectListener != null) {
            veLiveEffectListener.LIZ();
        }
        this.LIZLLL = null;
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public final void setVeLiveEffectListener(VeLiveVideoEffectManagerExt.VeLiveEffectListener veLiveEffectListener) {
        this.LIZLLL = veLiveEffectListener;
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void enableMockFace(boolean z) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            LiveCoreApp.nativeSetIntProp(this.LIZJ, "FORCE_APPEND_STICKER", z ? 1 : 0);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
        }
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public int removeComposeNodes(String[] strArr) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            nativeComposeNodesOperate(this.LIZJ, 5, strArr, null, strArr.length);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
            return 0;
        }
        return 0;
    }

    public VeLiveVideoEffectManagerImpl(CoreAppPreviewImpl coreAppPreviewImpl, long j) {
        this.LIZ = coreAppPreviewImpl;
        this.LIZIZ = j;
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void processDoubleClickEvent(float f, float f2) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            nativeProcessDoubleClickEvent(this.LIZJ, f, f2);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
        }
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void processLongPressEvent(float f, float f2) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            nativeProcessLongPressEvent(this.LIZJ, f, f2);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
        }
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void processRotationEvent(float f, float f2) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            nativeProcessRotationEvent(this.LIZJ, f, f2);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
        }
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void processScaleEvent(float f, float f2) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            nativeProcessScaleEvent(this.LIZJ, f, f2);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
        }
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void processTouchEvent(float f, float f2) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            nativeProcessTouchEvent(this.LIZJ, f, f2);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
        }
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void setCustomEffect(String str, String str2) {
        LiveCoreApp.nativeSetStringArrayProp(this.LIZJ, "CUSTOM_EFFECT", new String[]{str, str2}, 2);
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void appendComposeNodesWithTags(String[] strArr, int i, String[] strArr2) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            nativeComposeNodesOperate(this.LIZJ, 4, strArr, strArr2, i);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
        }
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void processTouchDownEvent(float f, float f2, int i) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            nativeProcessTouchDownEvent(this.LIZJ, f, f2, i);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
        }
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void processTouchUpEvent(float f, float f2, int i) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            nativeProcessTouchUpEvent(this.LIZJ, f, f2, i);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
        }
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void setComposeNodesWithTags(String[] strArr, int i, String[] strArr2) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            nativeComposeNodesOperate(this.LIZJ, 2, strArr, strArr2, i);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
        }
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public int updateComposerNodeIntensity(String str, String str2, float f) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            nativeComposeNodesUpdate(this.LIZJ, 6, str, str2, f);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
            return 0;
        }
        return 0;
    }

    public void onNativeInfo(int i, float f, String str) {
        VeLiveVideoEffectManagerExt.VeLiveEffectListener veLiveEffectListener = this.LIZLLL;
        if (veLiveEffectListener != null) {
            veLiveEffectListener.LIZLLL();
            if (f > 1.0E-4d) {
                veLiveEffectListener.LIZIZ();
            }
            if (str != null) {
                try {
                    new JSONObject(str);
                    veLiveEffectListener.LIZJ();
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.velivepusher.ap.VeLiveVideoEffectManagerImpl", "onNativeInfo", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
    }

    public void onNativeEffectMessage(int i, long j, long j2, String str) {
        VeLiveVideoEffectManagerExt.VeLiveEffectListener veLiveEffectListener = this.LIZLLL;
        if (veLiveEffectListener != null) {
            veLiveEffectListener.LIZ();
        }
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public int sendEffectMsg(int i, int i2, int i3, String str) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            int iNativeSendEffectMsg = nativeSendEffectMsg(this.LIZJ, i, i2, i3, str);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
            return iNativeSendEffectMsg;
        }
        return 0;
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void processPanEvent(float f, float f2, float f3, float f4, float f5) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            nativeProcessPanEvent(this.LIZJ, f, f2, f3, f4, f5);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
        }
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public int replaceComposeNodesWithTags(String[] strArr, int i, String[] strArr2, int i2, String[] strArr3) {
        long j = this.LIZJ;
        if (j > 0 && LiveCoreApp.nativeCoreObjectAddRef(j) > 0) {
            nativeComposeReplaceOperate(this.LIZJ, strArr, i, strArr2, i2, strArr3);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
            return 0;
        }
        return 0;
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2) {
        long j2 = this.LIZJ;
        if (j2 > 0 && LiveCoreApp.nativeCoreObjectAddRef(j2) > 0) {
            nativeProcessTouchEventWithTouchType(this.LIZJ, j, f, f2, f3, f4, i, i2);
            LiveCoreApp.nativeCoreObjectDecRef(this.LIZJ);
        }
    }

    @Override // com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt
    public void configEffect(JSONObject jSONObject, String str, int i, int i2, String str2, String str3, String str4, AssetManager assetManager, Object obj) {
        boolean z;
        try {
            JSONArray jSONArray = new JSONArray(EffectABConfig.requestABInfoWithLicense(str));
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i3);
                String string = JSONObjectProtectorUtils.getString(jSONObject2, "key");
                if (jSONObject.has(string)) {
                    int i4 = JSONObjectProtectorUtils.getInt(jSONObject2, "dataType");
                    if (i4 != 0) {
                        if (i4 != 1) {
                            if (i4 != 2) {
                                if (i4 == 3) {
                                    nativeConfigABStringValue(string, JSONObjectProtectorUtils.getString(jSONObject, string));
                                }
                            } else {
                                nativeConfigABFloatValue(string, (float) JSONObjectProtectorUtils.getDouble(jSONObject, string));
                            }
                        } else {
                            nativeConfigABIntValue(string, JSONObjectProtectorUtils.getInt(jSONObject, string));
                        }
                    } else {
                        nativeConfigABBooleanValue(string, JSONObjectProtectorUtils.getBoolean(jSONObject, string));
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.velivepusher.ap.VeLiveVideoEffectManagerImpl", "setEffectABInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
        long j = this.LIZIZ;
        if (this.LIZLLL != null) {
            z = true;
        } else {
            z = false;
        }
        long jNativeCreateGLEffectElement = CoreAppPreviewImpl.nativeCreateGLEffectElement(j, this, obj, assetManager, str4, str2, str, i, i2, z);
        this.LIZJ = jNativeCreateGLEffectElement;
        this.LIZ.LJIIIIZZ = jNativeCreateGLEffectElement;
        VeLiveVideoEffectManagerExt.VeLiveEffectListener veLiveEffectListener = this.LIZLLL;
        if (veLiveEffectListener != null) {
            veLiveEffectListener.LIZ();
        }
    }
}
