package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.pageconfig;

import X.C0Z4H;
import X.C0ZHL;
import X.C884250Yfk;
import X.C896350YzG;
import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchPageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.vm.SearchUpdateDynamicTabViewModel;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class GeneralPageConfigModule extends BaseModule {
    public Boolean d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 701));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 700));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 702));

    public final void I0(SearchPageConfig searchPageConfig) {
        AbstractCommentBottomBarModule abstractCommentBottomBarModule;
        C896350YzG c896350YzG;
        Integer tabStatus;
        if ((searchPageConfig != null && (tabStatus = searchPageConfig.getTabStatus()) != null && tabStatus.intValue() == 0) || ((abstractCommentBottomBarModule = (AbstractCommentBottomBarModule) this.e.getValue()) != null && C884250Yfk.LIZ() && (c896350YzG = abstractCommentBottomBarModule.j) != null && !c896350YzG.LIZLLL() && abstractCommentBottomBarModule.N0())) {
            this.d = Boolean.TRUE;
            SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModel = (SearchUpdateDynamicTabViewModel) this.g.getValue();
            if (searchUpdateDynamicTabViewModel != null) {
                searchUpdateDynamicTabViewModel.Yk1(true);
                return;
            }
            return;
        }
        if (((Boolean) GeneralTabLineFix.LIZ.getValue()).booleanValue()) {
            Boolean bool = this.d;
            if (bool != null && !Intrinsics.areEqual(bool, Boolean.TRUE)) {
                return;
            }
            this.d = Boolean.FALSE;
            SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModel2 = (SearchUpdateDynamicTabViewModel) this.g.getValue();
            if (searchUpdateDynamicTabViewModel2 == null) {
                return;
            }
            searchUpdateDynamicTabViewModel2.Yk1(false);
            return;
        }
        SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModel3 = (SearchUpdateDynamicTabViewModel) this.g.getValue();
        if (searchUpdateDynamicTabViewModel3 == null) {
            return;
        }
        searchUpdateDynamicTabViewModel3.Yk1(false);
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
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z4H)) {
            next = null;
        }
        C0Z4H c0z4h = (C0Z4H) next;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 291));
        }
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0Z4H) {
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
        C0Z4H c0z4h2 = (C0Z4H) obj;
        if (c0z4h2 != null) {
            c0z4h2.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 292));
        }
    }
}
