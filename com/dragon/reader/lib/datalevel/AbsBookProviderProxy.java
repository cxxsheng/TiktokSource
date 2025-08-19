package com.dragon.reader.lib.datalevel;

import Y.AActionS605S0100000_47;
import Y.ACallableS433S0100000_47;
import Y.AConsumerS134S0100000_47;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.AbsBookProviderProxy;
import com.dragon.reader.lib.datalevel.model.Book;
import com.dragon.reader.lib.datalevel.model.BookResult;
import com.dragon.reader.lib.datalevel.model.CatalogResult;
import com.dragon.reader.lib.datalevel.model.ErrorResult;
import com.dragon.reader.lib.datalevel.model.OriginalContentResult;
import com.dragon.reader.lib.datalevel.model.Result;
import com.dragon.reader.lib.interfaces.IBookProvider;
import com.dragon.reader.lib.interfaces.IClient;
import com.dragon.reader.lib.model.ProgressData;
import com.dragon.reader.lib.support.framechange.IFrameChange;
import com.dragon.reader.lib.util.ReaderLog;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AbsBookProviderProxy implements IClient, IBookProvider {
    public ReaderClient a;
    public Pair<Integer, ? extends IBookProvider> b;
    public Book book;
    public final String bookId;
    public Disposable c;
    public String d = "";

    public abstract IBookProvider initBookProvider(ReaderClient readerClient);

    public final Book getBook() {
        return this.book;
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final String getHookContent() {
        return this.d;
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void onBookDestroy() {
        getBookProvider().onBookDestroy();
    }

    public final void parseBookSync() {
        parseBookSync(null);
    }

    public final ReaderClient getReaderClient() {
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
        }
        return readerClient;
    }

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public void onDestroy() {
        Disposable disposable = this.c;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        onBookDestroy();
    }

    public final void parseBookAsync() {
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
        }
        if (readerClient.l) {
            return;
        }
        Single singleFromCallable = Single.fromCallable(new ACallableS433S0100000_47(this, 1));
        Intrinsics.checkExpressionValueIsNotNull(singleFromCallable, "Single.fromCallable {\n  …areBook(bookId)\n        }");
        Single singleFromCallable2 = Single.fromCallable(new ACallableS433S0100000_47(this, 2));
        Intrinsics.checkExpressionValueIsNotNull(singleFromCallable2, "Single.fromCallable {\n  …rogress(bookId)\n        }");
        this.c = Single.merge(singleFromCallable, singleFromCallable2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS134S0100000_47(this, 12)).subscribe(new AConsumerS134S0100000_47(this, 13), new AConsumerS134S0100000_47(this, 14));
    }

    public final IBookProvider getBookProvider() {
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
        }
        int readerType = readerClient.getReaderConfig().getReaderType(this.bookId);
        Pair<Integer, ? extends IBookProvider> pair = this.b;
        if (pair == null || pair.getFirst().intValue() != readerType) {
            if (this.b != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("book provide因readerType变化发生变更, old readerType:");
                Pair<Integer, ? extends IBookProvider> pair2 = this.b;
                if (pair2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bookProviderPair");
                }
                sb.append(pair2.getFirst().intValue());
                sb.append(", new readerType:");
                sb.append(readerType);
                ReaderLog.i(StringBuilderCache.release(sb), new Object[0]);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("book provider触发初始化，readerType=");
                sb2.append(readerType);
                ReaderLog.i(StringBuilderCache.release(sb2), new Object[0]);
            }
            Integer numValueOf = Integer.valueOf(readerType);
            ReaderClient readerClient2 = this.a;
            if (readerClient2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("readerClient");
            }
            Pair<Integer, ? extends IBookProvider> pair3 = new Pair<>(numValueOf, initBookProvider(readerClient2));
            this.b = pair3;
            if (!(pair3.getSecond() instanceof SimpleBookProvider)) {
                ReaderLog.LIZ(5, "AbsBookProvider", "BookProvider最好继承SimpleBookProvider实现，内部增加了日志和监控", new Object[0]);
            }
        }
        Pair<Integer, ? extends IBookProvider> pair4 = this.b;
        if (pair4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookProviderPair");
        }
        return pair4.getSecond();
    }

    @Override // com.dragon.reader.lib.interfaces.IClient
    public void onClientAttach(ReaderClient readerClient) {
        this.a = readerClient;
    }

    public final void setBook(Book book) {
        this.book = book;
    }

    public final void setHookContent(String str) {
        this.d = str;
    }

    public final void setReaderClient(ReaderClient readerClient) {
        this.a = readerClient;
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareBookStart(String str) {
        getBookProvider().callbackPrepareBookStart(str);
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareCatalogStart(String str) {
        getBookProvider().callbackPrepareCatalogStart(str);
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareOriginalContentStart(String str) {
        getBookProvider().callbackPrepareOriginalContentStart(str);
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareProgressStart(String str) {
        getBookProvider().callbackPrepareProgressStart(str);
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public Result prepareBook(String str) {
        return getBookProvider().prepareBook(str);
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public Result prepareCatalog(String str) {
        return getBookProvider().prepareCatalog(str);
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public ProgressData prepareProgress(String str) {
        return getBookProvider().prepareProgress(str);
    }

    public AbsBookProviderProxy(String str) {
        this.bookId = str;
        this.book = new Book(str);
    }

    public final void handlePrepareProgress(String str) {
        callbackPrepareProgressStart(str);
        this.book.setProgressData(prepareProgress(str));
        callbackPrepareProgressEnd(str, this.book.getProgressData());
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public Result getOriginalContent(String str) {
        Result result;
        Result originalContent = getBookProvider().getOriginalContent(str);
        if (this.d.length() > 0) {
            if (!(originalContent instanceof OriginalContentResult)) {
                result = null;
            } else {
                result = originalContent;
            }
            OriginalContentResult originalContentResult = (OriginalContentResult) result;
            if (originalContentResult != null) {
                return new OriginalContentResult(originalContentResult.LIZ, this.d, originalContentResult.LIZJ);
            }
            return originalContent;
        }
        return originalContent;
    }

    public final void handlePrepareBook(String str) throws Throwable {
        callbackPrepareBookStart(str);
        Result resultPrepareBook = prepareBook(str);
        if (resultPrepareBook.isSuccess() && (resultPrepareBook instanceof BookResult)) {
            BookResult bookResult = (BookResult) resultPrepareBook;
            this.book.setAuthorName(bookResult.LIZLLL);
            this.book.setBookCoverUrl(bookResult.LIZJ);
            this.book.setBookName(bookResult.LIZIZ);
            callbackPrepareBookEnd(this.book, resultPrepareBook);
            return;
        }
        if (resultPrepareBook instanceof ErrorResult) {
            callbackPrepareBookEnd(this.book, resultPrepareBook);
            throw ((ErrorResult) resultPrepareBook).getThrowable();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare book result error, result type must be BookResult or ErrorResult, now is ");
        sb.append(resultPrepareBook.getClass().getCanonicalName());
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(StringBuilderCache.release(sb));
        callbackPrepareBookEnd(this.book, new ErrorResult(illegalArgumentException));
        throw illegalArgumentException;
    }

    public final void parseBookSync(final Function0<Unit> function0) {
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
        }
        if (readerClient.l) {
            return;
        }
        this.c = Completable.fromCallable(new Callable<Object>() { // from class: X.1Bih
            @Override // java.util.concurrent.Callable
            public final Object call() throws Throwable {
                AbsBookProviderProxy absBookProviderProxy = this.a;
                absBookProviderProxy.handlePrepareBook(absBookProviderProxy.getBookId());
                AbsBookProviderProxy absBookProviderProxy2 = this.a;
                absBookProviderProxy2.handlePrepareCatalog(absBookProviderProxy2.getBookId());
                AbsBookProviderProxy absBookProviderProxy3 = this.a;
                absBookProviderProxy3.handlePrepareProgress(absBookProviderProxy3.getBookId());
                Function0 function02 = function0;
                if (function02 != null) {
                    return function02.invoke();
                }
                return null;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS134S0100000_47(this, 15)).subscribe(new AActionS605S0100000_47(this, 2), new AConsumerS134S0100000_47(this, 16));
    }

    public final void handlePrepareCatalog(String str) throws Throwable {
        callbackPrepareCatalogStart(str);
        Result resultPrepareCatalog = prepareCatalog(str);
        if (resultPrepareCatalog.isSuccess() && (resultPrepareCatalog instanceof CatalogResult)) {
            CatalogResult catalogResult = (CatalogResult) resultPrepareCatalog;
            this.book.setCatalogTreeList(CollectionsKt___CollectionsKt.toList(catalogResult.LIZIZ));
            this.book.setChapterLinkedHashMap(new LinkedHashMap<>(catalogResult.LIZJ));
            HashMap<String, Object> map = catalogResult.LIZLLL;
            if (map != null) {
                this.book.addExtras(map);
            }
            ReaderClient readerClient = this.a;
            if (readerClient == null) {
                Intrinsics.throwUninitializedPropertyAccessException("readerClient");
            }
            readerClient.getCatalogProvider().notifyBookChanged();
            callbackPrepareCatalogEnd(this.book, resultPrepareCatalog);
            return;
        }
        if (resultPrepareCatalog instanceof ErrorResult) {
            callbackPrepareCatalogEnd(this.book, resultPrepareCatalog);
            throw ((ErrorResult) resultPrepareCatalog).getThrowable();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare catalog result error, result type must be CatalogResult or ErrorResult, now is ");
        sb.append(resultPrepareCatalog.getClass().getCanonicalName());
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(StringBuilderCache.release(sb));
        callbackPrepareCatalogEnd(this.book, new ErrorResult(illegalArgumentException));
        throw illegalArgumentException;
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareBookEnd(Book book, Result result) {
        getBookProvider().callbackPrepareBookEnd(book, result);
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareCatalogEnd(Book book, Result result) {
        getBookProvider().callbackPrepareCatalogEnd(book, result);
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareProgressEnd(String str, ProgressData progressData) {
        getBookProvider().callbackPrepareProgressEnd(str, progressData);
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void setProgress(ProgressData progressData, IFrameChange iFrameChange) {
        getBookProvider().setProgress(progressData, iFrameChange);
    }

    public final Result getOriginalContentAsync(String str, boolean z) throws Throwable {
        callbackPrepareOriginalContentStart(str);
        Result originalContent = getOriginalContent(str);
        if (originalContent.isSuccess() && (originalContent instanceof OriginalContentResult)) {
            callbackPrepareOriginalContentEnd(this.book, str, originalContent, z);
            return originalContent;
        }
        if (originalContent instanceof ErrorResult) {
            callbackPrepareOriginalContentEnd(this.book, str, originalContent, z);
            throw ((ErrorResult) originalContent).getThrowable();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare chapter result error, result type must be ChapterResult or ErrorResult, now is ");
        sb.append(originalContent.getClass().getCanonicalName());
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(StringBuilderCache.release(sb));
        callbackPrepareOriginalContentEnd(this.book, str, new ErrorResult(illegalArgumentException), z);
        throw illegalArgumentException;
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareOriginalContentEnd(Book book, String str, Result result, boolean z) {
        getBookProvider().callbackPrepareOriginalContentEnd(book, str, result, z);
    }
}
