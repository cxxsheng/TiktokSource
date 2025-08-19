package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.pullloadmore;

import X.C0Z91;
import X.C0ZCK;
import X.C0ZHL;
import X.C1200530hEm;
import X.C1202560hI3;
import X.C1202610hI8;
import X.C1203750hJy;
import X.C1204110hKY;
import X.C874120YAt;
import X.C899440ZAd;
import X.InterfaceC1204500hLB;
import Y.AObserverS256S0100000_26;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiHistoryPullLoadMoreModule extends BaseModule implements C0ZCK {
    public C0Z91 g;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 758));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 759));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 760));
    public final AObserverS256S0100000_26 h = new AObserverS256S0100000_26(this, 65);
    public final AObserverS256S0100000_26 i = new AObserverS256S0100000_26(this, 64);

    @Override // X.C0ZCK
    public final void A0() {
    }

    @Override // X.C0ZCK
    public final void LLIIJLIL(Function0<Unit> function0) {
    }

    @Override // X.C0ZCK
    public final void LLJJIJI() {
    }

    @Override // X.C0ZCK
    public final void LLLZI(GlobalDoodleConfig globalDoodleConfig) {
    }

    @Override // X.C0ZCK
    public final Boolean X() {
        return null;
    }

    @Override // X.C0ZCK
    public final C0Z91 O() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        NextLiveData<C899440ZAd> nextLiveData;
        super.onDetach();
        C1203750hJy c1203750hJy = (C1203750hJy) this.d.getValue();
        if (c1203750hJy != null && (nextLiveData = c1203750hJy.c) != null) {
            nextLiveData.removeObserver(this.h);
        }
    }

    @Override // X.C0ZCK
    public final void LLLLLILLIL(String str) {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1204500hLB) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1204500hLB) {
                obj = next;
            }
            InterfaceC1204500hLB interfaceC1204500hLB = (InterfaceC1204500hLB) obj;
            if (interfaceC1204500hLB != null) {
                interfaceC1204500hLB.s();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        NextLiveData<C899440ZAd> nextLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z91 c0z91 = this.g;
        if (c0z91 != null) {
            c0z91.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0hKX
                @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    LoadState loadState;
                    NextLiveData<C899440ZAd> nextLiveData2;
                    C899440ZAd value;
                    C1203750hJy c1203750hJy = (C1203750hJy) this.a.d.getValue();
                    if (c1203750hJy != null && (nextLiveData2 = c1203750hJy.c) != null && (value = nextLiveData2.getValue()) != null) {
                        loadState = value.LIZ;
                    } else {
                        loadState = null;
                    }
                    if (loadState != LoadState.START) {
                        this.a.LLLLLILLIL(null);
                    }
                }
            });
        }
        C1203750hJy c1203750hJy = (C1203750hJy) this.d.getValue();
        if (c1203750hJy != null && (nextLiveData = c1203750hJy.c) != null) {
            nextLiveData.observe(moduleContext.LIZIZ, this.h);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        C1202560hI3 c1202560hI3Yk1;
        C1202610hI8 c1202610hI8;
        C1204110hKY c1204110hKY;
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<Boolean> nextLiveData;
        C1204110hKY c1204110hKY2;
        Float value;
        MutableLiveData<Boolean> mutableLiveData;
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<Float> nextLiveData2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        this.g = new C0Z91(moduleContext.LIZ);
        C1200530hEm c1200530hEm = (C1200530hEm) this.e.getValue();
        if (c1200530hEm != null && (c1202560hI3Yk1 = c1200530hEm.Yk1()) != null && (c1202610hI8 = c1202560hI3Yk1.LIZJ) != null && c1202610hI8.LJIILL == 1 && (c1204110hKY = (C1204110hKY) this.f.getValue()) != null && (nextLiveData = c1204110hKY.d) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE) && (c1204110hKY2 = (C1204110hKY) this.f.getValue()) != null && !c1204110hKY2.Yk1()) {
            C1204110hKY c1204110hKY3 = (C1204110hKY) this.f.getValue();
            if (c1204110hKY3 != null && (nextLiveData2 = c1204110hKY3.e) != null) {
                value = nextLiveData2.getValue();
            } else {
                value = null;
            }
            if (!Intrinsics.areEqual(value, 1.0f)) {
                C0Z91 c0z91 = this.g;
                if (c0z91 != null) {
                    c0z91.setEnabled(false);
                }
                C1204110hKY c1204110hKY4 = (C1204110hKY) this.f.getValue();
                if (c1204110hKY4 != null && (mutableLiveData = c1204110hKY4.a) != null) {
                    mutableLiveData.observe(moduleContext.LIZIZ, this.i);
                }
            }
        }
    }
}
