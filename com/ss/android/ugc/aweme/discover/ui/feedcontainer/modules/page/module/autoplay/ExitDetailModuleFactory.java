package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay;

import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes12.dex */
public class ExitDetailModuleFactory implements IModule.IFactory {
    public static volatile ExitDetailModuleFactory LIZ;

    public static ExitDetailModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (ExitDetailModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new ExitDetailModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "exit_detail";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new BaseModule() { // from class: X.0YYw
            @Subscribe
            public final void onVideoEvent(C21629419e5 event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
            public final void onPause() {
                boolean zPush = SceneContextTracker.push(this, "onPause", "business");
                super.onPause();
                SceneContextTracker.pop(zPush);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
            public final void onResume() {
                boolean zPush = SceneContextTracker.push(this, "onResume", "business");
                super.onResume();
                SceneContextTracker.pop(zPush);
                EventBusWrapper.register(this);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
            public final void onStop() {
                boolean zPush = SceneContextTracker.push(this, "onStop", "business");
                super.onStop();
                SceneContextTracker.pop(zPush);
                EventBusWrapper.unregister(this);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void LLLLLLLZIL(C0ZHL moduleContext) {
                Object next;
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.LLLLLLLZIL(moduleContext);
                Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
                do {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                } while (!(next instanceof InterfaceC887430Yks));
                boolean z = next instanceof InterfaceC887430Yks;
            }
        };
    }
}
