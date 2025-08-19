package com.ss.avframework.engine;

import android.os.Handler;
import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.utils.BmfSITICalculator;
import com.ss.avframework.utils.TEBundle;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class SITICalculator extends NativeObject {
    public BmfSITICalculator mBmfSITICalculator;
    public int mCurCplxCategory = -1;
    public boolean mEnabled = true;
    public ISITIEventObserver mISITIEventObserver;
    public final Handler mWorkHandler;

    public interface ISITIEventObserver {
        void onBitrateChanged(int i, String str);
    }

    private native void nativeCreate(int i, int i2, int i3);

    private native void nativeEnable(boolean z);

    private native String nativeGetPerformance();

    private native void nativeSetParameters(TEBundle tEBundle);

    public boolean isEnabled() {
        return this.mEnabled;
    }

    public String GetPerformance() {
        return nativeGetPerformance();
    }

    public boolean isInit() {
        if (this.mBmfSITICalculator != null) {
            return true;
        }
        return false;
    }

    public int getCurPlxCategory() {
        if (this.mEnabled) {
            return this.mCurCplxCategory;
        }
        return -2;
    }

    public JSONObject getMotionSenseStatus() {
        BmfSITICalculator bmfSITICalculator = this.mBmfSITICalculator;
        if (bmfSITICalculator != null) {
            return bmfSITICalculator.getMotionSenseStatus();
        }
        return null;
    }

    public JSONObject getSitiStatus() {
        BmfSITICalculator bmfSITICalculator = this.mBmfSITICalculator;
        if (bmfSITICalculator != null) {
            return bmfSITICalculator.getSitiStatus();
        }
        return null;
    }

    public int getTargetMinFps() {
        BmfSITICalculator bmfSITICalculator = this.mBmfSITICalculator;
        if (bmfSITICalculator != null) {
            return bmfSITICalculator.getTargetMinFps();
        }
        return -1;
    }

    public JSONObject getTdiLiteStatus() {
        BmfSITICalculator bmfSITICalculator = this.mBmfSITICalculator;
        if (bmfSITICalculator != null) {
            return bmfSITICalculator.getTdiLiteStatus();
        }
        return null;
    }

    public boolean isValid() {
        if (this.mNativeObj != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        this.mWorkHandler.post(new Runnable() { // from class: com.ss.avframework.engine.SITICalculator.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SITICalculator.super.release();
                BmfSITICalculator bmfSITICalculator = SITICalculator.this.mBmfSITICalculator;
                if (bmfSITICalculator != null) {
                    bmfSITICalculator.release();
                    SITICalculator.this.mBmfSITICalculator = null;
                }
            }
        });
    }

    public void releaseCalculator() {
        BmfSITICalculator bmfSITICalculator = this.mBmfSITICalculator;
        if (bmfSITICalculator != null) {
            bmfSITICalculator.release();
            this.mBmfSITICalculator = null;
        }
    }

    public void setParameters(TEBundle tEBundle) {
        nativeSetParameters(tEBundle);
    }

    public void setSITIEventObserver(ISITIEventObserver iSITIEventObserver) {
        this.mISITIEventObserver = iSITIEventObserver;
    }

    public void enable(boolean z) {
        this.mEnabled = z;
        nativeEnable(z);
    }

    public void setRealFps(float f) {
        BmfSITICalculator bmfSITICalculator = this.mBmfSITICalculator;
        if (bmfSITICalculator != null) {
            bmfSITICalculator.setRealFps(f);
        }
    }

    public void createInstance(TEBundle tEBundle) {
        if (this.mBmfSITICalculator == null) {
            BmfSITICalculator bmfSITICalculator = new BmfSITICalculator();
            this.mBmfSITICalculator = bmfSITICalculator;
            bmfSITICalculator.Init(tEBundle);
        }
    }

    public void process(VideoFrame videoFrame, boolean z) {
        BmfSITICalculator bmfSITICalculator = this.mBmfSITICalculator;
        if (bmfSITICalculator != null) {
            bmfSITICalculator.process(videoFrame, z);
        }
    }

    public void onStrategyCalculated(final int i, final String str) {
        this.mCurCplxCategory = i;
        this.mWorkHandler.post(new Runnable() { // from class: com.ss.avframework.engine.SITICalculator.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ISITIEventObserver iSITIEventObserver = SITICalculator.this.mISITIEventObserver;
                if (iSITIEventObserver != null) {
                    iSITIEventObserver.onBitrateChanged(i, str);
                }
            }
        });
    }

    public void getSITIFeatures(double[] dArr, double[] dArr2, int i) {
        BmfSITICalculator bmfSITICalculator = this.mBmfSITICalculator;
        if (bmfSITICalculator != null) {
            bmfSITICalculator.getSITIFeatures(dArr, dArr2);
        }
    }

    public SITICalculator(Handler handler, int i, int i2) {
        nativeCreate(1, i, i2);
        this.mWorkHandler = handler;
    }

    public void process(int i, int i2, int i3, boolean z) {
        BmfSITICalculator bmfSITICalculator = this.mBmfSITICalculator;
        if (bmfSITICalculator != null) {
            bmfSITICalculator.process(i, i2, i3, z);
        }
    }
}
