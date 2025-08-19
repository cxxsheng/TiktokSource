package com.ss.android.ugc.aweme.feed.ui.seekbar;

import X.C1675870tbS;
import X.C1679780thl;
import X.C1681650tkm;
import X.C1681790tl0;
import X.C1681800tl1;
import X.C1681810tl2;
import X.C1681820tl3;
import X.C1681870tl8;
import X.C1690690tzM;
import X.C23573095k;
import X.InterfaceC1681720tkt;
import Y.AUListenerS171S0300000_33;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.SeekBarUiLighterAB;
import com.ss.android.ugc.aweme.experiment.SeekBarWeakenAB;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.backgroundplay.MainThreadIdleWorker;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.GlobalSeekBarDrawRegionAB;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.utils.ScrollDetector;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxSeekBarBrandColorAdaptExp;
import com.ss.android.ugc.aweme.longvideonew.SetSystemGestureWhenVC;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class CustomizedUISeekBar extends C1681650tkm implements InterfaceC1681720tkt {
    public static boolean p2 = true;
    public Float A;
    public int B;
    public float C;
    public boolean C1;
    public int D;
    public int E;
    public boolean F;
    public boolean G;
    public final SeekBarState H;
    public boolean H0;
    public String H1;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public final float f10117J;
    public float K;
    public ValueAnimator L;
    public LayerDrawable L0;
    public final Lazy L1;
    public ValueAnimator M;
    public SeekBarAnimateState N;

    /* renamed from: O, reason: collision with root package name */
    public SeekBarAnimateState f10118O;
    public SeekBarAnimateState P;
    public GradientDrawable P0;
    public final Lazy P1;
    public SeekBarAnimateState Q;
    public final int R;
    public final int S;
    public SeekBarAnimateState T;
    public int T1;
    public Animator U;
    public Integer V;
    public Drawable V0;
    public int V1;
    public boolean W;
    public Drawable b1;
    public boolean b2;
    public final Lazy g1;
    public List<Rect> g2;
    public final Lazy p1;
    public final Lazy u1;
    public final Lazy v1;
    public boolean x;
    public final ActivityStack.OnAppBackGroundListener x1;
    public boolean y;
    public final Lazy y1;
    public float z;

    @Override // X.InterfaceC1681720tkt
    public final void LJ() {
    }

    public final SeekBarAnimateState getActiveAnimateState() {
        return this.f10118O;
    }

    public final SeekBarAnimateState getAdsorbingAnimateState() {
        return this.Q;
    }

    public final ActivityStack.OnAppBackGroundListener getAppStatusListener() {
        return this.x1;
    }

    public final Float getCachedProgress() {
        return this.A;
    }

    public final SeekBarAnimateState getCurrentAnimateState() {
        return this.T;
    }

    public final SeekBarAnimateState getDefaultAnimateState() {
        return this.N;
    }

    public final boolean getDisableDragWhenNotShow() {
        return this.G;
    }

    public final float getDp4() {
        return this.C;
    }

    public final SeekBarAnimateState getDraggingAnimateState() {
        return this.P;
    }

    public final boolean getHasTouchDelegate() {
        return this.x;
    }

    public final boolean getInDragMode() {
        return this.C1;
    }

    public final float getLastProgress() {
        return this.z;
    }

    public final int getLastProgressForLog() {
        return this.V1;
    }

    public final boolean getLazyLoadDrawable() {
        return this.W;
    }

    public final int getScreenWidth() {
        return this.B;
    }

    public final String getTouchType() {
        return this.H1;
    }

    public final List<Rect> getUserRect() {
        return this.g2;
    }

    public final Integer getVideoDuration() {
        return this.V;
    }

    public final int getYConstrain() {
        return this.T1;
    }

    @Override // X.InterfaceC1681720tkt
    public final void LJIIIIZZ() {
        this.C1 = true;
        this.H1 = "press";
    }

    @Override // X.InterfaceC1681720tkt
    public Rect getDelegateBound() {
        return getTouchDelegateRect();
    }

    public final SeekBarState.State getPreviousState() {
        return this.H.LIZJ;
    }

    public final SeekBarState.State getState() {
        return this.H.LIZIZ;
    }

    private final Drawable getControlCannotDragThumbDrawable() {
        if (this.W) {
            return getControlCannotDragThumbDrawableA();
        }
        return this.b1;
    }

    private final Drawable getControlPlayProgressDrawable() {
        if (this.W) {
            return getControlPlayProgressDrawableA();
        }
        return this.V0;
    }

    private final ScrollDetector getDetector() {
        return (ScrollDetector) this.L1.getValue();
    }

    private final LayerDrawable getLayerDrawable() {
        if (this.W) {
            return getLayerDrawableA();
        }
        return this.L0;
    }

    private final GradientDrawable getThumbDrawable() {
        if (this.W) {
            return getThumbDrawableA();
        }
        return this.P0;
    }

    private final Rect getTouchDelegateRect() {
        return (Rect) this.P1.getValue();
    }

    private final C1679780thl getVm() {
        return (C1679780thl) this.y1.getValue();
    }

    public final Drawable getControlCannotDragThumbDrawableA() {
        return (Drawable) this.v1.getValue();
    }

    public final Drawable getControlPlayProgressDrawableA() {
        return (Drawable) this.u1.getValue();
    }

    public final LayerDrawable getLayerDrawableA() {
        return (LayerDrawable) this.g1.getValue();
    }

    public final GradientDrawable getThumbDrawableA() {
        return (GradientDrawable) this.p1.getValue();
    }

    private final Aweme getCurrentAweme() {
        MutableLiveData<Aweme> mutableLiveData;
        C1679780thl vm = getVm();
        if (vm != null && (mutableLiveData = vm.a) != null) {
            return mutableLiveData.getValue();
        }
        return null;
    }

    private final SeekBarAnimateState getAdsorbingAnimState() {
        SeekBarAnimateState seekBarAnimateState = this.P;
        int i = seekBarAnimateState.LIZ;
        float f = seekBarAnimateState.LIZIZ;
        float f2 = seekBarAnimateState.LIZJ;
        long j = seekBarAnimateState.LIZLLL;
        int i2 = seekBarAnimateState.LJ;
        int i3 = seekBarAnimateState.LJFF;
        int i4 = seekBarAnimateState.LJI;
        int i5 = seekBarAnimateState.LJII;
        int i6 = seekBarAnimateState.LJIIIIZZ;
        int i7 = seekBarAnimateState.LJIIIZ;
        int i8 = seekBarAnimateState.LJIIJ;
        long j2 = seekBarAnimateState.LJIIJJI;
        int i9 = seekBarAnimateState.LJIIL;
        SeekBarAnimateState.LJJ.getClass();
        return new SeekBarAnimateState(i, f, f2, j, i2, i3, i4, i5, i6, i7, i8, j2, i9, SeekBarAnimateState.LJJL, SeekBarAnimateState.LJJLI, seekBarAnimateState.LJIILL, seekBarAnimateState.LJIILLIIL, seekBarAnimateState.LJIIZILJ, seekBarAnimateState.LJIJ, seekBarAnimateState.LJIJI, 0, 7340032);
    }

    public final void LJIILL() {
        if (this.H0) {
            LayerDrawable layerDrawable = getLayerDrawable();
            if (layerDrawable != null) {
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    if (layerDrawable.getId(i) == this.R) {
                        SeekBarAnimateState seekBarAnimateState = this.T;
                        Drawable drawable = layerDrawable.getDrawable(i);
                        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                        if (this.H0) {
                            int i2 = seekBarAnimateState.LIZ;
                            if (i2 == 0) {
                                drawable.setAlpha(51);
                            } else if (i2 == 1 || seekBarAnimateState.LJIJJ == 1) {
                                drawable.setAlpha(87);
                            }
                        }
                    } else if (layerDrawable.getId(i) == this.S) {
                        SeekBarAnimateState seekBarAnimateState2 = this.T;
                        Drawable drawable2 = layerDrawable.getDrawable(i);
                        Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
                        LIZLLL(seekBarAnimateState2, drawable2);
                    }
                }
                return;
            }
            return;
        }
        LIZJ(this.T);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public final void setCachedProgress(Float f) {
        this.A = f;
    }

    public final void setChapterRepeat(boolean z) {
        this.H0 = z;
    }

    public final void setDisableDragWhenNotShow(boolean z) {
        this.G = z;
    }

    public final void setDp4(float f) {
        this.C = f;
    }

    public final void setHasTouchDelegate(boolean z) {
        this.x = z;
    }

    public final void setInDragMode(boolean z) {
        this.C1 = z;
    }

    public final void setLastProgress(float f) {
        this.z = f;
    }

    public final void setLastProgressForLog(int i) {
        this.V1 = i;
    }

    public final void setLazyLoadDrawable(boolean z) {
        this.W = z;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMax(int i) {
        super.setMax(i);
    }

    public final void setScreenWidth(int i) {
        this.B = i;
    }

    public final void setTracking(boolean z) {
        this.b2 = z;
    }

    public final void setUserRect(List<Rect> list) {
        this.g2 = list;
    }

    public final void setVideoDuration(Integer num) {
        this.V = num;
    }

    @Override // android.view.View
    @Deprecated(message = "no source", replaceWith = @ReplaceWith(expression = "setVisibility(visibility, source)", imports = {}))
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    public final void setYConstrain(int i) {
        this.T1 = i;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setActiveAnimateState(SeekBarAnimateState seekBarAnimateState) {
        Intrinsics.checkNotNullParameter(seekBarAnimateState, "<set-?>");
        this.f10118O = seekBarAnimateState;
    }

    public final void setAdsorbingAnimateState(SeekBarAnimateState seekBarAnimateState) {
        Intrinsics.checkNotNullParameter(seekBarAnimateState, "<set-?>");
        this.Q = seekBarAnimateState;
    }

    public final void setDefaultAnimateState(SeekBarAnimateState seekBarAnimateState) {
        Intrinsics.checkNotNullParameter(seekBarAnimateState, "<set-?>");
        this.N = seekBarAnimateState;
    }

    public final void setDraggingAnimateState(SeekBarAnimateState seekBarAnimateState) {
        Intrinsics.checkNotNullParameter(seekBarAnimateState, "<set-?>");
        this.P = seekBarAnimateState;
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        super.setProgress(i);
        LJIILJJIL(i);
    }

    public final void setTouchType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.H1 = str;
    }

    @Override // X.C1681650tkm
    public final void LIZIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.LIZIZ(event);
        this.A = Float.valueOf((getProgress() / getMax()) * 100);
    }

    public final void LJIIL(boolean z) {
        if (z || this.H.LIZIZ == SeekBarState.State.DRAGGING) {
            super.dispatchTouchEvent(MotionEvent.obtain(SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime(), 3, 0.0f, 0.0f, 0));
        }
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public void setSystemGestureExclusionRects(List<Rect> rects) {
        Intrinsics.checkNotNullParameter(rects, "rects");
        if (!((Boolean) SetSystemGestureWhenVC.LIZ.getValue()).booleanValue() || getVisibility() == 0) {
            super.setSystemGestureExclusionRects(rects);
        }
        this.g2 = rects;
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        Lazy lazy = GlobalSeekBarDrawRegionAB.LIZ;
        if (!((Boolean) GlobalSeekBarDrawRegionAB.LIZ.getValue()).booleanValue()) {
            super.setTranslationZ(f);
        }
    }

    public final void LJI(SeekBarAnimateState seekBarAnimateState) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(seekBarAnimateState.LIZLLL);
        valueAnimatorOfFloat.setInterpolator(seekBarAnimateState.LJIJ);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS171S0300000_33(this.T.LIZ(), seekBarAnimateState, this, 0));
        valueAnimatorOfFloat.start();
        this.U = valueAnimatorOfFloat;
    }

    public final SeekBarAnimateState LJII(Aweme aweme) {
        if (C1675870tbS.LIZ(aweme, this.V)) {
            SeekBarAnimateState.LJJ.getClass();
            return SeekBarAnimateState.LJJIIJ;
        }
        if (aweme != null) {
            if (C1681790tl0.LIZLLL(this.f3636m)) {
                return C1681790tl0.LIZ(aweme);
            }
            if (C1681790tl0.LJ(this.f3636m)) {
                SeekBarAnimateState.LJJ.getClass();
                return SeekBarAnimateState.LJJJJLI;
            }
        }
        if (((C1681870tl8) SeekBarUiLighterAB.LIZIZ.getValue()).LIZJ()) {
            SeekBarAnimateState.LJJ.getClass();
            return SeekBarAnimateState.LJJJIL;
        }
        SeekBarAnimateState.LJJ.getClass();
        return SeekBarAnimateState.LJJJJL;
    }

    public final void LJIIIZ(Context context) {
        this.B = UIUtils.getScreenWidth(context);
        this.C = UIUtils.dip2Px(context, 4.0f);
        if (context != null && (!this.W)) {
            this.V0 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0815dc);
            this.b1 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f081592);
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0815db);
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            this.L0 = (LayerDrawable) drawable;
            Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0815dd);
            Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            this.P0 = (GradientDrawable) drawable2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            r4 = this;
            boolean r0 = com.ss.android.ugc.aweme.video.opt.SeekBarBufferBlockTypeExperiment.LIZ()
            r2 = 0
            if (r0 == 0) goto L4c
            if (r5 == 0) goto L4a
            java.lang.String r1 = r5.getAid()
        Ld:
            com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarAnimateState r0 = r4.N
            java.lang.String r0 = r0.LJIJJLI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarAnimateState r0 = r4.N
            java.lang.String r0 = r0.LJIJJLI
            boolean r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LJIIZILJ(r0)
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarAnimateState r0 = r4.N
            boolean r0 = r0.LJIL
            if (r0 == 0) goto L4c
        L27:
            boolean r0 = r4.f3636m
            com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarAnimateState r0 = X.C1681820tl3.LIZ(r0)
            r4.f10118O = r0
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonService r3 = com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl.LIZJ()
            kotlin.jvm.internal.ALambdaS864S0100000_33 r2 = new kotlin.jvm.internal.ALambdaS864S0100000_33
            r0 = 445(0x1bd, float:6.24E-43)
            r2.<init>(r4, r0)
            kotlin.jvm.internal.ALambdaS864S0100000_33 r1 = new kotlin.jvm.internal.ALambdaS864S0100000_33
            r0 = 446(0x1be, float:6.25E-43)
            r1.<init>(r4, r0)
            java.lang.Object r0 = r3.LJJIFFI(r2, r1)
            com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarAnimateState r0 = (com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarAnimateState) r0
            r4.P = r0
            return
        L4a:
            r1 = r2
            goto Ld
        L4c:
            com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarAnimateState r0 = r4.LJII(r5)
            r4.N = r0
            if (r5 == 0) goto L58
            java.lang.String r2 = r5.getAid()
        L58:
            r0.LJIJJLI = r2
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar.LJIIJJI(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LJIILJJIL(int i) {
        int i2;
        if (i > 200 && (i2 = this.V1) != 0 && !this.b2 && Math.abs(i - i2) > 1000 && (10000 - this.V1) + i > 1000) {
            C1690690tzM.LIZJ().getClass();
            if (DPlayerFeedUtilsKt.LJI().getPlayState().isPlaying()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("last: ");
                sb.append(this.V1);
                sb.append(", now: ");
                sb.append(i);
                sb.append(" \n");
                sb.append(Log.getStackTraceString(new Throwable()));
                CrashlyticsWrapper.log("SeekBarAbnormalLog", StringBuilderCache.release(sb));
            }
        }
        this.V1 = i;
    }

    public final void setProgress(float f) {
        ValueAnimator valueAnimator = this.M;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        this.z = f;
        ValueAnimator valueAnimator2 = this.L;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.L = null;
        if (Build.VERSION.SDK_INT >= 24) {
            setProgress((int) (f * 100.0f), false);
        } else {
            setProgress((int) (f * 100.0f));
        }
        this.D = (int) ((this.B * (f / 100.0f)) + (this.T.LJIILIIL / 2.0f));
        this.E = (getTop() + getBottom()) / 2;
    }

    public final void LIZJ(SeekBarAnimateState style) {
        GradientDrawable gradientDrawable;
        int i;
        Intrinsics.checkNotNullParameter(style, "style");
        setAlpha(style.LIZJ);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i2 = style.LJ;
        marginLayoutParams.leftMargin = i2;
        marginLayoutParams.rightMargin = i2;
        marginLayoutParams.height = style.LJIIIIZZ;
        setPadding(style.LJFF, getPaddingTop(), style.LJI, getPaddingBottom());
        GradientDrawable thumbDrawable = getThumbDrawable();
        if (thumbDrawable != null) {
            thumbDrawable.setColor((int) style.LJIIJJI);
        }
        GradientDrawable thumbDrawable2 = getThumbDrawable();
        if (thumbDrawable2 != null) {
            thumbDrawable2.setAlpha(style.LJIIL);
        }
        GradientDrawable thumbDrawable3 = getThumbDrawable();
        if (thumbDrawable3 != null) {
            thumbDrawable3.setSize(style.LJIILIIL, style.LJIILJJIL);
        }
        GradientDrawable thumbDrawable4 = getThumbDrawable();
        if (thumbDrawable4 != null) {
            setThumbOffset(thumbDrawable4.getIntrinsicWidth() / 2);
        }
        GradientDrawable thumbDrawable5 = getThumbDrawable();
        if (thumbDrawable5 != null) {
            thumbDrawable5.setCornerRadius(style.LJIILL);
        }
        LayerDrawable layerDrawable = getLayerDrawable();
        if (layerDrawable != null) {
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i3 = 0; i3 < numberOfLayers; i3++) {
                if (layerDrawable.getId(i3) == this.R) {
                    layerDrawable.getDrawable(i3).setAlpha(style.LJIIIZ);
                    Drawable drawable = layerDrawable.getDrawable(i3);
                    Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                    long j = style.LJIJI;
                    if (JxSeekBarBrandColorAdaptExp.LIZ()) {
                        drawable.setTint((int) j);
                    }
                    Drawable drawable2 = layerDrawable.getDrawable(i3);
                    Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
                    if (this.H0) {
                        int i4 = style.LIZ;
                        if (i4 == 0) {
                            drawable2.setAlpha(51);
                        } else if (i4 == 1 || style.LJIJJ == 1) {
                            drawable2.setAlpha(87);
                        }
                    }
                } else if (layerDrawable.getId(i3) == this.S) {
                    Drawable drawable3 = layerDrawable.getDrawable(i3);
                    if ((drawable3 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable3) != null) {
                        gradientDrawable.setColor(style.LJIIJ);
                        if (style.LJIIZILJ) {
                            i = 2;
                        } else {
                            i = 0;
                        }
                        gradientDrawable.setStroke(i, 352321535);
                    }
                    Drawable drawable4 = layerDrawable.getDrawable(i3);
                    Intrinsics.checkNotNullExpressionValue(drawable4, "getDrawable(...)");
                    LIZLLL(style, drawable4);
                }
            }
        }
        if (!getThumbPreviewMode()) {
            setTranslationY(style.LJIILLIIL);
        }
        onSizeChanged(getWidth(), getHeight(), getWidth(), getHeight());
        requestLayout();
    }

    public final void LJFF(SeekBarState.Action action) {
        SeekBarState.State state;
        Intrinsics.checkNotNullParameter(action, "action");
        SeekBarState seekBarState = this.H;
        seekBarState.getClass();
        SeekBarState.State state2 = seekBarState.LIZIZ;
        boolean z = true;
        switch (C1681800tl1.LIZIZ[action.ordinal()]) {
            case 1:
                state = SeekBarState.State.FROZEN;
                break;
            case 2:
            case 3:
                state = SeekBarState.State.DEFAULT;
                break;
            case 4:
                if (C1681800tl1.LIZ[seekBarState.LIZIZ.ordinal()] == 1) {
                    state = SeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 5:
                if (C1681800tl1.LIZ[seekBarState.LIZIZ.ordinal()] == 2) {
                    state = SeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 6:
                int i = C1681800tl1.LIZ[seekBarState.LIZIZ.ordinal()];
                if (i != 1 && i != 2) {
                    state = seekBarState.LIZIZ;
                    break;
                } else {
                    state = SeekBarState.State.DRAGGING;
                    break;
                }
            case 7:
                if (C1681800tl1.LIZ[seekBarState.LIZIZ.ordinal()] == 3) {
                    state = SeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 8:
                if (C1681800tl1.LIZ[seekBarState.LIZIZ.ordinal()] == 2) {
                    state = SeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 9:
                if (C1681800tl1.LIZ[seekBarState.LIZIZ.ordinal()] == 2) {
                    state = SeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 10:
                if (C1681800tl1.LIZ[seekBarState.LIZIZ.ordinal()] == 1) {
                    state = SeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 11:
                int i2 = C1681800tl1.LIZ[seekBarState.LIZIZ.ordinal()];
                if (i2 != 1 && i2 != 2) {
                    state = seekBarState.LIZIZ;
                    break;
                } else {
                    state = SeekBarState.State.EXPAND;
                    break;
                }
            case 12:
                if (C1681800tl1.LIZ[seekBarState.LIZIZ.ordinal()] == 4) {
                    state = SeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 13:
                int i3 = C1681800tl1.LIZ[seekBarState.LIZIZ.ordinal()];
                if (i3 != 1 && i3 != 5) {
                    state = seekBarState.LIZIZ;
                    break;
                } else {
                    state = SeekBarState.State.ACTIVE;
                    break;
                }
            case 14:
            case 15:
                state = seekBarState.LIZIZ;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        seekBarState.LIZIZ = state;
        if (action != SeekBarState.Action.VIDEO_CHANGE && action != SeekBarState.Action.ADSORB_PROGRESS && action != SeekBarState.Action.QUIT_ADSORB_PROGRESS) {
            z = false;
        }
        if (state2 != state || z) {
            seekBarState.LIZJ = state2;
            seekBarState.LIZ.invoke(state, action);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00eb  */
    @Override // X.C1681650tkm, androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setProgressWithAnim(float f) {
        float f2;
        int iIntValue;
        final float f3;
        int i;
        ValueAnimator valueAnimator = this.M;
        boolean z = true;
        boolean z2 = false;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        if (f > 100.0f) {
            f2 = 100.0f;
        } else {
            f2 = f;
        }
        Integer num = this.V;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.I;
        if (jCurrentTimeMillis > 500) {
            jCurrentTimeMillis = 300;
        }
        if (iIntValue < 30000 && 1 <= (i = (int) (((100.0f - f) / 100) * iIntValue)) && i < 300) {
            jCurrentTimeMillis = i + 300;
            f2 = 100.0f;
        }
        Pair pair = new Pair(Float.valueOf(f2), Long.valueOf(jCurrentTimeMillis));
        final float fFloatValue = ((Number) pair.getFirst()).floatValue();
        float f4 = this.z;
        if (fFloatValue >= f4) {
            f3 = fFloatValue - f4;
        } else {
            f3 = (100.0f - f4) + fFloatValue;
        }
        if (this.K <= 0.0f) {
            if (this.B <= 0) {
                this.B = DuxUnitExtensionKt.LIZJ(AppContextManager.INSTANCE.getApplicationContext());
            }
            this.K = (this.f10117J * 100.0f) / this.B;
        }
        if (f3 < this.K / 2) {
            return;
        }
        this.I = System.currentTimeMillis();
        if (((Number) pair.getSecond()).longValue() < 50) {
            z = false;
        }
        if (f3 <= 20.0f && f3 >= this.K * 1.5d) {
            z2 = z;
        }
        ValueAnimator valueAnimator2 = this.L;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.L = null;
        if (z2) {
            setProgress((int) (this.z * 100.0f));
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            floatRef.element = this.z;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(((Number) pair.getSecond()).longValue());
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0k9W
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue2 = ((Float) animatedValue).floatValue();
                    float f5 = fFloatValue - (f3 * fFloatValue2);
                    if (f5 < 0.0f) {
                        f5 += 100.0f;
                    }
                    if (fFloatValue2 >= 0.08f) {
                        float f6 = floatRef.element;
                        if (f5 - f6 < this.K && f5 - f6 >= 0.0f) {
                            return;
                        }
                    }
                    this.setProgress((int) (100.0f * f5));
                    floatRef.element = f5;
                }
            });
            this.L = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        } else {
            setProgress((int) (fFloatValue * 100.0f));
        }
        this.z = fFloatValue;
        this.D = (int) ((this.B * (fFloatValue / 100.0f)) + (this.T.LJIILIIL / 2.0f));
        this.E = (getTop() + getBottom()) / 2;
    }

    public CustomizedUISeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // X.InterfaceC1681720tkt
    public final boolean LIZ(String enterMethod, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.ProgressBar
    public final void setProgress(int i, boolean z) {
        super.setProgress(i, z);
        LJIILJJIL(i);
    }

    public final void LIZLLL(SeekBarAnimateState seekBarAnimateState, Drawable drawable) {
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        if (!this.H0) {
            return;
        }
        int i = seekBarAnimateState.LIZ;
        if (i == 0) {
            drawable.setAlpha(20);
            if ((drawable instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) drawable) != null) {
                gradientDrawable2.setColor(-1);
                return;
            }
            return;
        }
        if (i != 1 && seekBarAnimateState.LJIJJ != 1) {
            return;
        }
        drawable.setAlpha(31);
        if (!(drawable instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) drawable) == null) {
            return;
        }
        gradientDrawable.setColor(-1);
    }

    public final void LJIILIIL(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sb.v from(");
        sb.append(getVisibility());
        sb.append(")to(");
        sb.append(i);
        sb.append(")by ");
        sb.append(source);
        CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb));
        super.setVisibility(i);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        List<Rect> list;
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (((Boolean) SetSystemGestureWhenVC.LIZ.getValue()).booleanValue() && (list = this.g2) != null && Build.VERSION.SDK_INT >= 29) {
            if (i == 0) {
                super.setSystemGestureExclusionRects(list);
            } else {
                super.setSystemGestureExclusionRects(CollectionsKt__CollectionsKt.emptyList());
            }
        }
    }

    public final void LJIIJ(SeekBarState.State state, SeekBarState.Action action) {
        float fFloatValue;
        float fFloatValue2;
        Animator animator = this.U;
        if (animator != null) {
            animator.cancel();
        }
        int i = C1681810tl2.LIZIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        Float f = this.A;
                        if (f != null) {
                            fFloatValue2 = f.floatValue();
                        } else {
                            fFloatValue2 = this.z;
                        }
                        setProgress(fFloatValue2);
                        if (C1681810tl2.LIZ[action.ordinal()] == 10) {
                            LJI(this.Q);
                            return;
                        } else {
                            LJI(this.P);
                            return;
                        }
                    }
                    return;
                }
                Float f2 = this.A;
                if (f2 != null) {
                    fFloatValue = f2.floatValue();
                } else {
                    fFloatValue = this.z;
                }
                setProgress(fFloatValue);
                switch (C1681810tl2.LIZ[action.ordinal()]) {
                    case 6:
                        LIZJ(this.f10118O);
                        break;
                    case 7:
                        LIZJ(this.f10118O);
                        break;
                    case 8:
                    case 9:
                        if (((Number) SeekBarWeakenAB.LIZ.getValue()).intValue() == 3 && !getThumbPreviewMode()) {
                            LJFF(SeekBarState.Action.TIMEOUT);
                            break;
                        } else {
                            LJI(this.f10118O);
                            break;
                        }
                        break;
                }
                return;
            }
            int i2 = C1681810tl2.LIZ[action.ordinal()];
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                        setProgressDrawable(getLayerDrawable());
                        setThumb(getThumbDrawable());
                        return;
                    }
                    if (((Number) SeekBarWeakenAB.LIZ.getValue()).intValue() == 3) {
                        if (getPreviousState() == SeekBarState.State.DEFAULT) {
                            return;
                        }
                        LJI(this.N);
                        return;
                    }
                    LJI(this.N);
                    return;
                }
                LIZJ(this.N);
                return;
            }
            setProgressDrawable(getLayerDrawable());
            setThumb(getThumbDrawable());
            SeekBarAnimateState seekBarAnimateState = this.N;
            this.T = seekBarAnimateState;
            LIZJ(seekBarAnimateState);
            return;
        }
        setProgressDrawable(getControlPlayProgressDrawable());
        setPadding(0, C23573095k.LIZLLL(6), 0, C23573095k.LIZLLL(10));
        setThumb(getControlCannotDragThumbDrawable());
    }

    public CustomizedUISeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.G = true;
        this.H = new SeekBarState(new CustomizedUISeekBar$seekBarState$1(this));
        this.f10117J = TypedValue.applyDimension(1, (float) 0.7d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.N = LJII(null);
        this.f10118O = C1681820tl3.LIZ(this.f3636m);
        this.P = (SeekBarAnimateState) PadCommonServiceImpl.LIZJ().LJJIFFI(new ALambdaS864S0100000_33(this, 442), new ALambdaS864S0100000_33(this, 443));
        this.Q = getAdsorbingAnimState();
        this.R = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "progress", "id", "android");
        this.S = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "background", "id", "android");
        this.T = this.N;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.g1 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 444));
        this.p1 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 248));
        this.u1 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 440));
        this.v1 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 439));
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.0tl7
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                final CustomizedUISeekBar customizedUISeekBar = this.a;
                TimonTransmit.android_view_View_post(customizedUISeekBar, new Runnable() { // from class: X.0tl9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        customizedUISeekBar.LJIIL(false);
                    }
                });
            }
        };
        this.x1 = onAppBackGroundListener;
        this.y1 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 266));
        this.H1 = "slide";
        this.L1 = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 441));
        this.P1 = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(408));
        this.T1 = 10;
        boolean z = p2;
        this.W = z;
        p2 = false;
        if (z) {
            try {
                MainThreadIdleWorker.LIZ(new MessageQueue.IdleHandler() { // from class: X.0tl5
                    @Override // android.os.MessageQueue.IdleHandler
                    public final boolean queueIdle() {
                        this.LIZ.getLayerDrawableA();
                        this.LIZ.getThumbDrawableA();
                        this.LIZ.getControlPlayProgressDrawableA();
                        this.LIZ.getControlCannotDragThumbDrawableA();
                        return false;
                    }
                });
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.see.cus38", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
            }
        }
        LJIIIZ(context);
        ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.02PV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws IllegalAccessException, SecurityException, IllegalArgumentException {
                    try {
                        Field field = (Field) C02PU.LIZ(ProgressBar.class);
                        if (field != null) {
                            CustomizedUISeekBar customizedUISeekBar = this.a;
                            field.setAccessible(true);
                            field.set(customizedUISeekBar, Long.valueOf(ThreadMethodProxy.currentThread().getId()));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.see.CustomizedUISeekBar$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                }
            });
        }
    }
}
