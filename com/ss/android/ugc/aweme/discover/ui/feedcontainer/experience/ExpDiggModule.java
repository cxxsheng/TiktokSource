package com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience;

import X.C0ZHL;
import X.C1074350dxG;
import X.C1074380dxJ;
import X.C884490Yg8;
import X.C898510Z6o;
import X.InterfaceC887880Ylb;
import android.content.Context;
import androidx.core.util.Pair;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.ExpCachalotFeedViewModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.h;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ExpDiggModule extends BaseModule {
    public InterfaceC887880Ylb<?, C898510Z6o> d;
    public ExpCachalotFeedViewModule f;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(290));
    public final C884490Yg8 g = new h() { // from class: X.0Yg8
        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final void oZ(Exception exc, Aweme aweme) {
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final void onItemDiggSuccess(Pair<String, Integer> pair) {
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final void setPresenter(C1074340dxF c1074340dxF) {
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final boolean isViewValid() {
            return this.a.C0();
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final Context getContext() {
            Context context;
            C0ZHL c0zhlB0 = this.a.B0();
            if (c0zhlB0 != null) {
                context = c0zhlB0.LIZ;
            } else {
                context = null;
            }
            Intrinsics.checkNotNull(context);
            return context;
        }
    };

    public final C1074350dxG I0() {
        return (C1074350dxG) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        I0().unBindView();
        I0().unBindModel();
        C1074350dxG c1074350dxGI0 = I0();
        c1074350dxGI0.getClass();
        EventBusWrapper.unregister(c1074350dxGI0);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        C1074350dxG c1074350dxGI0 = I0();
        c1074350dxGI0.getClass();
        EventBusWrapper.register(c1074350dxGI0);
        I0().bindModel(new C1074380dxJ());
        I0().LJJ(this.g);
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
                if (next instanceof InterfaceC887880Ylb) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC887880Ylb)) {
            next = null;
        }
        this.d = (InterfaceC887880Ylb) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof ExpCachalotFeedViewModule)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof ExpCachalotFeedViewModule) {
            obj = next2;
        }
        ExpCachalotFeedViewModule expCachalotFeedViewModule = (ExpCachalotFeedViewModule) obj;
        this.f = expCachalotFeedViewModule;
        if (expCachalotFeedViewModule != null) {
            expCachalotFeedViewModule.f(C1074350dxG.class, new ALambdaS852S0100000_21(this, 571));
        }
    }
}
