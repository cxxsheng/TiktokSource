package com.ss.android.ugc.gamora.recorder.sticker.page;

import X.C0G6C;
import X.C0G6O;
import X.C1DWT;
import X.C414580G7h;
import X.InterfaceC413960G4x;
import X.InterfaceC414540G7d;
import X.InterfaceC414560G7f;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.property.EnableRecordEffectIconOpti;
import com.ss.android.ugc.aweme.property.FixCategoryEffectListAoobe;
import com.ss.android.ugc.aweme.property.WeakNetworkRecordEffectLoadConfig;
import com.ss.android.ugc.aweme.setting.CategoryEffectFetchByPageExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource;
import com.ss.android.ugc.aweme.sticker.repository.params.StickerPanelInfoFetcherRequest;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes2.dex */
public final class CategoryEffectPageSource extends DefaultStickerSource {
    public final PropInfoData LJJIJ;
    public final Lazy<C0G6O> LJJIJIIJI;
    public final Lazy<C0G6C> LJJIJIIJIL;
    public final Lazy<InterfaceC414560G7f> LJJIJIL;
    public final Lazy<InterfaceC413960G4x> LJJIJL;
    public final List<EffectCategoryModel> LJJIJLIJ;
    public final boolean LJJIL;
    public final Lazy<LinkedHashMap<String, LinkedHashMap<Integer, MutableLiveData<LiveDataWrapper<CategoryEffectModel>>>>> LJJIZ;

    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource
    public final boolean LJJII() {
        return this.LJJIL;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource
    public final String LJJIFFI() {
        String str = this.LJI;
        if (str == null) {
            return "hot";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource, com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final Map<String, LiveData<LiveDataWrapper<CategoryEffectModel>>> LJIIIZ() {
        LinkedHashMap<String, LinkedHashMap<Integer, MutableLiveData<LiveDataWrapper<CategoryEffectModel>>>> value = this.LJJIZ.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(value.size()));
        Iterator<T> it = value.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object mutableLiveData = ((LinkedHashMap) entry.getValue()).get(0);
            if (mutableLiveData == null) {
                mutableLiveData = new MutableLiveData();
            }
            linkedHashMap.put(key, mutableLiveData);
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource
    public final List<CategoryEffectModel> LJIL() {
        CategoryEffectModel categoryEffectModel;
        LinkedHashMap<String, LinkedHashMap<Integer, MutableLiveData<LiveDataWrapper<CategoryEffectModel>>>> value = this.LJJIZ.getValue();
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, LinkedHashMap<Integer, MutableLiveData<LiveDataWrapper<CategoryEffectModel>>>>> it = value.entrySet().iterator();
        while (it.hasNext()) {
            LinkedHashMap<Integer, MutableLiveData<LiveDataWrapper<CategoryEffectModel>>> value2 = it.next().getValue();
            ArrayList arrayList2 = new ArrayList(value2.size());
            Iterator<Map.Entry<Integer, MutableLiveData<LiveDataWrapper<CategoryEffectModel>>>> it2 = value2.entrySet().iterator();
            while (it2.hasNext()) {
                LiveDataWrapper<CategoryEffectModel> value3 = it2.next().getValue().getValue();
                if (value3 != null) {
                    categoryEffectModel = value3.LIZ;
                } else {
                    categoryEffectModel = null;
                }
                arrayList2.add(categoryEffectModel);
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource
    public final MutableLiveData<LiveDataWrapper<CategoryEffectModel>> LJJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LJJIJ(0, key);
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource
    public final void LJIJJLI(InterfaceC414540G7d repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.LJIILLIIL.add(repository.LJJIFFI().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(623), 19)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 1171), 105)));
    }

    public final void LJJIJIIJI(PanelInfoModel panelInfoModel) {
        ArrayList arrayList = (ArrayList) this.LJIIJJI;
        arrayList.clear();
        ToolsLogUtil.i(C1DWT.LIZIZ, "CategoryEffectPageSourceCrash prepare addAll 1");
        Lazy lazy = FixCategoryEffectListAoobe.LIZ;
        if (FixCategoryEffectListAoobe.LIZJ) {
            arrayList.addAll(CollectionsKt___CollectionsKt.toList(panelInfoModel.getCategoryList()));
        } else {
            arrayList.addAll(panelInfoModel.getCategoryList());
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource, com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final List<CategoryEffectModel> LJIILJJIL(String category) {
        CategoryEffectModel categoryEffectModel;
        Intrinsics.checkNotNullParameter(category, "category");
        LinkedHashMap<Integer, MutableLiveData<LiveDataWrapper<CategoryEffectModel>>> linkedHashMap = this.LJJIZ.getValue().get(category);
        if (linkedHashMap == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator<Map.Entry<Integer, MutableLiveData<LiveDataWrapper<CategoryEffectModel>>>> it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            LiveDataWrapper<CategoryEffectModel> value = it.next().getValue().getValue();
            if (value != null) {
                categoryEffectModel = value.LIZ;
            } else {
                categoryEffectModel = null;
            }
            arrayList.add(categoryEffectModel);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource, com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final CategoryEffectModel LJI(int i, String category) {
        MutableLiveData<LiveDataWrapper<CategoryEffectModel>> mutableLiveData;
        LiveDataWrapper<CategoryEffectModel> value;
        Intrinsics.checkNotNullParameter(category, "category");
        LinkedHashMap<Integer, MutableLiveData<LiveDataWrapper<CategoryEffectModel>>> linkedHashMap = this.LJJIZ.getValue().get(category);
        if (linkedHashMap != null && (mutableLiveData = linkedHashMap.get(Integer.valueOf(i))) != null && (value = mutableLiveData.getValue()) != null) {
            return value.LIZ;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.lifecycle.MutableLiveData LJJIJ(int r4, java.lang.String r5) {
        /*
            r3 = this;
            kotlin.Lazy<java.util.LinkedHashMap<java.lang.String, java.util.LinkedHashMap<java.lang.Integer, androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel>>>>> r0 = r3.LJJIZ
            java.lang.Object r0 = r0.getValue()
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r5)
            if (r0 != 0) goto L2b
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            kotlin.Lazy<java.util.LinkedHashMap<java.lang.String, java.util.LinkedHashMap<java.lang.Integer, androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel>>>>> r0 = r3.LJJIZ
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            r0.put(r5, r2)
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r2.put(r1, r0)
        L2a:
            return r0
        L2b:
            kotlin.Lazy<java.util.LinkedHashMap<java.lang.String, java.util.LinkedHashMap<java.lang.Integer, androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel>>>>> r0 = r3.LJJIZ
            java.lang.Object r0 = r0.getValue()
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r2 = r0.get(r5)
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            if (r2 == 0) goto L47
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object r0 = r2.get(r0)
            if (r0 != 0) goto L64
            if (r2 != 0) goto L57
        L47:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            kotlin.Lazy<java.util.LinkedHashMap<java.lang.String, java.util.LinkedHashMap<java.lang.Integer, androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel>>>>> r0 = r3.LJJIZ
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            r0.put(r5, r2)
        L57:
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r2.put(r1, r0)
            return r0
        L64:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object r0 = r2.get(r0)
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            if (r0 != 0) goto L2a
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.sticker.page.CategoryEffectPageSource.LJJIJ(int, java.lang.String):androidx.lifecycle.MutableLiveData");
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource
    public final void LJJIIZI(PanelInfoModel panelInfoModel, LiveDataWrapper<PanelInfoModel> successLiveData) {
        Intrinsics.checkNotNullParameter(panelInfoModel, "panelInfoModel");
        Intrinsics.checkNotNullParameter(successLiveData, "successLiveData");
        if (EnableRecordEffectIconOpti.LJ) {
            ArrayList arrayList = (ArrayList) this.LJIIJJI;
            arrayList.clear();
            ToolsLogUtil.i(C1DWT.LIZIZ, "CategoryEffectPageSourceCrash prepare addAll 2");
            arrayList.addAll(panelInfoModel.getCategoryList());
            List<EffectCategoryModel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) panelInfoModel.getCategoryList());
            this.LJJIJL.getValue().LIZIZ(mutableList);
            panelInfoModel.setCategoryList(mutableList);
            ((LiveData) this.LJIJI.getValue()).setValue(mutableList);
            CategoryEffectModel categoryEffectModel = panelInfoModel.getCategoryEffectModel();
            if (categoryEffectModel != null) {
                LJIIIIZZ(categoryEffectModel.getCollectEffects());
                LJIIZILJ(categoryEffectModel.getBindEffects());
                this.LJIIL.put(categoryEffectModel.getCategoryKey(), categoryEffectModel.getEffects());
                if (Intrinsics.areEqual(categoryEffectModel.getCategoryKey(), LJJIFFI()) && C414580G7h.LIZ) {
                    if (!this.LJIJ) {
                        this.LJIJ = true;
                        DefaultStickerSource.postCategoryDataUpdateNoSuspend$default(this, categoryEffectModel, false, 2, null);
                    }
                } else {
                    DefaultStickerSource.postCategoryDataUpdateNoSuspend$default(this, categoryEffectModel, false, 2, null);
                }
            }
            this.LJIIZILJ.setValue(panelInfoModel.getUrlPrefix());
            this.LJIJJ.getValue().setValue(successLiveData);
            return;
        }
        if (FixCategoryEffectListAoobe.LIZLLL) {
            LJJIJIIJI(panelInfoModel);
        }
        BuildersKt__Builders_commonKt.launch$default(LJJI(), null, null, new CategoryEffectPageSource$postPanelInfoDataUpdate$1(this, panelInfoModel, successLiveData, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource, com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final MutableLiveData LJIJJ(Map map, String category, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(category, "category");
        return (MutableLiveData) LIZIZ(z, z2, category, 0, 0, 0, CategoryEffectFetchByPageExperiment.firstFetchCount(), map);
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource, com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final LiveData<LiveDataWrapper<PanelInfoModel>> LJIJ(boolean z, boolean z2, String str, boolean z3, Observable<PanelInfoModel> observable, boolean z4) {
        boolean z5;
        InterfaceC414540G7d interfaceC414540G7d;
        String strLJJIFFI = str;
        if (CategoryEffectFetchByPageExperiment.panelInfoRequestMerge()) {
            if (strLJJIFFI == null) {
                strLJJIFFI = LJJIFFI();
            }
            if (z && LJJIIJ(z4)) {
                this.LJIJJ.getValue().setValue(LiveDataWrapper.LIZJ());
                PropInfoData propInfoData = this.LJJIJ;
                if (propInfoData != null) {
                    propInfoData.setPanelInfoInvokeTime1(Long.valueOf(System.currentTimeMillis()));
                }
                int iFirstFetchCount = CategoryEffectFetchByPageExperiment.firstFetchCount();
                boolean z6 = EnableRecordEffectIconOpti.LJIIZILJ;
                boolean zIsCoverUseCustomCache = WeakNetworkRecordEffectLoadConfig.LIZ().isCoverUseCustomCache();
                boolean zIsForceLoadLocalWhenOpen = WeakNetworkRecordEffectLoadConfig.LIZ().isForceLoadLocalWhenOpen();
                if (!WeakNetworkRecordEffectLoadConfig.LIZ().isEffectUseLocalCustomCache() && !WeakNetworkRecordEffectLoadConfig.LIZ().isEffectUseLocalCustomCachePreload()) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                StickerPanelInfoFetcherRequest stickerPanelInfoFetcherRequest = new StickerPanelInfoFetcherRequest(strLJJIFFI, iFirstFetchCount, true, true, true, false, z6, zIsForceLoadLocalWhenOpen, z4, z5, zIsCoverUseCustomCache, WeakNetworkRecordEffectLoadConfig.LIZ().isOptiFetchDefaultPanelInfo(), WeakNetworkRecordEffectLoadConfig.LIZ().isAsyncFetchDefaultPanel(), WeakNetworkRecordEffectLoadConfig.LIZ().isExistEffectAheadCustomCache(), 284);
                if (!this.LJJIJIL.getValue().LIZ(this.LJIILL) && (interfaceC414540G7d = this.LJIILL) != null) {
                    interfaceC414540G7d.LJIIJJI(stickerPanelInfoFetcherRequest, observable);
                }
            }
            return this.LJIJJ.getValue();
        }
        return super.LJIJ(z, false, strLJJIFFI, true, null, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryEffectPageSource(PropInfoData propInfoData, String str, List defaultCategories, Lazy filter, Lazy pin, Lazy categoryPreProcessor, Lazy categoryPostProcessor, boolean z) {
        super(propInfoData, str, defaultCategories, filter, pin, categoryPreProcessor, categoryPostProcessor, z);
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(categoryPreProcessor, "categoryPreProcessor");
        Intrinsics.checkNotNullParameter(categoryPostProcessor, "categoryPostProcessor");
        Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
        this.LJJIJ = propInfoData;
        this.LJJIJIIJI = filter;
        this.LJJIJIIJIL = pin;
        this.LJJIJIL = categoryPreProcessor;
        this.LJJIJL = categoryPostProcessor;
        this.LJJIJLIJ = defaultCategories;
        this.LJJIL = true;
        this.LJJIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(874));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource, com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.lifecycle.LiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel>> LIZIZ(boolean r13, boolean r14, java.lang.String r15, int r16, int r17, int r18, int r19, java.util.Map<java.lang.String, java.lang.String> r20) {
        /*
            r12 = this;
            java.lang.String r0 = "category"
            r4 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r8 = r16
            androidx.lifecycle.MutableLiveData r2 = r12.LJJIJ(r8, r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "categoryEffectsPageLiveData: category = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", pageIndex = "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", cursor = "
            r1.append(r0)
            r6 = r17
            r1.append(r6)
            java.lang.String r0 = ", data = "
            r1.append(r0)
            java.lang.Object r0 = r2.getValue()
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r0
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = r0.LIZIZ
        L39:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r13 != 0) goto L44
            return r2
        L42:
            r0 = 0
            goto L39
        L44:
            java.lang.Object r0 = r2.getValue()
            if (r0 == 0) goto L59
            java.lang.Object r0 = r2.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r0
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r1 = r0.LIZIZ
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.STATUS.ERROR
            if (r1 != r0) goto L75
        L59:
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.LIZJ()
            r2.setValue(r0)
            X.0G7d r0 = r12.LJIILL
            if (r0 == 0) goto L75
            X.0G4p r3 = new X.0G4p
            r11 = 48
            r10 = r20
            r5 = r19
            r7 = r18
            r9 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r0.LIZLLL(r3)
        L75:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.sticker.page.CategoryEffectPageSource.LIZIZ(boolean, boolean, java.lang.String, int, int, int, int, java.util.Map):androidx.lifecycle.LiveData");
    }
}
