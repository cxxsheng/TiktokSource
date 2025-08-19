package com.bytedance.android.window.shop.home.presenter;

import X.AbstractC609590Noo;
import X.C605410Ni4;
import X.C606390Nje;
import X.C607230Nl0;
import X.C607960NmB;
import X.C609560Nol;
import X.C609960NpP;
import X.C610020NpV;
import X.C610750Nqg;
import X.C610850Nqq;
import X.C610880Nqt;
import X.C610890Nqu;
import Y.AConsumerS101S0100000_14;
import Y.AObjectS152S0100000_14;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.bytedance.android.window.shop.home.ECWindowDialogFragment;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.presenter.ECWindowHybridSubTabsPresenter;
import com.bytedance.android.window.shop.home.tab.WindowTabEventReporter;
import com.bytedance.android.window.shop.home.tab.WindowTabH5Fragment;
import com.bytedance.android.window.shop.home.tab.WindowTabHybridFragment;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.dto.WindowCategoryConfigDTO;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.ClickSeparatedTabSelectListener;
import com.bytedance.android.window.shop.widget.ECWindowTabLayout;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS139S1100000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowHybridSubTabsPresenter extends AbstractC609590Noo implements ByteXGenericLifecycleObserver {
    public List<C610750Nqg> k;

    /* renamed from: m, reason: collision with root package name */
    public final C610880Nqt f7331m;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 669));
    public final Map<String, String> i = new LinkedHashMap();
    public final Map<String, String> j = new LinkedHashMap();
    public final C607960NmB l = new C607960NmB();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    public final ECWindowTabLayout p0() {
        return (ECWindowTabLayout) this.h.getValue();
    }

    public ECWindowHybridSubTabsPresenter() {
        Float fValueOf = Float.valueOf(0.0f);
        this.f7331m = new C610880Nqt(fValueOf, fValueOf, fValueOf, 0, 0, 0);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        a0().r = SystemClock.elapsedRealtime();
        BtmSDK.INSTANCE.setBcmPageParams(PageFinder.via(getView()), BcmParams.Companion.fromMap(MapsKt__MapsKt.mapOf(TuplesKt.to("entrance_location", a0().i.getEntranceLocation()), TuplesKt.to("author_id", a0().i.getAuthorId()))), false);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Integer numValueOf;
        this.l.LIZIZ();
        if (a0().i.getTargetLayoutType() == null) {
            String currentUserId = ECUserService.INSTANCE.getCurrentUserId();
            String secAuthorId = a0().i.getSecAuthorId();
            WindowLayoutType windowLayoutType = a0().g.LIZIZ;
            if (windowLayoutType != null) {
                numValueOf = Integer.valueOf(windowLayoutType.getType());
            } else {
                numValueOf = null;
            }
            Disposable disposableSubscribe = C610850Nqq.LIZ(new C610890Nqu(currentUserId, secAuthorId, numValueOf)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(211), 89), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(212), 89));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            DisposableScopeKt.addTo(disposableSubscribe, a0());
        }
        super.onUnBind();
    }

    public final String o0(ECTabLayout.Tab tab) {
        if (tab == null) {
            return null;
        }
        return (String) ((LinkedHashMap) this.i).get(String.valueOf(tab.getText()));
    }

    public final Integer m0(String str) {
        List<C610750Nqg> list = this.k;
        if (list != null) {
            Iterator<C610750Nqg> it = list.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().LIZIZ(), str)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            return Integer.valueOf(i);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        d0().getLifecycle().addObserver(this);
        C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
        if (((Boolean) WindowConstDef.LJIILJJIL.getValue()).booleanValue()) {
            String strTakeIfNotBlank = StringUtilsKt.takeIfNotBlank(a0().i.getTargetCategory());
            if (strTakeIfNotBlank == null) {
                strTakeIfNotBlank = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            p0().setVisibility(4);
            q0(null, CollectionsKt__CollectionsJVMKt.listOf(new C610750Nqg("", strTakeIfNotBlank, null, null, null, null, null, null, null, null, null)), true);
        }
        a0().g.LIZLLL.LIZIZ(d0(), new AObjectS152S0100000_14(this, 300), true);
        a0().b.LIZIZ("current_category_id", new ALambdaS898S0100000_14(this, 436));
        a0().b.LIZIZ("follow_status", new ALambdaS898S0100000_14(this, 437));
    }

    public final long n0(String str, String str2) {
        a0().il1();
        return C609960NpP.LIZIZ(a0().i.getLifecycleMonitorId(), Intrinsics.areEqual(str, str2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q0(String str, List list, final boolean z) {
        final FragmentManager supportFragmentManager;
        String str2;
        if (list == null || list.isEmpty()) {
            list = CollectionsKt__CollectionsJVMKt.listOf(new C610750Nqg("全部商品", GeckoXAdapter.INVALID_BUCKET_ID, null, null, null, null, null, null, null, null, null));
        }
        final ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C610750Nqg) obj).LIZIZ() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String strLIZIZ = ((C610750Nqg) it.next()).LIZIZ();
            if (strLIZIZ != null) {
                arrayList2.add(strLIZIZ);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (((C610750Nqg) obj2).LIZJ() != null) {
                arrayList3.add(obj2);
            }
        }
        final ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            String strLIZJ = ((C610750Nqg) it2.next()).LIZJ();
            if (strLIZJ != null) {
                arrayList4.add(strLIZJ);
            }
        }
        Iterator it3 = arrayList2.iterator();
        int i = 0;
        while (it3.hasNext()) {
            Object next = it3.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (i >= arrayList4.size()) {
                return;
            }
            this.i.put(arrayList4.get(i), next);
            i = i2;
        }
        int i3 = 0;
        for (Object obj3 : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C610750Nqg c610750Nqg = (C610750Nqg) obj3;
            if (c610750Nqg.LJI() != null) {
                this.j.put(c610750Nqg.LIZJ(), c610750Nqg.LJI());
            }
            i3 = i4;
        }
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g6l);
        Fragment fragmentUniqueFragment = ECQuickUtilKt.uniqueFragment(getQContext(), ECWindowDialogFragment.class);
        if (fragmentUniqueFragment == null || (supportFragmentManager = fragmentUniqueFragment.getChildFragmentManager()) == null) {
            QContext qContext = getQContext();
            FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
            if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                fragmentActivityFindFragmentActivity = qContext.activity();
            }
            supportFragmentManager = fragmentActivityFindFragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        }
        Intrinsics.checkNotNull(viewPager);
        if (!supportFragmentManager.isDestroyed()) {
            if (ECAppInfoService.INSTANCE.isSaas()) {
                final ALambdaS139S1100000_14 aLambdaS139S1100000_14 = new ALambdaS139S1100000_14(this, str, 10);
                viewPager.setAdapter(new FragmentPagerAdapter(this, arrayList, arrayList4, supportFragmentManager, aLambdaS139S1100000_14, z) { // from class: X.0Nqo
                    public final List<C610750Nqg> a;
                    public final List<CharSequence> b;
                    public final Function1<String, Long> c;
                    public final boolean d;
                    public final /* synthetic */ ECWindowHybridSubTabsPresenter e;

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final int getCount() {
                        return this.a.size();
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final CharSequence getPageTitle(int i5) {
                        return this.b.get(i5);
                    }

                    @Override // androidx.fragment.app.FragmentPagerAdapter
                    public final Fragment getItem(int i5) {
                        Integer numLIZ;
                        C610750Nqg c610750Nqg2 = this.a.get(i5);
                        ECWindowHybridSubTabsPresenter eCWindowHybridSubTabsPresenter = this.e;
                        WindowCategoryConfigDTO windowCategoryConfigDTOLIZ = c610750Nqg2.LIZ();
                        if (windowCategoryConfigDTOLIZ != null) {
                            numLIZ = windowCategoryConfigDTOLIZ.LIZ();
                        } else {
                            numLIZ = null;
                        }
                        Function1<String, Long> function1 = this.c;
                        String strLIZIZ2 = c610750Nqg2.LIZIZ();
                        CharSequence charSequence = "";
                        if (strLIZIZ2 == null) {
                            strLIZIZ2 = "";
                        }
                        long jLongValue = function1.invoke(strLIZIZ2).longValue();
                        String strLIZIZ3 = c610750Nqg2.LIZIZ();
                        if (strLIZIZ3 == null) {
                            strLIZIZ3 = "";
                        }
                        List<CharSequence> list2 = this.b;
                        if (i5 >= 0 && i5 < list2.size()) {
                            charSequence = list2.get(i5);
                        }
                        String string = charSequence.toString();
                        boolean z2 = this.d;
                        eCWindowHybridSubTabsPresenter.getClass();
                        return ECWindowHybridSubTabsPresenter.k0(strLIZIZ3, jLongValue, z2, numLIZ, string);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(supportFragmentManager);
                        Intrinsics.checkNotNullParameter(arrayList, "categories");
                        Intrinsics.checkNotNullParameter(arrayList4, "tabNames");
                        Intrinsics.checkNotNullParameter(supportFragmentManager, "fragmentMgr");
                        Intrinsics.checkNotNullParameter(aLambdaS139S1100000_14, "lifecycleMonitorIdGenerator");
                        this.e = this;
                        this.a = arrayList;
                        this.b = arrayList4;
                        this.c = aLambdaS139S1100000_14;
                        this.d = z;
                    }
                });
            } else {
                final ALambdaS139S1100000_14 aLambdaS139S1100000_142 = new ALambdaS139S1100000_14(this, str, 11);
                viewPager.setAdapter(new FragmentPagerAdapter(this, arrayList, arrayList4, supportFragmentManager, aLambdaS139S1100000_142, z) { // from class: X.0Nqj
                    public final List<C610750Nqg> a;
                    public final List<CharSequence> b;
                    public final Function1<String, Long> c;
                    public final boolean d;
                    public final /* synthetic */ ECWindowHybridSubTabsPresenter e;

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final int getCount() {
                        return this.a.size();
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final CharSequence getPageTitle(int i5) {
                        return this.b.get(i5);
                    }

                    @Override // androidx.fragment.app.FragmentPagerAdapter
                    public final long getItemId(int i5) {
                        long size;
                        C320290CaG c320290CaG = C320290CaG.LIZ;
                        String strLIZIZ2 = this.a.get(i5).LIZIZ();
                        if (strLIZIZ2 == null) {
                            strLIZIZ2 = "";
                        }
                        synchronized (c320290CaG) {
                            Map<String, Long> map = C320290CaG.LIZIZ;
                            Long l = (Long) ((LinkedHashMap) map).get(strLIZIZ2);
                            if (l != null) {
                                size = l.longValue();
                            } else {
                                size = map.size() + 1;
                                map.put(strLIZIZ2, Long.valueOf(size));
                            }
                        }
                        return size;
                    }

                    @Override // androidx.fragment.app.FragmentPagerAdapter
                    public final Fragment getItem(int i5) {
                        Integer numLIZ;
                        C610750Nqg c610750Nqg2 = this.a.get(i5);
                        String strLIZIZ2 = c610750Nqg2.LIZIZ();
                        CharSequence charSequence = "";
                        if (strLIZIZ2 == null) {
                            strLIZIZ2 = "";
                        }
                        long jLongValue = this.c.invoke(strLIZIZ2).longValue();
                        C609560Nol c609560NolLIZ = C609960NpP.LIZ(jLongValue);
                        if (c609560NolLIZ != null) {
                            c609560NolLIZ.LJII();
                        }
                        ECWindowHybridSubTabsPresenter eCWindowHybridSubTabsPresenter = this.e;
                        WindowCategoryConfigDTO windowCategoryConfigDTOLIZ = c610750Nqg2.LIZ();
                        if (windowCategoryConfigDTOLIZ != null) {
                            numLIZ = windowCategoryConfigDTOLIZ.LIZ();
                        } else {
                            numLIZ = null;
                        }
                        List<CharSequence> list2 = this.b;
                        if (i5 >= 0 && i5 < list2.size()) {
                            charSequence = list2.get(i5);
                        }
                        String string = charSequence.toString();
                        boolean z2 = this.d;
                        eCWindowHybridSubTabsPresenter.getClass();
                        return ECWindowHybridSubTabsPresenter.k0(strLIZIZ2, jLongValue, z2, numLIZ, string);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(supportFragmentManager, 1);
                        Intrinsics.checkNotNullParameter(arrayList, "categories");
                        Intrinsics.checkNotNullParameter(arrayList4, "tabNames");
                        Intrinsics.checkNotNullParameter(supportFragmentManager, "fragmentMgr");
                        Intrinsics.checkNotNullParameter(aLambdaS139S1100000_142, "lifecycleMonitorIdGenerator");
                        this.e = this;
                        this.a = arrayList;
                        this.b = arrayList4;
                        this.c = aLambdaS139S1100000_142;
                        this.d = z;
                    }
                });
            }
            p0().setupWithViewPager(viewPager);
            p0().populateFromPagerAdapter();
            C606390Nje c606390NjeLIZ = C607230Nl0.LIZ(str, arrayList);
            if (c606390NjeLIZ != null) {
                p0().LIZIZ(c606390NjeLIZ);
            }
        }
        if (!z) {
            p0().addOnTabSelectedListener(new ClickSeparatedTabSelectListener() { // from class: X.0Nqm
                @Override // com.bytedance.android.window.shop.widget.ClickSeparatedTabSelectListener
                public final void LIZ(ECTabLayout.Tab tab, ClickSeparatedTabSelectListener.ActionType actionType) {
                    String strO0;
                    Intrinsics.checkNotNullParameter(actionType, "actionType");
                    if (tab == null || (strO0 = this.b.o0(tab)) == null) {
                        return;
                    }
                    WindowTabEventReporter.LJ(this.b.getView(), this.b.a0(), this.b.a0().i, strO0, this.b.m0(strO0), actionType);
                    Function1<? super AbstractC281970Aue, Boolean> function1 = this.b.a0().Q;
                    if (function1 != null) {
                        function1.invoke(new C282030Auk(strO0));
                    }
                }

                @Override // com.bytedance.android.window.shop.widget.ClickSeparatedTabSelectListener
                public final void LIZIZ(ECTabLayout.Tab tab, ClickSeparatedTabSelectListener.ActionType actionType) {
                    String strO0;
                    Intrinsics.checkNotNullParameter(actionType, "actionType");
                    if (tab == null || (strO0 = this.b.o0(tab)) == null) {
                        return;
                    }
                    if (actionType == ClickSeparatedTabSelectListener.ActionType.CLICK) {
                        ECWindowViewModel reporter = this.b.a0();
                        ECWindowParam shopParam = this.b.a0().i;
                        Integer numM0 = this.b.m0(strO0);
                        Intrinsics.checkNotNullParameter(reporter, "reporter");
                        Intrinsics.checkNotNullParameter(shopParam, "shopParam");
                        reporter.doEventAction("store_lift_click", WindowTabEventReporter.LIZJ(shopParam, strO0, numM0), new Pair[0]);
                    }
                    ECALogService eCALogService = ECALogService.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onTabSelected]tabId:");
                    sb.append(strO0);
                    eCALogService.logINFO("WINDOW", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[onTabSelected]secAuthorId:");
                    sb2.append(this.b.a0().i.getSecAuthorId());
                    eCALogService.logINFO("WINDOW", StringBuilderCache.release(sb2));
                }
            });
            p0().addOnTabSelectedListener(new ECTabLayout.OnTabSelectedListener() { // from class: X.0Nqh
                @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
                public final void onTabReselected(ECTabLayout.Tab tab) {
                }

                @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
                public final /* synthetic */ void onTabSelected(ECTabLayout.Tab tab, boolean z2) {
                    ECTabLayout.BaseOnTabSelectedListener.CC.$default$onTabSelected(this, tab, z2);
                }

                @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
                public final void onTabUnselected(ECTabLayout.Tab tab) {
                }

                @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
                public final void onTabSelected(ECTabLayout.Tab tab) {
                    ECTabLayout.TabView tabView;
                    int iLIZJ;
                    if (this.a.a0().il1() && !this.a.a0().jl1()) {
                        return;
                    }
                    Object obj4 = null;
                    if (tab != null) {
                        tabView = tab.view;
                    } else {
                        tabView = null;
                    }
                    Intrinsics.checkNotNull(tabView, "null cannot be cast to non-null type android.view.View");
                    Object tag = tabView.getTag();
                    if (tag instanceof ClickSeparatedTabSelectListener.ActionType) {
                        obj4 = tag;
                    }
                    if (obj4 == ClickSeparatedTabSelectListener.ActionType.NONE) {
                        return;
                    }
                    if (this.a.o0(tab) != null) {
                        this.a.a0().A.LIZ(TuplesKt.to(0, 0));
                    }
                    String str3 = (String) ((LinkedHashMap) this.a.j).get(String.valueOf(tab.getText()));
                    ECColorUtils.INSTANCE.getClass();
                    Integer numLIZIZ = ECColorUtils.LIZIZ(str3);
                    if (numLIZIZ != null) {
                        iLIZJ = numLIZIZ.intValue();
                    } else {
                        iLIZJ = C612510NtW.LIZJ(R.color.__res_0x7f060b3d, this.a.getQContext().context());
                    }
                    this.a.p0().setSelectedTabIndicatorColor(iLIZJ);
                }
            });
            Iterator it4 = arrayList2.iterator();
            int i5 = 0;
            while (true) {
                if (it4.hasNext()) {
                    if (Intrinsics.areEqual(str, it4.next())) {
                        break;
                    } else {
                        i5++;
                    }
                } else {
                    i5 = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i5);
            if (numValueOf.intValue() >= 0) {
                if (numValueOf.intValue() != 0) {
                    ECTabLayout.Tab tabAt = p0().getTabAt(numValueOf.intValue());
                    if (tabAt != null) {
                        ECTabLayout.TabView tabView = tabAt.view;
                        Intrinsics.checkNotNull(tabView, "null cannot be cast to non-null type android.view.View");
                        tabView.setTag(ClickSeparatedTabSelectListener.ActionType.NONE);
                        tabAt.select();
                    }
                }
                str2 = (String) CollectionsKt___CollectionsKt.getOrNull(arrayList2, numValueOf.intValue());
            } else {
                str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
            }
            if (str2 != null && Intrinsics.areEqual(str2, CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2))) {
                WindowTabEventReporter.LJ(getView(), a0(), a0().i, str2, m0(str2), null);
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                String str3 = (String) it5.next();
                WindowTabEventReporter.LJI(getView(), a0(), a0().i, str3, m0(str3));
            }
        }
    }

    public static Fragment k0(String categoryId, long j, boolean z, Integer num, String categoryName) {
        if (num != null && num.intValue() == 1) {
            return C610020NpV.LIZ(j, categoryId, categoryName);
        }
        if (num != null && num.intValue() == 2) {
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            Intrinsics.checkNotNullParameter(categoryName, "categoryName");
            WindowTabH5Fragment windowTabH5Fragment = new WindowTabH5Fragment();
            Bundle bundle = new Bundle();
            bundle.putString("window_tab_category_id", categoryId);
            bundle.putString("window_tab_category_name", categoryName);
            bundle.putLong("lifecycleMonitorId", j);
            windowTabH5Fragment.setArguments(bundle);
            return windowTabH5Fragment;
        }
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        C609560Nol c609560NolLIZ = C609960NpP.LIZ(j);
        if (c609560NolLIZ != null) {
            c609560NolLIZ.LJII();
        }
        WindowTabHybridFragment windowTabHybridFragment = new WindowTabHybridFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putString("window_tab_category_id", categoryId);
        bundle2.putString("window_tab_category_name", categoryName);
        bundle2.putLong("lifecycleMonitorId", j);
        windowTabHybridFragment.setArguments(bundle2);
        windowTabHybridFragment.c = z;
        return windowTabHybridFragment;
    }
}
