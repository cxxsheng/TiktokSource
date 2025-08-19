package com.ss.android.ugc.aweme.album.als.search;

import X.C0QUS;
import android.graphics.Bitmap;
import com.bytedance.ilasdk.jni.Face;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$bindFaceBitmap$1", f = "AlbumSearchComponent.kt", i = {}, l = {696}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AlbumSearchComponent$bindFaceBitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Face $face;
    public final /* synthetic */ Function1<Bitmap, Unit> $onGetBitmap;
    public int label;
    public final /* synthetic */ AlbumSearchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AlbumSearchComponent$bindFaceBitmap$1(AlbumSearchComponent albumSearchComponent, Face face, Function1<? super Bitmap, Unit> function1, Continuation<? super AlbumSearchComponent$bindFaceBitmap$1> continuation) {
        super(2, continuation);
        this.this$0 = albumSearchComponent;
        this.$face = face;
        this.$onGetBitmap = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlbumSearchComponent$bindFaceBitmap$1(this.this$0, this.$face, this.$onGetBitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$bindFaceBitmap$1$1", f = "AlbumSearchComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$bindFaceBitmap$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Face $face;
        public final /* synthetic */ Map<String, Bitmap> $map;
        public final /* synthetic */ Function1<Bitmap, Unit> $onGetBitmap;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super Bitmap, Unit> function1, Map<String, Bitmap> map, Face face, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onGetBitmap = function1;
            this.$map = map;
            this.$face = face;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$onGetBitmap, this.$map, this.$face, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$onGetBitmap.invoke(this.$map.get(this.$face.getAsset_id_()));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
            Map mapLIZIZ = this.this$0.B0().LIZIZ(new C0QUS(CollectionsKt__CollectionsJVMKt.listOf(this.$face.getAsset_id_()), CollectionsKt__CollectionsJVMKt.listOf(this.$face), "", this.$face));
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onGetBitmap, mapLIZIZ, this.$face, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
