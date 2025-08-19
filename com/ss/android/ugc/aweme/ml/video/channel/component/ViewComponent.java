package com.ss.android.ugc.aweme.ml.video.channel.component;

import X.C14HE;
import X.C1685200tqV;
import X.C1685230tqY;
import X.C1686380tsP;
import X.C1686390tsQ;
import X.C1686600tsl;
import X.C1686620tsn;
import X.C1686860ttB;
import X.C1686890ttE;
import X.C1687810tui;
import X.C1688600tvz;
import X.C1688670tw6;
import X.C1690690tzM;
import X.C1701930uHU;
import X.C1B3L;
import X.C1B3T;
import X.C1B3U;
import X.C1B3V;
import X.C1B52;
import X.C1B5B;
import X.C1B6L;
import X.C1B6T;
import X.C1B6X;
import X.C1B6Y;
import X.C1B6Z;
import X.C1B78;
import X.C1B7M;
import X.C2202841B3f;
import X.C2203401B5j;
import X.C2203691B6m;
import X.C2384211IEu;
import X.C920003bv;
import X.InterfaceC2203521B5v;
import Y.ASListenerS15S0200000_46;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedPerfOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLInterceptorMuteVideoSetting;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.component.ViewComponent;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLScrollPreloadAllCardVideoConfigExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLScrollPreloadAllCardVideoExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.ItemImgDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.PreloadTriggerType;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.smallwindow.module.MLChannelSmallWindowModule;
import com.ss.android.ugc.aweme.ml.video.channel.utils.SmallWindowHelper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class ViewComponent extends C1B6Z {
    public C2203691B6m b;
    public QUIManager c;
    public MLChannelSmallWindowModule d;
    public C1B78 e;
    public boolean f;
    public boolean g;
    public final Lazy h;
    public RecyclerView.OnFlingListener i;
    public C1B6L j;

    @Override // X.C1B6Z
    public final void LIZ() {
        LJIIIIZZ().Ej0(new C1686600tsl(), false);
    }

    public final void LJJ() {
        C2Feed c2FeedLIZLLL;
        if (MLScrollPreloadAllCardVideoConfigExperiments.LIZ().LIZ()) {
            if (NetworkStateManager.getInstance().LIZJ() && (c2FeedLIZLLL = LIZLLL()) != null) {
                c2FeedLIZLLL.LJIJ();
                return;
            }
            return;
        }
        C2Feed c2FeedLIZLLL2 = LIZLLL();
        if (c2FeedLIZLLL2 == null) {
            return;
        }
        c2FeedLIZLLL2.LJIJ();
    }

    @Override // X.C1B6Z
    public final void onDestroy() {
        RecyclerView recyclerView;
        C2Feed c2FeedLIZLLL = LIZLLL();
        if (c2FeedLIZLLL != null) {
            Object listener = this.h.getValue();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((CopyOnWriteArrayList) c2FeedLIZLLL.C.LIZLLL).remove(listener);
        }
        if (!MLChannelFeedPerfOpt.LIZ().LJIIJ()) {
            Lazy lazy = ItemImgDisplayManager.LIZ;
            C2Feed c2FeedLIZLLL2 = LIZLLL();
            if (c2FeedLIZLLL2 != null) {
                recyclerView = c2FeedLIZLLL2.getRecyclerView();
            } else {
                recyclerView = null;
            }
            ItemImgDisplayManager.LJFF(recyclerView);
        }
    }

    @Override // X.C1B6Z
    public final void onPause() {
        RecyclerView recyclerView;
        if (MLScrollPreloadAllCardVideoExperiments.LIZ()) {
            this.f = true;
            C2Feed c2FeedLIZLLL = LIZLLL();
            if (c2FeedLIZLLL != null) {
                c2FeedLIZLLL.LIZLLL();
            }
        }
        C2203401B5j.LJFF();
        if (MLChannelFeedPerfOpt.LIZ().LJIIJ()) {
            Lazy lazy = ItemImgDisplayManager.LIZ;
            C2Feed c2FeedLIZLLL2 = LIZLLL();
            if (c2FeedLIZLLL2 != null) {
                recyclerView = c2FeedLIZLLL2.getRecyclerView();
            } else {
                recyclerView = null;
            }
            ItemImgDisplayManager.LJFF(recyclerView);
        }
    }

    @Override // X.C1B6Z
    public final void onResume() {
        boolean zAreEqual;
        Aweme aweme;
        QArchLiveData<List<Aweme>> qArchLiveData;
        List<Aweme> value;
        Boolean boolValueOf;
        String aid;
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData2;
        MLChannelPlayableCardModel value2;
        QArchLiveData<Boolean> qArchLiveData3;
        C1686390tsQ c1686390tsQLIZJ = LIZJ();
        if (c1686390tsQLIZJ != null && (qArchLiveData3 = c1686390tsQLIZJ.c) != null) {
            zAreEqual = Intrinsics.areEqual(qArchLiveData3.getValue(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        RecyclerView recyclerView = null;
        if (!zAreEqual) {
            C1686390tsQ c1686390tsQLIZJ2 = LIZJ();
            if (c1686390tsQLIZJ2 != null && (qArchLiveData2 = c1686390tsQLIZJ2.e) != null && (value2 = qArchLiveData2.getValue()) != null) {
                aweme = value2.a;
            } else {
                aweme = null;
            }
            C1686390tsQ c1686390tsQLIZJ3 = LIZJ();
            if (c1686390tsQLIZJ3 != null && (qArchLiveData = c1686390tsQLIZJ3.j) != null && (value = qArchLiveData.getValue()) != null && (boolValueOf = Boolean.valueOf(CollectionsKt___CollectionsKt.contains(value, aweme))) != null && !Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                Iterator<T> it = ((C1701930uHU) C1B5B.LIZ(LJIIIIZZ())).LIZJ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    C2Model c2Model = (C2Model) next;
                    if ((c2Model instanceof MLChannelPlayableCardModel) && Intrinsics.areEqual(((MLChannelPlayableCardModel) c2Model).a.getAid(), aid)) {
                        if (next == null) {
                            break;
                        }
                    }
                }
                LJIIIIZZ().Ej0(new C1685230tqY(null), false);
            }
        }
        if (MLScrollPreloadAllCardVideoConfigExperiments.LIZ().LIZLLL()) {
            if (ItemImgDisplayManager.LIZ()) {
                ItemImgDisplayManager.LJIIIZ(PreloadTriggerType.Resume);
            } else {
                LJJ();
            }
        }
        if (MLChannelFeedPerfOpt.LIZ().LJIIJ()) {
            Lazy lazy = ItemImgDisplayManager.LIZ;
            C2Feed c2FeedLIZLLL = LIZLLL();
            if (c2FeedLIZLLL != null) {
                recyclerView = c2FeedLIZLLL.getRecyclerView();
            }
            ItemImgDisplayManager.LJI(recyclerView, new ALambdaS877S0100000_46(this, 889));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewComponent(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = true;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 888));
    }

    @Override // X.C1B6Z
    public final void LJIILIIL(Configuration newConfig) {
        QArchLiveData<Unit> qArchLiveData;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C1686390tsQ c1686390tsQLIZJ = LIZJ();
        if (c1686390tsQLIZJ != null && (qArchLiveData = c1686390tsQLIZJ.p) != null) {
            qArchLiveData.setValue(Unit.INSTANCE);
        }
    }

    @Override // X.C1B6Z
    public final void handlePageStop(boolean z) {
        if (MLScrollPreloadAllCardVideoExperiments.LIZ()) {
            this.f = true;
            C2Feed c2FeedLIZLLL = LIZLLL();
            if (c2FeedLIZLLL != null) {
                c2FeedLIZLLL.LIZLLL();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, X.0cOi, androidx.recyclerview.widget.RecyclerView$OnScrollListener] */
    public final void LJJIFFI(final View view) {
        final RecyclerView recyclerView;
        Aweme aweme;
        String aid;
        final OScrollStateHelper oScrollStateHelper;
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData3;
        MLChannelPlayableCardModel value;
        final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s3x);
        View view2 = null;
        if (frameLayout != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.cyz);
        } else {
            recyclerView = null;
        }
        C1686390tsQ c1686390tsQLIZJ = LIZJ();
        if (c1686390tsQLIZJ != null && (qArchLiveData3 = c1686390tsQLIZJ.e) != null && (value = qArchLiveData3.getValue()) != null) {
            aweme = value.a;
        } else {
            aweme = null;
        }
        C1B52 c1b52LJIIIIZZ = LJIIIIZZ();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1b52LJIIIIZZ.wM(new C1686890ttE(aid, (int) ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition()));
        C2Feed c2FeedLIZLLL = LIZLLL();
        if (c2FeedLIZLLL != null) {
            oScrollStateHelper = c2FeedLIZLLL.o;
        } else {
            oScrollStateHelper = 0;
        }
        C1B78 c1b78 = this.e;
        if (c1b78 != null && oScrollStateHelper != 0) {
            oScrollStateHelper.LJIILL(c1b78);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = new RecyclerView.OnScrollListener() { // from class: X.0cOi
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, i, i2);
                View view3 = view;
                final OScrollStateHelper oScrollStateHelper2 = oScrollStateHelper;
                final Ref.ObjectRef<RecyclerView.OnScrollListener> objectRef2 = objectRef;
                final RecyclerView recyclerView3 = recyclerView;
                TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.0cOh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecyclerView recyclerView4;
                        OScrollStateHelper oScrollStateHelper3 = oScrollStateHelper2;
                        if (oScrollStateHelper3 != null) {
                            oScrollStateHelper3.LJ(CardContextState.TriggerReason.SCROLL);
                        }
                        RecyclerView.OnScrollListener onScrollListener = objectRef2.element;
                        if (onScrollListener != null && (recyclerView4 = recyclerView3) != null) {
                            recyclerView4.removeOnScrollListener(onScrollListener);
                        }
                    }
                });
            }
        };
        objectRef.element = r0;
        if (oScrollStateHelper != 0) {
            oScrollStateHelper.LIZIZ(r0);
        }
        C1686390tsQ c1686390tsQLIZJ2 = LIZJ();
        if (c1686390tsQLIZJ2 != null && (qArchLiveData2 = c1686390tsQLIZJ2.h) != null) {
            qArchLiveData2.setValue(Boolean.TRUE);
        }
        C1686390tsQ c1686390tsQLIZJ3 = LIZJ();
        if (c1686390tsQLIZJ3 != null && (qArchLiveData = c1686390tsQLIZJ3.c) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
        int i = SmallWindowHelper.LIZ;
        SmallWindowHelper.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cy0));
        MLChannelSmallWindowModule mLChannelSmallWindowModule = this.d;
        if (mLChannelSmallWindowModule != null) {
            view2 = mLChannelSmallWindowModule.getView();
        }
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.1B6l
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ Animator.AnimatorListener a;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.onAnimationCancel(p0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.onAnimationRepeat(p0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.onAnimationStart(p0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) throws JSONException {
                View view3;
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewComponent viewComponent = this.b;
                MLChannelSmallWindowModule mLChannelSmallWindowModule2 = viewComponent.d;
                if (mLChannelSmallWindowModule2 == null) {
                    return;
                }
                QUIManager qUIManager = viewComponent.c;
                if (qUIManager != null) {
                    Intrinsics.checkNotNull(mLChannelSmallWindowModule2);
                    qUIManager.unbind(mLChannelSmallWindowModule2.getClass());
                }
                FrameLayout frameLayout2 = frameLayout;
                MLChannelSmallWindowModule mLChannelSmallWindowModule3 = this.b.d;
                if (mLChannelSmallWindowModule3 != null) {
                    view3 = mLChannelSmallWindowModule3.getView();
                } else {
                    view3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout2, view3);
            }

            {
                Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Animator.AnimatorListener.class.getClassLoader(), new Class[]{Animator.AnimatorListener.class}, C2203701B6n.a);
                if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
                    this.a = (Animator.AnimatorListener) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.animation.Animator.AnimatorListener");
            }
        };
        if (view2 != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", view2.getAlpha(), 0.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, animatorListener);
            objectAnimatorOfFloat.start();
        }
    }

    /* JADX WARN: Type inference failed for: r0v80, types: [T, kotlin.Unit] */
    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) {
        int iLJ;
        int iIntValue;
        Object objCreateFailure;
        final RecyclerView recyclerView;
        RecyclerView.OnFlingListener onFlingListener;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(view, "view");
        MLVideoChannelType mLVideoChannelTypeBl1 = LJIIIIZZ().bl1();
        int[] iArr = C2202841B3f.LIZ;
        if (iArr[mLVideoChannelTypeBl1.ordinal()] == 1) {
            iLJ = 0;
        } else {
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            FragmentActivity fragmentActivityLIZIZ = LIZIZ();
            c14he.getClass();
            iLJ = C14HE.LJ(fragmentActivityLIZIZ);
        }
        if (iArr[LJIIIIZZ().bl1().ordinal()] == 2) {
            iIntValue = R.drawable.__res_0x7f0848df;
        } else {
            Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f0848de);
            boolean zIsNightMode = TiktokSkinHelper.isNightMode();
            Integer numValueOf2 = Integer.valueOf(R.drawable.__res_0x7f0848dd);
            if (zIsNightMode) {
                numValueOf = numValueOf2;
            }
            iIntValue = numValueOf.intValue();
        }
        view.setBackgroundResource(iIntValue);
        int paddingLeft = view.getPaddingLeft();
        int statusBarHeight = UIUtils.getStatusBarHeight(view.getContext());
        try {
            objCreateFailure = Integer.valueOf(AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ext5.mlc", "gpxsi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = 0;
        }
        view.setPadding(paddingLeft, statusBarHeight + ((Number) objCreateFailure).intValue(), view.getPaddingRight(), iLJ);
        if (LJIIIIZZ().bl1() == MLVideoChannelType.PAD_LONG_VIDEO_FEED_DRAWER_PAGE) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s3x).setBackgroundColor(0);
        }
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B6Y.class), new ALambdaS930S0100000_46(this, 580));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B6X.class), new ALambdaS930S0100000_46(this, 581));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1688600tvz.class), new ALambdaS930S0100000_46(this, 582));
        C2384211IEu c2384211IEu = C2384211IEu.LIZIZ;
        if (c2384211IEu.LJIIIZ()) {
            C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B3T.class), new ALambdaS930S0100000_46(this, 583));
        }
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1688670tw6.class), new ALambdaS930S0100000_46(this, 584));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B3V.class), new ALambdaS930S0100000_46(this, 585));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B3U.class), new ALambdaS930S0100000_46(this, 586));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1686620tsn.class), new ALambdaS930S0100000_46(this, 587));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B6T.class), new ALambdaS518S0200000_46(this, view, 130));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1685230tqY.class), new ALambdaS518S0200000_46(this, view, 126));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1B3L.class), new ALambdaS518S0200000_46(this, view, NitaOptAB.OPEN_ALL));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1686860ttB.class), new ALambdaS930S0100000_46(this, 577));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1685200tqV.class), new ALambdaS518S0200000_46(this, view, 129));
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1687810tui.class), new ALambdaS930S0100000_46(this, 578));
        if (((Boolean) MLInterceptorMuteVideoSetting.LIZ.getValue()).booleanValue()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1686380tsP.class), new ALambdaS930S0100000_46(this, 579));
        C2Feed c2FeedLIZLLL = LIZLLL();
        RecyclerView recyclerView3 = null;
        if (c2FeedLIZLLL != null && (recyclerView2 = c2FeedLIZLLL.getRecyclerView()) != null) {
            recyclerView2.addOnScrollListener(new ASListenerS15S0200000_46(this, recyclerView2, 1));
        }
        C2Feed c2FeedLIZLLL2 = LIZLLL();
        if (c2FeedLIZLLL2 != null) {
            recyclerView = c2FeedLIZLLL2.getRecyclerView();
        } else {
            recyclerView = null;
        }
        if (MLChannelFeedPerfOpt.LIZ().LJII()) {
            if (recyclerView != null) {
                onFlingListener = recyclerView.getOnFlingListener();
            } else {
                onFlingListener = null;
            }
            this.i = onFlingListener;
            if (recyclerView != null) {
                recyclerView.setOnFlingListener(new RecyclerView.OnFlingListener() { // from class: X.1B6M
                    /* JADX WARN: Type inference failed for: r3v2, types: [X.1B6L, java.lang.Runnable] */
                    @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
                    public final boolean onFling(int i2, int i3) {
                        RecyclerView recyclerView4;
                        ViewComponent viewComponent = this.LIZ;
                        RecyclerView recyclerView5 = recyclerView;
                        C1B6L c1b6l = viewComponent.j;
                        if (c1b6l != null) {
                            ItemImgDisplayManager.LJ(false);
                            if (recyclerView5 != null) {
                                TimonTransmit.android_view_View_removeCallbacks(recyclerView5, c1b6l);
                            }
                            viewComponent.j = null;
                        }
                        if (i3 > 0) {
                            long jLIZ = C19723711zU.LIZ(i3) - MLChannelFeedPerfOpt.LIZ().LJIIIIZZ();
                            if (jLIZ > 0 && (recyclerView4 = recyclerView) != null) {
                                final ViewComponent viewComponent2 = this.LIZ;
                                ?? r3 = new Runnable() { // from class: X.1B6L
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        RecyclerView recyclerView6;
                                        if (ItemImgDisplayManager.LIZ()) {
                                            ItemImgDisplayManager.LJ(true);
                                            return;
                                        }
                                        C2Feed c2FeedLIZLLL3 = viewComponent2.LIZLLL();
                                        if (c2FeedLIZLLL3 == null || (recyclerView6 = c2FeedLIZLLL3.e) == null) {
                                            return;
                                        }
                                        c2FeedLIZLLL3.LJIILLIIL(recyclerView6, true);
                                    }
                                };
                                viewComponent2.j = r3;
                                TimonTransmit.android_view_View_postDelayed(recyclerView4, r3, jLIZ);
                            }
                        }
                        RecyclerView.OnFlingListener onFlingListener2 = this.LIZ.i;
                        if (onFlingListener2 == null) {
                            return false;
                        }
                        return onFlingListener2.onFling(i2, i3);
                    }
                });
            }
        }
        C2Feed c2FeedLIZLLL3 = LIZLLL();
        if (c2FeedLIZLLL3 != null) {
            c2FeedLIZLLL3.getRecyclerView();
        }
        if (c2384211IEu.LJIIIZ()) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06011f));
        }
        C2Feed c2FeedLIZLLL4 = LIZLLL();
        if (c2FeedLIZLLL4 != null) {
            Object listener = this.h.getValue();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((CopyOnWriteArrayList) c2FeedLIZLLL4.C.LIZLLL).add(listener);
        }
        if (!MLChannelFeedPerfOpt.LIZ().LJIIJ()) {
            Lazy lazy = ItemImgDisplayManager.LIZ;
            C2Feed c2FeedLIZLLL5 = LIZLLL();
            if (c2FeedLIZLLL5 != null) {
                recyclerView3 = c2FeedLIZLLL5.getRecyclerView();
            }
            ItemImgDisplayManager.LJI(recyclerView3, new ALambdaS877S0100000_46(this, 890));
        }
    }
}
