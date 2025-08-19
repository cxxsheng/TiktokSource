package com.ss.android.ugc.aweme.homepage.touch;

import com.ss.ttm.player.MediaPlayer;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher", f = "MsgReachFetcher.kt", i = {0, 0, 1, 1}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID}, m = "checkStickEventTimeoutV2", n = {"this", "mrContext", "this", "mrContext"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes17.dex */
public final class MsgReachFetcher$checkStickEventTimeoutV2$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MsgReachFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachFetcher$checkStickEventTimeoutV2$1(MsgReachFetcher msgReachFetcher, Continuation<? super MsgReachFetcher$checkStickEventTimeoutV2$1> continuation) {
        super(continuation);
        this.this$0 = msgReachFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILLIIL(null, this);
    }
}
