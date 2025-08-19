package com.dragon.reader.lib.parserlevel;

import X.C1234500i7Z;
import X.C2216001BhT;
import X.C2216031BhW;
import X.C2216551BiM;
import android.graphics.RectF;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.Chapter;
import com.dragon.reader.lib.datalevel.model.ChapterInfo;
import com.dragon.reader.lib.dispatcher.IReceiver;
import com.dragon.reader.lib.dispatcher.raw.IRawDataObservable;
import com.dragon.reader.lib.interfaces.IClient;
import com.dragon.reader.lib.interfaces.IObjectDestroy;
import com.dragon.reader.lib.interfaces.IRectProvider;
import com.dragon.reader.lib.model.LayoutFinishArgs;
import com.dragon.reader.lib.monitor.IReaderMonitor;
import com.dragon.reader.lib.monitor.duration.DurationMonitor;
import com.dragon.reader.lib.parserlevel.AbsPageResultHandler;
import com.dragon.reader.lib.parserlevel.ChapterParserProxy;
import com.dragon.reader.lib.parserlevel.ReaderCacheManager;
import com.dragon.reader.lib.parserlevel.StreamParseResult;
import com.dragon.reader.lib.parserlevel.model.ContentParserArgs;
import com.dragon.reader.lib.parserlevel.model.ParseAndLayoutResult;
import com.dragon.reader.lib.parserlevel.model.StreamContentParserArgs;
import com.dragon.reader.lib.parserlevel.model.page.ContentPage;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.parserlevel.processor.IPageResultProcessor;
import com.dragon.reader.lib.parserlevel.processor.IStreamPageResultProcessor;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.utils.ListProxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ChapterParserProxy {
    public static final ThreadLocal<C1234500i7Z> LIZLLL;
    public static final HashMap<ReaderClient, ChapterParserProxy> LJ;
    public static final C2216001BhT LJFF = new C2216001BhT();
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final ReaderClient LIZJ;

    static {
        ThreadLocal<C1234500i7Z> threadLocal = new ThreadLocal<>();
        threadLocal.set(new C1234500i7Z());
        LIZLLL = threadLocal;
        LJ = new HashMap<>();
    }

    public ChapterParserProxy(ReaderClient readerClient) {
        this.LIZJ = readerClient;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 115));
        this.LIZ = lazy;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 116));
        readerClient.getRawDataObservable().register(new IReceiver<C2216551BiM>() { // from class: X.1BhS
            @Override // com.dragon.reader.lib.dispatcher.IReceiver
            public final void onReceive(C2216551BiM c2216551BiM) {
                C2216001BhT c2216001BhT = ChapterParserProxy.LJFF;
                ReaderClient readerClient2 = this.a.LIZJ;
                synchronized (c2216001BhT) {
                    if (readerClient2 != null) {
                        ChapterParserProxy.LJ.remove(readerClient2);
                    }
                }
                ((IObjectDestroy) this.a.LIZ.getValue()).onDestroy();
            }
        });
        ((IClient) lazy.getValue()).onClientAttach(readerClient);
    }

    public final void LIZJ(IDragonPage iDragonPage) {
        if (iDragonPage != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyLayoutThreadInterrupt cid:");
            sb.append(iDragonPage.getChapterId());
            ReaderLog.info("ReaderLog-ChapterParserProxy", StringBuilderCache.release(sb), new Object[0]);
            ((IChapterParser) this.LIZ.getValue()).notifyLayoutThreadInterrupt(iDragonPage);
        }
    }

    public final void LJ(String str) {
        C1234500i7Z c1234500i7Z = LIZLLL.get();
        if (c1234500i7Z != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parseChapter");
            sb.append(str);
            c1234500i7Z.LIZIZ(StringBuilderCache.release(sb));
        }
        this.LIZJ.c.onChapterParse(str, true);
    }

    public final void LIZLLL(String str) {
        this.LIZJ.c.onChapterParse(str, false);
        C1234500i7Z c1234500i7Z = LIZLLL.get();
        if (c1234500i7Z != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parseChapter");
            sb.append(str);
            Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - c1234500i7Z.LIZ(StringBuilderCache.release(sb)));
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("parseAndLayout duration: ");
                sb2.append(jLongValue);
                sb2.append(", chapterId: ");
                sb2.append(str);
                ReaderLog.i(StringBuilderCache.release(sb2), new Object[0]);
            }
        }
    }

    public final void LJI(final StreamContentParserArgs streamContentParserArgs) {
        final long jRecordStart = DurationMonitor.recordStart();
        final ReaderClient client = streamContentParserArgs.getArgs().getClient();
        final ChapterInfo chapterInfo = streamContentParserArgs.getArgs().getChapterInfo();
        final int readerType = client.getReaderConfig().getReaderType(client.getBookProviderProxy().getBookId());
        final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) streamContentParserArgs.getArgs().getCachePageList());
        final ContentParserArgs contentParserArgsLIZ = ContentParserArgs.LIZ(streamContentParserArgs.getArgs(), mutableList);
        StreamParseCallback streamParseCallback = new StreamParseCallback() { // from class: X.1BhR
            public boolean LIZ;

            @Override // com.dragon.reader.lib.parserlevel.StreamParseCallback
            public final boolean LIZIZ() {
                return streamContentParserArgs.getParseCallback().LIZIZ();
            }

            @Override // com.dragon.reader.lib.parserlevel.StreamParseCallback
            public final boolean LIZ(IDragonPage iDragonPage) {
                return streamContentParserArgs.getParseCallback().LIZ(iDragonPage);
            }

            @Override // com.dragon.reader.lib.parserlevel.StreamParseCallback
            public final void onPageParsed(List<? extends IDragonPage> list) throws Exception {
                List<IPageResultProcessor> processorList;
                if (LIZIZ()) {
                    return;
                }
                int size = list.size();
                if (!this.LIZ && size >= 5 && LIZ(list.get(size - 5))) {
                    this.LIZ = true;
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        ((IDragonPage) it.next()).setCount(list.size());
                    }
                    Chapter chapter = new Chapter(chapterInfo.getChapterId(), chapterInfo.getChapterName(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt___CollectionsKt.toList(list));
                    chapter.setVersion(chapterInfo.getVersion());
                    chapter.setContentMd5(chapterInfo.getContentMd5());
                    chapter.setParseMode(chapterInfo.getParseMode());
                    ReaderCacheManager.Companion.getInstance(this.LIZIZ.LIZJ).LIZ(chapter);
                    ChapterParserProxy chapterParserProxy = this.LIZIZ;
                    ChapterInfo chapterInfo2 = chapterInfo;
                    AbsPageResultHandler absPageResultHandler = (AbsPageResultHandler) chapterParserProxy.LIZIZ.getValue();
                    if (absPageResultHandler != null && (processorList = absPageResultHandler.getProcessorList()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : processorList) {
                            if (obj instanceof IStreamPageResultProcessor) {
                                arrayList.add(obj);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            try {
                                new C2216011BhU(new IPageResultProcessor.Source(chapterParserProxy.LIZJ, chapterInfo2, CollectionsKt___CollectionsKt.toMutableList((Collection) list), false), arrayList, 0).proceed();
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                    }
                    streamContentParserArgs.getParseCallback().onPageParsed(list);
                }
            }

            @Override // com.dragon.reader.lib.parserlevel.StreamParseCallback
            public final void onParseFinished(StreamParseResult streamParseResult) throws Exception {
                if (LIZIZ()) {
                    return;
                }
                List<IDragonPage> list = streamParseResult.LIZ;
                int size = list.size();
                for (IDragonPage iDragonPage : list) {
                    if (iDragonPage instanceof ContentPage) {
                        ((ContentPage) iDragonPage).updateOriginalPageCount(size);
                    }
                }
                List listLIZIZ = this.LIZIZ.LIZIZ(streamParseResult.LIZ, chapterInfo);
                streamContentParserArgs.getParseCallback().onParseFinished(streamParseResult);
                IRawDataObservable rawDataObservable = this.LIZIZ.LIZJ.getRawDataObservable();
                chapterInfo.getChapterId();
                rawDataObservable.dispatch(new C2216031BhW(listLIZIZ));
                this.LIZIZ.LIZJ.getRawDataObservable().dispatch(new LayoutFinishArgs(chapterInfo.getChapterId(), listLIZIZ));
                this.LIZIZ.LIZLLL(chapterInfo.getChapterId());
                String strName = contentParserArgsLIZ.LIZ.name();
                IReaderMonitor readerMonitor = client.getReaderMonitor();
                Intrinsics.checkExpressionValueIsNotNull(readerMonitor, "client.readerMonitor");
                DurationMonitor.LIZIZ(strName, readerMonitor, readerType, jRecordStart, listLIZIZ.size(), !mutableList.isEmpty(), streamParseResult.LIZIZ, streamParseResult.LIZJ);
            }
        };
        C1234500i7Z c1234500i7Z = LIZLLL.get();
        if (c1234500i7Z != null) {
            c1234500i7Z.LIZ.clear();
        }
        LJ(chapterInfo.getChapterId());
        ((IChapterParser) this.LIZ.getValue()).streamParseContentAndLayout(new StreamContentParserArgs(contentParserArgsLIZ, streamParseCallback));
    }

    public final List<IDragonPage> LJFF(ContentParserArgs contentParserArgs) {
        long jRecordStart = DurationMonitor.recordStart();
        int readerType = contentParserArgs.getClient().getReaderConfig().getReaderType(contentParserArgs.getClient().getBookProviderProxy().getBookId());
        ContentParserArgs contentParserArgsLIZ = ContentParserArgs.LIZ(contentParserArgs, CollectionsKt___CollectionsKt.toMutableList((Collection) contentParserArgs.getCachePageList()));
        C1234500i7Z c1234500i7Z = LIZLLL.get();
        if (c1234500i7Z != null) {
            c1234500i7Z.LIZ.clear();
        }
        LJ(contentParserArgsLIZ.getChapterInfo().getChapterId());
        ParseAndLayoutResult contentAndLayout = ((IChapterParser) this.LIZ.getValue()).parseContentAndLayout(contentParserArgsLIZ);
        List<IDragonPage> listLIZIZ = LIZIZ(contentAndLayout.LIZ, contentParserArgsLIZ.getChapterInfo());
        IRawDataObservable rawDataObservable = this.LIZJ.getRawDataObservable();
        contentParserArgsLIZ.getChapterInfo().getChapterId();
        rawDataObservable.dispatch(new C2216031BhW(listLIZIZ));
        this.LIZJ.getRawDataObservable().dispatch(new LayoutFinishArgs(contentParserArgsLIZ.getChapterInfo().getChapterId(), listLIZIZ));
        LIZLLL(contentParserArgsLIZ.getChapterInfo().getChapterId());
        String strName = contentParserArgsLIZ.LIZ.name();
        IReaderMonitor readerMonitor = contentParserArgs.getClient().getReaderMonitor();
        Intrinsics.checkExpressionValueIsNotNull(readerMonitor, "originalArgs.client.readerMonitor");
        int size = listLIZIZ.size();
        boolean z = true;
        if (!(!r3.isEmpty()) && !contentAndLayout.LIZIZ) {
            z = false;
        }
        DurationMonitor.LIZIZ(strName, readerMonitor, readerType, jRecordStart, size, z, 0L, 0L);
        return listLIZIZ;
    }

    public final void LIZ(ListProxy listProxy, ChapterInfo chapterInfo) {
        for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(listProxy)) {
            ((IDragonPage) indexedValue.getValue()).setChapterId(chapterInfo.getChapterId());
            ((IDragonPage) indexedValue.getValue()).setIndex(indexedValue.getIndex());
            ((IDragonPage) indexedValue.getValue()).setCount(listProxy.size());
            if (((IDragonPage) indexedValue.getValue()).getName().length() == 0) {
                ((IDragonPage) indexedValue.getValue()).setName(chapterInfo.getChapterName());
            }
            if (((IDragonPage) indexedValue.getValue()).getCanvasRect().isEmpty()) {
                RectF canvasRect = ((IDragonPage) indexedValue.getValue()).getCanvasRect();
                IRectProvider rectProvider = this.LIZJ.getRectProvider();
                Intrinsics.checkExpressionValueIsNotNull(rectProvider, "readerClient.rectProvider");
                canvasRect.set(rectProvider.getRect());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List LIZIZ(java.util.List r16, com.dragon.reader.lib.datalevel.model.ChapterInfo r17) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dragon.reader.lib.parserlevel.ChapterParserProxy.LIZIZ(java.util.List, com.dragon.reader.lib.datalevel.model.ChapterInfo):java.util.List");
    }
}
