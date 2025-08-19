package com.ss.android.ugc.aweme.dsp.luna;

import X.C0XNL;
import X.C12OM;
import X.C12P2;
import X.C1900440zRf;
import X.C19815012Xx;
import X.C2196411Aqy;
import X.InterfaceC19791812Oz;
import X.InterfaceC2192861AlF;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.luna.ProgressLayout;
import defpackage.v2;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS615S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes35.dex */
public final class ProgressLayout extends FrameLayout implements InterfaceC2192861AlF {
    public float a;
    public int b;
    public final RectF c;
    public final RectF d;
    public C2196411Aqy e;
    public AnimatorSet f;
    public View g;
    public LifecycleOwner h;
    public Function2<? super Float, ? super Float, Unit> i;
    public int j;
    public boolean k;
    public final Paint l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f9596m;

    @Override // X.InterfaceC2192861AlF
    public final ProgressLayout LJI() {
        return this;
    }

    public void setShowProgressInBg(boolean z) {
    }

    public LifecycleOwner getLifecycleOwner() {
        return this.h;
    }

    public int getRealProgress() {
        return this.b;
    }

    public float getVisualProgress() {
        return this.a;
    }

    @Override // X.InterfaceC19862312gk
    public final void LIZLLL() {
        String str = C12P2.LIZ;
        C12P2.LIZ(this, new InterfaceC19791812Oz() { // from class: X.12Y9
            public final LifecycleOwner a;

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final String getNotifyProcessName() {
                return "";
            }

            @Override // X.InterfaceC19791812Oz, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final boolean installIntercept(boolean z) {
                return false;
            }

            @Override // X.InterfaceC19791812Oz, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppInstallError(int i, String str2, String str3, String str4) {
            }

            @Override // X.InterfaceC19791812Oz, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppInstalled(Context context, String str2) {
            }

            @Override // X.InterfaceC19791812Oz
            public final LifecycleOwner getLifecycleOwner() {
                return this.a;
            }

            @Override // X.InterfaceC19791812Oz, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppDownloadCancel(DownloadInfo downloadInfo) {
                this.b.setShowProgressInBg(false);
            }

            {
                this.a = this.b.getLifecycleOwner();
            }

            @Override // X.InterfaceC19791812Oz, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public void onAppDownloadEvent(int i, String str2, int i2, long j) {
                C12PI.onAppDownloadEvent(this, i, str2, i2, j);
            }
        });
        C12P2.LIZIZ(this, new C12OM() { // from class: X.12YA
            public final LifecycleOwner a;

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstStart(DownloadInfo downloadInfo) {
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstSuccess(DownloadInfo downloadInfo) {
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // X.C12OM
            public final LifecycleOwner getLifecycleOwner() {
                return this.a;
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                this.b.setShowProgressInBg(false);
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                this.b.setShowProgressInBg(false);
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                this.b.setShowProgressInBg(false);
            }

            {
                this.a = this.b.getLifecycleOwner();
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) {
                int realProgress;
                this.b.setShowProgressInBg(true);
                ProgressLayout progressLayout = this.b;
                if (downloadInfo != null) {
                    realProgress = downloadInfo.getDownloadProcess();
                } else {
                    realProgress = progressLayout.getRealProgress();
                }
                progressLayout.setProgress(realProgress);
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                AnimatorSet animatorSet = this.b.f;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (downloadInfo != null) {
                    this.b.setProgress(downloadInfo.getDownloadProcess());
                }
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                this.b.setShowProgressInBg(true);
                if (downloadInfo != null) {
                    this.b.setProgress(downloadInfo.getDownloadProcess());
                }
            }

            @Override // X.C12OM
            public final void dr(int i) {
                if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4, 2}).contains(Integer.valueOf(i))) {
                    this.b.k = true;
                }
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                this.b.setShowProgressInBg(false);
            }
        });
    }

    public void setProgressRectRadius(int i) {
        this.j = i;
    }

    public final void setVisualProgressUpdateListener(Function2<? super Float, ? super Float, Unit> function2) {
        this.i = function2;
    }

    public void setBarBackgroundColor(int i) {
        this.f9596m.setColor(i);
    }

    public void setIndicatorColor(int i) {
        this.l.setColor(i);
    }

    @Override // X.InterfaceC2192861AlF
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.h = lifecycleOwner;
    }

    public void setProgress(int i) {
        this.b = i;
        setVisualProgress(i);
        invalidate();
    }

    private final void setVisualProgress(float f) {
        if (this.a == f) {
            return;
        }
        this.a = FakeProgressHandler.LIZIZ(f);
        Function2<? super Float, ? super Float, Unit> function2 = this.i;
        if (function2 != null) {
            function2.invoke(Float.valueOf(f), Float.valueOf(this.a));
        }
    }

    @Override // X.InterfaceC2192861AlF
    public final void LJFF(ILunaDownloadButton iLunaDownloadButton) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        if (iLunaDownloadButton != null && (lifecycleOwner = this.h) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.12YB
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    this.a.setVisualProgressUpdateListener(null);
                }
            });
            setVisualProgressUpdateListener(new ALambdaS615S0200000_39(iLunaDownloadButton, this, 16));
        } else {
            setVisualProgressUpdateListener(null);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.ProgressLayout", "com_ss_android_ugc_aweme_dsp_luna_ProgressLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIIZZ(C2196411Aqy brightConfig) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(brightConfig, "brightConfig");
        if (this.g == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d239a, this, false);
            this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m_v_res_0x7f0a58fb);
            } else {
                imageView = null;
            }
            if (brightConfig.LJFF) {
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f080b94);
                }
            } else if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f080b95);
            }
            addView(this.g);
        }
        this.e = brightConfig;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RectF rectF = this.d;
        RectF rectF2 = this.c;
        float f = rectF2.right * (this.a / 100.0f);
        rectF.right = f;
        int i = this.j;
        float f2 = 2;
        if (f < i * f2) {
            rectF.right = i * f2;
        }
        if (i <= 0) {
            canvas.drawRect(rectF2, this.f9596m);
            canvas.drawRect(this.d, this.l);
        } else {
            canvas.drawRoundRect(rectF2, i, i, this.f9596m);
            RectF rectF3 = this.d;
            int i2 = this.j;
            canvas.drawRoundRect(rectF3, i2, i2, this.l);
        }
        Path path = new Path();
        RectF rectF4 = new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        int i3 = this.j;
        path.addRoundRect(rectF4, i3, i3, Path.Direction.CCW);
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
    }

    @Override // X.InterfaceC2192861AlF
    public void setupGuideSceneStyle(ILunaDownloadButton.GuideSceneStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        switch (C19815012Xx.LIZ[style.ordinal()]) {
            case 1:
                setIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601ae));
                setBarBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0612c4));
                setProgressRectRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                break;
            case 2:
                setIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
                setBarBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060098));
                setProgressRectRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                break;
            case 3:
                setIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601ae));
                setBarBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0612c4));
                setProgressRectRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                break;
            case 4:
                setIndicatorColor(C1900440zRf.LIZ(R.color.__res_0x7f06004e, null));
                setBarBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06004e));
                setProgressRectRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                break;
            case 5:
            case 6:
                setIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06103a));
                setBarBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0612c6));
                setProgressRectRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new RectF();
        this.d = new RectF();
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Paint paint = new Paint();
        paint.setColor(-1333211);
        this.l = paint;
        Paint paint2 = new Paint();
        paint2.setColor(872415231);
        this.f9596m = paint2;
        this.h = ContextExtKt.getLifecycleOwner(context);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        RectF rectF = this.c;
        rectF.top = 0.0f;
        float f = i2;
        rectF.bottom = f;
        rectF.left = 0.0f;
        float f2 = i;
        rectF.right = f2;
        RectF rectF2 = this.d;
        rectF2.top = 0.0f;
        rectF2.bottom = f;
        rectF2.left = 0.0f;
        rectF2.right = f2 * (this.a / 100.0f);
    }
}
