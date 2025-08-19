package com.ss.android.ugc.aweme.album.preview;

import X.C1879610yu4;
import X.C2268221DjV;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$showThumbnail$2", f = "PreviewLivePhotoScene.kt", i = {}, l = {498}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PreviewLivePhotoScene$showThumbnail$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MyMediaModel $model;
    public int label;
    public final /* synthetic */ PreviewLivePhotoScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewLivePhotoScene$showThumbnail$2(MyMediaModel myMediaModel, PreviewLivePhotoScene previewLivePhotoScene, Continuation<? super PreviewLivePhotoScene$showThumbnail$2> continuation) {
        super(2, continuation);
        this.$model = myMediaModel;
        this.this$0 = previewLivePhotoScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreviewLivePhotoScene$showThumbnail$2(this.$model, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$showThumbnail$2$1", f = "PreviewLivePhotoScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$showThumbnail$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Bitmap $bitmap;
        public int label;
        public final /* synthetic */ PreviewLivePhotoScene this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PreviewLivePhotoScene previewLivePhotoScene, Bitmap bitmap, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = previewLivePhotoScene;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$bitmap, continuation);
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
                GenericDraweeHierarchy hierarchy = this.this$0.LLLIIIIL().getHierarchy();
                if (hierarchy != null) {
                    final Resources resources = C2268221DjV.LIZIZ().getResources();
                    final Bitmap bitmap = this.$bitmap;
                    hierarchy.setPlaceholderImage(new BitmapDrawable(resources, bitmap) { // from class: X.0L4w
                        public final Bitmap LIZ;

                        @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
                        public final void draw(Canvas canvas) {
                            Boolean boolValueOf;
                            Intrinsics.checkNotNullParameter(canvas, "canvas");
                            Bitmap bitmap2 = this.LIZ;
                            if (bitmap2 == null) {
                                C1868270ybm.LIZJ.LJFF("BitmapSafetyDrawable", "Bitmap is null");
                                return;
                            }
                            boolean z = false;
                            if (!bitmap2.isRecycled()) {
                                z = true;
                            }
                            if (!z) {
                                C1868270ybm.LIZJ.LJFF("BitmapSafetyDrawable", "bitmap recycled, closableReference close status is " + ((Object) null) + "bitmap belong to closableReference : " + Intrinsics.areEqual((Object) null, this.LIZ));
                                return;
                            }
                            try {
                                super.draw(canvas);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.w.bit10", "dra", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb = new StringBuilder("bitmap draw fail, bitmap recycled is ");
                                Bitmap bitmap3 = this.LIZ;
                                if (bitmap3 != null) {
                                    boolValueOf = Boolean.valueOf(bitmap3.isRecycled());
                                } else {
                                    boolValueOf = null;
                                }
                                sb.append(boolValueOf);
                                sb.append(", closableReference close status is ");
                                sb.append((Object) null);
                                sb.append(Intrinsics.areEqual((Object) null, this.LIZ));
                                String string = sb.toString();
                                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                                c1868270ybm.LJFF("BitmapSafetyDrawable", string);
                                c1868270ybm.LJI("BitmapSafetyDrawable", e);
                            }
                        }

                        {
                            this.LIZ = bitmap;
                        }
                    });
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
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            boolean zIsVideoType = this.$model.isVideoType();
            Integer numLLLFF = this.this$0.LLLFF();
            Intrinsics.checkNotNull(numLLLFF);
            int iIntValue = numLLLFF.intValue();
            Integer numLLJZIJLIL = this.this$0.LLJZIJLIL();
            Intrinsics.checkNotNull(numLLJZIJLIL);
            int iIntValue2 = numLLJZIJLIL.intValue();
            String strLLJLLL = this.this$0.LLJLLL();
            Intrinsics.checkNotNull(strLLJLLL);
            Bitmap bitmapLIZIZ = C1879610yu4.LIZIZ(iIntValue, strLLJLLL, iIntValue2, this.$model.getRotateDegree(), zIsVideoType, this.$model.getMimeType());
            if (bitmapLIZIZ != null) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, bitmapLIZIZ, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
