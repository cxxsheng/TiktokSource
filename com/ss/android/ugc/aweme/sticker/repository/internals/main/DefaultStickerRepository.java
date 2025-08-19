package com.ss.android.ugc.aweme.sticker.repository.internals.main;

import X.AbstractC413940G4v;
import X.C0G6C;
import X.C0G6E;
import X.C0G6F;
import X.C0G6O;
import X.C0G6P;
import X.C0G75;
import X.C0G7E;
import X.C0G7Z;
import X.C0GDR;
import X.C0RO1;
import X.C0RWK;
import X.C2306281F9b;
import X.C413880G4p;
import X.C413930G4u;
import X.C8164030t;
import X.InterfaceC413960G4x;
import X.InterfaceC414540G7d;
import X.InterfaceC414550G7e;
import X.InterfaceC431740Gpd;
import X.InterfaceC431780Gph;
import X.InterfaceC699930RQu;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.jedi.model.fetcher.IFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.repository.api.Error;
import com.ss.android.ugc.aweme.sticker.repository.api.IGenericTemplateResourceDownloader;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader;
import com.ss.android.ugc.aweme.sticker.repository.api.Success;
import com.ss.android.ugc.aweme.sticker.repository.api.util.StickerFileFunctions;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.repository.params.StickerPanelInfoFetcherRequest;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.effectmanager.common.exception.StatusCodeException;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListenerV2;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.net.RecommendSearchWordsResponse;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DefaultStickerRepository implements InterfaceC414540G7d {
    public final C0GDR LIZ;
    public final IFetcher<Unit, CategoryPageModel, C413880G4p, CategoryPageModel> LIZIZ;
    public final IFetcher<Unit, PanelInfoModel, StickerPanelInfoFetcherRequest, PanelInfoModel> LIZJ;
    public final C0G6E LIZLLL;
    public final Lazy<C0G6F> LJ;
    public final Lazy<InterfaceC431740Gpd> LJFF;
    public final Lazy<IStickerDownloader> LJI;
    public final C0RWK LJII;
    public final Lazy<C0G6O> LJIIIIZZ;
    public final Lazy<C0G6C> LJIIIZ;
    public final Lazy<InterfaceC413960G4x> LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final Function1<Effect, Unit> LJIILIIL;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJIILJJIL;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJIILL;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJIILLIIL;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJIIZILJ;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJIJ;
    public final BehaviorSubject<Pair<String, List<Object>>> LJIJI;
    public final BehaviorSubject<Pair<String, AbstractC413940G4v<?>>> LJIJJ;
    public final PublishSubject<InterfaceC414550G7e> LJIJJLI;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJIL;
    public final BehaviorSubject<Pair<GenericTemplateFetcherRequest, AbstractC413940G4v<?>>> LJJ;
    public final BehaviorSubject<Pair<TemplateRequestModel, AbstractC413940G4v<?>>> LJJI;
    public final Lazy LJJIFFI;
    public IFetcher<Unit, C2306281F9b, C8164030t, C2306281F9b> LJJII;
    public InterfaceC431780Gph LJJIII;
    public IFetcher<Unit, CKGenericTemplateRecommendData, GenericTemplateFetcherRequest, CKGenericTemplateRecommendData> LJJIIJ;
    public IGenericTemplateResourceDownloader LJJIIJZLJL;
    public IFetcher<Unit, GenericTemplatePanelData, TemplateRequestModel, GenericTemplatePanelData> LJJIIZ;
    public final CompositeDisposable LJJIIZI;
    public CompositeDisposable LJJIJ;
    public volatile List<? extends Effect> LJJIJIIJI;

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final C0GDR LJIIIIZZ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final C0G6E LJIIIZ() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final C0RWK LJIIJ() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final InterfaceC431780Gph LJIILIIL() {
        return this.LJJIII;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final IGenericTemplateResourceDownloader LJJII() {
        return this.LJJIIJZLJL;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final C0RO1 LIZ() {
        return this.LJIIIIZZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final InterfaceC413960G4x LIZIZ() {
        return this.LJIIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final C0G7Z LIZJ() {
        return this.LJIIIZ.getValue();
    }

    @Override // X.InterfaceC414540G7d
    public final Observable<AbstractC413940G4v<?>> LJ() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJIILL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC414540G7d
    public final Observable<AbstractC413940G4v<?>> LJI() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJIILJJIL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC414540G7d
    public final Observable<InterfaceC414550G7e> LJIILJJIL() {
        Observable<InterfaceC414550G7e> observableHide = this.LJIJJLI.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC414540G7d
    public final Observable<Pair<String, List<Object>>> LJIILL() {
        Observable<Pair<String, List<Object>>> observableHide = this.LJIJI.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC414540G7d
    public final Observable<AbstractC413940G4v<?>> LJIILLIIL() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJIJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC414540G7d
    public final Observable<AbstractC413940G4v<?>> LJIIZILJ() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJIILLIIL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final C0G7E LJIJ() {
        return this.LJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final IStickerDownloader LJIJI() {
        return this.LJI.getValue();
    }

    @Override // X.InterfaceC414540G7d
    public final Observable<Pair<TemplateRequestModel, AbstractC413940G4v<?>>> LJIJJ() {
        Observable<Pair<TemplateRequestModel, AbstractC413940G4v<?>>> observableHide = this.LJJI.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC414540G7d
    public final Observable<AbstractC413940G4v<?>> LJIJJLI() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJIIZILJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC414540G7d
    public final Observable<Pair<GenericTemplateFetcherRequest, AbstractC413940G4v<?>>> LJJI() {
        Observable<Pair<GenericTemplateFetcherRequest, AbstractC413940G4v<?>>> observableHide = this.LJJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC414540G7d
    public final Observable<Pair<String, AbstractC413940G4v<?>>> LJJIFFI() {
        Observable<Pair<String, AbstractC413940G4v<?>>> observableHide = this.LJIJJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC414540G7d
    public final Observable<AbstractC413940G4v<?>> LJJIIJ() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJIL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final InterfaceC431740Gpd LJJIIJZLJL() {
        return this.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final void invalidate() {
        this.LIZ.destroy();
        this.LIZLLL.dispose();
        Lazy<C0G6F> lazy = this.LJ;
        if (lazy.isInitialized()) {
            lazy.getValue().dispose();
        }
        Lazy<InterfaceC413960G4x> lazy2 = this.LJIIJ;
        if (lazy2.isInitialized()) {
            lazy2.getValue().LIZ();
        }
        this.LJJIIZI.dispose();
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final void LJIIL(PanelInfoModel panelInfoModel) {
        Intrinsics.checkNotNullParameter(panelInfoModel, "panelInfoModel");
        Success success = new Success(0, 0, panelInfoModel, null);
        CategoryEffectModel categoryEffectModel = panelInfoModel.getCategoryEffectModel();
        if (categoryEffectModel != null) {
            categoryEffectModel.getCategoryKey();
        }
        this.LJIJ.onNext(success);
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final void LJII(C0G6P request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LJIILJJIL.onNext(new C413930G4u());
        this.LIZ.LJJJJZ(request.LIZ, request.LIZIZ, request.LIZLLL, request.LJ, request.LIZJ, request.LJFF, new ISearchEffectListenerV2() { // from class: X.0G60
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(SearchEffectResponseV2 response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.LIZ.LJIILJJIL.onNext(new Success(0, 0, response, null));
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListenerV2
            public final void onFail(ExceptionResult e) {
                Exception statusCodeException;
                Intrinsics.checkNotNullParameter(e, "e");
                if (e.getException() != null) {
                    statusCodeException = e.getException();
                } else {
                    statusCodeException = new StatusCodeException(e.getErrorCode(), "search stickers failed");
                }
                BehaviorSubject<AbstractC413940G4v<?>> behaviorSubject = this.LIZ.LJIILJJIL;
                Intrinsics.checkNotNull(statusCodeException);
                behaviorSubject.onNext(new Error(0, null, statusCodeException));
            }
        });
    }

    public final void LJJIIZ(List<? extends Effect> list) {
        if (list == null) {
            return;
        }
        for (Effect effect : list) {
            if (this.LJIIL && StickerFileFunctions.checkEffectDownloaded(this.LIZ, effect, true, true, false)) {
                this.LJIILIIL.invoke(effect);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final void LIZLLL(C413880G4p request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LJJIIZI.add(this.LIZIZ.request(request).doOnSubscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(this, request, 138), 71)).observeOn(Schedulers.io()).map(new AFunctionS443S0100000_9(new ALambdaS893S0100000_9(this, 647), 11)).onErrorReturn(new AFunctionS443S0100000_9(new ALambdaS893S0100000_9(request, 648), 11)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(this, request, 139), 71)));
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final void LJFF(GenericTemplateFetcherRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        IFetcher<Unit, CKGenericTemplateRecommendData, GenericTemplateFetcherRequest, CKGenericTemplateRecommendData> iFetcher = this.LJJIIJ;
        if (iFetcher == null) {
            return;
        }
        CompositeDisposable compositeDisposable = this.LJJIIZI;
        Intrinsics.checkNotNull(iFetcher);
        compositeDisposable.add(iFetcher.request(request).doOnSubscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(this, request, 140), 71)).subscribeOn(Schedulers.io()).map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(413), 11)).onErrorReturn(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(414), 11)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(request, this, 141), 71)));
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final void LJJ(C8164030t request) {
        Intrinsics.checkNotNullParameter(request, "request");
        IFetcher<Unit, C2306281F9b, C8164030t, C2306281F9b> iFetcher = this.LJJII;
        if (iFetcher == null) {
            return;
        }
        CompositeDisposable compositeDisposable = this.LJJIIZI;
        Intrinsics.checkNotNull(iFetcher);
        compositeDisposable.add(iFetcher.request(request).subscribeOn(Schedulers.io()).doOnSubscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 649), 71)).map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(415), 11)).onErrorReturn(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(416), 11)).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 650), 71)));
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final void LJJIII(TemplateRequestModel request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.LJJIIZ == null) {
            return;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerSourceManager fetchGenericTemplatePanel Start , request = ");
        sb.append(request);
        sb.append(", requestCode = ");
        sb.append(System.identityHashCode(request));
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        CompositeDisposable compositeDisposable = this.LJJIIZI;
        IFetcher<Unit, GenericTemplatePanelData, TemplateRequestModel, GenericTemplatePanelData> iFetcher = this.LJJIIZ;
        Intrinsics.checkNotNull(iFetcher);
        compositeDisposable.add(iFetcher.request(request).doOnSubscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(this, request, 143), 71)).subscribeOn(Schedulers.io()).map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(417), 11)).onErrorReturn(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(418), 11)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(request, this, 144), 71)));
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final void LJIL(String str, Map<String, String> map) {
        this.LJIILL.onNext(new C413930G4u());
        this.LIZ.LJJJJIZL(str, map, new IEffectPlatformBaseListener<RecommendSearchWordsResponse>() { // from class: X.0G18
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(RecommendSearchWordsResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.LIZ.LJIILL.onNext(new Success(0, 0, response, null));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(RecommendSearchWordsResponse recommendSearchWordsResponse, com.ss.ugc.effectplatform.model.ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                BehaviorSubject<AbstractC413940G4v<?>> behaviorSubject = this.LIZ.LJIILL;
                Exception exc = exception.LIZLLL;
                if (exc == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("search sticker error ,msg :");
                    sb.append(exception.LIZIZ);
                    exc = new Exception(StringBuilderCache.release(sb));
                }
                behaviorSubject.onNext(new Error(0, null, exc));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository
    public final void LJIIJJI(StickerPanelInfoFetcherRequest request, Observable<PanelInfoModel> observable) {
        Scheduler schedulerIo;
        Scheduler schedulerMainThread;
        Intrinsics.checkNotNullParameter(request, "request");
        CompositeDisposable compositeDisposable = this.LJJIJ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        if (observable == null) {
            observable = this.LIZJ.request(request);
        } else if (request.LJIIIZ) {
            observable = observable.flatMap(new AFunctionS443S0100000_9(new ALambdaS482S0200000_9(this, request, 142), 11));
        }
        Observable<PanelInfoModel> observableDoOnSubscribe = observable.doOnSubscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 651), 71));
        if (this.LJIIJJI) {
            schedulerIo = Schedulers.trampoline();
        } else {
            schedulerIo = Schedulers.io();
        }
        Observable observableOnErrorReturn = observableDoOnSubscribe.observeOn(schedulerIo).map(new AFunctionS443S0100000_9(new ALambdaS893S0100000_9(this, 652), 11)).onErrorReturn(new AFunctionS443S0100000_9(new ALambdaS893S0100000_9(this, 653), 11));
        if (this.LJIIJJI) {
            schedulerMainThread = Schedulers.trampoline();
        } else {
            schedulerMainThread = AndroidSchedulers.mainThread();
        }
        Disposable disposableSubscribe = observableOnErrorReturn.observeOn(schedulerMainThread).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 654), 71));
        this.LJJIIZI.add(disposableSubscribe);
        if (request.LJIIJ) {
            CompositeDisposable compositeDisposable2 = new CompositeDisposable();
            compositeDisposable2.add(disposableSubscribe);
            this.LJJIJ = compositeDisposable2;
        }
    }

    public DefaultStickerRepository(String panel, C0GDR effectPlatform, IFetcher categoricalStickerFetcher, IFetcher stickerPanelInfoFetcher, C0G6E stickerSource, Lazy favoriteEditor, Lazy stickerFetcher, Lazy stickerDownloader, C0G75 stickerFileService, Lazy stickerFilter, Lazy stickerPin, Lazy categoryPostProcessor, boolean z, boolean z2, Function1 preCheckARTextStickerCanHandle) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(categoricalStickerFetcher, "categoricalStickerFetcher");
        Intrinsics.checkNotNullParameter(stickerPanelInfoFetcher, "stickerPanelInfoFetcher");
        Intrinsics.checkNotNullParameter(stickerSource, "stickerSource");
        Intrinsics.checkNotNullParameter(favoriteEditor, "favoriteEditor");
        Intrinsics.checkNotNullParameter(stickerFetcher, "stickerFetcher");
        Intrinsics.checkNotNullParameter(stickerDownloader, "stickerDownloader");
        Intrinsics.checkNotNullParameter(stickerFileService, "stickerFileService");
        Intrinsics.checkNotNullParameter(stickerFilter, "stickerFilter");
        Intrinsics.checkNotNullParameter(stickerPin, "stickerPin");
        Intrinsics.checkNotNullParameter(categoryPostProcessor, "categoryPostProcessor");
        Intrinsics.checkNotNullParameter(preCheckARTextStickerCanHandle, "preCheckARTextStickerCanHandle");
        this.LIZ = effectPlatform;
        this.LIZIZ = categoricalStickerFetcher;
        this.LIZJ = stickerPanelInfoFetcher;
        this.LIZLLL = stickerSource;
        this.LJ = favoriteEditor;
        this.LJFF = stickerFetcher;
        this.LJI = stickerDownloader;
        this.LJII = stickerFileService;
        this.LJIIIIZZ = stickerFilter;
        this.LJIIIZ = stickerPin;
        this.LJIIJ = categoryPostProcessor;
        this.LJIIJJI = z;
        this.LJIIL = z2;
        this.LJIILIIL = preCheckARTextStickerCanHandle;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LJIILJJIL = behaviorSubjectCreate;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.LJIILL = behaviorSubjectCreate2;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate3 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate3, "create(...)");
        this.LJIILLIIL = behaviorSubjectCreate3;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate4 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate4, "create(...)");
        this.LJIIZILJ = behaviorSubjectCreate4;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate5 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate5, "create(...)");
        this.LJIJ = behaviorSubjectCreate5;
        BehaviorSubject<Pair<String, List<Object>>> behaviorSubjectCreate6 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate6, "create(...)");
        this.LJIJI = behaviorSubjectCreate6;
        BehaviorSubject<Pair<String, AbstractC413940G4v<?>>> behaviorSubjectCreate7 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate7, "create(...)");
        this.LJIJJ = behaviorSubjectCreate7;
        PublishSubject<InterfaceC414550G7e> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIJJLI = publishSubjectCreate;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate8 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate8, "create(...)");
        this.LJIL = behaviorSubjectCreate8;
        BehaviorSubject<Pair<GenericTemplateFetcherRequest, AbstractC413940G4v<?>>> behaviorSubjectCreate9 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate9, "create(...)");
        this.LJJ = behaviorSubjectCreate9;
        BehaviorSubject<Pair<TemplateRequestModel, AbstractC413940G4v<?>>> behaviorSubjectCreate10 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate10, "create(...)");
        this.LJJI = behaviorSubjectCreate10;
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 261));
        stickerSource.LIZ(this);
        ((C0G6C) stickerPin.getValue()).LIZ(this);
        this.LJJIIZI = new CompositeDisposable();
    }
}
