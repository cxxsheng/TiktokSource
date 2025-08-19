package com.ss.android.ugc.aweme.closefriends.runtime.util;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.runtime.util.BitmapLoaderUtil$resizeBitmapList2$2", f = "BitmapLoaderUtil.kt", i = {0, 0, 0, 0, 1, 1, 1, 2}, l = {118, 119, 120}, m = "invokeSuspend", n = {"resultData", "third", "second", "$this$invokeSuspend_u24lambda_u240", "resultData", "third", "$this$invokeSuspend_u24lambda_u240", "resultData"}, s = {"L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$3", "L$0"})
/* loaded from: classes45.dex */
public final class BitmapLoaderUtil$resizeBitmapList2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Function1<List<Bitmap>, Unit> $decodeFinish;
    public final /* synthetic */ int $height;
    public final /* synthetic */ List<String> $originPaths;
    public final /* synthetic */ int $width;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BitmapLoaderUtil$resizeBitmapList2$2(List<String> list, Function1<? super List<Bitmap>, Unit> function1, Context context, int i, int i2, Continuation<? super BitmapLoaderUtil$resizeBitmapList2$2> continuation) {
        super(2, continuation);
        this.$originPaths = list;
        this.$decodeFinish = function1;
        this.$context = context;
        this.$width = i;
        this.$height = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BitmapLoaderUtil$resizeBitmapList2$2 bitmapLoaderUtil$resizeBitmapList2$2 = new BitmapLoaderUtil$resizeBitmapList2$2(this.$originPaths, this.$decodeFinish, this.$context, this.$width, this.$height, continuation);
        bitmapLoaderUtil$resizeBitmapList2$2.L$0 = obj;
        return bitmapLoaderUtil$resizeBitmapList2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.runtime.util.BitmapLoaderUtil$resizeBitmapList2$2$1", f = "BitmapLoaderUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.closefriends.runtime.util.BitmapLoaderUtil$resizeBitmapList2$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Bitmap>>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ int $height;
        public final /* synthetic */ Ref.ObjectRef<List<String>> $thirdData;
        public final /* synthetic */ int $width;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<List<String>> objectRef, Context context, int i, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$thirdData = objectRef;
            this.$context = context;
            this.$width = i;
            this.$height = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$thirdData, this.$context, this.$width, this.$height, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Bitmap>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Bitmap>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Bitmap>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    List<String> list = this.$thirdData.element;
                    Context context = this.$context;
                    int i = this.$width;
                    int i2 = this.$height;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(BitmapLoaderUtil.LIZ(i, context, i2, (String) it.next()));
                    }
                    return CollectionsKt___CollectionsKt.filterNotNull(CollectionsKt___CollectionsKt.toList(arrayList));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.ru.uti.BitmapLoaderUtil$resizeBitmapList2$2$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    return CollectionsKt__CollectionsKt.emptyList();
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.runtime.util.BitmapLoaderUtil$resizeBitmapList2$2$2", f = "BitmapLoaderUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.closefriends.runtime.util.BitmapLoaderUtil$resizeBitmapList2$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Bitmap>>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ Ref.ObjectRef<List<String>> $firstData;
        public final /* synthetic */ int $height;
        public final /* synthetic */ int $width;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.ObjectRef<List<String>> objectRef, Context context, int i, int i2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$firstData = objectRef;
            this.$context = context;
            this.$width = i;
            this.$height = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$firstData, this.$context, this.$width, this.$height, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Bitmap>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Bitmap>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Bitmap>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    List<String> list = this.$firstData.element;
                    Context context = this.$context;
                    int i = this.$width;
                    int i2 = this.$height;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(BitmapLoaderUtil.LIZ(i, context, i2, (String) it.next()));
                    }
                    return CollectionsKt___CollectionsKt.filterNotNull(CollectionsKt___CollectionsKt.toList(arrayList));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.ru.uti.BitmapLoaderUtil$resizeBitmapList2$2$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    return CollectionsKt__CollectionsKt.emptyList();
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.runtime.util.BitmapLoaderUtil$resizeBitmapList2$2$3", f = "BitmapLoaderUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.closefriends.runtime.util.BitmapLoaderUtil$resizeBitmapList2$2$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Bitmap>>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ int $height;
        public final /* synthetic */ Ref.ObjectRef<List<String>> $secondData;
        public final /* synthetic */ int $width;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Ref.ObjectRef<List<String>> objectRef, Context context, int i, int i2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$secondData = objectRef;
            this.$context = context;
            this.$width = i;
            this.$height = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$secondData, this.$context, this.$width, this.$height, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Bitmap>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Bitmap>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Bitmap>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    List<String> list = this.$secondData.element;
                    Context context = this.$context;
                    int i = this.$width;
                    int i2 = this.$height;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(BitmapLoaderUtil.LIZ(i, context, i2, (String) it.next()));
                    }
                    return CollectionsKt___CollectionsKt.filterNotNull(CollectionsKt___CollectionsKt.toList(arrayList));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.ru.uti.BitmapLoaderUtil$resizeBitmapList2$2$3", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    return CollectionsKt__CollectionsKt.emptyList();
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x01b8 A[Catch: all -> 0x0215, TryCatch #0 {all -> 0x0215, blocks: (B:68:0x01fc, B:69:0x01ff, B:73:0x0208, B:72:0x0204, B:57:0x01d0, B:58:0x01d3, B:63:0x01dd, B:65:0x01e6, B:62:0x01d9, B:45:0x01a0, B:46:0x01a3, B:51:0x01af, B:53:0x01b8, B:50:0x01ab, B:13:0x0060, B:19:0x0092, B:30:0x00df, B:32:0x00f0, B:33:0x010d, B:35:0x011e, B:36:0x0147, B:38:0x0158, B:39:0x0181, B:41:0x0187, B:29:0x00cb, B:28:0x00ac), top: B:78:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d9 A[Catch: all -> 0x0215, PHI: r1 r4 r5 r6 r7
      0x01d9: PHI (r1v30 kotlin.jvm.internal.Ref$ObjectRef) = (r1v28 kotlin.jvm.internal.Ref$ObjectRef), (r1v33 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:61:0x01d8, B:59:0x01d5] A[DONT_GENERATE, DONT_INLINE]
      0x01d9: PHI (r4v16 java.util.List) = (r4v14 java.util.List), (r4v18 java.util.List) binds: [B:61:0x01d8, B:59:0x01d5] A[DONT_GENERATE, DONT_INLINE]
      0x01d9: PHI (r5v7 java.util.List) = (r5v5 java.util.List), (r5v9 java.util.List) binds: [B:61:0x01d8, B:59:0x01d5] A[DONT_GENERATE, DONT_INLINE]
      0x01d9: PHI (r6v6 java.lang.Object) = (r6v4 java.lang.Object), (r6v8 java.lang.Object) binds: [B:61:0x01d8, B:59:0x01d5] A[DONT_GENERATE, DONT_INLINE]
      0x01d9: PHI (r7v15 java.util.List) = (r7v13 java.util.List), (r7v17 java.util.List) binds: [B:61:0x01d8, B:59:0x01d5] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0215, blocks: (B:68:0x01fc, B:69:0x01ff, B:73:0x0208, B:72:0x0204, B:57:0x01d0, B:58:0x01d3, B:63:0x01dd, B:65:0x01e6, B:62:0x01d9, B:45:0x01a0, B:46:0x01a3, B:51:0x01af, B:53:0x01b8, B:50:0x01ab, B:13:0x0060, B:19:0x0092, B:30:0x00df, B:32:0x00f0, B:33:0x010d, B:35:0x011e, B:36:0x0147, B:38:0x0158, B:39:0x0181, B:41:0x0187, B:29:0x00cb, B:28:0x00ac), top: B:78:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e6 A[Catch: all -> 0x0215, TryCatch #0 {all -> 0x0215, blocks: (B:68:0x01fc, B:69:0x01ff, B:73:0x0208, B:72:0x0204, B:57:0x01d0, B:58:0x01d3, B:63:0x01dd, B:65:0x01e6, B:62:0x01d9, B:45:0x01a0, B:46:0x01a3, B:51:0x01af, B:53:0x01b8, B:50:0x01ab, B:13:0x0060, B:19:0x0092, B:30:0x00df, B:32:0x00f0, B:33:0x010d, B:35:0x011e, B:36:0x0147, B:38:0x0158, B:39:0x0181, B:41:0x0187, B:29:0x00cb, B:28:0x00ac), top: B:78:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0203  */
    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v16, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v18, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v20, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v25, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v10, types: [T, kotlinx.coroutines.Deferred] */
    /* JADX WARN: Type inference failed for: r4v11, types: [T, kotlinx.coroutines.Deferred] */
    /* JADX WARN: Type inference failed for: r7v10, types: [T, kotlinx.coroutines.Deferred] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.runtime.util.BitmapLoaderUtil$resizeBitmapList2$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
