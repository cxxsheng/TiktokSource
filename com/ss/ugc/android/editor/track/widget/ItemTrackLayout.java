package com.ss.ugc.android.editor.track.widget;

import X.C0SSA;
import X.C0SUJ;
import X.C0SVR;
import X.C0SW1;
import X.C0SZI;
import X.C0SZJ;
import X.C0XNL;
import X.C721270SAw;
import X.C726000STb;
import X.C726040STf;
import X.C726080STj;
import X.C726090STk;
import X.InterfaceC726230STy;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS54S0100000_17;
import Y.AUListenerS202S0100000_17;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.track.keyframe.FrameView;
import com.ss.ugc.android.editor.track.tip.ItemTrackTipsManager;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class ItemTrackLayout extends RelativeLayout {
    public static final int H0 = C0SW1.LIZ(10.0f);
    public float A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public final int F;
    public final int G;
    public final ValueAnimator H;
    public final RelativeLayout.LayoutParams I;

    /* renamed from: J, reason: collision with root package name */
    public final ItemTrackTipsManager f14166J;
    public final FrameView K;
    public ImageView L;
    public long M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public final int f14167O;
    public final int P;
    public HorizontallyState Q;
    public HorizontallyState R;
    public C0SSA S;
    public int T;
    public HorizontallyState U;
    public boolean V;
    public boolean W;
    public Map<Integer, View> a;
    public boolean b;
    public boolean c;
    public Function0<Boolean> d;
    public TrackStyle e;
    public int f;
    public float g;
    public long h;
    public long i;
    public long j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public NLETrackSlot f14168m;
    public int n;
    public InterfaceC726230STy o;
    public C0SUJ p;
    public float q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f14169t;
    public float u;
    public int v;
    public int w;
    public float x;
    public float y;
    public boolean z;

    public final long getDuration() {
        return this.i;
    }

    public final boolean getEnableDragMode() {
        return this.b;
    }

    public final boolean getInDrag() {
        return this.c;
    }

    public final int getIndex() {
        return this.n;
    }

    public final float getItemSegmentAvgSpeed() {
        return this.k;
    }

    public final long getItemSegmentEndTransitionDuration() {
        return this.N;
    }

    public final TrackStyle getStyle() {
        return this.e;
    }

    public final ImageView getTransition() {
        return this.L;
    }

    public final void LJIILL() {
        LIZ(R.id.l84).invalidate();
    }

    public final String getSlotUUId() {
        NLETrackSlot nLETrackSlot = this.f14168m;
        if (nLETrackSlot != null) {
            return nLETrackSlot.getUUID();
        }
        return null;
    }

    public final void LIZIZ() {
        int i = C726000STb.LIZ;
        setTrackWidth(C726000STb.LIZIZ);
        ItemFrameView itemFrameView = (ItemFrameView) LIZ(R.id.l84);
        itemFrameView.l = true;
        itemFrameView.invalidate();
    }

    public final void LJIIJ() {
        bringToFront();
        LJIILIIL(C0SW1.LIZ(3.0f), C0SW1.LIZ(5.0f));
        C726090STk.LIZLLL(LIZ(R.id.ssw));
        C726090STk.LIZ(LIZ(R.id.om3));
        C726090STk.LIZ(LIZ(R.id.v9__res_0x7f0a9182));
    }

    public final void LJ() {
        ImageView imageView = this.L;
        if (imageView != null) {
            C726090STk.LIZ(imageView);
        }
        View viewLIZ = LIZ(R.id.om3);
        Intrinsics.checkNotNullParameter(viewLIZ, "<this>");
        viewLIZ.setVisibility(8);
        View viewLIZ2 = LIZ(R.id.v9__res_0x7f0a9182);
        Intrinsics.checkNotNullParameter(viewLIZ2, "<this>");
        viewLIZ2.setVisibility(8);
        this.I.setMarginStart(getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ada));
        this.I.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ada));
        ItemTrackTipsManager itemTrackTipsManager = this.f14166J;
        ImageView imageView2 = itemTrackTipsManager.LIZIZ;
        if (imageView2 != null) {
            itemTrackTipsManager.LJI.width = itemTrackTipsManager.LJIIL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(itemTrackTipsManager.LJFF, imageView2);
            itemTrackTipsManager.LIZJ();
        }
        this.f14166J.LIZIZ();
        ItemTrackTipsManager itemTrackTipsManager2 = this.f14166J;
        TextView textView = itemTrackTipsManager2.LIZLLL;
        if (textView != null) {
            itemTrackTipsManager2.LJI.width = itemTrackTipsManager2.LJIIL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(itemTrackTipsManager2.LJFF, textView);
            itemTrackTipsManager2.LIZJ();
        }
    }

    public final void LJIIIIZZ() {
        bringToFront();
        ((ItemFrameView) LIZ(R.id.l84)).setRound(0);
        LJIILIIL(0.0f, 0.0f);
        C726090STk.LIZLLL(LIZ(R.id.ssw));
        C726090STk.LIZLLL(LIZ(R.id.om3));
        C726090STk.LIZLLL(LIZ(R.id.v9__res_0x7f0a9182));
        this.e = TrackStyle.CLIP;
        if (!this.D) {
            ((MoveViewGroup) LIZ(R.id.om3)).setTouchAble(true);
            ((MoveViewGroup) LIZ(R.id.v9__res_0x7f0a9182)).setTouchAble(true);
        }
        setDurationIcon(this.i);
        ((ItemFrameView) LIZ(R.id.l84)).setTrackStyle(this.e);
        FrameView frameView = this.K;
        if (frameView.getVisibility() == 0 && frameView.b != null) {
            frameView.invalidate();
        }
    }

    public final void LJIIJJI() {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(LIZ(R.id.om3), iArr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(LIZ(R.id.v9__res_0x7f0a9182), iArr2);
        int i = iArr[0];
        int i2 = this.P;
        int i3 = this.f14167O;
        this.B = i + i2 + i3;
        this.C = iArr2[0] - i3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leftPosition is ");
        sb.append(this.B);
        sb.append(" right position is ");
        sb.append(this.C);
        C721270SAw.LIZIZ("ItemTrackLayout", StringBuilderCache.release(sb));
    }

    public final void LJIIL() throws Resources.NotFoundException {
        int dimensionPixelSize;
        ItemFrameView itemFrameView = (ItemFrameView) LIZ(R.id.l84);
        Integer customRound = ((ItemFrameView) LIZ(R.id.l84)).getCustomRound();
        if (customRound != null) {
            dimensionPixelSize = customRound.intValue();
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705ed);
        }
        itemFrameView.setRound(dimensionPixelSize);
        C726090STk.LIZ(LIZ(R.id.ssw));
        C726090STk.LIZ(LIZ(R.id.om3));
        C726090STk.LIZ(LIZ(R.id.v9__res_0x7f0a9182));
        this.e = TrackStyle.NONE;
        ((MoveViewGroup) LIZ(R.id.om3)).setTouchAble(false);
        ((MoveViewGroup) LIZ(R.id.v9__res_0x7f0a9182)).setTouchAble(false);
        setDurationIcon(this.i);
        ((ItemFrameView) LIZ(R.id.l84)).setTrackStyle(this.e);
    }

    public final float getTransitionWidth() {
        String strLJ;
        NLETrackSlot nLETrackSlot;
        NLESegmentTransition nLESegmentTransitionLJJJLL;
        NLESegmentTransition nLESegmentTransitionLJJJLL2;
        NLESegmentTransition nLESegmentTransitionLJJJLL3;
        NLEResourceNode nLEResourceNodeLIZIZ;
        NLETrackSlot nLETrackSlot2 = this.f14168m;
        if (nLETrackSlot2 == null || (nLESegmentTransitionLJJJLL3 = nLETrackSlot2.LJJJLL()) == null || (nLEResourceNodeLIZIZ = nLESegmentTransitionLJJJLL3.LIZIZ()) == null || (strLJ = nLEResourceNodeLIZIZ.LJ()) == null) {
            strLJ = "";
        }
        long jLIZLLL = 0;
        if ((!StringsKt__StringsKt.isBlank(strLJ)) && (nLETrackSlot = this.f14168m) != null && (nLESegmentTransitionLJJJLL = nLETrackSlot.LJJJLL()) != null && nLESegmentTransitionLJJJLL.LIZJ()) {
            NLETrackSlot nLETrackSlot3 = this.f14168m;
            if (nLETrackSlot3 != null && (nLESegmentTransitionLJJJLL2 = nLETrackSlot3.LJJJLL()) != null) {
                jLIZLLL = nLESegmentTransitionLJJJLL2.LIZLLL();
            }
            jLIZLLL /= 1000;
        }
        return jLIZLLL * C726000STb.LIZIZ();
    }

    public final void LJIILJJIL() {
        boolean z;
        float f;
        float fLIZIZ;
        float fLIZIZ2;
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        boolean z2 = this.D;
        if (z2 && !this.E) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 2;
            fLIZIZ = C726000STb.LIZIZ;
        } else if (z2) {
            f = 2000 / this.k;
            fLIZIZ = C726000STb.LIZIZ();
        } else {
            f = this.j / this.k;
            fLIZIZ = C726000STb.LIZIZ();
        }
        this.y = f * fLIZIZ;
        this.s = (this.h / this.k) * C726000STb.LIZIZ();
        if (this.D) {
            boolean z3 = this.E;
            fLIZIZ2 = 0.0f;
        } else {
            fLIZIZ2 = (((this.j - this.i) - this.h) / this.k) * C726000STb.LIZIZ();
        }
        this.f14169t = fLIZIZ2;
        float f2 = this.s;
        this.q = f2;
        this.r = fLIZIZ2;
        float f3 = (this.y - f2) - fLIZIZ2;
        this.A = f3;
        this.I.width = Math.round(f3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.jkc), this.I);
        ((ItemFrameView) LIZ(R.id.l84)).LIZIZ(this.y);
        float f4 = 2;
        int iRound = Math.round(this.A) - MathKt__MathJVMKt.roundToInt((this.M * C726000STb.LIZIZ()) / f4);
        if (iRound <= 0) {
            this.f14166J.LJFF.setVisibility(8);
        } else {
            this.f14166J.LJFF.setVisibility(0);
        }
        ItemTrackTipsManager itemTrackTipsManager = this.f14166J;
        itemTrackTipsManager.LJIIL = iRound;
        RelativeLayout.LayoutParams layoutParams3 = itemTrackTipsManager.LJI;
        layoutParams3.width = iRound;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemTrackTipsManager.LJFF, layoutParams3);
        LIZ(R.id.jkc).getPaddingLeft();
        LIZ(R.id.jkc).setPadding(-Math.round(this.s), 0, 0, 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init left is ");
        sb.append(this.s);
        sb.append(" init right is ");
        sb.append(this.f14169t);
        sb.append(" max length is ");
        sb.append(this.y);
        C721270SAw.LIZIZ("ItemTrackLayout", StringBuilderCache.release(sb));
        long j = this.M;
        if (j != 0) {
            this.f14166J.LJI.leftMargin = Math.round((j * C726000STb.LIZIZ()) / f4);
        } else {
            this.f14166J.LJI.leftMargin = 0;
        }
        ViewGroup.LayoutParams layoutParams4 = LIZ(R.id.om3).getLayoutParams();
        if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams4) != null) {
            layoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt((this.M * C726000STb.LIZIZ()) / f4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.om3), layoutParams2);
        }
        LIZ(R.id.om3).bringToFront();
        ViewGroup.LayoutParams layoutParams5 = LIZ(R.id.v9__res_0x7f0a9182).getLayoutParams();
        if ((layoutParams5 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams5) != null) {
            layoutParams.rightMargin = MathKt__MathJVMKt.roundToInt((this.N * C726000STb.LIZIZ()) / f4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.v9__res_0x7f0a9182), layoutParams);
        }
        LIZ(R.id.v9__res_0x7f0a9182).bringToFront();
    }

    public final void setDockerTopLevel(Function0<Boolean> function0) {
        this.d = function0;
    }

    public final void setDuration(long j) {
        this.i = j;
    }

    public final void setEnableDragMode(boolean z) {
        this.b = z;
    }

    public final void setFooterType(boolean z) {
        this.D = z;
    }

    public final void setInDrag(boolean z) {
        this.c = z;
    }

    public final void setIndex(int i) {
        this.n = i;
    }

    public final void setOnDragListener(C0SUJ c0suj) {
        this.p = c0suj;
    }

    public final void setScrollHandler(C0SSA c0ssa) {
        this.S = c0ssa;
    }

    public final void setShowTips(boolean z) {
        this.V = z;
    }

    public final void setTransition(ImageView imageView) {
        this.L = imageView;
    }

    public final void setClipState(HorizontallyState horizontallyState) {
        if (this.R != horizontallyState) {
            this.R = horizontallyState;
        }
    }

    public final void setDrawMyTransitionOverlap(boolean z) {
        ((ItemFrameView) LIZ(R.id.l84)).setDrawMyTransitionOverlap(z);
    }

    public final void setDrawPreTransitionOverlap(boolean z) {
        ((ItemFrameView) LIZ(R.id.l84)).setDrawPreTransitionOverlap(z);
    }

    public final void setEndDivider(boolean z) {
        ((ItemFrameView) LIZ(R.id.l84)).setEndDivider(z);
    }

    public final void setFrameSelectChangeListener(C0SZJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.K.setFrameSelectChangeChangeListener(listener);
    }

    public final void setFrameViewCallback(C0SZI callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.K.setFrameViewCallback(callback);
    }

    public final void setStartDivider(boolean z) {
        ((ItemFrameView) LIZ(R.id.l84)).setStartDivider(z);
    }

    public final void setVideoAnimMask(NLEVideoAnimation nLEVideoAnimation) {
        ItemFrameView itemFrameView = (ItemFrameView) LIZ(R.id.l84);
        itemFrameView.f = nLEVideoAnimation;
        itemFrameView.postInvalidate();
    }

    private final void setScrollState(float f) {
        HorizontallyState horizontallyState;
        int i = this.G;
        int i2 = C726000STb.LIZ;
        int i3 = C726000STb.LJI;
        if (f >= i - i3) {
            horizontallyState = HorizontallyState.RIGHT;
        } else if (f <= i3) {
            horizontallyState = HorizontallyState.LEFT;
        } else {
            horizontallyState = HorizontallyState.NULL;
        }
        setScrollState(horizontallyState);
    }

    private final void setTrackWidth(int i) {
        this.I.width = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.jkc), this.I);
        ((ItemFrameView) LIZ(R.id.l84)).LIZIZ(i);
    }

    public final void setOnEpilogueEnableListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.kyr), new ACListenerS40S0100000_2(listener, 4498));
    }

    public final void setTransitionView(ImageView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS54S0100000_17(this, 79));
        this.L = view;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJFF(boolean z) {
        if (z && (!this.D || this.E)) {
            ImageView imageView = this.L;
            if (imageView != null) {
                C726090STk.LIZLLL(imageView);
            }
            ImageView imageView2 = this.L;
            if (imageView2 != null) {
                imageView2.bringToFront();
                return;
            }
            return;
        }
        ImageView imageView3 = this.L;
        if (imageView3 == null) {
            return;
        }
        C726090STk.LIZ(imageView3);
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.ItemTrackLayout", "com_ss_ugc_android_editor_track_widget_ItemTrackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setEpilogueEnable(boolean z) {
        this.E = z;
        if (z) {
            LIZ(R.id.kyv).setVisibility(0);
            LIZ(R.id.kyr).setVisibility(8);
        } else {
            LIZ(R.id.kyr).setVisibility(0);
            LIZ(R.id.kyv).setVisibility(8);
        }
        LJIILJJIL();
    }

    public final void setFilterIcon(String str) {
        if (!this.V || this.D) {
            return;
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Function0<Boolean> function0 = this.d;
            if (function0 != null && function0.invoke().booleanValue()) {
                return;
            }
            this.f14166J.LIZLLL(R.drawable.__res_0x7f0827c3, str);
            return;
        }
        this.f14166J.LIZIZ();
    }

    public final void setItemTrackCallback(InterfaceC726230STy callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.o = callback;
        ((ItemFrameView) LIZ(R.id.l84)).setFrameFetcher(new AnonymousClass1(callback));
        ((ItemFrameView) LIZ(R.id.l84)).setDragThumbMask(callback.LJI());
    }

    public final void setScrollState(HorizontallyState horizontallyState) {
        if (this.Q == horizontallyState) {
            return;
        }
        this.Q = horizontallyState;
        if (C726040STf.LIZ[horizontallyState.ordinal()] == 1) {
            this.v = this.B;
            this.w = this.C;
            this.u = 0.0f;
            this.H.cancel();
            return;
        }
        this.H.start();
    }

    public final void setTransitionIcon(int i) {
        ImageView imageView;
        if (this.V && (imageView = this.L) != null) {
            Integer num = ThemeStore.LJIIJ().LIZ;
            if (num != null && num.intValue() == 0) {
                imageView.setImageResource(i);
                return;
            }
            Integer num2 = ThemeStore.LJIIJ().LIZ;
            if (num2 != null) {
                Intrinsics.checkNotNull(num2);
                imageView.setImageResource(num2.intValue());
            }
        }
    }

    public final void LIZLLL(int i) {
        if (this.Q == HorizontallyState.NULL) {
            float f = this.u + i;
            this.u = f;
            int i2 = C726000STb.LJII / 2;
            if (Math.abs(i2 - (this.w + f)) < H0 && (i = i2 - this.C) != 0) {
                C726090STk.LIZJ(this);
            }
        }
        float f2 = i;
        this.r -= f2;
        LJII(f2, false);
        InterfaceC726230STy interfaceC726230STy = this.o;
        if (interfaceC726230STy != null) {
            interfaceC726230STy.LIZJ(this.l, this.n, i, 1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (motionEvent != null) {
            float x = motionEvent.getX();
            if (!this.W) {
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            } else {
                long j = this.M;
                if ((j != 0 && x <= (j * C726000STb.LIZIZ()) / 2) || (this.N != 0 && x >= getWidth() - ((this.N * C726000STb.LIZIZ()) / 2))) {
                    zOnInterceptTouchEvent = true;
                } else {
                    zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
                }
            }
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.ItemTrackLayout", "com_ss_ugc_android_editor_track_widget_ItemTrackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSpeed(C726080STj c726080STj) {
        if (this.V && c726080STj != null) {
            if (c726080STj.LIZJ == 0) {
                if (c726080STj.LIZ == 1.0f) {
                    this.f14166J.LIZIZ();
                    return;
                }
                String str = String.format(Locale.ENGLISH, "%.1fx", Arrays.copyOf(new Object[]{Float.valueOf(this.k)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                this.f14166J.LIZLLL(0, str);
                return;
            }
            this.f14166J.LIZLLL(0, c726080STj.LIZLLL);
        }
    }

    private final void setAudioFilter(NLEFilter nLEFilter) {
        if (nLEFilter == null) {
            ItemTrackTipsManager itemTrackTipsManager = this.f14166J;
            TextView textView = itemTrackTipsManager.LJ;
            if (textView != null) {
                itemTrackTipsManager.LJI.width = itemTrackTipsManager.LJIIL;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(itemTrackTipsManager.LJFF, textView);
                itemTrackTipsManager.LIZJ();
                return;
            }
            return;
        }
        ItemTrackTipsManager itemTrackTipsManager2 = this.f14166J;
        String strLIZLLL = nLEFilter.LJJJJ().LIZLLL();
        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getFilterName(...)");
        itemTrackTipsManager2.getClass();
        if (itemTrackTipsManager2.LJ == null) {
            TextView textView2 = new TextView(itemTrackTipsManager2.LIZ.getContext());
            itemTrackTipsManager2.LJ = textView2;
            textView2.setTextColor(-1);
            textView2.setBackground(itemTrackTipsManager2.LIZ());
            textView2.setTextSize(1, 8.0f);
            textView2.setGravity(17);
            textView2.setPadding(C0SW1.LIZ(1.0f), 0, C0SW1.LIZ(1.0f), 0);
            textView2.setMaxLines(1);
            textView2.setCompoundDrawablePadding(C0SW1.LIZ(1.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f08319f, 0, 0, 0);
        }
        TextView textView3 = itemTrackTipsManager2.LJ;
        if (textView3 != null) {
            itemTrackTipsManager2.LJI.width = itemTrackTipsManager2.LJIIL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(itemTrackTipsManager2.LJFF, textView3);
            LinearLayout linearLayout = itemTrackTipsManager2.LJFF;
            linearLayout.addView(textView3, linearLayout.getChildCount(), itemTrackTipsManager2.LJIIIIZZ);
            itemTrackTipsManager2.LIZJ();
        }
        TextView textView4 = itemTrackTipsManager2.LJ;
        if (textView4 == null) {
            return;
        }
        textView4.setText(strLIZLLL);
    }

    private final void setDurationIcon(long j) {
        if (!this.D && this.e == TrackStyle.CLIP) {
            String text = C0SVR.LIZ((long) (j / this.k));
            ItemTrackTipsManager itemTrackTipsManager = this.f14166J;
            itemTrackTipsManager.getClass();
            Intrinsics.checkNotNullParameter(text, "text");
            if (itemTrackTipsManager.LIZLLL == null) {
                TextView textView = new TextView(itemTrackTipsManager.LIZ.getContext());
                itemTrackTipsManager.LIZLLL = textView;
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f060095));
                textView.setBackground(itemTrackTipsManager.LIZ());
                textView.setTextSize(1, 8.0f);
                textView.setGravity(17);
                textView.setPadding(C0SW1.LIZ(4.0f), 0, C0SW1.LIZ(4.0f), 0);
                textView.setMaxLines(1);
            }
            TextView textView2 = itemTrackTipsManager.LIZLLL;
            if (textView2 != null) {
                itemTrackTipsManager.LJI.width = itemTrackTipsManager.LJIIL;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(itemTrackTipsManager.LJFF, textView2);
                itemTrackTipsManager.LJFF.addView(textView2, 0, itemTrackTipsManager.LJIIJ);
                itemTrackTipsManager.LIZJ();
            }
            TextView textView3 = itemTrackTipsManager.LIZLLL;
            if (textView3 != null) {
                textView3.setText(text);
                return;
            }
            return;
        }
        ItemTrackTipsManager itemTrackTipsManager2 = this.f14166J;
        TextView textView4 = itemTrackTipsManager2.LIZLLL;
        if (textView4 == null) {
            return;
        }
        itemTrackTipsManager2.LJI.width = itemTrackTipsManager2.LJIIL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(itemTrackTipsManager2.LJFF, textView4);
        itemTrackTipsManager2.LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(int r10) {
        /*
            r9 = this;
            com.ss.ugc.android.editor.track.widget.HorizontallyState r1 = r9.R
            com.ss.ugc.android.editor.track.widget.HorizontallyState r0 = com.ss.ugc.android.editor.track.widget.HorizontallyState.NULL
            if (r1 != r0) goto L84
            com.ss.ugc.android.editor.track.widget.TrackStyle r1 = r9.e
            com.ss.ugc.android.editor.track.widget.TrackStyle r0 = com.ss.ugc.android.editor.track.widget.TrackStyle.CLIP
            if (r1 == r0) goto L10
            com.ss.ugc.android.editor.track.widget.TrackStyle r0 = com.ss.ugc.android.editor.track.widget.TrackStyle.LINE
            if (r1 != r0) goto L84
        L10:
            float r3 = (float) r10
            int r0 = r9.G
            float r1 = (float) r0
            r0 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r0
            float r3 = r3 - r1
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r0 = r9.f14168m
            r1 = 0
            if (r0 == 0) goto L81
            long r6 = r0.LIZLLL()
        L22:
            r8 = 1000(0x3e8, float:1.401E-42)
            long r4 = (long) r8
            long r6 = r6 / r4
            float r5 = (float) r6
            float r0 = X.C726000STb.LIZIZ()
            float r5 = r5 * r0
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r0 = r9.f14168m
            if (r0 == 0) goto L34
            long r1 = r0.LJIIJJI()
        L34:
            float r4 = (float) r1
            float r0 = X.C726000STb.LIZIZ()
            float r4 = r4 * r0
            float r0 = (float) r8
            float r4 = r4 / r0
            com.ss.ugc.android.editor.track.tip.ItemTrackTipsManager r1 = r9.f14166J
            android.widget.RelativeLayout$LayoutParams r0 = r1.LJI
            int r0 = r0.leftMargin
            float r2 = (float) r0
            float r0 = r2 + r4
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L84
            int r0 = r1.LJIIJJI
            float r1 = (float) r0
            float r0 = r1 + r3
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L7d
            float r3 = r3 - r4
            float r3 = r3 - r2
        L54:
            com.ss.ugc.android.editor.track.tip.ItemTrackTipsManager r0 = r9.f14166J
            android.widget.LinearLayout r0 = r0.LJFF
            r0.setTranslationX(r3)
            boolean r0 = r9.D
            if (r0 != 0) goto L7c
            r0 = 2131382870(0x7f0a5256, float:1.8386098E38)
            android.view.View r2 = r9.LIZ(r0)
            r2.getClass()
            int r0 = X.C726000STb.LIZ
            android.os.Looper r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            android.os.Looper r0 = android.os.Looper.myLooper()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L86
            r2.invalidate()
        L7c:
            return
        L7d:
            float r5 = r5 - r4
            float r3 = r5 - r1
            goto L54
        L81:
            r6 = 0
            goto L22
        L84:
            r3 = 0
            goto L54
        L86:
            r2.postInvalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.widget.ItemTrackLayout.LJIILLIIL(int):void");
    }

    public final void setLineType(boolean z) throws Resources.NotFoundException {
        int dimensionPixelSize;
        bringToFront();
        ItemFrameView itemFrameView = (ItemFrameView) LIZ(R.id.l84);
        Integer customRound = ((ItemFrameView) LIZ(R.id.l84)).getCustomRound();
        if (customRound != null) {
            dimensionPixelSize = customRound.intValue();
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705ed);
        }
        itemFrameView.setRound(dimensionPixelSize);
        LJIILIIL(getResources().getDimension(R.dimen.__res_0x7f070ead), getResources().getDimension(R.dimen.__res_0x7f070eae));
        C726090STk.LIZLLL(LIZ(R.id.ssw));
        if (z) {
            View viewLIZ = LIZ(R.id.om3);
            Intrinsics.checkNotNullParameter(viewLIZ, "<this>");
            viewLIZ.setVisibility(8);
            View viewLIZ2 = LIZ(R.id.v9__res_0x7f0a9182);
            Intrinsics.checkNotNullParameter(viewLIZ2, "<this>");
            viewLIZ2.setVisibility(8);
        } else {
            C726090STk.LIZ(LIZ(R.id.om3));
            C726090STk.LIZ(LIZ(R.id.v9__res_0x7f0a9182));
        }
        this.e = TrackStyle.LINE;
        ((MoveViewGroup) LIZ(R.id.om3)).setTouchAble(false);
        ((MoveViewGroup) LIZ(R.id.v9__res_0x7f0a9182)).setTouchAble(false);
        setDurationIcon(this.i);
        ((ItemFrameView) LIZ(R.id.l84)).setTrackStyle(this.e);
        FrameView frameView = this.K;
        if (frameView.getVisibility() == 0 && frameView.b != null) {
            frameView.invalidate();
        }
    }

    public final void setMuteIcon(boolean z) {
        NLEResType type;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        if (this.V && !this.D) {
            NLETrackSlot nLETrackSlot = this.f14168m;
            if (nLETrackSlot != null && (nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL()) != null) {
                type = nLESegmentLJJLIIIJILLIZJL.getType();
            } else {
                type = null;
            }
            if (type != NLEResType.IMAGE) {
                if (z) {
                    ItemTrackTipsManager itemTrackTipsManager = this.f14166J;
                    if (itemTrackTipsManager.LIZIZ == null) {
                        ImageView imageView = new ImageView(itemTrackTipsManager.LIZ.getContext());
                        imageView.setBackground(imageView.getResources().getDrawable(R.drawable.__res_0x7f080dd9));
                        imageView.setImageResource(R.drawable.__res_0x7f08035d);
                        imageView.setPadding(C0SW1.LIZ(3.0f), C0SW1.LIZ(1.0f), C0SW1.LIZ(3.0f), C0SW1.LIZ(1.0f));
                        itemTrackTipsManager.LIZIZ = imageView;
                    }
                    ImageView imageView2 = itemTrackTipsManager.LIZIZ;
                    if (imageView2 != null) {
                        itemTrackTipsManager.LJI.width = itemTrackTipsManager.LJIIL;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(itemTrackTipsManager.LJFF, imageView2);
                        itemTrackTipsManager.LJFF.addView(imageView2, itemTrackTipsManager.LJII);
                        itemTrackTipsManager.LIZJ();
                        return;
                    }
                    return;
                }
                ItemTrackTipsManager itemTrackTipsManager2 = this.f14166J;
                ImageView imageView3 = itemTrackTipsManager2.LIZIZ;
                if (imageView3 == null) {
                    return;
                }
                itemTrackTipsManager2.LJI.width = itemTrackTipsManager2.LJIIL;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(itemTrackTipsManager2.LJFF, imageView3);
                itemTrackTipsManager2.LIZJ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemTrackLayout(Context context) {
        super(context, null, 0);
        Integer num = null;
        this.a = new LinkedHashMap();
        this.b = true;
        this.e = TrackStyle.NONE;
        this.k = 1.0f;
        this.x = 1.0f;
        this.F = 33;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.G = C0SW1.LIZJ(context2);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.H = valueAnimatorOfFloat;
        this.f14167O = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ada);
        this.P = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ad6);
        HorizontallyState horizontallyState = HorizontallyState.NULL;
        this.Q = horizontallyState;
        this.R = horizontallyState;
        this.U = horizontallyState;
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2149, this);
        this.f14166J = new ItemTrackTipsManager(this, (ViewGroup) LIZ(R.id.jkc));
        ViewGroup.LayoutParams layoutParams = LIZ(R.id.jkc).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        this.I = layoutParams2;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ad6) + getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ada);
        layoutParams2.setMarginStart(dimensionPixelSize);
        layoutParams2.setMarginEnd(dimensionPixelSize);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jj0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.K = (FrameView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Integer num2 = ThemeStore.LJIIJ().LJIJJLI;
        if (num2 != null) {
            Intrinsics.checkNotNull(num2);
            num = num2;
        }
        if (num != null) {
            ThemeStore.LJIIJJI(this);
            ThemeStore.LJIIJJI(LIZ(R.id.jkc));
            ThemeStore.LJIIJJI(LIZ(R.id.om3));
            ThemeStore.LJIIJJI(LIZ(R.id.v9__res_0x7f0a9182));
            ThemeStore.LJIIJJI(LIZ(R.id.l84));
        }
        View target = LIZ(R.id.om3);
        Intrinsics.checkNotNullParameter(target, "target");
        Integer num3 = ThemeStore.LJIIJ().LIZIZ;
        if (num3 != null) {
            Intrinsics.checkNotNull(num3);
            target.setBackgroundResource(num3.intValue());
        }
        View target2 = LIZ(R.id.v9__res_0x7f0a9182);
        Intrinsics.checkNotNullParameter(target2, "target");
        Integer num4 = ThemeStore.LJIIJ().LIZJ;
        if (num4 != null) {
            Intrinsics.checkNotNull(num4);
            target2.setBackgroundResource(num4.intValue());
        }
        View target3 = LIZ(R.id.ssw);
        Intrinsics.checkNotNullParameter(target3, "target");
        Integer num5 = ThemeStore.LJIIJ().LJI;
        if (num5 != null) {
            Intrinsics.checkNotNull(num5);
            target3.setBackgroundResource(num5.intValue());
        }
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS202S0100000_17(this, 21));
        this.V = true;
        this.W = true;
    }

    /* renamed from: com.ss.ugc.android.editor.track.widget.ItemTrackLayout$setItemTrackCallback$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<String, Integer, Bitmap> {
        public AnonymousClass1(Object obj) {
            super(2, obj, InterfaceC726230STy.class, "getFrameBitmap", "getFrameBitmap(Ljava/lang/String;I)Landroid/graphics/Bitmap;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Bitmap invoke(String str, Integer num) {
            return invoke(str, num.intValue());
        }

        public final Bitmap invoke(String p0, int i) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((InterfaceC726230STy) this.receiver).LIZ(i, p0);
        }
    }

    public final void LJIILIIL(float f, float f2) {
        LayerDrawable layerDrawable;
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        Drawable background = LIZ(R.id.ssw).getBackground();
        if ((background instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) background) != null) {
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.ssj);
            if ((drawableFindDrawableByLayerId instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) drawableFindDrawableByLayerId) != null) {
                gradientDrawable2.setCornerRadius(f2);
            }
            Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.lv9);
            if ((drawableFindDrawableByLayerId2 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableFindDrawableByLayerId2) != null) {
                gradientDrawable.setCornerRadius(f);
            }
        }
    }

    public final void LJI(float f, boolean z) {
        float f2 = this.A - f;
        this.A = f2;
        this.I.width = Math.round(f2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.jkc), this.I);
        this.g = this.A;
        if (!this.z) {
            LIZ(R.id.jkc).setPadding(Math.round(LIZ(R.id.jkc).getPaddingLeft() - f), 0, 0, 0);
        }
        this.f = LIZ(R.id.jkc).getPaddingLeft();
        this.h = (long) ((Math.abs(r0) / C726000STb.LIZIZ()) * this.k);
        long jRound = Math.round((this.g / C726000STb.LIZIZ()) * this.k);
        this.i = jRound;
        setDurationIcon(jRound);
        int iRound = Math.round(this.A) - MathKt__MathJVMKt.roundToInt((this.M * C726000STb.LIZIZ()) / 2);
        ItemTrackTipsManager itemTrackTipsManager = this.f14166J;
        itemTrackTipsManager.LJIIL = iRound;
        if (iRound <= 0) {
            itemTrackTipsManager.LJFF.setVisibility(8);
        } else {
            itemTrackTipsManager.LJFF.setVisibility(0);
        }
        ItemTrackTipsManager itemTrackTipsManager2 = this.f14166J;
        RelativeLayout.LayoutParams layoutParams = itemTrackTipsManager2.LJI;
        layoutParams.width = iRound;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemTrackTipsManager2.LJFF, layoutParams);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recycle layoutParams.width is ");
        sb.append(this.I.width);
        C721270SAw.LIZIZ("ItemTrackLayout", StringBuilderCache.release(sb));
        if (!z) {
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin += (int) f;
            this.l -= f;
            InterfaceC726230STy interfaceC726230STy = this.o;
            if (interfaceC726230STy != null) {
                interfaceC726230STy.LJIIJJI(0, this.l, (int) this.h, (int) (this.g / C726000STb.LIZIZ()), this.n);
            }
            ItemFrameView itemFrameView = (ItemFrameView) LIZ(R.id.l84);
            itemFrameView.j = -this.l;
            itemFrameView.invalidate();
            return;
        }
        this.l = 0.0f;
    }

    public final void LJII(float f, boolean z) {
        float f2 = this.A + f;
        this.A = f2;
        this.I.width = Math.round(f2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.jkc), this.I);
        if (this.z && this.A > LIZ(R.id.l84).getLayoutParams().width) {
            ((ItemFrameView) LIZ(R.id.l84)).LIZIZ(this.I.width);
        }
        this.f = LIZ(R.id.jkc).getPaddingLeft();
        this.h = (long) ((Math.abs(r0) / C726000STb.LIZIZ()) * this.k);
        float f3 = this.A;
        this.g = f3;
        long jRound = Math.round((f3 / C726000STb.LIZIZ()) * this.k);
        this.i = jRound;
        setDurationIcon(jRound);
        int iRound = Math.round(this.A) - MathKt__MathJVMKt.roundToInt((this.M * C726000STb.LIZIZ()) / 2);
        ItemTrackTipsManager itemTrackTipsManager = this.f14166J;
        itemTrackTipsManager.LJIIL = iRound;
        if (iRound <= 0) {
            itemTrackTipsManager.LJFF.setVisibility(8);
        } else {
            itemTrackTipsManager.LJFF.setVisibility(0);
        }
        ItemTrackTipsManager itemTrackTipsManager2 = this.f14166J;
        RelativeLayout.LayoutParams layoutParams = itemTrackTipsManager2.LJI;
        layoutParams.width = iRound;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemTrackTipsManager2.LJFF, layoutParams);
        if (!z) {
            this.l += f;
            InterfaceC726230STy interfaceC726230STy = this.o;
            if (interfaceC726230STy != null) {
                interfaceC726230STy.LJIIJJI(1, this.l, (int) this.h, (int) (this.g / C726000STb.LIZIZ()), this.n);
            }
            ItemFrameView itemFrameView = (ItemFrameView) LIZ(R.id.l84);
            itemFrameView.k = this.l;
            itemFrameView.invalidate();
        }
        C721270SAw.LIZIZ("ItemTrackLayout", "recycle layoutParams.width is " + this.I.width);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0314  */
    /* JADX WARN: Type inference failed for: r0v52, types: [X.0SU9] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(long r13, com.bytedance.ies.nle.editor_jni.NLETrackSlot r15) {
        /*
            Method dump skipped, instructions count: 827
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.widget.ItemTrackLayout.LJIIIZ(long, com.bytedance.ies.nle.editor_jni.NLETrackSlot):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.ugc.android.editor.track.widget.HorizontallyState r12, float r13, float r14) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.widget.ItemTrackLayout.LIZJ(com.ss.ugc.android.editor.track.widget.HorizontallyState, float, float):void");
    }
}
