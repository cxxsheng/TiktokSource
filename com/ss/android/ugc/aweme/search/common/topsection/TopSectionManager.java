package com.ss.android.ugc.aweme.search.common.topsection;

import X.C1183440gnD;
import X.C1184340gof;
import X.C1187770guC;
import X.C1188040gud;
import X.C890440Ypj;
import X.C891130Yqq;
import X.InterfaceC881890Ybw;
import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class TopSectionManager extends C1183440gnD implements InterfaceC881890Ybw, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int p = 0;
    public Fragment b;
    public ECSearchParam c;
    public C890440Ypj d;
    public List<SearchAggregateCommodity> e;
    public AsyncVhManager<SearchAggregateCommodity> f;
    public Function1<? super SearchAggregateCommodity, Integer> g;
    public AppBarLayout h;
    public LinearLayout i;
    public ViewGroup j;
    public ViewGroup k;
    public ECSearchFilterCard l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12077m;
    public ECSearchBizScene n;
    public final Lazy o;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onFragmentDestroy();
        }
    }

    @Override // X.InterfaceC881890Ybw
    public final LinearLayout kJ0() {
        return this.i;
    }

    @Override // X.InterfaceC881890Ybw
    public final AppBarLayout pQ() {
        return this.h;
    }

    @Override // X.InterfaceC881890Ybw
    public final ViewGroup wv() {
        return this.j;
    }

    @Override // X.InterfaceC881890Ybw
    public final boolean rv0() {
        LinearLayout linearLayout = this.i;
        if (linearLayout == null || linearLayout.getChildCount() <= 0) {
            return false;
        }
        return true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onFragmentDestroy() {
        ((C891130Yqq) this.f12077m.getValue()).LIZ.clear();
        this.b = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.f = null;
        this.e = null;
    }

    public TopSectionManager() {
        super(0);
        this.f12077m = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(477));
        this.n = ECSearchBizScene.EC_SEARCH;
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(476));
    }

    public final void Yk1() {
        Context context;
        AppBarLayout appBarLayout;
        ViewGroup viewGroup;
        Fragment fragment = this.b;
        if (fragment != null && (context = fragment.getContext()) != null) {
            LinearLayout linearLayout = this.i;
            if (linearLayout == null) {
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setId(R.id.g_z_res_0x7f0a3340);
                SceneContextHookUtil.setViewInvokePoint(linearLayout2, "com.ss.android.ugc.aweme.search.common.topsection.TopSectionManager.addHeadCardSection()");
                linearLayout2.setOrientation(1);
                linearLayout2.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                this.i = linearLayout2;
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            }
            LinearLayout linearLayout3 = this.i;
            if (linearLayout3 != null) {
                AppBarLayout appBarLayout2 = this.h;
                if (appBarLayout2 != null && appBarLayout2.indexOfChild(linearLayout3) == -1) {
                    ViewParent parent = linearLayout3.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, linearLayout3);
                    }
                    AppBarLayout appBarLayout3 = this.h;
                    if (appBarLayout3 != null && appBarLayout3.getChildCount() >= 1 && (appBarLayout = this.h) != null) {
                        LinearLayout linearLayout4 = this.i;
                        AppBarLayout.LayoutParams layoutParams = new AppBarLayout.LayoutParams(-1, -2);
                        layoutParams.setScrollFlags(1);
                        appBarLayout.addView(linearLayout4, 1, layoutParams);
                    }
                }
                LinearLayout linearLayout5 = this.i;
                if (linearLayout5 != null) {
                    linearLayout5.setVisibility(8);
                }
            }
        }
    }

    public final void al1(SearchAggregateCommodity searchAggregateCommodity) {
        ViewGroup viewGroup;
        Object obj;
        Fragment fragment;
        ViewGroup viewGroup2 = this.j;
        if (viewGroup2 == null || (viewGroup = this.k) == null) {
            return;
        }
        if (this.l == null && (fragment = this.b) != null) {
            this.l = C1184340gof.LIZ(fragment, viewGroup2, viewGroup, 16);
        }
        Fragment fragment2 = this.b;
        ItemMobParam itemMobParam = null;
        if (fragment2 != null) {
            HashMap<Class<?>, Object> map = C1187770guC.LIZIZ(fragment2).o;
            if (map != null) {
                obj = map.get(ItemMobParam.class);
            } else {
                obj = null;
            }
            if (obj instanceof ItemMobParam) {
                itemMobParam = (ItemMobParam) obj;
            }
        }
        ECSearchFilterCard eCSearchFilterCard = this.l;
        if (eCSearchFilterCard != null) {
            eCSearchFilterCard.LIZ(searchAggregateCommodity, itemMobParam);
        }
        ECSearchFilterCard eCSearchFilterCard2 = this.l;
        if (eCSearchFilterCard2 != null) {
            boolean hasSideBar = searchAggregateCommodity.getHasSideBar();
            C1188040gud c1188040gud = eCSearchFilterCard2.LIZ;
            if (c1188040gud != null) {
                c1188040gud.LJJIJIIJI(hasSideBar);
            }
        }
    }

    @Override // X.InterfaceC881890Ybw
    public final void NJ(List<SearchAggregateCommodity> list) {
        Object next;
        Object next2;
        Fragment fragment;
        ViewGroup viewGroup;
        Integer num;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                Integer resultType = ((SearchAggregateCommodity) next).getResultType();
                if (resultType != null && resultType.intValue() == 22) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) next;
        if (searchAggregateCommodity == null) {
            return;
        }
        List<SearchAggregateCommodity> list2 = this.e;
        if (list2 == null || list2.size() <= 0) {
            this.e = list;
        }
        List<SearchAggregateCommodity> list3 = this.e;
        if (list3 != null) {
            Iterator<T> it2 = list3.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    Integer resultType2 = ((SearchAggregateCommodity) next2).getResultType();
                    if (resultType2 != null && resultType2.intValue() == 22) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            SearchAggregateCommodity searchAggregateCommodity2 = (SearchAggregateCommodity) next2;
            if (searchAggregateCommodity2 != null) {
                searchAggregateCommodity2.setPreBindData(searchAggregateCommodity.isPreBindData());
                searchAggregateCommodity2.setSelectInfo(searchAggregateCommodity.getSelectInfo());
                if (this.l == null && (fragment = this.b) != null) {
                    ViewGroup viewGroup2 = this.j;
                    if (viewGroup2 == null || (viewGroup = this.k) == null) {
                        return;
                    }
                    if (this.n == ECSearchBizScene.EC_SEARCH) {
                        num = 16;
                    } else {
                        num = null;
                    }
                    this.l = C1184340gof.LIZ(fragment, viewGroup2, viewGroup, num);
                }
                ECSearchFilterCard eCSearchFilterCard = this.l;
                if (eCSearchFilterCard != null) {
                    eCSearchFilterCard.LIZ(searchAggregateCommodity2, null);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0105  */
    /* JADX WARN: Type inference failed for: r0v65, types: [com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch] */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v9, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1(java.util.List r15, kotlin.jvm.functions.Function3 r16, com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam r17) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.topsection.TopSectionManager.Zk1(java.util.List, kotlin.jvm.functions.Function3, com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam):void");
    }
}
