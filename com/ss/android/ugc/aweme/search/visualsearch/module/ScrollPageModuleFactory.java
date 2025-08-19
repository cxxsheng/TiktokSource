package com.ss.android.ugc.aweme.search.visualsearch.module;

import X.C1195450h6a;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class ScrollPageModuleFactory implements IModule.IFactory {
    public static volatile ScrollPageModuleFactory LIZ;

    public static ScrollPageModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (ScrollPageModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new ScrollPageModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "visual_search";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "scroll_page_module";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1195450h6a() { // from class: X.0gz4
            @Override // X.C1195450h6a, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void u(C0ZHL moduleContext) {
                String str;
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(moduleContext.LIZ.getResources(), R.color.__res_0x7f060113);
                if (C0Z8X.LIZ(moduleContext.LIZ)) {
                    str = "#161616";
                } else {
                    str = "#F5F5F5";
                }
                this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                this.f3041m = C881260Yav.LIZ(moduleContext.LIZJ);
                super.u(moduleContext);
            }
        };
    }
}
