package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component;

import X.C039G;
import X.C0N6A;
import X.C0N6B;
import X.C0N80;
import X.C0N83;
import X.C0N8G;
import X.C0N8I;
import X.C0N8J;
import X.C0O4K;
import X.C508820Jqf;
import X.C585360Mqp;
import X.C592960N7j;
import X.C593080N7v;
import X.C593110N7y;
import X.InterfaceC593120N7z;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.mall.categorytab.ability.EnterPageType;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFViewPagerComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.viewpager.RecycleLazyViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class MCTFViewPagerComponent extends MallBaseViewComponent<C592960N7j, MCTFMiddleware> implements C0N6B, ViewPager.OnPageChangeListener {
    public static final /* synthetic */ Collection j;
    public RecycleLazyViewPager d;
    public Integer e;
    public EnterPageType f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 874));
    public final C593110N7y h = new DataSetObserver() { // from class: X.0N7y
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.database.DataSetObserver
        public final void onChanged() {
            final MCTFViewPagerComponent mCTFViewPagerComponent;
            RecycleLazyViewPager recycleLazyViewPager;
            final List<MallCategoryTab> list = ((MCTFMiddleware) this.LIZ.LIZLLL()).LJII.LIZ;
            if (list != null && !list.isEmpty() && (recycleLazyViewPager = (mCTFViewPagerComponent = this.LIZ).d) != null) {
                TimonTransmit.android_view_View_post(recycleLazyViewPager, new Runnable() { // from class: X.0N7x
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public final void run() {
                        MCTFViewPagerComponent mCTFViewPagerComponent2 = mCTFViewPagerComponent;
                        try {
                            mCTFViewPagerComponent2.LJFF().LJJIJIIJIL(list, true, true);
                            ((MCTFMiddleware) mCTFViewPagerComponent2.LIZLLL()).LJI = true;
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.com3.MCTFViewPagerComponent$tabDataObserver$1$onChanged$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                            Result.m1866constructorimpl(ResultKt.createFailure(e));
                        }
                    }
                });
            }
        }
    };
    public final List<C0N80> i = new ArrayList();

    static {
        ArrayList arrayList = new ArrayList(3);
        j = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MCTFViewPagerComponent";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public final C0N8J LJFF() {
        return (C0N8J) this.g.getValue();
    }

    @Override // X.C0N6B
    public final void cB() {
        RecycleLazyViewPager recycleLazyViewPager = this.d;
        if (recycleLazyViewPager != null) {
            TimonTransmit.android_view_View_post(recycleLazyViewPager, new Runnable() { // from class: X.0N7w
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    MCTFViewPagerComponent mCTFViewPagerComponent = this.a;
                    try {
                        ((MCTFMiddleware) mCTFViewPagerComponent.LIZLLL()).LJI = false;
                        C0N8J c0n8jLJFF = mCTFViewPagerComponent.LJFF();
                        List<MallCategoryTab> list = C0N81.LIZ;
                        c0n8jLJFF.LJJIJIIJIL(C0N81.LIZ, false, false);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.com3.MCTFViewPagerComponent$removeAllPageButHome$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                        Result.m1866constructorimpl(ResultKt.createFailure(e));
                    }
                }
            });
        }
    }

    @Override // X.C0N6B
    public final Integer tn() {
        RecycleLazyViewPager recycleLazyViewPager = this.d;
        if (recycleLazyViewPager != null) {
            return Integer.valueOf(recycleLazyViewPager.getCurrentItem());
        }
        return null;
    }

    @Override // X.C0N6B
    public final Fragment L() {
        Integer numValueOf;
        C0N8J c0n8jLJFF = LJFF();
        RecycleLazyViewPager recycleLazyViewPager = this.d;
        if (recycleLazyViewPager != null) {
            numValueOf = Integer.valueOf(recycleLazyViewPager.getCurrentItem());
        } else {
            numValueOf = null;
        }
        return c0n8jLJFF.LJJIII(numValueOf);
    }

    @Override // X.C0N6B
    public final Fragment Wy() {
        InterfaceC593120N7z interfaceC593120N7z;
        ActivityResultCaller activityResultCallerL = L();
        if (!(activityResultCallerL instanceof InterfaceC593120N7z) || (interfaceC593120N7z = (InterfaceC593120N7z) activityResultCallerL) == null) {
            return null;
        }
        return interfaceC593120N7z.vs();
    }

    @Override // X.C0N6B
    public final MallCategoryTab je() {
        RecycleLazyViewPager recycleLazyViewPager = this.d;
        if (recycleLazyViewPager != null) {
            return LJFF().LJJIJ(recycleLazyViewPager.getCurrentItem());
        }
        return null;
    }

    @Override // X.C0N6B
    public final void addOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecycleLazyViewPager recycleLazyViewPager = this.d;
        if (recycleLazyViewPager != null) {
            recycleLazyViewPager.LIZJ(listener);
        }
    }

    @Override // X.C0N6B
    public final Fragment getFragment(int i) {
        return LJFF().LJJIII(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecycleLazyViewPager recycleLazyViewPager = (RecycleLazyViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.c8n);
        this.d = recycleLazyViewPager;
        return recycleLazyViewPager;
    }

    @Override // X.C0N6B
    public final Fragment LJLLL(String str) {
        C0N8J c0n8jLJFF = LJFF();
        c0n8jLJFF.getClass();
        try {
            return c0n8jLJFF.LJJIII(c0n8jLJFF.LJJIIZ(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.vie4.rec16", "gfr", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            Result.m1866constructorimpl(ResultKt.createFailure(e));
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        final int currentItem;
        if (i == 1) {
            final C0N6A c0n6a = ((MCTFMiddleware) LIZLLL()).LJIILL;
            RecycleLazyViewPager recycleLazyViewPager = this.d;
            if (recycleLazyViewPager != null) {
                currentItem = recycleLazyViewPager.getCurrentItem();
            } else {
                currentItem = 0;
            }
            c0n6a.LIZIZ.LJIIIZ.LIZ(new Runnable() { // from class: X.0N69
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    String tabId;
                    MallCategoryTab mallCategoryTab;
                    C0N6A c0n6a2 = c0n6a;
                    int i2 = currentItem;
                    try {
                        List<MallCategoryTab> list = c0n6a2.LIZIZ.LJII.LIZ;
                        if (list == null || (mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(list, i2)) == null || (tabId = mallCategoryTab.getTabId()) == null) {
                            tabId = "";
                        }
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("tab_id", tabId), TuplesKt.to("index", Integer.valueOf(i2)));
                        Map mapLIZ = c0n6a2.LIZ(i2);
                        if (mapLIZ != null) {
                            for (Map.Entry entry : mapLIZ.entrySet()) {
                                Object value = entry.getValue();
                                if (value != null) {
                                    mapMutableMapOf.put(entry.getKey(), value);
                                }
                            }
                        }
                        c0n6a2.LIZ.LIZ("mall_biz_multi_page_scroll", mapMutableMapOf, false);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.ev.ECategoryTabTracker$mallBizMultiPageScroll$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                        Result.m1866constructorimpl(ResultKt.createFailure(e));
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0019 A[PHI: r5
      0x0019: PHI (r5v6 java.lang.String) = (r5v0 java.lang.String), (r5v7 java.lang.String) binds: [B:10:0x0017, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(final int r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.viewpager.RecycleLazyViewPager r0 = r7.d
            if (r0 == 0) goto Lb5
            int r6 = r0.getCurrentItem()
        L8:
            com.bytedance.android.shopping.api.mall.model.MallCategoryTab r0 = r7.je()
            java.lang.String r4 = ""
            if (r0 == 0) goto L16
            java.lang.String r5 = r0.getTabId()
            if (r5 != 0) goto L19
        L16:
            r5 = r4
            if (r0 == 0) goto L20
        L19:
            java.lang.String r0 = r0.getName()
            if (r0 == 0) goto L20
            r4 = r0
        L20:
            X.0Mmt r0 = r7.LIZLLL()
            com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware r0 = (com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware) r0
            X.0N7R r0 = r0.LIZIZ
            X.0N68 r3 = r0.LIZ()
            if (r3 == 0) goto L59
            r0 = 3
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "tabOrder"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = "tabId"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r5)
            r0 = 1
            r2[r0] = r1
            java.lang.String r0 = "tabName"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r4)
            r0 = 2
            r2[r0] = r1
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
            java.lang.String r0 = "ec.event.mallSelectCategoryTab"
            r3.zK(r0, r1)
        L59:
            X.0NGJ r0 = X.C0NE6.d4
            r0.getClass()
            X.0NE6 r1 = X.C0NGJ.LIZ()
            if (r1 == 0) goto L6d
            boolean r0 = r1.yd1()
            if (r0 == 0) goto L6d
            r1.Kp()
        L6d:
            X.0N8J r0 = r7.LJFF()
            boolean r0 = r0.k
            if (r0 == 0) goto Lae
            com.bytedance.android.shopping.api.mall.categorytab.ability.EnterPageType r5 = com.bytedance.android.shopping.api.mall.categorytab.ability.EnterPageType.MALL_SLIDING_VIEW
        L77:
            java.lang.Integer r4 = r7.e
            if (r4 == 0) goto L9b
            X.0Mmt r0 = r7.LIZLLL()
            com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware r0 = (com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware) r0
            X.0N6A r3 = r0.LJIILL
            int r2 = r4.intValue()
            r3.getClass()
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware r0 = r3.LIZIZ
            X.0N7p r1 = r0.LJIIIZ
            X.0N7g r0 = new X.0N7g
            r0.<init>(r3, r2, r8, r5)
            r1.LIZ(r0)
        L9b:
            com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.viewpager.RecycleLazyViewPager r1 = r7.d
            if (r1 == 0) goto La7
            X.0N7q r0 = new X.0N7q
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        La7:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r7.e = r0
            return
        Lae:
            com.bytedance.android.shopping.api.mall.categorytab.ability.EnterPageType r5 = r7.f
            if (r5 != 0) goto L77
            com.bytedance.android.shopping.api.mall.categorytab.ability.EnterPageType r5 = com.bytedance.android.shopping.api.mall.categorytab.ability.EnterPageType.MALL_SLIDING_VIEW
            goto L77
        Lb5:
            r6 = -1
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFViewPagerComponent.onPageSelected(int):void");
    }

    @Override // X.C0N6B
    public final void Jj(EnterPageType enterPageType, String tabId) throws Resources.NotFoundException {
        int iIntValue;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(enterPageType, "enterPageType");
        Integer numLJJIIZ = LJFF().LJJIIZ(tabId);
        if (numLJJIIZ != null) {
            iIntValue = numLJJIIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Wu(iIntValue, enterPageType);
    }

    @Override // X.C0N6B
    public final void Wu(int i, EnterPageType enterPageType) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(enterPageType, "enterPageType");
        this.f = enterPageType;
        Iterator it = ((ArrayList) this.i).iterator();
        while (it.hasNext()) {
            ((C0N80) it.next()).LIZ();
        }
        RecycleLazyViewPager recycleLazyViewPager = this.d;
        if (recycleLazyViewPager != null) {
            recycleLazyViewPager.LJJJ(i, false);
        }
    }

    @Override // X.C0N6B
    public final void qI(Object holder, String tabId) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0N8J c0n8jLJFF = LJFF();
        c0n8jLJFF.getClass();
        if (tabId != null && tabId.length() != 0 && (holder instanceof C0N8G)) {
            C0N83 c0n83 = c0n8jLJFF.e;
            c0n83.getClass();
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            c0n83.LIZ.put(tabId, holder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        if (i == 201) {
            C585360Mqp.LIZ(C0N6B.class, this);
            ((MCTFMiddleware) LIZLLL()).LJIIL.observe(LIZJ(), new C508820Jqf(new ALambdaS898S0100000_14(this, 549)));
            C593080N7v c593080N7v = ((MCTFMiddleware) LIZLLL()).LJII;
            C593110N7y observer = this.h;
            c593080N7v.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            c593080N7v.LIZJ.registerObserver(observer);
            return;
        }
        if (i == 202) {
            RecycleLazyViewPager recycleLazyViewPager = this.d;
            if (recycleLazyViewPager != null) {
                recycleLazyViewPager.setAdapter(LJFF());
                C0N8J c0n8jLJFF = LJFF();
                c0n8jLJFF.getClass();
                c0n8jLJFF.h = recycleLazyViewPager;
                recycleLazyViewPager.LIZJ(c0n8jLJFF.r);
                if (!c0n8jLJFF.j) {
                    c0n8jLJFF.f1823m = new C0N8I(c0n8jLJFF);
                }
                recycleLazyViewPager.LIZJ(this);
                return;
            }
            return;
        }
        if (i == 203) {
            C593080N7v c593080N7v2 = ((MCTFMiddleware) LIZLLL()).LJII;
            C593110N7y observer2 = this.h;
            c593080N7v2.getClass();
            Intrinsics.checkNotNullParameter(observer2, "observer");
            c593080N7v2.LIZJ.unregisterObserver(observer2);
        }
    }
}
