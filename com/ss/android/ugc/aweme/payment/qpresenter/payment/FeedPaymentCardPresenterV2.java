package com.ss.android.ugc.aweme.payment.qpresenter.payment;

import X.AnonymousClass0998;
import X.C1102804Cx;
import X.C1136680fZn;
import X.C1140280ffb;
import X.C1670160tSF;
import X.C1684710tpi;
import X.C1692550u2M;
import X.C1692570u2O;
import X.C1692800u2l;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1694440u5P;
import X.C1694940u6D;
import X.C1695730u7U;
import X.C1699130uCy;
import X.C16EO;
import X.C1972707hK;
import X.C510550JtS;
import X.C960800b07;
import X.InterfaceC1685090tqK;
import X.InterfaceC1691740u13;
import X.InterpolatorC1218690hi4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.textswitcher.DuxTextSwitcher;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.payment.IsShowLimitedFreeNotice;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletGoldTaskViewModel;
import com.ss.android.ugc.aweme.payment.experiment.EntBillSmartPreloadExperiments;
import com.ss.android.ugc.aweme.payment.experiment.PaymentRePurchaseExperiment;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.qmodule.payment.FeedPaymentCardModuleV2;
import com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentCardPresenterV2;
import com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM;
import com.ss.android.ugc.aweme.payment.trackevent.CeContentSaleType;
import com.ss.android.ugc.aweme.payment.trackevent.CeSaleType;
import com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.android.ugc.aweme.payment.util.PaymentTeaPerformance;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.EntertainmentBlockCardInfo;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedPaymentCardPresenterV2 extends C1692570u2O implements InterfaceC1691740u13 {
    public final View E;
    public final View F;
    public View G;
    public SmartImageView H;
    public boolean H0;
    public DuxImageView I;

    /* renamed from: J, reason: collision with root package name */
    public DuxTextView f11547J;
    public SmartImageView K;
    public DuxTextView L;
    public boolean L0;
    public DuxTextSwitcher M;
    public DuxTextView N;

    /* renamed from: O, reason: collision with root package name */
    public DuxTextView f11548O;
    public LinearLayout P;
    public boolean P0;
    public SmartImageView Q;
    public DuxTextView R;
    public RecyclerView S;
    public ViewGroup T;
    public ViewGroup U;
    public boolean V;
    public C1692550u2M W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f11549X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f11550Y;
    public PlayletGoldTaskViewModel Z;
    public final int g1;
    public final int p1;
    public final Lazy u1;
    public volatile boolean v1;
    public final Lazy V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 828));
    public final Lazy b1 = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 827));

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
    public final long getFeedPlayerContextFlags() {
        return FeedPlayContextObserver.D0 | FeedPlayContextObserver.N0;
    }

    @Override // X.C1692570u2O, com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIZ() {
        super.LJJIZ();
        this.W = null;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 826));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJIL() {
        super.LJJJIL();
        this.v1 = true;
        this.V = false;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 823));
        this.L0 = false;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJ() {
        super.LJJJJ();
        this.P0 = false;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 824));
    }

    public final void LJJLIIIJILLIZJL() {
        View view = this.E;
        if (view != null && this.G != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
            View view2 = this.G;
            if (view2 != null) {
                ViewExtensionsKt.makeGone(view2);
            }
            FeedPaymentTrackUtil.LIZIZ = false;
        }
    }

    public final List<EntertainmentButtonInfo> LJJL() {
        EntertainmentUIConfig entertainmentUIConfig;
        EntertainmentUIConfig entertainmentUIConfig2;
        EntertainmentBlockCardInfo entertainmentBlockCardInfo;
        Aweme aweme = this.h;
        boolean z = false;
        if (aweme != null && C1693080u3D.LJFF(aweme)) {
            z = true;
        }
        if (z) {
            Aweme aweme2 = this.h;
            if (aweme2 == null || (entertainmentUIConfig2 = aweme2.entertainmentUiConfig) == null || (entertainmentBlockCardInfo = entertainmentUIConfig2.blockCardInfo) == null) {
                return null;
            }
            return entertainmentBlockCardInfo.flowBottomButtons;
        }
        Aweme aweme3 = this.h;
        if (aweme3 == null || (entertainmentUIConfig = aweme3.entertainmentUiConfig) == null) {
            return null;
        }
        return entertainmentUIConfig.blockCardButtons;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039 A[PHI: r0
      0x0039: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v12 java.lang.String) binds: [B:20:0x0036, B:13:0x0027] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJLIIIJ() {
        /*
            r2 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r2.h
            java.lang.String r0 = "mAweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = X.C1693080u3D.LJFF(r1)
            java.lang.String r1 = ""
            if (r0 == 0) goto L2a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.h
            com.ss.ugc.aweme.EntertainmentUIConfig r0 = r0.entertainmentUiConfig
            if (r0 == 0) goto L29
            com.ss.ugc.aweme.EntertainmentBlockCardInfo r0 = r0.blockCardInfo
            if (r0 == 0) goto L29
            java.util.List<com.ss.ugc.aweme.EntertainmentButtonInfo> r0 = r0.flowBottomButtons
            if (r0 == 0) goto L29
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.ugc.aweme.EntertainmentButtonInfo r0 = (com.ss.ugc.aweme.EntertainmentButtonInfo) r0
            if (r0 == 0) goto L29
            java.lang.String r0 = r0.text
            if (r0 != 0) goto L39
        L29:
            return r1
        L2a:
            X.0u2M r0 = r2.W
            if (r0 == 0) goto L29
            com.ss.ugc.aweme.BuyButtonStruct r0 = r0.LIZ()
            if (r0 == 0) goto L29
            java.lang.String r0 = r0.textWithoutPrice
            if (r0 != 0) goto L39
            return r1
        L39:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentCardPresenterV2.LJJLIIIJ():java.lang.String");
    }

    public final void LJJLIIIJJIZ() {
        View view = this.F;
        if (view != null) {
            view.setTranslationY(0.0f);
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }
        View view2 = this.E;
        if (view2 != null) {
            view2.setTranslationY(0.0f);
            view2.setAlpha(1.0f);
            view2.setVisibility(0);
        }
        View view3 = this.G;
        if (view3 != null) {
            view3.setTranslationY(0.0f);
            view3.setAlpha(1.0f);
            view3.setVisibility(8);
        }
    }

    public final void LJJLIIIJLJLI() {
        SpannableStringBuilder spannableStringBuilderYk1;
        DuxTextView duxTextView = this.f11548O;
        if (duxTextView != null) {
            if (!this.H0) {
                duxTextView.setText(LJJLIIIJ());
                return;
            }
            PlayletGoldTaskViewModel playletGoldTaskViewModel = this.Z;
            if (playletGoldTaskViewModel != null) {
                spannableStringBuilderYk1 = playletGoldTaskViewModel.Yk1(getQContext().context(), LJJLIIIJ());
            } else {
                spannableStringBuilderYk1 = null;
            }
            duxTextView.setText(spannableStringBuilderYk1);
        }
    }

    public final boolean LJJLJ() {
        List<EntertainmentButtonInfo> listLJJL;
        Aweme aweme = this.h;
        if (aweme != null && C1693090u3E.LJIIL(aweme) && (listLJJL = LJJL()) != null && listLJJL.size() >= 2 && Intrinsics.areEqual(this.g.LJJ().getEventType(), "playlet")) {
            return true;
        }
        return false;
    }

    public final void LJJLJLI() {
        if (!Intrinsics.areEqual(this.i, "others_homepage") || ((Number) EntBillSmartPreloadExperiments.LIZ.getValue()).intValue() != 1) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new FeedPaymentCardPresenterV2$tryEntBillSmartPreload$1(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIJ() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.h
            java.lang.String r0 = "mAweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = X.C1693080u3D.LJFF(r1)
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.h
            com.ss.ugc.aweme.EntertainmentUIConfig r0 = r0.entertainmentUiConfig
            if (r0 == 0) goto L6d
            com.ss.ugc.aweme.EntertainmentBlockCardInfo r0 = r0.blockCardInfo
            if (r0 == 0) goto L6d
            java.util.List<java.lang.String> r1 = r0.subTitle
        L19:
            if (r1 == 0) goto L6d
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L29
            return
        L22:
            X.0u2M r0 = r5.W
            if (r0 == 0) goto L6d
            java.util.List<java.lang.String> r1 = r0.LJIIIIZZ
            goto L19
        L29:
            com.bytedance.dux.textswitcher.DuxTextSwitcher r0 = r5.M
            if (r0 == 0) goto L30
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIIZZ(r0)
        L30:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r1.iterator()
        L39:
            boolean r0 = r3.hasNext()
            r2 = 0
            if (r0 == 0) goto L51
            java.lang.Object r1 = r3.next()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L39
            r4.add(r1)
            goto L39
        L51:
            com.bytedance.dux.textswitcher.DuxTextSwitcher r1 = r5.M
            if (r1 == 0) goto L5e
            java.lang.String r0 = "#BFFFFFFF"
            X.0Xh6 r0 = X.C859680XhD.LIZ(r0, r4)
            r1.LIZ(r0)
        L5e:
            com.bytedance.dux.textswitcher.DuxTextSwitcher r0 = r5.M
            if (r0 == 0) goto L6d
            r0.e = r2
            r0.f = r2
            r0.LIZIZ()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L74
        L6d:
            com.bytedance.dux.textswitcher.DuxTextSwitcher r0 = r5.M
            if (r0 == 0) goto L74
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r0)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentCardPresenterV2.LJJLIIJ():void");
    }

    public final void LJJLIIIIJ() {
        Float fValueOf;
        if (this.F != null && this.E != null && this.G != null) {
            if (this.f11549X) {
                LJJLIL();
                this.f11550Y = true;
                this.f11549X = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doShowAnimation-> leftRootView.translationY=");
            sb.append(this.E.getTranslationY());
            sb.append(", rootView.translationY=");
            View view = this.G;
            if (view != null) {
                fValueOf = Float.valueOf(view.getTranslationY());
            } else {
                fValueOf = null;
            }
            sb.append(fValueOf);
            sb.append(", paymentTagView.translationY=");
            sb.append(this.F.getTranslationY());
            ALog.i("PaymentCardV2", StringBuilderCache.release(sb));
            InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f);
            View view2 = this.F;
            Intrinsics.checkNotNull(view2);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationY", 0.0f, C1102804Cx.LIZIZ(getView().getContext(), 20));
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0tyH
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    ViewExtensionsKt.LJIIIIZZ(this.a.E);
                    ViewExtensionsKt.LJIIIIZZ(this.a.F);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    ViewExtensionsKt.makeGone(this.a.E);
                    View view3 = this.a.G;
                    if (view3 != null) {
                        ViewExtensionsKt.LJIIIIZZ(view3);
                    }
                    FeedPaymentCardPresenterV2 feedPaymentCardPresenterV2 = this.a;
                    View view4 = feedPaymentCardPresenterV2.G;
                    if (view4 != null) {
                        TimonTransmit.android_view_View_post(view4, new RunnableC1690030tyI(feedPaymentCardPresenterV2));
                    }
                }
            });
            View view3 = this.F;
            Intrinsics.checkNotNull(view3);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view3, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(interpolatorC1218690hi4);
            View view4 = this.E;
            Intrinsics.checkNotNull(view4);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view4, "translationY", 0.0f, C1102804Cx.LIZIZ(getView().getContext(), 20));
            objectAnimatorOfFloat3.setDuration(300L);
            objectAnimatorOfFloat3.setInterpolator(interpolatorC1218690hi4);
            View view5 = this.E;
            Intrinsics.checkNotNull(view5);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view5, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat4.setDuration(300L);
            objectAnimatorOfFloat4.setInterpolator(interpolatorC1218690hi4);
            View view6 = this.G;
            Intrinsics.checkNotNull(view6);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view6, "translationY", C1102804Cx.LIZIZ(getView().getContext(), 30), 0.0f);
            objectAnimatorOfFloat5.setDuration(300L);
            objectAnimatorOfFloat5.setStartDelay(300L);
            objectAnimatorOfFloat5.setInterpolator(interpolatorC1218690hi4);
            View view7 = this.G;
            Intrinsics.checkNotNull(view7);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view7, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat6.setDuration(300L);
            objectAnimatorOfFloat6.setStartDelay(300L);
            objectAnimatorOfFloat6.setInterpolator(interpolatorC1218690hi4);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0tyG
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Float fValueOf2;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("doShowAnimation onAnimationEnd1-> leftRootView.translationY=");
                    sb2.append(this.a.E.getTranslationY());
                    sb2.append(", rootView.translationY=");
                    View view8 = this.a.G;
                    Float fValueOf3 = null;
                    if (view8 != null) {
                        fValueOf2 = Float.valueOf(view8.getTranslationY());
                    } else {
                        fValueOf2 = null;
                    }
                    sb2.append(fValueOf2);
                    sb2.append(", paymentTagView.translationY=");
                    sb2.append(this.a.F.getTranslationY());
                    ALog.i("PaymentCardV2", StringBuilderCache.release(sb2));
                    this.a.LJJLIIIJJIZ();
                    ALog.i("PaymentCardV2", "FeedPaymentCardPresenter ###show动画结束###，展示付费卡片");
                    FeedPaymentCardPresenterV2 feedPaymentCardPresenterV2 = this.a;
                    View view9 = feedPaymentCardPresenterV2.E;
                    if (view9 != null && feedPaymentCardPresenterV2.G != null && !feedPaymentCardPresenterV2.V) {
                        ViewExtensionsKt.makeGone(view9);
                        ALog.i("PaymentCardV2", "###showPaymentCard### 展示付费卡片");
                        View view10 = feedPaymentCardPresenterV2.G;
                        if (view10 != null) {
                            ViewExtensionsKt.LJIIIIZZ(view10);
                        }
                        View view11 = feedPaymentCardPresenterV2.G;
                        if (view11 != null) {
                            TimonTransmit.android_view_View_post(view11, new RunnableC1690030tyI(feedPaymentCardPresenterV2));
                        }
                        if (feedPaymentCardPresenterV2.W != null) {
                            feedPaymentCardPresenterV2.LJJLIIJ();
                        }
                        FeedPaymentTrackUtil.LIZIZ = true;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("doShowAnimation onAnimationEnd2-> leftRootView.translationY=");
                    sb3.append(this.a.E.getTranslationY());
                    sb3.append(", rootView.translationY=");
                    View view12 = this.a.G;
                    if (view12 != null) {
                        fValueOf3 = Float.valueOf(view12.getTranslationY());
                    }
                    sb3.append(fValueOf3);
                    sb3.append(", paymentTagView.translationY=");
                    sb3.append(this.a.F.getTranslationY());
                    ALog.i("PaymentCardV2", StringBuilderCache.release(sb3));
                }
            });
            animatorSet.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJJI() {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentCardPresenterV2.LJJLIIIJJI():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIL() {
        /*
            Method dump skipped, instructions count: 973
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentCardPresenterV2.LJJLIL():void");
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
        FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
        PlayletGoldTaskViewModel playletGoldTaskViewModel = this.Z;
        if (playletGoldTaskViewModel != null) {
            playletGoldTaskViewModel.bl1(getQContext().context());
        }
    }

    @Override // X.C1692570u2O, X.C1CZ5
    public final void LJLJJI(C1670160tSF params) {
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ) {
            Aweme aweme = this.h;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!TextUtils.isEmpty(aid)) {
                String str = params.LIZIZ;
                Aweme aweme2 = this.h;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                if (TextUtils.equals(str, aid2)) {
                    LJJLIIIJJIZ();
                    LJJLIIIJILLIZJL();
                    getQContext().getUiManager().setVisibility(FeedPaymentCardModuleV2.class, 8);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        NextLiveData<Pair<String, AnonymousClass0998>> nextLiveData;
        MutableLiveData<C1140280ffb> mutableLiveData;
        super.LJJIJLIJ(fragment);
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        if (fragmentActivityActivity != null) {
            this.Z = (PlayletGoldTaskViewModel) ViewModelProviders.of(fragmentActivityActivity).get(PlayletGoldTaskViewModel.class);
        }
        PlayletGoldTaskViewModel playletGoldTaskViewModel = this.Z;
        if (playletGoldTaskViewModel != null && (mutableLiveData = playletGoldTaskViewModel.a) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C510550JtS(new ALambdaS917S0100000_33(this, 522)));
        }
        RePurchaseVM rePurchaseVM = (RePurchaseVM) this.V0.getValue();
        if (rePurchaseVM != null && (nextLiveData = rePurchaseVM.b) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C510550JtS(new ALambdaS903S0100000_19(this, 534)), true);
        }
    }

    public final void LJJLI(AnonymousClass0998 anonymousClass0998) {
        if (PaymentRePurchaseExperiment.LIZ() && !LJJLJ()) {
            if (anonymousClass0998 != null && anonymousClass0998.LIZ && Intrinsics.areEqual(this.g.LJJ().getEventType(), "playlet") && !C1692800u2l.LJFF(this.h)) {
                ViewGroup viewGroup = this.T;
                if (viewGroup != null) {
                    ViewExtensionsKt.LJIIIIZZ(viewGroup);
                }
                DuxTextView duxTextView = this.f11548O;
                if (duxTextView != null) {
                    ViewExtensionsKt.makeGone(duxTextView);
                }
                DuxTextView duxTextView2 = this.N;
                if (duxTextView2 != null) {
                    ViewExtensionsKt.makeGone(duxTextView2);
                }
                DuxImageView duxImageView = this.I;
                if (duxImageView != null) {
                    ViewExtensionsKt.makeGone(duxImageView);
                }
            } else {
                DuxTextView duxTextView3 = this.f11548O;
                if (duxTextView3 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView3);
                }
                ViewGroup viewGroup2 = this.T;
                if (viewGroup2 != null) {
                    ViewExtensionsKt.makeGone(viewGroup2);
                }
                DuxTextView duxTextView4 = this.N;
                if (duxTextView4 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView4);
                }
                DuxImageView duxImageView2 = this.I;
                if (duxImageView2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxImageView2);
                }
            }
            C1692550u2M c1692550u2M = this.W;
            if (c1692550u2M != null) {
                LJJLIIIJLLLLLLLZ(c1692550u2M);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJLLLLLLLZ(X.C1692550u2M r16) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentCardPresenterV2.LJJLIIIJLLLLLLLZ(X.0u2M):void");
    }

    @Override // X.InterfaceC1691740u13
    public final void LIZ(String buySchema) {
        String str;
        TicketEntrance ticketEntrance;
        String previousPage;
        String strValueOf;
        Boolean boolValueOf;
        String enterBarFrom;
        String strLJIIIIZZ;
        Long lValueOf;
        Long lValueOf2;
        boolean z;
        String playSlideMethod;
        String seriesId;
        String str2;
        FeedParam feedParamLJJ;
        String previousPage2;
        String value;
        EntertainmentProductStruct entertainmentProductStruct;
        FeedParam feedParamLJJ2;
        MixStruct mixInfo;
        PreviewConfig previewConfigLIZIZ;
        PreviewConfig previewConfigLIZIZ2;
        FeedParam feedParamLJJ3;
        FeedParam feedParamLJJ4;
        FeedParam feedParamLJJ5;
        Intrinsics.checkNotNullParameter(buySchema, "buySchema");
        MobTracker mobTracker = MobTracker.INSTANCE;
        String str3 = this.i;
        Aweme aweme = this.h;
        mobTracker.getClass();
        int i = 0;
        Map mapLJII = MobTracker.LJII(aweme, str3, false);
        if (mapLJII != null) {
            str = (String) mapLJII.get("from_group_id");
        } else {
            str = null;
        }
        if (PaymentStatusUtils.INSTANCE.isAwemePreview(this.h) && C1693090u3E.LJII(this.h)) {
            ticketEntrance = TicketEntrance.BUY_COMPLETE_CONTENT_SHOW_BUTTON;
        } else {
            ticketEntrance = TicketEntrance.NOTRAIL_CARD;
        }
        Lazy lazy = PaymentTeaPerformance.LIZ;
        String str4 = null;
        String strLJI = PaymentTeaPerformance.LJI(ticketEntrance, this.h, this.g.LJJ(), "ent_bill", null);
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("enter_from", this.i);
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (feedParamLJJ5 = videoItemParams.LJJ()) != null) {
            previousPage = feedParamLJJ5.getPreviousPage();
        } else {
            previousPage = null;
        }
        String value2 = "";
        if (previousPage == null) {
            previousPage = "";
        }
        pairArr[1] = TuplesKt.to("previous_page", previousPage);
        pairArr[2] = TuplesKt.to("ticket_entrance", ticketEntrance.getType());
        C1692550u2M c1692550u2M = this.W;
        if (c1692550u2M != null && PaymentStatusUtils.LIZ(c1692550u2M)) {
            strValueOf = String.valueOf(IsShowLimitedFreeNotice.SHOW.getType());
        } else {
            strValueOf = String.valueOf(IsShowLimitedFreeNotice.NOT_SHOW.getType());
        }
        pairArr[3] = TuplesKt.to("is_show_limited_free_notice", strValueOf);
        VideoItemParams videoItemParams2 = this.g;
        if (videoItemParams2 != null && (feedParamLJJ4 = videoItemParams2.LJJ()) != null) {
            boolValueOf = Boolean.valueOf(feedParamLJJ4.isFromBarFirstVideo());
        } else {
            boolValueOf = null;
        }
        VideoItemParams videoItemParams3 = this.g;
        if (videoItemParams3 != null && (feedParamLJJ3 = videoItemParams3.LJJ()) != null) {
            enterBarFrom = feedParamLJJ3.getEnterBarFrom();
        } else {
            enterBarFrom = null;
        }
        Aweme aweme2 = this.h;
        if (aweme2 != null) {
            strLJIIIIZZ = C1695730u7U.LJIIIIZZ(aweme2);
        } else {
            strLJIIIIZZ = null;
        }
        Aweme aweme3 = this.h;
        if (aweme3 != null && (previewConfigLIZIZ2 = C1693090u3E.LIZIZ(aweme3)) != null) {
            lValueOf = Long.valueOf(previewConfigLIZIZ2.startTime);
        } else {
            lValueOf = null;
        }
        Aweme aweme4 = this.h;
        if (aweme4 != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme4)) != null) {
            lValueOf2 = Long.valueOf(previewConfigLIZIZ.endTime);
        } else {
            lValueOf2 = null;
        }
        Aweme aweme5 = this.h;
        if (aweme5 != null && aweme5.isSeriesAweme()) {
            z = true;
        } else {
            z = false;
        }
        Aweme aweme6 = this.h;
        if (aweme6 != null) {
            playSlideMethod = aweme6.getPlaySlideMethod();
        } else {
            playSlideMethod = null;
        }
        JSONObject jSONObjectLJ = FeedPaymentTrackUtil.Companion.LJ(boolValueOf, enterBarFrom, str, strLJIIIIZZ, "click", lValueOf, lValueOf2, z, playSlideMethod, this.i);
        FeedPaymentTrackUtil.Companion.LJJIFFI(jSONObjectLJ, this.h);
        FeedParam feedParamLJJ6 = this.g.LJJ();
        Intrinsics.checkNotNullExpressionValue(feedParamLJJ6, "getFeedParam(...)");
        HashMap mapLJJ = FeedPaymentTrackUtil.Companion.LJJ(null, feedParamLJJ6, true);
        if (mapLJJ != null) {
            for (Map.Entry entry : mapLJJ.entrySet()) {
                jSONObjectLJ.put((String) entry.getKey(), entry.getValue());
            }
        }
        pairArr[4] = TuplesKt.to("track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ));
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        FeedParam feedParamLJJ7 = this.g.LJJ();
        Intrinsics.checkNotNullExpressionValue(feedParamLJJ7, "getFeedParam(...)");
        FeedPaymentTrackUtil.Companion.LJI(feedParamLJJ7, mapHashMapOf, this.h, true);
        mapHashMapOf.putAll(FeedPaymentTrackUtil.Companion.LIZ(this.g.LJJ()));
        FeedParam feedParamLJJ8 = this.g.LJJ();
        Aweme aweme7 = this.h;
        if (aweme7 != null) {
            seriesId = aweme7.getSeriesId();
        } else {
            seriesId = null;
        }
        mapHashMapOf.putAll(FeedPaymentTrackUtil.Companion.LIZJ(feedParamLJJ8, seriesId));
        FeedParam feedParamLJJ9 = this.g.LJJ();
        Intrinsics.checkNotNullExpressionValue(feedParamLJJ9, "getFeedParam(...)");
        mapHashMapOf.putAll(FeedPaymentTrackUtil.Companion.LJIIJ(feedParamLJJ9));
        if (mapLJII != null) {
            mapHashMapOf.putAll(mapLJII);
        }
        Aweme aweme8 = this.h;
        if (aweme8 != null && (mixInfo = aweme8.getMixInfo()) != null) {
            JSONObject jSONObject = new JSONObject();
            String str5 = mixInfo.mixId;
            if (str5 == null) {
                str5 = "";
            }
            jSONObject.put("compilation_id", str5);
            jSONObject.put("is_playlet_compilation", C1699130uCy.LJIJ(mixInfo) ? 1 : 0);
            mapHashMapOf.put("extra_log", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        FeedPaymentTrackUtil.Companion.LJIIIIZZ(this.h, mapHashMapOf);
        FeedPaymentTrackUtil.Companion.LJIIIZ(this.h, mapHashMapOf);
        PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
        Aweme aweme9 = this.h;
        paymentStatusUtils.getClass();
        if (C1693090u3E.LJIIL(aweme9)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        mapHashMapOf.put("has_ad_lock", str2);
        Pair[] pairArr2 = new Pair[2];
        pairArr2[0] = TuplesKt.to("enter_from", this.i);
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(this.h));
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        pairArr2[1] = TuplesKt.to("logid", strLIZIZ);
        C1694440u5P.LIZJ(getQContext().activity(), buySchema, mapHashMapOf, MapsKt__MapsKt.hashMapOf(pairArr2), this.h, null, strLJI);
        InterfaceC1685090tqK interfaceC1685090tqKLJJJZ = LJJJZ();
        if (interfaceC1685090tqKLJJJZ != null) {
            String mEventType = this.i;
            Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(FeedPaymentTrackUtil.Companion.LJIILL(this.h, null));
            VideoItemParams videoItemParams4 = this.g;
            if (videoItemParams4 != null) {
                feedParamLJJ = videoItemParams4.LJJ();
            } else {
                feedParamLJJ = null;
            }
            eventMapBuilderNewBuilder.appendParam(FeedPaymentTrackUtil.Companion.LIZ(feedParamLJJ));
            eventMapBuilderNewBuilder.appendParam("enter_from", this.i);
            VideoItemParams videoItemParams5 = this.g;
            if (videoItemParams5 != null && (feedParamLJJ2 = videoItemParams5.LJJ()) != null) {
                previousPage2 = feedParamLJJ2.getPreviousPage();
            } else {
                previousPage2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", previousPage2);
            eventMapBuilderNewBuilder.appendParam("play_video_method", this.h.getPlaySlideMethod());
            eventMapBuilderNewBuilder.appendParam("is_have_coupon", C1692800u2l.LIZ(this.h) ? 1 : 0);
            if (C1693090u3E.LJIIL(this.h) && LJJLJ()) {
                value = CeSaleType.IAP2IAA.getValue();
            } else {
                value = CeSaleType.IAP.getValue();
            }
            eventMapBuilderNewBuilder.appendParam("ce_sale_type", value);
            SeriesStructV2 seriesStructV2 = this.h.seriesInfo;
            if (seriesStructV2 != null && C1694940u6D.LJIIIIZZ(seriesStructV2)) {
                value2 = CeContentSaleType.IAP.getValue();
            }
            eventMapBuilderNewBuilder.appendParam("ce_contentsale_type", value2);
            Aweme aweme10 = this.h;
            if (aweme10 != null && aweme10.isSeriesAweme()) {
                if (C1692800u2l.LJFF(this.h)) {
                    Aweme aweme11 = this.h;
                    if (aweme11 != null && (entertainmentProductStruct = aweme11.entertainmentProductInfo) != null) {
                        str4 = entertainmentProductStruct.buyPanelSchema;
                    }
                    if (StringExtKt.isNotNullOrEmpty(str4)) {
                        i = 1;
                    }
                }
                eventMapBuilderNewBuilder.appendParam("is_balance_sufficient", i);
            }
            interfaceC1685090tqKLJJJZ.LJIJ(mEventType, "buy_complete_content_click", eventMapBuilderNewBuilder.builder());
        }
    }

    public FeedPaymentCardPresenterV2(View view, View view2) {
        this.E = view;
        this.F = view2;
        DisplayMetrics displayMetrics = ApplicationHolder.getApplication().getResources().getDisplayMetrics();
        this.g1 = displayMetrics.widthPixels;
        this.p1 = displayMetrics.heightPixels;
        this.u1 = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 829));
        this.v1 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0154 A[PHI: r9
      0x0154: PHI (r9v2 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:34:0x005e, B:32:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL(android.view.View r14, com.ss.android.ugc.aweme.feed.model.VideoItemParams r15) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentCardPresenterV2.LJJIL(android.view.View, com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJLIIL(boolean z, Aweme aweme, C960800b07 params) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJLIIL(z, aweme, params);
        if (z && this.v1 && params.LIZ < 300) {
            ALog.i("PaymentCardV2", "onPreviewing-> doShowAnimation");
            this.v1 = false;
            LJJLIIIIJ();
            LJJLIIIJJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJLL(boolean z, Aweme aweme, C960800b07 params) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJLL(z, aweme, params);
        if ((LJJJJL() || LJJJJLI()) && z) {
            EventBusWrapper.post(new C1136680fZn(true));
        }
        this.L0 = true;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJZ(boolean z, Aweme aweme, C1684710tpi params, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJJZ(z, aweme, params, bool, bool2);
        if (z && this.v1) {
            ALog.i("PaymentCardV2", "FeedPaymentCardPresenter ###第一次试看结束###，展示付费卡片");
            this.v1 = false;
            LJJLIIIIJ();
            LJJLIIIJJI();
        }
        if (LJJJJL() || LJJJJLI()) {
            EventBusWrapper.post(new C1136680fZn(false));
        }
        LJJLJLI();
        this.L0 = false;
    }
}
