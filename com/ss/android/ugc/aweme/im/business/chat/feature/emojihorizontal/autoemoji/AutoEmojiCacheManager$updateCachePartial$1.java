package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import X.C551910Ldy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.gifsearch.EmojisResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiCacheManager$updateCachePartial$1", f = "AutoEmojiCacheManager.kt", i = {}, l = {399}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AutoEmojiCacheManager$updateCachePartial$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Integer $chatType;
    public final /* synthetic */ EmojisResponse $emojisResponse;
    public final /* synthetic */ C551910Ldy $request;
    public int label;
    public final /* synthetic */ AutoEmojiCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoEmojiCacheManager$updateCachePartial$1(AutoEmojiCacheManager autoEmojiCacheManager, C551910Ldy c551910Ldy, EmojisResponse emojisResponse, Integer num, Continuation<? super AutoEmojiCacheManager$updateCachePartial$1> continuation) {
        super(2, continuation);
        this.this$0 = autoEmojiCacheManager;
        this.$request = c551910Ldy;
        this.$emojisResponse = emojisResponse;
        this.$chatType = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoEmojiCacheManager$updateCachePartial$1(this.this$0, this.$request, this.$emojisResponse, this.$chatType, continuation);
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
            this.label = 1;
            if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        try {
            AutoEmojiCacheManager autoEmojiCacheManager = this.this$0;
            C551910Ldy c551910Ldy = this.$request;
            EmojisResponse emojisResponse = this.$emojisResponse;
            Integer num = this.$chatType;
            autoEmojiCacheManager.getClass();
            AutoEmojiCacheManager.LJFF(c551910Ldy, emojisResponse, num, "last_use");
            this.this$0.LJI();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.aut20.AutoEmojiCacheManager$updateCachePartial$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZLLL("AutoEmojiCache", "updateCache- error, e:", e);
        }
        return Unit.INSTANCE;
    }
}
