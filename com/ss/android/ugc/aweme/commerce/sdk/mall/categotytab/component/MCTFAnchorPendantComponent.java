package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component;

import X.C039G;
import X.C03LG;
import X.C0N1J;
import X.C0N67;
import X.C0N68;
import X.C0N6B;
import X.C0O4K;
import X.C585360Mqp;
import X.C592960N7j;
import X.InterfaceC582710MmY;
import X.InterfaceC584140Mor;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.mall.categorytab.CategoryTabId;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant;
import com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendantManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MCTFAnchorPendantComponent extends MallBaseViewComponent<C592960N7j, MCTFMiddleware> implements InterfaceC582710MmY, ViewPager.OnPageChangeListener {
    public static final /* synthetic */ Collection i;
    public AnchorPendantManager d;
    public FrameLayout e;
    public ViewGroup g;
    public Set<String> f = new LinkedHashSet();
    public final C0N67 h = new InterfaceC584140Mor() { // from class: X.0N67
        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC584140Mor
        public final void LIZ(String source, boolean z) {
            C0N6B c0n6bLIZJ;
            Integer numTn;
            MallCategoryTab mallCategoryTab;
            String tabId;
            Intrinsics.checkNotNullParameter(source, "source");
            if (z && (c0n6bLIZJ = ((MCTFMiddleware) this.LIZ.LIZLLL()).LIZIZ.LIZJ()) != null && (numTn = c0n6bLIZJ.tn()) != null) {
                int iIntValue = numTn.intValue();
                List<MallCategoryTab> list = ((MCTFMiddleware) this.LIZ.LIZLLL()).LJII.LIZ;
                if (list != null && (mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue)) != null && (tabId = mallCategoryTab.getTabId()) != null && tabId.length() != 0 && !Intrinsics.areEqual(tabId, CategoryTabId.HOME.getId())) {
                    this.LIZ.LJFF(tabId, mallCategoryTab.getName(), "page", mallCategoryTab.getSupportResource());
                }
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(3);
        i = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return i;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MCTFAnchorPendantComponent";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i2, float f, int i3) {
    }

    @Override // X.InterfaceC582710MmY
    public final AnchorPendantManager c3() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC582710MmY
    public final void Lz() {
        FrameLayout frameLayout;
        C0N1J c0n1j;
        ViewGroup viewGroup = this.g;
        if (viewGroup == null || (frameLayout = this.e) == null) {
            return;
        }
        C0N68 c0n68LIZ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZ();
        ActivityResultCaller activityResultCallerXi = null;
        if (c0n68LIZ != null) {
            activityResultCallerXi = c0n68LIZ.xi();
        }
        if ((activityResultCallerXi instanceof C0N1J) && (c0n1j = (C0N1J) activityResultCallerXi) != null) {
            AnchorPendantManager anchorPendantManager = this.d;
            if (anchorPendantManager != null) {
                anchorPendantManager.LJIIIZ();
            }
            this.f = new LinkedHashSet();
            this.d = new AnchorPendantManager(viewGroup, frameLayout, c0n1j, ((MCTFMiddleware) LIZLLL()).LJIIIIZZ, ((MCTFMiddleware) LIZLLL()).LJIIJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wce);
        this.g = parent;
        return parent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i2) {
        MallCategoryTab mallCategoryTab;
        String tabId;
        List<MallCategoryTab> list = ((MCTFMiddleware) LIZLLL()).LJII.LIZ;
        if (list == null || (mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(list, i2)) == null || (tabId = mallCategoryTab.getTabId()) == null) {
            return;
        }
        if (Intrinsics.areEqual(tabId, CategoryTabId.HOME.getId())) {
            AnchorPendantManager anchorPendantManager = this.d;
            if (anchorPendantManager != null) {
                anchorPendantManager.LJIIJJI(null, true);
                return;
            }
            return;
        }
        List<Integer> supportResource = mallCategoryTab.getSupportResource();
        AnchorPendantManager anchorPendantManager2 = this.d;
        if (anchorPendantManager2 != null) {
            anchorPendantManager2.LJIIJJI(supportResource, false);
        }
        LJFF(tabId, mallCategoryTab.getName(), "category_container", supportResource);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i2, Bundle bundle, C039G c039g) {
        AnchorPendantManager anchorPendantManager;
        if (i2 == 201) {
            C585360Mqp.LIZ(InterfaceC582710MmY.class, this);
            ((C592960N7j) getViewModel()).b.observe(LIZJ(), new C03LG(new ALambdaS898S0100000_14(this, 545)));
        } else {
            if (i2 == 202) {
                C0N6B c0n6bLIZJ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZJ();
                if (c0n6bLIZJ != null) {
                    c0n6bLIZJ.addOnPageChangeListener(this);
                }
                ((ArrayList) ((MCTFMiddleware) LIZLLL()).LJIJJ).add(this.h);
                return;
            }
            if (i2 == 203 && (anchorPendantManager = this.d) != null) {
                anchorPendantManager.LJIIIZ();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(String str, String str2, String str3, List list) {
        Boolean boolValueOf;
        String str4;
        boolean z;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                AnchorPendantManager anchorPendantManager = this.d;
                if (anchorPendantManager != null) {
                    Set<AnchorPendant> set = anchorPendantManager.i;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        z = false;
                        boolValueOf = Boolean.valueOf(z);
                    } else {
                        Iterator<AnchorPendant> it2 = set.iterator();
                        while (it2.hasNext()) {
                            Integer num = it2.next().g.LJI;
                            if (num != null && iIntValue == num.intValue()) {
                                z = true;
                                break;
                            }
                        }
                        z = false;
                        boolValueOf = Boolean.valueOf(z);
                    }
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    C0N68 c0n68LIZ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZ();
                    String str5 = "";
                    if (c0n68LIZ != null) {
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("source", str3);
                        pairArr[1] = TuplesKt.to("tab_id", str);
                        if (str2 == null) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        pairArr[2] = TuplesKt.to("tab_name", str4);
                        pairArr[3] = TuplesKt.to("scene_type", Integer.valueOf(iIntValue));
                        c0n68LIZ.zK("ec.event.mallCategoryTabResBecomeVisible", MapsKt__MapsKt.mapOf(pairArr));
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iIntValue);
                    sb.append('_');
                    sb.append(str);
                    String strRelease = StringBuilderCache.release(sb);
                    if (!this.f.contains(strRelease)) {
                        this.f.add(strRelease);
                        C0N68 c0n68LIZ2 = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZ();
                        if (c0n68LIZ2 != null) {
                            Pair[] pairArr2 = new Pair[3];
                            pairArr2[0] = TuplesKt.to("tab_id", str);
                            if (str2 != null) {
                                str5 = str2;
                            }
                            pairArr2[1] = TuplesKt.to("tab_name", str5);
                            pairArr2[2] = TuplesKt.to("scene_type", Integer.valueOf(iIntValue));
                            c0n68LIZ2.zK("ec.event.mallCategoryTabResReportShow", MapsKt__MapsKt.mapOf(pairArr2));
                        }
                    }
                }
            }
        }
    }
}
