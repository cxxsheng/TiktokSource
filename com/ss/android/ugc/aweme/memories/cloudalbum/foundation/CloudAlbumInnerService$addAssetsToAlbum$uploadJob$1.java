package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import cn.ever.cloud.sdk.entity.EcMedia;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addAssetsToAlbum$uploadJob$1", f = "CloudAlbumInnerService.kt", i = {}, l = {CameraPositionConfigMaxFrameSize.DEFAULT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CloudAlbumInnerService$addAssetsToAlbum$uploadJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $albumId;
    public final /* synthetic */ List<EcMedia> $ecMedias;
    public final /* synthetic */ Function2<Pair<? extends InnerUploadErr, ? extends Throwable>, Continuation<? super Unit>, Object> $onFailure;
    public final /* synthetic */ Function2<List<String>, Continuation<? super Unit>, Object> $onSuccess;
    public int label;
    public final /* synthetic */ CloudAlbumInnerService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CloudAlbumInnerService$addAssetsToAlbum$uploadJob$1(CloudAlbumInnerService cloudAlbumInnerService, long j, List<EcMedia> list, Function2<? super List<String>, ? super Continuation<? super Unit>, ? extends Object> function2, Function2<? super Pair<? extends InnerUploadErr, ? extends Throwable>, ? super Continuation<? super Unit>, ? extends Object> function22, Continuation<? super CloudAlbumInnerService$addAssetsToAlbum$uploadJob$1> continuation) {
        super(2, continuation);
        this.this$0 = cloudAlbumInnerService;
        this.$albumId = j;
        this.$ecMedias = list;
        this.$onSuccess = function2;
        this.$onFailure = function22;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudAlbumInnerService$addAssetsToAlbum$uploadJob$1(this.this$0, this.$albumId, this.$ecMedias, this.$onSuccess, this.$onFailure, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addAssetsToAlbum$uploadJob$1$1", f = "CloudAlbumInnerService.kt", i = {}, l = {769}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addAssetsToAlbum$uploadJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends String>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function2<List<String>, Continuation<? super Unit>, Object> $onSuccess;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function2<? super List<String>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onSuccess = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onSuccess, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(List<? extends String> list, Continuation<? super Unit> continuation) {
            return invoke2((List<String>) list, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<String> list, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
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
                Object obj2 = this.L$0;
                Function2<List<String>, Continuation<? super Unit>, Object> function2 = this.$onSuccess;
                this.label = 1;
                if (function2.invoke(obj2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addAssetsToAlbum$uploadJob$1$2", f = "CloudAlbumInnerService.kt", i = {}, l = {771}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addAssetsToAlbum$uploadJob$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends InnerUploadErr, ? extends Throwable>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function2<Pair<? extends InnerUploadErr, ? extends Throwable>, Continuation<? super Unit>, Object> $onFailure;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function2<? super Pair<? extends InnerUploadErr, ? extends Throwable>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onFailure = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onFailure, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Pair<? extends InnerUploadErr, ? extends Throwable> pair, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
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
                Object obj2 = this.L$0;
                Function2<Pair<? extends InnerUploadErr, ? extends Throwable>, Continuation<? super Unit>, Object> function2 = this.$onFailure;
                this.label = 1;
                if (function2.invoke(obj2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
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
            CloudAlbumInnerService cloudAlbumInnerService = this.this$0;
            long j = this.$albumId;
            List<EcMedia> list = this.$ecMedias;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onSuccess, null);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onFailure, null);
            this.label = 1;
            if (cloudAlbumInnerService.LIZ(j, list, anonymousClass1, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
