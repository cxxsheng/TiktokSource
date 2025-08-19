package com.ss.android.ugc.aweme.familiar.presenter;

import android.content.Intent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter$publishAsync$1$1$onLoad$1$1", f = "AvatarStoryPublishClickPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AvatarStoryPublishClickPresenter$publishAsync$1$1$onLoad$1$1 extends SuspendLambda implements Function2<Intent, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ String $originAvatarUri;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AvatarStoryPublishClickPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarStoryPublishClickPresenter$publishAsync$1$1$onLoad$1$1(String str, AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter, Continuation<? super AvatarStoryPublishClickPresenter$publishAsync$1$1$onLoad$1$1> continuation) {
        super(2, continuation);
        this.$originAvatarUri = str;
        this.this$0 = avatarStoryPublishClickPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AvatarStoryPublishClickPresenter$publishAsync$1$1$onLoad$1$1 avatarStoryPublishClickPresenter$publishAsync$1$1$onLoad$1$1 = new AvatarStoryPublishClickPresenter$publishAsync$1$1$onLoad$1$1(this.$originAvatarUri, this.this$0, continuation);
        avatarStoryPublishClickPresenter$publishAsync$1$1$onLoad$1$1.L$0 = obj;
        return avatarStoryPublishClickPresenter$publishAsync$1$1$onLoad$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Intent intent, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(intent, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Intent intent = (Intent) this.L$0;
            intent.putExtra("music_origin", "profile_info");
            intent.putExtra("extra_origin_avatar_uri", this.$originAvatarUri);
            AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter = this.this$0;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.this$0.LIZLLL;
            avatarStoryPublishClickPresenter.getClass();
            AvatarStoryPublishClickPresenter.LIZ(jCurrentTimeMillis, "profile_info_edit_finish_duration");
            return Boxing.boxBoolean(true);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
