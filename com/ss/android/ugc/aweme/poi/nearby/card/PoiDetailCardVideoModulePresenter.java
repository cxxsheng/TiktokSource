package com.ss.android.ugc.aweme.poi.nearby.card;

import X.AbstractC1011380cJh;
import X.AbstractC1489950ola;
import X.C0WOS;
import X.C0XNL;
import X.C1383480lzr;
import X.C1489220okP;
import X.C1913910znO;
import X.C1HG8;
import X.C1HG9;
import X.C1HGB;
import X.C20744015zf;
import X.C2401111IsM;
import X.C817760Vvn;
import X.C823780WDd;
import X.InterfaceC1914010znY;
import X.InterfaceC1914730zoi;
import X.InterfaceC823770WDc;
import Y.ACListenerS33S0200000_20;
import Y.AObjectS168S0100000_31;
import Y.AObserverS259S0100000_29;
import Y.AUListenerS232S0100000_50;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.layout.WrapLineFlowLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.collect.net.PoiCollectResponse;
import com.ss.android.ugc.aweme.poi.collect.net.PoiFeedDetailCollectApi;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.nearby.card.MobHelper;
import com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardVideoModulePresenter;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class PoiDetailCardVideoModulePresenter extends AbstractC1489950ola implements View.OnClickListener, View.OnLongClickListener {
    public DmtTextView A;
    public View B;
    public DmtTextView C;
    public LinearLayout D;
    public DmtButton E;
    public DmtButton F;
    public BubblePopupWindow G;
    public WrapLineFlowLayout H;
    public final C1HGB H0;
    public ImageView I;

    /* renamed from: J, reason: collision with root package name */
    public DmtTextView f11718J;
    public View K;
    public LinearLayout L;
    public ConstraintLayout M;
    public SmartImageView N;

    /* renamed from: O, reason: collision with root package name */
    public DmtTextView f11719O;
    public DmtTextView P;
    public DmtTextView Q;
    public DmtTextView R;
    public FrameLayout S;
    public View T;
    public int U;
    public int V;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public int f11720X;

    /* renamed from: Y, reason: collision with root package name */
    public NearbyLifeCardStruct f11721Y;
    public final C1HG8 Z;
    public NearbyFeedCardVM g;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11722m;
    public boolean o;
    public long p;
    public boolean q;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public AnimationSet f11723t;
    public ValueAnimator u;
    public LinearLayout v;
    public ConstraintLayout w;
    public FrameLayout x;
    public DmtTextView y;
    public LinearLayout z;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(253));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 588));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(518));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(215));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(214));
    public int l = -1;
    public boolean n = true;
    public final Map<Double, Integer> r = new LinkedHashMap();

    @Override // X.AbstractC1489950ola
    public final void b0() {
        ThreadUtils.LIZ(this.Z);
        ThreadUtils.runOnUiThread(this.H0);
    }

    public final Context getContext() {
        return getQContext().context();
    }

    @Override // X.AbstractC1489950ola
    public final void a0() {
        int i;
        ThreadUtils.LIZ(this.H0);
        ThreadUtils.runOnUiThread(this.Z);
        Lazy lazy = MobHelper.LIZ;
        MobHelper.LJIIJ(this.f11721Y);
        NearbyLifeCardStruct nearbyLifeCardStruct = this.f11721Y;
        AbstractC1011380cJh abstractC1011380cJh = this.d;
        if (abstractC1011380cJh != null) {
            i = abstractC1011380cJh.c;
        } else {
            i = -1;
        }
        MobHelper.LJI(nearbyLifeCardStruct, i, null);
    }

    public final void m0() {
        Aweme aweme;
        AbstractC1011380cJh abstractC1011380cJh = this.d;
        if (abstractC1011380cJh != null && (aweme = abstractC1011380cJh.b) != null) {
            String aid = aweme.getAid();
            if (aid != null && aid.length() > 0) {
                C2401111IsM.LIZIZ.LJJJZ(aid);
            }
            EventBusWrapper.post(new DeleteAwemeEvent(aweme, "homepage_fresh", "PoiDetailCardModulePresenter.handleDislike"));
        }
        DmtToast.makeNeutralToast(getContext(), C817760Vvn.LJFF(R.string.__res_0x7f116a25)).show();
    }

    @Override // X.AbstractC1489950ola, X.AbstractC1011080cJD
    public final void unBindSafe() {
        this.e = null;
        EventBusWrapper.unregister(this);
        this.f11721Y = null;
        this.l = -1;
        this.f11722m = false;
        this.n = true;
        this.o = false;
        this.p = 0L;
        this.q = false;
        AnimationSet animationSet = this.f11723t;
        if (animationSet != null) {
            animationSet.cancel();
        }
        ValueAnimator valueAnimator = this.u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void p0() throws Throwable {
        String poiId;
        this.n = false;
        int i = !this.f11722m ? 1 : 0;
        PoiFeedDetailCollectApi poiFeedDetailCollectApi = (PoiFeedDetailCollectApi) this.f.getValue();
        SimplePoiInfoStruct simplePoiInfoStructY = Y();
        if (simplePoiInfoStructY == null || (poiId = simplePoiInfoStructY.getPoiId()) == null) {
            poiId = "";
        }
        poiFeedDetailCollectApi.collectPoi(poiId, i, "awemeId", "source", "fToken", "fSceneName", null, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<PoiCollectResponse>() { // from class: X.1HFq
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.n = true;
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(PoiCollectResponse t2) {
                Drawable background;
                TransitionDrawable transitionDrawable;
                Intrinsics.checkNotNullParameter(t2, "t");
                final PoiDetailCardVideoModulePresenter poiDetailCardVideoModulePresenter = this.a;
                boolean z = poiDetailCardVideoModulePresenter.f11722m;
                boolean z2 = !z;
                if (z != z2) {
                    poiDetailCardVideoModulePresenter.f11722m = z2;
                    poiDetailCardVideoModulePresenter.c0(z2);
                    ImageView imageView = poiDetailCardVideoModulePresenter.I;
                    String poiId2 = null;
                    if (imageView != null) {
                        background = imageView.getBackground();
                    } else {
                        background = null;
                    }
                    if ((background instanceof TransitionDrawable) && (transitionDrawable = (TransitionDrawable) background) != null) {
                        if (poiDetailCardVideoModulePresenter.f11722m) {
                            transitionDrawable.startTransition(300);
                            TimonTransmit.android_view_View_postDelayed(poiDetailCardVideoModulePresenter.getView(), new Runnable() { // from class: X.0old
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    float fK0 = (poiDetailCardVideoModulePresenter.k0(14.0d) / 2) + poiDetailCardVideoModulePresenter.k0(15.0d);
                                    PoiDetailCardVideoModulePresenter poiDetailCardVideoModulePresenter2 = poiDetailCardVideoModulePresenter;
                                    BubblePopupWindow bubblePopupWindow = poiDetailCardVideoModulePresenter2.G;
                                    if (bubblePopupWindow != null) {
                                        bubblePopupWindow.LJIILL(fK0, 48, poiDetailCardVideoModulePresenter2.K, false);
                                    }
                                    Lazy lazy = MobHelper.LIZ;
                                    MobHelper.LJIIJJI(poiDetailCardVideoModulePresenter.f11721Y);
                                }
                            }, 100L);
                        } else {
                            transitionDrawable.reverseTransition(300);
                            BubblePopupWindow bubblePopupWindow = poiDetailCardVideoModulePresenter.G;
                            if (bubblePopupWindow != null && bubblePopupWindow.isShowing()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
                            }
                            DmtToast.makeNeutralToast(poiDetailCardVideoModulePresenter.getContext(), C817760Vvn.LJFF(R.string.__res_0x7f116893)).show();
                        }
                    }
                    ValueAnimator valueAnimator = poiDetailCardVideoModulePresenter.u;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                    boolean z3 = poiDetailCardVideoModulePresenter.f11722m;
                    SimplePoiInfoStruct simplePoiInfoStructY2 = poiDetailCardVideoModulePresenter.Y();
                    if (simplePoiInfoStructY2 != null) {
                        poiId2 = simplePoiInfoStructY2.getPoiId();
                    }
                    EventBusWrapper.post(new C20744015zf(z3 ? 1 : 0, poiId2, 9));
                    if (poiDetailCardVideoModulePresenter.f11722m) {
                        Lazy lazy = MobHelper.LIZ;
                        MobHelper.LJIIIZ(poiDetailCardVideoModulePresenter.f11721Y);
                    } else {
                        Lazy lazy2 = MobHelper.LIZ;
                        MobHelper.LJ(poiDetailCardVideoModulePresenter.f11721Y);
                    }
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [X.1HG8] */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.1HGB] */
    public PoiDetailCardVideoModulePresenter() {
        k0(800.0d);
        this.s = k0(2.0d);
        this.U = k0(88.0d);
        this.V = k0(21.0d);
        this.W = this.U - k0(44.0d);
        this.f11720X = this.V - k0(15.0d);
        this.Z = new Runnable() { // from class: X.1HG8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout frameLayout;
                PoiDetailCardVideoModulePresenter poiDetailCardVideoModulePresenter = this.a;
                AnimationSet animationSet = poiDetailCardVideoModulePresenter.f11723t;
                if (animationSet != null && (frameLayout = poiDetailCardVideoModulePresenter.x) != null) {
                    frameLayout.startAnimation(animationSet);
                }
            }
        };
        this.H0 = new Runnable() { // from class: X.1HGB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout frameLayout = this.a.x;
                if (frameLayout != null) {
                    frameLayout.clearAnimation();
                }
            }
        };
    }

    public final void o0() {
        String poiDetailSchema;
        SimplePoiInfoStruct simplePoiInfoStructY = Y();
        if (simplePoiInfoStructY != null && (poiDetailSchema = simplePoiInfoStructY.getPoiDetailSchema()) != null) {
            boolean zIsEnabled = false;
            if (poiDetailSchema.length() > 0) {
                Activity activity = null;
                if (1 != 0) {
                    if (C1489220okP.LIZ()) {
                        try {
                            zIsEnabled = ((AccessibilityManager) getView().getContext().getSystemService("accessibility")).isEnabled();
                        } catch (Exception unused) {
                        }
                        if (zIsEnabled) {
                            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                            if (iPoiServiceLLJJJJLIIL == null) {
                                return;
                            }
                            Context context = getContext();
                            if (context instanceof Activity) {
                                activity = (Activity) context;
                            }
                            if (activity instanceof FragmentActivity) {
                                PoiBundle poiBundleV = V();
                                C1913910znO c1913910znO = new C1913910znO();
                                c1913910znO.LIZJ = 0.75f;
                                c1913910znO.LJ = new InterfaceC1914010znY() { // from class: X.1HFv
                                    @Override // X.InterfaceC1914010znY
                                    public final void onShowHeightChange(float f, float f2) {
                                        QLiveData<Boolean> qLiveData;
                                        QLiveData<Boolean> qLiveData2;
                                        if (f > 0.0f) {
                                            EventBusWrapper.post(new C2209551BTa(false, "PoiDetailCardVideoModulePresenter", 0));
                                            NearbyFeedCardVM nearbyFeedCardVM = this.LIZ.g;
                                            if (nearbyFeedCardVM != null && (qLiveData2 = nearbyFeedCardVM.g) != null) {
                                                qLiveData2.setValue(Boolean.FALSE);
                                                return;
                                            }
                                            return;
                                        }
                                        EventBusWrapper.post(new C2209551BTa(true, "PoiDetailCardVideoModulePresenter", 0));
                                        NearbyFeedCardVM nearbyFeedCardVM2 = this.LIZ.g;
                                        if (nearbyFeedCardVM2 == null || (qLiveData = nearbyFeedCardVM2.g) == null) {
                                            return;
                                        }
                                        qLiveData.setValue(Boolean.TRUE);
                                    }
                                };
                                c1913910znO.LJFF = new InterfaceC1914730zoi() { // from class: X.0jm9
                                    @Override // X.InterfaceC1914730zoi
                                    public final void LIZLLL() {
                                    }

                                    @Override // X.InterfaceC1914730zoi
                                    public final boolean LIZ() {
                                        return ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
                                    }

                                    @Override // X.InterfaceC1914730zoi
                                    public final void LIZIZ() {
                                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                                    }

                                    @Override // X.InterfaceC1914730zoi
                                    public final void LIZJ() {
                                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                                    }
                                };
                                iPoiServiceLLJJJJLIIL.LLII((FragmentActivity) activity, poiBundleV, c1913910znO.LIZ(), "");
                                return;
                            }
                            return;
                        }
                    }
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), poiDetailSchema);
                    smartRouteBuildRoute.withParam("enter_from", "homepage_fresh");
                    smartRouteBuildRoute.withParam("enter_method", "poi_card");
                    smartRouteBuildRoute.open();
                }
            }
        }
    }

    public final void q0() {
        Aweme aweme;
        LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
        AbstractC1011380cJh abstractC1011380cJh = this.d;
        if (abstractC1011380cJh != null) {
            aweme = abstractC1011380cJh.b;
        } else {
            aweme = null;
        }
        builder.LIZJ(aweme);
        builder.LJII("homepage_hot");
        LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116a26);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        C823780WDd c823780WDd = new C823780WDd(R.drawable.__res_0x7f084dd8, strLJFF, 0, new InterfaceC823770WDc() { // from class: X.1HFy
            @Override // X.InterfaceC823770WDc
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Lazy lazy = MobHelper.LIZ;
                MobHelper.LJIIIIZZ(this.LIZ.f11721Y, "location");
                this.LIZ.m0();
            }
        });
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f116a24);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        C823780WDd c823780WDd2 = new C823780WDd(R.drawable.__res_0x7f084dd7, strLJFF2, 0, new InterfaceC823770WDc() { // from class: X.1HG1
            @Override // X.InterfaceC823770WDc
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Lazy lazy = MobHelper.LIZ;
                MobHelper.LJIIIIZZ(this.LIZ.f11721Y, "card_type");
                this.LIZ.m0();
            }
        });
        String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f116a27);
        String strLJFF4 = C817760Vvn.LJFF(R.string.__res_0x7f116a28);
        Intrinsics.checkNotNull(strLJFF3);
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(strLJFF4);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderValueOf, "valueOf(...)");
        Dialog dialogLJJLJ = C2401111IsM.LIZIZ.LJJLJ(getContext(), longPressDialogConfig, CollectionsKt__CollectionsKt.mutableListOf(c823780WDd, c823780WDd2, new C823780WDd(R.drawable.__res_0x7f084dd9, strLJFF3, 0, null, new C0WOS(spannableStringBuilderValueOf, strLJFF3))));
        if (dialogLJJLJ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogLJJLJ);
        }
    }

    @Override // X.AbstractC1489950ola, X.AbstractC1011080cJD
    public final void T() {
        int i;
        DmtButton dmtButton;
        DmtButton dmtButton2;
        ImageView imageView;
        DmtTextView dmtTextView;
        Activity activity;
        BubblePopupWindow bubblePopupWindow;
        Drawable drawableMutate;
        TextPaint paint;
        this.v = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.k36);
        this.w = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.drf);
        this.x = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.i4s);
        this.L = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pop);
        this.y = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2ya_res_0x7f0abbdf);
        this.z = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.poq);
        this.A = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x__res_0x7f0abbde);
        this.B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4p1_res_0x7f0ac72c);
        this.C = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x__res_0x7f0abbdc);
        View view = getView();
        if (!C1489220okP.LIZ() && !C1HG9.LIZIZ()) {
            i = R.id.pot;
        } else {
            i = R.id.pou;
        }
        WrapLineFlowLayout wrapLineFlowLayout = (WrapLineFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        this.H = wrapLineFlowLayout;
        if (wrapLineFlowLayout != null) {
            wrapLineFlowLayout.setVisibility(0);
        }
        this.D = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pos);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yq3);
        Drawable drawableMutate2 = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2893, (ViewGroup) null);
        this.K = viewInflate;
        if (viewInflate != null) {
            dmtButton = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cl4);
        } else {
            dmtButton = null;
        }
        this.E = dmtButton;
        View view2 = this.K;
        if (view2 != null) {
            dmtButton2 = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cl5);
        } else {
            dmtButton2 = null;
        }
        this.F = dmtButton2;
        View view3 = this.K;
        if (view3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ncq);
        } else {
            imageView = null;
        }
        this.I = imageView;
        View view4 = this.K;
        if (view4 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._2x__res_0x7f0abbdd);
        } else {
            dmtTextView = null;
        }
        this.f11718J = dmtTextView;
        Context context = getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null) {
            View viewInflate2 = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d29cf, (ViewGroup) null);
            bubblePopupWindow = new BubblePopupWindow(activity, true);
            bubblePopupWindow.LJIIL(viewInflate2);
            bubblePopupWindow.LJIILIIL(false);
            bubblePopupWindow.LJIIZILJ = 300L;
            bubblePopupWindow.LJIJ = 300L;
            bubblePopupWindow.LJIILJJIL = PageSessionHandleDelay.DEFAULT;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id._2x5_res_0x7f0abbd6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS33S0200000_20(bubblePopupWindow, this, 74));
            }
        } else {
            bubblePopupWindow = null;
        }
        this.G = bubblePopupWindow;
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(new TranslateAnimation(0.0f, 0.0f, k0(30.0d), 0.0f));
        animationSet.addAnimation(new AlphaAnimation(0.0f, 1.0f));
        animationSet.setInterpolator(new C1383480lzr());
        animationSet.setDuration(300L);
        this.f11723t = animationSet;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (valueAnimatorOfFloat != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1HGC
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.n = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.n = true;
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS232S0100000_50(this, 20));
        } else {
            valueAnimatorOfFloat = null;
        }
        this.u = valueAnimatorOfFloat;
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f16);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
        } else {
            drawableMutate = null;
        }
        Drawable drawable2 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f0f);
        if (drawable2 != null) {
            DrawableCompat.wrap(drawable2);
            drawableMutate2 = drawable2.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
            DrawableCompat.setTint(drawableMutate2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.Secondary));
        }
        ImageView imageView2 = this.I;
        if (imageView2 != null) {
            TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableMutate, drawableMutate2});
            transitionDrawable.setCrossFadeEnabled(true);
            imageView2.setBackground(transitionDrawable);
        }
        LinearLayout linearLayout = this.z;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, this);
        }
        LinearLayout linearLayout2 = this.D;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, this);
        }
        DmtButton dmtButton3 = this.E;
        if (dmtButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton3, this);
        }
        DmtButton dmtButton4 = this.F;
        if (dmtButton4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton4, this);
        }
        LinearLayout linearLayout3 = this.L;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, this);
        }
        DmtTextView dmtTextView2 = this.y;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, this);
        }
        WrapLineFlowLayout wrapLineFlowLayout2 = this.H;
        if (wrapLineFlowLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(wrapLineFlowLayout2, this);
        }
        ConstraintLayout constraintLayout = this.M;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, this);
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, this);
        }
        ConstraintLayout constraintLayout2 = this.w;
        if (constraintLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout2, this);
        }
        LinearLayout linearLayout4 = this.v;
        if (linearLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, this);
        }
        LinearLayout linearLayout5 = this.z;
        if (linearLayout5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(linearLayout5, this);
        }
        LinearLayout linearLayout6 = this.D;
        if (linearLayout6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(linearLayout6, this);
        }
        DmtButton dmtButton5 = this.E;
        if (dmtButton5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(dmtButton5, this);
        }
        DmtButton dmtButton6 = this.F;
        if (dmtButton6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(dmtButton6, this);
        }
        LinearLayout linearLayout7 = this.L;
        if (linearLayout7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(linearLayout7, this);
        }
        DmtTextView dmtTextView3 = this.y;
        if (dmtTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(dmtTextView3, this);
        }
        WrapLineFlowLayout wrapLineFlowLayout3 = this.H;
        if (wrapLineFlowLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(wrapLineFlowLayout3, this);
        }
        ConstraintLayout constraintLayout3 = this.M;
        if (constraintLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(constraintLayout3, this);
        }
        ConstraintLayout constraintLayout4 = this.w;
        if (constraintLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(constraintLayout4, this);
        }
        this.M = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.drg);
        this.N = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ncl);
        this.f11719O = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x8_res_0x7f0abbd9);
        this.P = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x__res_0x7f0abbdb);
        DmtTextView dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x9_res_0x7f0abbda);
        this.Q = dmtTextView4;
        if (dmtTextView4 != null && (paint = dmtTextView4.getPaint()) != null) {
            paint.setFlags(17);
        }
        this.R = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x7_res_0x7f0abbd8);
        this.S = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.i4v);
        this.T = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4ms_res_0x7f0ac6ab);
    }

    public final int k0(double d) {
        Map<Double, Integer> map = this.r;
        Double dValueOf = Double.valueOf(d);
        Integer numValueOf = map.get(dValueOf);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(UnitUtils.dp2px(d));
            map.put(dValueOf, numValueOf);
        }
        return numValueOf.intValue();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            f0(this, view);
        } else {
            OperateMonitor.onClick(view, PoiDetailCardVideoModulePresenter.class.getName());
            f0(this, view);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCollectEvent(C20744015zf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ == 9) {
            return;
        }
        boolean z = true;
        if (event.LIZ != 1) {
            z = false;
        }
        n0(Boolean.valueOf(z));
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return i0(this, view);
        }
        OperateMonitor.onLongClick(view, PoiDetailCardVideoModulePresenter.class.getName());
        return i0(this, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1489950ola, X.AbstractC1011080cJD
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        MutableLiveData<Boolean> mutableLiveData;
        super.observeVM(fragment);
        if (fragment != 0 && (fragment instanceof QViewModelOwner)) {
            NearbyFeedCardVM nearbyFeedCardVM = (NearbyFeedCardVM) ViewModelProviders.of(fragment, ((QViewModelOwner) fragment).getFactory()).get(NearbyFeedCardVM.class);
            this.g = nearbyFeedCardVM;
            if (nearbyFeedCardVM != null && (mutableLiveData = nearbyFeedCardVM.d) != null) {
                mutableLiveData.observe(fragment, new AObjectS168S0100000_31(this, 82));
            }
            NearbyFeedCardVM nearbyFeedCardVM2 = this.g;
            if (nearbyFeedCardVM2 != null && (qLiveData = nearbyFeedCardVM2.e) != null) {
                qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 120));
            }
        }
    }

    public final void n0(Boolean bool) {
        boolean zBooleanValue;
        Boolean boolValueOf;
        float f;
        int i;
        int i2;
        int i3;
        int iK0;
        int iK02;
        TransitionDrawable transitionDrawable;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        Drawable background = null;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            SimplePoiInfoStruct simplePoiInfoStructY = Y();
            if (simplePoiInfoStructY != null && (boolValueOf = Boolean.valueOf(simplePoiInfoStructY.isCollected())) != null) {
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                zBooleanValue = false;
            }
        }
        this.f11722m = zBooleanValue;
        if (zBooleanValue) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ImageView imageView = this.I;
        if (imageView != null && (layoutParams3 = imageView.getLayoutParams()) != null) {
            i = layoutParams3.width;
        } else {
            i = 0;
        }
        ImageView imageView2 = this.I;
        if (imageView2 != null && (layoutParams2 = imageView2.getLayoutParams()) != null) {
            i2 = layoutParams2.height;
        } else {
            i2 = 0;
        }
        DmtButton dmtButton = this.E;
        if (dmtButton != null && (layoutParams = dmtButton.getLayoutParams()) != null) {
            i3 = layoutParams.height;
        } else {
            i3 = 0;
        }
        if (this.f11722m) {
            iK0 = k0(15.0d);
        } else {
            iK0 = this.V;
        }
        if (this.f11722m) {
            iK02 = k0(44.0d);
        } else {
            iK02 = this.U;
        }
        DmtTextView dmtTextView = this.f11718J;
        if (dmtTextView != null) {
            dmtTextView.setAlpha(f);
        }
        ImageView imageView3 = this.I;
        if (imageView3 != null) {
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i, i2);
            layoutParams4.setMarginStart(iK0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams4);
        }
        DmtButton dmtButton2 = this.E;
        if (dmtButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtButton2, new LinearLayout.LayoutParams(iK02, i3));
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            background = imageView4.getBackground();
        }
        if ((background instanceof TransitionDrawable) && (transitionDrawable = (TransitionDrawable) background) != null) {
            if (this.f11722m) {
                transitionDrawable.startTransition(0);
            } else {
                transitionDrawable.resetTransition();
            }
        }
        if (bool != null) {
            c0(bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:244:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04dd  */
    @Override // X.AbstractC1489950ola, X.AbstractC1011080cJD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(X.AbstractC1011380cJh r19) {
        /*
            Method dump skipped, instructions count: 1285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardVideoModulePresenter.U(X.0cJh):void");
    }

    public static void e0(PoiDetailCardVideoModulePresenter poiDetailCardVideoModulePresenter, String str) {
        poiDetailCardVideoModulePresenter.d0(str, ((Number) poiDetailCardVideoModulePresenter.h.getValue()).intValue(), null, R.drawable.__res_0x7f084dde, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean i0(com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardVideoModulePresenter r5, android.view.View r6) {
        /*
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4f
            if (r0 == 0) goto L5b
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4f
            if (r0 == 0) goto L5b
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L4f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L4f
            r2.<init>()     // Catch: java.lang.Exception -> L4f
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L4f
            r2.append(r0)     // Catch: java.lang.Exception -> L4f
            java.lang.String r0 = ",3,"
            r2.append(r0)     // Catch: java.lang.Exception -> L4f
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L4f
            r2.append(r0)     // Catch: java.lang.Exception -> L4f
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L4f
            if (r6 == 0) goto L32
            goto L34
        L32:
            r0 = 0
            goto L3c
        L34:
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L4f
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L4f
        L3c:
            r2.append(r0)     // Catch: java.lang.Exception -> L4f
            r2.append(r1)     // Catch: java.lang.Exception -> L4f
            r2.append(r3)     // Catch: java.lang.Exception -> L4f
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L4f
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L4f
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L4f
            goto L5b
        L4f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.nea.car.poi144"
            java.lang.String r2 = "com_ss_android_ugc_aweme_poi_nearby_card_PoiDetailCardVideoModulePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L5b:
            android.widget.LinearLayout r0 = r5.z
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L72
            r5.q0()
        L66:
            r0 = 1
        L67:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Lc4
            boolean r0 = r0.booleanValue()
            return r0
        L72:
            android.widget.LinearLayout r0 = r5.D
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L7e
            r5.q0()
            goto L66
        L7e:
            com.bytedance.ies.dmt.ui.widget.DmtButton r0 = r5.E
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc0
            com.bytedance.ies.dmt.ui.widget.DmtButton r0 = r5.F
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc0
            android.widget.LinearLayout r0 = r5.L
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc0
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r5.y
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lbc
            com.bytedance.ies.uikit.layout.WrapLineFlowLayout r0 = r5.H
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lbc
            androidx.constraintlayout.widget.ConstraintLayout r0 = r5.w
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lb8
            androidx.constraintlayout.widget.ConstraintLayout r0 = r5.M
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lb8
            r0 = 0
            goto L67
        Lb8:
            r5.q0()
            goto L66
        Lbc:
            r5.q0()
            goto L66
        Lc0:
            r5.q0()
            goto L66
        Lc4:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardVideoModulePresenter.i0(com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardVideoModulePresenter, android.view.View):boolean");
    }

    public static void f0(final PoiDetailCardVideoModulePresenter poiDetailCardVideoModulePresenter, View view) throws Throwable {
        ValueAnimator valueAnimator;
        poiDetailCardVideoModulePresenter.q = true;
        String simpleName = null;
        if (!Intrinsics.areEqual(view, poiDetailCardVideoModulePresenter.L) && !Intrinsics.areEqual(view, poiDetailCardVideoModulePresenter.w)) {
            if (Intrinsics.areEqual(view, poiDetailCardVideoModulePresenter.z)) {
                poiDetailCardVideoModulePresenter.o0();
                Lazy lazy = MobHelper.LIZ;
                MobHelper.LJFF(poiDetailCardVideoModulePresenter.f11721Y, "address", null);
            } else if (Intrinsics.areEqual(view, poiDetailCardVideoModulePresenter.D)) {
                poiDetailCardVideoModulePresenter.o0();
                Lazy lazy2 = MobHelper.LIZ;
                MobHelper.LJFF(poiDetailCardVideoModulePresenter.f11721Y, "project_card", null);
            } else if (Intrinsics.areEqual(view, poiDetailCardVideoModulePresenter.E)) {
                if (!NoDoubleClickUtils.LIZ(poiDetailCardVideoModulePresenter.E, 300L) && poiDetailCardVideoModulePresenter.n && ((valueAnimator = poiDetailCardVideoModulePresenter.u) == null || !valueAnimator.isRunning())) {
                    if (!AccountProxyService.userService().isLogin()) {
                        AccountProxyService.showLogin(poiDetailCardVideoModulePresenter.getContext(), "poi_card", "click_favorite_poi", null, new AccountProxyService.OnLoginCallback() { // from class: X.1HGG
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() throws Throwable {
                                this.a.p0();
                            }
                        });
                    } else {
                        poiDetailCardVideoModulePresenter.p0();
                    }
                }
                Lazy lazy3 = MobHelper.LIZ;
                MobHelper.LJFF(poiDetailCardVideoModulePresenter.f11721Y, "fav_poi", null);
            } else if (Intrinsics.areEqual(view, poiDetailCardVideoModulePresenter.F)) {
                poiDetailCardVideoModulePresenter.o0();
                Lazy lazy4 = MobHelper.LIZ;
                MobHelper.LJFF(poiDetailCardVideoModulePresenter.f11721Y, "check_position", null);
            } else if (Intrinsics.areEqual(view, poiDetailCardVideoModulePresenter.M)) {
                poiDetailCardVideoModulePresenter.o0();
                Lazy lazy5 = MobHelper.LIZ;
                MobHelper.LJFF(poiDetailCardVideoModulePresenter.f11721Y, "project_card", null);
            } else if (Intrinsics.areEqual(view, poiDetailCardVideoModulePresenter.S)) {
                poiDetailCardVideoModulePresenter.o0();
                Lazy lazy6 = MobHelper.LIZ;
                MobHelper.LJFF(poiDetailCardVideoModulePresenter.f11721Y, "card_area", null);
            } else if (Intrinsics.areEqual(view, poiDetailCardVideoModulePresenter.y)) {
                poiDetailCardVideoModulePresenter.o0();
                Lazy lazy7 = MobHelper.LIZ;
                MobHelper.LJFF(poiDetailCardVideoModulePresenter.f11721Y, MiPushMessage.KEY_TITLE, null);
            } else if (Intrinsics.areEqual(view, poiDetailCardVideoModulePresenter.H)) {
                poiDetailCardVideoModulePresenter.o0();
                Lazy lazy8 = MobHelper.LIZ;
                MobHelper.LJFF(poiDetailCardVideoModulePresenter.f11721Y, "cost_info", null);
            }
        } else {
            poiDetailCardVideoModulePresenter.o0();
            Lazy lazy9 = MobHelper.LIZ;
            MobHelper.LJFF(poiDetailCardVideoModulePresenter.f11721Y, "card_area", null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(poiDetailCardVideoModulePresenter.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.nea.car.poi144", "com_ss_android_ugc_aweme_poi_nearby_card_PoiDetailCardVideoModulePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void d0(String str, int i, Typeface typeface, int i2, boolean z) {
        WrapLineFlowLayout wrapLineFlowLayout;
        SimplePoiInfoStruct simplePoiInfoStructY;
        if (str != null && str.length() != 0 && (wrapLineFlowLayout = this.H) != null) {
            final DmtTextView dmtTextView = new DmtTextView(getContext());
            dmtTextView.setPadding(k0(4.0d), 0, k0(4.0d), 0);
            dmtTextView.setText(str);
            dmtTextView.setTextSize(11.0f);
            dmtTextView.setGravity(16);
            dmtTextView.setTextColor(i);
            dmtTextView.setShadowLayer(2.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f0615b4));
            if (typeface != null) {
                dmtTextView.setTypeface(typeface);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, new WrapLineFlowLayout.LayoutParams(-2, k0(18.0d)));
            dmtTextView.setBackgroundResource(i2);
            if (z && (simplePoiInfoStructY = Y()) != null && simplePoiInfoStructY.getFavRstImg() != null) {
                TimonTransmit.android_view_View_post(dmtTextView, new Runnable() { // from class: X.044i
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup viewGroup;
                        int height = dmtTextView.getHeight();
                        ViewParent parent = dmtTextView.getParent();
                        if ((parent instanceof WrapLineFlowLayout) && (viewGroup = (ViewGroup) parent) != null) {
                            ImageView imageView = new ImageView(dmtTextView.getContext());
                            imageView.setBackgroundResource(R.drawable.__res_0x7f084dd4);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new WrapLineFlowLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(height * 2.3333333333333335d), height));
                            viewGroup.addView(imageView);
                        }
                    }
                });
            }
            wrapLineFlowLayout.addView(dmtTextView);
        }
    }
}
