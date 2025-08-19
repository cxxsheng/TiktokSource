package com.bytedance.bdturing.livedetect.view;

import X.C01ZZ;
import X.C0QF1;
import X.C0WBQ;
import X.C0WLB;
import X.C0WM3;
import X.C0WMA;
import X.C0WMB;
import X.C0WMD;
import X.C0WMF;
import X.C0WMG;
import X.C0XNL;
import X.C1774340wAH;
import X.C1774350wAI;
import X.C826210WMm;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.livedetect.LiveDetectService;
import com.bytedance.bdturing.livedetect.TuringLiveDetectActivity;
import com.bytedance.bdturing.livedetect.camera.ImageDataWrapper;
import com.bytedance.bdturing.livedetect.pty.TuringPTYManager;
import com.bytedance.bdturing.livedetect.view.DetectDebugView;
import com.bytedance.bdturing.livedetect.view.LiveDetectMaskView;
import com.bytedance.bdturing.livedetect.view.LiveDetectView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class LiveDetectView extends FrameLayout implements TextureView.SurfaceTextureListener, C0WMF, C0QF1 {
    public AutoFixTextureView a;
    public C1774350wAI b;
    public TransmitHandler c;
    public final AtomicInteger d;
    public final float e;
    public C0WMA f;
    public LiveDetectMaskView g;
    public DetectDebugView h;
    public C0WM3 i;
    public C0QF1 j;
    public List<C0WLB> k;
    public JSONArray l;

    /* renamed from: m, reason: collision with root package name */
    public String f7457m;
    public boolean n;
    public PTYTaskData o;
    public C0WMB p;
    public long q;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJFF();
    }

    public final void LJI() {
        try {
            List<C0WLB> list = this.k;
            if (list != null && list.size() > 0) {
                EventReport.LJJIIJ(this.k, this.n, this.o, LiveDetectService.getInstance().getRequest());
                this.k = null;
                this.o = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.v.LiveDetectView", "reportDetectRecord", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJFF() {
        C0WM3 c0wm3 = this.i;
        if (c0wm3 != null) {
            c0wm3.cancel();
        }
        LJIIIIZZ();
        this.f = null;
        C1774350wAI c1774350wAI = this.b;
        if (c1774350wAI != null) {
            c1774350wAI.LJIIIIZZ();
            c1774350wAI.LIZ = null;
            c1774350wAI.LIZJ = null;
            C1774340wAH c1774340wAH = c1774350wAI.LJIIJ;
            if (c1774340wAH != null) {
                c1774340wAH.LIZJ();
                c1774350wAI.LJIIJ = null;
            }
            c1774350wAI.LJIIJJI = null;
            C0WMG.LIZIZ().LIZ();
            this.b = null;
        }
        TransmitHandler transmitHandler = this.c;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            this.c = null;
        }
        LJI();
        TuringPTYManager turingPTYManagerLIZIZ = TuringPTYManager.LIZIZ();
        turingPTYManagerLIZIZ.LJ.set(false);
        turingPTYManagerLIZIZ.LJFF.set(false);
        turingPTYManagerLIZIZ.LIZJ = null;
    }

    public final void LJII() {
        boolean z;
        AtomicBoolean atomicBoolean = TuringPTYManager.LIZIZ().LIZLLL;
        if (atomicBoolean != null) {
            z = atomicBoolean.get();
        } else {
            z = false;
        }
        this.n = z;
        if (this.d.get() == 2) {
            return;
        }
        if (!this.a.isAvailable()) {
            this.d.set(1);
            return;
        }
        C0WM3 c0wm3 = this.i;
        if (c0wm3 != null) {
            CallbackContextCarrier.captureAndSet(c0wm3);
            c0wm3.start();
        }
        this.g.LIZ();
        LiveDetectMaskView liveDetectMaskView = this.g;
        int i = liveDetectMaskView.f7455m;
        Paint paint = liveDetectMaskView.c;
        if (paint != null && paint.getColor() != i) {
            liveDetectMaskView.c.setColor(i);
            liveDetectMaskView.postInvalidate();
        }
        this.d.set(2);
        LIZJ(this.d.get());
        this.k = new ArrayList();
        this.b.LJI();
    }

    public final void LJIIIIZZ() {
        if (this.d.get() != 2) {
            return;
        }
        this.d.set(3);
        ValueAnimator valueAnimator = this.g.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        C0WM3 c0wm3 = this.i;
        if (c0wm3 != null) {
            c0wm3.cancel();
        }
        LIZJ(this.d.get());
        this.b.LJIIIIZZ();
        LJI();
        try {
            JSONArray jSONArray = this.l;
            if (jSONArray != null && jSONArray.length() > 0) {
                EventReport.LJIILL(30003, LiveDetectService.getInstance().getRequest(), this.l.toString());
                this.l = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.v.LiveDetectView", "reportPtyErrorInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setBoxStateListener(C0QF1 c0qf1) {
        this.j = c0qf1;
    }

    public void setDebugInfoCallBack(C0WMB c0wmb) {
        this.p = c0wmb;
    }

    public void setDetectStateCallBack(C0WMA c0wma) {
        this.f = c0wma;
    }

    @Override // X.C0QF1
    public final void LIZ(Rect rect) {
        C0QF1 c0qf1 = this.j;
        if (c0qf1 != null) {
            c0qf1.LIZ(rect);
        }
    }

    public final void LIZJ(int i) {
        if (this.f == null) {
            return;
        }
        final int i2 = 2;
        if (i != 2) {
            if (i != 3) {
                i2 = 0;
            }
        } else {
            i2 = 1;
        }
        this.c.post(new Runnable(i2) { // from class: X.0WME
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0WMA c0wma = this.a.f;
                if (c0wma != null) {
                    c0wma.getClass();
                }
            }
        });
    }

    public void setDetectResult(boolean z) {
        int i;
        LiveDetectMaskView liveDetectMaskView = this.g;
        if (z) {
            i = 3;
        } else {
            i = 0;
        }
        if (liveDetectMaskView.r != i) {
            liveDetectMaskView.r = i;
            liveDetectMaskView.postInvalidate();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0WM3] */
    public void setDetectTimeOut(final long j) {
        if (j <= 0) {
            return;
        }
        this.i = new CountDownTimer(j) { // from class: X.0WM3
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    C0WMA c0wma = this.LIZIZ.f;
                    if (c0wma != null) {
                        C0WM9 c0wm9 = (C0WM9) c0wma;
                        TuringLiveDetectActivity turingLiveDetectActivity = c0wm9.LIZ;
                        turingLiveDetectActivity.h4("");
                        turingLiveDetectActivity.r = true;
                        turingLiveDetectActivity.f.LJIIIIZZ();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        TuringLiveDetectActivity turingLiveDetectActivity2 = c0wm9.LIZ;
                        EventReport.LIZIZ(false, jCurrentTimeMillis - turingLiveDetectActivity2.s, "timeOut", turingLiveDetectActivity2.v);
                        c0wm9.LIZ.d4(null);
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j2) {
                if (((int) (j2 / 1000)) == ((int) (j * 0.4f)) / 1000) {
                    LiveDetectMaskView liveDetectMaskView = this.LIZIZ.g;
                    int i = liveDetectMaskView.n;
                    Paint paint = liveDetectMaskView.c;
                    if (paint != null && paint.getColor() != i) {
                        liveDetectMaskView.c.setColor(i);
                        liveDetectMaskView.postInvalidate();
                    }
                }
            }
        };
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.v.LiveDetectView", "com_bytedance_bdturing_livedetect_view_LiveDetectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size > 720) {
            size = OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) ((size * 1.0f) / this.e), 1073741824));
    }

    public LiveDetectView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        this.d = new AtomicInteger(0);
        this.f = null;
        this.k = new ArrayList();
        this.p = null;
        this.q = 0L;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d43c6, this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040f34});
        this.e = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        this.a = (AutoFixTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1h__res_0x7f0ab30a);
        C1774350wAI c1774350wAI = new C1774350wAI((Activity) getContext(), this.a);
        this.b = c1774350wAI;
        c1774350wAI.LJIIJJI = this;
        this.a.setSurfaceTextureListener(this);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "LiveDetectView_init_mUiHandler");
        this.c = transmitHandler;
        this.g = (LiveDetectMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1h9_res_0x7f0ab309);
        this.h = (DetectDebugView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1h8_res_0x7f0ab308);
        this.g.setBoxStateListener(this);
        LiveDetectMaskView liveDetectMaskView = this.g;
        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
        liveDetectMaskView.setDebugMode(bdTuringConfig != null ? bdTuringConfig.isLiveDebugMode() : false);
    }

    public final void LIZLLL(final ImageDataWrapper imageDataWrapper, final JSONObject jSONObject) throws JSONException, InterruptedException {
        final ArrayList<Float> boxRectInfo;
        long byteCount;
        long width;
        if (this.d.get() != 2) {
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        LiveDetectMaskView liveDetectMaskView = this.g;
        if (liveDetectMaskView != null) {
            boxRectInfo = liveDetectMaskView.getBoxRectInfo();
        } else {
            boxRectInfo = null;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap bitmap = imageDataWrapper.bitmap;
        final C0WLB c0wlb = new C0WLB();
        long height = 0;
        if (bitmap != null) {
            byteCount = bitmap.getByteCount();
        } else {
            byteCount = 0;
        }
        c0wlb.LJI = byteCount;
        if (bitmap != null) {
            width = bitmap.getWidth();
        } else {
            width = 0;
        }
        c0wlb.LJ = width;
        if (bitmap != null) {
            height = bitmap.getHeight();
        }
        c0wlb.LJFF = height;
        c0wlb.LIZLLL = jSONObject.optLong("convert_camera_data_time_use");
        TuringPTYManager.LIZIZ().LIZJ(bitmap, boxRectInfo, new PTYTaskResultCallback() { // from class: com.bytedance.bdturing.livedetect.view.LiveDetectView.2
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                TransmitHandler transmitHandler;
                try {
                    try {
                        LiveDetectView.this.LJ(z, pTYError, pTYTaskData, pTYPackageInfo);
                        final C0WMD c0wmdLIZ = C826210WMm.LIZ(pTYTaskData, boxRectInfo);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        LiveDetectView.this.o = pTYTaskData;
                        if (pTYTaskData != null && pTYTaskData.getParams() != null) {
                            LiveDetectView.this.o.getParams().put("ts", jCurrentTimeMillis2);
                        }
                        if (c0wmdLIZ != null) {
                            c0wmdLIZ.LIZLLL = imageDataWrapper;
                            C0WLB c0wlb2 = c0wlb;
                            c0wlb2.LIZIZ = jCurrentTimeMillis2;
                            c0wlb2.LIZ = c0wmdLIZ.LJ;
                            c0wlb2.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
                            final LiveDetectView liveDetectView = LiveDetectView.this;
                            if (liveDetectView.f != null && (transmitHandler = liveDetectView.c) != null) {
                                transmitHandler.post(new Runnable() { // from class: X.0WLt
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        LiveDetectView liveDetectView2 = liveDetectView;
                                        if (liveDetectView2.f != null && liveDetectView2.d.get() == 2) {
                                            C0WMA c0wma = liveDetectView.f;
                                            C0WMD c0wmd = c0wmdLIZ;
                                            TuringLiveDetectActivity turingLiveDetectActivity = ((C0WM9) c0wma).LIZ;
                                            if (c0wmd != null) {
                                                turingLiveDetectActivity.h4((String) ((HashMap) turingLiveDetectActivity.k).get(Integer.valueOf(c0wmd.LJ)));
                                                if (c0wmd.LJ == 0) {
                                                    EventReport.LIZIZ(true, System.currentTimeMillis() - turingLiveDetectActivity.s, "", turingLiveDetectActivity.v);
                                                    turingLiveDetectActivity.h4("");
                                                    turingLiveDetectActivity.r = true;
                                                    turingLiveDetectActivity.f.LJIIIIZZ();
                                                    TimonTransmit.android_app_Activity_runOnUiThread(turingLiveDetectActivity, new C0WJS(turingLiveDetectActivity));
                                                    turingLiveDetectActivity.g.setText(R.string.__res_0x7f11b41f);
                                                    LiveDetectService.getInstance().verify(turingLiveDetectActivity.n, turingLiveDetectActivity.o, turingLiveDetectActivity.p, c0wmd, turingLiveDetectActivity.x);
                                                    return;
                                                }
                                                return;
                                            }
                                            turingLiveDetectActivity.getClass();
                                        }
                                    }
                                });
                            }
                        }
                        LiveDetectView.this.getClass();
                        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
                        if (bdTuringConfig != null && bdTuringConfig.isLiveDebugMode()) {
                            C01ZZ.LIZIZ("pty_time_use", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), jSONObject);
                            if (c0wmdLIZ != null) {
                                C01ZZ.LIZIZ("status", Integer.valueOf(c0wmdLIZ.LJ), jSONObject);
                                C01ZZ.LIZIZ("debugInfo", c0wmdLIZ.LJFF, jSONObject);
                            }
                            final LiveDetectView liveDetectView2 = LiveDetectView.this;
                            if (c0wmdLIZ != null) {
                                liveDetectView2.c.post(new Runnable() { // from class: X.0WMC
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C0WMD c0wmd = c0wmdLIZ;
                                        if (c0wmd != null) {
                                            DetectDebugView detectDebugView = liveDetectView2.h;
                                            List<List<PointF>> list = c0wmd.LIZ;
                                            List<RectF> list2 = c0wmd.LIZIZ;
                                            detectDebugView.c = list;
                                            detectDebugView.d = list2;
                                            detectDebugView.postInvalidate();
                                        }
                                    }
                                });
                            } else {
                                liveDetectView2.getClass();
                            }
                            LiveDetectView.this.LIZIZ(z, pTYError, pTYTaskData, jSONObject);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.v.LiveDetectView$2", "ores", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } finally {
                    countDownLatch.countDown();
                }
            }
        });
        try {
            countDownLatch.await();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("====>recordResult:");
            sb.append(c0wlb);
            StringBuilderCache.release(sb);
            List<C0WLB> list = this.k;
            if (list != null && ((ArrayList) list).size() < 200) {
                ((ArrayList) this.k).add(c0wlb);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.v.LiveDetectView", "onFrameData", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (1 == this.d.get()) {
            LJII();
        }
    }

    public final void LIZIZ(final boolean z, final PTYError pTYError, final PTYTaskData pTYTaskData, final JSONObject jSONObject) {
        if ((jSONObject == null || jSONObject.optInt("status", -1) != 0) && System.currentTimeMillis() - this.q < 100) {
            return;
        }
        this.q = System.currentTimeMillis();
        TransmitHandler transmitHandler = this.c;
        if (transmitHandler != null) {
            transmitHandler.post(new Runnable() { // from class: X.0WLw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("success", z);
                        jSONObject2.put("ptyError", pTYError);
                        jSONObject2.put("outputData", pTYTaskData);
                        jSONObject2.put("convert_camera_data_time_use", jSONObject.optLong("convert_camera_data_time_use"));
                        jSONObject2.put("pty_time_use", jSONObject.optLong("pty_time_use"));
                        jSONObject2.put("status", jSONObject.optInt("status", -1));
                        jSONObject2.put("debugInfo", jSONObject.optString("debugInfo", ""));
                        C0WMB c0wmb = this.e.p;
                        if (c0wmb != null) {
                            ((C826040WLv) c0wmb).LIZ(jSONObject2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.v.LiveDetectView$6", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        }
    }

    public final void LJ(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) throws JSONException {
        String string;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (!z || pTYError != null) {
            try {
                JSONArray jSONArray = this.l;
                if (jSONArray != null && jSONArray.length() > 30) {
                    return;
                }
                String string2 = "";
                if (pTYError == null) {
                    string = "";
                } else {
                    string = pTYError.toString();
                }
                String str = this.f7457m;
                if (str != null && str.equals(string)) {
                    return;
                }
                this.f7457m = string;
                if (this.l == null) {
                    this.l = new JSONArray();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", z);
                if (string.length() > 1024) {
                    string = string.substring(0, 1024);
                }
                jSONObject.put("ptyError", string);
                if (pTYTaskData == null || pTYTaskData.getParams() == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(pTYTaskData.getParams());
                    if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() > 1024) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.substring(0, 1024);
                    }
                }
                jSONObject.put("outputData", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                if (pTYPackageInfo != null) {
                    string2 = pTYPackageInfo.toString();
                    if (string2.length() > 1024) {
                        string2 = string2.substring(0, 1024);
                    }
                }
                jSONObject.put("ptyPackageInfo", string2);
                this.l.put(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.v.LiveDetectView", "recordPTYErrorInfo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
