package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic;

import X.C03EC;
import X.C0ZHL;
import X.C896980Z0r;
import X.C960420azV;
import X.InterfaceC1200350hEU;
import X.InterfaceC1219790hjq;
import X.InterfaceC891850Ys0;
import X.InterfaceC897020Z0v;
import Y.AObjectS108S1100000_21;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAiWebViewPrerenderModule extends BaseModule implements InterfaceC1219790hjq {
    public InterfaceC891850Ys0<?> d;
    public boolean e = true;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Object next;
        Object next2;
        FragmentActivity fragmentActivity;
        SearchAiStreamControlManageVM searchAiStreamControlManageVM;
        NextLiveData<Pair<AiCardClientDataHolder, C960420azV>> nextLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        boolean z = C896980Z0r.LIZ;
        if (C896980Z0r.LIZ) {
            return;
        }
        String str = moduleContext.LJ.LIZ;
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        this.d = (InterfaceC891850Ys0) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof InterfaceC1200350hEU) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InterfaceC1200350hEU)) {
            next2 = null;
        }
        InterfaceC897020Z0v interfaceC897020Z0v = (InterfaceC897020Z0v) next2;
        if (interfaceC897020Z0v != null) {
            interfaceC897020Z0v.LJJIIZI(moduleContext.LIZIZ, new AObjectS108S1100000_21(str, this, 0));
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (searchAiStreamControlManageVM = (SearchAiStreamControlManageVM) new ViewModelProvider(fragmentActivity).get(SearchAiStreamControlManageVM.class)) != null && (nextLiveData = searchAiStreamControlManageVM.e) != null) {
            nextLiveData.observe(moduleContext.LIZIZ, new C03EC(new ALambdaS905S0100000_21(this, BalanceExecutionNormalLow.ID)));
        }
    }
}
