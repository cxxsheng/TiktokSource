package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import X.C501180JeL;
import cn.ever.cloud.sdk.entity.EcMedia;
import cn.ever.cloud.sdk.exception.EcException;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Function;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadMediasForAlbum$2", f = "CloudAlbumInnerService.kt", i = {0, 0}, l = {866}, m = "invokeSuspend", n = {"realAlbum", "albumId"}, s = {"L$0", "J$0"})
/* loaded from: classes45.dex */
public final class CloudAlbumInnerService$uploadMediasForAlbum$2 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Pair<Long, String> $album;
    public final /* synthetic */ Function<Object, EcMedia> $converter;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ List<Object> $medias;
    public final /* synthetic */ Function1<Pair<? extends InnerUploadErr, ? extends Throwable>, Unit> $onFailure;
    public final /* synthetic */ Function1<Pair<Long, String>, Unit> $onSuccess;
    public /* synthetic */ long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ CloudAlbumInnerService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CloudAlbumInnerService$uploadMediasForAlbum$2(Pair<Long, String> pair, CloudAlbumInnerService cloudAlbumInnerService, List<Object> list, Function<Object, EcMedia> function, String str, Function1<? super Pair<Long, String>, Unit> function1, Function1<? super Pair<? extends InnerUploadErr, ? extends Throwable>, Unit> function12, Continuation<? super CloudAlbumInnerService$uploadMediasForAlbum$2> continuation) {
        super(2, continuation);
        this.$album = pair;
        this.this$0 = cloudAlbumInnerService;
        this.$medias = list;
        this.$converter = function;
        this.$enterFrom = str;
        this.$onSuccess = function1;
        this.$onFailure = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CloudAlbumInnerService$uploadMediasForAlbum$2 cloudAlbumInnerService$uploadMediasForAlbum$2 = new CloudAlbumInnerService$uploadMediasForAlbum$2(this.$album, this.this$0, this.$medias, this.$converter, this.$enterFrom, this.$onSuccess, this.$onFailure, continuation);
        cloudAlbumInnerService$uploadMediasForAlbum$2.J$0 = ((Number) obj).longValue();
        return cloudAlbumInnerService$uploadMediasForAlbum$2;
    }

    public final Object invoke(long j, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
        return invoke(l.longValue(), continuation);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadMediasForAlbum$2$1", f = "CloudAlbumInnerService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadMediasForAlbum$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends String>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $albumId;
        public final /* synthetic */ String $enterFrom;
        public final /* synthetic */ Function1<Pair<Long, String>, Unit> $onSuccess;
        public final /* synthetic */ Pair<Long, String> $realAlbum;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(long j, String str, Function1<? super Pair<Long, String>, Unit> function1, Pair<Long, String> pair, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$albumId = j;
            this.$enterFrom = str;
            this.$onSuccess = function1;
            this.$realAlbum = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$albumId, this.$enterFrom, this.$onSuccess, this.$realAlbum, continuation);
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List list = (List) this.L$0;
                EcMob.LJJIIZ(String.valueOf(this.$albumId), list);
                EcMob.LJIILJJIL(true, list.size(), this.$enterFrom, String.valueOf(this.$albumId), null, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Upload In MediaChoose [uploadMediasForAlbum]: addAssets Success, assets is ");
                sb.append(list);
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                this.$onSuccess.invoke(this.$realAlbum);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadMediasForAlbum$2$2", f = "CloudAlbumInnerService.kt", i = {0}, l = {877}, m = "invokeSuspend", n = {"err"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadMediasForAlbum$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends InnerUploadErr, ? extends Throwable>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $albumId;
        public final /* synthetic */ String $enterFrom;
        public final /* synthetic */ List<Object> $medias;
        public final /* synthetic */ Function1<Pair<? extends InnerUploadErr, ? extends Throwable>, Unit> $onFailure;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ CloudAlbumInnerService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(List<Object> list, String str, long j, CloudAlbumInnerService cloudAlbumInnerService, Function1<? super Pair<? extends InnerUploadErr, ? extends Throwable>, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$medias = list;
            this.$enterFrom = str;
            this.$albumId = j;
            this.this$0 = cloudAlbumInnerService;
            this.$onFailure = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$medias, this.$enterFrom, this.$albumId, this.this$0, this.$onFailure, continuation);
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
            EcException ecException;
            Pair<? extends InnerUploadErr, ? extends Throwable> pair;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    Object obj2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    pair = obj2;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Pair<? extends InnerUploadErr, ? extends Throwable> pair2 = (Pair) this.L$0;
                int size = this.$medias.size();
                String str = this.$enterFrom;
                String strValueOf = String.valueOf(this.$albumId);
                Object second = pair2.getSecond();
                Integer numBoxInt = null;
                if ((second instanceof EcException) && (ecException = (EcException) second) != null) {
                    numBoxInt = Boxing.boxInt(ecException.getCode());
                }
                EcMob.LJIILJJIL(false, size, str, strValueOf, numBoxInt, ((Throwable) pair2.getSecond()).getMessage());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Upload In MediaChoose [uploadMediasForAlbum]: addAssets fail, deleteAlbum id = ");
                sb.append(this.$albumId);
                sb.append(", errMsg: ");
                sb.append(((Throwable) pair2.getSecond()).getMessage());
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                CloudAlbumInnerService cloudAlbumInnerService = this.this$0;
                Long lBoxLong = Boxing.boxLong(this.$albumId);
                AFLambdaS300S0000000_4 aFLambdaS300S0000000_4 = AFLambdaS300S0000000_4.get$arr$(745);
                AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(437);
                this.L$0 = pair2;
                this.label = 1;
                pair = pair2;
                if (cloudAlbumInnerService.LJIILL(lBoxLong, aFLambdaS300S0000000_4, aFLambdaS356S0000000_4, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$onFailure.invoke(pair);
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        Pair pair;
        Object objLJJIJLIJ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                j = this.J$0;
                pair = (Pair) this.L$0;
                ResultKt.throwOnFailure(objLJJIJLIJ);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objLJJIJLIJ);
            j = this.J$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Upload In MediaChoose [uploadMediasForAlbum]: createAlbum, success id = ");
            sb.append(j);
            C501180JeL.LIZ(StringBuilderCache.release(sb));
            EcMob.LJIIJ(String.valueOf(j), null, null, true);
            pair = new Pair(Boxing.boxLong(j), this.$album.getSecond());
            CloudAlbumInnerService cloudAlbumInnerService = this.this$0;
            List<Object> list = this.$medias;
            Function<Object, EcMedia> function = this.$converter;
            this.L$0 = pair;
            this.J$0 = j;
            this.label = 1;
            cloudAlbumInnerService.getClass();
            objLJJIJLIJ = CloudAlbumInnerService.LJJIJLIJ(list, function);
            if (objLJJIJLIJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ArrayList arrayList = (ArrayList) objLJJIJLIJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Upload In MediaChoose [uploadMediasForAlbum]: addAssets, medias size: ");
        sb2.append(arrayList.size());
        C501180JeL.LIZ(StringBuilderCache.release(sb2));
        long j2 = j;
        this.this$0.LIZLLL(j2, arrayList, new AnonymousClass1(j, this.$enterFrom, this.$onSuccess, pair, null), new AnonymousClass2(this.$medias, this.$enterFrom, j, this.this$0, this.$onFailure, null));
        return Unit.INSTANCE;
    }
}
