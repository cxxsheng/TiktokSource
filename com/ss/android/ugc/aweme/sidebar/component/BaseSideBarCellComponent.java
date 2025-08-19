package com.ss.android.ugc.aweme.sidebar.component;

import X.C829490WZc;
import X.C849800XFf;
import X.C849850XFk;
import X.C849860XFl;
import X.C852830XQw;
import X.InterfaceC829820Wa9;
import X.InterfaceC849730XEy;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.experiment.HomeSidebarDispatchLifecycleExp;
import com.ss.android.ugc.aweme.experiment.SideBarComponentStateFixExp;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.perfmonitor.SideBarCellCompoCostPerfMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class BaseSideBarCellComponent implements ILiteComponentLifeCycle, LifecycleOwner {
    public static final List<String> o = CollectionsKt__CollectionsJVMKt.listOf("all");
    public final C849860XFl a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final Lazy e;
    public C849800XFf f;
    public final LifecycleRegistry g;
    public boolean h;
    public final CompositeDisposable i;
    public Map<String, View> j;
    public View k;
    public Map<String, String> l;

    /* renamed from: m, reason: collision with root package name */
    public String f12668m;
    public C849850XFk n;

    public abstract boolean LJIJJ();

    public <T extends C829490WZc> void LJIJJLI(List<String> tabIds, T data) {
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public View LJJI(String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        return null;
    }

    public void LJJIIJ(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
    }

    public void LJJIIJZLJL() {
    }

    public void LJJIIZ() {
    }

    public void LJJIIZI() {
    }

    public View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return null;
    }

    public void LJJIJIIJIL() {
    }

    public void LJJIJIL(ILiteComponentLifeCycle.ModuleVisibleChangeType type, String tabId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
    }

    public void LJJIJL() {
    }

    public void LJJIJLIJ() {
    }

    public void LJJIL() {
    }

    public void LJJJJJL() {
    }

    public void onDestroy() {
    }

    public final C849860XFl LJJII() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJII() {
        this.g.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        LJJIJIIJIL();
    }

    public final InterfaceC829820Wa9 LJJIII() {
        return (InterfaceC829820Wa9) this.e.getValue();
    }

    public final void LJJJI() {
        if (this.h || HomeSidebarDispatchLifecycleExp.LIZ()) {
            LJJIJL();
            C849800XFf c849800XFf = this.f;
            if (c849800XFf != null) {
                c849800XFf.LIZIZ = false;
                c849800XFf.LJFF = false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIIIZ() {
        Lazy lazy = SideBarComponentStateFixExp.LIZ;
        if (((Boolean) SideBarComponentStateFixExp.LIZ.getValue()).booleanValue()) {
            if (this.g.getCurrentState().compareTo(Lifecycle.State.CREATED) >= 0) {
                this.g.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
                this.i.dispose();
                onDestroy();
                return;
            }
            return;
        }
        this.g.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this.i.dispose();
        onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIIJJI() {
        if (this.h || HomeSidebarDispatchLifecycleExp.LIZ()) {
            this.g.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
            this.g.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            LJJIIJZLJL();
            C849800XFf c849800XFf = this.f;
            if (c849800XFf != null) {
                c849800XFf.LJ = false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIJ() {
        if (this.h || HomeSidebarDispatchLifecycleExp.LIZ()) {
            this.g.handleLifecycleEvent(Lifecycle.Event.ON_START);
            this.g.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
            long jCurrentTimeMillis = System.currentTimeMillis();
            LJJIIZ();
            C849800XFf c849800XFf = this.f;
            if (c849800XFf != null) {
                c849800XFf.LJ = true;
            }
            SideBarCellCompoCostPerfMonitor sideBarCellCompoCostPerfMonitorLIZ = C852830XQw.LIZ();
            if (sideBarCellCompoCostPerfMonitorLIZ != null) {
                sideBarCellCompoCostPerfMonitorLIZ.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis, this.a.LIZLLL, "on_show");
            }
        }
    }

    public final String LJJIFFI() {
        String strCurrentShowTab;
        String str = this.f12668m;
        if (str == null) {
            Map<String, String> map = this.l;
            if (map != null) {
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
                    strCurrentShowTab = "";
                }
                str = (String) ((LinkedHashMap) map).get(strCurrentShowTab);
                if (str == null) {
                }
            }
            return "";
        }
        return str;
    }

    public final void LJJJ() {
        if (this.h || HomeSidebarDispatchLifecycleExp.LIZ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LJJIJLIJ();
            C849800XFf c849800XFf = this.f;
            if (c849800XFf != null) {
                c849800XFf.LIZIZ = true;
            }
            SideBarCellCompoCostPerfMonitor sideBarCellCompoCostPerfMonitorLIZ = C852830XQw.LIZ();
            if (sideBarCellCompoCostPerfMonitorLIZ != null) {
                sideBarCellCompoCostPerfMonitorLIZ.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis, this.a.LIZLLL, "on_open");
            }
        }
    }

    public final void LJJJIL() {
        if (this.c) {
            LJJJJJL();
            return;
        }
        this.g.handleLifecycleEvent(Lifecycle.Event.ON_START);
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJJIL();
        this.c = true;
        SideBarCellCompoCostPerfMonitor sideBarCellCompoCostPerfMonitorLIZ = C852830XQw.LIZ();
        if (sideBarCellCompoCostPerfMonitorLIZ != null) {
            sideBarCellCompoCostPerfMonitorLIZ.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis, this.a.LIZLLL, "view_created");
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIILIIL() {
        if (this.b) {
            return;
        }
        this.g.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJJIIZI();
        if (this.f == null) {
            C849800XFf c849800XFf = new C849800XFf(new BaseSideBarCellComponent$initExposureHandler$1(this), this.a.LIZJ);
            c849800XFf.LJII = 0.5f;
            if (this.a.LJFF) {
                c849800XFf.LIZLLL = true;
                c849800XFf.LJI = new InterfaceC849730XEy() { // from class: X.0XEw
                    @Override // X.InterfaceC849730XEy
                    public final void LIZ() {
                        String string;
                        String enterMethod;
                        AbstractC829770Wa4 abstractC829770Wa4LLJJJ;
                        InterfaceC828980WXd interfaceC828980WXd;
                        String strLJJIIJZLJL;
                        C0XOL c0xol = C0XOL.LIZIZ;
                        C849860XFl c849860XFl = this.LIZ.a;
                        String str = c849860XFl.LIZJ;
                        Object obj = c849860XFl.LJ.get(MiPushMessage.KEY_TITLE);
                        String str2 = "";
                        if (obj == null || (string = obj.toString()) == null) {
                            string = "";
                        }
                        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = this.LIZ.LJJIII();
                        if (interfaceC829820Wa9LJJIII == null || (enterMethod = interfaceC829820Wa9LJJIII.getEnterMethod()) == null) {
                            enterMethod = "";
                        }
                        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII2 = this.LIZ.LJJIII();
                        if (interfaceC829820Wa9LJJIII2 != null && (strLJJIIJZLJL = interfaceC829820Wa9LJJIII2.LJJIIJZLJL()) != null) {
                            str2 = strLJJIIJZLJL;
                        }
                        KeyEvent.Callback callbackLJJ = BaseSideBarCellComponent.LJJ(this.LIZ);
                        if (!(callbackLJJ instanceof InterfaceC828980WXd) || (interfaceC828980WXd = (InterfaceC828980WXd) callbackLJJ) == null || (abstractC829770Wa4LLJJJ = interfaceC828980WXd.LLJJJ()) == null) {
                            abstractC829770Wa4LLJJJ = C829780Wa5.LIZ;
                        }
                        c0xol.LJIILLIIL(str, string, enterMethod, str2, abstractC829770Wa4LLJJJ, null, null, 0);
                        if (Intrinsics.areEqual(this.LIZ.a.LIZJ, "small_game")) {
                            c0xol.LJII(String.valueOf(this.LIZ.a.LJ.get("schema")));
                        }
                        BaseSideBarCellComponent baseSideBarCellComponent = this.LIZ;
                        baseSideBarCellComponent.LJJIIJ(baseSideBarCellComponent.a.LIZJ);
                    }
                };
            } else {
                c849800XFf.LIZLLL = false;
                c849800XFf.LJI = new InterfaceC849730XEy() { // from class: X.0XEx
                    @Override // X.InterfaceC849730XEy
                    public final void LIZ() {
                        String enterMethod;
                        int iLJLLI;
                        String string;
                        C0XOL c0xol = C0XOL.LIZIZ;
                        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = this.LIZ.LJJIII();
                        String str = "";
                        if (interfaceC829820Wa9LJJIII == null || (enterMethod = interfaceC829820Wa9LJJIII.getEnterMethod()) == null) {
                            enterMethod = "";
                        }
                        Object obj = this.LIZ.a.LJ.get(MiPushMessage.KEY_TITLE);
                        if (obj != null && (string = obj.toString()) != null) {
                            str = string;
                        }
                        BaseSideBarCellComponent baseSideBarCellComponent = this.LIZ;
                        String str2 = baseSideBarCellComponent.a.LIZJ;
                        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII2 = baseSideBarCellComponent.LJJIII();
                        if (interfaceC829820Wa9LJJIII2 != null) {
                            iLJLLI = interfaceC829820Wa9LJJIII2.LJLLI(this.LIZ.a.LIZJ);
                        } else {
                            iLJLLI = 1;
                        }
                        c0xol.LIZLLL(iLJLLI, enterMethod, str, str2);
                    }
                };
            }
            this.f = c849800XFf;
        }
        this.b = true;
        SideBarCellCompoCostPerfMonitor sideBarCellCompoCostPerfMonitorLIZ = C852830XQw.LIZ();
        if (sideBarCellCompoCostPerfMonitorLIZ != null) {
            sideBarCellCompoCostPerfMonitorLIZ.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis, this.a.LIZLLL, "create");
        }
    }

    public final void LJJJJJ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.i.add(disposable);
    }

    public BaseSideBarCellComponent(C849860XFl sContext) {
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.a = sContext;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 734));
        this.g = new LifecycleRegistry(this);
        this.h = true;
        this.i = new CompositeDisposable();
    }

    public static View LJJ(BaseSideBarCellComponent baseSideBarCellComponent) {
        String strCurrentShowTab;
        baseSideBarCellComponent.getClass();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "";
        }
        baseSideBarCellComponent.getClass();
        View view = baseSideBarCellComponent.k;
        if (view == null) {
            Map<String, View> map = baseSideBarCellComponent.j;
            if (map != null) {
                return (View) ((LinkedHashMap) map).get(strCurrentShowTab);
            }
            return null;
        }
        return view;
    }

    public final void LJJIZ(ILiteComponentLifeCycle.ModuleVisibleChangeType type, String tabId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (type == ILiteComponentLifeCycle.ModuleVisibleChangeType.Show) {
            this.h = true;
        } else if (type == ILiteComponentLifeCycle.ModuleVisibleChangeType.Hide) {
            this.h = false;
        }
        LJJIJIL(type, tabId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJ(View view, List<String> list) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (list != null && !list.isEmpty() && !Intrinsics.areEqual(list, o)) {
            for (Object obj : list) {
                if (this.j == null) {
                    this.j = new LinkedHashMap();
                }
                Map<String, View> map = this.j;
                if (map != 0) {
                    map.put(obj, view);
                }
            }
            return;
        }
        this.k = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJI(String type, List<String> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (list != null && !list.isEmpty() && !Intrinsics.areEqual(list, o)) {
            for (Object obj : list) {
                if (this.l == null) {
                    this.l = new LinkedHashMap();
                }
                Map<String, String> map = this.l;
                if (map != 0) {
                    map.put(obj, type);
                }
            }
            return;
        }
        this.f12668m = type;
    }

    public View LJJIJ(ViewGroup viewGroup, Bundle bundle, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return LJJIJIIJI(bundle, viewGroup);
    }

    public void LJJJJIZL(String text, String str, IHomePageBubbleListener iHomePageBubbleListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        if (interfaceC829820Wa9LJJIII != null) {
            interfaceC829820Wa9LJJIII.LJJIJLIJ(this.a.LIZJ, text, iHomePageBubbleListener, str);
        }
    }
}
