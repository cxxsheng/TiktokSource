package com.ss.android.ugc.aweme.discover.commodity.topsection;

import X.C1178380gf3;
import X.C1182980gmT;
import X.C1183050gma;
import X.C1184360goh;
import X.C1187770guC;
import X.C1188040gud;
import X.C891130Yqq;
import X.InterfaceC881890Ybw;
import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class HybridTopSectionManager extends ViewModel implements InterfaceC881890Ybw, ByteXGenericLifecycleObserver {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f9397m = 0;
    public SearchGridCommodityFragment a;
    public SearchResultParam b;
    public List<SearchAggregateCommodity> c;
    public AsyncVhManager<SearchAggregateCommodity> d;
    public Function1<? super SearchAggregateCommodity, Integer> e;
    public AppBarLayout f;
    public LinearLayout g;
    public ViewGroup h;
    public ViewGroup i;
    public ECSearchHybridFilterCard j;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(209));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(208));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onFragmentDestroy();
        }
    }

    @Override // X.InterfaceC881890Ybw
    public final LinearLayout kJ0() {
        return this.g;
    }

    @Override // X.InterfaceC881890Ybw
    public final AppBarLayout pQ() {
        return this.f;
    }

    @Override // X.InterfaceC881890Ybw
    public final ViewGroup wv() {
        return this.h;
    }

    @Override // X.InterfaceC881890Ybw
    public final boolean rv0() {
        LinearLayout linearLayout = this.g;
        if (linearLayout == null || linearLayout.getChildCount() <= 0) {
            return false;
        }
        return true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onFragmentDestroy() {
        ((C891130Yqq) this.k.getValue()).LIZ.clear();
        this.a = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.d = null;
        this.c = null;
    }

    public final void Zk1() {
        C1183050gma c1183050gma;
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            AppBarLayout appBarLayout = this.f;
            if (appBarLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(appBarLayout, linearLayout);
            }
        }
        ECSearchHybridFilterCard eCSearchHybridFilterCard = this.j;
        if (eCSearchHybridFilterCard != null) {
            C1188040gud c1188040gud = eCSearchHybridFilterCard.LIZ;
            if (c1188040gud != null) {
                c1188040gud.LJJIJIIJI(false);
            }
            C1188040gud c1188040gud2 = eCSearchHybridFilterCard.LIZ;
            if (c1188040gud2 != null) {
                c1188040gud2.LJJII();
            }
        }
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchGridCommodityFragment searchGridCommodityFragment = this.a;
        if (searchGridCommodityFragment != null) {
            c1183050gma = searchGridCommodityFragment.o;
        } else {
            c1183050gma = null;
        }
        SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(c1183050gma);
        searchResultShowEventLJIIIZ.getClass();
        if (!Intrinsics.areEqual(searchResultShowEventLJIIIZ, C1178380gf3.LIZIZ)) {
            searchResultShowEventLJIIIZ.LJIL = false;
        }
    }

    public final void Yk1() {
        Context context;
        ViewGroup viewGroup;
        SearchGridCommodityFragment searchGridCommodityFragment = this.a;
        if (searchGridCommodityFragment != null && (context = searchGridCommodityFragment.getContext()) != null) {
            LinearLayout linearLayout = this.g;
            if (linearLayout == null) {
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setId(R.id.g_z_res_0x7f0a3340);
                SceneContextHookUtil.setViewInvokePoint(linearLayout2, "com.ss.android.ugc.aweme.discover.commodity.topsection.HybridTopSectionManager.addHeadCardSection()");
                linearLayout2.setOrientation(1);
                linearLayout2.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                this.g = linearLayout2;
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            }
            LinearLayout linearLayout3 = this.g;
            if (linearLayout3 != null) {
                AppBarLayout appBarLayout = this.f;
                if (appBarLayout != null && appBarLayout.indexOfChild(linearLayout3) == -1) {
                    ViewParent parent = linearLayout3.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, linearLayout3);
                    }
                    AppBarLayout appBarLayout2 = this.f;
                    if (appBarLayout2 != null) {
                        LinearLayout linearLayout4 = this.g;
                        AppBarLayout.LayoutParams layoutParams = new AppBarLayout.LayoutParams(-1, -2);
                        layoutParams.setScrollFlags(1);
                        appBarLayout2.addView(linearLayout4, 1, layoutParams);
                    }
                }
                LinearLayout linearLayout5 = this.g;
                if (linearLayout5 != null) {
                    linearLayout5.setVisibility(8);
                }
            }
        }
    }

    public final void bl1(SearchAggregateCommodity searchAggregateCommodity) {
        ViewGroup viewGroup;
        Object obj;
        SearchGridCommodityFragment searchGridCommodityFragment;
        ViewGroup viewGroup2 = this.h;
        if (viewGroup2 == null || (viewGroup = this.i) == null) {
            return;
        }
        if (this.j == null && (searchGridCommodityFragment = this.a) != null) {
            this.j = C1184360goh.LIZ(searchGridCommodityFragment, viewGroup2, viewGroup);
        }
        SearchGridCommodityFragment searchGridCommodityFragment2 = this.a;
        ItemMobParam itemMobParam = null;
        if (searchGridCommodityFragment2 != null) {
            HashMap<Class<?>, Object> map = C1187770guC.LIZIZ(searchGridCommodityFragment2).o;
            if (map != null) {
                obj = map.get(ItemMobParam.class);
            } else {
                obj = null;
            }
            if (obj instanceof ItemMobParam) {
                itemMobParam = (ItemMobParam) obj;
            }
        }
        ECSearchHybridFilterCard eCSearchHybridFilterCard = this.j;
        if (eCSearchHybridFilterCard != null) {
            eCSearchHybridFilterCard.LIZ(searchAggregateCommodity, itemMobParam);
        }
        ECSearchHybridFilterCard eCSearchHybridFilterCard2 = this.j;
        if (eCSearchHybridFilterCard2 != null) {
            boolean hasSideBar = searchAggregateCommodity.getHasSideBar();
            C1188040gud c1188040gud = eCSearchHybridFilterCard2.LIZ;
            if (c1188040gud != null) {
                c1188040gud.LJJIJIIJI(hasSideBar);
            }
        }
    }

    @Override // X.InterfaceC881890Ybw
    public final void NJ(List<SearchAggregateCommodity> list) {
        Object next;
        Object next2;
        SearchGridCommodityFragment searchGridCommodityFragment;
        ViewGroup viewGroup;
        Integer resultType;
        Integer resultType2;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) next;
                Integer resultType3 = searchAggregateCommodity.getResultType();
                if ((resultType3 != null && resultType3.intValue() == 22) || ((resultType2 = searchAggregateCommodity.getResultType()) != null && resultType2.intValue() == 9999)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SearchAggregateCommodity searchAggregateCommodity2 = (SearchAggregateCommodity) next;
        if (searchAggregateCommodity2 == null) {
            return;
        }
        List<SearchAggregateCommodity> list2 = this.c;
        if (list2 == null || list2.size() <= 0) {
            this.c = list;
        }
        List<SearchAggregateCommodity> list3 = this.c;
        if (list3 != null) {
            Iterator<T> it2 = list3.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    SearchAggregateCommodity searchAggregateCommodity3 = (SearchAggregateCommodity) next2;
                    Integer resultType4 = searchAggregateCommodity3.getResultType();
                    if ((resultType4 != null && resultType4.intValue() == 22) || ((resultType = searchAggregateCommodity3.getResultType()) != null && resultType.intValue() == 9999)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            SearchAggregateCommodity searchAggregateCommodity4 = (SearchAggregateCommodity) next2;
            if (searchAggregateCommodity4 != null) {
                searchAggregateCommodity4.setPreBindData(searchAggregateCommodity2.isPreBindData());
                searchAggregateCommodity4.setSelectInfo(searchAggregateCommodity2.getSelectInfo());
                if (this.j == null && (searchGridCommodityFragment = this.a) != null) {
                    ViewGroup viewGroup2 = this.h;
                    if (viewGroup2 == null || (viewGroup = this.i) == null) {
                        return;
                    } else {
                        this.j = C1184360goh.LIZ(searchGridCommodityFragment, viewGroup2, viewGroup);
                    }
                }
                ECSearchHybridFilterCard eCSearchHybridFilterCard = this.j;
                if (eCSearchHybridFilterCard != null) {
                    eCSearchHybridFilterCard.LIZ(searchAggregateCommodity4, null);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0146  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [X.0XvS, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r7v8, types: [T, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(java.util.List r25, java.lang.String r26, com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityCardParam r27, kotlin.jvm.functions.Function2 r28) {
        /*
            Method dump skipped, instructions count: 938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.topsection.HybridTopSectionManager.al1(java.util.List, java.lang.String, com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityCardParam, kotlin.jvm.functions.Function2):void");
    }
}
