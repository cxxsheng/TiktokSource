package com.ss.android.ugc.aweme.helper.ambient;

import X.AbstractC1177540gdh;
import X.C03OF;
import X.C0ZIX;
import X.C1177550gdi;
import X.C860140Xhx;
import X.C893090Yu0;
import X.C893100Yu1;
import X.C899030Z8o;
import X.C901560ZIh;
import X.InterfaceC1177480gdb;
import X.InterfaceC900030ZCk;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettingsModal;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.model.PopWindowViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfigKt;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import com.ss.android.ugc.aweme.helper.SearchGlobalBgHolder;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ScrollBackgroundManager extends ViewModel implements InterfaceC900030ZCk {
    public static final /* synthetic */ int l = 0;
    public PropertyManager a;
    public InterfaceC1177480gdb b;
    public WeakReference<SmartImageView> d;
    public ScrollHeadBgHelper e;
    public AmbientBackgroundHelper f;
    public SearchImmersiveHelper g;
    public WeakReference<FragmentActivity> k;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS324S0000000_26.get$arr$(380));
    public final C1177550gdi h = new C1177550gdi(null);
    public final C1177550gdi i = new C1177550gdi(null);
    public final Map<C901560ZIh, SearchBackgroundConfig> j = new HashMap();

    public final List<AbstractC1177540gdh<?>> Zk1() {
        return (List) this.c.getValue();
    }

    public final ScrollBgColorHelper el1() {
        if (Zk1().size() <= 1) {
            return null;
        }
        AbstractC1177540gdh<?> abstractC1177540gdh = Zk1().get(1);
        if (!(abstractC1177540gdh instanceof ScrollBgColorHelper)) {
            return null;
        }
        return (ScrollBgColorHelper) abstractC1177540gdh;
    }

    public final SearchGlobalBgHolder fl1() {
        if (Zk1().size() <= 0) {
            return null;
        }
        AbstractC1177540gdh<?> abstractC1177540gdh = Zk1().get(0);
        if (!(abstractC1177540gdh instanceof SearchGlobalBgHolder)) {
            return null;
        }
        return (SearchGlobalBgHolder) abstractC1177540gdh;
    }

    public final AbstractC1177540gdh al1() {
        ScrollBgColorHelper scrollBgColorHelperEl1 = el1();
        if (scrollBgColorHelperEl1 != null && scrollBgColorHelperEl1.f) {
            return el1();
        }
        SearchGlobalBgHolder searchGlobalBgHolderFl1 = fl1();
        if (searchGlobalBgHolderFl1 != null && searchGlobalBgHolderFl1.f) {
            return fl1();
        }
        ScrollHeadBgHelper scrollHeadBgHelper = this.e;
        if (scrollHeadBgHelper != null && scrollHeadBgHelper.f) {
            return scrollHeadBgHelper;
        }
        AmbientBackgroundHelper ambientBackgroundHelper = this.f;
        if (ambientBackgroundHelper != null && ambientBackgroundHelper.f) {
            return ambientBackgroundHelper;
        }
        return null;
    }

    @Override // X.InterfaceC900030ZCk
    public final void yS0(boolean z) {
        if (C899030Z8o.LIZ()) {
            dl1(true, z);
        } else {
            cl1(true, this.h, z);
        }
    }

    public final SearchBackgroundConfig Yk1(String str) {
        FragmentActivity fragmentActivity;
        if (!C860140Xhx.LIZ()) {
            WeakReference<FragmentActivity> weakReference = this.k;
            if (weakReference != null) {
                fragmentActivity = weakReference.get();
            } else {
                fragmentActivity = null;
            }
            if (!C0ZIX.LIZ(fragmentActivity)) {
                return null;
            }
        }
        if (str == null) {
            return null;
        }
        return (SearchBackgroundConfig) ((HashMap) this.j).get(new C901560ZIh(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bl1(FragmentActivity context, InterfaceC1177480gdb scrollViewController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scrollViewController, "scrollViewController");
        this.k = new WeakReference<>(context);
        this.b = scrollViewController;
        PropertyManager propertyManager = (PropertyManager) ViewModelProviders.of(context).get(PropertyManager.class);
        propertyManager.getClass();
        propertyManager.a = new WeakReference<>(context);
        propertyManager.al1(SearchIntermediateViewModel.class, new ALambdaS963S0100000_26(propertyManager, 11));
        propertyManager.al1(PopWindowViewModel.class, new ALambdaS963S0100000_26(propertyManager, 13));
        if (!SearchAmbientRefactorAB.LIZ()) {
            propertyManager.al1(SearchTabStatusViewModel.class, new ALambdaS963S0100000_26(propertyManager, 14));
        }
        propertyManager.al1(SearchBackgroundScrollViewModel.class, new ALambdaS963S0100000_26(propertyManager, 12));
        FragmentActivity fragmentActivityZk1 = propertyManager.Zk1();
        if (fragmentActivityZk1 != null) {
            PropertyManagerViewModel propertyManagerViewModelLIZ = C03OF.LIZ(fragmentActivityZk1);
            Observer observer = (Observer) propertyManager.f.getValue();
            propertyManagerViewModelLIZ.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            if (!propertyManagerViewModelLIZ.b) {
                propertyManagerViewModelLIZ.b = true;
                ((LiveData) propertyManagerViewModelLIZ.a.getValue()).observe(fragmentActivityZk1, (Observer) propertyManagerViewModelLIZ.c.getValue());
            }
            ((LiveData) propertyManagerViewModelLIZ.a.getValue()).observe(fragmentActivityZk1, observer);
        }
        this.a = propertyManager;
        List<AbstractC1177540gdh<?>> listZk1 = Zk1();
        ViewModel viewModel = ViewModelProviders.of(context).get((Class<ViewModel>) SearchGlobalBgHolder.class);
        ((AbstractC1177540gdh) viewModel).bl1(context);
        listZk1.add(0, viewModel);
        List<AbstractC1177540gdh<?>> listZk12 = Zk1();
        ViewModel viewModel2 = ViewModelProviders.of(context).get((Class<ViewModel>) ScrollBgColorHelper.class);
        ((AbstractC1177540gdh) viewModel2).bl1(context);
        listZk12.add(1, viewModel2);
        if (SearchAmbientRefactorAB.LIZ()) {
            AmbientBackgroundHelper ambientBackgroundHelperLIZ = C893090Yu0.LIZ(context);
            ambientBackgroundHelperLIZ.bl1(context);
            this.f = ambientBackgroundHelperLIZ;
        } else {
            int i = ScrollHeadBgHelper.N;
            ScrollHeadBgHelper scrollHeadBgHelperLIZ = C893100Yu1.LIZ(context);
            scrollHeadBgHelperLIZ.bl1(context);
            this.e = scrollHeadBgHelperLIZ;
        }
        SearchImmersiveHelper searchImmersiveHelper = (SearchImmersiveHelper) ViewModelProviders.of(context).get(SearchImmersiveHelper.class);
        searchImmersiveHelper.bl1(context);
        this.g = searchImmersiveHelper;
    }

    public final void dl1(boolean z, boolean z2) {
        SearchBackgroundConfig searchBackgroundConfig;
        boolean zAreEqual;
        InterfaceC1177480gdb interfaceC1177480gdbZk1;
        PropertyManager propertyManager;
        if (SearchAmbientRefactorAB.LIZ()) {
            zAreEqual = false;
        } else {
            ScrollHeadBgHelper scrollHeadBgHelper = this.e;
            if (scrollHeadBgHelper != null) {
                searchBackgroundConfig = scrollHeadBgHelper.j;
            } else {
                searchBackgroundConfig = null;
            }
            int i = SearchUiQualityUpgradeHelper.LIZ;
            zAreEqual = Intrinsics.areEqual(searchBackgroundConfig, SearchBackgroundConfigKt.LIZIZ());
        }
        if (C860140Xhx.LIZ() && zAreEqual) {
            return;
        }
        if (z2 && (propertyManager = this.a) != null) {
            propertyManager.reset();
        }
        if (z) {
            if (SearchAmbientRefactorAB.LIZ()) {
                AmbientBackgroundHelper ambientBackgroundHelper = this.f;
                if (ambientBackgroundHelper != null && (interfaceC1177480gdbZk1 = ambientBackgroundHelper.Zk1()) != null) {
                    interfaceC1177480gdbZk1.reset();
                }
            } else {
                InterfaceC1177480gdb interfaceC1177480gdb = this.b;
                if (interfaceC1177480gdb != null) {
                    interfaceC1177480gdb.reset();
                }
            }
        }
        if (SearchAmbientRefactorAB.LIZ()) {
            AmbientBackgroundHelper ambientBackgroundHelper2 = this.f;
            if (ambientBackgroundHelper2 != null) {
                ambientBackgroundHelper2.el1();
            }
            SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal = SearchAmbientOptimizeSettings.LIZ;
            ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(this, 320);
            if (SearchAmbientOptimizeSettings.LJIIIIZZ) {
                aLambdaS857S0100000_26.invoke();
            }
        } else {
            ScrollHeadBgHelper scrollHeadBgHelper2 = this.e;
            if (scrollHeadBgHelper2 != null) {
                scrollHeadBgHelper2.el1();
            }
            SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal2 = SearchAmbientOptimizeSettings.LIZ;
            ALambdaS857S0100000_26 aLambdaS857S0100000_262 = new ALambdaS857S0100000_26(this, 321);
            if (SearchAmbientOptimizeSettings.LJIIIIZZ) {
                aLambdaS857S0100000_262.invoke();
            }
        }
        Iterator<AbstractC1177540gdh<?>> it = Zk1().iterator();
        while (it.hasNext()) {
            it.next().el1();
        }
    }

    public final void cl1(boolean z, C1177550gdi c1177550gdi, boolean z2) {
        FragmentActivity fragmentActivity;
        String str;
        TabFeedModel tabFeedModel;
        InterfaceC1177480gdb interfaceC1177480gdb;
        PropertyManager propertyManager;
        if (z2 && (propertyManager = this.a) != null) {
            propertyManager.reset();
        }
        if (z && (interfaceC1177480gdb = this.b) != null) {
            interfaceC1177480gdb.reset();
        }
        if (SearchAmbientRefactorAB.LIZ()) {
            AmbientBackgroundHelper ambientBackgroundHelper = this.f;
            if (ambientBackgroundHelper != null) {
                ambientBackgroundHelper.el1();
            }
        } else {
            ScrollHeadBgHelper scrollHeadBgHelper = this.e;
            if (scrollHeadBgHelper != null) {
                scrollHeadBgHelper.el1();
            }
        }
        Iterator<AbstractC1177540gdh<?>> it = Zk1().iterator();
        while (it.hasNext()) {
            it.next().el1();
        }
        WeakReference<FragmentActivity> weakReference = c1177550gdi.LIZ;
        FragmentActivity fragmentActivity2 = null;
        if (weakReference != null) {
            fragmentActivity = weakReference.get();
        } else {
            fragmentActivity = null;
        }
        TabInfo tabInfo = c1177550gdi.LIZLLL;
        if (tabInfo != null && (tabFeedModel = tabInfo.LJ) != null) {
            str = tabFeedModel.tabType;
        } else {
            str = null;
        }
        c1177550gdi.LIZ = null;
        c1177550gdi.LIZIZ = null;
        c1177550gdi.LIZJ = null;
        c1177550gdi.LIZLLL = null;
        c1177550gdi.LJ = null;
        if (!C860140Xhx.LIZ()) {
            WeakReference<FragmentActivity> weakReference2 = this.k;
            if (weakReference2 != null) {
                fragmentActivity2 = weakReference2.get();
            }
            if (!C0ZIX.LIZ(fragmentActivity2)) {
                return;
            }
        }
        if (fragmentActivity != null && str != null) {
            ((HashMap) this.j).get(new C901560ZIh(str));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008c  */
    @Override // X.InterfaceC900030ZCk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tR(androidx.fragment.app.FragmentActivity r18, com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundInfo r19, com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig r20, com.ss.android.ugc.aweme.helper.ambient.TabInfo r21, boolean r22, boolean r23, com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 932
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager.tR(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundInfo, com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig, com.ss.android.ugc.aweme.helper.ambient.TabInfo, boolean, boolean, com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig, boolean):void");
    }
}
