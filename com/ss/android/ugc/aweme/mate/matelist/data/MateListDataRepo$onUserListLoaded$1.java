package com.ss.android.ugc.aweme.mate.matelist.data;

import com.ss.ttm.player.MediaPlayer;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo", f = "MateListDataRepo.kt", i = {1, 1, 1}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, 149, 152}, m = "onUserListLoaded", n = {"this", "items", "updateSource"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes54.dex */
public final class MateListDataRepo$onUserListLoaded$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MateListDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListDataRepo$onUserListLoaded$1(MateListDataRepo mateListDataRepo, Continuation<? super MateListDataRepo$onUserListLoaded$1> continuation) {
        super(continuation);
        this.this$0 = mateListDataRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIZ(null, 0, null, this);
    }
}
