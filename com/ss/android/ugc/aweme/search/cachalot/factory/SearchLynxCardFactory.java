package com.ss.android.ugc.aweme.search.cachalot.factory;

import X.AbstractC878530YRs;
import X.AbstractC887860YlZ;
import X.AbstractC893690Yuy;
import X.C013R;
import X.C021P;
import X.C0YD0;
import X.C0YIB;
import X.C1074360dxH;
import X.C1074380dxJ;
import X.C1168060gOP;
import X.C1168140gOX;
import X.C1532150pre;
import X.C869210Xwa;
import X.C871410Y0i;
import X.C874120YAt;
import X.C876030YIc;
import X.C882290Yca;
import X.C883010Ydk;
import X.C889980Yoz;
import X.C890030Yp4;
import X.C892080YsN;
import X.C892190YsY;
import X.C893910YvK;
import X.C894520YwJ;
import X.C897930Z4i;
import X.C898070Z4w;
import X.C898510Z6o;
import X.C899040Z8p;
import X.InterfaceC880970YaS;
import X.InterfaceC887430Yks;
import X.InterfaceC896640Yzj;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.LayoutHelper;
import com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.discover.absettings.SearchAutoPlayStaticBlacklist;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate;
import com.ss.android.ugc.aweme.discover.lynx.viewholder.SearchMixBulletViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.SearchCloudTabConfigSettings;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchLiveLynxCardOpt;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.search.abtest.experiment.MergeSearchCommonCardExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDeprecateAutoPlayWhiteListExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.cachalot.factory.SearchLynxCardFactory;
import com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.CachalotDynamicCard;
import com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.CachalotDynamicCardUnion;
import com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.MixCachalotDynamicCard;
import com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.VerticalCachalotDynamicCard;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayConfig;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayConfigExperiment;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.intermediate.dynamic.SearchIntermediateCachalotCard;
import com.ss.android.ugc.aweme.search.intermediate.fallback.SearchIntermediateFallbackCard;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class SearchLynxCardFactory extends AbstractC878530YRs<C890030Yp4> {
    public static volatile SearchLynxCardFactory LIZJ;
    public final String LIZIZ = ProfileManager.VERSION;

    public static SearchLynxCardFactory LIZIZ() {
        if (LIZJ == null) {
            synchronized (SearchLynxCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchLynxCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public String getCardType() {
        return null;
    }

    @Deprecated(message = "will be remove, use CachalotDynamicCard")
    public static final class CachalotCardImpl extends AbstractC893690Yuy<C890030Yp4> {
        public final CachalotContext b;
        public final String c;
        public final Lazy d;
        public final View e;

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final View getView() {
            return this.e;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final void afterAsyncBind() {
            C889980Yoz c889980Yoz;
            SearchBulletDelegate searchBulletDelegate;
            if (this.d.getValue() instanceof C889980Yoz) {
                AbsSearchViewHolder absSearchViewHolder = (AbsSearchViewHolder) this.d.getValue();
                if ((absSearchViewHolder instanceof C889980Yoz) && (c889980Yoz = (C889980Yoz) absSearchViewHolder) != null && (searchBulletDelegate = c889980Yoz.f2638m) != null) {
                    searchBulletDelegate.LJLJI();
                }
            }
        }

        public final boolean LJJLIIIJILLIZJL(String str) {
            if (!Intrinsics.areEqual(str, "general") && !Intrinsics.areEqual(str, "new") && !Intrinsics.areEqual(str, "hot")) {
                return false;
            }
            return true;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final Object onParseData(FeedStructModel model) {
            Object data;
            Object data2;
            RenderInfoItem renderInfoItem;
            JsonObject jsonObjectLIZ;
            String string;
            String asString;
            String string2;
            DynamicPatch dynamicPatch;
            Intrinsics.checkNotNullParameter(model, "model");
            C890030Yp4 c890030Yp4 = new C890030Yp4();
            BusinessDataItem businessDataItem = model.getBusinessDataItem();
            String asString2 = null;
            if (businessDataItem != null) {
                data = businessDataItem.getData();
            } else {
                data = null;
            }
            if ((data instanceof LinkedTreeMap) && data != null) {
                Gson gson = RenderPipelineManager.INSTANCE.getGson();
                c890030Yp4.LIZ = (DynamicPatch) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJsonTree(gson, data), DynamicPatch.class);
            }
            BusinessDataItem businessDataItem2 = model.getBusinessDataItem();
            if (businessDataItem2 != null) {
                data2 = businessDataItem2.getData();
            } else {
                data2 = null;
            }
            if ((data2 instanceof DynamicPatch) && (dynamicPatch = (DynamicPatch) data2) != null) {
                c890030Yp4.LIZ = dynamicPatch;
            }
            DynamicPatch dynamicPatch2 = c890030Yp4.LIZ;
            if (dynamicPatch2 != null && (renderInfoItem = model.getRenderInfoItem()) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null) {
                Lazy lazy = SearchTools.LIZ;
                JsonElement jsonElement = jsonObjectLIZ.get("height");
                String str = "";
                if (jsonElement == null || (string = jsonElement.toString()) == null) {
                    string = "";
                }
                dynamicPatch2.setHeight(SearchTools.LJIJJ(string));
                JsonElement jsonElement2 = jsonObjectLIZ.get("width");
                if (jsonElement2 != null && (string2 = jsonElement2.toString()) != null) {
                    str = string2;
                }
                dynamicPatch2.setWidth(SearchTools.LJIJJ(str));
                JsonElement jsonElement3 = jsonObjectLIZ.get("schema");
                if ((jsonElement3 instanceof JsonPrimitive) && jsonElement3 != null) {
                    asString = jsonElement3.getAsString();
                } else {
                    asString = null;
                }
                dynamicPatch2.setSchema(asString);
                JsonElement jsonElement4 = jsonObjectLIZ.get("card_type_name");
                if ((jsonElement4 instanceof JsonPrimitive) && jsonElement4 != null) {
                    asString2 = jsonElement4.getAsString();
                }
                dynamicPatch2.setCardTypeName(asString2);
            }
            c890030Yp4.LIZIZ = model.getLogPbBean();
            return c890030Yp4;
        }

        /* JADX WARN: Removed duplicated region for block: B:108:0x01e5  */
        /* JADX WARN: Removed duplicated region for block: B:109:0x01e7  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0172  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x017c  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x01aa  */
        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final org.json.JSONObject onParseLog(com.ss.ugc.android.cachalot.core.model.FeedStructModel r11) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 508
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.cachalot.factory.SearchLynxCardFactory.CachalotCardImpl.onParseLog(com.ss.ugc.android.cachalot.core.model.FeedStructModel):org.json.JSONObject");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CachalotCardImpl(CachalotContext cachalotContext, ViewGroup parent) {
            super(cachalotContext);
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.b = cachalotContext;
            this.c = cachalotContext.LIZIZ;
            Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS546S0200000_21(this, parent, 72));
            this.d = lazy;
            View itemView = ((RecyclerView.ViewHolder) lazy.getValue()).itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            this.e = itemView;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:110:0x01f9 A[PHI: r13
          0x01f9: PHI (r13v12 java.lang.String) = (r13v9 java.lang.String), (r13v13 java.lang.String) binds: [B:109:0x01f7, B:107:0x01f4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:112:0x01fd A[PHI: r13
          0x01fd: PHI (r13v11 java.lang.String) = (r13v9 java.lang.String), (r13v12 java.lang.String) binds: [B:109:0x01f7, B:111:0x01fb] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0113 A[PHI: r4 r6
          0x0113: PHI (r4v15 java.lang.String) = (r4v18 java.lang.String), (r4v19 java.lang.String) binds: [B:63:0x0111, B:61:0x010e] A[DONT_GENERATE, DONT_INLINE]
          0x0113: PHI (r6v30 int) = (r6v33 int), (r6v34 int) binds: [B:63:0x0111, B:61:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0119 A[PHI: r4 r6
          0x0119: PHI (r4v17 java.lang.String) = (r4v15 java.lang.String), (r4v18 java.lang.String) binds: [B:65:0x0117, B:63:0x0111] A[DONT_GENERATE, DONT_INLINE]
          0x0119: PHI (r6v32 int) = (r6v30 int), (r6v33 int) binds: [B:65:0x0117, B:63:0x0111] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onBindData(java.lang.Object r20, org.json.JSONObject r21) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 1728
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.cachalot.factory.SearchLynxCardFactory.CachalotCardImpl.onBindData(java.lang.Object, org.json.JSONObject):void");
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final void onBindFinish(CachalotEvent cachalotEvent, FeedStructModel model, Object obj) {
            DynamicPatch dynamicPatch;
            JsonObject jsonObjectLIZ;
            JsonElement jsonElement;
            String asString;
            C893910YvK c893910YvK;
            C893910YvK c893910YvK2;
            C890030Yp4 c890030Yp4 = (C890030Yp4) obj;
            Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
            Intrinsics.checkNotNullParameter(model, "model");
            super.onBindFinish(cachalotEvent, model, c890030Yp4);
            if (c890030Yp4 != null && (dynamicPatch = c890030Yp4.LIZ) != null) {
                String schema = dynamicPatch.getSchema();
                if (schema != null && (c893910YvK2 = cachalotEvent.LIZLLL) != null) {
                    c893910YvK2.LIZ("lynx_schema", schema);
                }
                RenderInfoItem renderInfoItem = model.getRenderInfoItem();
                if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("card_type_name")) != null && (asString = jsonElement.getAsString()) != null && (c893910YvK = cachalotEvent.LIZLLL) != null) {
                    c893910YvK.LIZ("card_type_name", asString);
                }
            }
        }
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getRenderType() {
        return this.LIZIZ;
    }

    @Deprecated(message = "will be remove, use MixCachalotDynamicCard")
    public static final class MixSearchCachalotCardImpl extends SearchCommonCard<DynamicCardData> implements InterfaceC880970YaS, InterfaceC896640Yzj {
        public final String A;
        public final Lazy B;
        public final Lazy C;
        public final CachalotContext z;

        @Override // X.InterfaceC880970YaS
        public final int LJIIJ() {
            return getBindPosition();
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final void afterAsyncBind() {
            LJLJJL().LLI();
        }

        @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
        public final Object getContainer() {
            return LJLJJL();
        }

        @Override // X.InterfaceC880970YaS
        public final void LJIJ() {
            SearchMixBulletViewHolder searchMixBulletViewHolderLJLJJL = LJLJJL();
            searchMixBulletViewHolderLJLJJL.V0(searchMixBulletViewHolderLJLJJL.o(), false);
        }

        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
        public final View LJJLIIJ() {
            View itemView = LJLJJL().itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            return itemView;
        }

        public final SearchMixBulletViewHolder LJLJJL() {
            return (SearchMixBulletViewHolder) this.C.getValue();
        }

        @Override // X.InterfaceC880970YaS
        public final void LIZJ(int i) {
            LJLJJL().Z0(i, null, null);
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final JSONObject onParseLog(FeedStructModel model) {
            String searchFrom;
            Intrinsics.checkNotNullParameter(model, "model");
            JSONObject jSONObjectOnParseLog = super.onParseLog(model);
            SearchJson searchJson = SearchJson.LIZ;
            String str = this.A;
            searchJson.getClass();
            SearchJson.LJFF(jSONObjectOnParseLog, "search_type", str);
            if (jSONObjectOnParseLog.opt("search_source") == null) {
                SearchResultParam searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(LJJLJ());
                if (searchResultParamLJIIIZ != null) {
                    searchFrom = searchResultParamLJIIIZ.getSearchFrom();
                } else {
                    searchFrom = null;
                }
                SearchJson.LJFF(jSONObjectOnParseLog, "search_source", searchFrom);
            }
            return jSONObjectOnParseLog;
        }

        @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final Object onParseData(FeedStructModel model) {
            Object objFromJson;
            JsonObject jsonObjectLIZ;
            String string;
            String string2;
            Intrinsics.checkNotNullParameter(model, "model");
            BusinessDataItem businessDataItem = model.getBusinessDataItem();
            String asString = null;
            if (businessDataItem != null) {
                objFromJson = businessDataItem.getData();
            } else {
                objFromJson = null;
            }
            if (objFromJson instanceof LinkedTreeMap) {
                Gson gson = RenderPipelineManager.INSTANCE.getGson();
                objFromJson = GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJsonTree(gson, objFromJson), (Class<Object>) DynamicCardData.class);
            }
            if (!(objFromJson instanceof DynamicCardData)) {
                return null;
            }
            DynamicCardData dynamicCardData = (DynamicCardData) objFromJson;
            if (dynamicCardData != null) {
                RenderInfoItem renderInfoItem = model.getRenderInfoItem();
                if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null) {
                    Lazy lazy = SearchTools.LIZ;
                    JsonElement jsonElement = jsonObjectLIZ.get("height");
                    String str = "";
                    if (jsonElement == null || (string = jsonElement.toString()) == null) {
                        string = "";
                    }
                    dynamicCardData.setHeight(SearchTools.LJIJJ(string));
                    JsonElement jsonElement2 = jsonObjectLIZ.get("width");
                    if (jsonElement2 != null && (string2 = jsonElement2.toString()) != null) {
                        str = string2;
                    }
                    dynamicCardData.setWidth(SearchTools.LJIJJ(str));
                    JsonElement jsonElement3 = jsonObjectLIZ.get("schema");
                    if ((jsonElement3 instanceof JsonPrimitive) && jsonElement3 != null) {
                        asString = jsonElement3.getAsString();
                    }
                    dynamicCardData.setSchema(asString);
                }
                dynamicCardData.setLogPbBean(model.getLogPbBean());
                dynamicCardData.setRank(getBindPosition());
            }
            return dynamicCardData;
        }

        @Override // X.InterfaceC896640Yzj
        public final void LJJJJLI(String name, JSONObject params) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(params, "params");
            SearchBulletDelegate searchBulletDelegateW2 = LJLJJL().w2();
            if (searchBulletDelegateW2 != null) {
                searchBulletDelegateW2.LJJZZI(name, params);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MixSearchCachalotCardImpl(CachalotContext cachalotContext, ViewGroup parent) {
            super(parent, cachalotContext);
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.z = cachalotContext;
            this.A = cachalotContext.LIZIZ;
            this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 870));
            this.C = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS546S0200000_21(this, parent, 73));
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final void onBindData(Object obj, JSONObject jSONObject) throws Throwable {
            FragmentActivity fragmentActivity;
            int iIntValue;
            String searchFrom;
            Object next;
            SearchBackgroundConfig searchBackgroundConfigLIZ;
            Boolean staticCardNotPlay;
            boolean z;
            String cardTypeName;
            Object next2;
            C898510Z6o c898510Z6oH;
            ChannelLogData entranceChannelLogData;
            Map<String, String> mutableMap;
            final DynamicCardData dynamicCardData = (DynamicCardData) obj;
            if (jSONObject != null) {
                Context context = getView().getContext();
                a0 scrollStateManager = null;
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
                if (searchEnterParamLJIJJLI != null && (entranceChannelLogData = searchEnterParamLJIJJLI.getEntranceChannelLogData()) != null && (mutableMap = entranceChannelLogData.toMutableMap()) != null) {
                    for (Map.Entry<String, String> entry : mutableMap.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
                if (dynamicCardData != null) {
                    SearchMixBulletViewHolder searchMixBulletViewHolderLJLJJL = LJLJJL();
                    if (searchMixBulletViewHolderLJLJJL instanceof SearchMixBulletViewHolder) {
                        searchMixBulletViewHolderLJLJJL.z = C897930Z4i.LJIIIZ(LJJLJ());
                        searchMixBulletViewHolderLJLJJL.A = (SearchRecomWordModel) ViewModelProviders.of(LJJLJ().LIZIZ).get(SearchRecomWordModel.class);
                        SearchMixFeed searchMixFeed = new SearchMixFeed();
                        searchMixFeed.setFeedType(999);
                        searchMixFeed.setDynamicPatch(dynamicCardData.getDynamicPatch());
                        searchMixFeed.setLogPb(dynamicCardData.getLogPbBean());
                        searchMixFeed.setServerLogData(dynamicCardData.getServerLogData());
                        SearchResultParam searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(LJJLJ());
                        if (searchResultParamLJIIIZ != null) {
                            searchFrom = searchResultParamLJIIIZ.getSearchFrom();
                        } else {
                            searchFrom = null;
                        }
                        searchMixFeed.setSearchSource(searchFrom);
                        ItemMobParam param = C0YIB.LIZ(searchMixFeed, getBindPosition(), 999, LJJLJ(), null);
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.q = param;
                        searchMixBulletViewHolderLJLJJL.LJJII(param);
                        searchMixBulletViewHolderLJLJJL.o = this.l;
                        if (SearchUiQualityUpgradeHelper.LJI(searchMixBulletViewHolderLJLJJL.itemView.getContext(), dynamicCardData.getUiInfo())) {
                            Intrinsics.checkNotNull(searchMixBulletViewHolderLJLJJL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.ui.ICardLayoutInfoDirectorHolder");
                            searchMixBulletViewHolderLJLJJL.l = SearchUiQualityUpgradeHelper.LIZJ(dynamicCardData);
                        } else if (MixMultiColumnExperiment.LIZIZ && !dynamicCardData.isFullSpan()) {
                            SearchMixBulletViewHolder searchMixBulletViewHolderLJLJJL2 = LJLJJL();
                            C892080YsN c892080YsN = new C892080YsN();
                            final boolean zIsFullSpan = dynamicCardData.isFullSpan();
                            c892080YsN.LIZ = new C892190YsY(zIsFullSpan) { // from class: X.0YsQ
                                @Override // X.C892190YsY, X.AbstractC892220Ysb
                                public final float LIZIZ(int i, Context context2, Integer num) {
                                    StaggeredGridLayoutHelper staggeredGridLayoutHelper;
                                    Intrinsics.checkNotNullParameter(context2, "context");
                                    SearchLynxCardFactory.MixSearchCachalotCardImpl mixSearchCachalotCardImpl = this.LJ;
                                    FeedStructModel model = mixSearchCachalotCardImpl.getModel();
                                    boolean zIsFullSpan2 = dynamicCardData.isFullSpan();
                                    mixSearchCachalotCardImpl.getClass();
                                    if (C860380XiL.LIZ()) {
                                        i = C860380XiL.LIZJ();
                                    }
                                    if (zIsFullSpan2) {
                                        return i - (2 * C938603ev.LIZ(C889700YoX.LIZ.LIZJ()));
                                    }
                                    float fLIZ = 3 * C938603ev.LIZ(C889700YoX.LIZ.LIZJ());
                                    LayoutHelper layoutHelperLJIIIZ = FlatFeedModelToListHelperKt.LJIIIZ(model);
                                    if ((layoutHelperLJIIIZ instanceof StaggeredGridLayoutHelper) && (staggeredGridLayoutHelper = (StaggeredGridLayoutHelper) layoutHelperLJIIIZ) != null) {
                                        fLIZ = staggeredGridLayoutHelper.getPaddingLeft() + staggeredGridLayoutHelper.getPaddingRight() + staggeredGridLayoutHelper.getVGap();
                                    }
                                    return (i - fLIZ) / 2;
                                }
                            };
                            searchMixBulletViewHolderLJLJJL2.l = c892080YsN;
                        } else {
                            LJLJJL().l = null;
                        }
                        C1074360dxH c1074360dxH = new C1074360dxH("general_search", 9);
                        c1074360dxH.bindModel(new C1074380dxJ());
                        c1074360dxH.LJJ(new C869210Xwa(LJJLJ()));
                        searchMixBulletViewHolderLJLJJL.q2(c1074360dxH);
                        int bindPosition = getBindPosition();
                        boolean fromChunk = dynamicCardData.getFromChunk();
                        boolean zLIZJ = C899040Z8p.LIZJ(this.z.LIZIZ, dynamicCardData.getSchema());
                        Iterator<T> it = LJJLL().LIZIZ().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof AbstractC887860YlZ) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (!(next instanceof AbstractC887860YlZ)) {
                            next = null;
                        }
                        AbstractC887860YlZ abstractC887860YlZ = (AbstractC887860YlZ) next;
                        if (abstractC887860YlZ != null && (c898510Z6oH = abstractC887860YlZ.h()) != null) {
                            searchBackgroundConfigLIZ = C898070Z4w.LIZ(c898510Z6oH);
                        } else {
                            searchBackgroundConfigLIZ = null;
                        }
                        searchMixBulletViewHolderLJLJJL.m0(dynamicCardData, bindPosition, fromChunk ? 1 : 0, zLIZJ, searchBackgroundConfigLIZ, true);
                        SearchDynamicPatch dynamicPatch = dynamicCardData.getDynamicPatch();
                        if (dynamicPatch != null) {
                            staticCardNotPlay = dynamicPatch.getStaticCardNotPlay();
                        } else {
                            staticCardNotPlay = null;
                        }
                        boolean z2 = true;
                        if (((SearchAutoPlayConfig) SearchAutoPlayConfigExperiment.LIZIZ.getValue()).getFilterStaticCard() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (dynamicPatch != null) {
                            cardTypeName = dynamicPatch.getCardTypeName();
                        } else {
                            cardTypeName = "";
                        }
                        if (z || SearchAutoPlayStaticBlacklist.LIZ().contains(cardTypeName) || ((C882290Yca.LIZ(dynamicPatch) || ((C883010Ydk.LIZ(dynamicPatch) && !Intrinsics.areEqual(staticCardNotPlay, Boolean.TRUE)) || C882290Yca.LIZIZ(dynamicPatch))) && !SearchDeprecateAutoPlayWhiteListExperiment.LIZ())) {
                            z2 = false;
                        }
                        C874120YAt c874120YAt = (C874120YAt) this.z.LIZLLL(C874120YAt.class);
                        if (c874120YAt != null) {
                            Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                    if (next2 instanceof InterfaceC887430Yks) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            if (!(next2 instanceof InterfaceC887430Yks)) {
                                next2 = null;
                            }
                            InterfaceC887430Yks interfaceC887430Yks = (InterfaceC887430Yks) next2;
                            if (interfaceC887430Yks != null) {
                                scrollStateManager = interfaceC887430Yks.getScrollStateManager();
                            }
                        }
                        searchMixBulletViewHolderLJLJJL.h2(scrollStateManager);
                        if (SearchDeprecateAutoPlayWhiteListExperiment.LIZ()) {
                            searchMixBulletViewHolderLJLJJL.p2();
                            if (!z2) {
                                searchMixBulletViewHolderLJLJJL.D = false;
                            }
                        } else if (!z2) {
                            searchMixBulletViewHolderLJLJJL.p2();
                        }
                    }
                }
                C876030YIc c876030YIc = C876030YIc.LIZ;
                Integer numZ2 = LJLJJL().z2();
                if (numZ2 != null) {
                    iIntValue = numZ2.intValue();
                } else {
                    iIntValue = -1;
                }
                C0YD0 c0yd0LIZIZ = c876030YIc.LIZIZ(iIntValue);
                if (c0yd0LIZIZ != null) {
                    c0yd0LIZIZ.LJIJJLI = new C871410Y0i(this);
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
        
            r3.dl1(r4, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
        
            if (r0.al1() == 2) goto L10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
        
            if (((X.C897740Z3p) r0).LJI(r4) == 2) goto L10;
         */
        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJLIL(com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel r3, int r4, boolean r5) {
            /*
                r2 = this;
                java.lang.String r0 = "searchRecomWordModel"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1.LIZ()
                r1 = 2
                if (r0 == 0) goto L22
                com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule r0 = r2.n
                if (r0 == 0) goto L39
                X.0YfX r0 = r0.LJJLIIIJJIZ()
                if (r0 == 0) goto L39
                X.0Z3p r0 = (X.C897740Z3p) r0
                int r0 = r0.LJI(r4)
                if (r0 != r1) goto L39
            L1e:
                r3.dl1(r4, r5)
                return
            L22:
                kotlin.Lazy<com.bytedance.keva.Keva> r0 = com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel.f9482m
                android.view.View r0 = r2.getView()
                android.content.Context r0 = r0.getContext()
                com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel r0 = X.C886210Yiu.LIZIZ(r0)
                if (r0 == 0) goto L39
                int r0 = r0.al1()
                if (r0 != r1) goto L39
                goto L1e
            L39:
                super.LJLIL(r3, r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.cachalot.factory.SearchLynxCardFactory.MixSearchCachalotCardImpl.LJLIL(com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel, int, boolean):void");
        }

        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final void onBindFinish(CachalotEvent cachalotEvent, FeedStructModel model, Object obj) {
            JsonObject jsonObjectLIZ;
            JsonElement jsonElement;
            String asString;
            C893910YvK c893910YvK;
            C893910YvK c893910YvK2;
            DynamicPatch dynamicPatch = (DynamicPatch) obj;
            Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
            Intrinsics.checkNotNullParameter(model, "model");
            super.onBindFinish(cachalotEvent, model, dynamicPatch);
            if (dynamicPatch != null) {
                String schema = dynamicPatch.getSchema();
                if (schema != null && (c893910YvK2 = cachalotEvent.LIZLLL) != null) {
                    c893910YvK2.LIZ("lynx_schema", schema);
                }
                RenderInfoItem renderInfoItem = model.getRenderInfoItem();
                if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("card_type_name")) != null && (asString = jsonElement.getAsString()) != null && (c893910YvK = cachalotEvent.LIZLLL) != null) {
                    c893910YvK.LIZ("card_type_name", asString);
                }
            }
        }
    }

    public static AbstractC893690Yuy LIZ(ViewGroup viewGroup, CachalotContext cachalotContext) {
        LocalTestApi localTestApi;
        FeedModel feedModelLJIL;
        CopyOnWriteArrayList<RenderInfoItem> renderInfo;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        String asString;
        Uri uri;
        String queryParameter;
        String queryParameter2;
        LinkedTreeMap linkedTreeMap;
        String absolutePath;
        Long latestChannelVersion;
        Context context = cachalotContext.LIZJ;
        try {
            localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.set1.SearchIntermediateFallbackConfig", "useFallbackView", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (localTestApi == null || !localTestApi.searchIntermediateFallback()) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            Map<String, Object> map = C021P.LIZ;
            Map<String, Object> map2 = (Map) settingsManager.getValueSafely("search_middle_na_mode_config", Map.class, map);
            if (map2 == null) {
                map2 = map;
            }
            if (Intrinsics.areEqual(map2.get("enable"), Boolean.TRUE) && (feedModelLJIL = C1168060gOP.LIZ(context).LJIL()) != null && (renderInfo = feedModelLJIL.getRenderInfo()) != null && (renderInfoItem = (RenderInfoItem) CollectionsKt___CollectionsKt.firstOrNull((List) renderInfo)) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("schema")) != null && (asString = jsonElement.getAsString()) != null && (queryParameter = (uri = Uri.parse(asString)).getQueryParameter("channel")) != null && (queryParameter2 = uri.getQueryParameter("bundle")) != null) {
                String str = queryParameter + '/' + queryParameter2;
                Map<String, Object> map3 = (Map) SettingsManager.getInstance().getValueSafely("search_middle_na_mode_config", Map.class, map);
                if (map3 != null) {
                    map = map3;
                }
                Object obj = map.get(str);
                String string = null;
                if ((obj instanceof LinkedTreeMap) && (linkedTreeMap = (LinkedTreeMap) obj) != null) {
                    JSONObject jSONObject = new JSONObject(linkedTreeMap);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("gecko");
                    if (jSONArrayOptJSONArray != null) {
                        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext());
                        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath()) != null && ((latestChannelVersion = ResLoadUtils.getLatestChannelVersion(new File(absolutePath, "offlineX"), C1532150pre.LJ.LIZ(), queryParameter)) == null || (string = latestChannelVersion.toString()) == null)) {
                            string = "build_in";
                        }
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            if (!Intrinsics.areEqual(jSONArrayOptJSONArray.get(i), string)) {
                            }
                        }
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("libra");
                    if (jSONArrayOptJSONArray2 != null) {
                        if (!C021P.LIZJ(jSONArrayOptJSONArray2)) {
                        }
                    }
                }
            }
            if (C1168060gOP.LIZ(cachalotContext.LIZJ).LJFF().LIZ) {
                return new SearchIntermediateCachalotCard(cachalotContext, viewGroup);
            }
            return new CachalotCardImpl(cachalotContext, viewGroup);
        }
        return new SearchIntermediateFallbackCard(cachalotContext, viewGroup);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getViewType(com.ss.ugc.android.cachalot.core.CachalotContext r19, com.google.gson.JsonObject r20) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.cachalot.factory.SearchLynxCardFactory.getViewType(com.ss.ugc.android.cachalot.core.CachalotContext, com.google.gson.JsonObject):java.lang.String");
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        String str2 = cachalotContext.LIZIZ;
        if (C013R.LIZ && SearchCloudTabConfigSettings.LIZLLL(cachalotContext) && C894520YwJ.LIZJ(str2, str)) {
            if (Intrinsics.areEqual(str2, "search_middle_page")) {
                return LIZ(parent, cachalotContext);
            }
            return new CachalotDynamicCardUnion(cachalotContext, parent, C894520YwJ.LIZIZ(str));
        }
        if (!Intrinsics.areEqual(str2, "general_search") && !Intrinsics.areEqual(str2, "fullpage_general") && !Intrinsics.areEqual(str2, "ai_chat_original_page") && !Intrinsics.areEqual(str2, "homepage_search_result")) {
            if (Intrinsics.areEqual(str2, "search_middle_page")) {
                return LIZ(parent, cachalotContext);
            }
            if (!Intrinsics.areEqual(str2, "deconstruct") && !Intrinsics.areEqual(str2, "ai_chat") && !Intrinsics.areEqual(str2, "ai_entity") && !Intrinsics.areEqual(str2, "general_vision_ai")) {
                if (Intrinsics.areEqual(str2, UGCMonitor.TYPE_VIDEO)) {
                    if (C894520YwJ.LIZJ(str2, str)) {
                        return new MixCachalotDynamicCard(cachalotContext, parent, C894520YwJ.LIZIZ(str));
                    }
                    return new MixSearchCachalotCardImpl(cachalotContext, parent);
                }
                if (Intrinsics.areEqual(str2, "live") && ((Number) SearchLiveLynxCardOpt.LIZ.getValue()).intValue() == 1) {
                    if (C894520YwJ.LIZJ(str2, str)) {
                        return new MixCachalotDynamicCard(cachalotContext, parent, C894520YwJ.LIZIZ(str));
                    }
                    return new MixSearchCachalotCardImpl(cachalotContext, parent);
                }
                if (C894520YwJ.LIZJ(str2, str)) {
                    if (MergeSearchCommonCardExperiment.LIZIZ && SearchCloudTabConfigSettings.LIZLLL(cachalotContext)) {
                        return new VerticalCachalotDynamicCard(cachalotContext, parent);
                    }
                    return new CachalotDynamicCard(cachalotContext, parent);
                }
                return new CachalotCardImpl(cachalotContext, parent);
            }
            return new MixCachalotDynamicCard(cachalotContext, parent, C894520YwJ.LIZIZ(str));
        }
        if (C894520YwJ.LIZJ(str2, str)) {
            return new MixCachalotDynamicCard(cachalotContext, parent, C894520YwJ.LIZIZ(str));
        }
        return new MixSearchCachalotCardImpl(cachalotContext, parent);
    }
}
