package com.dragon.reader.lib.task.v2;

import X.C2216601BiR;
import X.C2216711Bic;
import X.InterfaceC2216111Bhe;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.OriginalContentResult;
import com.dragon.reader.lib.model.LayoutType;
import com.dragon.reader.lib.parserlevel.ChapterParserProxy;
import com.dragon.reader.lib.parserlevel.model.ContentParserArgs;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.navigation.IRedirectProcessor;
import com.dragon.reader.lib.util.log.LogHelper;
import io.reactivex.ObservableEmitter;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.functions.Function;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LoadingTaskManagerImplV2 implements InterfaceC2216111Bhe {
    public final LogHelper LIZIZ = new LogHelper("ReaderLog-LoadingTaskManagerV2");
    public final AtomicLong LIZJ = new AtomicLong(1);
    public final C2216711Bic LIZLLL = new C2216711Bic();
    public final C2216601BiR LJ;
    public final ReaderClient LJFF;

    @Override // X.InterfaceC2216111Bhe
    public final void LIZIZ() {
        LIZJ();
    }

    @Override // X.InterfaceC2216111Bhe
    public final void LIZJ() {
        Map<String, BlockingTaskQueue> evictQueues;
        this.LIZIZ.info("disposeAllLayoutTask");
        C2216711Bic c2216711Bic = this.LIZLLL;
        synchronized (c2216711Bic.LIZ) {
            evictQueues = c2216711Bic.LIZ.snapshot();
            c2216711Bic.LIZ.evictAll();
        }
        Intrinsics.checkExpressionValueIsNotNull(evictQueues, "evictQueues");
        Iterator<Map.Entry<String, BlockingTaskQueue>> it = evictQueues.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZIZ();
        }
    }

    @Override // X.InterfaceC2216111Bhe
    public final void LIZ(String str) {
        BlockingTaskQueue blockingTaskQueueRemove;
        if (str != null && str.length() != 0 && (blockingTaskQueueRemove = remove(str)) != null) {
            blockingTaskQueueRemove.LIZIZ();
        }
    }

    public LoadingTaskManagerImplV2(ReaderClient readerClient) {
        this.LJFF = readerClient;
        this.LJ = new C2216601BiR(readerClient);
    }

    @Override // X.InterfaceC2216111Bhe
    public final void LIZLLL(long j, final IDragonPage iDragonPage, ObservableEmitter<IDragonPage> observableEmitter, final LayoutType layoutType, IRedirectProcessor iRedirectProcessor, final boolean z) {
        BlockingTaskQueue blockingTaskQueue;
        ChapterParserProxy chapterParserProxyLIZ = ChapterParserProxy.LJFF.LIZ(this.LJFF);
        if (chapterParserProxyLIZ == null) {
            IllegalStateException illegalStateException = new IllegalStateException("cannot get chapte parser");
            if (observableEmitter != null && !observableEmitter.isDisposed()) {
                observableEmitter.onError(illegalStateException);
                return;
            }
            return;
        }
        if (observableEmitter.isDisposed()) {
            LogHelper logHelper = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("emitter disposed, cid=");
            sb.append(iDragonPage.getChapterId());
            logHelper.info(StringBuilderCache.release(sb));
            return;
        }
        LayoutTaskV2 layoutTaskV2 = new LayoutTaskV2(this.LIZJ.getAndAdd(1L), j, iDragonPage, layoutType, observableEmitter, iRedirectProcessor, chapterParserProxyLIZ, this.LJFF.getOptimizeConfig().useStreamLayout(), this.LIZLLL, new Function0<Single<ContentParserArgs>>() { // from class: com.dragon.reader.lib.task.v2.LoadingTaskManagerImplV2$startLoad$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Single<ContentParserArgs> invoke() {
                final C2216601BiR c2216601BiR = this.this$0.LJ;
                final String chapterId = iDragonPage.getChapterId();
                final LayoutType layoutType2 = layoutType;
                final boolean z2 = z;
                c2216601BiR.getClass();
                Single<ContentParserArgs> map = Single.create(new SingleOnSubscribe<T>() { // from class: X.1Bid
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<OriginalContentResult> singleEmitter) {
                        try {
                            c2216601BiR.LIZ(chapterId, layoutType2, singleEmitter, z2);
                        } catch (Throwable th) {
                            singleEmitter.onError(th);
                        }
                    }
                }).map(new Function<T, R>() { // from class: X.1BiT
                    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
                    @Override // io.reactivex.functions.Function
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object apply(java.lang.Object r9) throws com.dragon.reader.lib.support.ChapterContentException {
                        /*
                            r8 = this;
                            com.dragon.reader.lib.datalevel.model.OriginalContentResult r9 = (com.dragon.reader.lib.datalevel.model.OriginalContentResult) r9
                            com.dragon.reader.lib.datalevel.model.ChapterInfo r0 = r9.LIZ
                            boolean r0 = r0.getHasNewCoordinate()
                            if (r0 == 0) goto L3c
                            X.1BiR r0 = r2
                            com.dragon.reader.lib.ReaderClient r0 = r0.LIZIZ
                            com.dragon.reader.lib.interfaces.IReaderConfig r1 = r0.getReaderConfig()
                            java.lang.String r0 = "client.readerConfig"
                            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                            boolean r0 = r1.isEnableMarkCoordinates()
                            if (r0 == 0) goto L3c
                            r6 = 1
                        L1e:
                            java.util.List<com.dragon.reader.lib.parserlevel.model.page.IDragonPage> r5 = r9.LIZJ
                            boolean r0 = r4
                            if (r0 != 0) goto L3e
                            if (r5 == 0) goto L3e
                            boolean r0 = r5.isEmpty()
                            if (r0 != 0) goto L3e
                            com.dragon.reader.lib.parserlevel.model.ContentParserArgs r1 = new com.dragon.reader.lib.parserlevel.model.ContentParserArgs
                            X.1BiR r0 = r2
                            com.dragon.reader.lib.ReaderClient r2 = r0.LIZIZ
                            com.dragon.reader.lib.datalevel.model.ChapterInfo r3 = r9.LIZ
                            java.lang.String r4 = ""
                            com.dragon.reader.lib.model.LayoutType r7 = r1
                            r1.<init>(r2, r3, r4, r5, r6, r7)
                            return r1
                        L3c:
                            r6 = 0
                            goto L1e
                        L3e:
                            java.lang.String r0 = r9.LIZIZ
                            int r0 = r0.length()
                            if (r0 <= 0) goto L5a
                            com.dragon.reader.lib.parserlevel.model.ContentParserArgs r1 = new com.dragon.reader.lib.parserlevel.model.ContentParserArgs
                            X.1BiR r0 = r2
                            com.dragon.reader.lib.ReaderClient r2 = r0.LIZIZ
                            com.dragon.reader.lib.datalevel.model.ChapterInfo r3 = r9.LIZ
                            java.lang.String r4 = r9.LIZIZ
                            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
                            com.dragon.reader.lib.model.LayoutType r7 = r1
                            r1.<init>(r2, r3, r4, r5, r6, r7)
                            return r1
                        L5a:
                            com.dragon.reader.lib.support.ChapterContentException r2 = new com.dragon.reader.lib.support.ChapterContentException
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "fail to parse content data ,chapterId = "
                            r1.append(r0)
                            java.lang.String r0 = r3
                            r1.append(r0)
                            java.lang.String r0 = ", content is empty"
                            r1.append(r0)
                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            r0 = -6
                            r2.<init>(r0, r1, r9)
                            throw r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2216621BiT.apply(java.lang.Object):java.lang.Object");
                    }
                });
                Intrinsics.checkExpressionValueIsNotNull(map, "Single.create<OriginalCo…           args\n        }");
                return map;
            }
        });
        C2216711Bic c2216711Bic = this.LIZLLL;
        c2216711Bic.getClass();
        String str = layoutTaskV2.LIZIZ;
        synchronized (c2216711Bic.LIZ) {
            blockingTaskQueue = c2216711Bic.LIZ.get(str);
            if (blockingTaskQueue == null) {
                blockingTaskQueue = new BlockingTaskQueue();
                c2216711Bic.LIZ.put(str, blockingTaskQueue);
            }
        }
        try {
            ReentrantLock reentrantLock = blockingTaskQueue.LIZJ;
            ALambdaS572S0200000_47 aLambdaS572S0200000_47 = new ALambdaS572S0200000_47(blockingTaskQueue, layoutTaskV2, 25);
            reentrantLock.lock();
            try {
                aLambdaS572S0200000_47.invoke();
            } finally {
                reentrantLock.unlock();
            }
        } catch (InterruptedException unused) {
            LogHelper logHelper2 = c2216711Bic.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(layoutTaskV2);
            sb2.append(" interrupted");
            logHelper2.info(StringBuilderCache.release(sb2));
            layoutTaskV2.LIZ();
        }
    }
}
