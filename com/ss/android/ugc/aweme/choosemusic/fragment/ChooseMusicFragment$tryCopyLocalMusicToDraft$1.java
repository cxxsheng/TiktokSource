package com.ss.android.ugc.aweme.choosemusic.fragment;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.music.new_model.From;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment$tryCopyLocalMusicToDraft$1", f = "ChooseMusicFragment.kt", i = {}, l = {1463}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ChooseMusicFragment$tryCopyLocalMusicToDraft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ From $from;
    public final /* synthetic */ String $srcPath;
    public final /* synthetic */ Function1<String, Unit> $success;
    public int label;
    public final /* synthetic */ ChooseMusicFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChooseMusicFragment$tryCopyLocalMusicToDraft$1(Function1<? super String, Unit> function1, String str, From from, ChooseMusicFragment chooseMusicFragment, Continuation<? super ChooseMusicFragment$tryCopyLocalMusicToDraft$1> continuation) {
        super(2, continuation);
        this.$success = function1;
        this.$srcPath = str;
        this.$from = from;
        this.this$0 = chooseMusicFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChooseMusicFragment$tryCopyLocalMusicToDraft$1(this.$success, this.$srcPath, this.$from, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String path = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            ChooseMusicFragment$tryCopyLocalMusicToDraft$1$file$1 chooseMusicFragment$tryCopyLocalMusicToDraft$1$file$1 = new ChooseMusicFragment$tryCopyLocalMusicToDraft$1$file$1(this.$srcPath, this.$from, this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, chooseMusicFragment$tryCopyLocalMusicToDraft$1$file$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        File file = (File) obj;
        if (file != null && file.exists()) {
            path = file.getPath();
        }
        Function1<String, Unit> function1 = this.$success;
        if (function1 != null) {
            function1.invoke(path);
        }
        return Unit.INSTANCE;
    }
}
