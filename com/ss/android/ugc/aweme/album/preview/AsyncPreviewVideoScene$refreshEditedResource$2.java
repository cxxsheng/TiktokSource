package com.ss.android.ugc.aweme.album.preview;

import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.vesdk.VEUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene$refreshEditedResource$2", f = "AsyncPreviewVideoScene.kt", i = {}, l = {242, 272, 289}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class AsyncPreviewVideoScene$refreshEditedResource$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ AsyncPreviewVideoScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncPreviewVideoScene$refreshEditedResource$2(AsyncPreviewVideoScene asyncPreviewVideoScene, Continuation<? super AsyncPreviewVideoScene$refreshEditedResource$2> continuation) {
        super(2, continuation);
        this.this$0 = asyncPreviewVideoScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AsyncPreviewVideoScene$refreshEditedResource$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene$refreshEditedResource$2$2", f = "AsyncPreviewVideoScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene$refreshEditedResource$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ AsyncPreviewVideoScene this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AsyncPreviewVideoScene asyncPreviewVideoScene, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = asyncPreviewVideoScene;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String fileLocalUriPath;
            String editedFileLocalUriPath;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.LLLIIL()) {
                    MyMediaModel myMediaModel = this.this$0.d;
                    if (myMediaModel != null) {
                        editedFileLocalUriPath = myMediaModel.getEditedFileLocalUriPath();
                    } else {
                        editedFileLocalUriPath = null;
                    }
                    VEUtils.VEVideoFileInfo vEVideoFileInfoLLLFF = AsyncPreviewVideoScene.LLLFF(editedFileLocalUriPath);
                    if (vEVideoFileInfoLLLFF == null) {
                        return null;
                    }
                    AsyncPreviewVideoScene asyncPreviewVideoScene = this.this$0;
                    MyMediaModel myMediaModel2 = asyncPreviewVideoScene.d;
                    if (myMediaModel2 != null) {
                        myMediaModel2.setEditedWidth(vEVideoFileInfoLLLFF.width);
                    }
                    MyMediaModel myMediaModel3 = asyncPreviewVideoScene.d;
                    if (myMediaModel3 != null) {
                        myMediaModel3.setEditedHeight(vEVideoFileInfoLLLFF.height);
                    }
                    MyMediaModel myMediaModel4 = asyncPreviewVideoScene.d;
                    if (myMediaModel4 != null) {
                        myMediaModel4.setEditedRotateDegree(vEVideoFileInfoLLLFF.rotation);
                    }
                    return Unit.INSTANCE;
                }
                MyMediaModel myMediaModel5 = this.this$0.d;
                if (myMediaModel5 != null) {
                    fileLocalUriPath = myMediaModel5.getFileLocalUriPath();
                } else {
                    fileLocalUriPath = null;
                }
                VEUtils.VEVideoFileInfo vEVideoFileInfoLLLFF2 = AsyncPreviewVideoScene.LLLFF(fileLocalUriPath);
                if (vEVideoFileInfoLLLFF2 == null) {
                    return null;
                }
                AsyncPreviewVideoScene asyncPreviewVideoScene2 = this.this$0;
                MyMediaModel myMediaModel6 = asyncPreviewVideoScene2.d;
                if (myMediaModel6 != null) {
                    myMediaModel6.setWidth(vEVideoFileInfoLLLFF2.width);
                }
                MyMediaModel myMediaModel7 = asyncPreviewVideoScene2.d;
                if (myMediaModel7 != null) {
                    myMediaModel7.setHeight(vEVideoFileInfoLLLFF2.height);
                }
                MyMediaModel myMediaModel8 = asyncPreviewVideoScene2.d;
                if (myMediaModel8 != null) {
                    myMediaModel8.setRotateDegree(vEVideoFileInfoLLLFF2.rotation);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene$refreshEditedResource$2$1", f = "AsyncPreviewVideoScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene$refreshEditedResource$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        public int label;
        public final /* synthetic */ AsyncPreviewVideoScene this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AsyncPreviewVideoScene asyncPreviewVideoScene, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = asyncPreviewVideoScene;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String editedFileLocalUriPath;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.LLLIIL()) {
                    MyMediaModel myMediaModel = this.this$0.d;
                    if (myMediaModel != null && (editedFileLocalUriPath = myMediaModel.getEditedFileLocalUriPath()) != null) {
                        AsyncPreviewVideoScene asyncPreviewVideoScene = this.this$0;
                        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(editedFileLocalUriPath);
                        if (videoFileInfo != null) {
                            MyMediaModel myMediaModel2 = asyncPreviewVideoScene.d;
                            if (myMediaModel2 != null) {
                                myMediaModel2.setEditedWidth(videoFileInfo.width);
                            }
                            MyMediaModel myMediaModel3 = asyncPreviewVideoScene.d;
                            if (myMediaModel3 != null) {
                                myMediaModel3.setEditedHeight(videoFileInfo.height);
                            }
                            MyMediaModel myMediaModel4 = asyncPreviewVideoScene.d;
                            if (myMediaModel4 != null) {
                                myMediaModel4.setEditedRotateDegree(videoFileInfo.rotation);
                            }
                            return Boxing.boxBoolean(videoFileInfo.bHDR);
                        }
                    }
                } else {
                    MyMediaModel myMediaModel5 = this.this$0.d;
                    if (myMediaModel5 != null) {
                        String fileLocalUriPath = myMediaModel5.getFileLocalUriPath();
                        AsyncPreviewVideoScene asyncPreviewVideoScene2 = this.this$0;
                        VEUtils.VEVideoFileInfo videoFileInfo2 = VEUtils.getVideoFileInfo(fileLocalUriPath);
                        if (videoFileInfo2 != null) {
                            MyMediaModel myMediaModel6 = asyncPreviewVideoScene2.d;
                            if (myMediaModel6 != null) {
                                myMediaModel6.setWidth(videoFileInfo2.width);
                            }
                            MyMediaModel myMediaModel7 = asyncPreviewVideoScene2.d;
                            if (myMediaModel7 != null) {
                                myMediaModel7.setHeight(videoFileInfo2.height);
                            }
                            MyMediaModel myMediaModel8 = asyncPreviewVideoScene2.d;
                            if (myMediaModel8 != null) {
                                myMediaModel8.setRotateDegree(videoFileInfo2.rotation);
                            }
                            return Boxing.boxBoolean(videoFileInfo2.bHDR);
                        }
                    }
                }
                return Boxing.boxBoolean(false);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0122 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013b A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene$refreshEditedResource$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
