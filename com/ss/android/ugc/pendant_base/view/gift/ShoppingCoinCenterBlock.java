package com.ss.android.ugc.pendant_base.view.gift;

import X.AbstractC1131440fRL;
import X.C1127030fKE;
import X.C1129790fOg;
import X.C1131470fRO;
import X.C1131630fRe;
import X.C1131640fRf;
import X.C1131760fRr;
import X.C1131770fRs;
import X.C1132940fTl;
import X.C1132970fTo;
import X.C1132990fTq;
import X.C1133010fTs;
import X.C1133020fTt;
import X.C1133030fTu;
import X.C1134490fWG;
import X.C1214150hak;
import X.InterfaceC1130430fPi;
import X.InterfaceC1131650fRg;
import X.InterfaceC1136760fZv;
import X.RunnableC1134460fWD;
import X.RunnableC1134530fWK;
import X.RunnableC1134540fWL;
import X.RunnableC1134760fWh;
import X.RunnableC1134990fX4;
import Y.AUListenerS210S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.gecko.loader.ResLoaderExtensionKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAllowanceService;
import com.ss.android.ugc.aweme.ui.FontType;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager;
import com.ss.android.ugc.pendant_base.view.gift.ShoppingCoinCenterBlock;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS169S0101000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class ShoppingCoinCenterBlock extends AbstractC1131440fRL implements InterfaceC1131650fRg {
    public final NewGiftPendant b;
    public final String c;
    public ViewGroup d;
    public LottieAnimationView e;
    public LottieAnimationView f;
    public ImageView g;
    public TextView h;
    public final C1134490fWG i;
    public C1129790fOg j;
    public AnimatorSet k;
    public final RunnableC1134530fWK l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC1134540fWL f14076m;
    public final RunnableC1134760fWh n;
    public final RunnableC1134460fWD o;
    public final RunnableC1134990fX4 p;
    public final C1131630fRe q;

    @Override // X.InterfaceC1131650fRg
    public final boolean LJJJJI() {
        return this.i.LIZIZ();
    }

    @Override // X.AbstractC1131440fRL
    public final boolean LJJJZ() {
        return LLLLL().isAnimating();
    }

    public final TextView LJJLJ() {
        TextView textView = this.h;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAwardTv");
        return null;
    }

    public final LottieAnimationView LLLFF() {
        LottieAnimationView lottieAnimationView = this.f;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mCoinFlyingLottieView");
        return null;
    }

    public final ImageView LLLIIL() {
        ImageView imageView = this.g;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mGiftDefaultView");
        return null;
    }

    public final ViewGroup LLLLJ() {
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mGiftLayout");
        return null;
    }

    public final LottieAnimationView LLLLL() {
        LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mGiftLottieView");
        return null;
    }

    @Override // X.InterfaceC1130010fP2
    public final void release() {
        this.i.getClass();
        LJJLIIJ();
    }

    @Override // X.InterfaceC1131650fRg
    public final String LLLJIL() {
        CharSequence text;
        AppCompatTextView appCompatTextView = this.i.c;
        if (appCompatTextView != null) {
            text = appCompatTextView.getText();
        } else {
            text = null;
        }
        return String.valueOf(text);
    }

    @Override // X.InterfaceC1130010fP2
    public final void hide() {
        if (this.d != null) {
            ALog.i(this.c, "hide");
            UIUtils.setViewVisibility(LLLLJ(), 8);
        }
    }

    public final void LLLLLLIL() {
        if (LLLLL().isAnimating()) {
            LLLLL().pauseAnimation();
        }
        LLLLL().setProgress(0.0f);
        LJJLIIJ();
        LLLLL().setVisibility(8);
        LLLIIL().setVisibility(0);
        LLZLLLL();
    }

    @Override // X.InterfaceC1130010fP2
    public final void show() {
        if (this.d != null) {
            ALog.i(this.c, "show");
            if (LLLLJ().getVisibility() != 0) {
                LLLLLL(new ALambdaS909S0100000_25(this, 334));
            }
        }
        LLZLLLL();
        LLLLLLIL();
    }

    public final void LJJLIIJ() {
        try {
            TimonTransmit.android_view_View_removeCallbacks(LLLLJ(), this.f14076m);
            TimonTransmit.android_view_View_removeCallbacks(LLLLJ(), this.l);
            TimonTransmit.android_view_View_removeCallbacks(LLLLJ(), this.n);
            TimonTransmit.android_view_View_removeCallbacks(LLLLJ(), this.o);
            TimonTransmit.android_view_View_removeCallbacks(LLLLJ(), this.p);
            AnimatorSet animatorSet = this.k;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.gi.sho63", "can1ani", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i(this.c, "cancel Animation failed");
        }
        LLZ(false);
        LJJLJ().setVisibility(8);
    }

    public final void LLZLLLL() {
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        if (GiftPendantStatusManager.LJI()) {
            ALog.i(this.c, "updateCenterBlockStyle change skin");
            C1131470fRO c1131470fRO2 = GiftPendantStatusManager.LIZIZ;
            if (c1131470fRO2 != null) {
                c1131470fRO2.getClass();
            }
            C1131470fRO c1131470fRO3 = GiftPendantStatusManager.LIZ;
            if (c1131470fRO3 != null) {
                c1131470fRO3.getClass();
            }
            ALog.i(this.c, "updateCenterBlockStyle change skin use defaultIconDrawable");
            LLLIIL().setImageDrawable(GiftPendantStatusManager.LIZIZ());
            return;
        }
        ALog.i(this.c, "updateCenterBlockStyle default");
        LLLIIL().setImageResource(R.drawable.__res_0x7f084e2a);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0fWK] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0fWL] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0fWh] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0fWD] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0fX4] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0fRe] */
    public ShoppingCoinCenterBlock(NewGiftPendant pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        this.b = pendantView;
        this.c = "ShoppingCoinBlock";
        this.i = new C1134490fWG(pendantView);
        this.l = new Runnable() { // from class: X.0fWK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final ShoppingCoinCenterBlock shoppingCoinCenterBlock = this.a;
                ALog.i(shoppingCoinCenterBlock.c, "playTextInAnimation");
                shoppingCoinCenterBlock.LJJLJ().setAlpha(0.0f);
                shoppingCoinCenterBlock.LJJLJ().setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(shoppingCoinCenterBlock.LJJLJ(), "alpha", 0.0f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(150L);
                animatorSet.setInterpolator(new C1138540fcn());
                animatorSet.play(objectAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new C1131640fRf() { // from class: X.0fWQ
                    public DelegateAnimatorListener _d_p;

                    @Override // X.C1131640fRf, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        long jLIZLLL;
                        String strLJIIIZ;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ViewGroup viewGroupLLLLJ = shoppingCoinCenterBlock.LLLLJ();
                        RunnableC1134540fWL runnableC1134540fWL = shoppingCoinCenterBlock.f14076m;
                        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZIZ;
                        if (c1131470fRO != null) {
                            jLIZLLL = c1131470fRO.LIZLLL();
                        } else {
                            jLIZLLL = 1200;
                        }
                        TimonTransmit.android_view_View_postDelayed(viewGroupLLLLJ, runnableC1134540fWL, jLIZLLL);
                        C1131470fRO c1131470fRO2 = GiftPendantStatusManager.LIZIZ;
                        if (c1131470fRO2 != null) {
                            strLJIIIZ = c1131470fRO2.LJIIIZ();
                        } else {
                            strLJIIIZ = null;
                        }
                        if (Intrinsics.areEqual(strLJIIIZ, "allowance_coin_landing")) {
                            TimonTransmit.android_view_View_postDelayed(shoppingCoinCenterBlock.LLLLJ(), shoppingCoinCenterBlock.n, 300L);
                        }
                        super.onAnimationEnd(animation);
                    }
                });
                animatorSet.start();
                shoppingCoinCenterBlock.k = animatorSet;
            }
        };
        this.f14076m = new Runnable() { // from class: X.0fWL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ShoppingCoinCenterBlock shoppingCoinCenterBlock = this.a;
                ALog.i(shoppingCoinCenterBlock.c, "playTextOutAnimation");
                shoppingCoinCenterBlock.LLLFF().setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(shoppingCoinCenterBlock.LJJLJ(), "alpha", 1.0f, 0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(150L);
                animatorSet.setInterpolator(new C1138540fcn());
                animatorSet.play(objectAnimatorOfFloat);
                animatorSet.start();
                shoppingCoinCenterBlock.k = animatorSet;
            }
        };
        this.n = new Runnable() { // from class: X.0fWh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ShoppingCoinCenterBlock shoppingCoinCenterBlock = this.a;
                ALog.i(shoppingCoinCenterBlock.c, "playCoinFlyingAnimation");
                if (shoppingCoinCenterBlock.LLLLL().getVisibility() == 0 && shoppingCoinCenterBlock.LLLLL().isAnimating() && shoppingCoinCenterBlock.i.LIZIZ()) {
                    shoppingCoinCenterBlock.LLLLLIL(new ALambdaS909S0100000_25(shoppingCoinCenterBlock, 332));
                } else {
                    ALog.i(shoppingCoinCenterBlock.c, "playCoinFlyingAnimation failed");
                }
            }
        };
        this.o = new Runnable() { // from class: X.0fWD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1132990fTq c1132990fTq;
                C1132970fTo c1132970fToLJFF;
                C1133010fTs c1133010fTsLJI;
                int iIntValue;
                String strLJII;
                CharSequence text;
                String str;
                Integer numLIZIZ;
                ShoppingCoinCenterBlock shoppingCoinCenterBlock = this.a;
                C1129790fOg c1129790fOg = shoppingCoinCenterBlock.j;
                if (c1129790fOg != null && (c1132990fTq = c1129790fOg.LJIIIZ) != null && (c1132970fToLJFF = c1132990fTq.LJFF()) != null && (c1133010fTsLJI = c1132970fToLJFF.LJI()) != null) {
                    C1126490fJM c1126490fJMLIZLLL = c1133010fTsLJI.LIZLLL();
                    if (c1126490fJMLIZLLL != null && (numLIZIZ = c1126490fJMLIZLLL.LIZIZ()) != null) {
                        iIntValue = numLIZIZ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    String str2 = shoppingCoinCenterBlock.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showCoinExtend ");
                    sb.append(iIntValue);
                    sb.append(' ');
                    C1132930fTk c1132930fTkLJII = c1133010fTsLJI.LJII();
                    String strLJIIIZ = null;
                    if (c1132930fTkLJII != null) {
                        strLJII = c1132930fTkLJII.LJII();
                    } else {
                        strLJII = null;
                    }
                    sb.append(strLJII);
                    ALog.i(str2, StringBuilderCache.release(sb));
                    InterfaceC1131680fRj interfaceC1131680fRj = (InterfaceC1131680fRj) C1128930fNI.LIZ(InterfaceC1131680fRj.class);
                    if (interfaceC1131680fRj != null) {
                        interfaceC1131680fRj.LJLLI(AFLambdaS323S0000000_25.get$arr$(628));
                    }
                    if (iIntValue > 0) {
                        final C1134490fWG c1134490fWG = shoppingCoinCenterBlock.i;
                        ALambdaS169S0101000_25 aLambdaS169S0101000_25 = new ALambdaS169S0101000_25(shoppingCoinCenterBlock, iIntValue, 10);
                        c1134490fWG.getClass();
                        C1132920fTj.LIZ(c1134490fWG.c, c1133010fTsLJI.LJII());
                        C1132920fTj.LIZ(c1134490fWG.d, c1133010fTsLJI.LJFF());
                        c1134490fWG.LIZJ();
                        final ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(aLambdaS169S0101000_25, (Function0<Unit>) 487);
                        ALog.i(c1134490fWG.b, "showExtendWithAnimation");
                        View view = c1134490fWG.e;
                        if (view != null && view.getVisibility() == 0) {
                            aLambdaS856S0100000_25.invoke();
                            ALog.i(c1134490fWG.b, "extendNewGiftLayout is visible.");
                        } else {
                            AnimatorSet animatorSet = c1134490fWG.i;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1134490fWG.f, "alpha", 0.0f, 1.0f);
                            objectAnimatorOfFloat.setDuration(150L);
                            objectAnimatorOfFloat.setStartDelay(100L);
                            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new C1131640fRf() { // from class: X.0fWs
                                public DelegateAnimatorListener _d_p;

                                @Override // X.C1131640fRf, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    View view2 = c1134490fWG.f;
                                    if (view2 != null) {
                                        view2.setVisibility(0);
                                    }
                                }
                            });
                            ValueAnimator duration = ValueAnimator.ofInt((int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 48.0f), c1134490fWG.h).setDuration(300L);
                            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                            duration.addUpdateListener(new AUListenerS210S0100000_25(c1134490fWG, 38));
                            TimonTransmit.android_animation_Animator_addListener(duration, new C1131640fRf() { // from class: X.0fWo
                                public DelegateAnimatorListener _d_p;

                                @Override // X.C1131640fRf, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    View view2 = c1134490fWG.e;
                                    if (view2 != null) {
                                        view2.setVisibility(0);
                                    }
                                    ImageView imageView = c1134490fWG.g;
                                    if (imageView != null) {
                                        imageView.setBackgroundResource(R.drawable.__res_0x7f080c9e);
                                    }
                                }
                            });
                            AnimatorSet animatorSet2 = c1134490fWG.j;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            c1134490fWG.j = animatorSet3;
                            animatorSet3.playTogether(duration, objectAnimatorOfFloat);
                            AnimatorSet animatorSet4 = c1134490fWG.j;
                            if (animatorSet4 != null) {
                                TimonTransmit.android_animation_Animator_addListener(animatorSet4, new C1131640fRf() { // from class: X.0fWt
                                    public DelegateAnimatorListener _d_p;

                                    @Override // X.C1131640fRf
                                    public final void LIZ() {
                                        c1134490fWG.j = null;
                                        Function0<Unit> function0 = aLambdaS856S0100000_25;
                                        if (function0 != null) {
                                            function0.invoke();
                                        }
                                    }
                                });
                            }
                            AnimatorSet animatorSet5 = c1134490fWG.j;
                            if (animatorSet5 != null) {
                                animatorSet5.start();
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        try {
                            if (StringExtKt.isNotNullOrEmpty(c1133010fTsLJI.LIZJ())) {
                                String strLIZJ = c1133010fTsLJI.LIZJ();
                                Intrinsics.checkNotNull(strLIZJ);
                                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(strLIZJ), "log_extra");
                                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                                HashMap map = (HashMap) C01ZO.LIZIZ(jSONObject);
                                for (Object obj : map.keySet()) {
                                    linkedHashMap.put(obj, String.valueOf(map.get(obj)));
                                }
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.gi.sho27", "senpenext3se", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        AppCompatTextView appCompatTextView = c1134490fWG.c;
                        if (appCompatTextView != null) {
                            text = appCompatTextView.getText();
                        } else {
                            text = null;
                        }
                        String strValueOf = String.valueOf(text);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("use_new_struct", 1);
                        eventMapBuilderNewBuilder.appendParam("ext_text", strValueOf);
                        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
                        eventMapBuilderNewBuilder.appendParam("page_name", GiftPendantStatusManager.LIZJ());
                        if (AccountProxyService.userService().isLogin()) {
                            str = "LI";
                        } else {
                            str = "NLI";
                        }
                        eventMapBuilderNewBuilder.appendParam("user_type", str);
                        C1131470fRO c1131470fRO2 = GiftPendantStatusManager.LIZIZ;
                        if (c1131470fRO2 != null) {
                            strLJIIIZ = c1131470fRO2.LJIIIZ();
                        }
                        eventMapBuilderNewBuilder.appendParam("skin_name", String.valueOf(strLJIIIZ));
                        eventMapBuilderNewBuilder.appendParam("is_new", String.valueOf(GiftPendantStatusManager.LIZLLL()));
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_merge_ext_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.util.NewGiftPendantEventHelper", "com.ss.android.ugc.pendant_base.util.NewGiftPendantEventHelper", "sendPendantExtendShowEvent", "(ZLjava/lang/String;Ljava/util/Map;)V", "0");
                    }
                }
            }
        };
        this.p = new Runnable() { // from class: X.0fX4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLZ(true);
            }
        };
        this.q = new C1131640fRf() { // from class: X.0fRe
            public DelegateAnimatorListener _d_p;

            @Override // X.C1131640fRf
            public final void LIZ() {
                ALog.i(this.b.c, "lottie onAnimationCancelOrEnd");
                this.b.LLLLLLIL();
                this.b.LLZ(true);
                ImageView imageView = this.b.i.g;
                if (imageView != null) {
                    imageView.setBackgroundResource(R.drawable.__res_0x7f080c9d);
                }
                InterfaceC1131620fRd interfaceC1131620fRd = (InterfaceC1131620fRd) C1128930fNI.LIZ(InterfaceC1131620fRd.class);
                if (interfaceC1131620fRd != null) {
                    IShoppingAllowanceService iShoppingAllowanceService = (IShoppingAllowanceService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IShoppingAllowanceService.class));
                    if (iShoppingAllowanceService != null) {
                        iShoppingAllowanceService.LIZ();
                    }
                    interfaceC1131620fRd.LJJLIIIJL(true, null);
                }
            }

            @Override // X.C1131640fRf, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                String strLJIIIZ;
                Intrinsics.checkNotNullParameter(animation, "animation");
                String str = this.b.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lottie onAnimationStart ");
                C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZIZ;
                if (c1131470fRO != null) {
                    strLJIIIZ = c1131470fRO.LJIIIZ();
                } else {
                    strLJIIIZ = null;
                }
                sb.append(strLJIIIZ);
                ALog.i(str, StringBuilderCache.release(sb));
                InterfaceC1131620fRd interfaceC1131620fRd = (InterfaceC1131620fRd) C1128930fNI.LIZ(InterfaceC1131620fRd.class);
                if (interfaceC1131620fRd != null) {
                    interfaceC1131620fRd.LJZI();
                }
                super.onAnimationStart(animation);
            }
        };
    }

    public final void LLLLLIL(final Function1<? super Boolean, Unit> function1) {
        C1132990fTq c1132990fTq;
        C1132970fTo c1132970fToLJFF;
        C1133010fTs c1133010fTsLJI;
        C1133020fTt c1133020fTtLJ;
        C1133030fTu c1133030fTuLJFF;
        String strLIZLLL;
        String strLIZJ;
        C1129790fOg c1129790fOg = this.j;
        if (c1129790fOg != null && (c1132990fTq = c1129790fOg.LJIIIZ) != null && (c1132970fToLJFF = c1132990fTq.LJFF()) != null && (c1133010fTsLJI = c1132970fToLJFF.LJI()) != null && (c1133020fTtLJ = c1133010fTsLJI.LJ()) != null && (c1133030fTuLJFF = c1133020fTtLJ.LJFF()) != null && (strLIZLLL = c1133030fTuLJFF.LIZLLL()) != null && strLIZLLL.length() > 0 && (strLIZJ = c1133030fTuLJFF.LIZJ()) != null && strLIZJ.length() > 0) {
            Context context = UGFileUtilsKt.getContext();
            LottieAnimationView lottieView = LLLFF();
            InterfaceC1130430fPi interfaceC1130430fPi = new InterfaceC1130430fPi() { // from class: X.0fWp
                @Override // X.InterfaceC1130430fPi
                public final void invoke(boolean z) {
                    ALog.i(this.LIZ.c, "loadCoinFlyingLottieRes finish");
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.valueOf(z));
                    }
                }
            };
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(lottieView, "lottieView");
            c1133030fTuLJFF.LJFF(context, "pendant_template", lottieView, interfaceC1130430fPi);
            return;
        }
        if (function1 == null) {
            return;
        }
        function1.invoke(Boolean.FALSE);
    }

    public final void LLLLLL(Function1<? super Boolean, Unit> function1) {
        float fLIZLLL;
        C1131760fRr c1131760fRrLJII;
        C1131760fRr c1131760fRrLJII2;
        C1131760fRr c1131760fRrLJII3;
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        if (GiftPendantStatusManager.LJI()) {
            LottieAnimationView lottieAnimationViewLLLLL = LLLLL();
            C1131470fRO c1131470fRO2 = GiftPendantStatusManager.LIZIZ;
            float fLIZLLL2 = 1.0f;
            if (c1131470fRO2 != null && (c1131760fRrLJII3 = c1131470fRO2.LJII()) != null) {
                fLIZLLL = c1131760fRrLJII3.LIZLLL();
            } else {
                fLIZLLL = 1.0f;
            }
            lottieAnimationViewLLLLL.setScaleX(fLIZLLL);
            LottieAnimationView lottieAnimationViewLLLLL2 = LLLLL();
            C1131470fRO c1131470fRO3 = GiftPendantStatusManager.LIZIZ;
            if (c1131470fRO3 != null && (c1131760fRrLJII2 = c1131470fRO3.LJII()) != null) {
                fLIZLLL2 = c1131760fRrLJII2.LIZLLL();
            }
            lottieAnimationViewLLLLL2.setScaleY(fLIZLLL2);
            LottieAnimationView lottieAnimationViewLLLLL3 = LLLLL();
            Context context = UGFileUtilsKt.getContext();
            C1131470fRO c1131470fRO4 = GiftPendantStatusManager.LIZIZ;
            if (c1131470fRO4 != null) {
                c1131760fRrLJII = c1131470fRO4.LJII();
            } else {
                c1131760fRrLJII = null;
            }
            C1131770fRs.LIZ(lottieAnimationViewLLLLL3, context, c1131760fRrLJII, function1);
            return;
        }
        function1.invoke(Boolean.TRUE);
        ResLoaderExtensionKt.LIZ(LLLLL(), "aweme_ug_localres_upload", "new_gift_pendant.zip", function1);
    }

    @Override // X.AbstractC1131440fRL, X.InterfaceC1130010fP2
    public final void LJJIJL(InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        ViewGroup viewGroup = (ViewGroup) this.b.a(R.id.n___res_0x7f0a5fcc);
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.d = viewGroup;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.b.a(R.id.p8x);
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<set-?>");
        this.e = lottieAnimationView;
        LLLLL().addAnimatorListener(this.q);
        this.i.LJJIJL(bContext);
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) this.b.a(R.id.p86);
        Intrinsics.checkNotNullParameter(lottieAnimationView2, "<set-?>");
        this.f = lottieAnimationView2;
        ImageView imageView = (ImageView) this.b.a(R.id.mru);
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.g = imageView;
        LLLIIL().setVisibility(0);
        TextView textView = (TextView) this.b.a(R.id.d2j);
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.h = textView;
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        if (c1131470fRO != null) {
            C1214150hak.LJIIIIZZ(LJJLJ(), (int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), c1131470fRO.LJFF()));
            String strLIZJ = c1131470fRO.LIZJ();
            if (strLIZJ != null && strLIZJ.length() > 0) {
                LJJLJ().setTextColor(C1127030fKE.LIZ(c1131470fRO.LIZJ()));
            }
        }
        LLLFF().addAnimatorListener(new C1131640fRf() { // from class: X.0fWH
            public DelegateAnimatorListener _d_p;

            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00a5 -> B:52:0x00ad). Please report as a decompilation issue!!! */
            @Override // X.C1131640fRf
            public final void LIZ() throws NumberFormatException {
                AppCompatTextView appCompatTextView;
                BigDecimal bigDecimal;
                BigDecimal bigDecimal2;
                CharSequence text;
                String string;
                C1132990fTq c1132990fTq;
                C1132970fTo c1132970fToLJFF;
                C1133010fTs c1133010fTsLJI;
                C1133020fTt c1133020fTtLJ;
                C1132930fTk c1132930fTkLJII;
                ALog.i(this.b.c, "fly coin onAnimationCancelOrEnd");
                this.b.LLLFF().setVisibility(8);
                ShoppingCoinCenterBlock shoppingCoinCenterBlock = this.b;
                C1129790fOg c1129790fOg = shoppingCoinCenterBlock.j;
                String newText = null;
                if (c1129790fOg != null && (c1132990fTq = c1129790fOg.LJIIIZ) != null && (c1132970fToLJFF = c1132990fTq.LJFF()) != null && (c1133010fTsLJI = c1132970fToLJFF.LJI()) != null && (c1133020fTtLJ = c1133010fTsLJI.LJ()) != null && (c1132930fTkLJII = c1133020fTtLJ.LJII()) != null) {
                    newText = c1132930fTkLJII.LJII();
                }
                String str = shoppingCoinCenterBlock.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playSubTitleTextScrolled  ");
                sb.append(newText);
                ALog.i(str, StringBuilderCache.release(sb));
                if (newText != null && newText.length() != 0 && shoppingCoinCenterBlock.i.LIZIZ()) {
                    C1134490fWG c1134490fWG = shoppingCoinCenterBlock.i;
                    c1134490fWG.getClass();
                    Intrinsics.checkNotNullParameter(newText, "newText");
                    View view = c1134490fWG.e;
                    if (view != null && view.getVisibility() == 0 && (appCompatTextView = c1134490fWG.d) != null && appCompatTextView.getVisibility() == 0) {
                        try {
                            AppCompatTextView appCompatTextView2 = c1134490fWG.d;
                            if (appCompatTextView2 != null && (text = appCompatTextView2.getText()) != null && (string = text.toString()) != null) {
                                bigDecimal = new BigDecimal(string);
                            } else {
                                bigDecimal = new BigDecimal(0);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.v.gi.sho27", "plsubtittescr3", "java/lang/Throwable", ProfileManager.VERSION);
                            bigDecimal = new BigDecimal(0);
                        }
                        try {
                            bigDecimal2 = new BigDecimal(newText);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.pen.v.gi.sho27", "plsubtittescr3", "java/lang/Throwable", ProfileManager.VERSION);
                            bigDecimal2 = new BigDecimal(0);
                        }
                        if (bigDecimal.compareTo(bigDecimal2) >= 0) {
                            ALog.i(c1134490fWG.b, "originCount > newTextCount,not play");
                            return;
                        }
                        ALog.i(c1134490fWG.b, "playSubTitleTextScrolled " + bigDecimal + ' ' + bigDecimal2);
                        String string2 = bigDecimal.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        int iLIZ = c1134490fWG.LIZ(string2);
                        String string3 = bigDecimal2.toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C835510WjK(Math.max(iLIZ, c1134490fWG.LIZ(string3))), bigDecimal.toString(), bigDecimal2.toString());
                        valueAnimatorOfObject.setDuration(700L);
                        valueAnimatorOfObject.addUpdateListener(new AUListenerS210S0100000_25(c1134490fWG, 37));
                        valueAnimatorOfObject.start();
                        return;
                    }
                    ALog.i(c1134490fWG.b, "extend not valid");
                    return;
                }
                ALog.i(shoppingCoinCenterBlock.c, "playSubTitleTextScrolled failed empty text");
            }

            @Override // X.C1131640fRf, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ALog.i(this.b.c, "fly coin onAnimationStart");
                super.onAnimationStart(animation);
            }
        });
        GiftPendantStatusManager.LIZIZ = GiftPendantStatusManager.LIZ;
        super.LJJIJL(bContext);
    }

    public final void LLZ(boolean z) {
        ALog.i(this.c, "playCoinExtendHide");
        if (this.i.LIZIZ()) {
            final C1134490fWG c1134490fWG = this.i;
            AnimatorSet animatorSet = c1134490fWG.j;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                ALog.i(c1134490fWG.b, "hideWithAnimation");
                View view = c1134490fWG.e;
                if (view != null && view.getVisibility() == 8) {
                    ALog.i(c1134490fWG.b, "extendNewGiftLayout is invisible.");
                    return;
                }
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                final int i = c1134490fWG.h;
                ValueAnimator duration = ValueAnimator.ofInt(i, (int) UIUtils.dip2Px(applicationContext, 48.0f)).setDuration(300L);
                Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0fWY
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator animation) {
                        ViewGroup.LayoutParams layoutParams;
                        ViewGroup.LayoutParams layoutParams2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Object animatedValue = animation.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Integer) animatedValue).intValue();
                        View view2 = c1134490fWG.e;
                        if (view2 != null && (layoutParams2 = view2.getLayoutParams()) != null) {
                            layoutParams2.width = iIntValue;
                        }
                        View view3 = c1134490fWG.f;
                        if (view3 != null) {
                            view3.setTranslationX((iIntValue - i) - 0.0f);
                        }
                        ImageView imageView = c1134490fWG.g;
                        if (imageView != null && (layoutParams = imageView.getLayoutParams()) != null) {
                            layoutParams.width = iIntValue;
                        }
                        View view4 = c1134490fWG.e;
                        if (view4 != null) {
                            view4.requestLayout();
                        }
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(duration, new C1131640fRf() { // from class: X.0fWq
                    public DelegateAnimatorListener _d_p;

                    @Override // X.C1131640fRf
                    public final void LIZ() {
                        View view2 = c1134490fWG.e;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        View view3 = c1134490fWG.f;
                        if (view3 != null) {
                            view3.setTranslationX(0.0f);
                        }
                    }
                });
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1134490fWG.f, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(150L);
                AnimatorSet animatorSet2 = c1134490fWG.i;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                AnimatorSet animatorSet3 = new AnimatorSet();
                c1134490fWG.i = animatorSet3;
                animatorSet3.playTogether(duration, objectAnimatorOfFloat);
                AnimatorSet animatorSet4 = c1134490fWG.i;
                if (animatorSet4 != null) {
                    TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0fWn
                        public DelegateAnimatorListener _d_p;
                        public final /* synthetic */ Function0<Unit> b = null;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C1134490fWG c1134490fWG2 = c1134490fWG;
                            c1134490fWG2.i = null;
                            View view2 = c1134490fWG2.f;
                            if (view2 != null) {
                                view2.setVisibility(8);
                            }
                            Function0<Unit> function0 = this.b;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    });
                }
                AnimatorSet animatorSet5 = c1134490fWG.i;
                if (animatorSet5 == null) {
                    return;
                }
                animatorSet5.start();
                return;
            }
            c1134490fWG.hide();
        }
    }

    @Override // X.AbstractC1131440fRL, X.InterfaceC1128660fMr
    public final void LLIFFJFJJ(C1129790fOg config, Animator.AnimatorListener animatorListener) {
        long jLJ;
        String strLIZJ;
        String strLIZJ2;
        String strLIZJ3;
        Intrinsics.checkNotNullParameter(config, "config");
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playOpenRedPacketAnimation ");
        sb.append(config.LJFF);
        ALog.i(str, StringBuilderCache.release(sb));
        this.j = config;
        String str2 = config.LJFF;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"\n"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 2 && str2.length() > ((String) listSplit$default.get(0)).length() + 1) {
            TextView textViewLJJLJ = LJJLJ();
            C1132940fTl[] c1132940fTlArr = new C1132940fTl[4];
            String string = str2.subSequence(0, 1).toString();
            C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZIZ;
            if (c1131470fRO != null) {
                strLIZJ = c1131470fRO.LIZJ();
            } else {
                strLIZJ = null;
            }
            FontType fontType = FontType.DOUYIN_NUMBER_EXTRA_BOLD;
            c1132940fTlArr[0] = new C1132940fTl(string, strLIZJ, false, fontType.getFontName(), 8.0f, null);
            String string2 = str2.subSequence(1, ((String) listSplit$default.get(0)).length()).toString();
            C1131470fRO c1131470fRO2 = GiftPendantStatusManager.LIZIZ;
            if (c1131470fRO2 != null) {
                strLIZJ2 = c1131470fRO2.LIZJ();
            } else {
                strLIZJ2 = null;
            }
            c1132940fTlArr[1] = new C1132940fTl(string2, strLIZJ2, false, fontType.getFontName(), 12.0f, null);
            c1132940fTlArr[2] = new C1132940fTl("\n", null, false, null, 0.0f, null);
            String string3 = str2.subSequence(((String) listSplit$default.get(0)).length() + 1, str2.length()).toString();
            C1131470fRO c1131470fRO3 = GiftPendantStatusManager.LIZIZ;
            if (c1131470fRO3 != null) {
                strLIZJ3 = c1131470fRO3.LIZJ();
            } else {
                strLIZJ3 = null;
            }
            c1132940fTlArr[3] = new C1132940fTl(string3, strLIZJ3, false, null, 9.0f, null);
            textViewLJJLJ.setText(UIExtKt.LIZ(1.0f, CollectionsKt__CollectionsKt.mutableListOf(c1132940fTlArr)));
        } else {
            LJJLJ().setText(str2);
            LJJLJ().setTextSize(1, 10.0f);
        }
        LLLLLIL(null);
        try {
            if (LLLLL().isAnimating()) {
                LLLLL().cancelAnimation();
                LLLLL().setProgress(0.0f);
            }
            AnimatorSet animatorSet = this.k;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.gi.sho63", "plopani", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i(this.c, "cancel Animation failed");
        }
        this.q.a = animatorListener;
        LLLLLL(new ALambdaS909S0100000_25(this, 333));
        ViewGroup viewGroupLLLLJ = LLLLJ();
        RunnableC1134530fWK runnableC1134530fWK = this.l;
        C1131470fRO c1131470fRO4 = GiftPendantStatusManager.LIZIZ;
        if (c1131470fRO4 != null) {
            jLJ = c1131470fRO4.LJ();
        } else {
            jLJ = 1200;
        }
        TimonTransmit.android_view_View_postDelayed(viewGroupLLLLJ, runnableC1134530fWK, jLJ);
        TimonTransmit.android_view_View_postDelayed(LLLLJ(), this.o, 1350L);
    }
}
