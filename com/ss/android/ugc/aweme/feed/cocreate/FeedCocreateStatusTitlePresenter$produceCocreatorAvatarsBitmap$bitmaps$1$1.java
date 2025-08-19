package com.ss.android.ugc.aweme.feed.cocreate;

import X.C2227308hI;
import android.graphics.Bitmap;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.CoCreatorStruct;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.cocreate.FeedCocreateStatusTitlePresenter$produceCocreatorAvatarsBitmap$bitmaps$1$1", f = "FeedCocreateStatusTitlePresenter.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FeedCocreateStatusTitlePresenter$produceCocreatorAvatarsBitmap$bitmaps$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ CoCreatorStruct $creator;
    public int label;
    public final /* synthetic */ FeedCocreateStatusTitlePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedCocreateStatusTitlePresenter$produceCocreatorAvatarsBitmap$bitmaps$1$1(CoCreatorStruct coCreatorStruct, FeedCocreateStatusTitlePresenter feedCocreateStatusTitlePresenter, Continuation<? super FeedCocreateStatusTitlePresenter$produceCocreatorAvatarsBitmap$bitmaps$1$1> continuation) {
        super(2, continuation);
        this.$creator = coCreatorStruct;
        this.this$0 = feedCocreateStatusTitlePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedCocreateStatusTitlePresenter$produceCocreatorAvatarsBitmap$bitmaps$1$1(this.$creator, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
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
            FeedCocreateStatusTitlePresenter feedCocreateStatusTitlePresenter = this.this$0;
            CoCreatorStruct coCreatorStruct = this.$creator;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(coCreatorStruct.avatarThumb));
            lightenImageRequestBuilderLoad.with(feedCocreateStatusTitlePresenter.getQContext().context());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CoCreateStatusTitle");
            sb.append(coCreatorStruct.uid);
            lightenImageRequestBuilderLoad.callerId(StringBuilderCache.release(sb));
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.090X
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    Continuation<Bitmap> continuation = safeContinuation;
                    Result.m1866constructorimpl(bitmap);
                    continuation.resumeWith(bitmap);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    Continuation<Bitmap> continuation = safeContinuation;
                    Result.m1866constructorimpl(null);
                    continuation.resumeWith(null);
                }
            });
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
