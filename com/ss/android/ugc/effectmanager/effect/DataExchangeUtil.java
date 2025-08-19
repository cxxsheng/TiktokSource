package com.ss.android.ugc.effectmanager.effect;

import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.CustomizedEffectsResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.effect.model.FetchHotEffectResponse;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.QueryRewardEffectsResponse;
import com.ss.android.ugc.effectmanager.effect.model.ResourceListModel;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectResponse;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DataExchangeUtil {
    public static final DataExchangeUtil INSTANCE = new DataExchangeUtil();
    public static boolean enableOptimize;
    public static boolean enableExchange = !enableOptimize;
    public static final Set<Integer> exchangedSet = new LinkedHashSet();
    public static final Map<Integer, Boolean> map = new LinkedHashMap();

    public final boolean getEnableOptimize() {
        return enableOptimize;
    }

    public final Set<Integer> getExchangedSet() {
        return exchangedSet;
    }

    public final Map<Integer, Boolean> getMap() {
        return map;
    }

    public final Effect wrap(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return enableExchange ? new Effect(effect) : effect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<Effect> wrap(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (enableExchange && (!list.isEmpty())) {
            Set<Integer> set = exchangedSet;
            if (!set.contains(Integer.valueOf(((Effect) list.get(0)).hashCode()))) {
                set.add(Integer.valueOf(((Effect) list.get(0)).hashCode()));
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Effect((Effect) it.next()));
                }
                return arrayList;
            }
        }
        return list;
    }

    public final EffectChannelResponse wrap(EffectChannelResponse effectChannelResponse) {
        Intrinsics.checkNotNullParameter(effectChannelResponse, "<this>");
        return enableExchange ? new EffectChannelResponse(effectChannelResponse) : effectChannelResponse;
    }

    public final SearchEffectModel wrap(SearchEffectModel searchEffectModel) {
        Intrinsics.checkNotNullParameter(searchEffectModel, "<this>");
        return enableExchange ? new SearchEffectModel(searchEffectModel) : searchEffectModel;
    }

    public final CategoryPageModel wrap(CategoryPageModel categoryPageModel) {
        Intrinsics.checkNotNullParameter(categoryPageModel, "<this>");
        return enableExchange ? new CategoryPageModel(categoryPageModel) : categoryPageModel;
    }

    public final PanelInfoModel wrap(PanelInfoModel panelInfoModel) {
        Intrinsics.checkNotNullParameter(panelInfoModel, "<this>");
        return enableExchange ? new PanelInfoModel(panelInfoModel) : panelInfoModel;
    }

    public final FetchFavoriteListResponse wrap(FetchFavoriteListResponse fetchFavoriteListResponse) {
        Intrinsics.checkNotNullParameter(fetchFavoriteListResponse, "<this>");
        return enableExchange ? new FetchFavoriteListResponse(fetchFavoriteListResponse) : fetchFavoriteListResponse;
    }

    public final void setEnableOptimize(boolean z) {
        enableOptimize = z;
    }

    public final FetchHotEffectResponse wrap(FetchHotEffectResponse fetchHotEffectResponse) {
        Intrinsics.checkNotNullParameter(fetchHotEffectResponse, "<this>");
        if (enableExchange) {
            return new FetchHotEffectResponse(fetchHotEffectResponse);
        }
        return fetchHotEffectResponse;
    }

    public final void exchangeData(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.areEqual(map.get(Integer.valueOf(obj.hashCode())), Boolean.TRUE);
    }

    public final boolean isDataExchanged(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return Intrinsics.areEqual(map.get(Integer.valueOf(obj.hashCode())), Boolean.TRUE);
    }

    public final SearchEffectResponse wrap(SearchEffectResponse searchEffectResponse) {
        Intrinsics.checkNotNullParameter(searchEffectResponse, "<this>");
        if (enableExchange) {
            return new SearchEffectResponse(searchEffectResponse);
        }
        return searchEffectResponse;
    }

    public final ProviderEffect wrap(ProviderEffect providerEffect) {
        Intrinsics.checkNotNullParameter(providerEffect, "<this>");
        if (enableExchange) {
            return new ProviderEffect(providerEffect);
        }
        return providerEffect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<Effect> wrapAll(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (enableExchange) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new Effect((Effect) it.next()));
            }
            return arrayList;
        }
        return list;
    }

    public final QueryRewardEffectsResponse wrap(QueryRewardEffectsResponse queryRewardEffectsResponse) {
        Intrinsics.checkNotNullParameter(queryRewardEffectsResponse, "<this>");
        if (enableExchange) {
            return new QueryRewardEffectsResponse(queryRewardEffectsResponse);
        }
        return queryRewardEffectsResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<EffectCategoryModel> wrapEffectCategoryModel(List<? extends EffectCategoryModel> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (enableExchange && (!list.isEmpty())) {
            Set<Integer> set = exchangedSet;
            if (!set.contains(Integer.valueOf(list.get(0).hashCode()))) {
                set.add(Integer.valueOf(list.get(0).hashCode()));
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new EffectCategoryModel((EffectCategoryModel) it.next()));
                }
                return arrayList;
            }
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<EffectCategoryResponse> wrapEffectCategoryResponse(List<? extends EffectCategoryResponse> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (enableExchange && (!list.isEmpty())) {
            Set<Integer> set = exchangedSet;
            if (!set.contains(Integer.valueOf(list.get(0).hashCode()))) {
                set.add(Integer.valueOf(list.get(0).hashCode()));
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new EffectCategoryResponse((EffectCategoryResponse) it.next()));
                }
                return arrayList;
            }
        }
        return list;
    }

    public final ProviderEffectModel wrap(ProviderEffectModel providerEffectModel) {
        Intrinsics.checkNotNullParameter(providerEffectModel, "<this>");
        if (enableExchange) {
            return new ProviderEffectModel(providerEffectModel);
        }
        return providerEffectModel;
    }

    public final EffectListResponse wrap(EffectListResponse effectListResponse) {
        Intrinsics.checkNotNullParameter(effectListResponse, "<this>");
        if (enableExchange) {
            return new EffectListResponse(effectListResponse);
        }
        return effectListResponse;
    }

    public final ResourceListModel wrap(ResourceListModel resourceListModel) {
        Intrinsics.checkNotNullParameter(resourceListModel, "<this>");
        if (enableExchange) {
            return new ResourceListModel(resourceListModel);
        }
        return resourceListModel;
    }

    public final CustomizedEffectsResponse wrap(CustomizedEffectsResponse customizedEffectsResponse) {
        Intrinsics.checkNotNullParameter(customizedEffectsResponse, "<this>");
        if (enableExchange) {
            return new CustomizedEffectsResponse(customizedEffectsResponse);
        }
        return customizedEffectsResponse;
    }
}
