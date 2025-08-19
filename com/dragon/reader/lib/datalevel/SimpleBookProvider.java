package com.dragon.reader.lib.datalevel;

import X.C1234500i7Z;
import X.C2216481BiF;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.Book;
import com.dragon.reader.lib.datalevel.model.ErrorResult;
import com.dragon.reader.lib.datalevel.model.OriginalContentResult;
import com.dragon.reader.lib.datalevel.model.Result;
import com.dragon.reader.lib.interfaces.IBookProvider;
import com.dragon.reader.lib.model.ProgressData;
import com.dragon.reader.lib.monitor.IReaderMonitor;
import com.dragon.reader.lib.parserlevel.model.page.InterceptPageData;
import com.dragon.reader.lib.support.framechange.IFrameChange;
import com.dragon.reader.lib.util.ReaderLog;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes43.dex */
public abstract class SimpleBookProvider implements IBookProvider {
    public static final ThreadLocal<C1234500i7Z> a = new ThreadLocal<>();
    public static final ThreadLocal<C1234500i7Z> b = new ThreadLocal<>();
    public final ReaderClient readerClient;

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareProgressStart(String str) {
    }

    public final ReaderClient getReaderClient() {
        return this.readerClient;
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void onBookDestroy() {
        a.remove();
        b.remove();
    }

    public SimpleBookProvider(ReaderClient readerClient) {
        this.readerClient = readerClient;
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareCatalogStart(String str) {
        C1234500i7Z c1234500i7Z = a.get();
        if (c1234500i7Z != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareCatalog");
            sb.append(str);
            c1234500i7Z.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public ProgressData prepareProgress(String str) {
        ProgressData progressData = ProgressData.empty();
        Intrinsics.checkExpressionValueIsNotNull(progressData, "progressData");
        progressData.setId(this.readerClient.getCatalogProvider().getId(0));
        progressData.setPageIndex(0);
        return progressData;
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareBookStart(String str) {
        ThreadLocal<C1234500i7Z> threadLocal = a;
        threadLocal.set(new C1234500i7Z());
        C1234500i7Z c1234500i7Z = threadLocal.get();
        if (c1234500i7Z != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareBook");
            sb.append(str);
            c1234500i7Z.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareOriginalContentStart(String str) {
        ThreadLocal<C1234500i7Z> threadLocal = b;
        threadLocal.set(new C1234500i7Z());
        C1234500i7Z c1234500i7Z = threadLocal.get();
        if (c1234500i7Z != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareOriginalContent");
            sb.append(str);
            c1234500i7Z.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    public final Long getPrepareBookDuration(String str) {
        C1234500i7Z c1234500i7Z = a.get();
        if (c1234500i7Z != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareBook");
            sb.append(str);
            return Long.valueOf(SystemClock.elapsedRealtime() - c1234500i7Z.LIZ(StringBuilderCache.release(sb)));
        }
        return null;
    }

    public final Long getPrepareCatalogDuration(String str) {
        C1234500i7Z c1234500i7Z = a.get();
        if (c1234500i7Z != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareCatalog");
            sb.append(str);
            return Long.valueOf(SystemClock.elapsedRealtime() - c1234500i7Z.LIZ(StringBuilderCache.release(sb)));
        }
        return null;
    }

    public final Long getPrepareCatalogStartTime(String str) {
        C1234500i7Z c1234500i7Z = a.get();
        if (c1234500i7Z != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareCatalog");
            sb.append(str);
            return Long.valueOf(c1234500i7Z.LIZ(StringBuilderCache.release(sb)));
        }
        return null;
    }

    public final Long getPrepareOriginalContentDuration(String str) {
        C1234500i7Z c1234500i7Z = b.get();
        if (c1234500i7Z != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareOriginalContent");
            sb.append(str);
            return Long.valueOf(SystemClock.elapsedRealtime() - c1234500i7Z.LIZ(StringBuilderCache.release(sb)));
        }
        return null;
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareBookEnd(Book book, Result result) {
        long jLongValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare book time=");
        Long prepareBookDuration = getPrepareBookDuration(book.getBookId());
        if (prepareBookDuration != null) {
            jLongValue = prepareBookDuration.longValue();
        } else {
            jLongValue = -1;
        }
        sb.append(jLongValue);
        sb.append(", result: ");
        sb.append(result);
        ReaderLog.LIZIZ(StringBuilderCache.release(sb), new Object[0]);
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareCatalogEnd(Book book, Result result) {
        long jLongValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare catalog time=");
        Long prepareCatalogDuration = getPrepareCatalogDuration(book.getBookId());
        if (prepareCatalogDuration != null) {
            jLongValue = prepareCatalogDuration.longValue();
        } else {
            jLongValue = -1;
        }
        sb.append(jLongValue);
        sb.append(", result: ");
        sb.append(result);
        ReaderLog.LIZIZ(StringBuilderCache.release(sb), new Object[0]);
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareProgressEnd(String str, ProgressData progressData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare progress, book id='");
        sb.append(str);
        sb.append("', progress data='");
        sb.append(progressData);
        sb.append('\'');
        ReaderLog.i(StringBuilderCache.release(sb), new Object[0]);
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void setProgress(ProgressData progressData, IFrameChange iFrameChange) {
        if (this.readerClient.getFrameController().getCurrentPageData() instanceof InterceptPageData) {
            return;
        }
        ProgressData progressData2 = this.readerClient.getBookProviderProxy().getBook().getProgressData();
        progressData2.getClass();
        progressData2.setId(progressData.getId());
        progressData2.setPageIndex(progressData.getPageIndex());
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public void callbackPrepareOriginalContentEnd(Book book, String str, Result result, boolean z) throws JSONException {
        long jLongValue;
        Long prepareOriginalContentDuration = getPrepareOriginalContentDuration(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare original content time=");
        if (prepareOriginalContentDuration != null) {
            jLongValue = prepareOriginalContentDuration.longValue();
        } else {
            jLongValue = -1;
        }
        sb.append(jLongValue);
        sb.append(", result: ");
        sb.append(result);
        ReaderLog.LIZIZ(StringBuilderCache.release(sb), new Object[0]);
        IReaderMonitor readerMonitor = this.readerClient.getReaderMonitor();
        if (readerMonitor != null) {
            C2216481BiF c2216481BiF = (C2216481BiF) readerMonitor;
            if (prepareOriginalContentDuration != null) {
                long jLongValue2 = prepareOriginalContentDuration.longValue();
                if (result.isSuccess() && (result instanceof OriginalContentResult)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("获取章节内容, chapterId = ");
                    sb2.append(str);
                    sb2.append(", 耗时: ");
                    sb2.append(prepareOriginalContentDuration);
                    sb2.append(" ms.");
                    ReaderLog.LIZIZ(StringBuilderCache.release(sb2), new Object[0]);
                    c2216481BiF.monitorSDKAssignDuration("bdreader_chapter_content_load_duration", true, jLongValue2);
                    return;
                }
                if (result instanceof ErrorResult) {
                    c2216481BiF.monitorSDKAssignDuration("bdreader_chapter_content_load_duration", false, jLongValue2);
                    return;
                } else {
                    c2216481BiF.monitorSDKAssignDuration("bdreader_chapter_content_load_duration", false, jLongValue2);
                    return;
                }
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.dragon.reader.lib.support.DefaultReaderMonitor");
    }
}
