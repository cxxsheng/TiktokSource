package com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video;

import X.C0XNL;
import X.C357840Dtj;
import X.InterfaceC1651506Ry;
import X.InterfaceC332890Cua;
import X.InterfaceC332930Cue;
import X.RunnableC332900Cub;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoAutoPlayController;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video.VideoCoverLayout;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video.VideoProgressTextLayout;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class VideoCoverLayout extends FrameLayout {
    public static final int n = C357840Dtj.LIZ(60);
    public static final int o = C357840Dtj.LIZ(110);
    public final InterfaceC332890Cua a;
    public final Paint b;
    public final RectF c;
    public float d;
    public int e;
    public final VideoProgressTextLayout f;
    public final VideoButtonLayout g;
    public boolean h;
    public boolean i;
    public final RunnableC332900Cub j;
    public final VideoProgressBar k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7069m;

    public static /* synthetic */ void getHideButtonAction$annotations() {
    }

    public final void LIZ() {
        if (ViewCompat.isAttachedToWindow(this)) {
            HeadVideoAutoPlayController headVideoAutoPlayController = HeadVideoAutoPlayController.LIZ;
            if (!HeadVideoAutoPlayController.LJI) {
                TimonTransmit.android_view_View_postDelayed(this, this.j, 200L);
            }
        } else {
            HeadVideoAutoPlayController headVideoAutoPlayController2 = HeadVideoAutoPlayController.LIZ;
            if (!HeadVideoAutoPlayController.LJI) {
                this.j.run();
            }
        }
        setPlayState(false);
    }

    public final void LIZJ() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.j);
        VideoButtonLayout videoButtonLayout = this.g;
        videoButtonLayout.setVisibility(0);
        videoButtonLayout.setAlpha(1.0f);
        this.k.setVisibility(0);
        this.f.setVisibility(0);
        setPlayState(true);
        if (!this.l) {
            this.l = true;
            this.a.LJFF(this.i);
            this.a.LJ(this.h);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f7069m && this.a.LJI() && ECSettingKeys.getEC_PDP_TRY_FIX_HEAD_COVER()) {
            this.f7069m = true;
            Lazy lazy = UIUtils.LIZ;
            UIUtils.LJ(this, false, AFLambdaS359S0000000_7.get$arr$(136));
        }
    }

    public final void setAudioState(boolean z) {
        this.g.setAudioState(z);
        this.i = z;
    }

    public final void setPlayState(boolean z) {
        this.g.setPlayState(z);
        this.h = z;
    }

    public final void setTotalDuration(long j) {
        this.e = (int) (j / 1000);
    }

    public final void LIZIZ(boolean z) {
        HeadVideoAutoPlayController headVideoAutoPlayController = HeadVideoAutoPlayController.LIZ;
        if (!HeadVideoAutoPlayController.LJI || z) {
            ExtensionsKt.gone(this.g);
        }
        ExtensionsKt.gone(this.k);
        this.k.LIZJ(0.0f);
        ExtensionsKt.gone(this.f);
        setPlayState(false);
    }

    public final void setProgress(float f) {
        VideoProgressBar videoProgressBar = this.k;
        videoProgressBar.getClass();
        videoProgressBar.c = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(f, 1.0f), 0.0f);
        videoProgressBar.invalidate();
        if (!this.h && this.a.isPlaying()) {
            LIZJ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = o;
        float f = ((i - r1) * this.d) + n;
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        float dp = f + eCDensityUtil.getDp(12);
        if (this.c.height() != dp || this.c.width() != getWidth() || this.c.bottom != getBottom()) {
            float height = getHeight() + eCDensityUtil.getDp(12);
            this.c.set(0.0f, height - dp, getWidth(), height);
            Paint paint = this.b;
            RectF rectF = this.c;
            paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, 0, 520093696, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(this.c, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = true;
        if (this.k.getVisibility() != 0 || !this.k.LIZ(motionEvent)) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.it.vi.VideoCoverLayout", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_item_video_VideoCoverLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCoverLayout(Context context, InterfaceC332890Cua callback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.b = paint;
        this.c = new RectF();
        VideoProgressTextLayout videoProgressTextLayout = new VideoProgressTextLayout(context, null);
        videoProgressTextLayout.setAlpha(0.0f);
        this.f = videoProgressTextLayout;
        InterfaceC1651506Ry interfaceC1651506Ry = new InterfaceC1651506Ry() { // from class: X.0CuZ
            @Override // X.InterfaceC1651506Ry
            public final void LIZ() {
                if (this.LIZ.g.getVisibility() == 0) {
                    this.LIZ.a.LIZLLL(!r0.h);
                }
            }

            @Override // X.InterfaceC1651506Ry
            public final void LIZIZ() {
                if (this.LIZ.g.getVisibility() == 0) {
                    this.LIZ.a.LJII(!r0.i);
                }
            }
        };
        VideoButtonLayout videoButtonLayout = new VideoButtonLayout(context, null);
        videoButtonLayout.setCallback(interfaceC1651506Ry);
        this.g = videoButtonLayout;
        this.i = true;
        this.j = new RunnableC332900Cub(this);
        VideoProgressBar videoProgressBar = new VideoProgressBar(context, null);
        videoProgressBar.j = new InterfaceC332930Cue() { // from class: X.0CuY
            @Override // X.InterfaceC332930Cue
            public final void LIZIZ() {
                VideoCoverLayout videoCoverLayout = this.LIZ;
                videoCoverLayout.a.LIZ();
                if (videoCoverLayout.h || HeadVideoAutoPlayController.LJI) {
                    C337470D4s.LJIIIZ(videoCoverLayout.g);
                }
            }

            @Override // X.InterfaceC332930Cue
            public final void LIZ() {
                VideoCoverLayout videoCoverLayout = this.LIZ;
                videoCoverLayout.a.LIZIZ();
                videoCoverLayout.j.run();
                float dragProgress = videoCoverLayout.k.getDragProgress();
                VideoProgressTextLayout videoProgressTextLayout2 = videoCoverLayout.f;
                int i = videoCoverLayout.e;
                videoProgressTextLayout2.a.setText(VideoProgressTextLayout.LIZ((int) (dragProgress * i)));
                videoProgressTextLayout2.b.setText(VideoProgressTextLayout.LIZ(i));
            }

            @Override // X.InterfaceC332930Cue
            public final void LIZJ(float f) {
                this.LIZ.a.LIZJ(f);
            }

            @Override // X.InterfaceC332930Cue
            public final void LJ(float f) {
                VideoCoverLayout videoCoverLayout = this.LIZ;
                videoCoverLayout.d = f;
                videoCoverLayout.f.setAlpha(f);
                this.LIZ.invalidate();
            }

            @Override // X.InterfaceC332930Cue
            public final void LIZLLL(float f) {
                VideoCoverLayout videoCoverLayout = this.LIZ;
                VideoProgressTextLayout videoProgressTextLayout2 = videoCoverLayout.f;
                int i = videoCoverLayout.e;
                videoProgressTextLayout2.a.setText(VideoProgressTextLayout.LIZ((int) (f * i)));
                videoProgressTextLayout2.b.setText(VideoProgressTextLayout.LIZ(i));
            }
        };
        videoProgressBar.k = false;
        this.k = videoProgressBar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = C357840Dtj.LIZ(12);
        layoutParams.bottomMargin = C357840Dtj.LIZ(8);
        layoutParams.rightMargin = C357840Dtj.LIZ(12);
        layoutParams.gravity = 80;
        addView(videoProgressBar, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = C357840Dtj.LIZ(36);
        addView(videoProgressTextLayout, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = C357840Dtj.LIZ(3);
        layoutParams3.bottomMargin = C357840Dtj.LIZ(16);
        layoutParams3.gravity = 80;
        addView(videoButtonLayout, layoutParams3);
        setClipChildren(false);
        LIZIZ(true);
    }
}
