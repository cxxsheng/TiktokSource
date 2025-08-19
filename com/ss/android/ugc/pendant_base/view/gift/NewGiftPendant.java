package com.ss.android.ugc.pendant_base.view.gift;

import X.AbstractC1131440fRL;
import X.C0XNL;
import X.C1126410fJE;
import X.C1126880fJz;
import X.C1127020fKD;
import X.C1127030fKE;
import X.C1127160fKR;
import X.C1128930fNI;
import X.C1129950fOw;
import X.C1131470fRO;
import X.C1131520fRT;
import X.C1131570fRY;
import X.C1131640fRf;
import X.C1134070fVa;
import X.C288640BCx;
import X.InterfaceC1126280fJ1;
import X.InterfaceC1130730fQC;
import X.InterfaceC1131650fRg;
import X.InterfaceC1131660fRh;
import X.InterfaceC1131670fRi;
import X.InterfaceC1133400fUV;
import Y.AConsumerS112S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.textswitcher.DuxTextSwitcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.config.PendantType;
import com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition;
import com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class NewGiftPendant extends C1126880fJz implements InterfaceC1130730fQC {
    public final PendantType C;
    public Map<Integer, View> D;
    public final String E;
    public final ImageView F;
    public final SimpleRoundProgress G;
    public final NewGiftCenterBlock H;
    public final ShoppingCoinCenterBlock I;

    /* renamed from: J, reason: collision with root package name */
    public final C1131520fRT f14074J;
    public final RightExtendNewGiftBlock K;
    public final C288640BCx L;
    public final C1131570fRY M;
    public float N;

    /* renamed from: O, reason: collision with root package name */
    public final AtomicBoolean f14075O;
    public final C1127160fKR P;
    public final C1134070fVa Q;
    public final C1126410fJE R;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d20ee;
    }

    @Override // X.C1126880fJz, X.InterfaceC1128660fMr
    public final void LJ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.C1126880fJz, X.C1130750fQE
    public final void LLZLLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setHidingAllowance(boolean z) {
    }

    public final C1131520fRT getAllowanceNewGiftBlock() {
        return this.f14074J;
    }

    public final C1131570fRY getBottomExtendBlock() {
        return this.M;
    }

    public final C1134070fVa getCapsuleBlock() {
        return this.Q;
    }

    public final PendantType getPendantType() {
        return this.C;
    }

    public final RightExtendNewGiftBlock getRightExtendGiftBlock() {
        return this.K;
    }

    public final float getSafeBottomMargin() {
        return this.N;
    }

    public final C288640BCx getShoppingNormalRightExtendBlock() {
        return this.L;
    }

    public final C1127160fKR getViceBlock() {
        return this.P;
    }

    public final AbstractC1131440fRL getCurrentBlock() {
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        if (GiftPendantStatusManager.LJFF()) {
            return this.I;
        }
        return this.H;
    }

    public final void c() {
        ALog.i(this.E, "showActiveView");
        getCurrentBlock().show();
        this.F.setVisibility(8);
        this.G.setVisibility(0);
        setTranslationX(0.0f);
    }

    public final void e() {
        ALog.i(this.E, "showNotActivatedView");
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        if (GiftPendantStatusManager.LJI()) {
            C1131470fRO c1131470fRO2 = GiftPendantStatusManager.LIZIZ;
            if (c1131470fRO2 != null) {
                c1131470fRO2.getClass();
            }
            this.F.setImageDrawable(GiftPendantStatusManager.LJ());
        }
        this.F.setVisibility(0);
        this.G.setVisibility(8);
        getCurrentBlock().hide();
        setTranslationX(0.0f);
    }

    @Override // X.C1130750fQE
    public float getBottomMargin() {
        String str = this.E;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBottomMargin:");
        sb.append(this.N);
        sb.append("   ");
        Lazy lazy = VideoPendantPosition.LIZ;
        sb.append(VideoPendantPosition.LJ);
        sb.append(' ');
        ALog.i(str, StringBuilderCache.release(sb));
        return this.N;
    }

    @Override // X.C1130750fQE, X.InterfaceC1130900fQT
    public final void release() {
        this.H.LJJLIIJ();
        this.I.release();
        this.K.release();
        this.L.release();
        this.M.release();
        this.P.getClass();
        C1134070fVa c1134070fVa = this.Q;
        DuxTextSwitcher duxTextSwitcherLJJIJL = c1134070fVa.LJJIJL();
        if (duxTextSwitcherLJJIJL != null) {
            duxTextSwitcherLJJIJL.LJ();
        }
        View view = c1134070fVa.b;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, c1134070fVa.g);
        }
    }

    public final void setSafeBottomMargin(float f) {
        this.N = f;
    }

    @Override // X.C1130750fQE, X.InterfaceC1126510fJO
    public final <T extends InterfaceC1133400fUV> T LJJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.R.query(clazz);
    }

    public final View a(int i) {
        if (this.D == null) {
            this.D = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.D.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.D.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C1126880fJz, X.C1130750fQE, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.gi.NewGiftPendant", "com_ss_android_ugc_pendant_base_view_gift_NewGiftPendant_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1126880fJz, X.InterfaceC1128660fMr
    public final void updateProgress(float f) {
        this.G.setProgress(f);
        getCurrentBlock().updateProgress(f);
        if (AccountProxyService.userService().isLogin()) {
            this.F.setVisibility(8);
        }
        this.G.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    @Override // X.C1126880fJz, X.InterfaceC1128660fMr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIFFJFJJ(X.C1129790fOg r7, final android.animation.Animator.AnimatorListener r8) {
        /*
            r6 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress r1 = r6.G
            r0 = 0
            r1.setProgress(r0)
            java.lang.Object r0 = r7.LJI
            java.lang.String r5 = r0.toString()
            int r0 = r5.length()
            r3 = 1
            if (r0 <= 0) goto L41
            X.0fRP r0 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZJ
            if (r0 == 0) goto L48
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto L48
            java.util.Iterator r4 = r0.iterator()
            r2 = 0
        L27:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L46
            java.lang.Object r1 = r4.next()
            X.0fRO r1 = (X.C1131470fRO) r1
            java.lang.String r0 = r1.LJIIIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L27
            com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZIZ = r1
            r2 = 1
            goto L27
        L41:
            X.0fRO r0 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZ
            com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZIZ = r0
            goto L4c
        L46:
            if (r2 != 0) goto L4c
        L48:
            X.0fRO r0 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZ
            com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZIZ = r0
        L4c:
            kotlin.jvm.internal.Ref$BooleanRef r2 = new kotlin.jvm.internal.Ref$BooleanRef
            r2.<init>()
            X.0fRT r0 = r6.f14074J
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L72
            X.0fRO r0 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZIZ
            if (r0 == 0) goto L72
            boolean r0 = r0.LJIIIIZZ()
            if (r0 != r3) goto L72
        L63:
            r2.element = r3
            X.0fRL r1 = r6.getCurrentBlock()
            com.ss.android.ugc.pendant_base.view.gift.NewGiftPendant$playOpenRedPacketAnimation$2 r0 = new com.ss.android.ugc.pendant_base.view.gift.NewGiftPendant$playOpenRedPacketAnimation$2
            r0.<init>()
            r1.LLIFFJFJJ(r7, r0)
            return
        L72:
            r3 = 0
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.view.gift.NewGiftPendant.LLIFFJFJJ(X.0fOg, android.animation.Animator$AnimatorListener):void");
    }

    public final void d(boolean z, boolean z2) {
        if (this.f14075O.get()) {
            ALog.i(this.E, "showAllowanceView already has show");
            return;
        }
        if (!z) {
            ALog.i(this.E, "showAllowanceView allowanceNeedHide = false");
            return;
        }
        if (z2) {
            C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZIZ;
            if (c1131470fRO != null) {
                long jLIZ = c1131470fRO.LIZ();
                if (jLIZ != -1) {
                    Observable.timer(jLIZ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(650), 172));
                }
            }
            ALog.i(this.E, "showAllowanceView isAnimatorStart duration = -1");
            return;
        }
        InterfaceC1131670fRi interfaceC1131670fRi = (InterfaceC1131670fRi) C1128930fNI.LIZ(InterfaceC1131670fRi.class);
        if (interfaceC1131670fRi != null) {
            interfaceC1131670fRi.LJJJI();
        }
        this.f14075O.set(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewGiftPendant(Context context, PendantType pendantType) throws Throwable {
        String strLIZIZ;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pendantType, "pendantType");
        this.C = pendantType;
        this.D = new LinkedHashMap();
        this.E = "NewGiftPendant";
        NewGiftCenterBlock newGiftCenterBlock = new NewGiftCenterBlock(this);
        this.H = newGiftCenterBlock;
        ShoppingCoinCenterBlock shoppingCoinCenterBlock = new ShoppingCoinCenterBlock(this);
        this.I = shoppingCoinCenterBlock;
        C1131520fRT c1131520fRT = new C1131520fRT(this);
        this.f14074J = c1131520fRT;
        this.K = new RightExtendNewGiftBlock(this);
        C288640BCx c288640BCx = new C288640BCx(this);
        this.L = c288640BCx;
        C1131570fRY c1131570fRY = new C1131570fRY(this);
        this.M = c1131570fRY;
        this.N = VideoPendantPosition.LJ;
        this.f14075O = new AtomicBoolean(false);
        C1127160fKR c1127160fKR = new C1127160fKR("ShoppingTab", this);
        this.P = c1127160fKR;
        C1134070fVa c1134070fVa = new C1134070fVa(this);
        this.Q = c1134070fVa;
        C1126410fJE c1126410fJE = new C1126410fJE(context);
        this.R = c1126410fJE;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayoutId(), this, true), R.id.progress);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.G = (SimpleRoundProgress) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        c1131520fRT.LJJIJL(c1126410fJE);
        newGiftCenterBlock.LJJIJL(c1126410fJE);
        shoppingCoinCenterBlock.LJJIJL(c1126410fJE);
        this.K.LJJIJL(this.R);
        c288640BCx.LJJIJL(c1126410fJE);
        c1131570fRY.LJJIJL(c1126410fJE);
        c1127160fKR.LIZLLL();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d279c, this, false);
        c1134070fVa.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        UIUtils.setViewVisibility(c1134070fVa.b, 8);
        ImageView imageView = (ImageView) a(R.id.n_s);
        this.F = imageView;
        a(R.id.w5s);
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        if (GiftPendantStatusManager.LJI()) {
            C1131470fRO c1131470fRO2 = GiftPendantStatusManager.LIZ;
            if (c1131470fRO2 != null) {
                c1131470fRO2.getClass();
            }
            imageView.setImageDrawable(GiftPendantStatusManager.LJ());
        }
        C1131470fRO c1131470fRO3 = GiftPendantStatusManager.LIZ;
        if (c1131470fRO3 != null) {
            strLIZIZ = c1131470fRO3.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (StringExtKt.isNotNullOrEmpty(strLIZIZ)) {
            SimpleRoundProgress simpleRoundProgress = (SimpleRoundProgress) a(R.id.progress);
            C1131470fRO c1131470fRO4 = GiftPendantStatusManager.LIZ;
            simpleRoundProgress.setProgressColor(C1127030fKE.LIZ(c1131470fRO4 != null ? c1131470fRO4.LIZIZ() : null));
        }
        c1126410fJE.LIZIZ(InterfaceC1126280fJ1.class, c1127160fKR);
        c1126410fJE.LIZIZ(InterfaceC1131660fRh.class, c1134070fVa);
        c1126410fJE.LIZIZ(InterfaceC1131650fRg.class, shoppingCoinCenterBlock);
    }

    public final AnimatorSet b(float f, float f2, boolean z) {
        ObjectAnimator objectAnimatorOfFloat;
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "translationX", f, f2);
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setInterpolator(C1127020fKD.LIZ());
            objectAnimatorOfFloat2.setInterpolator(C1127020fKD.LIZ());
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setInterpolator(C1127020fKD.LIZIZ());
            objectAnimatorOfFloat2.setInterpolator(C1127020fKD.LIZIZ());
        }
        objectAnimatorOfFloat.setDuration(350L);
        objectAnimatorOfFloat2.setDuration(350L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).after(0L);
        return animatorSet;
    }

    @Override // X.InterfaceC1130730fQC
    public final void LJJIJL(boolean z, boolean z2, final Animator.AnimatorListener animatorListener, float f) {
        AnimatorSet animatorSetB;
        new AnimatorSet();
        if (z) {
            if (z2) {
                animatorSetB = b(f, -UIUtils.dip2Px(getContext(), C1129950fOw.LIZ()), false);
            } else {
                setVisibility(8);
                LLZZZZ(3.0f, VideoPendantPosition.LIZIZ);
                return;
            }
        } else if (z2) {
            float f2 = -UIUtils.dip2Px(getContext(), C1129950fOw.LIZ());
            LLZZZZ(f2, VideoPendantPosition.LIZIZ);
            setVisibility(0);
            setAlpha(1.0f);
            animatorSetB = b(f2, UIUtils.dip2Px(getContext(), 3.0f), true);
        } else {
            VideoPendantPosition.LIZJ = 3.0f;
            setStayOnRight(false);
            LLZZZZ(-UIUtils.dip2Px(getContext(), C1129950fOw.LIZ()), VideoPendantPosition.LIZIZ);
            LLZZZZ(3.0f, VideoPendantPosition.LIZIZ);
            setVisibility(0);
            setAlpha(1.0f);
            return;
        }
        String str = this.E;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnimationStart ");
        sb.append(VideoPendantPosition.LIZIZ);
        ALog.i(str, StringBuilderCache.release(sb));
        TimonTransmit.android_animation_Animator_addListener(animatorSetB, new C1131640fRf(animatorListener) { // from class: X.0fRJ
            public DelegateAnimatorListener _d_p;

            @Override // X.C1131640fRf
            public final void LIZ() {
                VideoPendantPosition.LIZJ = 3.0f;
                this.LLZZZZ(3.0f, VideoPendantPosition.LIZIZ);
                String str2 = this.E;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onAnimationCancelOrEnd ");
                sb2.append(VideoPendantPosition.LIZIZ);
                ALog.i(str2, StringBuilderCache.release(sb2));
            }
        });
        animatorSetB.start();
    }
}
