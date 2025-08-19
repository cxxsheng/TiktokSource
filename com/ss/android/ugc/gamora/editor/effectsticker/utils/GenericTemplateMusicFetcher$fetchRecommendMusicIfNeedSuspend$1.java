package com.ss.android.ugc.gamora.editor.effectsticker.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.effectsticker.utils.GenericTemplateMusicFetcher", f = "GenericTemplateMusicFetcher.kt", i = {0, 0, 0, 0, 1, 1}, l = {97, 102}, m = "fetchRecommendMusicIfNeedSuspend", n = {"this", "ckModel", "musicId", "startTime", "musicId", "startTime"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "J$0"})
/* loaded from: classes2.dex */
public final class GenericTemplateMusicFetcher$fetchRecommendMusicIfNeedSuspend$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GenericTemplateMusicFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericTemplateMusicFetcher$fetchRecommendMusicIfNeedSuspend$1(GenericTemplateMusicFetcher genericTemplateMusicFetcher, Continuation<? super GenericTemplateMusicFetcher$fetchRecommendMusicIfNeedSuspend$1> continuation) {
        super(continuation);
        this.this$0 = genericTemplateMusicFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
