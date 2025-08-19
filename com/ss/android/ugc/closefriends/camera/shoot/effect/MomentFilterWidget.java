package com.ss.android.ugc.closefriends.camera.shoot.effect;

import X.C1770760w4V;
import X.C1771210w5E;
import X.C1771850w6G;
import X.C1771900w6L;
import X.C1771910w6M;
import X.C1772870w7u;
import X.C1773540w8z;
import X.C1773740w9J;
import X.C940680aTf;
import X.C942780aX3;
import X.InterfaceC940690aTg;
import Y.AActionS595S0100000_35;
import Y.AConsumerS122S0100000_35;
import Y.AFunctionS445S0100000_12;
import Y.ATListenerS641S0100000_35;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.FilterLoopPager;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.camera.IMomentEffectRepo;
import com.ss.android.ugc.aweme.services.camera.IMomentFilterController;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraController;
import com.ss.android.ugc.closefriends.recorder.MomentCamera;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS33S0000100_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes30.dex */
public final class MomentFilterWidget implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final C1771210w5E b;
    public boolean c;
    public FrameLayout d;
    public FilterLoopPager e;
    public TextView f;
    public Disposable g;
    public View h;
    public Disposable i;
    public FilterBean j;
    public int k;
    public C1773540w8z l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f13781m;
    public final CompositeDisposable n;
    public final float o;
    public final Lazy p;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final IMomentFilterController LIZJ() {
        MomentCamera momentCamera;
        CloseFriendsCameraController closeFriendsCameraController = this.b.c;
        if (closeFriendsCameraController != null && (momentCamera = closeFriendsCameraController.a) != null) {
            return momentCamera.LJIJ;
        }
        return null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.a.getLifecycle().removeObserver(this);
        this.n.clear();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        String name;
        int id;
        FilterBean filterBean;
        FilterBean filterBean2;
        if (this.l != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save select filter ");
            C1773540w8z c1773540w8z = this.l;
            if (c1773540w8z != null && (filterBean2 = c1773540w8z.LIZ) != null) {
                name = filterBean2.getName();
            } else {
                name = null;
            }
            sb.append(name);
            C1771850w6G.LJII(StringBuilderCache.release(sb));
            Keva keva = C1771910w6M.LIZ;
            C1773540w8z c1773540w8z2 = this.l;
            if (c1773540w8z2 != null && (filterBean = c1773540w8z2.LIZ) != null) {
                id = filterBean.getId();
            } else {
                id = 0;
            }
            C1771910w6M.LIZ.storeInt("selected_filter", id);
        }
        this.l = null;
    }

    public final TextView LIZ(FrameLayout frameLayout) {
        TextView textView = new TextView(frameLayout.getContext());
        textView.setTextSize(1, 24.0f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.ConstTextInverse));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        frameLayout.addView(textView, layoutParams);
        layoutParams.gravity = 17;
        return textView;
    }

    public final void LIZIZ(FrameLayout parent) {
        ViewPager viewPager;
        MomentCamera momentCamera;
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.d = parent;
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.getLifecycle().addObserver(this);
        this.b.b.LIZ(1, new ALambdaS866S0100000_35(this, 323));
        this.b.b.LIZ(3, new ALambdaS866S0100000_35(this, 324));
        CloseFriendsCameraController closeFriendsCameraController = this.b.c;
        if (closeFriendsCameraController != null && (momentCamera = closeFriendsCameraController.a) != null) {
            Disposable disposableSubscribe = momentCamera.LJIL.subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 181), 29), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(641), 29));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.b.d.add(disposableSubscribe);
        }
        FilterLoopPager filterLoopPager = new FilterLoopPager(parent);
        this.e = filterLoopPager;
        if (!new C1770760w4V().LJIIJ()) {
            filterLoopPager.f = new MomentFilterWidget$attach$1$1(this);
        }
        filterLoopPager.h = new ALambdaS972S0100000_35(this, 43);
        filterLoopPager.g = new ALambdaS972S0100000_35(this, 44);
        FilterLoopPager filterLoopPager2 = this.e;
        if (filterLoopPager2 != null && (viewPager = filterLoopPager2.a.LIZJ) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewPager, new ATListenerS641S0100000_35(this, 9));
        }
        Disposable disposable = this.f13781m;
        if (disposable != null) {
            disposable.dispose();
        }
        C1771850w6G.LJIIIZ("filter module, load");
        CloseFriendsCameraController closeFriendsCameraController2 = this.b.c;
        if (closeFriendsCameraController2 != null) {
            IMomentEffectRepo iMomentEffectRepo = (IMomentEffectRepo) this.p.getValue();
            C1771900w6L.LIZ.onEventV3("rd_moment_load_filter");
            Disposable disposableSubscribe2 = iMomentEffectRepo.fetchFilter().subscribeOn(Schedulers.io()).take(1L).doOnNext(new AConsumerS122S0100000_35(new ALambdaS33S0000100_35(SystemClock.elapsedRealtime(), 5), 29)).map(new AFunctionS445S0100000_12((Function1) AFLambdaS387S0000000_29.get$arr$(409), 41)).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS896S0100000_12(closeFriendsCameraController2, 1114), 41)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 182), 29), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(642), 29));
            this.n.add(disposableSubscribe2);
            this.f13781m = disposableSubscribe2;
        }
    }

    public MomentFilterWidget(LifecycleOwner lifecycleOwner, C1771210w5E shootComponent) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(shootComponent, "shootComponent");
        this.a = lifecycleOwner;
        this.b = shootComponent;
        this.n = new CompositeDisposable();
        this.o = new C1770760w4V().LJIIIZ();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 322));
    }

    public final void LIZLLL(FilterBean filterBean, boolean z) {
        String name;
        String str;
        this.b.a.setSelectFilter(filterBean);
        if (filterBean != null) {
            C942780aX3 c942780aX3 = new C942780aX3();
            C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
            c942780aX3.LJ("shoot_way", "close_friends_moment", c940680aTf);
            if (z) {
                str = "slide";
            } else {
                str = "previous_option";
            }
            c942780aX3.LJ("enter_method", str, c940680aTf);
            c942780aX3.LJ("enter_from", "video_shoot_page", c940680aTf);
            c942780aX3.LIZ(filterBean.getId(), "filter_id");
            String name2 = filterBean.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            c942780aX3.LJ("filter_name", name2, c940680aTf);
            C1771900w6L.LIZ("select_filter", c942780aX3.LIZ);
        }
        StringBuilder sb = new StringBuilder("filter module, onFilterChange");
        String[] strArr = new String[2];
        strArr[0] = ", filter_name:";
        if (filterBean == null || (name = filterBean.getName()) == null) {
            name = "";
        }
        strArr[1] = name;
        StringsKt.append(sb, strArr);
        StringsKt.append(sb, ", isManual:", Boolean.valueOf(z));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1773740w9J.LIZ(string);
    }

    public final void LJ(FilterBean filterBean, long j) {
        String name;
        Context context;
        FrameLayout frameLayout = this.d;
        if (frameLayout == null) {
            return;
        }
        if (this.f == null) {
            this.f = LIZ(frameLayout);
        }
        if (filterBean == null) {
            TextView textView = this.f;
            if (textView != null && (context = textView.getContext()) != null) {
                name = context.getString(R.string.__res_0x7f112d2d);
            } else {
                name = null;
            }
        } else {
            name = filterBean.getName();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filter:onPageSwitch, ");
        sb.append(name);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setText(name);
        }
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = null;
        if (name != null && name.length() != 0) {
            View view = this.h;
            if (view != null) {
                C1772870w7u.LIZJ(view);
            }
            TextView textView3 = this.f;
            if (textView3 != null) {
                C1772870w7u.LJIIL(textView3);
            }
            this.g = Completable.complete().delay(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AActionS595S0100000_35(this, 3), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(643), 29));
            return;
        }
        TextView textView4 = this.f;
        if (textView4 == null) {
            return;
        }
        C1772870w7u.LIZJ(textView4);
    }
}
