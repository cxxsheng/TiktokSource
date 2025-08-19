package com.ss.android.ugc.aweme.rewarded_ad.draw.v3;

import X.C1138460fcf;
import X.C1138470fcg;
import X.C1232850i4u;
import X.C1354490lF6;
import X.C1354530lFA;
import X.C1355480lGh;
import X.C1355570lGq;
import X.C1355630lGw;
import X.C19818112Zc;
import X.C19O5;
import X.C19OA;
import X.C19OD;
import X.C19OE;
import X.C19OG;
import X.C19OH;
import X.C19OJ;
import X.C19OK;
import X.C19OM;
import X.C19OQ;
import X.C19OR;
import X.C20308314Rq;
import X.C20341214bn;
import X.C21542119Ce;
import X.C21562019Jv;
import X.C244800qJ;
import X.C405901bC;
import X.C510760Jtn;
import X.C543870LEo;
import X.C787810Uoa;
import X.InterfaceC787820Uob;
import X.InterfaceC811520Vlj;
import Y.AConsumerS106S0100000_19;
import Y.AConsumerS116S0100000_29;
import Y.ATListenerS639S0100000_33;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.DrawAdExtraModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.GrandRewardModel;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.draw.ab.DrawAdImageRewardTime;
import com.ss.android.ugc.aweme.draw.ab.DrawAdLiveRewardTime;
import com.ss.android.ugc.aweme.draw.ab.DrawAdVideoRewardTime;
import com.ss.android.ugc.aweme.draw.model.DrawTaskData;
import com.ss.android.ugc.aweme.draw.model.DrawTrackModel;
import com.ss.android.ugc.aweme.feed.model.AdGroupType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.rewarded_ad.draw.v2.network.DrawRewardDetailApi;
import com.ss.android.ugc.aweme.rewarded_ad.draw.v3.DrawRewardDelegateV3;
import com.ss.android.ugc.aweme.rewarded_ad.draw.v3.GrandRewardDelegate;
import com.ss.android.ugc.aweme.rewarded_ad.draw.v3.ui.DrawPendantV3RootUIModule;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimerNG;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes40.dex */
public final class DrawRewardDelegateV3 implements C19OA, InterfaceC811520Vlj, InterfaceC787820Uob {
    public Aweme A;
    public final RewardedAdTimerNG B;
    public final Map<Aweme, C19OJ> C;
    public final C19OD D;
    public final C19OH E;
    public final float F;
    public final float G;
    public final C19OG H;
    public final FragmentActivity a;
    public final C19OE b;
    public final C19OM c;
    public final DrawTrackModel d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final QUIManager k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f11970m;
    public final long n;
    public final int o;
    public final GrandRewardModel p;
    public int q;
    public long r;
    public final C19OR s;

    /* renamed from: t, reason: collision with root package name */
    public final GrandRewardDelegate f11971t;
    public final C20308314Rq u;
    public final AtomicBoolean v;
    public final AtomicBoolean w;
    public final AtomicBoolean x;
    public final AtomicBoolean y;
    public Integer z;

    @Override // X.C19OA
    public final DrawTrackModel LJFF() {
        return this.d;
    }

    public final Context LJIILIIL() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // X.C19OA
    public final void LJIIJ() {
        RewardedAdTimerNG rewardedAdTimerNG = this.B;
        if (this.x.get()) {
            return;
        }
        rewardedAdTimerNG.LIZLLL(false);
    }

    public final C1354530lFA LJIILL() {
        return (C1354530lFA) this.e.getValue();
    }

    @Override // X.C19OA
    public final void LIZLLL() {
        RewardedAdTimerNG rewardedAdTimerNG = this.B;
        C19OJ c19ojLJIILJJIL = LJIILJJIL();
        if (c19ojLJIILJJIL != null && c19ojLJIILJJIL.LIZLLL && !this.x.get()) {
            return;
        }
        rewardedAdTimerNG.LIZJ();
    }

    @Override // X.C19OA
    public final C19OQ LIZIZ() {
        String string = LJIILIIL().getString(R.string.__res_0x7f112698);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i = this.f11970m;
        String string2 = LJIILIIL().getString(R.string.__res_0x7f112693);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new C19OQ(string, i, string2, String.valueOf(LJIIZILJ()));
    }

    public final int LJIIZILJ() {
        long jMin = Math.min(TimeUnit.MILLISECONDS.toSeconds(TimeUnit.SECONDS.toMillis(this.n) - this.r), 30L);
        if (jMin <= 0) {
            return 30;
        }
        return (int) jMin;
    }

    @Override // X.C19OA
    public final void LIZJ() throws JSONException {
        C21562019Jv.LIZIZ(this);
        C787810Uoa.LJII(this);
        GrandRewardDelegate grandRewardDelegate = this.f11971t;
        Disposable disposable = grandRewardDelegate.i;
        if (disposable != null) {
            disposable.dispose();
        }
        grandRewardDelegate.i = null;
        EventCenter.unregisterJsEventSubscriber("on_thalia_real_show", grandRewardDelegate);
        EventCenter.unregisterJsEventSubscriber("on_thalia_skip_show", grandRewardDelegate);
        EventCenter.unregisterJsEventSubscriber("on_thalia_real_show_over", grandRewardDelegate);
        RewardedAdTimerNG rewardedAdTimerNG = this.B;
        synchronized (rewardedAdTimerNG) {
            rewardedAdTimerNG.LIZLLL(true);
            ((ArrayList) rewardedAdTimerNG.LJ).clear();
        }
        LJIJJ();
        EventCenter.unregisterJsEventSubscriber("on_draw_reward", this.H);
        this.k.unbind(DrawPendantV3RootUIModule.class);
    }

    @Override // X.C19OA
    public final void LJI() {
        C1354530lFA c1354530lFALJIILL = LJIILL();
        String string = LJIILIIL().getString(R.string.__res_0x7f1126ab, Integer.valueOf(LJIIZILJ()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableStringBuilder spannableStringBuilderLJIJ = LJIJ(15, string);
        String string2 = LJIILIIL().getString(R.string.__res_0x7f1126aa, Integer.valueOf(this.f11970m));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c1354530lFALJIILL.Yk1(new C1355570lGq(spannableStringBuilderLJIJ, LJIJ(12, string2), 4));
    }

    public final C19OJ LJIILJJIL() {
        long jIntValue;
        int iMin;
        Aweme aweme = this.A;
        if (aweme != null) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.C;
            Object c19oj = linkedHashMap.get(aweme);
            if (c19oj == null) {
                if (aweme.isLive()) {
                    iMin = ((Number) DrawAdLiveRewardTime.LIZ.getValue()).intValue();
                } else if (AwemeRawAdExtensions.LJIIJ(aweme)) {
                    iMin = ((Number) DrawAdImageRewardTime.LIZ.getValue()).intValue();
                } else {
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    Integer num = aweme.duration;
                    if (num != null) {
                        jIntValue = num.intValue();
                    } else {
                        jIntValue = 0;
                    }
                    iMin = Math.min((int) timeUnit.toSeconds(jIntValue), ((Number) DrawAdVideoRewardTime.LIZ.getValue()).intValue());
                }
                c19oj = new C19OJ(C20341214bn.LIZIZ(iMin), this.D, this.E);
                linkedHashMap.put(aweme, c19oj);
            }
            return (C19OJ) c19oj;
        }
        return null;
    }

    public final void LJIJJ() {
        if (this.w.get()) {
            return;
        }
        this.w.set(true);
        C1354490lF6 c1354490lF6 = (C1354490lF6) this.h.getValue();
        String string = LJIILIIL().getString(R.string.__res_0x7f1126ad);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C1355630lGw c1355630lGw = new C1355630lGw(string);
        c1354490lF6.getClass();
        c1354490lF6.a.postValue(c1355630lGw);
        C1354530lFA c1354530lFALJIILL = LJIILL();
        String string2 = LJIILIIL().getString(R.string.__res_0x7f11269e);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SpannableStringBuilder spannableStringBuilderLJIJ = LJIJ(12, string2);
        String string3 = LJIILIIL().getString(R.string.__res_0x7f11269d);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        c1354530lFALJIILL.Yk1(new C1355570lGq(spannableStringBuilderLJIJ, LJIJ(12, string3), 5));
        this.c.LIZIZ(new C21542119Ce(this.v.get(), this.l, ((C19O5) this.j.getValue()).b.get()));
    }

    public final void LJIJJLI() {
        String str;
        if (this.y.getAndSet(true)) {
            return;
        }
        GrandRewardDelegate grandRewardDelegate = this.f11971t;
        FragmentActivity activity = this.a;
        grandRewardDelegate.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (grandRewardDelegate.f.get() && (str = grandRewardDelegate.d) != null && str.length() != 0 && grandRewardDelegate.e != null) {
            BulletSdk.INSTANCE.open(activity, grandRewardDelegate.LIZ(GrandRewardDelegate.Type.DONE), null, "default_bid");
            Observable<Long> observableTimer = Observable.timer(5000L, TimeUnit.MILLISECONDS);
            final GrandRewardDelegate$tryShowGrandRewardDone$1 grandRewardDelegate$tryShowGrandRewardDone$1 = (GrandRewardDelegate$tryShowGrandRewardDone$1) new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.aweme.rewarded_ad.draw.v3.GrandRewardDelegate$tryShowGrandRewardDone$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                    Long it = l;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground());
                }
            };
            grandRewardDelegate.i = observableTimer.filter(new Predicate(grandRewardDelegate$tryShowGrandRewardDone$1) { // from class: X.0UgJ
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(grandRewardDelegate$tryShowGrandRewardDone$1, "function");
                    this.a = grandRewardDelegate$tryShowGrandRewardDone$1;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS517S0200000_44(grandRewardDelegate, activity, 40), 202), new AConsumerS106S0100000_19((Function1) GrandRewardDelegate$tryShowGrandRewardDone$3.INSTANCE, 202));
            ((C19O5) this.j.getValue()).b.set(true);
        }
    }

    @Override // X.InterfaceC811520Vlj
    public final void onComplete() {
        String ecpm;
        this.v.set(true);
        ((C1355480lGh) this.f.getValue()).a.postValue(Float.valueOf(1.0f));
        if (this.w.get()) {
            return;
        }
        DrawRewardDetailApi.ReadApi readApi = DrawRewardDetailApi.LIZ;
        int i = this.q;
        List listTakeLast = CollectionsKt___CollectionsKt.takeLast(this.b.LJFF.invoke(), 4);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTakeLast, 10));
        Iterator it = listTakeLast.iterator();
        while (true) {
            ecpm = null;
            if (!it.hasNext()) {
                break;
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) it.next());
            if (awemeRawAdLIZIZ != null) {
                ecpm = awemeRawAdLIZIZ.getEcpm();
            }
            arrayList.add(ecpm);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (StringExtKt.isNotNullOrEmpty((String) next)) {
                arrayList2.add(next);
            }
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() > 0) {
            ecpm = strJoinToString$default;
        }
        DrawRewardDetailApi.LIZ.getDrawDetail(i, ecpm, 4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS928S0100000_44(this, 178), 106), new AConsumerS116S0100000_29((Function1) new ALambdaS928S0100000_44(this, 179), 106));
    }

    @Override // X.C19OA
    public final void LJII(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJIILLIIL(activity).setVisibility(0);
    }

    @Override // X.C19OA
    public final void LJIIJJI(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJIILLIIL(activity).setVisibility(8);
    }

    @Override // X.C19OA
    public final void LJIIL(String str) {
        String aid;
        C19OJ c19ojLJIILJJIL;
        Aweme aweme = this.A;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, str) && (c19ojLJIILJJIL = LJIILJJIL()) != null) {
            c19ojLJIILJJIL.LJFF = c19ojLJIILJJIL.LIZ;
            c19ojLJIILJJIL.LIZ();
        }
    }

    @Override // X.InterfaceC811520Vlj
    public final void LIZ(boolean z) {
        String string;
        C1354490lF6 c1354490lF6 = (C1354490lF6) this.h.getValue();
        if (z && !this.w.get()) {
            string = LJIILIIL().getString(R.string.__res_0x7f1126ac);
        } else {
            string = LJIILIIL().getString(R.string.__res_0x7f1126ad);
        }
        Intrinsics.checkNotNull(string);
        C1355630lGw c1355630lGw = new C1355630lGw(string);
        c1354490lF6.getClass();
        c1354490lF6.a.postValue(c1355630lGw);
    }

    public static String LJIL(int i) {
        String strRelease;
        int i2 = i / 60;
        int i3 = i % 60;
        String strRelease2 = "";
        if (i2 <= 0) {
            strRelease = "";
        } else {
            if (i3 > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i2);
                sb.append((char) 20998);
                strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i3);
                sb2.append((char) 31186);
                strRelease2 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append(strRelease2);
                return StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(i2);
            sb4.append("分钟");
            strRelease = StringBuilderCache.release(sb4);
        }
        if (i3 > 0) {
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append(i3);
            sb22.append((char) 31186);
            strRelease2 = StringBuilderCache.release(sb22);
        }
        StringBuilder sb32 = StringBuilderCache.get();
        sb32.append(strRelease);
        sb32.append(strRelease2);
        return StringBuilderCache.release(sb32);
    }

    @Override // X.C19OA
    public final void LJIIIIZZ(FragmentActivity activity) {
        AwemeRawAd awemeRawAdLIZIZ;
        MutableLiveData<Integer> mutableLiveData;
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C21562019Jv.LIZ(this, activity);
        this.B.LIZIZ(this);
        LJIILLIIL(activity).setVisibility(0);
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme = this.A;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow", null);
        c19818112ZcLJ.LIZLLL("draw_icon_show", "refer");
        c19818112ZcLJ.LIZJ(1, "is_main");
        c19818112ZcLJ.LJIIIZ();
        C787810Uoa.LJFF(this, ArraysKt___ArraysKt.toList(ConvertPageType.values()));
        if (!this.b.LJ) {
            final GrandRewardDelegate grandRewardDelegate = this.f11971t;
            grandRewardDelegate.getClass();
            if (!grandRewardDelegate.g.getAndSet(true) && (str = grandRewardDelegate.d) != null && str.length() != 0 && grandRewardDelegate.e != null) {
                BulletSdk bulletSdk = BulletSdk.INSTANCE;
                Uri uriLIZ = grandRewardDelegate.LIZ(GrandRewardDelegate.Type.SHOW);
                RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.19OL
                    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        grandRewardDelegate.LIZJ(false);
                    }
                });
                bulletSdk.open(activity, uriLIZ, routerOpenConfig, "default_bid");
            } else {
                C1138460fcf.LIZ.LIZIZ(activity, LJIILIIL().getString(R.string.__res_0x7f1126af), LJIILIIL().getString(R.string.__res_0x7f1126ae, Integer.valueOf(this.o)));
            }
        }
        EventCenter.registerJsEventSubscriber("on_draw_reward", this.H);
        C1232850i4u c1232850i4u = (C1232850i4u) this.i.getValue();
        if (c1232850i4u != null && (mutableLiveData = c1232850i4u.a) != null) {
            mutableLiveData.observe(activity, new C510760Jtn(new ALambdaS928S0100000_44(this, 177)));
        }
    }

    public final View LJIILLIIL(Activity activity) {
        String strLIZ;
        String strLIZ2;
        View view;
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(android.R.id.content);
        Intrinsics.checkNotNull(viewGroup);
        Object tag = viewGroup.getTag(R.id._33v_res_0x7f0ac310);
        String strLIZ3 = null;
        if ((tag instanceof View) && (view = (View) tag) != null) {
            return view;
        }
        this.k.init((QUIModule) new DrawPendantV3RootUIModule(), (Context) activity, true);
        QUIManager qUIManager = this.k;
        C19OK c19ok = new C19OK(this.l, this.s, new ALambdaS875S0100000_44(this, 521));
        Map<String, C405901bC> map = this.b.LIZLLL;
        if (map != null) {
            strLIZ = C244800qJ.LIZ("sub_pendant", map);
        } else {
            strLIZ = null;
        }
        c19ok.d = strLIZ;
        Map<String, C405901bC> map2 = this.b.LIZLLL;
        if (map2 != null) {
            strLIZ2 = C244800qJ.LIZ("retention_modal", map2);
        } else {
            strLIZ2 = null;
        }
        c19ok.e = strLIZ2;
        Map<String, C405901bC> map3 = this.b.LIZLLL;
        if (map3 != null) {
            strLIZ3 = C244800qJ.LIZ("grand_modal", map3);
        }
        c19ok.f = strLIZ3;
        c19ok.g = this.b.LJ;
        qUIManager.bind(DrawPendantV3RootUIModule.class, c19ok);
        View viewRootView = this.k.rootView();
        viewRootView.setX(this.F);
        viewRootView.setY(this.G);
        viewGroup.addView(this.k.rootView(), -2, -2);
        View viewRootView2 = this.k.rootView();
        viewGroup.setTag(R.id._33v_res_0x7f0ac310, viewRootView2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._03j_res_0x7f0ab01f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ATListenerS639S0100000_33(this, 15));
        }
        return viewRootView2;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0157  */
    @Override // X.C19OA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.feed.model.Aweme r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.rewarded_ad.draw.v3.DrawRewardDelegateV3.LJ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final SpannableStringBuilder LJIJ(int i, String str) {
        return C1138460fcf.LIZ(this.a, str, new C1138470fcg(i, i));
    }

    @Override // X.InterfaceC787820Uob
    public final void S1(int i, ConvertPageType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.z == null) {
            this.z = Integer.valueOf(i);
        }
    }

    @Override // X.InterfaceC787820Uob
    public final void Gg(int i, long j, ConvertPageType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Integer num = this.z;
        if (num != null && num.intValue() == i) {
            this.z = null;
            C19OJ c19ojLJIILJJIL = LJIILJJIL();
            if (c19ojLJIILJJIL != null) {
                this.B.LJ(Math.min(c19ojLJIILJJIL.LIZ - c19ojLJIILJJIL.LJFF, j), RewardedAdTimerNG.UpdateType.BONUS);
            }
        }
    }

    @Override // X.InterfaceC811520Vlj
    public final void LJIIIZ(long j, float f, RewardedAdTimerNG.UpdateType type) {
        int effectiveInspireTime;
        Intrinsics.checkNotNullParameter(type, "type");
        C19OJ c19ojLJIILJJIL = LJIILJJIL();
        if (c19ojLJIILJJIL != null) {
            if (!c19ojLJIILJJIL.LIZLLL) {
                c19ojLJIILJJIL.LJFF = Math.min(c19ojLJIILJJIL.LIZ, c19ojLJIILJJIL.LJFF + j);
                c19ojLJIILJJIL.LIZ();
            }
            long j2 = this.r;
            long j3 = j + j2;
            if (this.p != null) {
                int seconds = (int) TimeUnit.MILLISECONDS.toSeconds(j2);
                int iMillisecondsToSeconds = (int) ExtensionsKt.millisecondsToSeconds(j3);
                if (iMillisecondsToSeconds >= this.p.getEffectiveInspireTime()) {
                    LJIJJLI();
                }
                if (iMillisecondsToSeconds / 30 > seconds / 30 && this.f11971t.f.get() && !this.y.get() && (effectiveInspireTime = this.p.getEffectiveInspireTime() - iMillisecondsToSeconds) >= 0) {
                    C1354530lFA c1354530lFALJIILL = LJIILL();
                    String string = LJIILIIL().getString(R.string.__res_0x7f1126a0, LJIL(effectiveInspireTime));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    SpannableStringBuilder spannableStringBuilderLJIJ = LJIJ(15, string);
                    String string2 = LJIILIIL().getString(R.string.__res_0x7f11269f, Integer.valueOf(this.p.getRewardAmount()));
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    c1354530lFALJIILL.Yk1(new C1355570lGq(spannableStringBuilderLJIJ, LJIJ(10, string2), 3));
                }
            }
            this.r = j3;
            if (c19ojLJIILJJIL.LIZLLL) {
                LJIIJ();
            }
        }
        ((C1355480lGh) this.f.getValue()).a.postValue(Float.valueOf(f));
    }

    /* JADX WARN: Type inference failed for: r0v43, types: [X.19OD] */
    /* JADX WARN: Type inference failed for: r0v44, types: [X.19OH] */
    /* JADX WARN: Type inference failed for: r0v54, types: [X.19OG] */
    public DrawRewardDelegateV3(FragmentActivity activity, List awemeList, C19OE c19oe, C19OM rewardCallback) {
        int walletAmount;
        int maxReward;
        long jIntValue;
        int toastMaxRewardTip;
        GrandRewardModel grandReward;
        DrawAdExtraModel extra;
        DrawAdExtraModel extra2;
        DrawAdExtraModel extra3;
        DrawAdExtraModel extra4;
        Integer expectRewardTime;
        DrawAdExtraModel extra5;
        DrawAdExtraModel extra6;
        DrawTrackModel drawTrackModel = c19oe.LIZJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(rewardCallback, "rewardCallback");
        this.a = activity;
        this.b = c19oe;
        this.c = rewardCallback;
        this.d = drawTrackModel;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 646));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 649));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 648));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 650));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 647));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 520));
        this.k = new QUIManager();
        AdDetailFeedRewardModel adDetailFeedRewardModel = c19oe.LIZ;
        if (adDetailFeedRewardModel != null && (extra6 = adDetailFeedRewardModel.getExtra()) != null) {
            walletAmount = extra6.getWalletAmount();
        } else {
            walletAmount = 0;
        }
        this.l = walletAmount;
        AdDetailFeedRewardModel adDetailFeedRewardModel2 = c19oe.LIZ;
        if (adDetailFeedRewardModel2 != null && (extra5 = adDetailFeedRewardModel2.getExtra()) != null) {
            maxReward = extra5.getMaxReward();
        } else {
            maxReward = 0;
        }
        this.f11970m = maxReward;
        AdDetailFeedRewardModel adDetailFeedRewardModel3 = c19oe.LIZ;
        long jLIZIZ = 0;
        if (adDetailFeedRewardModel3 != null && (extra4 = adDetailFeedRewardModel3.getExtra()) != null && (expectRewardTime = extra4.getExpectRewardTime()) != null) {
            jIntValue = expectRewardTime.intValue();
        } else {
            jIntValue = 0;
        }
        this.n = jIntValue;
        AdDetailFeedRewardModel adDetailFeedRewardModel4 = c19oe.LIZ;
        if (adDetailFeedRewardModel4 != null && (extra3 = adDetailFeedRewardModel4.getExtra()) != null) {
            toastMaxRewardTip = extra3.getToastMaxRewardTip();
        } else {
            toastMaxRewardTip = 0;
        }
        this.o = toastMaxRewardTip;
        AdDetailFeedRewardModel adDetailFeedRewardModel5 = c19oe.LIZ;
        if (adDetailFeedRewardModel5 != null && (extra2 = adDetailFeedRewardModel5.getExtra()) != null) {
            grandReward = extra2.getGrandReward();
        } else {
            grandReward = null;
        }
        this.p = grandReward;
        this.q = 1;
        this.s = new C19OR();
        this.f11971t = new GrandRewardDelegate(c19oe, new ALambdaS875S0100000_44(this, 522), new ALambdaS875S0100000_44(this, 523), new ALambdaS875S0100000_44(this, 524));
        this.u = new C20308314Rq();
        this.v = new AtomicBoolean(false);
        this.w = new AtomicBoolean(false);
        this.x = new AtomicBoolean(false);
        this.y = new AtomicBoolean(false);
        this.A = (Aweme) CollectionsKt___CollectionsKt.getOrNull(awemeList, 0);
        AdDetailFeedRewardModel adDetailFeedRewardModel6 = c19oe.LIZ;
        if (adDetailFeedRewardModel6 != null && (extra = adDetailFeedRewardModel6.getExtra()) != null) {
            jLIZIZ = C20341214bn.LIZIZ(extra.getRoundSecond());
        }
        this.B = new RewardedAdTimerNG(jLIZIZ);
        this.C = new LinkedHashMap();
        this.D = new Runnable() { // from class: X.19OD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                if (!this.a.w.get()) {
                    C1354530lFA c1354530lFALJIILL = this.a.LJIILL();
                    DrawRewardDelegateV3 drawRewardDelegateV3 = this.a;
                    String string = drawRewardDelegateV3.LJIILIIL().getString(R.string.__res_0x7f1126a6);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    SpannableStringBuilder spannableStringBuilderLJIJ = drawRewardDelegateV3.LJIJ(12, string);
                    DrawRewardDelegateV3 drawRewardDelegateV32 = this.a;
                    String string2 = drawRewardDelegateV32.LJIILIIL().getString(R.string.__res_0x7f1126a5);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    c1354530lFALJIILL.Yk1(new C1355570lGq(spannableStringBuilderLJIJ, drawRewardDelegateV32.LJIJ(12, string2), 2));
                }
                if (this.a.b.LJI.invoke().booleanValue()) {
                    return;
                }
                List<Aweme> listInvoke = this.a.b.LJFF.invoke();
                DrawRewardDelegateV3 drawRewardDelegateV33 = this.a;
                if ((listInvoke instanceof Collection) && listInvoke.isEmpty()) {
                    z = true;
                } else {
                    Iterator<T> it = listInvoke.iterator();
                    while (it.hasNext()) {
                        C19OJ c19oj = (C19OJ) ((LinkedHashMap) drawRewardDelegateV33.C).get(it.next());
                        z = false;
                        if (c19oj == null || !c19oj.LIZLLL) {
                            break;
                        }
                    }
                    z = true;
                }
                this.a.x.set(z);
            }
        };
        this.E = new Runnable() { // from class: X.19OH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                Aweme aweme;
                String string;
                AwemeRawAd awemeRawAdLIZIZ;
                if (this.a.w.get()) {
                    return;
                }
                Aweme aweme2 = this.a.A;
                if ((aweme2 != null && aweme2.isLive()) || ((aweme = this.a.A) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getGroupType() == AdGroupType.VIDEO_LIVE.getType())) {
                    string = this.a.LJIILIIL().getResources().getString(R.string.__res_0x7f1126a8);
                } else {
                    string = this.a.LJIILIIL().getResources().getString(R.string.__res_0x7f1126a9);
                }
                Intrinsics.checkNotNull(string);
                C1354530lFA c1354530lFALJIILL = this.a.LJIILL();
                SpannableStringBuilder spannableStringBuilderLJIJ = this.a.LJIJ(12, string);
                DrawRewardDelegateV3 drawRewardDelegateV3 = this.a;
                String string2 = drawRewardDelegateV3.LJIILIIL().getString(R.string.__res_0x7f1126a7);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                c1354530lFALJIILL.Yk1(new C1355570lGq(spannableStringBuilderLJIJ, drawRewardDelegateV3.LJIJ(12, string2), 1));
            }
        };
        this.F = UIUtils.dip2Px(LJIILIIL(), (UIUtils.px2dip(LJIILIIL(), UIUtils.getScreenWidth(LJIILIIL())) - 156.0f) - 16.0f);
        this.G = UIUtils.dip2Px(LJIILIIL(), 118.0f);
        this.H = new JsEventSubscriber() { // from class: X.19OG
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Long creativeId;
                int i;
                AwemeRawAd awemeRawAdLIZIZ;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                DrawRewardDelegateV3 drawRewardDelegateV3 = this.a;
                Map<Long, DrawTaskData> map = drawRewardDelegateV3.b.LIZIZ;
                Aweme aweme = drawRewardDelegateV3.A;
                if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                    creativeId = awemeRawAdLIZIZ.getCreativeId();
                } else {
                    creativeId = null;
                }
                DrawTaskData drawTaskData = map.get(creativeId);
                if (drawTaskData != null) {
                    drawTaskData.setCompleted(true);
                }
                XReadableMap params = jsEvent.getParams();
                if (params != null && (i = params.getInt("amount")) > 0) {
                    ((C1354500lF7) this.a.g.getValue()).a.postValue(new C1355580lGr(false, this.a.l, i));
                    this.a.l += i;
                    C19AI.LIZIZ();
                }
            }
        };
    }
}
