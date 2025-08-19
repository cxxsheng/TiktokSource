package com.ss.android.ugc.aweme.playable.feed.view;

import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.style.ReplacementSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.playable.FeedPlayableModel;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LogView extends LinearLayout {

    /* renamed from: m, reason: collision with root package name */
    public static boolean f11593m = true;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final SpannableStringBuilder l;

    private final TextView getHasReachedThreshold() {
        return (TextView) this.j.getValue();
    }

    private final TextView getPlayableLoadTimeTextView() {
        return (TextView) this.e.getValue();
    }

    private final TextView getPreloadHitTimesLogTextView() {
        return (TextView) this.d.getValue();
    }

    private final TextView getPreloadLogTextView() {
        return (TextView) this.b.getValue();
    }

    private final TextView getPreloadRequestTimesLogTextView() {
        return (TextView) this.c.getValue();
    }

    private final TextView getPrerenderLogTextView() {
        return (TextView) this.a.getValue();
    }

    private final TextView getUrlLoadStatus() {
        return (TextView) this.k.getValue();
    }

    private final TextView getUrlLoadTimeTextView() {
        return (TextView) this.f.getValue();
    }

    private final TextView getVideoPlayDurationTimeTextView() {
        return (TextView) this.g.getValue();
    }

    public final TextView getLogButton() {
        return (TextView) this.i.getValue();
    }

    public final View getLogContainer() {
        return (View) this.h.getValue();
    }

    private final void setPlayableLoadTimeTextView(Long l) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("素材加载耗时：");
        sb.append(l);
        String strRelease = StringBuilderCache.release(sb);
        TextView playableLoadTimeTextView = getPlayableLoadTimeTextView();
        if (playableLoadTimeTextView != null) {
            playableLoadTimeTextView.setText(strRelease);
        }
    }

    private final void setPreloadHitTimesLogTextView(Integer num) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("资源命中次数：");
        sb.append(num);
        String strRelease = StringBuilderCache.release(sb);
        TextView preloadHitTimesLogTextView = getPreloadHitTimesLogTextView();
        if (preloadHitTimesLogTextView != null) {
            preloadHitTimesLogTextView.setText(strRelease);
        }
    }

    private final void setPreloadLogTextView(Boolean bool) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预加载：");
        sb.append(bool);
        String strRelease = StringBuilderCache.release(sb);
        TextView preloadLogTextView = getPreloadLogTextView();
        if (preloadLogTextView != null) {
            preloadLogTextView.setText(strRelease);
        }
    }

    private final void setPreloadRequestTimesLogTextView(Integer num) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("请求次数：");
        sb.append(num);
        String strRelease = StringBuilderCache.release(sb);
        TextView preloadRequestTimesLogTextView = getPreloadRequestTimesLogTextView();
        if (preloadRequestTimesLogTextView != null) {
            preloadRequestTimesLogTextView.setText(strRelease);
        }
    }

    private final void setPrerenderLogTextView(Boolean bool) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预渲染：");
        sb.append(bool);
        String strRelease = StringBuilderCache.release(sb);
        TextView prerenderLogTextView = getPrerenderLogTextView();
        if (prerenderLogTextView != null) {
            prerenderLogTextView.setText(strRelease);
        }
    }

    private final void setUrlLoadTimeTextView(Long l) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("容器加载耗时：");
        sb.append(l);
        String strRelease = StringBuilderCache.release(sb);
        TextView urlLoadTimeTextView = getUrlLoadTimeTextView();
        if (urlLoadTimeTextView != null) {
            urlLoadTimeTextView.setText(strRelease);
        }
    }

    private final void setVideoPlayDurationTimeTextView(Long l) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Loading动画耗时：");
        sb.append(l);
        String strRelease = StringBuilderCache.release(sb);
        TextView videoPlayDurationTimeTextView = getVideoPlayDurationTimeTextView();
        if (videoPlayDurationTimeTextView != null) {
            videoPlayDurationTimeTextView.setText(strRelease);
        }
    }

    public final void setHasReachedThreshold(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("是否到达1300ms：");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        TextView hasReachedThreshold = getHasReachedThreshold();
        if (hasReachedThreshold != null) {
            hasReachedThreshold.setText(strRelease);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.LogView", "com_ss_android_ugc_aweme_playable_feed_view_LogView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(String status) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(status, "status");
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0600f1);
        ReplacementSpan replacementSpan = new ReplacementSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor) { // from class: X.048h
            public final int a;
            public final int b = 8;
            public int c;

            {
                this.a = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
            }

            @Override // android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                Intrinsics.checkNotNullParameter(text, "text");
                int iMeasureText = (int) (paint.measureText(text, i, i2) + (this.b * 2));
                this.c = iMeasureText;
                return iMeasureText;
            }

            @Override // android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(paint, "paint");
                int color = paint.getColor();
                paint.setColor(this.a);
                paint.setAntiAlias(true);
                float f2 = i4;
                RectF rectF = new RectF(f, paint.ascent() + f2, this.c + f, paint.descent() + f2);
                int i6 = this.b;
                canvas.drawRoundRect(rectF, i6, i6, paint);
                paint.setColor(color);
                canvas.drawText(text, i, i2, f + this.b, f2, paint);
            }
        };
        if (this.l.length() == 0) {
            SpannableStringBuilder spannableStringBuilder = this.l;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("事件链(橙色->端上，绿色->SDK)：\n");
            sb.append(status);
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
        } else {
            SpannableStringBuilder spannableStringBuilder2 = this.l;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" -> ");
            sb2.append(status);
            spannableStringBuilder2.append((CharSequence) StringBuilderCache.release(sb2));
        }
        SpannableStringBuilder spannableStringBuilder3 = this.l;
        spannableStringBuilder3.setSpan(replacementSpan, spannableStringBuilder3.length() - status.length(), this.l.length(), 33);
        TextView urlLoadStatus = getUrlLoadStatus();
        if (urlLoadStatus != null) {
            urlLoadStatus.setText(this.l);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 452));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 450));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 451));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 449));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 448));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 454));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 455));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 447));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 446));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 445));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 453));
        this.l = new SpannableStringBuilder("");
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d22c4, this);
        setPrerenderLogTextView(null);
        setPreloadLogTextView(null);
        setPlayableLoadTimeTextView(null);
        setUrlLoadTimeTextView(null);
        setPreloadRequestTimesLogTextView(null);
        setPreloadHitTimesLogTextView(null);
        setVideoPlayDurationTimeTextView(null);
        TextView urlLoadStatus = getUrlLoadStatus();
        if (urlLoadStatus != null) {
            urlLoadStatus.setText("事件链(橙色->端上，绿色->SDK)：");
        }
        TextView logButton = getLogButton();
        if (logButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(logButton, new ACListenerS40S0100000_2(this, 3346));
        }
    }

    public final void LIZIZ(AwemeRawAd awemeRawAd, int i, int i2, long j, long j2, long j3) {
        boolean z;
        FeedPlayableModel feedPlayable;
        Integer prerender;
        boolean z2 = true;
        if (awemeRawAd != null && (feedPlayable = awemeRawAd.getFeedPlayable()) != null && (prerender = feedPlayable.getPrerender()) != null && prerender.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        setPrerenderLogTextView(Boolean.valueOf(z));
        if (awemeRawAd == null || awemeRawAd.getPreloadWeb() != 4) {
            z2 = false;
        }
        setPreloadLogTextView(Boolean.valueOf(z2));
        setPreloadRequestTimesLogTextView(Integer.valueOf(i));
        setPreloadHitTimesLogTextView(Integer.valueOf(i2));
        setPlayableLoadTimeTextView(Long.valueOf(j));
        setUrlLoadTimeTextView(Long.valueOf(j2));
        setVideoPlayDurationTimeTextView(Long.valueOf(j3));
    }
}
