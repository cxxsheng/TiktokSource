package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.filter;

import X.C0Z2H;
import X.C0Z4H;
import X.C0ZHL;
import X.C1176080gbL;
import X.C770702sw;
import X.C782370Ufo;
import X.C898070Z4w;
import X.C898510Z6o;
import X.C899990ZCg;
import Y.AObjectS159S0100000_21;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.model.SearchFilterBarStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.GlobalConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class FilterSettingsModule extends BaseModule {
    public C899990ZCg e;
    public Boolean f;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 668));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS852S0100000_21(this, 667));

    public FilterSettingsModule(C770702sw c770702sw) {
    }

    public final void I0(C898510Z6o c898510Z6o) {
        List<PoiClassFilterOptionStruct> filterSettings;
        SearchFilterBarStruct filterBarStruct;
        C899990ZCg c899990ZCg = this.e;
        if (c899990ZCg != null) {
            BusinessConfig businessConfig = c898510Z6o.c;
            Long lValueOf = null;
            if (businessConfig != null && (filterBarStruct = businessConfig.getFilterBarStruct()) != null) {
                filterSettings = filterBarStruct.getFilterSettings();
            } else {
                filterSettings = null;
            }
            GlobalDoodleConfig globalDoodleConfigLJFF = C898070Z4w.LJFF(c898510Z6o);
            if (globalDoodleConfigLJFF != null) {
                lValueOf = Long.valueOf(globalDoodleConfigLJFF.filterEntranceShowDot);
            }
            c899990ZCg.LIZ(lValueOf, filterSettings);
        }
    }

    public final void J0(C898510Z6o c898510Z6o) {
        boolean zAreEqual;
        PageConfig pageConfig;
        String str;
        C0Z2H c0z2h;
        TabFeedModel tabFeedModel;
        PageConfig pageConfig2;
        String str2;
        C0Z2H c0z2h2;
        TabFeedModel tabFeedModel2;
        GlobalConfig globalConfig = c898510Z6o.b;
        if (globalConfig != null) {
            zAreEqual = Intrinsics.areEqual(globalConfig.getHiddenFilter(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        Boolean hiddenFilter = null;
        if (zAreEqual) {
            C1176080gbL c1176080gbL = (C1176080gbL) this.g.getValue();
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                pageConfig2 = c0zhlB0.LJ;
            } else {
                pageConfig2 = null;
            }
            if ((pageConfig2 instanceof C0Z2H) && (c0z2h2 = (C0Z2H) pageConfig2) != null && (tabFeedModel2 = c0z2h2.LJ) != null) {
                str2 = tabFeedModel2.tabName;
            } else {
                str2 = null;
            }
            c1176080gbL.Yk1(1, str2, true);
        } else {
            C1176080gbL c1176080gbL2 = (C1176080gbL) this.g.getValue();
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                pageConfig = c0zhlB02.LJ;
            } else {
                pageConfig = null;
            }
            if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null && (tabFeedModel = c0z2h.LJ) != null) {
                str = tabFeedModel.tabName;
            } else {
                str = null;
            }
            c1176080gbL2.Yk1(0, str, false);
        }
        if (globalConfig != null) {
            hiddenFilter = globalConfig.getHiddenFilter();
        }
        this.f = hiddenFilter;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C0Z2H c0z2h;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Boolean bool = Boolean.FALSE;
        this.f = bool;
        C899990ZCg c899990ZCg = new C899990ZCg();
        this.e = c899990ZCg;
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        PageConfig pageConfig = moduleContext.LJ;
        TabFeedModel tabFeedModel = null;
        if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null) {
            tabFeedModel = c0z2h.LJ;
        }
        if (fragmentActivity != null) {
            c899990ZCg.LIZ = (C782370Ufo) ViewModelProviders.of(fragmentActivity).get(C782370Ufo.class);
        }
        c899990ZCg.LIZJ = fragmentActivity;
        c899990ZCg.LIZIZ = bool;
        c899990ZCg.LIZLLL = tabFeedModel;
        C0Z4H c0z4h = (C0Z4H) this.d.getValue();
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 269));
        }
    }
}
