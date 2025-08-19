package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import X.C0YSH;
import X.C0Z14;
import X.C0Z2H;
import X.C0Z4H;
import X.C0ZHL;
import X.C1178820gfl;
import X.C1184950gpe;
import X.C1184960gpf;
import X.C1972707hK;
import X.C898070Z4w;
import X.C898510Z6o;
import X.InterfaceC891850Ys0;
import Y.AObjectS77S0200000_21;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.discover.base.Reducer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.life.service.SearchLifeService;
import com.ss.android.ugc.aweme.search.components.absettings.ClosePushMobProviderExperiment;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class PoiDataHandleModule extends CachalotDataHandleModule {
    public InterfaceC891850Ys0<?> g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 658));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule
    public final boolean L0() {
        Lazy lazy = ClosePushMobProviderExperiment.LIZ;
        return ClosePushMobProviderExperiment.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        SearchLifeService.LJIIJ().LJIIIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.CachalotDataHandleModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z4H) {
            obj = next;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(this, moduleContext, 15));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC891850Ys0) {
            obj = next;
        }
        this.g = (InterfaceC891850Ys0) obj;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.CachalotDataHandleModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule
    public final void K0(RequestType requestType, ResponseType responseType, C898510Z6o result) {
        PageConfig pageConfig;
        String str;
        String strLIZ;
        Fragment fragment;
        Fragment fragment2;
        String keyword;
        Fragment fragment3;
        SearchResultParam searchResultParam;
        String searchFrom;
        SearchResultParam searchResultParam2;
        C0Z2H c0z2h;
        String str2;
        JsonObject businessConfigJson;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(result, "result");
        super.K0(requestType, responseType, result);
        C1178820gfl c1178820gfl = (C1178820gfl) this.h.getValue();
        SearchResultParam searchResultParam3 = null;
        if (c1178820gfl != null) {
            Gson gson = C898070Z4w.LIZ;
            try {
                businessConfigJson = result.getBusinessConfigJson();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.fee10", "tarpoina", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (businessConfigJson != null && (asJsonObject = businessConfigJson.getAsJsonObject("life_service_global")) != null && (jsonElement = asJsonObject.get("target_poi_id")) != null) {
                str2 = (String) C898070Z4w.LIZ.fromJson(jsonElement, String.class);
            } else {
                str2 = null;
            }
            c1178820gfl.a = str2;
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            pageConfig = c0zhlB0.LJ;
        } else {
            pageConfig = null;
        }
        if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null) {
            str = c0z2h.LIZLLL;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "life_service_video")) {
            ItemMobParam.LJLIL.getClass();
            ItemMobParam itemMobParam = new ItemMobParam();
            String searchId = O0();
            Intrinsics.checkNotNullParameter(searchId, "searchId");
            itemMobParam.LJIIL = searchId;
            itemMobParam.LJII = "search_result_lifeservice_video";
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                fragment2 = c0zhlB02.LIZIZ;
            } else {
                fragment2 = null;
            }
            C0Z14 c0z14LIZ = C0YSH.LIZ(fragment2);
            String str3 = "";
            if (c0z14LIZ == null || (searchResultParam2 = c0z14LIZ.a) == null || (keyword = searchResultParam2.getKeyword()) == null) {
                keyword = "";
            }
            itemMobParam.LJFF = keyword;
            IAwemeService iAwemeService = Reducer.LIZ;
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null) {
                fragment3 = c0zhlB03.LIZIZ;
            } else {
                fragment3 = null;
            }
            C0Z14 c0z14LIZ2 = C0YSH.LIZ(fragment3);
            if (c0z14LIZ2 != null && (searchResultParam = c0z14LIZ2.a) != null && (searchFrom = searchResultParam.getSearchFrom()) != null) {
                str3 = searchFrom;
            }
            Reducer.LIZ(result, str3, result.size(), itemMobParam);
        }
        LogPbBean logPb = result.getLogPb();
        if (requestType == RequestType.REFRESH) {
            strLIZ = C1972707hK.LIZ.LIZ(logPb);
        } else {
            strLIZ = null;
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.g;
        if (interfaceC891850Ys0 != null) {
            interfaceC891850Ys0.A("log_pb", strLIZ);
        }
        C0ZHL c0zhlB04 = B0();
        if (c0zhlB04 != null) {
            fragment = c0zhlB04.LIZIZ;
        } else {
            fragment = null;
        }
        C0Z14 c0z14LIZ3 = C0YSH.LIZ(fragment);
        if (c0z14LIZ3 != null) {
            searchResultParam3 = c0z14LIZ3.a;
        }
        C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(searchResultParam3);
        c1184960gpfLIZIZ.LIZJ(result.getFlatList().size());
        c1184960gpfLIZIZ.LIZIZ(O0());
        c1184960gpfLIZIZ.LIZ();
    }
}
