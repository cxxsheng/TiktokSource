package com.dragon.reader.lib.support;

import X.C2215511Bgg;
import X.C2215531Bgi;
import X.C2215561Bgl;
import X.C2215611Bgq;
import X.C2215621Bgr;
import X.C2215641Bgt;
import X.C2215651Bgu;
import X.C2216091Bhc;
import X.C2216151Bhi;
import X.C2216161Bhj;
import X.InterfaceC2216111Bhe;
import Y.AActionS118S1100000_47;
import Y.AActionS421S0200000_47;
import Y.AConsumerS134S0100000_47;
import Y.AConsumerS291S0200000_47;
import Y.AFunctionS471S0200000_47;
import Y.AFunctionS478S0100000_47;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.CatalogProvider;
import com.dragon.reader.lib.datalevel.model.Chapter;
import com.dragon.reader.lib.dispatcher.raw.IRawDataObservable;
import com.dragon.reader.lib.drawlevel.view.PageViewLayout;
import com.dragon.reader.lib.interfaces.IPageViewUpdateHandler;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.model.ClearArgs;
import com.dragon.reader.lib.model.DataResult;
import com.dragon.reader.lib.model.LayoutType;
import com.dragon.reader.lib.model.PageSelectedArgs;
import com.dragon.reader.lib.model.PageViewUpdateArgs;
import com.dragon.reader.lib.model.TaskEndArgs;
import com.dragon.reader.lib.model.TurnPageByUserArgs;
import com.dragon.reader.lib.pager.AbsFrameController;
import com.dragon.reader.lib.pager.Direction;
import com.dragon.reader.lib.parserlevel.ReaderCacheManager;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.page.EmptyPage;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.parserlevel.model.page.InterceptArgs;
import com.dragon.reader.lib.parserlevel.model.page.InterceptPageData;
import com.dragon.reader.lib.support.DefaultFrameController;
import com.dragon.reader.lib.support.OperationCanceledException;
import com.dragon.reader.lib.support.framechange.ChapterChange;
import com.dragon.reader.lib.support.framechange.IFrameChange;
import com.dragon.reader.lib.support.framechange.PageChange;
import com.dragon.reader.lib.support.navigation.IRedirectProcessor;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
import com.dragon.reader.lib.util.log.LogHelper;
import com.dragon.reader.lib.utils.RxUtilsKt;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS171S1100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes43.dex */
public class DefaultFrameController extends AbsFrameController {
    public PageViewLayout[] g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(63));
    public Disposable i;
    public Disposable j;

    public final IDragonPage[] LJIILIIL() {
        return (IDragonPage[]) this.h.getValue();
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    @Deprecated(message = "this method is not trusted in up-down turn mode", replaceWith = @ReplaceWith(expression = "getRealCurrentPageData()", imports = {}))
    public final IDragonPage getCurrentPageData() {
        return LJIILIIL()[1];
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final IDragonPage getNextPageData() {
        return LJIILIIL()[2];
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final IDragonPage getPreviousPageData() {
        return LJIILIIL()[0];
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public View getCurrentView() {
        PageViewLayout[] pageViewLayoutArr = this.g;
        if (pageViewLayoutArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageLayouts");
        }
        return pageViewLayoutArr[1];
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public View getNextView() {
        PageViewLayout[] pageViewLayoutArr = this.g;
        if (pageViewLayoutArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageLayouts");
        }
        return pageViewLayoutArr[2];
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public View getPreviousView() {
        PageViewLayout[] pageViewLayoutArr = this.g;
        if (pageViewLayoutArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageLayouts");
        }
        return pageViewLayoutArr[0];
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final boolean hasNext() {
        if (LJIILIIL()[2] != null) {
            return true;
        }
        return false;
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final boolean hasPrevious() {
        if (LJIILIIL()[0] == null) {
            return false;
        }
        return true;
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final boolean isCurrentRunning() {
        return !RxUtilsKt.LIZ(this.i);
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController, com.dragon.reader.lib.interfaces.IObjectDestroy
    public void onDestroy() {
        super.onDestroy();
        RxUtilsKt.safeDispose(this.i);
        RxUtilsKt.safeDispose(this.j);
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final Triple<Object, Direction, Boolean> isOperationBlocked() {
        Triple<Object, Direction, Boolean> tripleIsOperationBlocked = isOperationBlocked(Direction.PREVIOUS);
        if (!tripleIsOperationBlocked.getThird().booleanValue()) {
            return isOperationBlocked(Direction.NEXT);
        }
        return tripleIsOperationBlocked;
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public IDragonPage getRealCurrentPageData() {
        if (ReaderUtils.LIZLLL(getFramePager().getPageTurnMode())) {
            return LJIILIIL()[1];
        }
        List<View> visibleChildren = getFramePager().getVisibleChildren();
        Intrinsics.checkExpressionValueIsNotNull(visibleChildren, "framePager.visibleChildren");
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) visibleChildren);
        if (!(objFirstOrNull instanceof PageViewLayout)) {
            objFirstOrNull = null;
        }
        PageViewLayout pageViewLayout = (PageViewLayout) objFirstOrNull;
        if (pageViewLayout == null) {
            return null;
        }
        return pageViewLayout.getPageData();
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final void notifyThemeChanged() {
        super.notifyThemeChanged();
        LJIIZILJ();
        invalidateAllPageView();
        IReaderConfig readerConfig = getClient().getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "client.readerConfig");
        Drawable background = readerConfig.getBackground();
        Intrinsics.checkExpressionValueIsNotNull(background, "client.readerConfig.background");
        setAllPageViewBackground(background);
    }

    public final void LJIIZILJ() {
        IPageViewUpdateHandler pageViewUpdateHandler = getClient().getPageViewUpdateHandler();
        Intrinsics.checkExpressionValueIsNotNull(pageViewUpdateHandler, "client.pageViewUpdateHandler");
        int length = LJIILIIL().length;
        for (int i = 0; i < length; i++) {
            PageViewLayout[] pageViewLayoutArr = this.g;
            if (pageViewLayoutArr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageLayouts");
            }
            PageViewLayout pageViewLayout = pageViewLayoutArr[i];
            IDragonPage iDragonPage = LJIILIIL()[i];
            getClient();
            pageViewUpdateHandler.onHandle(new PageViewUpdateArgs(pageViewLayout, iDragonPage));
        }
        PageViewLayout[] pageViewLayoutArr2 = this.g;
        if (pageViewLayoutArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageLayouts");
        }
        for (PageViewLayout pageViewLayout2 : pageViewLayoutArr2) {
            IReaderConfig readerConfig = getClient().getReaderConfig();
            Intrinsics.checkExpressionValueIsNotNull(readerConfig, "client.readerConfig");
            int pageTurnMode = readerConfig.getPageTurnMode();
            PageViewLayout[] pageViewLayoutArr3 = this.g;
            if (pageViewLayoutArr3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageLayouts");
            }
            boolean z = true;
            if (pageViewLayout2 != pageViewLayoutArr3[1]) {
                z = false;
            }
            pageViewLayout2.dispatchPageVisibility(pageTurnMode, z);
        }
    }

    public IDragonPage LJIILL(IDragonPage iDragonPage) {
        return getPreviousData(iDragonPage);
    }

    public final List<IDragonPage> LJIIJJI(String str) {
        return ReaderCacheManager.Companion.getInstance(getClient()).LIZIZ(str);
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final void updateToNext(PageChange pageChange) {
        LJIJ(1, 2, 0);
        setCurrentData(LJIILIIL()[2], pageChange);
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final void updateToPrevious(PageChange pageChange) {
        LJIJ(2, 0, 1);
        setCurrentData(LJIILIIL()[0], pageChange);
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final void dispatchCurrentSelected(IFrameChange iFrameChange) {
        IDragonPage iDragonPage = LJIILIIL()[1];
        if (iDragonPage != null) {
            getClient().getRawDataObservable().dispatch(new PageSelectedArgs(iDragonPage));
        }
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController, com.dragon.reader.lib.interfaces.IClient
    public final void onClientAttach(ReaderClient readerClient) {
        super.onClientAttach(readerClient);
        Context context = readerClient.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "readerClient.context");
        this.g = LJI(context);
    }

    public PageViewLayout[] LJI(Context context) {
        PageViewLayout[] pageViewLayoutArr = new PageViewLayout[3];
        int i = 0;
        do {
            PageViewLayout pageViewLayout = new PageViewLayout(context, i);
            pageViewLayout.setDrawHelper(getClient().getPageDrawHelper());
            IReaderConfig readerConfig = getClient().getReaderConfig();
            Intrinsics.checkExpressionValueIsNotNull(readerConfig, "client.readerConfig");
            pageViewLayout.setBackgroundColor(readerConfig.getBackgroundColor());
            pageViewLayoutArr[i] = pageViewLayout;
            i++;
        } while (i < 3);
        return pageViewLayoutArr;
    }

    public IDragonPage LJIIL(IDragonPage iDragonPage) {
        if (iDragonPage instanceof InterceptPageData) {
            return ((InterceptPageData) iDragonPage).getNext();
        }
        return getNextData(new EmptyPage(iDragonPage.getChapterId(), iDragonPage.getName(), 0, 0, null, 28, null));
    }

    public IDragonPage LJIILJJIL(IDragonPage iDragonPage) {
        if (iDragonPage instanceof InterceptPageData) {
            return ((InterceptPageData) iDragonPage).getPrevious();
        }
        return getPreviousData(new EmptyPage(iDragonPage.getChapterId(), iDragonPage.getName(), 0, 0, null, 28, null));
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public IDragonPage getPreviousData(IDragonPage iDragonPage) {
        IDragonPage previousFrameData;
        ReaderCacheManager companion = ReaderCacheManager.Companion.getInstance(getClient());
        if (iDragonPage instanceof InterceptPageData) {
            InterceptPageData interceptPageData = (InterceptPageData) iDragonPage;
            IDragonPage previous = interceptPageData.getPrevious();
            if (previous != null) {
                IDragonPage iDragonPageLJIIJ = LJIIJ(previous.getIndex(), previous.getChapterId());
                if (iDragonPageLJIIJ != null) {
                    previous = iDragonPageLJIIJ;
                }
            }
            interceptPageData.LIZLLL(previous);
            previousFrameData = interceptPageData.getPrevious();
        } else {
            previousFrameData = getPreviousFrameData(iDragonPage, companion);
        }
        while (previousFrameData != null && !previousFrameData.isReady()) {
            previousFrameData = getPreviousFrameData(previousFrameData, companion);
        }
        return previousFrameData;
    }

    public final void setAllPageViewBackground(Drawable drawable) {
        IReaderConfig readerConfig = getClient().getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "client.readerConfig");
        if (readerConfig.isUpDownPageMode()) {
            getPreviousView().setBackground(null);
            getCurrentView().setBackground(null);
            getNextView().setBackground(null);
        } else {
            getPreviousView().setBackground(drawable);
            getCurrentView().setBackground(drawable);
            getNextView().setBackground(drawable);
        }
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public void clearCache(ClearArgs clearArgs) {
        ReaderCacheManager companion = ReaderCacheManager.Companion.getInstance(getClient());
        companion.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear layout data cache: ");
        sb.append(clearArgs);
        ReaderLog.i(StringBuilderCache.release(sb), new Object[0]);
        String[] strArr = clearArgs.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(strArr, "args.excludeIds");
        if (strArr.length == 0) {
            companion.LIZ.evictAll();
            return;
        }
        HashSet hashSet = new HashSet(clearArgs.LIZ.length);
        String[] strArr2 = clearArgs.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(strArr2, "args.excludeIds");
        for (String str : strArr2) {
            hashSet.add(str);
        }
        Map<String, Chapter> snapShot = companion.LIZ.snapshot();
        Intrinsics.checkExpressionValueIsNotNull(snapShot, "snapShot");
        Iterator<Map.Entry<String, Chapter>> it = snapShot.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            String[] strArr3 = clearArgs.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(strArr3, "args.excludeIds");
            if (!ArraysKt___ArraysKt.contains(strArr3, key)) {
                companion.LIZ.remove(key);
            }
        }
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public IDragonPage getNextData(IDragonPage iDragonPage) {
        IDragonPage nextFrameData;
        ReaderCacheManager companion = ReaderCacheManager.Companion.getInstance(getClient());
        if (iDragonPage instanceof InterceptPageData) {
            InterceptPageData interceptPageData = (InterceptPageData) iDragonPage;
            IDragonPage next = interceptPageData.getNext();
            if (next != null) {
                IDragonPage iDragonPageLJIIJ = LJIIJ(next.getIndex(), next.getChapterId());
                if (iDragonPageLJIIJ != null) {
                    next = iDragonPageLJIIJ;
                }
            }
            interceptPageData.LIZJ(next);
            nextFrameData = interceptPageData.getNext();
        } else {
            nextFrameData = getNextFrameData(iDragonPage, companion);
        }
        while (nextFrameData != null && !nextFrameData.isReady()) {
            IDragonPage nextFrameData2 = getNextFrameData(nextFrameData, companion);
            if (Intrinsics.areEqual(nextFrameData2, nextFrameData)) {
                break;
            }
            nextFrameData = nextFrameData2;
        }
        return nextFrameData;
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final Triple<Object, Direction, Boolean> isOperationBlocked(Direction direction) {
        IDragonPage iDragonPage = LJIILIIL()[1];
        if (iDragonPage == null) {
            return new Triple<>(null, direction, Boolean.FALSE);
        }
        IDragonLine iDragonLine = (IDragonLine) CollectionsKt___CollectionsKt.lastOrNull((List) iDragonPage.getLineList());
        if (iDragonPage.isOperationBlocked(direction)) {
            return new Triple<>(iDragonPage, direction, Boolean.TRUE);
        }
        if (iDragonLine != null) {
            int i = C2216151Bhi.LIZ[direction.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return new Triple<>(null, Direction.INVALID, Boolean.FALSE);
                }
                if (iDragonLine.isBlockedToPrevious()) {
                    return new Triple<>(iDragonLine, Direction.PREVIOUS, Boolean.TRUE);
                }
                return new Triple(null, Direction.PREVIOUS, Boolean.FALSE);
            }
            if (iDragonLine.isBlockedToNext()) {
                return new Triple<>(iDragonLine, Direction.NEXT, Boolean.TRUE);
            }
            return new Triple(null, Direction.NEXT, Boolean.FALSE);
        }
        return new Triple<>(null, Direction.INVALID, Boolean.FALSE);
    }

    public Observable<IDragonPage> reloadChapterData(final String str) {
        if (str.length() == 0) {
            Observable<IDragonPage> observableJust = Observable.just(new EmptyPage(null, null, 0, 0, null, 31, null));
            Intrinsics.checkExpressionValueIsNotNull(observableJust, "Observable.just(EmptyPage())");
            return observableJust;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<IDragonPage> observableDoOnComplete = Observable.create(new ObservableOnSubscribe<T>() { // from class: com.dragon.reader.lib.support.DefaultFrameController.reloadChapterData.1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<IDragonPage> observableEmitter) {
                InterfaceC2216111Bhe interfaceC2216111BheLIZ = InterfaceC2216111Bhe.LIZ.LIZ(DefaultFrameController.this.getClient());
                if (interfaceC2216111BheLIZ != null) {
                    long j = jCurrentTimeMillis;
                    EmptyPage emptyPage = new EmptyPage(str, 0);
                    LayoutType layoutType = LayoutType.RE_LOAD;
                    IRedirectProcessor.LIZ.getClass();
                    interfaceC2216111BheLIZ.LIZLLL(j, emptyPage, observableEmitter, layoutType, C2215561Bgl.LIZ, true);
                    return;
                }
                observableEmitter.onComplete();
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new Function<T, R>() { // from class: com.dragon.reader.lib.support.DefaultFrameController.reloadChapterData.2
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                IDragonPage currentPageData = DefaultFrameController.this.getCurrentPageData();
                if (!(currentPageData instanceof InterceptPageData)) {
                    if (currentPageData != null) {
                        currentPageData = DefaultFrameController.this.LJIIJ(currentPageData.getIndex(), currentPageData.getChapterId());
                        if (currentPageData == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("chapterId: ");
                            sb.append(str);
                            sb.append(" has not page data list");
                            throw new NullPointerException(StringBuilderCache.release(sb));
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("chapterId: ");
                        sb2.append(str);
                        sb2.append(" has not page data list");
                        throw new NullPointerException(StringBuilderCache.release(sb2));
                    }
                }
                return currentPageData;
            }
        }).doOnSubscribe(new Consumer<Disposable>() { // from class: com.dragon.reader.lib.support.DefaultFrameController.reloadChapterData.3
            @Override // io.reactivex.functions.Consumer
            public final void accept(Disposable disposable) {
                LogHelper logHelper = DefaultFrameController.this.getLogHelper();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("开始【重载】章节, cid=");
                sb.append(str);
                logHelper.info(StringBuilderCache.release(sb));
                DefaultFrameController.this.getClient().getRawDataObservable().dispatch(new Object() { // from class: X.1Bhs
                });
            }
        }).doOnError(new AConsumerS134S0100000_47(this, 18)).doOnComplete(new AActionS118S1100000_47(this, str, 0));
        Intrinsics.checkExpressionValueIsNotNull(observableDoOnComplete, "Observable.create<IDrago…erId}\")\n                }");
        return observableDoOnComplete;
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public void dispatchLoadingTask(final IFrameChange iFrameChange) {
        IRedirectProcessor c2215611Bgq;
        InterfaceC2216111Bhe interfaceC2216111BheLIZ;
        String chapterId;
        String chapterId2;
        final IDragonPage iDragonPage = LJIILIIL()[1];
        final long jCurrentTimeMillis = System.currentTimeMillis();
        getClient().c.onLoadingTaskStart(iFrameChange);
        Disposable disposable = this.i;
        if (disposable != null) {
            RxUtilsKt.safeDispose(disposable);
        }
        Disposable disposable2 = this.j;
        if (disposable2 != null) {
            RxUtilsKt.safeDispose(disposable2);
        }
        if (!(iFrameChange instanceof PageChange) && (interfaceC2216111BheLIZ = InterfaceC2216111Bhe.LIZ.LIZ(getClient())) != null) {
            CatalogProvider catalogProvider = getClient().getCatalogProvider();
            if (iDragonPage != null) {
                chapterId = iDragonPage.getChapterId();
            } else {
                chapterId = null;
            }
            interfaceC2216111BheLIZ.LIZ(catalogProvider.getPreviousId(chapterId));
            CatalogProvider catalogProvider2 = getClient().getCatalogProvider();
            if (iDragonPage != null) {
                chapterId2 = iDragonPage.getChapterId();
            } else {
                chapterId2 = null;
            }
            interfaceC2216111BheLIZ.LIZ(catalogProvider2.LJI(chapterId2));
        }
        if (iDragonPage != null) {
            C2215621Bgr redirectModel = getRedirectModel(iDragonPage, iFrameChange);
            if (redirectModel != null && Intrinsics.areEqual(redirectModel.LIZIZ, iDragonPage.getChapterId())) {
                compareAndSetRedirectModel(redirectModel, null);
                c2215611Bgq = new C2215611Bgq(redirectModel);
            } else if (iDragonPage instanceof EmptyPage) {
                final EmptyPage emptyPage = (EmptyPage) iDragonPage;
                c2215611Bgq = new IRedirectProcessor(emptyPage) { // from class: X.1Bgm
                    public final LogHelper LIZIZ = new LogHelper("ReaderLog-EmptyPageRedirect");
                    public final EmptyPage LIZJ;

                    {
                        this.LIZJ = emptyPage;
                    }

                    @Override // com.dragon.reader.lib.support.navigation.IRedirectProcessor
                    public final boolean isRedirectTargetPage(IDragonPage iDragonPage2) {
                        boolean zIsRedirectTargetPage;
                        IRedirectProcessor iRedirectProcessor = this.LIZJ.a;
                        if (iRedirectProcessor != null) {
                            zIsRedirectTargetPage = iRedirectProcessor.isRedirectTargetPage(iDragonPage2);
                            if (zIsRedirectTargetPage) {
                            }
                            return zIsRedirectTargetPage;
                        }
                        if (iDragonPage2.getIndex() == this.LIZJ.getIndex()) {
                            zIsRedirectTargetPage = true;
                        } else {
                            return false;
                        }
                        if (iRedirectProcessor != null) {
                            LogHelper logHelper = this.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("processor redirect ");
                            sb.append(this.LIZJ.getIndex());
                            sb.append(" to ");
                            sb.append(iDragonPage2.getIndex());
                            logHelper.info(StringBuilderCache.release(sb));
                            return zIsRedirectTargetPage;
                        }
                        LogHelper logHelper2 = this.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("redirect ");
                        sb2.append(this.LIZJ.getIndex());
                        sb2.append(" to ");
                        sb2.append(iDragonPage2.getIndex());
                        logHelper2.info(StringBuilderCache.release(sb2));
                        return zIsRedirectTargetPage;
                    }

                    @Override // com.dragon.reader.lib.support.navigation.IRedirectProcessor
                    public final IDragonPage getRedirectTargetPage(List<? extends IDragonPage> list) {
                        IDragonPage redirectTargetPage;
                        EmptyPage emptyPage2 = this.LIZJ;
                        IRedirectProcessor iRedirectProcessor = emptyPage2.a;
                        if (iRedirectProcessor != null) {
                            redirectTargetPage = iRedirectProcessor.getRedirectTargetPage(list);
                        } else if (emptyPage2.getIndex() < list.size() && this.LIZJ.getIndex() >= 0) {
                            redirectTargetPage = (IDragonPage) CollectionsKt___CollectionsKt.getOrNull(list, this.LIZJ.getIndex());
                            if (redirectTargetPage == null) {
                                redirectTargetPage = (IDragonPage) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                            }
                        } else {
                            redirectTargetPage = (IDragonPage) CollectionsKt___CollectionsKt.lastOrNull((List) list);
                        }
                        Integer numValueOf = null;
                        if (iRedirectProcessor != null) {
                            LogHelper logHelper = this.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("processor finally redirect ");
                            sb.append(this.LIZJ.getIndex());
                            sb.append(" to ");
                            if (redirectTargetPage != null) {
                                numValueOf = Integer.valueOf(redirectTargetPage.getIndex());
                            }
                            sb.append(numValueOf);
                            sb.append(", pages:");
                            sb.append(list.size());
                            logHelper.info(StringBuilderCache.release(sb));
                            return redirectTargetPage;
                        }
                        LogHelper logHelper2 = this.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("finally redirect ");
                        sb2.append(this.LIZJ.getIndex());
                        sb2.append(" to ");
                        if (redirectTargetPage != null) {
                            numValueOf = Integer.valueOf(redirectTargetPage.getIndex());
                        }
                        sb2.append(numValueOf);
                        sb2.append(", pages:");
                        sb2.append(list.size());
                        logHelper2.info(StringBuilderCache.release(sb2));
                        return redirectTargetPage;
                    }
                };
            } else {
                c2215611Bgq = new C2215511Bgg(iDragonPage) { // from class: X.1Bgj
                    public final LogHelper LIZIZ = new LogHelper("ReaderLog-PageRedirectProcessor");
                    public final int LIZJ;

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PageRedirectProcessor{pageIndex=");
                        sb.append(this.LIZJ);
                        sb.append('}');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZJ = iDragonPage.getIndex();
                    }

                    @Override // X.C2215511Bgg, com.dragon.reader.lib.support.navigation.IRedirectProcessor
                    public final IDragonPage getRedirectTargetPage(List<? extends IDragonPage> list) {
                        IDragonPage iDragonPage2;
                        Integer numValueOf;
                        int i;
                        if (this.LIZJ < list.size() && (i = this.LIZJ) >= 0) {
                            iDragonPage2 = list.get(i);
                        } else {
                            iDragonPage2 = (IDragonPage) CollectionsKt___CollectionsKt.lastOrNull((List) list);
                        }
                        LogHelper logHelper = this.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("finally redirect ");
                        sb.append(this.LIZJ);
                        sb.append(" to ");
                        if (iDragonPage2 != null) {
                            numValueOf = Integer.valueOf(iDragonPage2.getIndex());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(", pages:");
                        sb.append(list.size());
                        logHelper.info(StringBuilderCache.release(sb));
                        return iDragonPage2;
                    }
                };
            }
        } else {
            IRedirectProcessor.LIZ.getClass();
            c2215611Bgq = C2215561Bgl.LIZ;
        }
        this.i = LJFF(jCurrentTimeMillis, iDragonPage, c2215611Bgq).map(new Function<T, R>(iDragonPage, iFrameChange, jCurrentTimeMillis) { // from class: X.1Bha
            public final /* synthetic */ IDragonPage b;
            public final /* synthetic */ long c;

            {
                this.c = jCurrentTimeMillis;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0163  */
            @Override // io.reactivex.functions.Function
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object apply(java.lang.Object r11) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 408
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2216071Bha.apply(java.lang.Object):java.lang.Object");
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS291S0200000_47(iFrameChange, this, 1), new Consumer<Throwable>() { // from class: X.1Bhb
            @Override // io.reactivex.functions.Consumer
            public final void accept(Throwable th) {
                String chapterId3;
                Throwable th2 = th;
                boolean z = th2 instanceof OperationCanceledException;
                LogHelper logHelper = this.a.getLogHelper();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[dispatchLoadingTask] error. cid=");
                IDragonPage iDragonPage2 = iDragonPage;
                if (iDragonPage2 != null) {
                    chapterId3 = iDragonPage2.getChapterId();
                } else {
                    chapterId3 = null;
                }
                sb.append(chapterId3);
                sb.append(", isCanceled=");
                sb.append(z);
                logHelper.info(StringBuilderCache.release(sb));
                if (z && this.a.getClient().getOptimizeConfig().getUseNewLoadingImpl()) {
                    return;
                }
                this.a.disposeLoadingTaskResult(new DataResult<>(null, th2), iFrameChange);
                DefaultFrameController defaultFrameController = this.a;
                C2216181Bhl c2216181Bhl = new C2216181Bhl();
                defaultFrameController.LJIIZILJ();
                defaultFrameController.getClient().getRawDataObservable().dispatch(c2216181Bhl);
                this.a.getClient().getRawDataObservable().dispatch(new TaskEndArgs(iFrameChange, -1));
                DefaultFrameController defaultFrameController2 = this.a;
                defaultFrameController2.dispatchFrameReset(new C2216161Bhj(defaultFrameController2.LJIILIIL()[1], iFrameChange));
                this.a.getClient().c.onLoadingTaskEnd(iFrameChange);
            }
        }, new Action() { // from class: X.1BhZ
            @Override // io.reactivex.functions.Action
            public final void run() {
                String chapterId3;
                LogHelper logHelper = this.a.getLogHelper();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[dispatchLoadingTask] onComplete ");
                IDragonPage iDragonPage2 = iDragonPage;
                if (iDragonPage2 != null) {
                    chapterId3 = iDragonPage2.getChapterId();
                } else {
                    chapterId3 = null;
                }
                sb.append(chapterId3);
                logHelper.info(StringBuilderCache.release(sb));
                DefaultFrameController defaultFrameController = this.a;
                defaultFrameController.getClient().getRawDataObservable().dispatch(new TaskEndArgs(iFrameChange, 0));
                this.a.getClient().c.onLoadingTaskEnd(iFrameChange);
            }
        });
    }

    public final IDragonPage LJIIJ(int i, String str) {
        List<IDragonPage> listLIZIZ;
        if (str == null || (listLIZIZ = ReaderCacheManager.Companion.getInstance(getClient()).LIZIZ(str)) == null) {
            return null;
        }
        return (IDragonPage) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, i);
    }

    public void disposeLoadingTaskResult(DataResult<IDragonPage> dataResult, IFrameChange iFrameChange) {
        IDragonPage[] iDragonPageArr = new IDragonPage[3];
        iDragonPageArr[1] = LJIILIIL()[1];
        if (!dataResult.isSuccess()) {
            IDragonPage iDragonPage = iDragonPageArr[1];
            if (iDragonPage != null) {
                iDragonPage.setTag("key_reader_error_throwable", dataResult.throwable);
            }
            LogHelper logHelper = getLogHelper();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("章节加载有错：error = ");
            sb.append(dataResult);
            logHelper.error(StringBuilderCache.release(sb));
        } else {
            IDragonPage iDragonPage2 = dataResult.data;
            if (!(iDragonPage2 instanceof EmptyPage)) {
                if (iDragonPage2 instanceof InterceptPageData) {
                    iDragonPageArr[1] = iDragonPage2;
                } else {
                    IDragonPage iDragonPageLJIIJ = LJIIJ(dataResult.data.getIndex(), iDragonPage2.getChapterId());
                    iDragonPageArr[1] = iDragonPageLJIIJ;
                    if (iDragonPageLJIIJ == null) {
                        iDragonPageArr[1] = dataResult.data;
                    }
                }
                IDragonPage iDragonPage3 = iDragonPageArr[1];
                if (iDragonPage3 != null) {
                    iDragonPage3.setTag("key_reader_error_throwable", null);
                }
            }
        }
        IDragonPage iDragonPage4 = iDragonPageArr[1];
        iDragonPageArr[0] = getPreviousData(iDragonPage4);
        iDragonPageArr[2] = getNextData(iDragonPage4);
        LJIIIIZZ(iDragonPageArr, iFrameChange, true);
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public void setCurrentData(IDragonPage iDragonPage, IFrameChange iFrameChange) {
        if (iDragonPage == null) {
            getLogHelper().error("current pageData is null");
            return;
        }
        if (!isClientAvailable()) {
            getLogHelper().error("client为空，页面可能已销毁");
            return;
        }
        LJIIIIZZ(new IDragonPage[]{getPreviousData(iDragonPage), iDragonPage, getNextData(iDragonPage)}, iFrameChange, false);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        dispatchFrameReset(new C2216161Bhj(LJIILIIL()[1], iFrameChange));
        LJIIZILJ();
        LogHelper logHelper = getLogHelper();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCurrentData: 刷新布局耗时:");
        sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        sb.append("ms");
        logHelper.info(StringBuilderCache.release(sb));
        if (iFrameChange.LIZ) {
            dispatchLoadingTask(iFrameChange);
        }
    }

    public final Completable LJII(long j, IDragonPage iDragonPage) {
        boolean z;
        Observable map;
        IDragonPage iDragonPageLJIILJJIL = LJIILJJIL(iDragonPage);
        IDragonPage iDragonPageLJIIL = LJIIL(iDragonPage);
        boolean z2 = false;
        if (iDragonPageLJIILJJIL != null && !ReaderCacheManager.Companion.getInstance(getClient()).LIZJ(iDragonPageLJIILJJIL)) {
            z = false;
        } else {
            z = true;
        }
        if (iDragonPageLJIIL == null || ReaderCacheManager.Companion.getInstance(getClient()).LIZJ(iDragonPageLJIIL)) {
            z2 = true;
        }
        if (z) {
            if (z2) {
                Completable completableComplete = Completable.complete();
                Intrinsics.checkExpressionValueIsNotNull(completableComplete, "Completable.complete()");
                return completableComplete;
            }
            IRedirectProcessor.LIZ.getClass();
            map = LJFF(j, iDragonPageLJIIL, C2215561Bgl.LIZ).map(new AFunctionS478S0100000_47(iDragonPage, 7));
        } else if (!z2) {
            IRedirectProcessor.LIZ.getClass();
            map = LJFF(j, iDragonPageLJIILJJIL, C2215561Bgl.LIZIZ).concatMap(new C2216091Bhc(this, iDragonPage, j, iDragonPageLJIIL));
        } else {
            IRedirectProcessor.LIZ.getClass();
            map = LJFF(j, iDragonPageLJIILJJIL, C2215561Bgl.LIZIZ).map(new AFunctionS478S0100000_47(iDragonPage, 6));
        }
        Completable completableFlatMapCompletable = map.onErrorReturn(new AFunctionS478S0100000_47(this, 5)).flatMapCompletable(new Function<Unit, CompletableSource>() { // from class: X.0oXu
            @Override // io.reactivex.functions.Function
            public final CompletableSource apply(Unit unit) {
                return Completable.complete();
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(completableFlatMapCompletable, "single.onErrorReturn {\n …able.complete()\n        }");
        return completableFlatMapCompletable;
    }

    public final IDragonPage getPreviousFrameData(IDragonPage iDragonPage, ReaderCacheManager readerCacheManager) {
        IDragonPage iDragonPage2;
        if (iDragonPage == null) {
            return null;
        }
        IReaderConfig readerConfig = getClient().getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "client.readerConfig");
        boolean zIsSingleChapterMode = readerConfig.isSingleChapterMode();
        String previousId = readerCacheManager.LIZIZ.getCatalogProvider().getPreviousId(iDragonPage.getChapterId());
        if (iDragonPage.getLineList().isEmpty()) {
            if (zIsSingleChapterMode || previousId == null || previousId.length() == 0) {
                return null;
            }
            List<IDragonPage> pageList = ReaderCacheManager.Companion.getInstance(getClient()).getPageList(previousId);
            if (pageList != null && (iDragonPage2 = (IDragonPage) CollectionsKt___CollectionsKt.lastOrNull((List) pageList)) != null) {
                return iDragonPage2;
            }
            return new EmptyPage(previousId, UserPublishActiveness.INVALID_VALUE);
        }
        int index = iDragonPage.getIndex() - 1;
        if (index < 0) {
            if (zIsSingleChapterMode || previousId == null || previousId.length() == 0) {
                return null;
            }
            IDragonPage iDragonPageLJIIIZ = LJIIIZ(UserPublishActiveness.INVALID_VALUE, previousId, ReaderCacheManager.Companion.getInstance(getClient()).getPageList(previousId));
            if (iDragonPageLJIIIZ == null) {
                return new EmptyPage(previousId, UserPublishActiveness.INVALID_VALUE);
            }
            return iDragonPageLJIIIZ;
        }
        IDragonPage iDragonPageLJIIJ = LJIIJ(index, iDragonPage.getChapterId());
        if (iDragonPageLJIIJ == null) {
            return new EmptyPage(iDragonPage.getChapterId(), index);
        }
        return iDragonPageLJIIJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.dragon.reader.lib.parserlevel.model.page.IDragonPage getNextFrameData(com.dragon.reader.lib.parserlevel.model.page.IDragonPage r17, com.dragon.reader.lib.parserlevel.ReaderCacheManager r18) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dragon.reader.lib.support.DefaultFrameController.getNextFrameData(com.dragon.reader.lib.parserlevel.model.page.IDragonPage, com.dragon.reader.lib.parserlevel.ReaderCacheManager):com.dragon.reader.lib.parserlevel.model.page.IDragonPage");
    }

    public static IDragonPage LJIIIZ(int i, String str, List list) {
        if (str == null || list == null || list.isEmpty()) {
            return null;
        }
        if (i < 0 || i >= list.size()) {
            i = list.size() - 1;
        }
        return (IDragonPage) list.get(i);
    }

    public static void LJIILLIIL(DefaultFrameController defaultFrameController, String str, IRedirectProcessor iRedirectProcessor) {
        ChapterChange chapterChange = new ChapterChange(null, false, 3, null);
        defaultFrameController.getLogHelper().info("重新触发章节加载");
        defaultFrameController.setCurrentData(new EmptyPage(str, null, 0, 0, iRedirectProcessor, 14, null), chapterChange);
    }

    public final synchronized void LJIJ(int i, int i2, int i3) {
        PageViewLayout[] pageViewLayoutArr = this.g;
        if (pageViewLayoutArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageLayouts");
        }
        PageViewLayout pageViewLayout = pageViewLayoutArr[i];
        PageViewLayout[] pageViewLayoutArr2 = this.g;
        if (pageViewLayoutArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageLayouts");
        }
        PageViewLayout pageViewLayout2 = pageViewLayoutArr2[i2];
        PageViewLayout[] pageViewLayoutArr3 = this.g;
        if (pageViewLayoutArr3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageLayouts");
        }
        PageViewLayout pageViewLayout3 = pageViewLayoutArr3[i3];
        PageViewLayout[] pageViewLayoutArr4 = this.g;
        if (pageViewLayoutArr4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageLayouts");
        }
        pageViewLayoutArr4[0] = pageViewLayout;
        PageViewLayout[] pageViewLayoutArr5 = this.g;
        if (pageViewLayoutArr5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageLayouts");
        }
        pageViewLayoutArr5[1] = pageViewLayout2;
        PageViewLayout[] pageViewLayoutArr6 = this.g;
        if (pageViewLayoutArr6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageLayouts");
        }
        pageViewLayoutArr6[2] = pageViewLayout3;
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final void redirectToPage(String str, boolean z, IRedirectProcessor iRedirectProcessor) {
        LogHelper logHelper = getLogHelper();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("定位内容到: chapterId = ");
        sb.append(str);
        logHelper.info(StringBuilderCache.release(sb));
        if (z) {
            getClient().getRawDataObservable().dispatch(new TurnPageByUserArgs(TurnPageByUserArgs.TYPE.REDIRECT));
        }
        List<IDragonPage> listLJIIJJI = LJIIJJI(str);
        if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
            IDragonPage redirectTargetPage = iRedirectProcessor.getRedirectTargetPage(listLJIIJJI);
            if (redirectTargetPage == null) {
                getLogHelper().info("重定向有缓存，定位失败，跳转章首");
                setCurrentData(listLJIIJJI.get(0), new PageChange(false, false, 3, null));
                return;
            } else {
                ReaderLog.i("重定向有缓存，定位到第%d页.", Integer.valueOf(redirectTargetPage.getIndex()));
                setCurrentData(redirectTargetPage, new PageChange(false, false, 3, null));
                return;
            }
        }
        LJIILLIIL(this, str, iRedirectProcessor);
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final void redirectToPage(String str, boolean z, final Function1<? super List<? extends IDragonPage>, ? extends IDragonPage> function1) {
        int index;
        LogHelper logHelper = getLogHelper();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("定位内容到: chapterId = ");
        sb.append(str);
        logHelper.info(StringBuilderCache.release(sb));
        if (z) {
            getClient().getRawDataObservable().dispatch(new TurnPageByUserArgs(TurnPageByUserArgs.TYPE.REDIRECT));
        }
        List<IDragonPage> listLJIIJJI = LJIIJJI(str);
        if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
            IDragonPage iDragonPageInvoke = function1.invoke(listLJIIJJI);
            LogHelper logHelper2 = getLogHelper();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("重定向有缓存，定位到第");
            if (iDragonPageInvoke != null) {
                index = iDragonPageInvoke.getIndex();
            } else {
                index = 0;
            }
            sb2.append(index);
            sb2.append("页.");
            logHelper2.info(StringBuilderCache.release(sb2));
            setCurrentData(iDragonPageInvoke, new PageChange(false, false, 3, null));
            return;
        }
        LJIILLIIL(this, str, new IRedirectProcessor() { // from class: X.1Bgh
            @Override // com.dragon.reader.lib.support.navigation.IRedirectProcessor
            public final boolean isRedirectTargetPage(IDragonPage iDragonPage) {
                return false;
            }

            @Override // com.dragon.reader.lib.support.navigation.IRedirectProcessor
            public final IDragonPage getRedirectTargetPage(List<? extends IDragonPage> list) {
                return (IDragonPage) function1.invoke(list);
            }
        });
    }

    public final Observable<DataResult<IDragonPage>> LJFF(final long j, final IDragonPage iDragonPage, final IRedirectProcessor iRedirectProcessor) {
        String chapterId;
        List<IDragonPage> pageList;
        IDragonPage iDragonPageLJIIIZ;
        Observable observableDoOnSubscribe;
        IDragonPage redirectTargetPage;
        LogHelper logHelper = getLogHelper();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createLoadingTask cid=");
        if (iDragonPage != null) {
            chapterId = iDragonPage.getChapterId();
        } else {
            chapterId = null;
        }
        sb.append(chapterId);
        sb.append(",redirect=");
        sb.append(iRedirectProcessor);
        logHelper.info(StringBuilderCache.release(sb));
        if (iDragonPage == null) {
            Observable<DataResult<IDragonPage>> observableJust = Observable.just(new DataResult(new EmptyPage(null, null, 0, 0, null, 31, null), null));
            Intrinsics.checkExpressionValueIsNotNull(observableJust, "Observable.just(DataResu…() as IDragonPage, null))");
            return observableJust;
        }
        if (iDragonPage instanceof InterceptPageData) {
            Observable<DataResult<IDragonPage>> observableJust2 = Observable.just(new DataResult(iDragonPage, null));
            Intrinsics.checkExpressionValueIsNotNull(observableJust2, "Observable.just(DataResu…ta as IDragonPage, null))");
            return observableJust2;
        }
        if (iDragonPage.getChapterId().length() == 0) {
            observableDoOnSubscribe = Observable.just(new EmptyPage(null, null, 0, 0, null, 31, null));
            Intrinsics.checkExpressionValueIsNotNull(observableDoOnSubscribe, "Observable.just(EmptyPage())");
        } else {
            if (!(iRedirectProcessor instanceof C2215531Bgi)) {
                pageList = LJIIJJI(iDragonPage.getChapterId());
                iDragonPageLJIIIZ = LJIIJ(iDragonPage.getIndex(), iDragonPage.getChapterId());
            } else {
                pageList = ReaderCacheManager.Companion.getInstance(getClient()).getPageList(iDragonPage.getChapterId());
                iDragonPageLJIIIZ = LJIIIZ(iDragonPage.getIndex(), iDragonPage.getChapterId(), pageList);
            }
            if (iDragonPageLJIIIZ != null) {
                if (pageList != null && (redirectTargetPage = iRedirectProcessor.getRedirectTargetPage(pageList)) != null) {
                    iDragonPageLJIIIZ = redirectTargetPage;
                }
                observableDoOnSubscribe = Observable.just(iDragonPageLJIIIZ);
            } else {
                observableDoOnSubscribe = Observable.create(new ObservableOnSubscribe<T>() { // from class: X.1Bhd
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<IDragonPage> observableEmitter) {
                        this.LIZ.getClient().c.onLoadChapterDataStart(iDragonPage.getChapterId());
                        InterfaceC2216111Bhe interfaceC2216111BheLIZ = InterfaceC2216111Bhe.LIZ.LIZ(this.LIZ.getClient());
                        if (interfaceC2216111BheLIZ != null) {
                            interfaceC2216111BheLIZ.LIZLLL(j, iDragonPage, observableEmitter, LayoutType.FIRST_LAYOUT, iRedirectProcessor, false);
                        } else {
                            observableEmitter.onComplete();
                        }
                    }
                }).map(new AFunctionS478S0100000_47(this, 9)).doOnError(new AConsumerS134S0100000_47(this, 19)).doOnComplete(new AActionS421S0200000_47(this, iDragonPage, 1)).doOnSubscribe(new AConsumerS291S0200000_47(iDragonPage, this, 2));
            }
            Intrinsics.checkExpressionValueIsNotNull(observableDoOnSubscribe, "if (cacheOriginPage != n…          }\n            }");
        }
        Observable<DataResult<IDragonPage>> observableOnErrorReturn = observableDoOnSubscribe.map(new Function<T, R>() { // from class: X.1Bgw
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return new DataResult(obj, null);
            }
        }).onErrorReturn(new AFunctionS471S0200000_47(this, iRedirectProcessor, 0));
        Intrinsics.checkExpressionValueIsNotNull(observableOnErrorReturn, "loadChapterData(startTim…ror(it)\n                }");
        return observableOnErrorReturn;
    }

    public final void LJIIIIZZ(IDragonPage[] iDragonPageArr, IFrameChange iFrameChange, boolean z) {
        IDragonPage[] iDragonPageArr2 = {LJIILIIL()[0], LJIILIIL()[1], LJIILIIL()[2]};
        int length = iDragonPageArr.length;
        for (int i = 0; i < length; i++) {
            LJIILIIL()[i] = iDragonPageArr[i];
        }
        IDragonPage[] iDragonPageArrLJIILIIL = LJIILIIL();
        if (iDragonPageArrLJIILIIL.length == 3) {
            IntRange intRange = new IntRange(0, 2);
            Integer[] numArr = {1, 0, 2};
            int i2 = 0;
            do {
                int iIntValue = numArr[i2].intValue();
                int first = intRange.getFirst();
                int last = intRange.getLast();
                if (first <= last) {
                    while (true) {
                        IDragonPage iDragonPage = iDragonPageArrLJIILIIL[iIntValue];
                        if (iDragonPage == iDragonPageArr2[first] && !(iDragonPage instanceof InterceptPageData)) {
                            int i3 = first - 1;
                            if (intRange.contains(i3) && intRange.contains(iIntValue - 1)) {
                                boolean z2 = iDragonPageArr2[i3] instanceof InterceptPageData;
                            }
                            int i4 = first + 1;
                            if (intRange.contains(i4) && intRange.contains(iIntValue + 1)) {
                                boolean z3 = iDragonPageArr2[i4] instanceof InterceptPageData;
                            }
                        }
                        if (first == last) {
                            break;
                        } else {
                            first++;
                        }
                    }
                }
                i2++;
            } while (i2 < 3);
        }
        if (z) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                getClient().a.onInterceptPage(new InterceptArgs(getClient(), LJIILIIL(), iFrameChange));
                LogHelper logHelper = getLogHelper();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("处理拦截页面耗时: ");
                sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                sb.append("ms.");
                logHelper.info(StringBuilderCache.release(sb));
                getClient().getReaderMonitor().monitorSDKDuration("reader_sdk_page_intercept", true, jElapsedRealtime);
            } catch (Exception e) {
                getClient().getReaderMonitor().monitorSDKDuration("reader_sdk_page_intercept", false, jElapsedRealtime);
                LogHelper logHelper2 = getLogHelper();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("拦截页面数据出错: ");
                sb2.append(Log.getStackTraceString(e));
                logHelper2.error(StringBuilderCache.release(sb2));
            }
        }
        int length2 = LJIILIIL().length;
        for (int i5 = 0; i5 < length2; i5++) {
            PageViewLayout[] pageViewLayoutArr = this.g;
            if (pageViewLayoutArr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageLayouts");
            }
            IDragonPage pageData = pageViewLayoutArr[i5].getPageData();
            IDragonPage iDragonPage2 = LJIILIIL()[i5];
            if (pageData == null || !pageData.isSamePage(iDragonPage2)) {
                PageViewLayout[] pageViewLayoutArr2 = this.g;
                if (pageViewLayoutArr2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageLayouts");
                }
                PageViewLayout pageViewLayout = pageViewLayoutArr2[i5];
                IReaderConfig readerConfig = getClient().getReaderConfig();
                Intrinsics.checkExpressionValueIsNotNull(readerConfig, "client.readerConfig");
                pageViewLayout.dispatchPageVisibility(readerConfig.getPageTurnMode(), false);
            }
        }
        int i6 = 0;
        do {
            if (iDragonPageArr2[i6] != null) {
                int length3 = LJIILIIL().length;
                int i7 = 0;
                while (true) {
                    if (i7 < length3) {
                        if (iDragonPageArr2[i6] == LJIILIIL()[i7]) {
                            break;
                        } else {
                            i7++;
                        }
                    } else {
                        IRawDataObservable rawDataObservable = getClient().getRawDataObservable();
                        final IDragonPage iDragonPage3 = iDragonPageArr2[i6];
                        rawDataObservable.dispatch(new Object(iDragonPage3) { // from class: X.1Bhn
                            public final IDragonPage LIZ;

                            {
                                this.LIZ = iDragonPage3;
                            }
                        });
                        break;
                    }
                }
            }
            i6++;
        } while (i6 < 3);
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final void redirectToPage(final String str, final int i, boolean z) {
        LogHelper logHelper = getLogHelper();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("定位内容到： chapterId = ");
        sb.append(str);
        sb.append(", keywordStartIndex = ");
        sb.append(i);
        logHelper.info(StringBuilderCache.release(sb));
        if (z) {
            getClient().getRawDataObservable().dispatch(new TurnPageByUserArgs(TurnPageByUserArgs.TYPE.REDIRECT));
        }
        IRedirectProcessor iRedirectProcessor = new IRedirectProcessor() { // from class: X.1Bgp
            @Override // com.dragon.reader.lib.support.navigation.IRedirectProcessor
            public final IDragonPage getRedirectTargetPage(List<? extends IDragonPage> list) {
                Object next;
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (isRedirectTargetPage((IDragonPage) next)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                return (IDragonPage) next;
            }

            @Override // com.dragon.reader.lib.support.navigation.IRedirectProcessor
            public final boolean isRedirectTargetPage(IDragonPage iDragonPage) {
                if (!Intrinsics.areEqual(iDragonPage.getChapterId(), str)) {
                    return false;
                }
                Iterator<IDragonLine> it = iDragonPage.getLineList().iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    IDragonLine next = it.next();
                    if (next instanceof AbsMarkingLine) {
                        AbsMarkingLine absMarkingLine = (AbsMarkingLine) next;
                        int startOffsetInChapter = absMarkingLine.getStartOffsetInChapter();
                        int endOffsetInChapter = absMarkingLine.getEndOffsetInChapter();
                        int i3 = i;
                        if (startOffsetInChapter <= i3 && endOffsetInChapter >= i3) {
                            if (i2 == -1) {
                                return false;
                            }
                            return true;
                        }
                    }
                    i2++;
                }
                return false;
            }
        };
        List<IDragonPage> listLJIIJJI = LJIIJJI(str);
        if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
            IDragonPage iDragonPage = listLJIIJJI.get(0);
            IDragonPage redirectTargetPage = iRedirectProcessor.getRedirectTargetPage(listLJIIJJI);
            if (redirectTargetPage != null) {
                LogHelper logHelper2 = getLogHelper();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("有缓存，定位到第");
                sb2.append(redirectTargetPage.getIndex());
                sb2.append((char) 39029);
                logHelper2.info(StringBuilderCache.release(sb2));
                setCurrentData(redirectTargetPage, new ChapterChange(null, false, 3, null));
            }
            setCurrentData(iDragonPage, new ChapterChange(null, false, 3, null));
            return;
        }
        LJIILLIIL(this, str, iRedirectProcessor);
    }

    @Override // com.dragon.reader.lib.pager.AbsFrameController
    public final void redirectToPage(String str, C2215641Bgt c2215641Bgt, boolean z, boolean z2, IFrameChange iFrameChange, final Function1<? super Boolean, Unit> function1) {
        LogHelper logHelper = getLogHelper();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("定位内容到: chapterId = ");
        sb.append(str);
        sb.append(", target = ");
        sb.append(c2215641Bgt);
        sb.append('.');
        logHelper.info(StringBuilderCache.release(sb));
        if (z2) {
            getClient().getRawDataObservable().dispatch(new TurnPageByUserArgs(TurnPageByUserArgs.TYPE.REDIRECT));
        }
        final ALambdaS171S1100000_47 aLambdaS171S1100000_47 = new ALambdaS171S1100000_47(str, new C2215651Bgu(c2215641Bgt), 0);
        List<IDragonPage> listLJIIJJI = LJIIJJI(str);
        boolean z3 = false;
        if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
            IDragonPage iDragonPageLIZ = new C2215651Bgu(c2215641Bgt).LIZ(listLJIIJJI, true);
            if (iDragonPageLIZ != null) {
                LogHelper logHelper2 = getLogHelper();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("有缓存，定位到第");
                sb2.append(iDragonPageLIZ.getIndex());
                sb2.append("页.");
                logHelper2.info(StringBuilderCache.release(sb2));
                setCurrentData(iDragonPageLIZ, iFrameChange);
            } else {
                LogHelper logHelper3 = getLogHelper();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("有缓存，定位失败，跳转章首，targetText：");
                sb3.append(c2215641Bgt);
                logHelper3.info(StringBuilderCache.release(sb3));
                IDragonPage iDragonPage = (IDragonPage) CollectionsKt___CollectionsKt.getOrNull(listLJIIJJI, 0);
                if (iDragonPage != null) {
                    setCurrentData(iDragonPage, iFrameChange);
                }
            }
            if (function1 != null) {
                if (iDragonPageLIZ != null) {
                    z3 = true;
                }
                function1.invoke(Boolean.valueOf(z3));
                return;
            }
            return;
        }
        IRedirectProcessor iRedirectProcessor = new IRedirectProcessor() { // from class: X.1Bgn
            @Override // com.dragon.reader.lib.support.navigation.IRedirectProcessor
            public final boolean isRedirectTargetPage(IDragonPage iDragonPage2) {
                return ((Boolean) aLambdaS171S1100000_47.invoke(iDragonPage2)).booleanValue();
            }

            @Override // com.dragon.reader.lib.support.navigation.IRedirectProcessor
            public final IDragonPage getRedirectTargetPage(List<? extends IDragonPage> list) {
                Object next;
                Function1 function12 = aLambdaS171S1100000_47;
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((Boolean) function12.invoke(next)).booleanValue()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                IDragonPage iDragonPage2 = (IDragonPage) next;
                if (iDragonPage2 == null) {
                    this.LIZIZ.getLogHelper().info("无缓存，定位失败，默认第0页.");
                    Function1 function13 = function1;
                    if (function13 != null) {
                        function13.invoke(Boolean.FALSE);
                    }
                    return (IDragonPage) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                }
                LogHelper logHelper4 = this.LIZIZ.getLogHelper();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("无缓存，定位到第");
                sb4.append(iDragonPage2.getIndex());
                sb4.append("页.");
                logHelper4.info(StringBuilderCache.release(sb4));
                Function1 function14 = function1;
                if (function14 == null) {
                    return iDragonPage2;
                }
                function14.invoke(Boolean.TRUE);
                return iDragonPage2;
            }
        };
        getLogHelper().info("重新触发章节加载");
        setCurrentData(new EmptyPage(str, null, 0, 0, iRedirectProcessor, 14, null), iFrameChange);
    }
}
