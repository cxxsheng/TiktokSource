package com.bytedance.fresco.sr;

import X.C1887090z68;
import X.InterfaceC1887120z6B;
import android.graphics.Bitmap;
import android.os.Build;
import com.byted.cast.linkcommon.cybergarage.http.HTTP;
import com.bytedance.bmf_mods_api.VideoSuperResolutionAPI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.imagepipeline.request.BasePostprocessor;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes32.dex */
public class SRPostProcessor extends BasePostprocessor {
    public static String TAG = "SRPostProcessor";
    public String failureReason;
    public CacheKey mCacheKey;
    public boolean mEnableAllSr;
    public int mScaleType;
    public InterfaceC1887120z6B mSuperResolution;
    public boolean mUseOpenGl;

    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
    public String getName() {
        return "SRPostProcessor";
    }

    public String getScaleType(int i) {
        return i != 1 ? i != 2 ? i != 4 ? i != 8 ? i != 16 ? i != 32 ? ProfileManager.VERSION : "1.4" : "1.3" : "1.2" : HTTP.VERSION : "2" : "1.5";
    }

    public void destroy() {
        this.mSuperResolution.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) C1887090z68.LJ;
        reentrantReadWriteLock.writeLock().lock();
        VideoSuperResolutionAPI videoSuperResolutionAPI = C1887090z68.LIZJ;
        if (videoSuperResolutionAPI != null && C1887090z68.LIZ) {
            videoSuperResolutionAPI.Free();
        }
        C1887090z68.LIZ = false;
        reentrantReadWriteLock.writeLock().unlock();
    }

    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
    public CacheKey getPostprocessorCacheKey() {
        if (this.mCacheKey == null) {
            this.mCacheKey = new SimpleCacheKey(String.format(null, "s%d%b", Integer.valueOf(this.mScaleType), Boolean.valueOf(this.mEnableAllSr)));
        }
        return this.mCacheKey;
    }

    private boolean isProcessableBitmapConfig(Bitmap bitmap) {
        if ((C1887090z68.LJIILL & 1) > 0) {
            if (Build.VERSION.SDK_INT > 29 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                return true;
            }
            return false;
        }
        if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000b A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getScaleType(java.lang.String r3) {
        /*
            r2 = this;
            r3.getClass()
            int r0 = r3.hashCode()
            r1 = 4
            switch(r0) {
                case 50: goto L4a;
                case 48564: goto L41;
                case 48565: goto L36;
                case 48566: goto L2b;
                case 48567: goto L20;
                case 48568: goto L16;
                case 49524: goto Ld;
                default: goto Lb;
            }
        Lb:
            r1 = -1
        Lc:
            return r1
        Ld:
            java.lang.String r0 = "2.0"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L53
            goto Lb
        L16:
            java.lang.String r0 = "1.5"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb
            r1 = 1
            return r1
        L20:
            java.lang.String r0 = "1.4"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb
            r1 = 32
            return r1
        L2b:
            java.lang.String r0 = "1.3"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb
            r1 = 16
            return r1
        L36:
            java.lang.String r0 = "1.2"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb
            r1 = 8
            return r1
        L41:
            java.lang.String r0 = "1.1"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto Lc
            goto Lb
        L4a:
            java.lang.String r0 = "2"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L53
            goto Lb
        L53:
            r1 = 2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.fresco.sr.SRPostProcessor.getScaleType(java.lang.String):int");
    }

    public void updateScaleTypeAndEnableAllSr(int i, boolean z) {
        this.mEnableAllSr = z;
        this.mScaleType = i;
    }

    public SRPostProcessor(int i, boolean z) {
        int i2;
        int i3;
        this.failureReason = "";
        this.mUseOpenGl = true;
        this.mEnableAllSr = z;
        this.mScaleType = i;
        if (this.mUseOpenGl) {
            i2 = 7;
            i3 = 3;
        } else {
            i2 = 8;
            i3 = 2;
        }
        this.mSuperResolution = new C1887090z68(i2, i3);
    }

    public SRPostProcessor(boolean z, int i, boolean z2) {
        int i2;
        int i3;
        this.failureReason = "";
        this.mUseOpenGl = z;
        this.mEnableAllSr = z2;
        this.mScaleType = i;
        if (this.mUseOpenGl) {
            i2 = 7;
            i3 = 3;
        } else {
            i2 = 8;
            i3 = 2;
        }
        this.mSuperResolution = new C1887090z68(i2, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0227 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.facebook.imagepipeline.request.BasePostprocessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.facebook.common.references.CloseableReference<android.graphics.Bitmap> process(android.graphics.Bitmap r26, com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory r27, java.util.Map<java.lang.String, java.lang.String> r28) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.fresco.sr.SRPostProcessor.process(android.graphics.Bitmap, com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory, java.util.Map):com.facebook.common.references.CloseableReference");
    }

    public SRPostProcessor(int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        this.failureReason = "";
        this.mUseOpenGl = true;
        this.mEnableAllSr = z;
        this.mScaleType = i;
        if (this.mUseOpenGl) {
            i4 = 7;
            i5 = 3;
        } else {
            i4 = 8;
            i5 = 2;
        }
        this.mSuperResolution = new C1887090z68(i4, i5, i2, i3);
    }

    public SRPostProcessor(int i, int i2, int i3, int i4, boolean z) {
        int i5;
        this.failureReason = "";
        this.mUseOpenGl = true;
        this.mEnableAllSr = z;
        this.mScaleType = i2;
        if (this.mUseOpenGl) {
            i5 = 3;
        } else {
            i5 = 2;
        }
        this.mSuperResolution = new C1887090z68(i, i5, i3, i4);
    }
}
