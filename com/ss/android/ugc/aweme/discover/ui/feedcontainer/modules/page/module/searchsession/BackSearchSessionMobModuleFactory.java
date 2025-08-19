package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.searchsession;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.mob.MobUtilsKt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.search.visualsearch.mob.BackSearchSessionMobEvent;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class BackSearchSessionMobModuleFactory implements IModule.IFactory {
    public static volatile BackSearchSessionMobModuleFactory LIZ;

    public static BackSearchSessionMobModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (BackSearchSessionMobModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new BackSearchSessionMobModuleFactory();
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
        return "back_search_session_mob_module";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new BaseModule() { // from class: X.0YYx
            public InterfaceC887880Ylb<?, C898510Z6o> d;
            public long e = -1;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
            public final void onPause() {
                boolean zPush = SceneContextTracker.push(this, "onPause", "business");
                super.onPause();
                SceneContextTracker.pop(zPush);
                this.e = System.currentTimeMillis();
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
            public final void onResume() {
                Fragment fragment;
                String str;
                Map<String, Object> mapLIZJ;
                C898510Z6o c898510Z6oH;
                C898510Z6o c898510Z6oH2;
                BusinessConfig businessConfig;
                Map<String, String> nextPage;
                String str2;
                boolean zPush = SceneContextTracker.push(this, "onResume", "business");
                super.onResume();
                SceneContextTracker.pop(zPush);
                if (this.e != -1) {
                    C0ZHL c0zhlB0 = B0();
                    Fragment fragment2 = null;
                    if (c0zhlB0 != null) {
                        fragment = c0zhlB0.LIZIZ;
                    } else {
                        fragment = null;
                    }
                    C880420YYz c880420YYzLIZ = C880410YYy.LIZ(fragment);
                    String str3 = "";
                    if (c880420YYzLIZ == null || (str = c880420YYzLIZ.a) == null) {
                        str = "";
                    }
                    if (TextUtils.isEmpty(str)) {
                        InterfaceC887880Ylb<?, C898510Z6o> interfaceC887880Ylb = this.d;
                        if (interfaceC887880Ylb != null && (c898510Z6oH2 = interfaceC887880Ylb.h()) != null && (businessConfig = c898510Z6oH2.c) != null && (nextPage = businessConfig.getNextPage()) != null && (str2 = nextPage.get("search_id")) != null) {
                            str3 = str2;
                        }
                        str = str3;
                    }
                    BackSearchSessionMobEvent backSearchSessionMobEvent = new BackSearchSessionMobEvent();
                    InterfaceC887880Ylb<?, C898510Z6o> interfaceC887880Ylb2 = this.d;
                    if (interfaceC887880Ylb2 != null && (c898510Z6oH = interfaceC887880Ylb2.h()) != null) {
                        mapLIZJ = MobUtilsKt.LIZJ(c898510Z6oH);
                    } else {
                        mapLIZJ = null;
                    }
                    backSearchSessionMobEvent.LJJ(mapLIZJ, false);
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    C0ZHL c0zhlB02 = B0();
                    if (c0zhlB02 != null) {
                        fragment2 = c0zhlB02.LIZIZ;
                    }
                    PageFinder pageFinderVia = PageFinder.via(fragment2);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    backSearchSessionMobEvent.LJJIIZ(btmSDK.createReportParams("c0.d0", pageFinderVia));
                    backSearchSessionMobEvent.LJJLL(str);
                    backSearchSessionMobEvent.LJJJLIIL(System.currentTimeMillis() - this.e);
                    backSearchSessionMobEvent.post();
                    this.e = -1L;
                }
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void LLLLLLLZIL(C0ZHL moduleContext) {
                Object obj2;
                Object next;
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.LLLLLLLZIL(moduleContext);
                Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
                while (true) {
                    obj2 = null;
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
                if (next instanceof InterfaceC887880Ylb) {
                    obj2 = next;
                }
                this.d = (InterfaceC887880Ylb) obj2;
                C888150Ym2.LIZ(moduleContext.LIZIZ);
            }
        };
    }
}
