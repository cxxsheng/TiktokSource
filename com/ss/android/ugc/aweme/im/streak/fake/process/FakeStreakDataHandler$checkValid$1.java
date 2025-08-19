package com.ss.android.ugc.aweme.im.streak.fake.process;

import com.ss.ttm.player.MediaPlayer;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler", f = "FakeStreakDataHandler.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3, 4, 6, 6, 7}, l = {110, 116, 117, 131, 132, 139, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, 148}, m = "checkValid", n = {"this", "cid", "fakeStreakInfo", "externalResp", "source", "this", "cid", "fakeStreakInfo", "externalResp", "source", "this", "cid", "source", "this", "cid", "cid", "this", "cid", "cid"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$0", "L$1", "L$0"})
/* loaded from: classes38.dex */
public final class FakeStreakDataHandler$checkValid$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FakeStreakDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeStreakDataHandler$checkValid$1(FakeStreakDataHandler fakeStreakDataHandler, Continuation<? super FakeStreakDataHandler$checkValid$1> continuation) {
        super(continuation);
        this.this$0 = fakeStreakDataHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, this);
    }
}
