package com.ss.android.ugc.aweme.choosemusic.fragment;

import X.C545800LLz;
import com.ss.android.ugc.aweme.music.new_model.From;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment$tryCopyLocalMusicToDraft$1$file$1", f = "ChooseMusicFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ChooseMusicFragment$tryCopyLocalMusicToDraft$1$file$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    public final /* synthetic */ From $from;
    public final /* synthetic */ String $srcPath;
    public int label;
    public final /* synthetic */ ChooseMusicFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseMusicFragment$tryCopyLocalMusicToDraft$1$file$1(String str, From from, ChooseMusicFragment chooseMusicFragment, Continuation<? super ChooseMusicFragment$tryCopyLocalMusicToDraft$1$file$1> continuation) {
        super(2, continuation);
        this.$srcPath = str;
        this.$from = from;
        this.this$0 = chooseMusicFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChooseMusicFragment$tryCopyLocalMusicToDraft$1$file$1(this.$srcPath, this.$from, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IAVDraftService iAVDraftServiceDraftService;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String strLIZ = C545800LLz.LIZ(this.$srcPath, this.$from);
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAVDraftServiceDraftService = orNull.draftService()) != null) {
                return iAVDraftServiceDraftService.copyLocalMusicToDraftSync(this.this$0.IV().getCreationId(), this.$srcPath, strLIZ);
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
