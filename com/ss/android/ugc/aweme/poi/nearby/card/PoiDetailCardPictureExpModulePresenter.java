package com.ss.android.ugc.aweme.poi.nearby.card;

import X.AbstractC1011380cJh;
import X.C03AM;
import X.C0W7D;
import X.C0WOS;
import X.C0XNL;
import X.C1383480lzr;
import X.C1489220okP;
import X.C1913910znO;
import X.C1HG6;
import X.C1HG7;
import X.C1HG9;
import X.C1HGA;
import X.C20744015zf;
import X.C2401111IsM;
import X.C817760Vvn;
import X.C823780WDd;
import X.C869560Xx9;
import X.InterfaceC1914010znY;
import X.InterfaceC1914730zoi;
import X.InterfaceC20545415Kv;
import X.InterfaceC823770WDc;
import X.RunnableC1572840qvH;
import Y.ACListenerS33S0200000_20;
import Y.AObjectS168S0100000_31;
import Y.AObserverS235S0100000_1;
import Y.AUListenerS232S0100000_50;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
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
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyNameValuePair;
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
import com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardPictureExpModulePresenter;
import com.ss.android.ugc.aweme.poi.nearby.ui.PoiDetailCardPicturesListView;
import com.ss.android.ugc.aweme.poi.nearby.ui.PoiDetailCardThreePicturesView;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.poi.widget.PoiGradientColorView;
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
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class PoiDetailCardPictureExpModulePresenter extends PoiDetailCardWithLynxModulePresenter implements View.OnClickListener, View.OnLongClickListener {
    public static final SparseArray<String[]> g2;
    public ValueAnimator A;
    public AnimationSet B;
    public LinearLayout C;
    public int C1;
    public PoiGradientColorView D;
    public View E;
    public PoiDetailCardThreePicturesView F;
    public View G;
    public PoiDetailCardPicturesListView H;
    public ImageView H0;
    public int H1;
    public LinearLayout I;

    /* renamed from: J, reason: collision with root package name */
    public LinearLayout f11712J;
    public DmtTextView K;
    public LinearLayout L;
    public LinearLayout L0;
    public final Lazy L1;
    public DmtTextView M;
    public View N;

    /* renamed from: O, reason: collision with root package name */
    public DmtTextView f11713O;
    public LinearLayout P;
    public View P0;
    public final InterfaceC20545415Kv P1;
    public FrameLayout Q;
    public DmtButton R;
    public DmtButton S;
    public BubblePopupWindow T;
    public final C1HG6 T1;
    public Space U;
    public Space V;
    public ConstraintLayout V0;
    public final C1HG7 V1;
    public WrapLineFlowLayout W;

    /* renamed from: X, reason: collision with root package name */
    public ImageView f11714X;

    /* renamed from: Y, reason: collision with root package name */
    public DmtTextView f11715Y;
    public View Z;
    public SmartImageView b1;
    public final C1HGA b2;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(251));
    public DmtTextView g1;
    public NearbyFeedCardVM h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11716m;
    public NearbyLifeCardStruct n;
    public int o;
    public Integer p;
    public DmtTextView p1;
    public Integer q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11717t;
    public long u;
    public DmtTextView u1;
    public boolean v;
    public DmtTextView v1;
    public final Map<Double, Integer> w;
    public int x;
    public int x1;
    public final int y;
    public int y1;
    public AnimationSet z;

    @Override // com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardWithLynxModulePresenter
    public final void e0() {
    }

    public final Context getContext() {
        return getQContext().context();
    }

    public final int n0() {
        return ((Number) this.i.getValue()).intValue();
    }

    @Override // X.AbstractC1489950ola
    public final void b0() {
        ThreadUtils.runOnUiThread(new RunnableC1572840qvH(this, false));
        ThreadUtils.LIZ(this.T1);
        ThreadUtils.LIZ(this.V1);
        ThreadUtils.runOnUiThread(this.b2);
    }

    static {
        SparseArray<String[]> sparseArray = new SparseArray<>();
        sparseArray.put(1, new String[]{"#FFD5A5", "#FFF3D5"});
        sparseArray.put(2, new String[]{"#91E6C2", "#E5FFDC"});
        sparseArray.put(3, new String[]{"#AED8FF", "#CEFDFF"});
        sparseArray.put(4, new String[]{"#D5CFFF", "#FEE9FF"});
        g2 = sparseArray;
    }

    public final void o0() {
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
        this.n = null;
        this.o = -1;
        this.r = false;
        this.s = true;
        this.f11717t = false;
        this.u = 0L;
        this.v = false;
        AnimationSet animationSet = this.z;
        if (animationSet != null) {
            animationSet.cancel();
        }
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PoiGradientColorView poiGradientColorView = this.D;
        if (poiGradientColorView != null) {
            poiGradientColorView.LJI(0, 0, -1);
        }
        this.x = -1;
    }

    @Override // X.AbstractC1489950ola
    public final void a0() {
        ArrayList arrayList;
        ThreadUtils.runOnUiThread(new RunnableC1572840qvH(this, true));
        ThreadUtils.LIZ(this.b2);
        ThreadUtils.LIZ(this.V1);
        ThreadUtils.runOnUiThread(this.T1);
        Lazy lazy = MobHelper.LIZ;
        MobHelper.LJIIJ(this.n);
        int i = -1;
        if (this.x != -1) {
            arrayList = new ArrayList();
            arrayList.add(new NearbyNameValuePair("gecko_channel", "feed_card_container_effect_v2"));
            arrayList.add(new NearbyNameValuePair("gecko_exist", String.valueOf(this.x)));
        } else {
            arrayList = null;
        }
        NearbyLifeCardStruct nearbyLifeCardStruct = this.n;
        AbstractC1011380cJh abstractC1011380cJh = this.d;
        if (abstractC1011380cJh != null) {
            i = abstractC1011380cJh.c;
        }
        MobHelper.LJI(nearbyLifeCardStruct, i, arrayList);
    }

    public final void r0() throws Throwable {
        String poiId;
        this.s = false;
        int i = !this.r ? 1 : 0;
        PoiFeedDetailCollectApi poiFeedDetailCollectApi = (PoiFeedDetailCollectApi) this.g.getValue();
        SimplePoiInfoStruct simplePoiInfoStructY = Y();
        if (simplePoiInfoStructY == null || (poiId = simplePoiInfoStructY.getPoiId()) == null) {
            poiId = "";
        }
        poiFeedDetailCollectApi.collectPoi(poiId, i, "awemeId", "source", "fToken", "fSceneName", null, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<PoiCollectResponse>() { // from class: X.1HFp
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.s = true;
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(PoiCollectResponse t2) {
                Drawable background;
                TransitionDrawable transitionDrawable;
                Intrinsics.checkNotNullParameter(t2, "t");
                final PoiDetailCardPictureExpModulePresenter poiDetailCardPictureExpModulePresenter = this.a;
                boolean z = poiDetailCardPictureExpModulePresenter.r;
                boolean z2 = !z;
                if (z != z2) {
                    poiDetailCardPictureExpModulePresenter.r = z2;
                    poiDetailCardPictureExpModulePresenter.c0(z2);
                    ImageView imageView = poiDetailCardPictureExpModulePresenter.f11714X;
                    String poiId2 = null;
                    if (imageView != null) {
                        background = imageView.getBackground();
                    } else {
                        background = null;
                    }
                    if ((background instanceof TransitionDrawable) && (transitionDrawable = (TransitionDrawable) background) != null) {
                        if (poiDetailCardPictureExpModulePresenter.r) {
                            transitionDrawable.startTransition(300);
                            TimonTransmit.android_view_View_postDelayed(poiDetailCardPictureExpModulePresenter.getView(), new Runnable() { // from class: X.0olf
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    float fM0 = (poiDetailCardPictureExpModulePresenter.m0(14.0d) / 2) + poiDetailCardPictureExpModulePresenter.m0(15.0d);
                                    PoiDetailCardPictureExpModulePresenter poiDetailCardPictureExpModulePresenter2 = poiDetailCardPictureExpModulePresenter;
                                    BubblePopupWindow bubblePopupWindow = poiDetailCardPictureExpModulePresenter2.T;
                                    if (bubblePopupWindow != null) {
                                        bubblePopupWindow.LJIILL(fM0, 80, poiDetailCardPictureExpModulePresenter2.Z, false);
                                    }
                                    Lazy lazy = MobHelper.LIZ;
                                    MobHelper.LJIIJJI(poiDetailCardPictureExpModulePresenter.n);
                                }
                            }, 100L);
                        } else {
                            transitionDrawable.reverseTransition(300);
                            BubblePopupWindow bubblePopupWindow = poiDetailCardPictureExpModulePresenter.T;
                            if (bubblePopupWindow != null && bubblePopupWindow.isShowing()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
                            }
                            DmtToast.makeNeutralToast(poiDetailCardPictureExpModulePresenter.getContext(), C817760Vvn.LJFF(R.string.__res_0x7f116893)).show();
                        }
                    }
                    ValueAnimator valueAnimator = poiDetailCardPictureExpModulePresenter.A;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                    boolean z3 = poiDetailCardPictureExpModulePresenter.r;
                    SimplePoiInfoStruct simplePoiInfoStructY2 = poiDetailCardPictureExpModulePresenter.Y();
                    if (simplePoiInfoStructY2 != null) {
                        poiId2 = simplePoiInfoStructY2.getPoiId();
                    }
                    EventBusWrapper.post(new C20744015zf(z3 ? 1 : 0, poiId2, 9));
                    if (poiDetailCardPictureExpModulePresenter.r) {
                        Lazy lazy = MobHelper.LIZ;
                        MobHelper.LJIIIZ(poiDetailCardPictureExpModulePresenter.n);
                    } else {
                        Lazy lazy2 = MobHelper.LIZ;
                        MobHelper.LJ(poiDetailCardPictureExpModulePresenter.n);
                    }
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v42, types: [X.1HG6] */
    /* JADX WARN: Type inference failed for: r0v43, types: [X.1HG7] */
    /* JADX WARN: Type inference failed for: r0v44, types: [X.1HGA] */
    public PoiDetailCardPictureExpModulePresenter() {
        C0W7D.LIZ("#161823");
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(213));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(252));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(212));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(211));
        this.f11716m = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(210));
        this.o = -1;
        this.s = true;
        this.w = new LinkedHashMap();
        this.x = -1;
        m0(800.0d);
        this.y = m0(2.0d);
        this.x1 = m0(88.0d);
        this.y1 = m0(21.0d);
        this.C1 = this.x1 - m0(44.0d);
        this.H1 = this.y1 - m0(15.0d);
        this.L1 = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 416));
        this.P1 = C2401111IsM.LIZIZ.LLLL("feed_card_container_effect_v2");
        this.T1 = new Runnable() { // from class: X.1HG6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LinearLayout linearLayout;
                PoiDetailCardPictureExpModulePresenter poiDetailCardPictureExpModulePresenter = this.a;
                AnimationSet animationSet = poiDetailCardPictureExpModulePresenter.z;
                if (animationSet != null && (linearLayout = poiDetailCardPictureExpModulePresenter.f11712J) != null) {
                    linearLayout.startAnimation(animationSet);
                }
            }
        };
        this.V1 = new Runnable() { // from class: X.1HG7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PoiDetailCardPictureExpModulePresenter poiDetailCardPictureExpModulePresenter = this.a;
                AnimationSet animationSet = poiDetailCardPictureExpModulePresenter.B;
                if (animationSet != null) {
                    View view = poiDetailCardPictureExpModulePresenter.Z;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    View view2 = poiDetailCardPictureExpModulePresenter.Z;
                    if (view2 != null) {
                        view2.startAnimation(animationSet);
                    }
                }
            }
        };
        this.b2 = new Runnable() { // from class: X.1HGA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LinearLayout linearLayout = this.a.f11712J;
                if (linearLayout != null) {
                    linearLayout.clearAnimation();
                }
                View view = this.a.Z;
                if (view != null) {
                    view.clearAnimation();
                }
            }
        };
    }

    public final void q0() {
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
                                c1913910znO.LJ = new InterfaceC1914010znY() { // from class: X.1HFu
                                    @Override // X.InterfaceC1914010znY
                                    public final void onShowHeightChange(float f, float f2) {
                                        QLiveData<Boolean> qLiveData;
                                        QLiveData<Boolean> qLiveData2;
                                        if (f > 0.0f) {
                                            EventBusWrapper.post(new C2209551BTa(false, "PoiDetailCardPictureExpModulePresenter", 0));
                                            NearbyFeedCardVM nearbyFeedCardVM = this.LIZ.h;
                                            if (nearbyFeedCardVM != null && (qLiveData2 = nearbyFeedCardVM.g) != null) {
                                                qLiveData2.setValue(Boolean.FALSE);
                                                return;
                                            }
                                            return;
                                        }
                                        EventBusWrapper.post(new C2209551BTa(true, "PoiDetailCardPictureExpModulePresenter", 0));
                                        NearbyFeedCardVM nearbyFeedCardVM2 = this.LIZ.h;
                                        if (nearbyFeedCardVM2 == null || (qLiveData = nearbyFeedCardVM2.g) == null) {
                                            return;
                                        }
                                        qLiveData.setValue(Boolean.TRUE);
                                    }
                                };
                                c1913910znO.LJFF = new InterfaceC1914730zoi() { // from class: X.1HG5
                                    @Override // X.InterfaceC1914730zoi
                                    public final void LIZLLL() {
                                    }

                                    @Override // X.InterfaceC1914730zoi
                                    public final void LIZIZ() {
                                        EventBusWrapper.post(new C1675990tbe(0));
                                    }

                                    @Override // X.InterfaceC1914730zoi
                                    public final void LIZJ() {
                                        EventBusWrapper.post(new C1675990tbe(1));
                                    }

                                    @Override // X.InterfaceC1914730zoi
                                    public final boolean LIZ() {
                                        QLiveData<Boolean> qLiveData;
                                        Boolean value;
                                        NearbyFeedCardVM nearbyFeedCardVM = this.LIZ.h;
                                        if (nearbyFeedCardVM != null && (qLiveData = nearbyFeedCardVM.f) != null && (value = qLiveData.getValue()) != null) {
                                            return value.booleanValue();
                                        }
                                        return false;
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

    public final void s0() {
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
        C823780WDd c823780WDd = new C823780WDd(R.drawable.__res_0x7f084dd8, strLJFF, 0, new InterfaceC823770WDc() { // from class: X.1HG0
            @Override // X.InterfaceC823770WDc
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Lazy lazy = MobHelper.LIZ;
                MobHelper.LJIIIIZZ(this.LIZ.n, "location");
                this.LIZ.o0();
            }
        });
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f116a24);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        C823780WDd c823780WDd2 = new C823780WDd(R.drawable.__res_0x7f084dd7, strLJFF2, 0, new InterfaceC823770WDc() { // from class: X.1HG3
            @Override // X.InterfaceC823770WDc
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Lazy lazy = MobHelper.LIZ;
                MobHelper.LJIIIIZZ(this.LIZ.n, "card_type");
                this.LIZ.o0();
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

    @Override // com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardWithLynxModulePresenter, X.AbstractC1489950ola, X.AbstractC1011080cJD
    public final void T() {
        int i;
        DmtButton dmtButton;
        DmtButton dmtButton2;
        ImageView imageView;
        DmtTextView dmtTextView;
        Activity activity;
        BubblePopupWindow bubblePopupWindow;
        Drawable drawableMutate;
        float f;
        TextPaint paint;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        this.C = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.k36);
        this.D = (PoiGradientColorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.nci);
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4p0_res_0x7f0ac72b);
        this.F = (PoiDetailCardThreePicturesView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._03v_res_0x7f0ab02b);
        this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2yf_res_0x7f0abbe4);
        this.H = (PoiDetailCardPicturesListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.tq3);
        this.I = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pol);
        this.f11712J = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pon);
        this.L0 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pop);
        this.H0 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.nco);
        this.K = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2ya_res_0x7f0abbdf);
        this.L = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.poq);
        this.M = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x__res_0x7f0abbde);
        this.N = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4p1_res_0x7f0ac72c);
        this.f11713O = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x__res_0x7f0abbdc);
        View view = getView();
        if (!C1489220okP.LIZ() && !C1HG9.LIZIZ()) {
            i = R.id.pot;
        } else {
            i = R.id.pou;
        }
        WrapLineFlowLayout wrapLineFlowLayout = (WrapLineFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        this.W = wrapLineFlowLayout;
        if (wrapLineFlowLayout != null) {
            wrapLineFlowLayout.setVisibility(0);
        }
        this.P = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pos);
        this.Q = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.i4u);
        this.U = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yq3);
        this.V = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yq2);
        this.P0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2ye_res_0x7f0abbe3);
        LinearLayout.LayoutParams layoutParams3 = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2894, (ViewGroup) null);
        this.Z = viewInflate;
        if (viewInflate != null) {
            dmtButton = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cl4);
        } else {
            dmtButton = null;
        }
        this.R = dmtButton;
        View view2 = this.Z;
        if (view2 != null) {
            dmtButton2 = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cl5);
        } else {
            dmtButton2 = null;
        }
        this.S = dmtButton2;
        View view3 = this.Z;
        if (view3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ncq);
        } else {
            imageView = null;
        }
        this.f11714X = imageView;
        View view4 = this.Z;
        if (view4 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._2x__res_0x7f0abbdd);
        } else {
            dmtTextView = null;
        }
        this.f11715Y = dmtTextView;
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS33S0200000_20(bubblePopupWindow, this, 73));
            }
        } else {
            bubblePopupWindow = null;
        }
        this.T = bubblePopupWindow;
        AnimationSet animationSet = new AnimationSet(true);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, m0(30.0d), 0.0f);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1HFw
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                View view5 = this.a.Z;
                if (view5 != null) {
                    view5.setVisibility(4);
                }
                ThreadUtils.LIZJ(100L, this.a.V1);
            }
        });
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(new AlphaAnimation(0.0f, 1.0f));
        animationSet.setInterpolator(new C1383480lzr());
        animationSet.setDuration(300L);
        this.z = animationSet;
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.addAnimation(new TranslateAnimation(0.0f, 0.0f, m0(30.0d), 0.0f));
        animationSet2.addAnimation(new AlphaAnimation(0.0f, 1.0f));
        animationSet2.setInterpolator(new C1383480lzr());
        animationSet2.setDuration(300L);
        this.B = animationSet2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (valueAnimatorOfFloat != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1HGD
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
                    this.a.s = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.s = true;
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS232S0100000_50(this, 22));
        } else {
            valueAnimatorOfFloat = null;
        }
        this.A = valueAnimatorOfFloat;
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f16);
        if (drawable == null) {
            drawable = null;
        }
        Drawable drawable2 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f0f);
        if (drawable2 != null) {
            DrawableCompat.wrap(drawable2);
            drawableMutate = drawable2.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.Secondary));
        } else {
            drawableMutate = null;
        }
        ImageView imageView2 = this.f11714X;
        if (imageView2 != null) {
            TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawable, drawableMutate});
            transitionDrawable.setCrossFadeEnabled(true);
            imageView2.setBackground(transitionDrawable);
        }
        PoiDetailCardPicturesListView poiDetailCardPicturesListView = this.H;
        if (poiDetailCardPicturesListView != null) {
            poiDetailCardPicturesListView.setOutlineProvider(new C869560Xx9(m0(14.0d)));
        }
        PoiDetailCardPicturesListView poiDetailCardPicturesListView2 = this.H;
        if (poiDetailCardPicturesListView2 != null) {
            poiDetailCardPicturesListView2.setClipToOutline(true);
        }
        if (C03AM.LIZ() == 4) {
            f = 0.47f;
        } else {
            f = 0.42f;
        }
        Space space = this.U;
        if (space != null) {
            ViewGroup.LayoutParams layoutParams4 = space.getLayoutParams();
            if (layoutParams4 != null && (layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams4) != null) {
                layoutParams2.weight = f;
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space, layoutParams2);
        }
        Space space2 = this.V;
        if (space2 != null) {
            ViewGroup.LayoutParams layoutParams5 = space2.getLayoutParams();
            if (layoutParams5 != null && (layoutParams5 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams5) != null) {
                layoutParams.weight = 1 - f;
                layoutParams3 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space2, layoutParams3);
        }
        View view5 = this.E;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, this);
        }
        PoiDetailCardPicturesListView poiDetailCardPicturesListView3 = this.H;
        if (poiDetailCardPicturesListView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiDetailCardPicturesListView3, this);
        }
        PoiDetailCardThreePicturesView poiDetailCardThreePicturesView = this.F;
        if (poiDetailCardThreePicturesView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiDetailCardThreePicturesView, this);
        }
        View view6 = this.G;
        if (view6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, this);
        }
        LinearLayout linearLayout = this.L;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, this);
        }
        LinearLayout linearLayout2 = this.P;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, this);
        }
        DmtButton dmtButton3 = this.R;
        if (dmtButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton3, this);
        }
        DmtButton dmtButton4 = this.S;
        if (dmtButton4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton4, this);
        }
        LinearLayout linearLayout3 = this.L0;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, this);
        }
        DmtTextView dmtTextView2 = this.K;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, this);
        }
        WrapLineFlowLayout wrapLineFlowLayout2 = this.W;
        if (wrapLineFlowLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(wrapLineFlowLayout2, this);
        }
        PoiGradientColorView poiGradientColorView = this.D;
        if (poiGradientColorView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(poiGradientColorView, this);
        }
        View view7 = this.E;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view7, this);
        }
        PoiDetailCardPicturesListView poiDetailCardPicturesListView4 = this.H;
        if (poiDetailCardPicturesListView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(poiDetailCardPicturesListView4, this);
        }
        PoiDetailCardThreePicturesView poiDetailCardThreePicturesView2 = this.F;
        if (poiDetailCardThreePicturesView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(poiDetailCardThreePicturesView2, this);
        }
        LinearLayout linearLayout4 = this.L;
        if (linearLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(linearLayout4, this);
        }
        LinearLayout linearLayout5 = this.P;
        if (linearLayout5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(linearLayout5, this);
        }
        DmtButton dmtButton5 = this.R;
        if (dmtButton5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(dmtButton5, this);
        }
        DmtButton dmtButton6 = this.S;
        if (dmtButton6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(dmtButton6, this);
        }
        LinearLayout linearLayout6 = this.L0;
        if (linearLayout6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(linearLayout6, this);
        }
        ConstraintLayout constraintLayout = this.V0;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(constraintLayout, this);
        }
        ConstraintLayout constraintLayout2 = this.V0;
        if (constraintLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout2, this);
        }
        this.V0 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.drg);
        this.b1 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ncl);
        this.g1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x8_res_0x7f0abbd9);
        this.p1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x__res_0x7f0abbdb);
        DmtTextView dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x9_res_0x7f0abbda);
        this.u1 = dmtTextView3;
        if (dmtTextView3 != null && (paint = dmtTextView3.getPaint()) != null) {
            paint.setFlags(17);
        }
        this.v1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2x7_res_0x7f0abbd8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.nct);
    }

    public final int m0(double d) {
        Map<Double, Integer> map = this.w;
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
            i0(this, view);
        } else {
            OperateMonitor.onClick(view, PoiDetailCardPictureExpModulePresenter.class.getName());
            i0(this, view);
        }
    }

    @Subscribe
    public final void onCollectEvent(C20744015zf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ == 9) {
            return;
        }
        boolean z = true;
        if (event.LIZ != 1) {
            z = false;
        }
        p0(Boolean.valueOf(z));
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return k0(this, view);
        }
        OperateMonitor.onLongClick(view, PoiDetailCardPictureExpModulePresenter.class.getName());
        return k0(this, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardWithLynxModulePresenter, X.AbstractC1489950ola, X.AbstractC1011080cJD
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        MutableLiveData<Boolean> mutableLiveData;
        super.observeVM(fragment);
        if (fragment != 0 && (fragment instanceof QViewModelOwner)) {
            NearbyFeedCardVM nearbyFeedCardVM = (NearbyFeedCardVM) ViewModelProviders.of(fragment, ((QViewModelOwner) fragment).getFactory()).get(NearbyFeedCardVM.class);
            this.h = nearbyFeedCardVM;
            if (nearbyFeedCardVM != null && (mutableLiveData = nearbyFeedCardVM.d) != null) {
                mutableLiveData.observe(fragment, new AObjectS168S0100000_31(this, 81));
            }
            NearbyFeedCardVM nearbyFeedCardVM2 = this.h;
            if (nearbyFeedCardVM2 != null && (qLiveData = nearbyFeedCardVM2.e) != null) {
                qLiveData.observe(fragment, new AObserverS235S0100000_1(this, 33));
            }
        }
    }

    public final void p0(Boolean bool) {
        boolean zBooleanValue;
        Boolean boolValueOf;
        float f;
        int i;
        int i2;
        int i3;
        int iM0;
        int iM02;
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
        this.r = zBooleanValue;
        if (zBooleanValue) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ImageView imageView = this.f11714X;
        if (imageView != null && (layoutParams3 = imageView.getLayoutParams()) != null) {
            i = layoutParams3.width;
        } else {
            i = 0;
        }
        ImageView imageView2 = this.f11714X;
        if (imageView2 != null && (layoutParams2 = imageView2.getLayoutParams()) != null) {
            i2 = layoutParams2.height;
        } else {
            i2 = 0;
        }
        DmtButton dmtButton = this.R;
        if (dmtButton != null && (layoutParams = dmtButton.getLayoutParams()) != null) {
            i3 = layoutParams.height;
        } else {
            i3 = 0;
        }
        if (this.r) {
            iM0 = m0(15.0d);
        } else {
            iM0 = this.y1;
        }
        if (this.r) {
            iM02 = m0(44.0d);
        } else {
            iM02 = this.x1;
        }
        DmtTextView dmtTextView = this.f11715Y;
        if (dmtTextView != null) {
            dmtTextView.setAlpha(f);
        }
        ImageView imageView3 = this.f11714X;
        if (imageView3 != null) {
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i, i2);
            layoutParams4.setMarginStart(iM0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams4);
        }
        DmtButton dmtButton2 = this.R;
        if (dmtButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtButton2, new LinearLayout.LayoutParams(iM02, i3));
        }
        ImageView imageView4 = this.f11714X;
        if (imageView4 != null) {
            background = imageView4.getBackground();
        }
        if ((background instanceof TransitionDrawable) && (transitionDrawable = (TransitionDrawable) background) != null) {
            if (this.r) {
                transitionDrawable.startTransition(0);
            } else {
                transitionDrawable.resetTransition();
            }
        }
        if (bool != null) {
            c0(bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:417:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x07ed  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01cb A[PHI: r13
      0x01cb: PHI (r13v14 java.lang.String[]) = (r13v13 java.lang.String[]), (r13v16 java.lang.String[]) binds: [B:96:0x01bc, B:98:0x01c9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC1489950ola, X.AbstractC1011080cJD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(X.AbstractC1011380cJh r19) {
        /*
            Method dump skipped, instructions count: 2359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardPictureExpModulePresenter.U(X.0cJh):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean k0(com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardPictureExpModulePresenter r5, android.view.View r6) {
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
            java.lang.String r3 = "c.s.a.u.aw.p.nea.car.poi30"
            java.lang.String r2 = "com_ss_android_ugc_aweme_poi_nearby_card_PoiDetailCardPictureExpModulePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L5b:
            com.ss.android.ugc.aweme.poi.widget.PoiGradientColorView r0 = r5.D
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc8
            android.view.View r0 = r5.E
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc8
            android.widget.LinearLayout r0 = r5.L
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L82
            r5.s0()
        L76:
            r0 = 1
        L77:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Lcc
            boolean r0 = r0.booleanValue()
            return r0
        L82:
            android.widget.LinearLayout r0 = r5.P
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L8e
            r5.s0()
            goto L76
        L8e:
            com.bytedance.ies.dmt.ui.widget.DmtButton r0 = r5.R
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc4
            com.bytedance.ies.dmt.ui.widget.DmtButton r0 = r5.S
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc4
            android.widget.LinearLayout r0 = r5.L0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc4
            androidx.constraintlayout.widget.ConstraintLayout r0 = r5.V0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc0
            com.ss.android.ugc.aweme.poi.nearby.ui.PoiDetailCardPicturesListView r0 = r5.H
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc0
            com.ss.android.ugc.aweme.poi.nearby.ui.PoiDetailCardThreePicturesView r0 = r5.F
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Lc0
            r0 = 0
            goto L77
        Lc0:
            r5.s0()
            goto L76
        Lc4:
            r5.s0()
            goto L76
        Lc8:
            r5.s0()
            goto L76
        Lcc:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardPictureExpModulePresenter.k0(com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardPictureExpModulePresenter, android.view.View):boolean");
    }

    public static void i0(final PoiDetailCardPictureExpModulePresenter poiDetailCardPictureExpModulePresenter, View view) throws Throwable {
        ValueAnimator valueAnimator;
        poiDetailCardPictureExpModulePresenter.v = true;
        String simpleName = null;
        if (!Intrinsics.areEqual(view, poiDetailCardPictureExpModulePresenter.L0) && !Intrinsics.areEqual(view, poiDetailCardPictureExpModulePresenter.D) && !Intrinsics.areEqual(view, poiDetailCardPictureExpModulePresenter.E)) {
            if (Intrinsics.areEqual(view, poiDetailCardPictureExpModulePresenter.L)) {
                poiDetailCardPictureExpModulePresenter.q0();
                Lazy lazy = MobHelper.LIZ;
                MobHelper.LJFF(poiDetailCardPictureExpModulePresenter.n, "address", null);
            } else if (Intrinsics.areEqual(view, poiDetailCardPictureExpModulePresenter.P)) {
                poiDetailCardPictureExpModulePresenter.q0();
                Lazy lazy2 = MobHelper.LIZ;
                MobHelper.LJFF(poiDetailCardPictureExpModulePresenter.n, "project_card", null);
            } else if (Intrinsics.areEqual(view, poiDetailCardPictureExpModulePresenter.R)) {
                if (!NoDoubleClickUtils.LIZ(poiDetailCardPictureExpModulePresenter.R, 300L) && poiDetailCardPictureExpModulePresenter.s && ((valueAnimator = poiDetailCardPictureExpModulePresenter.A) == null || !valueAnimator.isRunning())) {
                    if (!AccountProxyService.userService().isLogin()) {
                        AccountProxyService.showLogin(poiDetailCardPictureExpModulePresenter.getContext(), "poi_card", "click_favorite_poi", null, new AccountProxyService.OnLoginCallback() { // from class: X.1HGF
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() throws Throwable {
                                this.a.r0();
                            }
                        });
                    } else {
                        poiDetailCardPictureExpModulePresenter.r0();
                    }
                }
                Lazy lazy3 = MobHelper.LIZ;
                MobHelper.LJFF(poiDetailCardPictureExpModulePresenter.n, "fav_poi", null);
            } else if (Intrinsics.areEqual(view, poiDetailCardPictureExpModulePresenter.S)) {
                poiDetailCardPictureExpModulePresenter.q0();
                Lazy lazy4 = MobHelper.LIZ;
                MobHelper.LJFF(poiDetailCardPictureExpModulePresenter.n, "check_position", null);
            } else if (Intrinsics.areEqual(view, poiDetailCardPictureExpModulePresenter.V0)) {
                poiDetailCardPictureExpModulePresenter.q0();
                Lazy lazy5 = MobHelper.LIZ;
                MobHelper.LJFF(poiDetailCardPictureExpModulePresenter.n, "project_card", null);
            } else if (!Intrinsics.areEqual(view, poiDetailCardPictureExpModulePresenter.H) && !Intrinsics.areEqual(view, poiDetailCardPictureExpModulePresenter.F)) {
                if (Intrinsics.areEqual(view, poiDetailCardPictureExpModulePresenter.K)) {
                    poiDetailCardPictureExpModulePresenter.q0();
                    Lazy lazy6 = MobHelper.LIZ;
                    MobHelper.LJFF(poiDetailCardPictureExpModulePresenter.n, MiPushMessage.KEY_TITLE, null);
                } else if (Intrinsics.areEqual(view, poiDetailCardPictureExpModulePresenter.W)) {
                    poiDetailCardPictureExpModulePresenter.q0();
                    Lazy lazy7 = MobHelper.LIZ;
                    MobHelper.LJFF(poiDetailCardPictureExpModulePresenter.n, "cost_info", null);
                } else if (Intrinsics.areEqual(view, poiDetailCardPictureExpModulePresenter.G)) {
                    poiDetailCardPictureExpModulePresenter.q0();
                    Lazy lazy8 = MobHelper.LIZ;
                    MobHelper.LJFF(poiDetailCardPictureExpModulePresenter.n, "img_count_label", null);
                }
            } else {
                poiDetailCardPictureExpModulePresenter.q0();
                Lazy lazy9 = MobHelper.LIZ;
                MobHelper.LJFF(poiDetailCardPictureExpModulePresenter.n, "pic_area", null);
            }
        } else {
            poiDetailCardPictureExpModulePresenter.q0();
            Lazy lazy10 = MobHelper.LIZ;
            MobHelper.LJFF(poiDetailCardPictureExpModulePresenter.n, "card_area", null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(poiDetailCardPictureExpModulePresenter.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.nea.car.poi30", "com_ss_android_ugc_aweme_poi_nearby_card_PoiDetailCardPictureExpModulePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void f0(PoiDetailCardPictureExpModulePresenter poiDetailCardPictureExpModulePresenter, String str, int i, int i2, boolean z, int i3) {
        WrapLineFlowLayout wrapLineFlowLayout;
        SimplePoiInfoStruct simplePoiInfoStructY;
        if ((i3 & 2) != 0) {
            i = poiDetailCardPictureExpModulePresenter.n0();
        }
        if ((i3 & 8) != 0) {
            i2 = ((Number) poiDetailCardPictureExpModulePresenter.j.getValue()).intValue();
        }
        if ((i3 & 16) != 0) {
            z = false;
        }
        poiDetailCardPictureExpModulePresenter.getClass();
        if (str != null && str.length() != 0 && (wrapLineFlowLayout = poiDetailCardPictureExpModulePresenter.W) != null) {
            final DmtTextView dmtTextView = new DmtTextView(poiDetailCardPictureExpModulePresenter.getContext());
            dmtTextView.setPadding(poiDetailCardPictureExpModulePresenter.m0(4.0d), 0, poiDetailCardPictureExpModulePresenter.m0(4.0d), 0);
            dmtTextView.setText(str);
            dmtTextView.setTextSize(11.0f);
            dmtTextView.setGravity(16);
            dmtTextView.setTextColor(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, new WrapLineFlowLayout.LayoutParams(-2, poiDetailCardPictureExpModulePresenter.m0(18.0d)));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(poiDetailCardPictureExpModulePresenter.m0(4.0d));
            gradientDrawable.setColor(i2);
            dmtTextView.setBackgroundDrawable(gradientDrawable);
            if (z && (simplePoiInfoStructY = poiDetailCardPictureExpModulePresenter.Y()) != null && simplePoiInfoStructY.getFavRstImg() != null) {
                TimonTransmit.android_view_View_post(dmtTextView, new Runnable() { // from class: X.044j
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
