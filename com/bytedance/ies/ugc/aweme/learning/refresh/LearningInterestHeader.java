package com.bytedance.ies.ugc.aweme.learning.refresh;

import X.C0XNL;
import X.C1362820lSX;
import X.C2287911EaA;
import X.InterfaceC1395360mJ1;
import X.InterfaceC2287951EaE;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.ies.ugc.aweme.learning.experiment.LearningFeedVideoCardExperiment;
import com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshLayout;
import com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshState;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class LearningInterestHeader extends FrameLayout implements InterfaceC2287951EaE {
    public final TextView a;
    public final DoubleColorBallAnimationView b;
    public BulletCardView c;
    public InterfaceC1395360mJ1 d;
    public final Lazy e;
    public final Lazy f;
    public boolean g;
    public int h;
    public boolean i;
    public boolean j;
    public final Lazy k;

    @Override // X.InterfaceC2287951EaE
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC2287951EaE
    public final void onFinish() {
    }

    public final BulletCardView getInterestCard() {
        return this.c;
    }

    private final C1362820lSX getConfig() {
        return (C1362820lSX) this.e.getValue();
    }

    private final CharSequence getInterestText() {
        return (CharSequence) this.f.getValue();
    }

    private final BehaviorSubject<Boolean> getTwoLevelVisible() {
        return (BehaviorSubject) this.k.getValue();
    }

    @Override // X.InterfaceC2287951EaE
    public final void LIZ() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.b;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        this.a.setText(getContext().getText(R.string.__res_0x7f115066));
        this.b.LIZIZ();
        this.c.setAlpha(0.0f);
    }

    public final void LJFF() {
        this.a.setText("");
        this.a.setAlpha(1.0f);
        this.c.setAlpha(0.0f);
        this.b.LIZJ();
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.b;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(8);
        }
        LJI(true);
    }

    public final void setVisible(boolean z) {
        this.j = z;
    }

    @Override // X.InterfaceC2287951EaE
    public final void LJ(int i) {
        setTranslationY(i);
    }

    public final void setInterestCard(BulletCardView bulletCardView) {
        Intrinsics.checkNotNullParameter(bulletCardView, "<set-?>");
        this.c = bulletCardView;
    }

    public final void setEnableInterest(boolean z) {
        this.g = z;
        InterfaceC1395360mJ1 interfaceC1395360mJ1 = this.d;
        if (interfaceC1395360mJ1 != null) {
            interfaceC1395360mJ1.LIZ(z);
        }
    }

    public final void setTwoLevelHeight(int i) {
        this.h = i;
        InterfaceC1395360mJ1 interfaceC1395360mJ1 = this.d;
        if (interfaceC1395360mJ1 != null) {
            interfaceC1395360mJ1.LIZIZ(i);
        }
    }

    public final void LJI(boolean z) {
        ViewParent parent;
        if (this.i == z) {
            return;
        }
        this.i = z;
        ViewParent parent2 = getParent();
        if (parent2 != null) {
            parent = parent2.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            viewGroup.setClipChildren(z);
            viewGroup.setClipToPadding(z);
        }
    }

    public final void setLynxView(LynxView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final View viewFindViewByIdSelector = view.findViewByIdSelector("tasteBuilder");
        if (viewFindViewByIdSelector != null) {
            TimonTransmit.android_view_View_post(viewFindViewByIdSelector, new Runnable() { // from class: X.0mJ0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.setTwoLevelHeight(viewFindViewByIdSelector.getMeasuredHeight());
                }
            });
        }
    }

    @Override // X.InterfaceC2287951EaE
    public final void LIZJ(InterfaceC1395360mJ1 refreshLayout) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        this.d = refreshLayout;
        LearningRefreshLayout learningRefreshLayoutLIZJ = refreshLayout.LIZJ(getConfig().LIZIZ);
        learningRefreshLayoutLIZJ.q = getConfig().LIZ;
        learningRefreshLayoutLIZJ.u = this.g;
        learningRefreshLayoutLIZJ.f7737t = this.h;
        this.c.setAlpha(0.0f);
        LJFF();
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.ref.LearningInterestHeader", "com_bytedance_ies_ugc_aweme_learning_refresh_LearningInterestHeader_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2287951EaE
    public final void LIZIZ(LearningRefreshState state) throws Throwable {
        Context context;
        int i;
        Context context2;
        Intrinsics.checkNotNullParameter(state, "state");
        switch (C2287911EaA.LIZ[state.ordinal()]) {
            case 1:
                LJFF();
                break;
            case 2:
                this.a.setText(getContext().getText(R.string.__res_0x7f115065));
                break;
            case 3:
                TextView textView = this.a;
                if (this.g) {
                    context = getContext();
                    i = R.string.__res_0x7f115068;
                } else {
                    context = getContext();
                    i = R.string.__res_0x7f115067;
                }
                textView.setText(context.getText(i));
                break;
            case 4:
                if (this.j && (context2 = getContext()) != null) {
                    while (!(context2 instanceof Activity)) {
                        context2 = ((ContextWrapper) context2).getBaseContext();
                        if (context2 == null) {
                            break;
                        }
                    }
                    Activity activity = (Activity) context2;
                    if (activity != null) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2164, this, false);
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.omf);
                        textView2.setText(textView2.getContext().getString(R.string.__res_0x7f11505c));
                        DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                        builder.setUseDefaultView(false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        builder.setView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        builder.LJI = false;
                        builder.LJFF = false;
                        builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                        builder.setNeedArrow(false);
                        builder.setNeedShadow(false);
                        builder.LJJIJ = true;
                        builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        builder.build().show(this, 80, true);
                        break;
                    }
                }
                break;
            case 5:
                getTwoLevelVisible().onNext(Boolean.FALSE);
                break;
            case 6:
                getTwoLevelVisible().onNext(Boolean.TRUE);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LearningInterestHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(144));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 76));
        this.i = true;
        this.j = true;
        this.k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(132));
        View.inflate(getContext(), R.layout.__res_0x7f0d2167, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.omb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.old);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DoubleColorBallAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.olr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (BulletCardView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (LearningFeedVideoCardExperiment.LIZ()) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        }
    }

    @Override // X.InterfaceC2287951EaE
    public final void LIZLLL(int i, int i2) {
        InterfaceC1395360mJ1 interfaceC1395360mJ1;
        LearningRefreshState currentState;
        LearningRefreshState currentState2;
        if (this.g) {
            if (i >= getConfig().LJ) {
                InterfaceC1395360mJ1 interfaceC1395360mJ12 = this.d;
                if (interfaceC1395360mJ12 != null) {
                    currentState2 = interfaceC1395360mJ12.getCurrentState();
                } else {
                    currentState2 = null;
                }
                if (currentState2 != LearningRefreshState.Refreshing) {
                    this.c.setAlpha(1.0f - ((i2 - i) / (i2 - getConfig().LJ)));
                    this.a.setAlpha(0.0f);
                    LJI(false);
                    return;
                }
            }
            if (i >= getConfig().LIZIZ && i <= getConfig().LJ && (interfaceC1395360mJ1 = this.d) != null && (currentState = interfaceC1395360mJ1.getCurrentState()) != null && currentState.isDragging()) {
                if (!TextUtils.equals(this.a.getText(), getInterestText())) {
                    this.a.setText(getInterestText());
                }
                this.a.setAlpha((getConfig().LJ - i) / (getConfig().LJ - getConfig().LIZIZ));
                this.c.setAlpha(0.0f);
                return;
            }
            if (i > getConfig().LIZ) {
                return;
            }
            this.c.setAlpha(0.0f);
            LJI(true);
        }
    }
}
