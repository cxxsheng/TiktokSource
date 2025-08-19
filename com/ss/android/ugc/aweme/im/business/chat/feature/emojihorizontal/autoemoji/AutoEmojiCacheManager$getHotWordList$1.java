package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiCacheManager", f = "AutoEmojiCacheManager.kt", i = {0, 0}, l = {731}, m = "getHotWordList", n = {"hotWords", "now"}, s = {"L$0", "J$0"})
/* loaded from: classes29.dex */
public final class AutoEmojiCacheManager$getHotWordList$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AutoEmojiCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoEmojiCacheManager$getHotWordList$1(AutoEmojiCacheManager autoEmojiCacheManager, Continuation<? super AutoEmojiCacheManager$getHotWordList$1> continuation) {
        super(continuation);
        this.this$0 = autoEmojiCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(0L, this);
    }
}
