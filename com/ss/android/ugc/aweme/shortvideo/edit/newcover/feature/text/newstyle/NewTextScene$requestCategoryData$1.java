package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle;

import X.C0G9S;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.ttm.player.MediaPlayer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextScene$requestCategoryData$1", f = "NewTextScene.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class NewTextScene$requestCategoryData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NewTextScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewTextScene$requestCategoryData$1(NewTextScene newTextScene, Continuation<? super NewTextScene$requestCategoryData$1> continuation) {
        super(2, continuation);
        this.this$0 = newTextScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewTextScene$requestCategoryData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            PanelInfoModel panelInfoModelLIZ = C0G9S.LIZ();
            if (panelInfoModelLIZ != null) {
                NewTextScene newTextScene = this.this$0;
                MainCoroutineDispatcher main = Dispatchers.getMain();
                NewTextScene$requestCategoryData$1$1$1 newTextScene$requestCategoryData$1$1$1 = new NewTextScene$requestCategoryData$1$1$1(newTextScene, panelInfoModelLIZ, null);
                this.label = 1;
                if (BuildersKt.withContext(main, newTextScene$requestCategoryData$1$1$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
