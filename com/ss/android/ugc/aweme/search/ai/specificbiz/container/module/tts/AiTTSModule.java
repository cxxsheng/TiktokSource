package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.tts;

import X.C0K28;
import X.C0Z4V;
import X.C0ZHL;
import X.C1200490hEi;
import X.C1203440hJT;
import X.C1203740hJx;
import X.C1203750hJy;
import X.C1203960hKJ;
import X.C1205140hMD;
import X.C1206370hOC;
import X.C1206620hOb;
import X.C1206640hOd;
import X.C898510Z6o;
import X.InterfaceC1204520hLD;
import X.InterfaceC891850Ys0;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiTTSViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS202S1100000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiTTSModule extends BaseModule {
    public final C1200490hEi d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public String h;
    public final Lazy i;

    public final AiTTSViewModel I0() {
        return (AiTTSViewModel) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        InterfaceC1204520hLD interfaceC1204520hLD;
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        AiTTSViewModel aiTTSViewModelI0 = I0();
        if (aiTTSViewModelI0 != null && (interfaceC1204520hLD = aiTTSViewModelI0.a) != null) {
            interfaceC1204520hLD.onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        InterfaceC1204520hLD interfaceC1204520hLD;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        AiTTSViewModel aiTTSViewModelI0 = I0();
        if (aiTTSViewModelI0 != null && (interfaceC1204520hLD = aiTTSViewModelI0.a) != null) {
            interfaceC1204520hLD.onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        AiTTSViewModel aiTTSViewModelI0;
        InterfaceC1204520hLD interfaceC1204520hLD;
        InterfaceC1204520hLD interfaceC1204520hLD2;
        String strLJ;
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        if (this.d.LIZJ) {
            AiTTSViewModel aiTTSViewModelI02 = I0();
            if ((aiTTSViewModelI02 == null || (interfaceC1204520hLD2 = aiTTSViewModelI02.a) == null || (strLJ = interfaceC1204520hLD2.LJ()) == null || Intrinsics.areEqual(strLJ, String.valueOf(hashCode()))) && (aiTTSViewModelI0 = I0()) != null && (interfaceC1204520hLD = aiTTSViewModelI0.a) != null) {
                interfaceC1204520hLD.onDestroy();
            }
        }
    }

    public AiTTSModule(C1200490hEi moduleConfig) {
        Intrinsics.checkNotNullParameter(moduleConfig, "moduleConfig");
        this.d = moduleConfig;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 865));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 770));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 771));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 769));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        String strValueOf;
        InterfaceC1204520hLD interfaceC1204520hLD;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        AiContainerScene aiContainerSceneLIZIZ = C1206370hOC.LIZIZ(moduleContext.LJ.LIZ);
        if (aiContainerSceneLIZIZ != AiContainerScene.HUBBLE_NEW_FEED) {
            C1200490hEi c1200490hEi = this.d;
            if (!c1200490hEi.LJFF && c1200490hEi.LIZIZ) {
                if (c1200490hEi.LJ) {
                    strValueOf = String.valueOf(hashCode());
                } else {
                    strValueOf = null;
                }
                FragmentActivity fragmentActivity = moduleContext.LIZJ;
                C1200490hEi c1200490hEi2 = this.d;
                C1206640hOd c1206640hOd = new C1206640hOd(fragmentActivity, new C1206620hOb(c1200490hEi2.LIZ, aiContainerSceneLIZIZ, c1200490hEi2.LIZLLL, strValueOf), null, moduleContext.LIZIZ, 4);
                AiTTSViewModel aiTTSViewModelI0 = I0();
                if (aiTTSViewModelI0 != null && (interfaceC1204520hLD = aiTTSViewModelI0.a) != null) {
                    interfaceC1204520hLD.onDestroy();
                }
                AiTTSViewModel aiTTSViewModelI02 = I0();
                if (aiTTSViewModelI02 != null) {
                    aiTTSViewModelI02.a = c1206640hOd;
                }
                if (aiContainerSceneLIZIZ == AiContainerScene.MAIN_BOT) {
                    boolean z = C1203960hKJ.LIZ;
                    C1203960hKJ.LIZ(moduleContext.LIZJ);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        String strValueOf;
        NextLiveData<String> nextLiveData;
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<Long> nextLiveData2;
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<C1203440hJT> nextLiveData3;
        InterfaceC1204520hLD interfaceC1204520hLD;
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        if (this.d.LJ) {
            strValueOf = String.valueOf(hashCode());
        } else {
            strValueOf = null;
        }
        C0Z4V c0z4v = (C0Z4V) this.i.getValue();
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null) {
            interfaceC891850Ys0LJIILIIL.f(C1200490hEi.class, new ALambdaS202S1100000_26(this, strValueOf, 2));
        }
        AiTTSViewModel aiTTSViewModelI0 = I0();
        if (aiTTSViewModelI0 != null && (interfaceC1204520hLD = aiTTSViewModelI0.a) != null) {
            interfaceC1204520hLD.LIZJ();
        }
        C1203740hJx c1203740hJx = (C1203740hJx) this.g.getValue();
        if (c1203740hJx != null && (nextLiveData3 = c1203740hJx.e) != null) {
            nextLiveData3.observe(moduleContext.LIZIZ, new C0K28(new ALambdaS499S0200000_26(moduleContext, this, 67)));
        }
        C1203740hJx c1203740hJx2 = (C1203740hJx) this.g.getValue();
        if (c1203740hJx2 != null && (nextLiveData2 = c1203740hJx2.f) != null) {
            nextLiveData2.observe(moduleContext.LIZIZ, new C0K28(new ALambdaS910S0100000_26(this, 372)));
        }
        C1203750hJy c1203750hJy = (C1203750hJy) this.e.getValue();
        if (c1203750hJy != null && (nextLiveData = c1203750hJy.g) != null) {
            nextLiveData.observe(moduleContext.LIZIZ, new C0K28(new ALambdaS910S0100000_26(this, 373)));
        }
    }
}
