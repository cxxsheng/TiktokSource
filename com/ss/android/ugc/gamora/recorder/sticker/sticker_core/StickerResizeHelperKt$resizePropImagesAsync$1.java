package com.ss.android.ugc.gamora.recorder.sticker.sticker_core;

import X.C542850LAq;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.resize.ImageResizeState;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import java.util.Iterator;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.sticker.sticker_core.StickerResizeHelperKt$resizePropImagesAsync$1", f = "StickerResizeHelper.kt", i = {}, l = {49, 57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class StickerResizeHelperKt$resizePropImagesAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Bitmap> $bitmapList;
    public final /* synthetic */ int[] $compileSize;
    public final /* synthetic */ List<MediaData> $mediaList;
    public final /* synthetic */ Function2<ImageResizeState, List<Bitmap>, Unit> $resultAction;
    public final /* synthetic */ int $type;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StickerResizeHelperKt$resizePropImagesAsync$1(List<MediaData> list, int[] iArr, int i, List<Bitmap> list2, Function2<? super ImageResizeState, ? super List<Bitmap>, Unit> function2, Continuation<? super StickerResizeHelperKt$resizePropImagesAsync$1> continuation) {
        super(2, continuation);
        this.$mediaList = list;
        this.$compileSize = iArr;
        this.$type = i;
        this.$bitmapList = list2;
        this.$resultAction = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerResizeHelperKt$resizePropImagesAsync$1(this.$mediaList, this.$compileSize, this.$type, this.$bitmapList, this.$resultAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.sticker.sticker_core.StickerResizeHelperKt$resizePropImagesAsync$1$3", f = "StickerResizeHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.sticker.sticker_core.StickerResizeHelperKt$resizePropImagesAsync$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Bitmap> $bitmapList;
        public final /* synthetic */ Function2<ImageResizeState, List<Bitmap>, Unit> $resultAction;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function2<? super ImageResizeState, ? super List<Bitmap>, Unit> function2, List<Bitmap> list, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$resultAction = function2;
            this.$bitmapList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$resultAction, this.$bitmapList, continuation);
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
                this.$resultAction.invoke(ImageResizeState.ERROR, this.$bitmapList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.sticker.sticker_core.StickerResizeHelperKt$resizePropImagesAsync$1$2", f = "StickerResizeHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.sticker.sticker_core.StickerResizeHelperKt$resizePropImagesAsync$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Bitmap> $bitmapList;
        public final /* synthetic */ List<MediaData> $mediaList;
        public final /* synthetic */ Function2<ImageResizeState, List<Bitmap>, Unit> $resultAction;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(List<MediaData> list, List<Bitmap> list2, Function2<? super ImageResizeState, ? super List<Bitmap>, Unit> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mediaList = list;
            this.$bitmapList = list2;
            this.$resultAction = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$mediaList, this.$bitmapList, this.$resultAction, continuation);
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
                if (this.$mediaList.size() == this.$bitmapList.size()) {
                    this.$resultAction.invoke(ImageResizeState.COMPLETE, this.$bitmapList);
                } else {
                    this.$resultAction.invoke(ImageResizeState.ERROR, this.$bitmapList);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1 || i == 2) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                List<MediaData> list = this.$mediaList;
                int[] iArr = this.$compileSize;
                int i2 = this.$type;
                List<Bitmap> list2 = this.$bitmapList;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Bitmap bitmapLJIIL = C542850LAq.LJIIL(((MediaData) it.next()).LIZ, iArr[0], iArr[1], i2, Bitmap.Config.RGB_565, false);
                    if (bitmapLJIIL != null) {
                        list2.add(bitmapLJIIL);
                    }
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$mediaList, this.$bitmapList, this.$resultAction, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.st.sti26.StickerResizeHelperKt$resizePropImagesAsync$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$resultAction, this.$bitmapList, null);
            this.label = 2;
            if (BuildersKt.withContext(main2, anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
