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
import com.ss.android.ugc.aweme.search.visualsearch.mob.SearchSessionFinishMobEvent;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SearchSessionFinishModuleFactory implements IModule.IFactory {
    public static volatile SearchSessionFinishModuleFactory LIZ;

    public static SearchSessionFinishModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchSessionFinishModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchSessionFinishModuleFactory();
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
        return "search_session_finish_mob_module";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new BaseModule() { // from class: X.0YZ0
            public long d = -1;
            public InterfaceC887880Ylb<?, C898510Z6o> e;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
            public final void onResume() {
                boolean zPush = SceneContextTracker.push(this, "onResume", "business");
                super.onResume();
                SceneContextTracker.pop(zPush);
                this.d = System.currentTimeMillis();
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
            public final void onPause() {
                Fragment fragment;
                String str;
                Map<String, Object> mapLIZJ;
                C898510Z6o c898510Z6oH;
                C898510Z6o c898510Z6oH2;
                BusinessConfig businessConfig;
                Map<String, String> nextPage;
                String str2;
                boolean zPush = SceneContextTracker.push(this, "onPause", "business");
                super.onPause();
                SceneContextTracker.pop(zPush);
                if (this.d != -1) {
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
                        InterfaceC887880Ylb<?, C898510Z6o> interfaceC887880Ylb = this.e;
                        if (interfaceC887880Ylb != null && (c898510Z6oH2 = interfaceC887880Ylb.h()) != null && (businessConfig = c898510Z6oH2.c) != null && (nextPage = businessConfig.getNextPage()) != null && (str2 = nextPage.get("search_id")) != null) {
                            str3 = str2;
                        }
                        str = str3;
                    }
                    SearchSessionFinishMobEvent searchSessionFinishMobEvent = new SearchSessionFinishMobEvent();
                    InterfaceC887880Ylb<?, C898510Z6o> interfaceC887880Ylb2 = this.e;
                    if (interfaceC887880Ylb2 != null && (c898510Z6oH = interfaceC887880Ylb2.h()) != null) {
                        mapLIZJ = MobUtilsKt.LIZJ(c898510Z6oH);
                    } else {
                        mapLIZJ = null;
                    }
                    searchSessionFinishMobEvent.LJJ(mapLIZJ, false);
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    C0ZHL c0zhlB02 = B0();
                    if (c0zhlB02 != null) {
                        fragment2 = c0zhlB02.LIZIZ;
                    }
                    PageFinder pageFinderVia = PageFinder.via(fragment2);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    searchSessionFinishMobEvent.LJJIIZ(btmSDK.createReportParams("c0.d0", pageFinderVia));
                    searchSessionFinishMobEvent.LJJLL(str);
                    searchSessionFinishMobEvent.LJJJLIIL(System.currentTimeMillis() - this.d);
                    searchSessionFinishMobEvent.post();
                    this.d = -1L;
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
                this.e = (InterfaceC887880Ylb) obj2;
                C888150Ym2.LIZ(moduleContext.LIZIZ);
            }
        };
    }
}
