package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.optimize;

import X.AbstractC887860YlZ;
import X.C0Z4H;
import X.C0Z6C;
import X.C0Z73;
import X.C0Z84;
import X.C0ZHL;
import X.C1184710gpG;
import X.C1184720gpH;
import X.C1EKU;
import X.C884000YfL;
import X.C888150Ym2;
import X.C893980YvR;
import X.C896500YzV;
import X.C897930Z4i;
import X.C898510Z6o;
import X.C898760Z7n;
import X.InterfaceC2295641Emd;
import X.InterfaceC889970Yoy;
import X.InterfaceC891850Ys0;
import X.InterfaceC892290Ysi;
import X.InterfaceC896970Z0q;
import X.InterfaceC898660Z7d;
import Y.AObjectS77S0200000_21;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.optimize.ResponseStatus;
import com.ss.android.ugc.aweme.search.optimize.preload.PreloadCardConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.monitor.SearchPreloadMonitorExp;
import com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS103S1200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchOptimizeModule extends BaseModule implements C0Z6C, InterfaceC898660Z7d<FeedStructModel> {
    public final SearchOptimizeCore<FeedStructModel> d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public boolean h;

    public SearchOptimizeModule() {
        this(null);
    }

    @Override // X.C0Z6C
    public final void LJJJIL(Object model, C898760Z7n c898760Z7n) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.d.LJJJIL(model, c898760Z7n);
    }

    @Override // X.InterfaceC898660Z7d
    public final int l() {
        return 0;
    }

    @Override // X.InterfaceC898660Z7d
    public final C0Z84 T() {
        C0Z73 c0z73;
        InterfaceC2295641Emd<?> adapter = getAdapter();
        if (!(adapter instanceof C0Z73) || (c0z73 = (C0Z73) adapter) == null) {
            return null;
        }
        return c0z73.M;
    }

    @Override // X.InterfaceC898660Z7d
    public final FragmentActivity getActivity() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragmentActivity = c0zhlB0.LIZJ;
        } else {
            fragmentActivity = null;
        }
        Intrinsics.checkNotNull(fragmentActivity);
        return fragmentActivity;
    }

    @Override // X.InterfaceC898660Z7d
    public final String getPageName() {
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null) {
            return "unknown";
        }
        return c0zhlB0.LJ.LIZ;
    }

    @Override // X.InterfaceC898660Z7d
    public final boolean LLILLIZIL() {
        Fragment fragment;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            return C888150Ym2.LIZIZ(fragment);
        }
        return false;
    }

    @Override // X.InterfaceC898660Z7d
    public final InterfaceC2295641Emd<?> getAdapter() {
        RecyclerView.Adapter adapter = getRecyclerView().getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.CachalotAdapterWrapper");
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter2 = ((C1EKU) adapter).e;
        Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
        return (C0Z73) adapter2;
    }

    @Override // X.InterfaceC898660Z7d
    public final RecyclerView getRecyclerView() {
        View viewLJJIJL;
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) this.g.getValue();
        if (interfaceC891850Ys0 != null) {
            viewLJJIJL = interfaceC891850Ys0.LJJIJL();
        } else {
            viewLJJIJL = null;
        }
        Intrinsics.checkNotNull(viewLJJIJL, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        return (RecyclerView) viewLJJIJL;
    }

    @Override // X.InterfaceC898660Z7d
    public final List<FeedStructModel> LJIJ(Object model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return ((FeedModel) model).getFlatList();
    }

    @Override // X.InterfaceC898660Z7d
    public final int LJJIIJZLJL(Object model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return ((FeedModel) model).getFlatList().size();
    }

    @Override // X.InterfaceC898660Z7d
    public final InterfaceC889970Yoy LJJII(RecyclerView.ViewHolder viewHolder) {
        CachalotCard<?> cachalotCard;
        C896500YzV c896500YzV;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if ((viewHolder instanceof C896500YzV) && (c896500YzV = (C896500YzV) viewHolder) != null) {
            cachalotCard = c896500YzV.b;
        } else {
            cachalotCard = null;
        }
        if (!(cachalotCard instanceof InterfaceC889970Yoy)) {
            return null;
        }
        return (InterfaceC889970Yoy) cachalotCard;
    }

    @Override // X.InterfaceC898660Z7d
    public final InterfaceC892290Ysi k(RecyclerView.ViewHolder viewHolder) {
        CachalotCard<?> cachalotCard;
        C896500YzV c896500YzV;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if ((viewHolder instanceof C896500YzV) && (c896500YzV = (C896500YzV) viewHolder) != null) {
            cachalotCard = c896500YzV.b;
        } else {
            cachalotCard = null;
        }
        if (!(cachalotCard instanceof InterfaceC892290Ysi)) {
            return null;
        }
        return (InterfaceC892290Ysi) cachalotCard;
    }

    public SearchOptimizeModule(Object obj) {
        SearchOptimizeCore<FeedStructModel> searchOptimizeCore = new SearchOptimizeCore<>();
        this.d = searchOptimizeCore;
        searchOptimizeCore.a = this;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 697));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 699));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 698));
        this.h = true;
    }

    @Override // X.InterfaceC898660Z7d
    public final int LJIILIIL(FeedStructModel feedStructModel) {
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        FeedStructModel model = feedStructModel;
        Intrinsics.checkNotNullParameter(model, "model");
        RenderInfoItem renderInfoItem = model.getRenderInfoItem();
        Intrinsics.checkNotNull(renderInfoItem);
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) this.g.getValue();
        if (interfaceC891850Ys0 != null) {
            interfaceC896970Z0qA0 = interfaceC891850Ys0.a0();
        } else {
            interfaceC896970Z0qA0 = null;
        }
        Intrinsics.checkNotNull(interfaceC896970Z0qA0, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore");
        InterfaceC2295641Emd<?> adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
        RenderPipelineManager.IContext iContext = ((C0Z73) adapter).B;
        CachalotContext cachalotContext = ((GeneralFeedContainerCore) interfaceC896970Z0qA0).k;
        Intrinsics.checkNotNull(cachalotContext);
        return iContext.getCombinedTypeByRenderInfo(cachalotContext, renderInfoItem).getViewTypeInt();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        InterfaceC891850Ys0 interfaceC891850Ys0;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        this.d.LJII();
        C0Z4H c0z4h = (C0Z4H) this.f.getValue();
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(moduleContext, this, 20));
        }
        if (SearchPreloadMonitorExp.LIZ() && (interfaceC891850Ys0 = (InterfaceC891850Ys0) this.g.getValue()) != null) {
            interfaceC891850Ys0.LLII(moduleContext.LIZIZ, new AObjectS77S0200000_21(moduleContext, this, 21));
        }
    }

    public final String I0(String str) {
        String searchStyle;
        String enterSearchFrom;
        SearchResultParam searchResultParamLJIIIZ;
        SearchEnterParam searchEnterParam;
        SearchResultParam searchResultParamLJIIIZ2;
        SearchEnterParam searchEnterParam2;
        if (!Intrinsics.areEqual(str, "poi")) {
            return null;
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (searchResultParamLJIIIZ2 = C897930Z4i.LJIIIZ(c0zhlB0)) != null && (searchEnterParam2 = searchResultParamLJIIIZ2.getSearchEnterParam()) != null) {
            searchStyle = searchEnterParam2.getSearchStyle();
        } else {
            searchStyle = null;
        }
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB02)) != null && (searchEnterParam = searchResultParamLJIIIZ.getSearchEnterParam()) != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        if (!Intrinsics.areEqual(searchStyle, "life_mall_search") && (searchStyle != null || (!Intrinsics.areEqual(enterSearchFrom, "life_mall_channel") && !Intrinsics.areEqual(enterSearchFrom, "life_mall_channel_search")))) {
            return null;
        }
        return "life_mall_channel";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J0(C1184720gpH<C898510Z6o> response) {
        C1184710gpG c1184710gpG;
        C898510Z6o c898510Z6oH;
        Intrinsics.checkNotNullParameter(response, "response");
        if (!SearchPreloadMonitorExp.LIZ()) {
            return;
        }
        ResponseType responseType = response.LIZLLL;
        C898510Z6o c898510Z6o = null;
        if (responseType == ResponseType.COMMON) {
            C898510Z6o c898510Z6o2 = response.LIZIZ;
            if (c898510Z6o2 instanceof C898510Z6o) {
                c898510Z6o = c898510Z6o2;
            }
            this.d.LJIIJ(ResponseStatus.ON_COMMON_DATA_RECEIVED, K0(c898510Z6o));
            return;
        }
        if (responseType == ResponseType.CHUNK_STREAM && (response instanceof C1184710gpG) && (c1184710gpG = (C1184710gpG) response) != null) {
            C898510Z6o c898510Z6o3 = (C898510Z6o) c1184710gpG.LIZIZ;
            int i = C884000YfL.LIZ[c1184710gpG.LJ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return;
                        }
                        this.d.LJIIJ(ResponseStatus.ON_REAL_DATA_RECEIVED_AFTER_MISS, K0(c898510Z6o3));
                        return;
                    }
                    this.d.LJIIJ(ResponseStatus.FORECAST_MISS, null);
                    return;
                }
                SearchOptimizeCore<FeedStructModel> searchOptimizeCore = this.d;
                ResponseStatus responseStatus = ResponseStatus.FORECAST_HIT;
                AbstractC887860YlZ abstractC887860YlZ = (AbstractC887860YlZ) this.e.getValue();
                if (abstractC887860YlZ != null) {
                    c898510Z6oH = abstractC887860YlZ.h();
                } else {
                    c898510Z6oH = null;
                }
                if (c898510Z6oH instanceof C898510Z6o) {
                    c898510Z6o = c898510Z6oH;
                }
                searchOptimizeCore.LJIIJ(responseStatus, K0(c898510Z6o));
                return;
            }
            this.d.LJIIJ(ResponseStatus.ON_FORECAST_DATA_RECEIVED, K0(c898510Z6o3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0047 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C898710Z7i K0(X.C898510Z6o r14) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.optimize.SearchOptimizeModule.K0(X.0Z6o):X.0Z7i");
    }

    @Override // X.InterfaceC898660Z7d
    public final boolean LJIJI(PreloadCardConfig preloadCardConfig, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(preloadCardConfig, "preloadCardConfig");
        return true;
    }

    @Override // X.InterfaceC898660Z7d
    public final void m(RecyclerView.ViewHolder viewHolder, Object obj) {
        C896500YzV c896500YzV;
        FeedStructModel model = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(model, "model");
        CachalotCard<?> cachalotCard = null;
        if ((viewHolder instanceof C896500YzV) && (c896500YzV = (C896500YzV) viewHolder) != null) {
            cachalotCard = c896500YzV.b;
        }
        Intrinsics.checkNotNull(cachalotCard, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard<*>");
        cachalotCard.bind(model, 0, true, false);
    }

    @Override // X.InterfaceC898660Z7d
    public final void LJIL(String schema, Function0<Unit> callback) throws Throwable {
        String strLJIIJ;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ISearchDynamicHost.LIZ.getClass();
        ISearchDynamicHost iSearchDynamicHostLIZIZ = C893980YvR.LIZIZ();
        if (iSearchDynamicHostLIZIZ != null) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                strLJIIJ = C897930Z4i.LJIIJ(c0zhlB0);
            } else {
                strLJIIJ = null;
            }
            String strLJI = iSearchDynamicHostLIZIZ.LJI(schema, strLJIIJ);
            if (strLJI != null) {
                ForestLoader.loadAsync$default(ForestLoader.INSTANCE, null, strLJI, "ttnet", Scene.LYNX_TEMPLATE, UUID.randomUUID().toString(), null, false, null, new ALambdaS103S1200000_21(this, (SearchOptimizeModule) strLJI, (String) callback, (Function0<Unit>) 1), 225, null);
            }
        }
    }

    @Override // X.InterfaceC898660Z7d
    public final Object LJJIJIIJIL(int i, String schema, String rawData) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        DynamicCardData dynamicCardData = new DynamicCardData();
        dynamicCardData.setSchema(schema);
        dynamicCardData.setRawData(rawData);
        dynamicCardData.setFromPreload(true);
        RenderInfoItem renderInfoItem = new RenderInfoItem();
        renderInfoItem.LJI(ProfileManager.VERSION);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", "999");
        jsonObject.addProperty("schema", schema);
        jsonObject.addProperty("is_from_search_preload", Boolean.TRUE);
        renderInfoItem.LJ(jsonObject);
        FeedStructModel feedStructModel = new FeedStructModel();
        feedStructModel.setRenderInfoItem(renderInfoItem);
        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
        if (businessDataItem != null) {
            businessDataItem.setData(dynamicCardData);
        }
        feedStructModel.store().get("data").setData(dynamicCardData);
        feedStructModel.setFeedModel(new FeedModel());
        return feedStructModel;
    }
}
