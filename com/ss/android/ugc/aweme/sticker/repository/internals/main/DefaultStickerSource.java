package com.ss.android.ugc.aweme.sticker.repository.internals.main;

import X.C0G6C;
import X.C0G6E;
import X.C0G6O;
import X.C0G7Y;
import X.C1365130lWG;
import X.C2306281F9b;
import X.C414580G7h;
import X.C414600G7j;
import X.C925940a5t;
import X.InterfaceC413960G4x;
import X.InterfaceC414540G7d;
import X.InterfaceC414550G7e;
import X.InterfaceC414560G7f;
import Y.AComparatorS63S0000000_9;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.repository.api.StickerSugResponse;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.repository.params.StickerPanelInfoFetcherRequest;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.FetchHotEffectResponse;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.ugc.effectplatform.model.net.RecommendSearchWordsResponse;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes2.dex */
public class DefaultStickerSource implements C0G6E {
    public final Lazy<C0G6O> LIZ;
    public final Lazy<C0G6C> LIZIZ;
    public final Lazy<InterfaceC414560G7f> LIZJ;
    public final Lazy<InterfaceC413960G4x> LIZLLL;
    public final List<EffectCategoryModel> LJ;
    public final PropInfoData LJFF;
    public final String LJI;
    public final boolean LJII;
    public final Lazy LJIIIIZZ;
    public final Map<String, Effect> LJIIIZ;
    public final Map<String, Effect> LJIIJ;
    public final List<EffectCategoryModel> LJIIJJI;
    public final Map<String, List<Effect>> LJIIL;
    public final HashMap<String, List<Object>> LJIILIIL;
    public final CopyOnWriteArrayList<C0G7Y> LJIILJJIL;
    public InterfaceC414540G7d LJIILL;
    public final CompositeDisposable LJIILLIIL;
    public final MutableLiveData<List<String>> LJIIZILJ;
    public boolean LJIJ;
    public final Lazy LJIJI;
    public final Lazy<MutableLiveData<LiveDataWrapper<PanelInfoModel>>> LJIJJ;
    public final Lazy<LinkedHashMap<String, MutableLiveData<LiveDataWrapper<CategoryEffectModel>>>> LJIJJLI;
    public final Lazy<MutableLiveData<LiveDataWrapper<SearchEffectResponseV2>>> LJIL;
    public final Lazy<MutableLiveData<LiveDataWrapper<RecommendSearchWordsResponse>>> LJJ;
    public final Lazy<MutableLiveData<LiveDataWrapper<StickerSugResponse>>> LJJI;
    public final Lazy<MutableLiveData<LiveDataWrapper<FetchHotEffectResponse>>> LJJIFFI;
    public final Lazy<MutableLiveData<LiveDataWrapper<C2306281F9b>>> LJJII;
    public final Lazy<MutableLiveData<Pair<GenericTemplateFetcherRequest, LiveDataWrapper<CKGenericTemplateRecommendData>>>> LJJIII;
    public final Lazy<MutableLiveData<Pair<TemplateRequestModel, LiveDataWrapper<GenericTemplatePanelData>>>> LJJIIJ;
    public final Lazy<MutableLiveData<Boolean>> LJJIIJZLJL;
    public final Lazy<MutableLiveData<List<Effect>>> LJJIIZ;
    public final Mutex LJJIIZI;

    public boolean LJJII() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final Map<String, Effect> LIZLLL() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final List<EffectCategoryModel> LJFF() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final MutableLiveData LJIJI() {
        return this.LJIIZILJ;
    }

    public String LJJIFFI() {
        String str = this.LJI;
        if (str == null) {
            return "hot";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final LiveData<LiveDataWrapper<RecommendSearchWordsResponse>> LIZJ() {
        return this.LJJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final MutableLiveData LJ() {
        return (MutableLiveData) this.LJIJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final LiveData<LiveDataWrapper<SearchEffectResponseV2>> LJII() {
        return this.LJIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public Map<String, LiveData<LiveDataWrapper<CategoryEffectModel>>> LJIIIZ() {
        return this.LJIJJLI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final LiveData<LiveDataWrapper<StickerSugResponse>> LJIIJ() {
        return this.LJJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final LiveData<Boolean> LJIIJJI() {
        return this.LJJIIJZLJL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final LiveData<List<Effect>> LJIILIIL() {
        return this.LJJIIZ.getValue();
    }

    public final CoroutineScope LJJI() {
        return (CoroutineScope) this.LJIIIIZZ.getValue();
    }

    @Override // X.C0G6E
    public final void dispose() {
        this.LJIILLIIL.clear();
        CoroutineScopeKt.cancel$default(LJJI(), null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.lifecycle.MutableLiveData LJIILLIIL() {
        /*
            r4 = this;
            kotlin.Lazy<androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<X.1F9b>>> r0 = r4.LJJII
            java.lang.Object r3 = r0.getValue()
            androidx.lifecycle.MutableLiveData r3 = (androidx.lifecycle.MutableLiveData) r3
            java.lang.Object r0 = r3.getValue()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r3.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r0
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r1 = r0.LIZIZ
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.STATUS.ERROR
            if (r1 != r0) goto L31
        L1d:
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.LIZJ()
            r3.setValue(r0)
            X.0G7d r2 = r4.LJIILL
            if (r2 == 0) goto L31
            X.030t r1 = new X.030t
            r0 = 0
            r1.<init>(r0)
            r2.LJJ(r1)
        L31:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource.LJIILLIIL():androidx.lifecycle.MutableLiveData");
    }

    public List<CategoryEffectModel> LJIL() {
        CategoryEffectModel categoryEffectModel;
        LinkedHashMap<String, MutableLiveData<LiveDataWrapper<CategoryEffectModel>>> value = this.LJIJJLI.getValue();
        ArrayList arrayList = new ArrayList(value.size());
        Iterator<Map.Entry<String, MutableLiveData<LiveDataWrapper<CategoryEffectModel>>>> it = value.entrySet().iterator();
        while (it.hasNext()) {
            LiveDataWrapper<CategoryEffectModel> value2 = it.next().getValue().getValue();
            if (value2 != null) {
                categoryEffectModel = value2.LIZ;
            } else {
                categoryEffectModel = null;
            }
            arrayList.add(categoryEffectModel);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final void LJIIIIZZ(List<? extends Effect> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        for (Effect effect : data) {
            ((HashMap) this.LJIIIZ).put(effect.getEffectId(), effect);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public List<CategoryEffectModel> LJIILJJIL(String category) {
        CategoryEffectModel categoryEffectModel;
        LiveDataWrapper<CategoryEffectModel> value;
        Intrinsics.checkNotNullParameter(category, "category");
        CategoryEffectModel[] categoryEffectModelArr = new CategoryEffectModel[1];
        MutableLiveData<LiveDataWrapper<CategoryEffectModel>> mutableLiveData = this.LJIJJLI.getValue().get(category);
        if (mutableLiveData != null && (value = mutableLiveData.getValue()) != null) {
            categoryEffectModel = value.LIZ;
        } else {
            categoryEffectModel = null;
        }
        categoryEffectModelArr[0] = categoryEffectModel;
        return CollectionsKt__CollectionsKt.arrayListOf(categoryEffectModelArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0028  */
    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.lifecycle.MutableLiveData LJIILL(com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel r4) {
        /*
            r3 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.Lazy<androidx.lifecycle.MutableLiveData<kotlin.Pair<com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel, com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData>>>> r0 = r3.LJJIIJ
            java.lang.Object r2 = r0.getValue()
            androidx.lifecycle.MutableLiveData r2 = (androidx.lifecycle.MutableLiveData) r2
            java.lang.Object r0 = r2.getValue()
            if (r0 == 0) goto L28
            java.lang.Object r0 = r2.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r0 = r0.getSecond()
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r0
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r1 = r0.LIZIZ
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.STATUS.ERROR
            if (r1 != r0) goto L3a
        L28:
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.LIZJ()
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r0)
            r2.setValue(r0)
            X.0G7d r0 = r3.LJIILL
            if (r0 == 0) goto L3a
            r0.LJJIII(r4)
        L3a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource.LJIILL(com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel):androidx.lifecycle.MutableLiveData");
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public final void LJIIZILJ(List<? extends Effect> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        for (Effect effect : data) {
            ((HashMap) this.LJIIJ).put(effect.getEffectId(), effect);
        }
    }

    public void LJIJJLI(InterfaceC414540G7d repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.LJIILLIIL.add(repository.LJJIFFI().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(419), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 657), 72)));
    }

    public MutableLiveData<LiveDataWrapper<CategoryEffectModel>> LJJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        MutableLiveData<LiveDataWrapper<CategoryEffectModel>> mutableLiveData = this.LJIJJLI.getValue().get(key);
        if (mutableLiveData == null) {
            MutableLiveData<LiveDataWrapper<CategoryEffectModel>> mutableLiveData2 = new MutableLiveData<>();
            this.LJIJJLI.getValue().put(key, mutableLiveData2);
            return mutableLiveData2;
        }
        return mutableLiveData;
    }

    public final boolean LJJIII(Effect effect) {
        InterfaceC414540G7d interfaceC414540G7d;
        IStickerDownloader iStickerDownloaderLJIJI;
        Boolean boolValueOf;
        if (effect != null && (interfaceC414540G7d = this.LJIILL) != null && (iStickerDownloaderLJIJI = interfaceC414540G7d.LJIJI()) != null && (boolValueOf = Boolean.valueOf(IStickerDownloader.DefaultImpls.checkEffectDownloaded$default(iStickerDownloaderLJIJI, effect, true, false, 4, null))) != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.lifecycle.MutableLiveData LJIIL(com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest r5) {
        /*
            r4 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r5.getFetchDefaultEffect()
            r3 = r0 ^ 1
            kotlin.Lazy<androidx.lifecycle.MutableLiveData<kotlin.Pair<com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest, com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData>>>> r0 = r4.LJJIII
            java.lang.Object r2 = r0.getValue()
            androidx.lifecycle.MutableLiveData r2 = (androidx.lifecycle.MutableLiveData) r2
            java.lang.Object r0 = r2.getValue()
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r2.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r0 = r0.getSecond()
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r0
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r1 = r0.LIZIZ
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.STATUS.ERROR
            if (r1 == r0) goto L3c
            if (r3 == 0) goto L34
            boolean r0 = r5.LIZLLL
            if (r0 != 0) goto L3c
        L34:
            java.lang.String r0 = r5.LJIIJ
            boolean r0 = X.C414570G7g.LIZ(r0)
            if (r0 == 0) goto L4e
        L3c:
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.LIZJ()
            kotlin.Pair r0 = kotlin.TuplesKt.to(r5, r0)
            r2.setValue(r0)
            X.0G7d r0 = r4.LJIILL
            if (r0 == 0) goto L4e
            r0.LJFF(r5)
        L4e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource.LJIIL(com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest):androidx.lifecycle.MutableLiveData");
    }

    public final boolean LJJIIJ(boolean z) {
        if (this.LJIJJ.isInitialized() && this.LJIJJ.getValue().getValue() != null) {
            LiveDataWrapper<PanelInfoModel> value = this.LJIJJ.getValue().getValue();
            Intrinsics.checkNotNull(value);
            if (value.LIZIZ != LiveDataWrapper.STATUS.ERROR) {
                LiveDataWrapper<PanelInfoModel> value2 = this.LJIJJ.getValue().getValue();
                Intrinsics.checkNotNull(value2);
                if (value2.LIZIZ == LiveDataWrapper.STATUS.LOADING && z) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // X.C0G6E
    public final void LIZ(InterfaceC414540G7d repository) {
        Scheduler schedulerMainThread;
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.LJIILL = repository;
        CompositeDisposable compositeDisposable = this.LJIILLIIL;
        Observable<R> map = repository.LJIILLIIL().map(new AFunctionS443S0100000_9(new ALambdaS893S0100000_9(this, 661), 12));
        if (this.LJII) {
            schedulerMainThread = Schedulers.trampoline();
        } else {
            schedulerMainThread = AndroidSchedulers.mainThread();
        }
        compositeDisposable.add(map.observeOn(schedulerMainThread).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 662), 72)));
        LJIJJLI(repository);
        this.LJIILLIIL.add(repository.LJI().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(426), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 666), 72)));
        this.LJIILLIIL.add(repository.LJ().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(424), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 664), 72)));
        this.LJIILLIIL.add(repository.LJIIZILJ().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(425), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 665), 72)));
        this.LJIILLIIL.add(repository.LJIJJLI().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(421), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 659), 72)));
        CompositeDisposable compositeDisposable2 = this.LJIILLIIL;
        Observable<InterfaceC414550G7e> observableObserveOn = repository.LJIILJJIL().observeOn(AndroidSchedulers.mainThread());
        AConsumerS97S0100000_9 aConsumerS97S0100000_9 = new AConsumerS97S0100000_9(this, 73);
        C925940a5t c925940a5t = Functions.LIZLLL;
        compositeDisposable2.add(observableObserveOn.subscribe(aConsumerS97S0100000_9, c925940a5t));
        this.LJIILLIIL.add(repository.LJIILL().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS888S0100000_4(this, 712), 72), c925940a5t));
        this.LJIILLIIL.add(repository.LJJIIJ().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(422), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 660), 72)));
        this.LJIILLIIL.add(repository.LJJI().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(420), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 658), 72)));
        this.LJIILLIIL.add(repository.LJIJJ().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(423), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 663), 72)));
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public CategoryEffectModel LJI(int i, String category) {
        LiveDataWrapper<CategoryEffectModel> value;
        Intrinsics.checkNotNullParameter(category, "category");
        MutableLiveData<LiveDataWrapper<CategoryEffectModel>> mutableLiveData = this.LJIJJLI.getValue().get(category);
        if (mutableLiveData != null && (value = mutableLiveData.getValue()) != null) {
            return value.LIZ;
        }
        return null;
    }

    public void LJJIIZI(PanelInfoModel panelInfoModel, LiveDataWrapper<PanelInfoModel> successLiveData) {
        Intrinsics.checkNotNullParameter(panelInfoModel, "panelInfoModel");
        Intrinsics.checkNotNullParameter(successLiveData, "successLiveData");
        ArrayList arrayList = (ArrayList) this.LJIIJJI;
        arrayList.clear();
        CukaieManifest.LJFF().i("CategoryEffectPageSourceCrash prepare addAll in DefaultStickerSource");
        arrayList.addAll(panelInfoModel.getCategoryList());
        BuildersKt__Builders_commonKt.launch$default(LJJI(), null, null, new DefaultStickerSource$postPanelInfoDataUpdate$2(panelInfoModel, this, successLiveData, null), 3, null);
    }

    public final Pair<List<Effect>, Boolean> LJJIIJZLJL(String str, List<? extends Effect> list) {
        ArrayList arrayList;
        CopyOnWriteArrayList<C0G7Y> copyOnWriteArrayList = this.LJIILJJIL;
        ArrayList arrayList2 = new ArrayList();
        Iterator<C0G7Y> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C0G7Y next = it.next();
            C0G7Y c0g7y = next;
            try {
                List<EffectCategoryModel> listLIZIZ = C414600G7j.LIZIZ(this);
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                Iterator<T> it2 = listLIZIZ.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((EffectCategoryModel) it2.next()).getKey());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.rep.int47.mai.def30", "pinsti1ifnee1", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (arrayList.contains(str) || Intrinsics.areEqual(str, LJJIFFI())) {
                String key = C414600G7j.LIZIZ(this).get(c0g7y.LIZIZ).getKey();
                if (key.length() == 0 && C414580G7h.LIZ && Intrinsics.areEqual(str, LJJIFFI()) && c0g7y.LJ) {
                    key = LJJIFFI();
                }
                if (Intrinsics.areEqual(str, key)) {
                }
            }
            arrayList2.add(next);
        }
        if (!arrayList2.isEmpty()) {
            this.LJIILJJIL.removeAll(arrayList2);
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS63S0000000_9(15));
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = listSortedWith.iterator();
        while (it3.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, ((C0G7Y) it3.next()).LIZ);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            if (hashSet.add(((Effect) next2).getEffectId())) {
                arrayList4.add(next2);
            }
        }
        if (!arrayList4.isEmpty()) {
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it5 = arrayList4.iterator();
            while (it5.hasNext()) {
                arrayList5.add(((Effect) it5.next()).getId());
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj : list) {
                if (!arrayList5.contains(((Effect) obj).getId())) {
                    arrayList6.add(obj);
                }
            }
            return new Pair<>(CollectionsKt___CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList6), Boolean.TRUE);
        }
        return new Pair<>(list, Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIZ(com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel r14, boolean r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) throws java.lang.Throwable {
        /*
            r13 = this;
            r3 = r16
            r10 = r14
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postCategoryDataUpdate$1
            if (r0 == 0) goto L2b
            r5 = r3
            com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postCategoryDataUpdate$1 r5 = (com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postCategoryDataUpdate$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2b
            int r2 = r2 - r1
            r5.label = r2
        L15:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 2
            r11 = 1
            r12 = 0
            if (r0 == 0) goto L53
            if (r0 == r11) goto L41
            if (r0 != r3) goto L39
            java.lang.Object r2 = r5.L$0
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            goto L31
        L2b:
            com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postCategoryDataUpdate$1 r5 = new com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postCategoryDataUpdate$1
            r5.<init>(r13, r3)
            goto L15
        L31:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L36
            goto Lc6
        L36:
            r0 = move-exception
            goto Lcd
        L39:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L41:
            boolean r15 = r5.Z$0
            java.lang.Object r2 = r5.L$2
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            java.lang.Object r10 = r5.L$1
            com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel r10 = (com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel) r10
            java.lang.Object r8 = r5.L$0
            com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource r8 = (com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource) r8
            kotlin.ResultKt.throwOnFailure(r1)
            goto L6a
        L53:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.sync.Mutex r2 = r13.LJJIIZI
            r5.L$0 = r13
            r5.L$1 = r10
            r5.L$2 = r2
            r5.Z$0 = r15
            r5.label = r11
            java.lang.Object r0 = r2.lock(r12, r5)
            if (r0 != r4) goto L69
            return r4
        L69:
            r8 = r13
        L6a:
            java.lang.String r9 = r10.getCategoryKey()     // Catch: java.lang.Throwable -> Lcc
            java.util.Map<java.lang.String, java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect>> r0 = r8.LJIIL     // Catch: java.lang.Throwable -> Lcc
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> Lcc
            java.lang.Object r0 = r0.get(r9)     // Catch: java.lang.Throwable -> Lcc
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> Lcc
            if (r0 != 0) goto L7e
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> Lcc
        L7e:
            kotlin.Pair r7 = r8.LJJIIJZLJL(r9, r0)     // Catch: java.lang.Throwable -> Lcc
            java.util.Map<java.lang.String, java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect>> r1 = r8.LJIIL     // Catch: java.lang.Throwable -> Lcc
            java.lang.Object r0 = r7.getFirst()     // Catch: java.lang.Throwable -> Lcc
            r1.put(r9, r0)     // Catch: java.lang.Throwable -> Lcc
            java.lang.Object r0 = r7.getFirst()     // Catch: java.lang.Throwable -> Lcc
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> Lcc
            java.util.List r6 = kotlin.collections.CollectionsKt.toMutableList(r0)     // Catch: java.lang.Throwable -> Lcc
            kotlin.Lazy<X.0G6O> r0 = r8.LIZ     // Catch: java.lang.Throwable -> Lcc
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Lcc
            X.0G6O r0 = (X.C0G6O) r0     // Catch: java.lang.Throwable -> Lcc
            r0.LIZ(r9, r6)     // Catch: java.lang.Throwable -> Lcc
            kotlin.jvm.internal.ALambdaS893S0100000_9 r1 = new kotlin.jvm.internal.ALambdaS893S0100000_9     // Catch: java.lang.Throwable -> Lcc
            r0 = 667(0x29b, float:9.35E-43)
            r1.<init>(r8, r0)     // Catch: java.lang.Throwable -> Lcc
            X.C1365130lWG.LIZIZ(r6, r1)     // Catch: java.lang.Throwable -> Lcc
            r10.setEffects(r6)     // Catch: java.lang.Throwable -> Lcc
            kotlinx.coroutines.android.HandlerDispatcher r0 = X.C0MDL.LIZ     // Catch: java.lang.Throwable -> Lcc
            com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postCategoryDataUpdate$2$2 r6 = new com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postCategoryDataUpdate$2$2     // Catch: java.lang.Throwable -> Lcc
            if (r15 != 0) goto Lb4
            r11 = 0
        Lb4:
            r6.<init>(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Lcc
            r5.L$0 = r2     // Catch: java.lang.Throwable -> Lcc
            r5.L$1 = r12     // Catch: java.lang.Throwable -> Lcc
            r5.L$2 = r12     // Catch: java.lang.Throwable -> Lcc
            r5.label = r3     // Catch: java.lang.Throwable -> Lcc
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r6, r5)     // Catch: java.lang.Throwable -> Lcc
            if (r0 != r4) goto Lc6
            return r4
        Lc6:
            r2.unlock(r12)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lcc:
            r0 = move-exception
        Lcd:
            r2.unlock(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource.LJJIIZ(com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.lifecycle.MutableLiveData LJIJJ(java.util.Map r13, java.lang.String r14, boolean r15, boolean r16) {
        /*
            r12 = this;
            java.lang.String r0 = "category"
            r4 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.lifecycle.MutableLiveData r2 = r12.LJJ(r4)
            if (r15 == 0) goto L3d
            java.lang.Object r0 = r2.getValue()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r2.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r0
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r1 = r0.LIZIZ
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.STATUS.ERROR
            if (r1 != r0) goto L3d
        L21:
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.LIZJ()
            r2.setValue(r0)
            X.0G7d r0 = r12.LJIILL
            if (r0 == 0) goto L3d
            X.0G4p r3 = new X.0G4p
            r5 = 0
            r11 = 126(0x7e, float:1.77E-43)
            r9 = r16
            r10 = r13
            r6 = r5
            r7 = r5
            r8 = r5
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r0.LIZLLL(r3)
        L3d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource.LJIJJ(java.util.Map, java.lang.String, boolean, boolean):androidx.lifecycle.MutableLiveData");
    }

    public static void postCategoryDataUpdateNoSuspend$default(DefaultStickerSource defaultStickerSource, CategoryEffectModel categoryEffectModel, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            defaultStickerSource.getClass();
            Intrinsics.checkNotNullParameter(categoryEffectModel, "categoryEffectModel");
            String categoryKey = categoryEffectModel.getCategoryKey();
            List<? extends Effect> listEmptyList = (List) ((LinkedHashMap) defaultStickerSource.LJIIL).get(categoryKey);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Pair<List<Effect>, Boolean> pairLJJIIJZLJL = defaultStickerSource.LJJIIJZLJL(categoryKey, listEmptyList);
            defaultStickerSource.LJIIL.put(categoryKey, pairLJJIIJZLJL.getFirst());
            List<Effect> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) pairLJJIIJZLJL.getFirst());
            defaultStickerSource.LIZ.getValue().LIZ(categoryKey, mutableList);
            C1365130lWG.LIZIZ(mutableList, new ALambdaS893S0100000_9(defaultStickerSource, 668));
            categoryEffectModel.setEffects(mutableList);
            if (pairLJJIIJZLJL.getSecond().booleanValue()) {
                defaultStickerSource.LJJIIJZLJL.getValue().setValue(Boolean.TRUE);
            }
            MutableLiveData<LiveDataWrapper<CategoryEffectModel>> mutableLiveDataLJJ = defaultStickerSource.LJJ(categoryKey);
            LiveDataWrapper<CategoryEffectModel> liveDataWrapperLJ = LiveDataWrapper.LJ(categoryEffectModel);
            liveDataWrapperLJ.LJ = z;
            mutableLiveDataLJJ.setValue(liveDataWrapperLJ);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postCategoryDataUpdateNoSuspend");
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public LiveData<LiveDataWrapper<PanelInfoModel>> LJIJ(boolean z, boolean z2, String str, boolean z3, Observable<PanelInfoModel> observable, boolean z4) {
        InterfaceC414540G7d interfaceC414540G7d;
        String str2 = str;
        if (z && LJJIIJ(false)) {
            this.LJIJJ.getValue().setValue(LiveDataWrapper.LIZJ());
            if (str2 == null) {
                str2 = "";
            }
            PropInfoData propInfoData = this.LJFF;
            if (propInfoData != null) {
                propInfoData.setPanelInfoInvokeTime1(Long.valueOf(System.currentTimeMillis()));
            }
            StickerPanelInfoFetcherRequest stickerPanelInfoFetcherRequest = new StickerPanelInfoFetcherRequest(str2, 0, z2, false, z3, false, false, false, false, false, false, false, false, false, 130910);
            if (!this.LIZJ.getValue().LIZ(this.LJIILL) && (interfaceC414540G7d = this.LJIILL) != null) {
                IStickerRepository.DefaultImpls.fetchPanelInfo$default(interfaceC414540G7d, stickerPanelInfoFetcherRequest, null, 2, null);
            }
        }
        return this.LJIJJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    public LiveData<LiveDataWrapper<CategoryEffectModel>> LIZIZ(boolean z, boolean z2, String category, int i, int i2, int i3, int i4, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(category, "category");
        return LJIJJ(map, category, true, z2);
    }

    public DefaultStickerSource(PropInfoData propInfoData, String str, List defaultCategories, Lazy filter, Lazy pin, Lazy categoryPreProcessor, Lazy categoryPostProcessor, boolean z) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(categoryPreProcessor, "categoryPreProcessor");
        Intrinsics.checkNotNullParameter(categoryPostProcessor, "categoryPostProcessor");
        Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
        this.LIZ = filter;
        this.LIZIZ = pin;
        this.LIZJ = categoryPreProcessor;
        this.LIZLLL = categoryPostProcessor;
        this.LJ = defaultCategories;
        this.LJFF = propInfoData;
        this.LJI = str;
        this.LJII = z;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(941));
        this.LJIIIZ = new HashMap();
        this.LJIIJ = new HashMap();
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new LinkedHashMap();
        this.LJIILIIL = new HashMap<>();
        this.LJIILJJIL = new CopyOnWriteArrayList<>();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJIILLIIL = compositeDisposable;
        this.LJIIZILJ = new MutableLiveData<>();
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 262));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(619));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(615));
        this.LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(622));
        this.LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(621));
        this.LJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(623));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(617));
        this.LJJII = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(618));
        this.LJJIII = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(616));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(620));
        this.LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(942));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(874));
        this.LJJIIZI = MutexKt.Mutex$default(false, 1, null);
        compositeDisposable.add(((C0G6C) pin.getValue()).LIZJ().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 655), 72)));
        compositeDisposable.add(((C0G6O) filter.getValue()).LIZJ().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 656), 72)));
    }
}
