package com.ss.android.ugc.aweme.search.voice.module;

import X.AbstractC1172890gWC;
import X.C1172960gWJ;
import X.C1173420gX3;
import X.C511050JuG;
import X.InterfaceC1163310gGk;
import X.InterfaceC1172770gW0;
import X.InterfaceC1172940gWH;
import Y.AObjectS164S0100000_26;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.transition.ChangeBounds;
import androidx.transition.Fade;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchScrollerViewModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp;
import com.ss.android.ugc.aweme.search.voice.component.VosComponentImpl;
import com.ss.android.ugc.aweme.search.voice.entrance.VosEntranceItem;
import com.ss.android.ugc.aweme.search.voice.view.VosContainer;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class MidFullPageUiModule extends AbstractC1172890gWC {
    public final String LJIJI;
    public final String LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public final C1172960gWJ LJJ;
    public final Lazy LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;
    public Integer LJJIII;
    public C1172960gWJ LJJIIJ;
    public final AObjectS164S0100000_26 LJJIIJZLJL;
    public final AObjectS164S0100000_26 LJJIIZ;

    @Override // X.AbstractC1172890gWC
    public final InterfaceC1172770gW0 LJ() {
        return this.LJJ;
    }

    @Override // X.AbstractC1172890gWC
    public final String LJFF() {
        return this.LJIJJLI;
    }

    @Override // X.AbstractC1172890gWC
    public final String LJI() {
        return this.LJIJI;
    }

    @Override // X.AbstractC1172890gWC
    public final String LJIIIIZZ() {
        return this.LJIL;
    }

    @Override // X.AbstractC1172890gWC
    public final String LJIIJ() {
        return this.LJIJJ;
    }

    @Override // X.AbstractC1172890gWC
    public final InterfaceC1172940gWH LJII() {
        return (InterfaceC1172940gWH) this.LJJI.getValue();
    }

    @Override // X.AbstractC1172890gWC
    public final void LJIIL() {
        super.LJIIL();
        ((SearchScrollerViewModel) ViewModelProviders.of(this.LIZ.a.LIZ).get(SearchScrollerViewModel.class)).al1().observe(this.LIZ.a.LIZIZ, new C511050JuG(new ALambdaS910S0100000_26(this, 651)));
    }

    @Override // X.AbstractC1172890gWC
    public final void LJIIZILJ() {
        C1173420gX3 c1173420gX3LJJI;
        if (!this.LJIIL) {
            return;
        }
        if ((this.LIZ.LIZLLL().Gl1() || this.LIZ.LIZLLL().Bl1() || this.LIZ.LIZLLL().yl1().getValue() == null) && (c1173420gX3LJJI = LJJI()) != null) {
            TimonTransmit.android_view_View_post(c1173420gX3LJJI, new Runnable() { // from class: X.0gX4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (Intrinsics.areEqual((Float) ((LiveData) this.a.LIZ.a.LIZLLL().j.getValue()).getValue(), 1.0f)) {
                        this.a.LJJIFFI();
                    } else {
                        IMExtKt.LJIIJ((LiveData) this.a.LIZ.a.LIZLLL().j.getValue(), this.a.LIZLLL(), this.a.LJJIIZ);
                    }
                }
            });
        }
    }

    public final C1173420gX3 LJJI() {
        Object objCreateFailure;
        try {
            objCreateFailure = this.LJJ.R();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.voi.mod.MidFullPageUiModule", "getEntranceView", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C1173420gX3) objCreateFailure;
    }

    public final void LJJIII() {
        ConstraintLayout.LayoutParams layoutParams;
        C1173420gX3 c1173420gX3LJJI = LJJI();
        if (c1173420gX3LJJI == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = c1173420gX3LJJI.getLayoutParams();
        if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
            layoutParams = (ConstraintLayout.LayoutParams) layoutParams2;
            if (layoutParams != null) {
                layoutParams.bottomToTop = R.id.jpy;
                int i = C1173420gX3.l;
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = C1173420gX3.f2971t - C1173420gX3.q;
            }
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1173420gX3LJJI, layoutParams);
    }

    public final void LJJIIJ() {
        ConstraintLayout.LayoutParams layoutParams;
        C1173420gX3 c1173420gX3LJJI = LJJI();
        if (c1173420gX3LJJI == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = c1173420gX3LJJI.getLayoutParams();
        if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
            layoutParams = (ConstraintLayout.LayoutParams) layoutParams2;
            if (layoutParams != null) {
                layoutParams.bottomToTop = R.id.jpx;
                int i = C1173420gX3.l;
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = C1173420gX3.f2971t - C1173420gX3.q;
            }
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1173420gX3LJJI, layoutParams);
    }

    public final void LJJIIZ() {
        Integer value = this.LIZ.LIZLLL().yl1().getValue();
        if (value != null && value.intValue() != 2 && value.intValue() != 1) {
            return;
        }
        ((VosComponentImpl) this.LIZ).LJJIFFI(false);
    }

    @Override // X.AbstractC1172890gWC
    public final void LJIJ() {
        if (!this.LJIIL) {
            return;
        }
        Integer value = this.LIZ.LIZLLL().yl1().getValue();
        if (this.LIZ.LIZLLL().Gl1() || this.LIZ.LIZLLL().Bl1() || value == null) {
            this.LJJIII = value;
            C1173420gX3 c1173420gX3LJJI = LJJI();
            if (c1173420gX3LJJI != null) {
                TimonTransmit.android_view_View_post(c1173420gX3LJJI, new Runnable() { // from class: X.0gX5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (Intrinsics.areEqual((Float) ((LiveData) this.a.LIZ.a.LIZLLL().j.getValue()).getValue(), 1.0f)) {
                            this.a.LJJII();
                        } else {
                            IMExtKt.LJIIJ((LiveData) this.a.LIZ.a.LIZLLL().j.getValue(), this.a.LIZLLL(), this.a.LJJIIJZLJL);
                        }
                    }
                });
            }
            LJIIJJI().d++;
            if (!this.LJJII) {
                LJJIIZ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII() {
        /*
            r13 = this;
            r5 = r13
            com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent r0 = r5.LIZ
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r0.LIZLLL()
            boolean r0 = r0.Gl1()
            r2 = 0
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp$Config r0 = com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp.LIZ()
            if (r0 == 0) goto L7a
            java.lang.String r4 = r0.getSugKeyboardEntranceState()
        L18:
            androidx.transition.TransitionListenerAdapter r12 = r5.LJJIIJZLJL(r4)
            r6 = 200(0xc8, double:9.9E-322)
            r8 = r6
            r10 = r6
            r5.LJIL(r6, r8, r10, r12)
            boolean r0 = r5.LJJII
            if (r0 == 0) goto L2d
            r0 = 0
            r5.LJJII = r0
            r5.LJJIIZ()
        L2d:
            X.0gX3 r3 = r5.LJJI()
            if (r3 == 0) goto L4f
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            boolean r0 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r0 == 0) goto L4c
            r2 = r1
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r2 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r2
            if (r2 == 0) goto L4c
            r0 = 2131378768(0x7f0a4250, float:1.8377778E38)
            r2.bottomToTop = r0
            int r1 = X.C1173420gX3.s
            int r0 = X.C1173420gX3.q
            int r1 = r1 - r0
            r2.rightMargin = r1
        L4c:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r2)
        L4f:
            r5.LJJ(r4)
            return
        L53:
            com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent r0 = r5.LIZ
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r0.LIZLLL()
            boolean r0 = r0.Bl1()
            if (r0 != 0) goto L6f
            com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent r0 = r5.LIZ
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r0.LIZLLL()
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.yl1()
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L7a
        L6f:
            com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp$Config r0 = com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp.LIZ()
            if (r0 == 0) goto L7a
            java.lang.String r4 = r0.getMidKeyboardEntranceState()
            goto L18
        L7a:
            r4 = r2
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.voice.module.MidFullPageUiModule.LJJII():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI() {
        /*
            r13 = this;
            r5 = r13
            com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent r0 = r5.LIZ
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r0.LIZLLL()
            boolean r0 = r0.Gl1()
            r3 = 0
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp$Config r0 = com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp.LIZ()
            if (r0 == 0) goto La5
            java.lang.String r2 = r0.getSugBottomEntranceState()
        L18:
            androidx.transition.TransitionListenerAdapter r12 = r5.LJJIIJZLJL(r2)
            r6 = 200(0xc8, double:9.9E-322)
            r8 = r6
            r10 = r6
            r5.LJIL(r6, r8, r10, r12)
            com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent r0 = r5.LIZ
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r0.LIZLLL()
            boolean r0 = r0.Gl1()
            if (r0 == 0) goto L55
            X.0gX3 r4 = r5.LJJI()
            if (r4 == 0) goto L51
            android.view.ViewGroup$LayoutParams r1 = r4.getLayoutParams()
            boolean r0 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r0 == 0) goto L4e
            r3 = r1
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r3 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r3
            if (r3 == 0) goto L4e
            r0 = 2131378766(0x7f0a424e, float:1.8377774E38)
            r3.bottomToTop = r0
            int r1 = X.C1173420gX3.s
            int r0 = X.C1173420gX3.q
            int r1 = r1 - r0
            r3.rightMargin = r1
        L4e:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r3)
        L51:
            r5.LJJ(r2)
            return
        L55:
            com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent r0 = r5.LIZ
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r0.LIZLLL()
            boolean r0 = r0.Bl1()
            if (r0 != 0) goto L71
            com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent r0 = r5.LIZ
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r0.LIZLLL()
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.yl1()
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L51
        L71:
            boolean r0 = r5.LJJIFFI
            if (r0 == 0) goto L79
            r5.LJJIII()
            goto L51
        L79:
            r5.LJJIIJ()
            goto L51
        L7d:
            com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent r0 = r5.LIZ
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r0.LIZLLL()
            boolean r0 = r0.Bl1()
            if (r0 != 0) goto L99
            com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent r0 = r5.LIZ
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r0.LIZLLL()
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.yl1()
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto La5
        L99:
            com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp$Config r0 = com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp.LIZ()
            if (r0 == 0) goto La5
            java.lang.String r2 = r0.getMidBottomEntranceState()
            goto L18
        La5:
            r2 = r3
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.voice.module.MidFullPageUiModule.LJJIFFI():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MidFullPageUiModule(VosComponentImpl component) {
        super(component);
        Intrinsics.checkNotNullParameter(component, "component");
        this.LJIJI = "MidFullPageUiModule";
        this.LJIJJ = "search_mid_full_page";
        this.LJIJJLI = "a1128.b6573.c863482.d0";
        this.LJIL = "a1128.b6573.c72706.d0";
        C1172960gWJ c1172960gWJ = this.LJJIIJ;
        if (c1172960gWJ == null) {
            c1172960gWJ = new C1172960gWJ(this);
            c1172960gWJ.LJ = 17;
            this.LJJIIJ = this.LJJ;
        }
        this.LJJ = c1172960gWJ;
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1081));
        this.LJJII = true;
        this.LJJIIJZLJL = new AObjectS164S0100000_26(this, 201);
        this.LJJIIZ = new AObjectS164S0100000_26(this, CameraPositionSearchWaitTime.DEFAULT);
    }

    public final TransitionListenerAdapter LJJIIJZLJL(String str) {
        Float fValueOf;
        final float aiEntranceButtonAlpha;
        AiEntranceButtonConfigExp.Config config = AiEntranceButtonConfigExp.LIZ;
        boolean zAreEqual = Intrinsics.areEqual(str, "ai_dilute");
        C1173420gX3 c1173420gX3LJJI = LJJI();
        if (c1173420gX3LJJI != null) {
            fValueOf = Float.valueOf(c1173420gX3LJJI.getAlpha());
        } else {
            fValueOf = null;
        }
        AiEntranceButtonConfigExp.Config configLIZ = AiEntranceButtonConfigExp.LIZ();
        if (configLIZ != null) {
            aiEntranceButtonAlpha = configLIZ.getAiEntranceButtonAlpha();
        } else {
            aiEntranceButtonAlpha = 0.75f;
        }
        if (zAreEqual) {
            if (Intrinsics.areEqual(fValueOf, aiEntranceButtonAlpha)) {
                return null;
            }
            return new TransitionListenerAdapter() { // from class: X.0gdf
                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                public final void onTransitionStart(Transition transition) {
                    Float fValueOf2;
                    C1173420gX3 c1173420gX3LJJI2;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate;
                    ViewPropertyAnimator duration;
                    ViewPropertyAnimator viewPropertyAnimatorAlpha;
                    Intrinsics.checkNotNullParameter(transition, "transition");
                    C1173420gX3 c1173420gX3LJJI3 = this.a.LJJI();
                    if (c1173420gX3LJJI3 != null) {
                        fValueOf2 = Float.valueOf(c1173420gX3LJJI3.getAlpha());
                    } else {
                        fValueOf2 = null;
                    }
                    if (!Intrinsics.areEqual(fValueOf2, aiEntranceButtonAlpha) && (c1173420gX3LJJI2 = this.a.LJJI()) != null && (viewPropertyAnimatorAnimate = c1173420gX3LJJI2.animate()) != null && (duration = viewPropertyAnimatorAnimate.setDuration(200L)) != null && (viewPropertyAnimatorAlpha = duration.alpha(aiEntranceButtonAlpha)) != null) {
                        viewPropertyAnimatorAlpha.start();
                    }
                }
            };
        }
        if (Intrinsics.areEqual(fValueOf, 1.0f)) {
            return null;
        }
        return new TransitionListenerAdapter() { // from class: X.0gdg
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            public final void onTransitionStart(Transition transition) {
                Float fValueOf2;
                C1173420gX3 c1173420gX3LJJI2;
                ViewPropertyAnimator viewPropertyAnimatorAnimate;
                ViewPropertyAnimator duration;
                ViewPropertyAnimator viewPropertyAnimatorAlpha;
                Intrinsics.checkNotNullParameter(transition, "transition");
                C1173420gX3 c1173420gX3LJJI3 = this.a.LJJI();
                if (c1173420gX3LJJI3 != null) {
                    fValueOf2 = Float.valueOf(c1173420gX3LJJI3.getAlpha());
                } else {
                    fValueOf2 = null;
                }
                if (!Intrinsics.areEqual(fValueOf2, 1.0f) && (c1173420gX3LJJI2 = this.a.LJJI()) != null && (viewPropertyAnimatorAnimate = c1173420gX3LJJI2.animate()) != null && (duration = viewPropertyAnimatorAnimate.setDuration(200L)) != null && (viewPropertyAnimatorAlpha = duration.alpha(1.0f)) != null) {
                    viewPropertyAnimatorAlpha.start();
                }
            }
        };
    }

    public final void LJJ(String str) {
        C1173420gX3 c1173420gX3LJJI;
        DuxTextView titleView;
        C1173420gX3 c1173420gX3LJJI2;
        DuxTextView titleView2;
        if (str != null) {
            int iHashCode = str.hashCode();
            DuxTextView titleView3 = null;
            if (iHashCode != -810696275) {
                if (iHashCode != -627567394) {
                    if (iHashCode != 3112) {
                        if (iHashCode != 458789814 || !str.equals("ai_dilute")) {
                            return;
                        }
                    } else if (!str.equals("ai")) {
                        return;
                    }
                    C1173420gX3 c1173420gX3LJJI3 = LJJI();
                    if (c1173420gX3LJJI3 == null) {
                        return;
                    }
                    c1173420gX3LJJI3.E1(c1173420gX3LJJI3.getEntranceLeft(), false);
                    c1173420gX3LJJI3.E1(c1173420gX3LJJI3.getEntranceLine(), false);
                    VosEntranceItem entranceRight = c1173420gX3LJJI3.getEntranceRight();
                    if (entranceRight != null) {
                        titleView3 = entranceRight.getTitleView();
                    }
                    c1173420gX3LJJI3.E1(titleView3, false);
                    c1173420gX3LJJI3.I1(c1173420gX3LJJI3.a);
                    int i = C1173420gX3.l;
                    c1173420gX3LJJI3.P1(i);
                    c1173420gX3LJJI3.L1(i, i);
                    c1173420gX3LJJI3.Q1(i);
                    return;
                }
                if (!str.equals("vos_ai_txt") || (c1173420gX3LJJI2 = LJJI()) == null) {
                    return;
                }
                c1173420gX3LJJI2.E1(c1173420gX3LJJI2.getEntranceLeft(), true);
                c1173420gX3LJJI2.E1(c1173420gX3LJJI2.getEntranceRight(), true);
                c1173420gX3LJJI2.E1(c1173420gX3LJJI2.getEntranceLine(), true);
                VosEntranceItem entranceLeft = c1173420gX3LJJI2.getEntranceLeft();
                if (entranceLeft != null) {
                    titleView2 = entranceLeft.getTitleView();
                } else {
                    titleView2 = null;
                }
                c1173420gX3LJJI2.E1(titleView2, true);
                VosEntranceItem entranceRight2 = c1173420gX3LJJI2.getEntranceRight();
                if (entranceRight2 != null) {
                    titleView3 = entranceRight2.getTitleView();
                }
                c1173420gX3LJJI2.E1(titleView3, true);
                c1173420gX3LJJI2.I1(C1173420gX3.p);
                int i2 = C1173420gX3.n;
                c1173420gX3LJJI2.P1(i2);
                c1173420gX3LJJI2.L1(i2, i2);
                c1173420gX3LJJI2.T1(i2);
                return;
            }
            if (!str.equals("vos_ai") || (c1173420gX3LJJI = LJJI()) == null) {
                return;
            }
            c1173420gX3LJJI.E1(c1173420gX3LJJI.getEntranceLeft(), true);
            c1173420gX3LJJI.E1(c1173420gX3LJJI.getEntranceRight(), true);
            c1173420gX3LJJI.E1(c1173420gX3LJJI.getEntranceLine(), true);
            VosEntranceItem entranceLeft2 = c1173420gX3LJJI.getEntranceLeft();
            if (entranceLeft2 != null) {
                titleView = entranceLeft2.getTitleView();
            } else {
                titleView = null;
            }
            c1173420gX3LJJI.E1(titleView, false);
            VosEntranceItem entranceRight3 = c1173420gX3LJJI.getEntranceRight();
            if (entranceRight3 != null) {
                titleView3 = entranceRight3.getTitleView();
            }
            c1173420gX3LJJI.E1(titleView3, false);
            c1173420gX3LJJI.I1(C1173420gX3.p);
            int i3 = C1173420gX3.o;
            c1173420gX3LJJI.P1(i3);
            int i4 = C1173420gX3.f2970m;
            c1173420gX3LJJI.L1(i3, i4);
            c1173420gX3LJJI.T1(i4);
        }
    }

    @Override // X.AbstractC1172890gWC
    public final void LJIILLIIL(int i, int i2) {
        InterfaceC1163310gGk interfaceC1163310gGkLJ;
        InterfaceC1163310gGk interfaceC1163310gGkLJ2;
        if (!this.LJIIL) {
            return;
        }
        if (i == 0) {
            ((VosComponentImpl) this.LIZ).LJIL(false);
            return;
        }
        String midKeyboardEntranceState = null;
        if (i == 2) {
            if (i2 == 2 || (interfaceC1163310gGkLJ2 = this.LIZ.LJ()) == null || !interfaceC1163310gGkLJ2.isKeyboardShowing()) {
                return;
            }
            AiEntranceButtonConfigExp.Config configLIZ = AiEntranceButtonConfigExp.LIZ();
            if (configLIZ != null) {
                midKeyboardEntranceState = configLIZ.getSugKeyboardEntranceState();
            }
            LJIL(300L, 300L, 300L, LJJIIJZLJL(midKeyboardEntranceState));
            LJJ(midKeyboardEntranceState);
            LJJIIZ();
            return;
        }
        if (i != 1 || i2 == 1 || (interfaceC1163310gGkLJ = this.LIZ.LJ()) == null || !interfaceC1163310gGkLJ.isKeyboardShowing() || this.LJJIII == null) {
            return;
        }
        AiEntranceButtonConfigExp.Config configLIZ2 = AiEntranceButtonConfigExp.LIZ();
        if (configLIZ2 != null) {
            midKeyboardEntranceState = configLIZ2.getMidKeyboardEntranceState();
        }
        LJIL(300L, 300L, 300L, LJJIIJZLJL(midKeyboardEntranceState));
        LJJ(midKeyboardEntranceState);
        LJJIIZ();
    }

    public final void LJIL(long j, long j2, long j3, Transition.TransitionListener transitionListener) {
        VosContainer vosContainerLJIIIZ = LJIIIZ();
        if (!vosContainerLJIIIZ.isAttachedToWindow()) {
            return;
        }
        TransitionManager.LIZ(vosContainerLJIIIZ);
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        Fade fade = new Fade(2);
        Fade fade2 = new Fade(1);
        changeBounds.setDuration(j);
        fade.setDuration(j2);
        fade2.setDuration(j3);
        transitionSet.addTransition(fade);
        transitionSet.addTransition(fade2);
        transitionSet.addTransition(changeBounds);
        if (transitionListener != null) {
            transitionSet.addListener(transitionListener);
        }
        TransitionManager.beginDelayedTransition(vosContainerLJIIIZ, transitionSet);
    }
}
