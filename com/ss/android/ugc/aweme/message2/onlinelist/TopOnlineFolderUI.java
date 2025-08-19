package com.ss.android.ugc.aweme.message2.onlinelist;

import X.C05XI;
import X.C1720520ulT;
import X.C1737900vDV;
import X.C1853560yE3;
import X.C1864940yWP;
import X.C1864950yWQ;
import X.C1864960yWR;
import X.C1864970yWS;
import X.C2280608pt;
import X.InterfaceC1728110uxi;
import X.InterpolatorC827910WTa;
import Y.ACListenerS18S0200000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes31.dex */
public final class TopOnlineFolderUI extends RipsUI<TopOnlineFolderLogic, C1853560yE3> {
    public AnimatorSet animator;
    public final Pair<Integer, Integer> containerTopMargin;
    public final Context context;
    public final int foldHeight;
    public DuxImageView folderBackgroud;
    public View folderContainter;
    public DuxImageView folderIcon;
    public DuxTextView folderText;
    public final int iconSideLen;
    public C1853560yE3 lastState;
    public final Pair<Integer, Integer> maxContainerHeight;
    public final C1864970yWS nonTextPaddings;
    public final int textEndMargin;
    public final C1864970yWS textPaddings;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1b4e;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1853560yE3 initialState() {
        return new C1853560yE3(0);
    }

    private final int calculateWidth() {
        String str;
        int i;
        int i2;
        int iMeasureText;
        TextPaint paint;
        C1853560yE3 value = getUiState().getValue();
        if (value != null) {
            str = value.c;
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            DuxTextView duxTextView = this.folderText;
            if (duxTextView != null && (paint = duxTextView.getPaint()) != null) {
                iMeasureText = (int) paint.measureText(str);
            } else {
                iMeasureText = 0;
            }
            int i3 = iMeasureText + this.iconSideLen + this.textEndMargin;
            C1864970yWS c1864970yWS = this.textPaddings;
            i = i3 + c1864970yWS.LIZ;
            i2 = c1864970yWS.LIZJ;
        } else {
            int i4 = this.iconSideLen;
            C1864970yWS c1864970yWS2 = this.nonTextPaddings;
            i = i4 + c1864970yWS2.LIZ;
            i2 = c1864970yWS2.LIZJ;
        }
        return i + i2;
    }

    private final void observeState() {
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2280608pt(new ALambdaS920S0100000_36(this, 453)));
    }

    private final void setContainerMargin() {
        String str;
        C1853560yE3 value = getUiState().getValue();
        if (value != null && (str = value.c) != null && StringExtKt.isNotNullOrEmpty(str)) {
            ViewExtensionFunctionsKt.setMargin(this.folderText, this.textPaddings.LIZ, -1, -1, -1);
            ViewExtensionFunctionsKt.setMargin(this.folderIcon, -1, -1, this.textPaddings.LIZJ, -1);
        } else {
            ViewExtensionFunctionsKt.setMargin(this.folderIcon, -1, -1, this.nonTextPaddings.LIZJ, -1);
        }
    }

    private final int calculateHeight() {
        String str;
        Integer second;
        int i;
        int iMax;
        float f;
        TextPaint paint;
        Paint.FontMetrics fontMetrics;
        TextPaint paint2;
        Paint.FontMetrics fontMetrics2;
        C1853560yE3 value = getUiState().getValue();
        if (value != null) {
            str = value.c;
        } else {
            str = null;
        }
        C1853560yE3 value2 = getUiState().getValue();
        boolean z = false;
        if (value2 != null && value2.b) {
            z = true;
        }
        Pair<Integer, Integer> pair = this.maxContainerHeight;
        if (z) {
            second = pair.getFirst();
        } else {
            second = pair.getSecond();
        }
        int iIntValue = second.intValue();
        if (StringExtKt.isNotNullOrEmpty(str)) {
            C1864970yWS c1864970yWS = this.textPaddings;
            i = c1864970yWS.LIZIZ + c1864970yWS.LIZLLL;
            DuxTextView duxTextView = this.folderText;
            float f2 = 0.0f;
            if (duxTextView != null && (paint2 = duxTextView.getPaint()) != null && (fontMetrics2 = paint2.getFontMetrics()) != null) {
                f = fontMetrics2.bottom;
            } else {
                f = 0.0f;
            }
            DuxTextView duxTextView2 = this.folderText;
            if (duxTextView2 != null && (paint = duxTextView2.getPaint()) != null && (fontMetrics = paint.getFontMetrics()) != null) {
                f2 = fontMetrics.top;
            }
            iMax = Math.max((int) (f - f2), this.iconSideLen);
        } else {
            C1864970yWS c1864970yWS2 = this.nonTextPaddings;
            i = c1864970yWS2.LIZIZ + c1864970yWS2.LIZLLL;
            iMax = this.iconSideLen;
        }
        return Math.min(iIntValue, i + iMax);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView(myView);
        observeState();
    }

    private final void setFoldText(C1853560yE3 c1853560yE3) {
        String str = c1853560yE3.c;
        if (str != null && str.length() != 0) {
            DuxTextView duxTextView = this.folderText;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
            DuxTextView duxTextView2 = this.folderText;
            if (duxTextView2 != null) {
                duxTextView2.setText(str);
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = this.folderText;
        if (duxTextView3 == null) {
            return;
        }
        duxTextView3.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call onCreateView ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        Context contextLJIIIIZZ = ZoomUtils.LJIIIIZZ(parent.getContext());
        if (contextLJIIIIZZ == null) {
            return super.onCreateView(parent);
        }
        return getRipsContext().LIZ().LIZ(contextLJIIIIZZ, layoutResource(), parent, "TopOnlineFolderUI");
    }

    private final void initView(View view) {
        view.getLayoutParams().height = this.maxContainerHeight.getSecond().intValue();
        this.folderContainter = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jbd);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dvn);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS18S0200000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 263));
        }
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jbh);
        DuxImageView duxImageView = null;
        if (duxTextView == null) {
            duxTextView = null;
        }
        this.folderText = duxTextView;
        DuxImageView duxImageView2 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jbf);
        if (duxImageView2 != null) {
            DuxImageView duxImageView3 = this.folderIcon;
            if (duxImageView3 != null) {
                setFoldIcon(duxImageView3, false);
            }
            IMViewExtKt.LJIIIZ(duxImageView2, this.iconSideLen);
            IMExtKt.setHeight(duxImageView2, this.iconSideLen);
        } else {
            duxImageView2 = null;
        }
        this.folderIcon = duxImageView2;
        DuxImageView duxImageView4 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jbb);
        if (duxImageView4 != null) {
            IMViewExtKt.LJIIIZ(duxImageView4, calculateWidth());
            IMExtKt.setHeight(duxImageView4, calculateHeight());
            duxImageView = duxImageView4;
        }
        this.folderBackgroud = duxImageView;
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZIZ(view);
    }

    public final C1864950yWQ calculateAnimateConfig(C1853560yE3 c1853560yE3) {
        boolean z;
        float f;
        int width;
        int height;
        int iIntValue;
        int iIntValue2;
        Integer second;
        Integer second2;
        String str;
        int iCalculateWidth = calculateWidth();
        int iCalculateHeight = calculateHeight();
        C1853560yE3 c1853560yE32 = this.lastState;
        boolean z2 = false;
        if (c1853560yE32 != null && (str = c1853560yE32.c) != null && StringExtKt.isNotNullOrEmpty(str)) {
            z = true;
        } else {
            z = false;
        }
        float f2 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        String str2 = c1853560yE3.c;
        if (str2 != null && StringExtKt.isNotNullOrEmpty(str2)) {
            f2 = 1.0f;
        }
        DuxImageView duxImageView = this.folderBackgroud;
        if (duxImageView != null) {
            width = duxImageView.getWidth();
        } else {
            width = 0;
        }
        DuxImageView duxImageView2 = this.folderBackgroud;
        if (duxImageView2 != null) {
            height = duxImageView2.getHeight();
        } else {
            height = 0;
        }
        boolean z3 = c1853560yE3.b;
        int iMax = Math.max(this.maxContainerHeight.getFirst().intValue() - iCalculateHeight, this.containerTopMargin.getSecond().intValue());
        C1853560yE3 c1853560yE33 = this.lastState;
        if (c1853560yE33 != null && !c1853560yE33.b) {
            iIntValue = Math.min(this.containerTopMargin.getSecond().intValue(), iMax);
        } else {
            iIntValue = this.containerTopMargin.getFirst().intValue();
        }
        if (!c1853560yE3.b) {
            iIntValue2 = Math.min(this.containerTopMargin.getSecond().intValue(), iMax);
        } else {
            iIntValue2 = this.containerTopMargin.getFirst().intValue();
        }
        C1853560yE3 c1853560yE34 = this.lastState;
        if (c1853560yE34 != null && !c1853560yE34.b) {
            z2 = true;
        }
        Pair<Integer, Integer> pair = this.maxContainerHeight;
        if (!z2) {
            second = pair.getFirst();
        } else {
            second = pair.getSecond();
        }
        int iIntValue3 = second.intValue();
        if (!(!c1853560yE3.b)) {
            second2 = this.maxContainerHeight.getFirst();
        } else {
            second2 = this.maxContainerHeight.getSecond();
        }
        return new C1864950yWQ(width, height, iCalculateWidth, iCalculateHeight, f, f2, iIntValue, iIntValue2, iIntValue3, second2.intValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopOnlineFolderUI(InterfaceC1728110uxi ripsContext) {
        float f;
        DisplayMetrics displayMetrics;
        super(ripsContext, false, false, TaskPriority.High, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.context = (Context) getInjectionAware().get(Context.class, null);
        float f2 = 12;
        float f3 = 4;
        this.textPaddings = new C1864970yWS(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        float f4 = 13;
        float f5 = 2;
        this.nonTextPaddings = new C1864970yWS(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        this.containerTopMargin = new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        this.textEndMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.iconSideLen = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (PlatformAbility.LIZIZ.getSocialNotice().LJIJJ()) {
            f = 32;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 24;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
        this.foldHeight = iRoundToInt;
        this.maxContainerHeight = new Pair<>(Integer.valueOf(iRoundToInt), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 45, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new InterpolatorC827910WTa(0.32f, 0.94f, 0.6f, 1.0f));
        C1864960yWR c1864960yWR = C1864940yWP.LIZ;
        animatorSet.setDuration(C1864940yWP.LIZJ);
        this.animator = animatorSet;
    }

    public final void setFoldIcon(DuxImageView duxImageView, boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 180;
        }
        duxImageView.setRotation(i);
    }

    public final void setVisible(View view, boolean z) {
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    public final void setViewBeforeAnimate(C1864950yWQ c1864950yWQ, C1853560yE3 c1853560yE3) {
        setContainerMargin();
        if (c1853560yE3.b) {
            setFoldText(c1853560yE3);
            View view = this.folderContainter;
            if (view != null) {
                IMViewExtKt.LJIIIZ(view, c1864950yWQ.LIZJ);
                IMExtKt.setHeight(view, c1864950yWQ.LIZLLL);
            }
        }
        String str = c1853560yE3.c;
        if (str != null && str.length() != 0) {
            DuxImageView duxImageView = this.folderBackgroud;
            if (duxImageView != null) {
                duxImageView.setImageResource(R.drawable.im_folderbg_corner_100);
                return;
            }
            return;
        }
        DuxImageView duxImageView2 = this.folderBackgroud;
        if (duxImageView2 == null) {
            return;
        }
        duxImageView2.setImageResource(R.drawable.im_folderbg_corner_40);
    }

    public final void setViewAfterAnimate(C1864950yWQ c1864950yWQ, C1853560yE3 c1853560yE3) {
        View view = this.folderContainter;
        if (view != null) {
            IMViewExtKt.LJIIIZ(view, c1864950yWQ.LIZJ);
        }
        View view2 = this.folderContainter;
        if (view2 != null) {
            IMExtKt.setHeight(view2, c1864950yWQ.LIZLLL);
        }
        DuxImageView duxImageView = this.folderBackgroud;
        if (duxImageView != null) {
            IMViewExtKt.LJIIIZ(duxImageView, c1864950yWQ.LIZJ);
        }
        DuxImageView duxImageView2 = this.folderBackgroud;
        if (duxImageView2 != null) {
            IMExtKt.setHeight(duxImageView2, c1864950yWQ.LIZLLL);
        }
        DuxImageView duxImageView3 = this.folderIcon;
        if (duxImageView3 != null) {
            setFoldIcon(duxImageView3, c1853560yE3.b);
        }
        View view3 = this.folderContainter;
        if (view3 != null) {
            IMExtKt.LJIILL(view3, c1864950yWQ.LJII);
        }
        IMExtKt.setHeight(getMyView(), c1864950yWQ.LJIIIZ);
        setFoldText(c1853560yE3);
    }

    public final void animate(final C1853560yE3 c1853560yE3, final C1864950yWQ c1864950yWQ, Animator.AnimatorListener animatorListener) {
        final DuxImageView duxImageView;
        final DuxImageView duxImageView2;
        final View view;
        final DuxTextView duxTextView = this.folderText;
        if (duxTextView == null || (duxImageView = this.folderBackgroud) == null || (duxImageView2 = this.folderIcon) == null || (view = this.folderContainter) == null) {
            return;
        }
        duxTextView.setVisibility(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0yWO
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Float f;
                float fFloatValue;
                float fFloatValue2;
                float fFloatValue3;
                Float f2;
                Float f3;
                DuxImageView duxImageView3;
                Float f4;
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                if (animatedValue instanceof Float) {
                    f = (Float) animatedValue;
                } else {
                    f = null;
                }
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                IMViewExtKt.LJIIIZ(duxImageView, (int) (c1864950yWQ.LIZ + ((r0.LIZJ - r2) * fFloatValue)));
                IMExtKt.setHeight(duxImageView, (int) (c1864950yWQ.LIZIZ + ((r0.LIZLLL - r2) * fFloatValue)));
                DuxTextView duxTextView2 = duxTextView;
                C1864950yWQ c1864950yWQ2 = c1864950yWQ;
                float f5 = c1864950yWQ2.LJ;
                duxTextView2.setAlpha(f5 + ((c1864950yWQ2.LJFF - f5) * fFloatValue));
                IMExtKt.LJIILL(view, (int) (c1864950yWQ.LJI + ((r0.LJII - r2) * fFloatValue)));
                IMExtKt.setHeight(this.getMyView(), (int) (c1864950yWQ.LJIIIIZZ + (fFloatValue * (r0.LJIIIZ - r2))));
                Object animatedValue2 = it.getAnimatedValue();
                if ((animatedValue2 instanceof Float) && (f4 = (Float) animatedValue2) != null) {
                    fFloatValue2 = f4.floatValue();
                } else {
                    fFloatValue2 = 0.0f;
                }
                if (Math.abs(fFloatValue2 - 0.5f) < 0.05f && (duxImageView3 = duxImageView2) != null) {
                    this.setFoldIcon(duxImageView3, c1853560yE3.b);
                }
                Object animatedValue3 = it.getAnimatedValue();
                if ((animatedValue3 instanceof Float) && (f3 = (Float) animatedValue3) != null) {
                    fFloatValue3 = f3.floatValue();
                } else {
                    fFloatValue3 = 0.0f;
                }
                if (fFloatValue3 < 0.5f) {
                    DuxImageView duxImageView4 = duxImageView2;
                    Object animatedValue4 = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                    duxImageView4.setAlpha(1 - (((Float) animatedValue4).floatValue() * 2));
                    return;
                }
                Object animatedValue5 = it.getAnimatedValue();
                if (!(animatedValue5 instanceof Float) || (f2 = (Float) animatedValue5) == null || f2.floatValue() <= 0.5f) {
                    return;
                }
                DuxImageView duxImageView5 = duxImageView2;
                Object animatedValue6 = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue6, "null cannot be cast to non-null type kotlin.Float");
                duxImageView5.setAlpha((((Float) animatedValue6).floatValue() - 0.5f) * 2);
            }
        });
        C05XI.LIZ(this.animator, animatorListener, valueAnimatorOfFloat);
    }
}
