package com.ss.android.ugc.aweme.services;

import X.C0GHI;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes5.dex */
public final class SaveVideoToLocalPublishEntrance$doImageBeatVideoSynthetic$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ SaveVideoToLocalPublishEntrance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveVideoToLocalPublishEntrance$doImageBeatVideoSynthetic$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key key, SaveVideoToLocalPublishEntrance saveVideoToLocalPublishEntrance) {
        super(key);
        this.this$0 = saveVideoToLocalPublishEntrance;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext coroutineContext, Throwable th) {
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveVideoToLocalPublishEntrance >>> file save failed : ");
        sb.append(th.getMessage());
        C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
        this.this$0.doVideoSynthetic();
    }
}
