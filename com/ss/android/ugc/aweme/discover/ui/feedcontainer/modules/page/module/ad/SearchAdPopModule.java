package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ad;

import X.C0Z2H;
import X.C0Z4H;
import X.C0ZFB;
import X.C0ZHL;
import X.C1163990gHq;
import X.C874120YAt;
import X.C898510Z6o;
import Y.AObjectS77S0200000_21;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.commercialize.model.AdPopConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.search.model.GlobalDoodleViewModel;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdPopModule extends BaseModule implements C0ZFB {
    public C0Z4H<C898510Z6o> d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 629));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 628));

    @Override // X.C0ZFB
    public final boolean LJLJI() {
        if (I0() != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0ZFB
    public final FrameLayout LLD() {
        return (FrameLayout) this.f.getValue();
    }

    public final AdPopConfig I0() {
        FragmentActivity fragmentActivity;
        C0Z2H c0z2h;
        String str;
        String str2;
        if (B0() == null) {
            return null;
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragmentActivity = c0zhlB0.LIZJ;
        } else {
            fragmentActivity = null;
        }
        if (!(fragmentActivity instanceof FragmentActivity) || fragmentActivity == null) {
            return null;
        }
        C0ZHL c0zhlB02 = B0();
        Intrinsics.checkNotNull(c0zhlB02);
        boolean z = c0zhlB02.LJ instanceof C0Z2H;
        TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(fragmentActivity);
        PageConfig pageConfig = c0zhlB02.LJ;
        if (pageConfig instanceof C0Z2H) {
            c0z2h = (C0Z2H) pageConfig;
        } else {
            c0z2h = null;
        }
        String str3 = "";
        if (c0z2h == null || (str = c0z2h.LIZLLL) == null) {
            str = "";
        }
        TabFeedModel tabFeedModelW40 = tabFeedManagerLIZ.w40(str);
        if (tabFeedModelW40 != null) {
            str2 = tabFeedModelW40.tabName;
        } else {
            str2 = null;
        }
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragmentActivity);
        if (str2 != null) {
            str3 = str2;
        }
        GlobalDoodleConfig value = ((GlobalDoodleViewModel) viewModelProviderOf.get(str3, GlobalDoodleViewModel.class)).Yk1().getValue();
        if (value == null) {
            return null;
        }
        return value.adPopConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        ?? next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        C0Z4H<C898510Z6o> c0z4h = null;
        if ((fragmentActivity instanceof FragmentActivity) && fragmentActivity != null) {
            C874120YAt c874120YAt = moduleContext.LIZLLL;
            if (c874120YAt != null) {
                Iterator it = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next == 0 || (next instanceof C0Z4H)) {
                            break;
                        }
                    } else {
                        next = 0;
                        break;
                    }
                }
                if (next instanceof C0Z4H) {
                    c0z4h = next;
                }
                c0z4h = c0z4h;
            }
            this.d = c0z4h;
            if (c0z4h != null) {
                c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(this, moduleContext, 8));
            }
        }
    }
}
