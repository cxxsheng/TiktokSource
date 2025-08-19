package com.ss.android.ugc.aweme.search.vos.view;

import X.C0XNL;
import X.C0Z8X;
import X.C1173730gXY;
import X.C1173760gXb;
import X.C366901Nw;
import X.ViewOnClickListenerC1231504l4;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.vos.constant.TouchModeEnum;
import com.ss.android.ugc.aweme.search.vos.constant.VosSignalEnum;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class VosTextView extends ConstraintLayout {
    public final View a;
    public final DuxTextView b;
    public final DuxTextView c;
    public final DuxTextView d;
    public final DuxImageView e;
    public final LottieAnimationView f;
    public final DuxTextView g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12223m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12224t;
    public int u;

    public final int getMaxResultLines() {
        return this.u;
    }

    private final String getClickToAsrTitle() {
        return (String) this.q.getValue();
    }

    private final String getEncourageIncreaseVolumeHint() {
        return (String) this.l.getValue();
    }

    private final String getEncourageRetryHint() {
        return (String) this.k.getValue();
    }

    private final String getMoveUpToCancelHint() {
        return (String) this.r.getValue();
    }

    private final String getNetworkFailHint() {
        return (String) this.n.getValue();
    }

    private final String getNetworkFailTitle() {
        return (String) this.f12223m.getValue();
    }

    private final String getNetworkNotAvailableHint() {
        return (String) this.p.getValue();
    }

    private final String getNetworkNotAvailableTitle() {
        return (String) this.o.getValue();
    }

    private final String getPauseTitle() {
        return (String) this.j.getValue();
    }

    private final String getReleaseToSearchHint() {
        return (String) this.s.getValue();
    }

    private final String getStartTitle() {
        return (String) this.i.getValue();
    }

    public final C1173730gXY getVosViewModel() {
        return (C1173730gXY) this.h.getValue();
    }

    private final String getSugWordsTitle() {
        Context context = getContext();
        Object[] objArr = new Object[1];
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) getSugWords());
        if (objFirstOrNull == null) {
            objFirstOrNull = "刘畊宏直播间";
        }
        objArr[0] = objFirstOrNull;
        String string = context.getString(R.string.__res_0x7f117a1f, objArr);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void D1() {
        this.b.setVisibility(0);
        this.c.setVisibility(0);
        this.d.setVisibility(0);
        this.f.setVisibility(4);
        this.g.setVisibility(4);
        this.f.setProgress(0.0f);
    }

    private final List<String> getSugWords() {
        String str;
        List<String> list = C366901Nw.LIZ;
        C1173730gXY vosViewModel = getVosViewModel();
        if (vosViewModel == null || (str = vosViewModel.c) == null) {
            str = "";
        }
        if (StringsKt__StringsKt.isBlank(str)) {
            String[] stringArray = C366901Nw.LIZ().getStringArray("sug_words", new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            List<String> list2 = ArraysKt___ArraysKt.toList(stringArray);
            if (list2.isEmpty()) {
                list2 = C366901Nw.LIZ;
            }
            return list2;
        }
        Keva kevaLIZ = C366901Nw.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sug_words_");
        sb.append(str);
        String[] stringArray2 = kevaLIZ.getStringArray(StringBuilderCache.release(sb), new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        List<String> list3 = ArraysKt___ArraysKt.toList(stringArray2);
        if (list3.isEmpty()) {
            list3 = C366901Nw.LIZ;
        }
        return list3;
    }

    public final void setMaxResultLines(int i) {
        this.u = i;
    }

    public final void setResultVerticalGravity(int i) {
        if (i != 17) {
            if (i == 48) {
                this.d.setGravity(1);
                return;
            }
            return;
        }
        this.d.setGravity(17);
    }

    public final void E1(String result) {
        TouchModeEnum touchModeEnum;
        Intrinsics.checkNotNullParameter(result, "result");
        C1173730gXY vosViewModel = getVosViewModel();
        if (vosViewModel != null) {
            touchModeEnum = vosViewModel.u;
        } else {
            touchModeEnum = null;
        }
        if (touchModeEnum == TouchModeEnum.CLICK) {
            I1("", "", result, false);
            return;
        }
        I1("", getReleaseToSearchHint(), result, false);
        if (this.d.getLineCount() <= 1) {
            return;
        }
        this.c.setText("");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vos.v.VosTextView", "com_ss_android_ugc_aweme_search_vos_view_VosTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setGravity(int i) {
        if (i != 17) {
            if (i == 48) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.topToBottom = R.id.iv_close;
                layoutParams2.bottomToTop = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                ViewGroup.LayoutParams layoutParams3 = this.g.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                layoutParams4.topToTop = -1;
                layoutParams4.bottomToBottom = 0;
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams5 = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
        ((ViewGroup.MarginLayoutParams) layoutParams6).height = 0;
        layoutParams6.topToBottom = R.id.iv_close;
        layoutParams6.bottomToTop = R.id.yzv;
        ViewGroup.LayoutParams layoutParams7 = this.g.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams7;
        layoutParams8.topToTop = R.id.xpe;
        layoutParams8.bottomToBottom = R.id.xpe;
    }

    public final void H1(VosSignalEnum signal) {
        TouchModeEnum touchModeEnum;
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal == VosSignalEnum.RECOGNITION_COMPLETION) {
            TimonTransmit.android_view_View_post(this.d, new Runnable() { // from class: X.0gXI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NextLiveData<VosSignalEnum> nextLiveData;
                    C1173730gXY vosViewModel = this.a.getVosViewModel();
                    if (vosViewModel != null && (nextLiveData = vosViewModel.h) != null) {
                        C1173580gXJ.LIZ(nextLiveData, VosSignalEnum.DRAW_COMPLETION);
                    }
                }
            });
        }
        C1173730gXY vosViewModel = getVosViewModel();
        if (vosViewModel != null) {
            touchModeEnum = vosViewModel.u;
        } else {
            touchModeEnum = null;
        }
        if (touchModeEnum == TouchModeEnum.CLICK) {
            D1();
            switch (C1173760gXb.LIZ[signal.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    if (this.f12224t) {
                        I1(getClickToAsrTitle(), "", "", false);
                    } else {
                        I1(getStartTitle(), "", "", false);
                    }
                    this.f12224t = false;
                    break;
                case 4:
                    I1(getClickToAsrTitle(), "", "", false);
                    this.f12224t = true;
                    break;
                case 5:
                    I1(getSugWordsTitle(), "", "", false);
                    break;
                case 6:
                case 7:
                case 8:
                    I1(getPauseTitle(), getEncourageRetryHint(), "", false);
                    break;
                case 9:
                    I1(getNetworkFailTitle(), getNetworkFailHint(), "", false);
                    break;
                case 10:
                    I1(getNetworkNotAvailableTitle(), getNetworkNotAvailableHint(), "", true);
                    break;
            }
        }
        switch (C1173760gXb.LIZ[signal.ordinal()]) {
            case 1:
            case 2:
            case 3:
                D1();
                if (this.f12224t) {
                    I1(getClickToAsrTitle(), getMoveUpToCancelHint(), "", false);
                } else {
                    I1(getStartTitle(), getMoveUpToCancelHint(), "", false);
                }
                this.f12224t = false;
                break;
            case 4:
                I1(getClickToAsrTitle(), "", "", false);
                this.f12224t = true;
                break;
            case 5:
                I1(getSugWordsTitle(), getEncourageIncreaseVolumeHint(), "", false);
                break;
            case 6:
            case 7:
            case 8:
                I1(getPauseTitle(), getEncourageRetryHint(), "", false);
                break;
            case 9:
                I1(getNetworkFailTitle(), getNetworkFailHint(), "", false);
                break;
            case 10:
                I1(getNetworkNotAvailableTitle(), getNetworkNotAvailableHint(), "", true);
                break;
            case 11:
                D1();
                break;
            case 12:
                this.b.setVisibility(4);
                this.c.setVisibility(4);
                this.d.setVisibility(4);
                this.f.setVisibility(0);
                this.g.setVisibility(0);
                this.f.playAnimation();
                break;
            case 13:
                D1();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VosTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VosTextView(final Context context, AttributeSet attributeSet, int i) {
        String str;
        FragmentActivity fragmentActivity;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d0e41, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xpe);
        this.c = duxTextView;
        final DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._26j_res_0x7f0abd2c);
        this.d = duxTextView2;
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jb1);
        this.e = duxImageView;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.n_r_res_0x7f0a5f3e);
        this.f = lottieAnimationView;
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_cancel);
        this.h = LazyKt__LazyJVMKt.lazy(new Function0<C1173730gXY>() { // from class: com.ss.android.ugc.aweme.search.vos.view.VosTextView$vosViewModel$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1173730gXY invoke() {
                FragmentActivity fragmentActivity2;
                Context context2 = context;
                if (!(context2 instanceof FragmentActivity) || (fragmentActivity2 = (FragmentActivity) context2) == null) {
                    return null;
                }
                return (C1173730gXY) ViewModelProviders.of(fragmentActivity2).get(C1173730gXY.class);
            }
        });
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ViewOnClickListenerC1231504l4(500L, new ALambdaS857S0100000_26(fragmentActivity, 1137)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ViewOnClickListenerC1231504l4(500L, new ALambdaS857S0100000_26(fragmentActivity, 1138)));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(duxTextView2.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0gXM
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int maxResultLines;
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vos.v.VosTextView$2$1", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHereDetail(e.toString());
                }
                if (duxTextView2.getLineHeight() != 0 && duxTextView2.getMeasuredHeight() / duxTextView2.getLineHeight() > 0) {
                    maxResultLines = duxTextView2.getMeasuredHeight() / duxTextView2.getLineHeight();
                } else {
                    maxResultLines = 1;
                }
                if (this.getMaxResultLines() > 0) {
                    maxResultLines = this.getMaxResultLines();
                }
                if (duxTextView2.getLineCount() > maxResultLines) {
                    int length = duxTextView2.getText().length();
                    if (duxTextView2.getLayout() != null) {
                        String strSubstring = duxTextView2.getText().toString().substring((length - duxTextView2.getLayout().getLineEnd(maxResultLines - 1)) + 1, length);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        duxTextView2.setText(context.getString(R.string.__res_0x7f117a0a, strSubstring));
                    }
                }
            }
        });
        lottieAnimationView.disableAsyncDraw();
        if (C0Z8X.LIZ(context)) {
            str = "voice/cancel_dark.json";
        } else {
            str = "voice/cancel_light.json";
        }
        lottieAnimationView.setAnimation(str);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 1149));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 1147));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 1141));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 1140));
        this.f12223m = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 1144));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 1143));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 1146));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 1145));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 1139));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 1142));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 1148));
    }

    public final void I1(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, boolean z) {
        this.b.setText(charSequence);
        this.c.setText(charSequence2);
        this.d.setText(charSequence3);
        if (z) {
            this.e.setVisibility(0);
            this.c.setClickable(true);
        } else {
            this.e.setVisibility(8);
            this.c.setClickable(false);
        }
    }
}
