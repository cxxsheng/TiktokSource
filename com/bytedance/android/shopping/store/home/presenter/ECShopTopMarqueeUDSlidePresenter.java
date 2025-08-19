package com.bytedance.android.shopping.store.home.presenter;

import X.C0XNL;
import X.C337620D5h;
import X.C357840Dtj;
import X.C363000E4x;
import X.C598120NRf;
import X.C599770NXo;
import X.C599790NXq;
import X.C599810NXs;
import X.C599820NXt;
import X.C602370NdA;
import X.C602380NdB;
import X.C602410NdE;
import Y.AConsumerS101S0100000_14;
import Y.AObjectS152S0100000_14;
import Y.AUListenerS199S0100000_14;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.rxjava.ECObservable;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.presenter.ECShopTopMarqueeUDSlidePresenter;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS139S1100000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECShopTopMarqueeUDSlidePresenter extends ECShopBasePresenter implements View.OnClickListener, ByteXGenericLifecycleObserver {
    public Disposable A;
    public int B;
    public boolean C;
    public final C602370NdA D;
    public final C602380NdB E;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public final List<SimpleDraweeView> f7235t;
    public TextView u;
    public TextView v;
    public ImageView w;
    public C599810NXs x;
    public C599820NXt y;
    public Disposable z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        Z0();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        R0();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        i0().getLifecycle().removeObserver(this);
    }

    public final void Z0() {
        ExtensionsKt.visible(getView());
        View view = this.r;
        if (view != null) {
            ExtensionsKt.gone(view);
        }
        Disposable disposable = this.z;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.A;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final void R0() {
        float fLIZLLL;
        if (d0().Cl1() && Intrinsics.areEqual(d0().g1, Boolean.FALSE)) {
            fLIZLLL = C337620D5h.LIZLLL(0.0f, d0().C1.getValue());
        } else {
            fLIZLLL = C337620D5h.LIZLLL(0.0f, d0().y1.getValue());
        }
        C598120NRf c598120NRf = d0().W;
        if (c598120NRf != null && c598120NRf.LIZLLL == TabEnum.PRODUCT_TAB.getType() && fLIZLLL > 0.95f && !this.C && ((this.x != null || this.y != null) && Intrinsics.areEqual(d0().K4.getValue(), Boolean.TRUE))) {
            ExtensionsKt.visible(getView());
            Disposable disposableSubscribe = SchedulerUtilKt.io2main(C602410NdE.LIZ(ECUserService.INSTANCE.getCurrentUserId(), d0().f.getSecShopId(), DateFormat.format("yyyy-MM-dd", System.currentTimeMillis()).toString())).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 301), 52), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(159), 52));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            DisposableScopeKt.addTo(disposableSubscribe, d0());
            return;
        }
        Z0();
    }

    public final void M0() {
        boolean z;
        boolean z2;
        int size;
        C599770NXo c599770NXo;
        String str;
        String str2;
        List<C599770NXo> list;
        List<ECUrlModel> list2;
        List<C599770NXo> list3;
        int size2;
        C599790NXq c599790NXq;
        String str3;
        String str4;
        ECUrlModel eCUrlModel;
        List<C599790NXq> list4;
        List<C599790NXq> list5;
        List<C599770NXo> list6;
        List<C599790NXq> list7;
        C599810NXs c599810NXs = this.x;
        if (c599810NXs != null && (list7 = c599810NXs.LIZ) != null && !list7.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        C599820NXt c599820NXt = this.y;
        if (c599820NXt != null && (list6 = c599820NXt.LIZ) != null && !list6.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z && z2) {
            return;
        }
        Iterator it = ((ArrayList) this.f7235t).iterator();
        while (it.hasNext()) {
            ExtensionsKt.gone((View) it.next());
        }
        String str5 = "";
        String str6 = null;
        if (z2) {
            C599810NXs c599810NXs2 = this.x;
            if (c599810NXs2 != null && (list5 = c599810NXs2.LIZ) != null) {
                size2 = list5.size();
            } else {
                size2 = 1;
            }
            C599810NXs c599810NXs3 = this.x;
            if (c599810NXs3 != null && (list4 = c599810NXs3.LIZ) != null) {
                c599790NXq = list4.get(this.B % size2);
            } else {
                c599790NXq = null;
            }
            GenericDraweeView genericDraweeView = (GenericDraweeView) CollectionsKt___CollectionsKt.firstOrNull((List) this.f7235t);
            if (genericDraweeView != null) {
                ExtensionsKt.visible(genericDraweeView);
                if (c599790NXq != null) {
                    eCUrlModel = c599790NXq.LIZIZ;
                } else {
                    eCUrlModel = null;
                }
                ImageHelper.LIZIZ(genericDraweeView, eCUrlModel, d0().nl1(), null, null, null, null);
            }
            TextView textView = this.u;
            if (textView != null) {
                if (c599790NXq != null) {
                    str4 = c599790NXq.LIZ;
                } else {
                    str4 = null;
                }
                textView.setText(str4);
            }
            TextView textView2 = this.v;
            if (textView2 != null) {
                if (c599790NXq != null) {
                    str3 = c599790NXq.LIZJ;
                } else {
                    str3 = null;
                }
                textView2.setText(str3);
            }
            if (c599790NXq != null) {
                str6 = c599790NXq.LIZJ;
            }
            ECStoreViewModel eCStoreViewModelD0 = d0();
            Pair<String, String>[] pairArr = new Pair[1];
            if (str6 != null) {
                str5 = str6;
            }
            pairArr[0] = TuplesKt.to("bubble_type", str5);
            eCStoreViewModelD0.doEventAction("buy_info_bubble_show", pairArr);
            return;
        }
        C599820NXt c599820NXt2 = this.y;
        if (c599820NXt2 != null && (list3 = c599820NXt2.LIZ) != null) {
            size = list3.size();
        } else {
            size = 1;
        }
        C599820NXt c599820NXt3 = this.y;
        if (c599820NXt3 != null && (list = c599820NXt3.LIZ) != null) {
            c599770NXo = list.get(this.B % size);
            if (c599770NXo != null && (list2 = c599770NXo.LIZIZ) != null) {
                int size3 = list2.size();
                for (int i = 0; i < size3; i++) {
                    GenericDraweeView genericDraweeView2 = (GenericDraweeView) CollectionsKt___CollectionsKt.getOrNull(this.f7235t, i);
                    if (genericDraweeView2 != null) {
                        ExtensionsKt.visible(genericDraweeView2);
                        ImageHelper.LIZIZ(genericDraweeView2, list2.get(i), d0().nl1(), null, null, null, null);
                    }
                }
            }
        } else {
            c599770NXo = null;
        }
        TextView textView3 = this.u;
        if (textView3 != null) {
            if (c599770NXo != null) {
                str2 = c599770NXo.LIZ;
            } else {
                str2 = null;
            }
            textView3.setText(str2);
        }
        TextView textView4 = this.v;
        if (textView4 != null) {
            if (c599770NXo != null) {
                str = c599770NXo.LIZJ;
            } else {
                str = null;
            }
            textView4.setText(str);
        }
        if (c599770NXo != null) {
            str6 = c599770NXo.LIZJ;
        }
        ECStoreViewModel eCStoreViewModelD02 = d0();
        Pair<String, String>[] pairArr2 = new Pair[1];
        if (str6 != null) {
            str5 = str6;
        }
        pairArr2[0] = TuplesKt.to("bubble_type", str5);
        eCStoreViewModelD02.doEventAction("buy_info_bubble_show", pairArr2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0NdA] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0NdB] */
    public ECShopTopMarqueeUDSlidePresenter(Fragment fragment) {
        super(fragment);
        this.f7235t = new ArrayList();
        this.D = new Animator.AnimatorListener() { // from class: X.0NdA
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ECShopTopMarqueeUDSlidePresenter eCShopTopMarqueeUDSlidePresenter = this.a;
                Disposable disposable = eCShopTopMarqueeUDSlidePresenter.A;
                if (disposable != null) {
                    disposable.dispose();
                }
                eCShopTopMarqueeUDSlidePresenter.A = eCShopTopMarqueeUDSlidePresenter.S0(5000L, 5000L, new ALambdaS845S0100000_14(eCShopTopMarqueeUDSlidePresenter, 411));
            }
        };
        this.E = new Animator.AnimatorListener() { // from class: X.0NdB
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.M0();
            }
        };
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Q0(this, view);
        } else {
            OperateMonitor.onClick(view, ECShopTopMarqueeUDSlidePresenter.class.getName());
            Q0(this, view);
        }
    }

    public final void Y0(String str) {
        int size;
        String str2;
        List<C599790NXq> list;
        List<C599790NXq> list2;
        C599810NXs c599810NXs = this.x;
        if (c599810NXs != null && (list2 = c599810NXs.LIZ) != null) {
            size = list2.size();
        } else {
            size = 1;
        }
        C599810NXs c599810NXs2 = this.x;
        C599790NXq c599790NXq = null;
        if (c599810NXs2 != null && (list = c599810NXs2.LIZ) != null) {
            c599790NXq = list.get(this.B % size);
        }
        ECStoreViewModel eCStoreViewModelD0 = d0();
        Pair<String, String>[] pairArr = new Pair[2];
        if (c599790NXq == null || (str2 = c599790NXq.LIZJ) == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to("bubble_type", str2);
        pairArr[1] = TuplesKt.to("click_area", str);
        eCStoreViewModelD0.doEventAction("buy_info_bubble_click", pairArr);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        i0().getLifecycle().addObserver(this);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g64);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g65);
        List<SimpleDraweeView> list = this.f7235t;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qi8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ((ArrayList) list).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        List<SimpleDraweeView> list2 = this.f7235t;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qi9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ((ArrayList) list2).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        List<SimpleDraweeView> list3 = this.f7235t;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qi__res_0x7f0a6dcc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ((ArrayList) list3).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        this.u = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.mzv);
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qi4);
        this.w = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qi5);
        View view = this.s;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
        }
        ImageView imageView = this.w;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        }
        ImageView imageView2 = this.w;
        if (imageView2 != null) {
            ExtensionsKt.visible(imageView2);
        }
        View view2 = this.r;
        ViewGroup.LayoutParams layoutParams = null;
        if (view2 != null) {
            layoutParams = view2.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.height = C357840Dtj.LIZIZ(32);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(1929379840);
        gradientDrawable.setCornerRadii(C363000E4x.LIZIZ(68.0f, 68.0f, 68.0f, 68.0f));
        View view3 = this.r;
        if (view3 != null) {
            view3.setBackground(gradientDrawable);
        }
        d0().q.LIZIZ(i0(), new AObjectS152S0100000_14(this, 65), false);
        d0().C1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 66), false);
        d0().y1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 67), false);
        d0().K4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 68), false);
        d0().n4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 69), false);
    }

    public static void Q0(ECShopTopMarqueeUDSlidePresenter eCShopTopMarqueeUDSlidePresenter, View v) {
        eCShopTopMarqueeUDSlidePresenter.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id.qi5) {
            eCShopTopMarqueeUDSlidePresenter.Z0();
            eCShopTopMarqueeUDSlidePresenter.C = true;
            String string = DateFormat.format("yyyy-MM-dd", System.currentTimeMillis()).toString();
            Disposable disposableSubscribe = SchedulerUtilKt.io2main(C602410NdE.LIZ(ECUserService.INSTANCE.getCurrentUserId(), eCShopTopMarqueeUDSlidePresenter.d0().f.getSecShopId(), string)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS139S1100000_14(eCShopTopMarqueeUDSlidePresenter, string, 8), 52), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(158), 52));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            DisposableScopeKt.addTo(disposableSubscribe, eCShopTopMarqueeUDSlidePresenter.d0());
            eCShopTopMarqueeUDSlidePresenter.Y0("101");
        } else if (id == R.id.g64) {
            eCShopTopMarqueeUDSlidePresenter.Y0("102");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + eCShopTopMarqueeUDSlidePresenter.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopTopMarqueeUDSlidePresenter", "com_bytedance_android_shopping_store_home_presenter_ECShopTopMarqueeUDSlidePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final Disposable S0(long j, long j2, Function0<Unit> function0) {
        return ECObservable.interval(j, j2, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS888S0100000_4(function0, (Function0<Unit>) 79), 52), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(BalanceExecutionNormalLow.ID), 52), new Action() { // from class: X.0NdD
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
    }

    public final void U0(int i, int i2, Animator.AnimatorListener animatorListener) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS199S0100000_14(this, 12));
        if (animatorListener != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, animatorListener);
        }
        valueAnimatorOfInt.start();
    }
}
