package com.ss.texturerender;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.lang.reflect.Method;

/* loaded from: classes46.dex */
public class VideoOCLSRWrapper extends VideoOCLSRBaseWrapper {
    public Method mGetOutputMethod;
    public Method mInitMethod;
    public Method mInitMethodMax;
    public Method mInitMethodMaxMalisync;
    public Method mInitWithLicenseMethod;
    public Method mProcessMethod;
    public Method mProcessOesMethod;
    public Method mReleaseMethod;
    public Object mSRObject;
    public int mTexType;

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public void ReleaseVideoOclSr() {
        Method method;
        Object obj = this.mSRObject;
        if (obj != null && (method = this.mReleaseMethod) != null) {
            _invokeMethod(method, obj, new Object[0]);
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "ReleaseVideoOclSr");
        }
        this.mSRObject = null;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int GetVideoOclSrOutput() {
        if (this.mSRObject == null || this.mGetOutputMethod == null) {
            _initObjAndMethod();
        }
        Object obj_invokeMethod = _invokeMethod(this.mGetOutputMethod, this.mSRObject, new Object[0]);
        if (obj_invokeMethod == null) {
            return -1;
        }
        return ((Integer) obj_invokeMethod).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void _initObjAndMethod() {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoOCLSRWrapper._initObjAndMethod():void");
    }

    public VideoOCLSRWrapper(int i) {
        this.mTexType = i;
        TextureRenderLog.i(i, this.LOG_TAG, "new VideoOCLSRWrapper");
        _initObjAndMethod();
    }

    private Object _invokeMethod(Method method, Object obj, Object... objArr) {
        if (method != null && obj != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoOCLSRWrapper", "_invokeMethod", "java/lang/Exception", ProfileManager.VERSION);
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, e.toString());
                return null;
            }
        }
        return null;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean glSrInit(String str, int i, boolean z, int i2, int i3) {
        return InitVideoOclSr(str, i, z, i3, i2);
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoOclSr(String str, int i, boolean z, int i2, int i3) {
        if (this.mSRObject == null || this.mInitMethodMax == null) {
            _initObjAndMethod();
        }
        Object obj_invokeMethod = _invokeMethod(this.mInitMethodMax, this.mSRObject, str, Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(i2), Integer.valueOf(i3));
        if (obj_invokeMethod == null || !((Boolean) obj_invokeMethod).booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoOclSr(String str, int i, boolean z, String str2, int i2, int i3, int i4, String str3, String str4) {
        Object obj_invokeMethod;
        if (this.mSRObject == null || this.mInitWithLicenseMethod == null) {
            _initObjAndMethod();
        }
        Object obj = this.mSRObject;
        if (obj != null) {
            if (this.mInitWithLicenseMethod != null) {
                int i5 = this.mTexType;
                String str5 = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mInitWithLicenseMethod ");
                sb.append(str2);
                TextureRenderLog.i(i5, str5, StringBuilderCache.release(sb));
                obj_invokeMethod = _invokeMethod(this.mInitWithLicenseMethod, this.mSRObject, str, Integer.valueOf(i), Boolean.valueOf(z), Boolean.TRUE, str2, Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), 1440);
            } else {
                Method method = this.mInitMethod;
                if (method != null) {
                    obj_invokeMethod = _invokeMethod(method, obj, str, Integer.valueOf(i), Boolean.valueOf(z));
                } else {
                    return false;
                }
            }
            if (obj_invokeMethod != null && ((Boolean) obj_invokeMethod).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoOclSr(String str, int i, boolean z, boolean z2, int i2, int i3, String str2, int i4, int i5, int i6, String str3, String str4) {
        Object obj_invokeMethod;
        if (this.mSRObject == null || this.mInitWithLicenseMethod == null) {
            _initObjAndMethod();
        }
        Object obj = this.mSRObject;
        if (obj != null) {
            if (this.mInitWithLicenseMethod != null) {
                int i7 = this.mTexType;
                String str5 = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mInitWithLicenseMethod ");
                sb.append(str2);
                TextureRenderLog.i(i7, str5, StringBuilderCache.release(sb));
                obj_invokeMethod = _invokeMethod(this.mInitWithLicenseMethod, this.mSRObject, str, Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z2), str2, Integer.valueOf(i2), Integer.valueOf(i3));
            } else {
                Method method = this.mInitMethodMaxMalisync;
                if (method != null) {
                    obj_invokeMethod = _invokeMethod(method, obj, str, Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i2), Integer.valueOf(i3));
                } else if (this.mInitMethodMax != null) {
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "mInitMethodMaxMalisync null, use mInitMethodMax");
                    obj_invokeMethod = _invokeMethod(this.mInitMethodMax, this.mSRObject, str, Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(i2), Integer.valueOf(i3));
                } else if (this.mInitMethod != null) {
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "mInitMethodMaxMalisync/mInitMethodMax null,use mInitMethod");
                    obj_invokeMethod = _invokeMethod(this.mInitMethod, this.mSRObject, str, Integer.valueOf(i), Boolean.valueOf(z));
                } else {
                    return false;
                }
            }
            if (obj_invokeMethod != null && ((Boolean) obj_invokeMethod).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoAsyncOclSr(String str, int i, boolean z, boolean z2, int i2, int i3, String str2, int i4, int i5, int i6, String str3, String str4, Bundle bundle) {
        return InitVideoOclSr(str, i, z, i2, i3);
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrProcess(int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, int i10, Bundle bundle) {
        if (this.mSRObject == null || this.mProcessMethod == null) {
            _initObjAndMethod();
        }
        Object obj_invokeMethod = _invokeMethod(this.mProcessMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z));
        if (obj_invokeMethod != null) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "lensTextureProcess sucess");
            return ((Integer) obj_invokeMethod).intValue();
        }
        return -1;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrOesProcess(int i, int i2, int i3, float[] fArr, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, int i10, Bundle bundle) {
        if (this.mSRObject == null || this.mProcessOesMethod == null) {
            _initObjAndMethod();
        }
        Object obj_invokeMethod = _invokeMethod(this.mProcessOesMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fArr, Boolean.valueOf(z));
        if (obj_invokeMethod != null) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "lensTextureProcess sucess");
            return ((Integer) obj_invokeMethod).intValue();
        }
        return -1;
    }
}
