package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank;

import X.C0Z12;
import X.C0Z4H;
import X.C0ZHL;
import X.C898510Z6o;
import Y.AObjectS159S0100000_21;
import Y.AObjectS77S0200000_21;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMixInnerFeedRankModule extends BaseModule {
    public C0Z12 d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 709));
    public C0Z4H<C898510Z6o> f;

    public SearchMixInnerFeedRankModule() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "SearchMixInnerFeedRankModule_<init>_handler");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z12) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z12)) {
            next = null;
        }
        this.d = (C0Z12) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C0Z4H)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof C0Z4H) {
            obj = next2;
        }
        C0Z4H<C898510Z6o> c0z4h = (C0Z4H) obj;
        this.f = c0z4h;
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS77S0200000_21(moduleContext, this, 26));
        }
        C0Z12 c0z12 = this.d;
        if (c0z12 != null) {
            c0z12.LJLLILLLL(moduleContext.LIZIZ, new AObjectS77S0200000_21(moduleContext, this, 27));
        }
        MultiColumnViewModel multiColumnViewModel = (MultiColumnViewModel) ViewModelProviders.of(moduleContext.LIZJ).get(MultiColumnViewModel.class);
        C0Z4H<C898510Z6o> c0z4h2 = this.f;
        if (c0z4h2 != null) {
            c0z4h2.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(multiColumnViewModel, 297));
        }
    }
}
