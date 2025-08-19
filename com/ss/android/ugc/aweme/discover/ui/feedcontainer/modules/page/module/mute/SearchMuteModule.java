package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mute;

import X.C0Z12;
import X.C0Z4H;
import X.C0ZHL;
import X.C898510Z6o;
import X.C899820ZBp;
import X.InterfaceC881310Yb0;
import Y.AObjectS159S0100000_21;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMuteModule extends BaseModule implements InterfaceC881310Yb0 {
    public C899820ZBp d;
    public C0Z4H<C898510Z6o> e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 694));
    public boolean g;

    @Override // X.InterfaceC881310Yb0
    public final C899820ZBp F() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        IMuteModeChangeListener muteListener;
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        MuteModeService muteModeService = MuteModeService.LIZIZ;
        C899820ZBp c899820ZBp = this.d;
        if (c899820ZBp != null) {
            muteListener = c899820ZBp.getMuteListener();
        } else {
            muteListener = null;
        }
        muteModeService.removeMuteStatusChangeListener(muteListener);
    }

    public final void I0(C898510Z6o c898510Z6o) {
        C899820ZBp c899820ZBp;
        List<FeedStructModel> flatList;
        Boolean boolValueOf;
        if ((c898510Z6o == null || (flatList = c898510Z6o.getFlatList()) == null || (boolValueOf = Boolean.valueOf(flatList.isEmpty())) == null || Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) && (c899820ZBp = this.d) != null) {
            c899820ZBp.LIZ(null, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        if (this.d == null) {
            this.d = new C899820ZBp(moduleContext.LIZ, moduleContext.LIZIZ);
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0Z4H)) {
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
        C0Z4H<C898510Z6o> c0z4h = (C0Z4H) next;
        this.e = c0z4h;
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 289));
        }
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0Z12) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof C0Z12) {
            obj = next2;
        }
        C0Z12 c0z12 = (C0Z12) obj;
        if (c0z12 != null) {
            c0z12.LJLLILLLL(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 290));
        }
    }
}
