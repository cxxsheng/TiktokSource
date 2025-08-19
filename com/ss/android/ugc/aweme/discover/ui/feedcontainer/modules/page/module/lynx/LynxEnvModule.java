package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.lynx;

import X.C0Z2H;
import X.C0ZGD;
import X.C0ZHL;
import X.C893000Ytr;
import X.C893480Yud;
import X.C893510Yug;
import X.C897930Z4i;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LynxEnvModule extends BaseModule {
    public final C0ZGD d;
    public boolean e;
    public C893510Yug f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 680));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        C0ZHL c0zhlB0;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        super.onDetach();
        C0ZGD c0zgd = this.d;
        if (c0zgd != null && c0zgd.LIZ && (c0zhlB0 = B0()) != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks((FragmentManager.FragmentLifecycleCallbacks) this.g.getValue());
        }
    }

    public LynxEnvModule(C0ZGD c0zgd) {
        this.d = c0zgd;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        I0(z);
    }

    public final void I0(boolean z) {
        String strLJFF;
        C893510Yug c893510Yug;
        if (this.e != z) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                boolean z2 = c0zhlB0.LJ instanceof C0Z2H;
            }
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null && (strLJFF = C897930Z4i.LJFF(c0zhlB02)) != null && (c893510Yug = this.f) != null) {
                c893510Yug.bl1(new C893000Ytr(strLJFF, z), "search_fragment_status");
            }
        }
        this.e = z;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        this.f = C893480Yud.LIZ(moduleContext.LIZJ);
        C0ZGD c0zgd = this.d;
        if (c0zgd != null && c0zgd.LIZ) {
            moduleContext.LIZJ.getSupportFragmentManager().registerFragmentLifecycleCallbacks((FragmentManager.FragmentLifecycleCallbacks) this.g.getValue(), false);
        }
    }
}
