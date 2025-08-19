package com.dragon.reader.lib.support.handler;

import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.model.ChapterChangedArgs;
import com.dragon.reader.lib.util.ReaderLog;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class ChangeChapterHandlerProxy implements IChangeChapterHandler {
    public Pair<Integer, ? extends AbsChangeChapterHandler> LIZ;

    public abstract AbsChangeChapterHandler initChangeChapterHandler(ReaderClient readerClient);

    @Override // com.dragon.reader.lib.support.handler.IChangeChapterHandler
    public void onHandleChapterChange(ChapterChangedArgs chapterChangedArgs) {
        ReaderClient readerClient = chapterChangedArgs.getReaderClient();
        Intrinsics.checkExpressionValueIsNotNull(readerClient, "args.readerClient");
        int readerType = readerClient.getReaderConfig().getReaderType(readerClient.getBookProviderProxy().getBookId());
        Pair<Integer, ? extends AbsChangeChapterHandler> pair = this.LIZ;
        if (pair == null || pair.getFirst().intValue() != readerType) {
            if (this.LIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("change chapter handler因readerType变化发生变更，old readerType=");
                Pair<Integer, ? extends AbsChangeChapterHandler> pair2 = this.LIZ;
                if (pair2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chapterChangePair");
                }
                sb.append(pair2.getFirst().intValue());
                sb.append(", new readerType=");
                sb.append(readerType);
                ReaderLog.i(StringBuilderCache.release(sb), new Object[0]);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("change chapter handler触发初始化, readerType=");
                sb2.append(readerType);
                ReaderLog.i(StringBuilderCache.release(sb2), new Object[0]);
            }
            this.LIZ = TuplesKt.to(Integer.valueOf(readerType), initChangeChapterHandler(readerClient));
        }
        Pair<Integer, ? extends AbsChangeChapterHandler> pair3 = this.LIZ;
        if (pair3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chapterChangePair");
        }
        pair3.getSecond().onHandleChapterChange(chapterChangedArgs);
    }
}
