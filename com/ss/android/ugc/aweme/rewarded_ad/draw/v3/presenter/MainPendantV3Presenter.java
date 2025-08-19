package com.ss.android.ugc.aweme.rewarded_ad.draw.v3.presenter;

import X.C1354490lF6;
import X.C1354500lF7;
import X.C1354530lFA;
import X.C1355480lGh;
import X.C1355580lGr;
import X.C19OK;
import X.C510770Jto;
import Y.AConsumerS116S0100000_29;
import android.animation.Animator;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.rewarded_ad.draw.utils.rolling.ScrollingTextView;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MainPendantV3Presenter extends QPresenter {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 651));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 652));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 662));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 659));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 663));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 658));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 290));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 660));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 661));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 654));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 653));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 656));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11972m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 655));
    public final int n;
    public final int o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public Animator f11973t;
    public Animator u;
    public int v;
    public final Map<Integer, Integer> w;
    public volatile Disposable x;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
    }

    public final LottieAnimationView W() {
        return (LottieAnimationView) this.b.getValue();
    }

    public static String X() {
        if (GeckoUtils.checkIsExists("aweme_lite_commerce_widget_resource")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GeckoUtils.getAnywhereChannelPath("aweme_lite_commerce_widget_resource"));
            sb.append("/commerce_coin_transfer_android");
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public MainPendantV3Presenter() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.n = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 48.0f);
        UIUtils.dip2Px(appContextManager.getApplicationContext(), 156.0f);
        this.o = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 72.0f);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 664));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 657));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 665));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 666));
        this.w = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(1, 3));
    }

    public static String V(int i) {
        if (i >= 100000) {
            String str = String.format("%d万", Arrays.copyOf(new Object[]{Integer.valueOf(i / 10000)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return String.valueOf(i);
    }

    public final void T(C1355580lGr c1355580lGr) {
        ((TextView) this.f.getValue()).setText(getQContext().appContext().getString(R.string.__res_0x7f11269c, Integer.valueOf(c1355580lGr.LIZJ)));
        Y((View) this.f.getValue(), true);
        Observable<Long> observableTimer = Observable.timer(2000L, TimeUnit.MILLISECONDS);
        final MainPendantV3Presenter$addReward$1 mainPendantV3Presenter$addReward$1 = (MainPendantV3Presenter$addReward$1) new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.aweme.rewarded_ad.draw.v3.presenter.MainPendantV3Presenter$addReward$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                Long it = l;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground());
            }
        };
        this.x = observableTimer.filter(new Predicate(mainPendantV3Presenter$addReward$1) { // from class: X.0lGg
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(mainPendantV3Presenter$addReward$1, "function");
                this.a = mainPendantV3Presenter$addReward$1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS502S0200000_29(this, c1355580lGr, 57), 107), new AConsumerS116S0100000_29((Function1) MainPendantV3Presenter$addReward$3.INSTANCE, 107));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (!(qModel instanceof C19OK)) {
            return;
        }
        Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(getQContext().context(), "DouyinSansBold.otf", "dux_typeface");
        if (fontSync == null) {
            fontSync = Typeface.DEFAULT;
        }
        ((TextView) this.f.getValue()).setTypeface(fontSync);
        ((TextView) this.e.getValue()).setTypeface(fontSync);
        ((TextView) this.i.getValue()).setTypeface(fontSync);
        ((TextView) this.l.getValue()).setTypeface(fontSync);
        ((TextView) this.f11972m.getValue()).setTypeface(fontSync);
        ((ScrollingTextView) this.c.getValue()).setTextSizeDip(12.0f);
        ((ScrollingTextView) this.c.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getQContext().activity().getResources(), R.color.__res_0x7f0609c0));
        C19OK c19ok = (C19OK) qModel;
        if (c19ok != null) {
            ((ScrollingTextView) this.c.getValue()).LIZ(V(c19ok.a), false);
        }
        ((TextView) this.e.getValue()).setText(getQContext().appContext().getString(R.string.__res_0x7f112693));
        ((C1355480lGh) this.p.getValue()).a.observe(getQContext().activity(), new C510770Jto(new ALambdaS909S0100000_25(this, 176)));
        ((C1354490lF6) this.s.getValue()).a.observe(getQContext().activity(), new C510770Jto(new ALambdaS913S0100000_29(this, 488)));
        ((C1354530lFA) this.q.getValue()).a.observe(getQContext().activity(), new C510770Jto(new ALambdaS913S0100000_29(this, 489)));
        ((C1354500lF7) this.r.getValue()).a.observe(getQContext().activity(), new C510770Jto(new ALambdaS913S0100000_29(this, 490)));
    }

    public final void Y(View view, boolean z) {
        int[] iArr;
        if (Intrinsics.areEqual(view, W())) {
            iArr = new int[]{8, 0, 8, 8};
        } else if (Intrinsics.areEqual(view, this.f.getValue())) {
            iArr = new int[]{0, 8, 0, 8};
        } else if (!Intrinsics.areEqual(view, this.d.getValue())) {
            return;
        } else {
            iArr = new int[]{0, 8, 8, 0};
        }
        U(iArr[0], (View) this.a.getValue(), false);
        U(iArr[1], W(), z);
        U(iArr[2], (View) this.f.getValue(), z);
        U(iArr[3], (View) this.d.getValue(), z);
    }

    public static void U(int i, View view, boolean z) {
        if (i == 0 && z) {
            view.setAlpha(0.0f);
            view.setVisibility(0);
            view.animate().alpha(1.0f).setDuration(300L).start();
            return;
        }
        view.setVisibility(i);
    }
}
