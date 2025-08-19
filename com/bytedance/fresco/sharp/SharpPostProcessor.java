package com.bytedance.fresco.sharp;

import X.C1887050z64;
import X.InterfaceC1887040z63;
import X.InterfaceC2272151Dpq;
import android.graphics.Bitmap;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.logging.FLog;
import com.facebook.imagepipeline.request.BasePostprocessor;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes32.dex */
public class SharpPostProcessor extends BasePostprocessor {
    public static String TAG = "SharpPostProcessor";
    public String failureReason;
    public boolean mAdaptive;
    public int mAlgorithm;
    public CacheKey mCacheKey;
    public float mG0;
    public float mLcWtThr;
    public float mOvrt;
    public InterfaceC1887040z63 mSharpResolution;
    public int mSharpTemplate;
    public float mThr;
    public float mWt;

    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
    public String getName() {
        return "SharpPostProcessor";
    }

    public void destroy() {
        InterfaceC1887040z63 interfaceC1887040z63 = this.mSharpResolution;
        int i = this.mAlgorithm;
        interfaceC1887040z63.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) C1887050z64.LJ;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 3) {
            InterfaceC2272151Dpq interfaceC2272151Dpq = C1887050z64.LIZJ;
            if (interfaceC2272151Dpq != null && C1887050z64.LIZ) {
                interfaceC2272151Dpq.Free();
            }
            C1887050z64.LIZ = false;
        } else {
            InterfaceC2272151Dpq interfaceC2272151Dpq2 = C1887050z64.LIZLLL;
            if (interfaceC2272151Dpq2 != null && C1887050z64.LIZIZ) {
                interfaceC2272151Dpq2.Free();
            }
            C1887050z64.LIZIZ = false;
        }
        reentrantReadWriteLock.writeLock().unlock();
    }

    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
    public CacheKey getPostprocessorCacheKey() {
        if (this.mCacheKey == null) {
            this.mCacheKey = new SimpleCacheKey(String.format(null, "s%d%d", Integer.valueOf(this.mAlgorithm), Integer.valueOf(this.mSharpTemplate)));
        }
        return this.mCacheKey;
    }

    private boolean isArgb8888Type(Bitmap bitmap) {
        if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
            return true;
        }
        return false;
    }

    public void updateSharpTemplate(int i) {
        int i2;
        this.mSharpTemplate = i;
        if (i < 5) {
            i2 = 3;
        } else {
            i2 = 4;
        }
        this.mAlgorithm = i2;
        createSharpTempParams(i);
    }

    public SharpPostProcessor(int i) {
        int i2;
        this.failureReason = "";
        this.mSharpTemplate = i;
        if (i < 5) {
            i2 = 3;
        } else {
            i2 = 4;
        }
        this.mAlgorithm = i2;
        createSharpTempParams(i);
        this.mSharpResolution = new C1887050z64();
    }

    public void createSharpTempParams(int i) {
        this.mThr = 3.0f;
        this.mAdaptive = true;
        this.mG0 = 1200.0f;
        this.mLcWtThr = 1.0f;
        switch (i) {
            case 1:
                this.mWt = 4.0f;
                this.mOvrt = 0.3f;
                break;
            case 2:
                this.mWt = 3.0f;
                this.mOvrt = 0.2f;
                break;
            case 3:
            case 8:
                this.mWt = 2.0f;
                this.mOvrt = 0.1f;
                break;
            case 4:
                this.mWt = 1.0f;
                this.mOvrt = 0.1f;
                break;
            case 5:
                this.mWt = 5.0f;
                this.mOvrt = 0.3f;
                break;
            case 6:
                this.mWt = 4.0f;
                this.mOvrt = 0.2f;
                break;
            case 7:
                this.mWt = 3.0f;
                this.mOvrt = 0.1f;
                break;
            default:
                FLog.d(TAG, "Illegal parameter type, use default value");
                this.mWt = 4.0f;
                this.mOvrt = 0.3f;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [com.facebook.common.references.CloseableReference] */
    @Override // com.facebook.imagepipeline.request.BasePostprocessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.facebook.common.references.CloseableReference<android.graphics.Bitmap> process(android.graphics.Bitmap r29, com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory r30, java.util.Map<java.lang.String, java.lang.String> r31) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.fresco.sharp.SharpPostProcessor.process(android.graphics.Bitmap, com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory, java.util.Map):com.facebook.common.references.CloseableReference");
    }

    public void updateSharpParams(int i, float f, float f2, float f3, boolean z, float f4, float f5) {
        this.mSharpTemplate = 10;
        this.mAlgorithm = i;
        this.mWt = f;
        this.mThr = f2;
        this.mOvrt = f3;
        this.mAdaptive = z;
        this.mG0 = f4;
        this.mLcWtThr = f5;
        this.mSharpResolution = new C1887050z64();
    }

    public SharpPostProcessor(int i, float f, float f2, float f3, boolean z, float f4, float f5) {
        this.failureReason = "";
        this.mSharpTemplate = 10;
        this.mAlgorithm = i;
        this.mWt = f;
        this.mThr = f2;
        this.mOvrt = f3;
        this.mAdaptive = z;
        this.mG0 = f4;
        this.mLcWtThr = f5;
        this.mSharpResolution = new C1887050z64();
    }
}
