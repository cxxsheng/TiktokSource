package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0N40;
import X.C0N68;
import X.C0N6B;
import X.C0N6J;
import X.C0N6T;
import X.C0N7M;
import X.C0N7N;
import X.C0N7Q;
import X.C0N7R;
import X.C0NIQ;
import X.C0O4K;
import X.C508800Jqd;
import X.C565630M0g;
import X.C583870MoQ;
import X.C585360Mqp;
import X.C592960N7j;
import X.C593080N7v;
import X.C615020NxZ;
import X.C853490XTk;
import X.InterfaceC582760Mmd;
import X.InterfaceC583580Mnx;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.mall.model.CustomizedMallBgSkin;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.api.mall.model.SkinConfig;
import com.bytedance.android.shopping.api.mall.model.SkinConfigPage;
import com.bytedance.android.shopping.api.mall.model.SkinConfigStyle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MallHomeFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.viewpager.RecycleLazyViewPager;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MCTFSkinComponent extends MallBaseViewComponent<C592960N7j, MCTFMiddleware> implements C0N6T, ViewPager.OnPageChangeListener {
    public static final /* synthetic */ Collection h;
    public FrameLayout d;
    public C0N7N e;
    public Boolean f;
    public final C0N7M g = new DataSetObserver() { // from class: X.0N7M
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.database.DataSetObserver
        public final void onChanged() {
            C0N7N c0n7n;
            List<MallCategoryTab> list = ((MCTFMiddleware) this.LIZ.LIZLLL()).LJII.LIZ;
            if (list != null && (c0n7n = this.LIZ.e) != null) {
                c0n7n.LJIIIIZZ = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                SparseArray<CustomizedMallBgSkin> sparseArray = new SparseArray<>();
                int i = 0;
                for (Object obj : c0n7n.LJIIIIZZ) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    CustomizedMallBgSkin customizedMallBgSkin = ((MallCategoryTab) obj).getCustomizedMallBgSkin();
                    if (customizedMallBgSkin != null && Intrinsics.areEqual(customizedMallBgSkin.isCustomized(), Boolean.TRUE)) {
                        sparseArray.put(i, customizedMallBgSkin);
                    }
                    i = i2;
                }
                c0n7n.LJII = sparseArray;
                c0n7n.LIZLLL(c0n7n.LIZIZ.getCurrentItem());
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        h = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MCTFSkinComponent";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJFF() {
        C0N68 c0n68LIZ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZ();
        MallHomeFragment mallHomeFragmentUI = null;
        if (c0n68LIZ != null) {
            mallHomeFragmentUI = c0n68LIZ.uI();
        }
        if ((mallHomeFragmentUI instanceof MallHomeFragment) && mallHomeFragmentUI != null && mallHomeFragmentUI.isDarkMode()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII() {
        Fragment fragmentXi;
        InterfaceC583580Mnx interfaceC583580Mnx;
        MallHomeFragment mallHomeFragmentUI;
        boolean zLIZIZ;
        SkinConfig skinConfig;
        SkinConfigStyle light;
        SkinConfigPage pageStyle;
        SkinConfig skinConfig2;
        SkinConfigStyle dark;
        SkinConfigPage pageStyle2;
        String bgUrl = null;
        boolean zXI = xI(null);
        if (!Intrinsics.areEqual(this.f, Boolean.valueOf(zXI))) {
            this.f = Boolean.valueOf(zXI);
            C0N7N c0n7n = this.e;
            if (c0n7n != null) {
                C0N68 c0n68LIZJ = C585360Mqp.LIZJ();
                if (c0n68LIZJ != null) {
                    mallHomeFragmentUI = c0n68LIZJ.uI();
                } else {
                    mallHomeFragmentUI = null;
                }
                if ((mallHomeFragmentUI instanceof MallHomeFragment) && mallHomeFragmentUI != null) {
                    zLIZIZ = mallHomeFragmentUI.isDarkMode();
                } else {
                    C0NIQ.LIZ.getClass();
                    zLIZIZ = C0NIQ.LIZIZ();
                }
                if (zLIZIZ) {
                    C583870MoQ c583870MoQ = c0n7n.LJIIIZ;
                    if (c583870MoQ != null && (skinConfig2 = c583870MoQ.LIZ) != null && (dark = skinConfig2.getDark()) != null && (pageStyle2 = dark.getPageStyle()) != null) {
                        bgUrl = pageStyle2.getBgUrl();
                    }
                } else {
                    C583870MoQ c583870MoQ2 = c0n7n.LJIIIZ;
                    if (c583870MoQ2 != null && (skinConfig = c583870MoQ2.LIZ) != null && (light = skinConfig.getLight()) != null && (pageStyle = light.getPageStyle()) != null) {
                        bgUrl = pageStyle.getBgUrl();
                    }
                }
                C0N40 c0n40 = c0n7n.LJ;
                int i = C0N40.b;
                c0n40.LJI(bgUrl, false);
            }
            C0N7R c0n7r = ((MCTFMiddleware) LIZLLL()).LIZIZ;
            if (c0n7r.LIZLLL == null) {
                c0n7r.LIZLLL = (InterfaceC582760Mmd) C615020NxZ.LIZIZ(InterfaceC582760Mmd.class, c0n7r.LIZ);
            }
            InterfaceC582760Mmd interfaceC582760Mmd = c0n7r.LIZLLL;
            if (interfaceC582760Mmd != null) {
                interfaceC582760Mmd.bQ(zXI);
            }
            C0N68 c0n68LIZ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZ();
            if (c0n68LIZ != null && (fragmentXi = c0n68LIZ.xi()) != null && (interfaceC583580Mnx = (InterfaceC583580Mnx) C615020NxZ.LIZIZ(InterfaceC583580Mnx.class, fragmentXi)) != null) {
                interfaceC583580Mnx.Lk(zXI, true);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshStatusBar, isDarkMode: ");
            sb.append(zXI);
            C0N7Q.LIZIZ(StringBuilderCache.release(sb));
            FragmentActivity activity = LIZJ().getActivity();
            if (activity != null) {
                AbstractC21647719h2.w.getClass();
                if (Intrinsics.areEqual(C565630M0g.LIZ(activity).j, "MALL") && (ActivityStack.getTopActivity() instanceof IMainActivity)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("refreshStatusBar real set, isDarkMode: ");
                    sb2.append(zXI);
                    C0N7Q.LIZIZ(StringBuilderCache.release(sb2));
                    C853490XTk.LIZIZ(activity, activity.getWindow(), !zXI);
                }
            }
        }
        Iterator it = ((ArrayList) ((MCTFMiddleware) LIZLLL()).LJIJJLI).iterator();
        while (it.hasNext()) {
            ((C0N6J) it.next()).LIZ();
        }
    }

    @Override // X.C0N6T
    public final void O3(boolean z) {
        LJII();
    }

    @Override // X.C0N6T
    public final boolean Vh(MallCategoryTab mallCategoryTab) {
        return LJI(mallCategoryTab);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        LJII();
        C0N7N c0n7n = this.e;
        if (c0n7n != null) {
            c0n7n.LIZLLL(i);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (this.e != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MallCategoryTabSkinManager onPageScrollStateChanged: state=");
            sb.append(i);
            C0N7Q.LIZ(StringBuilderCache.release(sb));
        }
    }

    public final boolean LJI(MallCategoryTab mallCategoryTab) {
        Boolean boolIsCustomized;
        CustomizedMallBgSkin customizedMallBgSkin;
        Integer bgSkinStyle = null;
        if (mallCategoryTab != null && (customizedMallBgSkin = mallCategoryTab.getCustomizedMallBgSkin()) != null) {
            boolIsCustomized = customizedMallBgSkin.isCustomized();
            bgSkinStyle = customizedMallBgSkin.getBgSkinStyle();
        } else {
            boolIsCustomized = null;
        }
        if (Intrinsics.areEqual(boolIsCustomized, Boolean.TRUE)) {
            if (bgSkinStyle != null) {
                if (bgSkinStyle.intValue() == 2) {
                    return true;
                }
                if (bgSkinStyle.intValue() == 1) {
                    return false;
                }
            }
            return LJFF();
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.c8k);
        RecycleLazyViewPager recycleLazyViewPager = (RecycleLazyViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.c8n);
        if (recycleLazyViewPager != null) {
            recycleLazyViewPager.LIZJ(this);
            FrameLayout frameLayout = this.d;
            if (frameLayout != null) {
                this.f = Boolean.valueOf(LJFF());
                this.e = new C0N7N(frameLayout, recycleLazyViewPager);
            }
        }
        return parent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0N6T
    public final boolean xI(Integer num) {
        int iIntValue;
        Integer numTn;
        MallCategoryTab mallCategoryTab;
        if (num != null && num.intValue() >= 0) {
            iIntValue = num.intValue();
        } else {
            C0N6B c0n6bLIZJ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZJ();
            if (c0n6bLIZJ != null && (numTn = c0n6bLIZJ.tn()) != null) {
                iIntValue = numTn.intValue();
            } else {
                iIntValue = 0;
            }
        }
        List<MallCategoryTab> list = ((MCTFMiddleware) LIZLLL()).LJII.LIZ;
        if (list != null) {
            mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue);
        } else {
            mallCategoryTab = null;
        }
        return LJI(mallCategoryTab);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        if (i == 201) {
            C585360Mqp.LIZ(C0N6T.class, this);
            C593080N7v c593080N7v = ((MCTFMiddleware) LIZLLL()).LJII;
            C0N7M observer = this.g;
            c593080N7v.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            c593080N7v.LIZJ.registerObserver(observer);
            C0NIQ c0niq = C0NIQ.LIZ;
            MCTFSkinComponent$onCreate$1 mCTFSkinComponent$onCreate$1 = new MCTFSkinComponent$onCreate$1(this);
            c0niq.getClass();
            C0NIQ.LIZ(mCTFSkinComponent$onCreate$1);
            ((C592960N7j) getViewModel()).f.observe(LIZJ(), new C508800Jqd(new ALambdaS898S0100000_14(this, 546)));
            return;
        }
        if (i == 202) {
            C593080N7v c593080N7v2 = ((MCTFMiddleware) LIZLLL()).LJII;
            C0N7M observer2 = this.g;
            c593080N7v2.getClass();
            Intrinsics.checkNotNullParameter(observer2, "observer");
            c593080N7v2.LIZJ.unregisterObserver(observer2);
            C0NIQ c0niq2 = C0NIQ.LIZ;
            MCTFSkinComponent$onDestroy$1 mCTFSkinComponent$onDestroy$1 = new MCTFSkinComponent$onDestroy$1(this);
            c0niq2.getClass();
            C0NIQ.LJ(mCTFSkinComponent$onDestroy$1);
        }
    }
}
