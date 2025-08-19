package com.dragon.reader.lib.parserlevel;

import X.C2215951BhO;
import X.C2216551BiM;
import android.util.LruCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.Chapter;
import com.dragon.reader.lib.dispatcher.IReceiver;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.model.ChapterCacheRemovedArgs;
import com.dragon.reader.lib.parserlevel.ReaderCacheManager;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.util.ReaderLog;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ReaderCacheManager {
    public static final Companion Companion = new Companion();
    public static final HashMap<ReaderClient, ReaderCacheManager> LIZJ = new HashMap<>();
    public final C2215951BhO LIZ;
    public final ReaderClient LIZIZ;

    public final Chapter getChapter(String str) {
        if (str != null) {
            return get(str);
        }
        return null;
    }

    public final void LIZ(Chapter chapter) {
        Chapter chapter2 = get(chapter.getChapterId());
        if (chapter2 != null) {
            chapter2.setChapter(chapter);
        } else {
            put(chapter.getChapterId(), chapter);
        }
    }

    public final List<IDragonPage> LIZIZ(String str) {
        Chapter chapter = get(str);
        if (chapter != null) {
            return chapter.getLayoutPageList$reader_release();
        }
        return null;
    }

    public final boolean LIZJ(IDragonPage iDragonPage) {
        List<IDragonPage> pageList = getPageList(iDragonPage.getChapterId());
        if (pageList != null && CollectionsKt___CollectionsKt.getOrNull(pageList, iDragonPage.getIndex()) != null) {
            return true;
        }
        return false;
    }

    public final List<IDragonPage> getPageList(String str) {
        Chapter chapter;
        if (str != null && (chapter = get(str)) != null) {
            return chapter.getPageList();
        }
        return null;
    }

    public static final class Companion {
        @JvmStatic
        public final synchronized ReaderCacheManager getInstance(ReaderClient readerClient) {
            if (!readerClient.l && !readerClient.f8156m) {
                HashMap<ReaderClient, ReaderCacheManager> map = ReaderCacheManager.LIZJ;
                ReaderCacheManager readerCacheManager = map.get(readerClient);
                if (readerCacheManager == null) {
                    readerCacheManager = new ReaderCacheManager(readerClient);
                    map.put(readerClient, readerCacheManager);
                }
                return readerCacheManager;
            }
            return new ReaderCacheManager(readerClient);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1BhO] */
    public ReaderCacheManager(ReaderClient readerClient) {
        this.LIZIZ = readerClient;
        IReaderConfig readerConfig = readerClient.getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "client.readerConfig");
        final int memoryCacheMaxCount = readerConfig.getMemoryCacheMaxCount();
        this.LIZ = new LruCache<String, Chapter>(memoryCacheMaxCount) { // from class: X.1BhO
            @Override // android.util.LruCache
            public final void entryRemoved(boolean z, String str, Chapter chapter, Chapter chapter2) {
                String str2 = str;
                Chapter chapter3 = chapter;
                if (chapter3 != null && !Intrinsics.areEqual(chapter2, chapter3)) {
                    ReaderLog.i("移除章节缓存: %s", str2);
                    this.LIZ.LIZIZ.getRawDataObservable().dispatch(new ChapterCacheRemovedArgs(str2, chapter3.getPageList()));
                }
            }
        };
        readerClient.getRawDataObservable().register(new IReceiver<C2216551BiM>() { // from class: X.1BhP
            @Override // com.dragon.reader.lib.dispatcher.IReceiver
            public final void onReceive(C2216551BiM c2216551BiM) {
                ReaderCacheManager.Companion companion = ReaderCacheManager.Companion;
                ReaderClient readerClient2 = this.a.LIZIZ;
                synchronized (companion) {
                    if (readerClient2 != null) {
                        ReaderCacheManager.LIZJ.remove(readerClient2);
                    }
                }
                evictAll();
            }
        });
    }
}
