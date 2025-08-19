package com.ss.avframework.livestreamv2.filter;

import android.content.Context;
import android.os.Handler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.livestreamv2.filter.bmf.BmfBrightenFilter;
import com.ss.avframework.livestreamv2.filter.bmf.BmfColorHistFilter;
import com.ss.avframework.livestreamv2.filter.bmf.BmfNoiseEvaluateFilter;
import com.ss.avframework.livestreamv2.filter.bmf.BmfVQScoreFilter;
import com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class BmfFilterManager {
    public BmfBrightenFilter mBrightenFilter;
    public BmfColorHistFilter mColorHistFilter;
    public Handler mHandler;
    public BmfNoiseEvaluateFilter mNoiseEvaluateFilter;
    public BmfVQScoreFilter mVQScoreFilter;
    public BmfVideoDenoiseFilter mVideoDenoiseFilter;

    public boolean isDummy() {
        return false;
    }

    public static BmfFilterManager createDummy() {
        return new BmfFilterManager(null) { // from class: com.ss.avframework.livestreamv2.filter.BmfFilterManager.1
            @Override // com.ss.avframework.livestreamv2.filter.BmfFilterManager
            /* renamed from: initAutoBrightenFilter */
            public void lambda$initAutoBrightenFilter$0(Context context, JSONObject jSONObject, BmfBrightenFilter.Listener listener) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.BmfFilterManager
            /* renamed from: initColorHistFilter */
            public void lambda$initColorHistFilter$3(JSONObject jSONObject, BmfColorHistFilter.ResultCallback resultCallback) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.BmfFilterManager
            /* renamed from: initNoiseEvaluateFilter */
            public void lambda$initNoiseEvaluateFilter$1(Context context, JSONObject jSONObject, Handler handler) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.BmfFilterManager
            /* renamed from: initVQScoreFilter */
            public void lambda$initVQScoreFilter$2(Context context, JSONObject jSONObject, Handler handler) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.BmfFilterManager
            /* renamed from: initVideoDenoiseFilter */
            public void lambda$initVideoDenoiseFilter$4(Context context, JSONObject jSONObject, BmfVideoDenoiseFilter.Callback callback) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.BmfFilterManager
            public boolean isDummy() {
                return true;
            }

            @Override // com.ss.avframework.livestreamv2.filter.BmfFilterManager
            public void release() {
            }
        };
    }

    public void release() {
        BmfBrightenFilter bmfBrightenFilter = this.mBrightenFilter;
        if (bmfBrightenFilter != null) {
            bmfBrightenFilter.release();
            this.mBrightenFilter = null;
        }
        BmfNoiseEvaluateFilter bmfNoiseEvaluateFilter = this.mNoiseEvaluateFilter;
        if (bmfNoiseEvaluateFilter != null) {
            bmfNoiseEvaluateFilter.release();
            this.mNoiseEvaluateFilter = null;
        }
        BmfVQScoreFilter bmfVQScoreFilter = this.mVQScoreFilter;
        if (bmfVQScoreFilter != null) {
            bmfVQScoreFilter.release();
            this.mVQScoreFilter = null;
        }
        BmfColorHistFilter bmfColorHistFilter = this.mColorHistFilter;
        if (bmfColorHistFilter != null) {
            bmfColorHistFilter.release();
            this.mColorHistFilter = null;
        }
        BmfVideoDenoiseFilter bmfVideoDenoiseFilter = this.mVideoDenoiseFilter;
        if (bmfVideoDenoiseFilter != null) {
            bmfVideoDenoiseFilter.release();
            this.mVideoDenoiseFilter = null;
        }
    }

    public BmfFilterManager(Handler handler) {
        this.mHandler = handler;
    }

    public void enableAutoBrightenFilter(boolean z) {
        BmfBrightenFilter bmfBrightenFilter = this.mBrightenFilter;
        if (bmfBrightenFilter != null) {
            bmfBrightenFilter.enable(z);
        }
    }

    public void enableColorHist(boolean z) {
        BmfColorHistFilter bmfColorHistFilter = this.mColorHistFilter;
        if (bmfColorHistFilter != null) {
            bmfColorHistFilter.enable(z);
        }
    }

    public void enableNoiseEvaluateFilter(boolean z) {
        BmfNoiseEvaluateFilter bmfNoiseEvaluateFilter = this.mNoiseEvaluateFilter;
        if (bmfNoiseEvaluateFilter != null) {
            bmfNoiseEvaluateFilter.enable(z);
        }
    }

    public void enableVQScoreFilter(boolean z) {
        BmfVQScoreFilter bmfVQScoreFilter = this.mVQScoreFilter;
        if (bmfVQScoreFilter != null) {
            bmfVQScoreFilter.enable(z);
        }
    }

    /* renamed from: updateVideoDenoiseFilter, reason: merged with bridge method [inline-methods] */
    public void lambda$updateVideoDenoiseFilter$5(final JSONObject jSONObject) {
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.mHandler.getLooper())) {
            this.mHandler.post(new Runnable() { // from class: X.0Ode
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$updateVideoDenoiseFilter$5(jSONObject);
                }
            });
            return;
        }
        BmfVideoDenoiseFilter bmfVideoDenoiseFilter = this.mVideoDenoiseFilter;
        if (bmfVideoDenoiseFilter != null) {
            bmfVideoDenoiseFilter.updateParams(jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject getStatus(org.json.JSONObject r7) throws org.json.JSONException {
        /*
            r6 = this;
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            com.ss.avframework.livestreamv2.filter.bmf.BmfBrightenFilter r0 = r6.mBrightenFilter
            if (r0 == 0) goto L12
            java.lang.String r1 = "auto_brighten"
            org.json.JSONObject r0 = r0.getStatus()
            r7.put(r1, r0)
        L12:
            com.ss.avframework.livestreamv2.filter.bmf.BmfNoiseEvaluateFilter r3 = r6.mNoiseEvaluateFilter
            r5 = -1
            java.lang.String r2 = "noise_value"
            if (r3 == 0) goto L76
            java.lang.String r1 = "video_noise_evaluate"
            org.json.JSONObject r0 = r3.getStatus()
            r7.put(r1, r0)
            org.json.JSONObject r0 = r3.getStatus()
            boolean r0 = r0.has(r2)
            if (r0 == 0) goto L76
            org.json.JSONObject r0 = r3.getStatus()
            int r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r0, r2)
        L34:
            r4.put(r2, r0)
            com.ss.avframework.livestreamv2.filter.bmf.BmfVQScoreFilter r3 = r6.mVQScoreFilter
            java.lang.String r2 = "vqscore_value"
            if (r3 == 0) goto L58
            org.json.JSONObject r0 = r3.getStatus()
            java.lang.String r1 = "vqscore"
            r7.put(r1, r0)
            org.json.JSONObject r0 = r3.getStatus()
            boolean r0 = r0.has(r1)
            if (r0 == 0) goto L58
            org.json.JSONObject r0 = r3.getStatus()
            int r5 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r0, r2)
        L58:
            r4.put(r2, r5)
            com.ss.avframework.livestreamv2.filter.bmf.BmfColorHistFilter r0 = r6.mColorHistFilter
            if (r0 == 0) goto L68
            java.lang.String r1 = "video_color_hist"
            org.json.JSONObject r0 = r0.getStatus()
            r7.put(r1, r0)
        L68:
            com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter r0 = r6.mVideoDenoiseFilter
            if (r0 == 0) goto L75
            java.lang.String r1 = "video_denoise"
            org.json.JSONObject r0 = r0.getStatus()
            r7.put(r1, r0)
        L75:
            return r4
        L76:
            r0 = -1
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.filter.BmfFilterManager.getStatus(org.json.JSONObject):org.json.JSONObject");
    }

    public void onFpsPerformanceLevel(int i) {
        if (i == -1) {
            BmfVideoDenoiseFilter bmfVideoDenoiseFilter = this.mVideoDenoiseFilter;
            if (bmfVideoDenoiseFilter != null && bmfVideoDenoiseFilter.enable()) {
                this.mVideoDenoiseFilter.enable(false, 2);
                return;
            }
            BmfNoiseEvaluateFilter bmfNoiseEvaluateFilter = this.mNoiseEvaluateFilter;
            if (bmfNoiseEvaluateFilter != null && bmfNoiseEvaluateFilter.enable()) {
                this.mNoiseEvaluateFilter.enable(false);
                return;
            }
            BmfBrightenFilter bmfBrightenFilter = this.mBrightenFilter;
            if (bmfBrightenFilter == null || !bmfBrightenFilter.enable()) {
                return;
            }
            this.mBrightenFilter.enable(false);
            return;
        }
        if (i < -1) {
            BmfVideoDenoiseFilter bmfVideoDenoiseFilter2 = this.mVideoDenoiseFilter;
            if (bmfVideoDenoiseFilter2 != null && bmfVideoDenoiseFilter2.enable()) {
                this.mVideoDenoiseFilter.enable(false, 2);
            }
            BmfNoiseEvaluateFilter bmfNoiseEvaluateFilter2 = this.mNoiseEvaluateFilter;
            if (bmfNoiseEvaluateFilter2 != null && bmfNoiseEvaluateFilter2.enable()) {
                this.mNoiseEvaluateFilter.enable(false);
            }
            BmfBrightenFilter bmfBrightenFilter2 = this.mBrightenFilter;
            if (bmfBrightenFilter2 == null || !bmfBrightenFilter2.enable()) {
                return;
            }
            this.mBrightenFilter.enable(false);
            return;
        }
        if (i <= 0) {
            return;
        }
        BmfBrightenFilter bmfBrightenFilter3 = this.mBrightenFilter;
        if (bmfBrightenFilter3 != null && !bmfBrightenFilter3.enable()) {
            this.mBrightenFilter.enable(true);
            return;
        }
        BmfNoiseEvaluateFilter bmfNoiseEvaluateFilter3 = this.mNoiseEvaluateFilter;
        if (bmfNoiseEvaluateFilter3 != null && !bmfNoiseEvaluateFilter3.enable()) {
            this.mNoiseEvaluateFilter.enable(true);
            return;
        }
        BmfVideoDenoiseFilter bmfVideoDenoiseFilter3 = this.mVideoDenoiseFilter;
        if (bmfVideoDenoiseFilter3 == null || bmfVideoDenoiseFilter3.enable()) {
            return;
        }
        this.mVideoDenoiseFilter.enable(true, 2);
    }

    public void enableVideoDenoise(boolean z, int i) {
        BmfVideoDenoiseFilter bmfVideoDenoiseFilter = this.mVideoDenoiseFilter;
        if (bmfVideoDenoiseFilter != null) {
            bmfVideoDenoiseFilter.enable(z, i);
        }
    }

    /* renamed from: initColorHistFilter, reason: merged with bridge method [inline-methods] */
    public void lambda$initColorHistFilter$3(final JSONObject jSONObject, final BmfColorHistFilter.ResultCallback resultCallback) {
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.mHandler.getLooper())) {
            this.mHandler.post(new Runnable() { // from class: X.0Odb
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$initColorHistFilter$3(jSONObject, resultCallback);
                }
            });
        } else if (this.mColorHistFilter == null) {
            this.mColorHistFilter = BmfColorHistFilter.Create(jSONObject, resultCallback);
        }
    }

    public void VQScoreProcess(int i, int i2, int i3) {
        BmfVQScoreFilter bmfVQScoreFilter = this.mVQScoreFilter;
        if (bmfVQScoreFilter != null) {
            bmfVQScoreFilter.process(i, i2, i3);
        }
    }

    /* renamed from: initAutoBrightenFilter, reason: merged with bridge method [inline-methods] */
    public void lambda$initAutoBrightenFilter$0(final Context context, final JSONObject jSONObject, final BmfBrightenFilter.Listener listener) {
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.mHandler.getLooper())) {
            this.mHandler.post(new Runnable() { // from class: X.0Odd
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$initAutoBrightenFilter$0(context, jSONObject, listener);
                }
            });
        } else if (this.mBrightenFilter == null) {
            this.mBrightenFilter = BmfBrightenFilter.Create(context, jSONObject, listener);
        }
    }

    /* renamed from: initNoiseEvaluateFilter, reason: merged with bridge method [inline-methods] */
    public void lambda$initNoiseEvaluateFilter$1(final Context context, final JSONObject jSONObject, final Handler handler) {
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.mHandler.getLooper())) {
            this.mHandler.post(new Runnable() { // from class: X.0Oda
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$initNoiseEvaluateFilter$1(context, jSONObject, handler);
                }
            });
        } else if (this.mNoiseEvaluateFilter == null) {
            this.mNoiseEvaluateFilter = BmfNoiseEvaluateFilter.Create(context, jSONObject, handler, this.mHandler);
        }
    }

    /* renamed from: initVQScoreFilter, reason: merged with bridge method [inline-methods] */
    public void lambda$initVQScoreFilter$2(final Context context, final JSONObject jSONObject, final Handler handler) {
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.mHandler.getLooper())) {
            this.mHandler.post(new Runnable() { // from class: X.0OdZ
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$initVQScoreFilter$2(context, jSONObject, handler);
                }
            });
        } else if (this.mVQScoreFilter == null) {
            this.mVQScoreFilter = BmfVQScoreFilter.Create(context, jSONObject, handler, this.mHandler);
        }
    }

    /* renamed from: initVideoDenoiseFilter, reason: merged with bridge method [inline-methods] */
    public void lambda$initVideoDenoiseFilter$4(final Context context, final JSONObject jSONObject, final BmfVideoDenoiseFilter.Callback callback) {
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.mHandler.getLooper())) {
            this.mHandler.post(new Runnable() { // from class: X.0Odc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$initVideoDenoiseFilter$4(context, jSONObject, callback);
                }
            });
        } else if (this.mVideoDenoiseFilter == null) {
            this.mVideoDenoiseFilter = BmfVideoDenoiseFilter.Create(context, jSONObject, callback);
        }
    }
}
