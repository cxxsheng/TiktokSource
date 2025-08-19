package com.dragon.reader.lib.pager;

import X.C2215621Bgr;
import X.C2215641Bgt;
import X.C2216131Bhg;
import X.C2216161Bhj;
import X.C2216191Bhm;
import X.InterfaceC2216111Bhe;
import X.InterfaceC2216211Bho;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.ChapterItem;
import com.dragon.reader.lib.interfaces.IClient;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.interfaces.IRectProvider;
import com.dragon.reader.lib.model.ChapterChangedArgs;
import com.dragon.reader.lib.model.ClearArgs;
import com.dragon.reader.lib.model.ProgressData;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.framechange.ChapterSeekBarProgress;
import com.dragon.reader.lib.support.framechange.IChapterChange;
import com.dragon.reader.lib.support.framechange.IFrameChange;
import com.dragon.reader.lib.support.framechange.PageChange;
import com.dragon.reader.lib.support.navigation.IRedirectProcessor;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.log.LogHelper;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Triple;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS499S0000000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AbsFrameController implements IClient {
    public static final /* synthetic */ int f = 0;
    public ReaderClient a;
    public FramePager b;
    public final AtomicReference<C2215621Bgr> c = new AtomicReference<>(null);
    public final Set<InterfaceC2216211Bho> d = Collections.synchronizedSet(new HashSet());
    public final LogHelper e = new LogHelper("ReaderLog-FrameController");

    public abstract void clearCache(ClearArgs clearArgs);

    public abstract void dispatchCurrentSelected(IFrameChange iFrameChange);

    public abstract void dispatchLoadingTask(IFrameChange iFrameChange);

    public abstract IDragonPage getCurrentPageData();

    public abstract View getCurrentView();

    public abstract IDragonPage getNextData(IDragonPage iDragonPage);

    public abstract IDragonPage getNextPageData();

    public abstract View getNextView();

    public abstract IDragonPage getPreviousData(IDragonPage iDragonPage);

    public abstract IDragonPage getPreviousPageData();

    public abstract View getPreviousView();

    public abstract IDragonPage getRealCurrentPageData();

    public abstract boolean hasNext();

    public abstract boolean hasPrevious();

    public abstract boolean isCurrentRunning();

    public abstract Triple<Object, Direction, Boolean> isOperationBlocked();

    public abstract Triple<Object, Direction, Boolean> isOperationBlocked(Direction direction);

    public boolean isRePagingNeedRedirect() {
        return true;
    }

    public void notifyThemeChanged() {
    }

    public void onFinalPageReached() {
    }

    public void onFirstPageReached() {
    }

    public abstract void redirectToPage(String str, int i, boolean z);

    public abstract void redirectToPage(String str, C2215641Bgt c2215641Bgt, boolean z, boolean z2, IFrameChange iFrameChange, Function1<? super Boolean, Unit> function1);

    public abstract void redirectToPage(String str, boolean z, IRedirectProcessor iRedirectProcessor);

    public abstract void redirectToPage(String str, boolean z, Function1<? super List<? extends IDragonPage>, ? extends IDragonPage> function1);

    public abstract void setCurrentData(IDragonPage iDragonPage, IFrameChange iFrameChange);

    public abstract void updateToNext(PageChange pageChange);

    public abstract void updateToPrevious(PageChange pageChange);

    public final LogHelper getLogHelper() {
        return this.e;
    }

    public final void clearRedirectModel() {
        this.c.set(null);
    }

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public void onDestroy() {
        this.d.clear();
    }

    public final ReaderClient getClient() {
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        return readerClient;
    }

    public final FramePager getFramePager() {
        FramePager framePager = this.b;
        if (framePager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("framePager");
        }
        return framePager;
    }

    public final boolean isClientAvailable() {
        ReaderClient readerClient = this.a;
        if (readerClient != null && !readerClient.l) {
            return true;
        }
        return false;
    }

    public final void updateToNext() {
        updateToNext(new PageChange(null));
    }

    public final void updateToPrevious() {
        updateToPrevious(new PageChange(null));
    }

    public final void invalidateAllPageView() {
        invalidatePageView(getPreviousView());
        invalidatePageView(getCurrentView());
        invalidatePageView(getNextView());
    }

    public final List<AbsMarkingLine> getScreenTextLine() {
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        IReaderConfig readerConfig = readerClient.getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "client.readerConfig");
        return getScreenTextLine(readerConfig.getPageTurnMode());
    }

    public void startLoadData() {
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        ProgressData progressData = readerClient.getBookProviderProxy().getBook().getProgressData();
        String currentId = progressData.getId();
        int pageIndex = progressData.getPageIndex();
        Intrinsics.checkExpressionValueIsNotNull(currentId, "currentId");
        dispatchChapterChanged(currentId, pageIndex, new IChapterChange() { // from class: X.1Bhp
        });
    }

    @Override // com.dragon.reader.lib.interfaces.IClient
    public void onClientAttach(ReaderClient readerClient) {
        this.a = readerClient;
    }

    public final void setClient(ReaderClient readerClient) {
        this.a = readerClient;
    }

    public final void setFramePager(FramePager framePager) {
        this.b = framePager;
    }

    public void addFrameResetListener(InterfaceC2216211Bho interfaceC2216211Bho) {
        if (interfaceC2216211Bho != null) {
            this.d.add(interfaceC2216211Bho);
        }
    }

    public void removeFrameResetListener(InterfaceC2216211Bho interfaceC2216211Bho) {
        if (interfaceC2216211Bho != null) {
            this.d.remove(interfaceC2216211Bho);
        }
    }

    public final void setRedirectModel(C2215621Bgr c2215621Bgr) {
        this.c.set(c2215621Bgr);
    }

    public final void invalidatePageView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xmu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.invalidate();
        }
    }

    public void dispatchFrameReset(C2216161Bhj c2216161Bhj) {
        if (this.d.isEmpty()) {
            return;
        }
        Iterator<InterfaceC2216211Bho> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZ(c2216161Bhj);
        }
    }

    public final List<AbsMarkingLine> getScreenTextLine(int i) {
        List screenList = getScreenList(i, AFLambdaS499S0000000_47.get$arr$(1), AFLambdaS499S0000000_47.get$arr$(0));
        if (screenList != null) {
            return screenList;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine>");
    }

    public final void compareAndSetRedirectModel(C2215621Bgr c2215621Bgr, C2215621Bgr c2215621Bgr2) {
        AtomicReference<C2215621Bgr> atomicReference = this.c;
        while (!atomicReference.compareAndSet(c2215621Bgr, c2215621Bgr2) && atomicReference.get() == c2215621Bgr) {
        }
    }

    public C2215621Bgr getRedirectModel(IDragonPage iDragonPage, IFrameChange iFrameChange) {
        return this.c.get();
    }

    public final List<IDragonLine> getScreenList(Function3<? super IDragonLine, ? super Float, ? super Float, Boolean> function3, Function3<? super View, ? super IDragonPage, ? super List<? extends IDragonLine>, Unit> function32) {
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        IReaderConfig readerConfig = readerClient.getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "client.readerConfig");
        return getScreenList(readerConfig.getPageTurnMode(), function3, function32);
    }

    public ChapterItem findTargetChapterOnChapterChanged(String str, IChapterChange iChapterChange) {
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        ChapterItem data = readerClient.getCatalogProvider().getData(str);
        if (data == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findTargetChapterOnChapterChanged:");
            sb.append(str);
            sb.append(',');
            sb.append(iChapterChange);
            ReaderLog.e(StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
        return findTargetChapterOnChapterChanged(data, iChapterChange);
    }

    public ChapterItem findTargetChapterOnChapterChanged(ChapterItem chapterItem, IChapterChange iChapterChange) {
        ChapterItem linkNextIndexData = chapterItem.getLinkNextIndexData();
        if (linkNextIndexData != null) {
            ReaderClient readerClient = this.a;
            if (readerClient == null) {
                Intrinsics.throwUninitializedPropertyAccessException("client");
            }
            Intrinsics.checkExpressionValueIsNotNull(readerClient.getBookProviderProxy().getBook().getProgressData().getId(), "client.bookProviderProxy.book.progressData.id");
            if (!(iChapterChange instanceof ChapterSeekBarProgress) || (!Intrinsics.areEqual(r1, linkNextIndexData.getChapterId()))) {
                return linkNextIndexData;
            }
            ReaderClient readerClient2 = this.a;
            if (readerClient2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("client");
            }
            int index = readerClient2.getCatalogProvider().getIndex(chapterItem.getChapterId());
            if (index <= 0) {
                return null;
            }
            ReaderClient readerClient3 = this.a;
            if (readerClient3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("client");
            }
            return readerClient3.getCatalogProvider().getData(index - 1);
        }
        return chapterItem;
    }

    public void rePaging(ClearArgs clearArgs, IFrameChange iFrameChange) {
        List<AbsMarkingLine> screenTextLine;
        if (!isClientAvailable()) {
            return;
        }
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        readerClient.getRawDataObservable().dispatch(new Object() { // from class: X.1Bht
        });
        C2216131Bhg c2216131Bhg = InterfaceC2216111Bhe.LIZ;
        ReaderClient readerClient2 = this.a;
        if (readerClient2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        InterfaceC2216111Bhe interfaceC2216111BheLIZ = c2216131Bhg.LIZ(readerClient2);
        if (interfaceC2216111BheLIZ != null) {
            interfaceC2216111BheLIZ.LIZJ();
        }
        clearCache(clearArgs);
        if (isRePagingNeedRedirect()) {
            if (iFrameChange instanceof C2216191Bhm) {
                screenTextLine = getScreenTextLine(((C2216191Bhm) iFrameChange).LIZJ);
            } else {
                screenTextLine = getScreenTextLine();
            }
            AbsMarkingLine absMarkingLine = (AbsMarkingLine) CollectionsKt___CollectionsKt.firstOrNull((List) screenTextLine);
            if (absMarkingLine != null) {
                setRedirectModel(new C2215621Bgr(absMarkingLine.getParentPage().getChapterId(), absMarkingLine.getParentParagraph().getId(), absMarkingLine.getStartOffsetInParagraph()));
            }
            dispatchLoadingTask(iFrameChange);
            return;
        }
        dispatchLoadingTask(iFrameChange);
    }

    public final void dispatchChapterChanged(ChapterItem chapterItem, int i, IChapterChange iChapterChange) {
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        String bookId = readerClient.getBookProviderProxy().getBookId();
        ChapterItem chapterItemFindTargetChapterOnChapterChanged = findTargetChapterOnChapterChanged(chapterItem, iChapterChange);
        if (chapterItemFindTargetChapterOnChapterChanged != null) {
            ReaderClient readerClient2 = this.a;
            if (readerClient2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("client");
            }
            ChapterChangedArgs chapterChangedArgs = new ChapterChangedArgs(readerClient2, bookId, chapterItemFindTargetChapterOnChapterChanged, i);
            chapterChangedArgs.setSource(iChapterChange);
            ReaderClient readerClient3 = this.a;
            if (readerClient3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("client");
            }
            readerClient3.getRawDataObservable().dispatch(chapterChangedArgs);
        }
    }

    public final void dispatchChapterChanged(String str, int i, IChapterChange iChapterChange) {
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        String bookId = readerClient.getBookProviderProxy().getBookId();
        ChapterItem chapterItemFindTargetChapterOnChapterChanged = findTargetChapterOnChapterChanged(str, iChapterChange);
        if (chapterItemFindTargetChapterOnChapterChanged == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatchChapterChanged:");
            sb.append(str);
            sb.append(',');
            sb.append(i);
            sb.append(',');
            sb.append(iChapterChange);
            sb.append(" chapterItem not found");
            ReaderLog.e(StringBuilderCache.release(sb), new Object[0]);
            return;
        }
        ReaderClient readerClient2 = this.a;
        if (readerClient2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        ChapterChangedArgs chapterChangedArgs = new ChapterChangedArgs(readerClient2, bookId, chapterItemFindTargetChapterOnChapterChanged, i);
        chapterChangedArgs.setSource(iChapterChange);
        ReaderClient readerClient3 = this.a;
        if (readerClient3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        readerClient3.getRawDataObservable().dispatch(chapterChangedArgs);
    }

    public final List<IDragonLine> getScreenList(int i, Function3<? super IDragonLine, ? super Float, ? super Float, Boolean> function3, Function3<? super View, ? super IDragonPage, ? super List<? extends IDragonLine>, Unit> function32) {
        if (i != 4 && i != 5) {
            IDragonPage currentPageData = getCurrentPageData();
            if (currentPageData == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            Iterator<IDragonLine> it = currentPageData.getLineList().iterator();
            while (it.hasNext()) {
                IDragonLine absLine = it.next();
                Intrinsics.checkExpressionValueIsNotNull(absLine, "absLine");
                if (function3.invoke(absLine, Float.valueOf(absLine.getRectF().top), Float.valueOf(absLine.getRectF().bottom)).booleanValue()) {
                    arrayList.add(absLine);
                }
            }
            function32.invoke(getCurrentView(), currentPageData, arrayList);
            return arrayList;
        }
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        IReaderConfig readerConfig = readerClient.getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "client.readerConfig");
        int concaveHeight = readerConfig.getConcaveHeight();
        ReaderClient readerClient2 = this.a;
        if (readerClient2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        IReaderConfig readerConfig2 = readerClient2.getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig2, "client.readerConfig");
        float marginTop = concaveHeight + readerConfig2.getMarginTop();
        ReaderClient readerClient3 = this.a;
        if (readerClient3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        IRectProvider rectProvider = readerClient3.getRectProvider();
        Intrinsics.checkExpressionValueIsNotNull(rectProvider, "client.rectProvider");
        int i2 = rectProvider.getRect().bottom;
        ArrayList arrayList2 = new ArrayList();
        IDragonPage previousPageData = getPreviousPageData();
        View previousView = getPreviousView();
        float top = previousView.getTop();
        if (previousPageData != null) {
            Iterator<IDragonLine> it2 = previousPageData.getLineList().iterator();
            while (it2.hasNext()) {
                IDragonLine next = it2.next();
                float f2 = next.getRenderRectF().top + top;
                float f3 = next.getRenderRectF().bottom + top;
                if ((f3 > marginTop && f3 <= i2) || (f2 < i2 && f2 >= marginTop)) {
                    if (function3.invoke(next, Float.valueOf(f2), Float.valueOf(f3)).booleanValue()) {
                        arrayList2.add(next);
                    }
                }
            }
            function32.invoke(previousView, previousPageData, arrayList2);
        }
        View currentView = getCurrentView();
        float top2 = currentView.getTop();
        IDragonPage currentPageData2 = getCurrentPageData();
        if (currentPageData2 != null) {
            Iterator<IDragonLine> it3 = currentPageData2.getLineList().iterator();
            while (it3.hasNext()) {
                IDragonLine next2 = it3.next();
                float f4 = next2.getRenderRectF().top + top2;
                float f5 = next2.getRenderRectF().bottom + top2;
                if ((f5 > marginTop && f5 <= i2) || (f4 < i2 && f4 >= marginTop)) {
                    if (function3.invoke(next2, Float.valueOf(f4), Float.valueOf(f5)).booleanValue()) {
                        arrayList2.add(next2);
                    }
                }
            }
            function32.invoke(currentView, currentPageData2, arrayList2);
        }
        IDragonPage nextPageData = getNextPageData();
        View nextView = getNextView();
        float top3 = nextView.getTop();
        if (nextPageData == null) {
            return arrayList2;
        }
        Iterator<IDragonLine> it4 = nextPageData.getLineList().iterator();
        while (it4.hasNext()) {
            IDragonLine next3 = it4.next();
            float f6 = next3.getRenderRectF().top + top3;
            float f7 = next3.getRenderRectF().bottom + top3;
            if ((f7 > marginTop && f7 <= i2) || (f6 < i2 && f6 >= marginTop)) {
                if (function3.invoke(next3, Float.valueOf(f6), Float.valueOf(f7)).booleanValue()) {
                    arrayList2.add(next3);
                }
            }
        }
        function32.invoke(nextView, nextPageData, arrayList2);
        return arrayList2;
    }
}
