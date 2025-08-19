package com.ss.android.ugc.aweme.im.streak.widget;

import X.C552410Lem;
import android.graphics.Bitmap;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetWebpExp;
import com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWebpDowngradeStrategy;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$petWebpDeferred$1", f = "ImStreakPetWidgetManager.kt", i = {}, l = {552}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$petWebpDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Bitmap>>, Object> {
    public final /* synthetic */ C552410Lem $currentDynamicConfig;
    public final /* synthetic */ String $processFrom;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$petWebpDeferred$1(String str, C552410Lem c552410Lem, Continuation<? super ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$petWebpDeferred$1> continuation) {
        super(2, continuation);
        this.$processFrom = str;
        this.$currentDynamicConfig = c552410Lem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$petWebpDeferred$1(this.$processFrom, this.$currentDynamicConfig, continuation);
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
        String strLJ;
        C552410Lem c552410Lem;
        Integer numLJFF;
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
            obj = null;
            if (IMStreakPetWidgetWebpExp.LIZ() && Intrinsics.areEqual(this.$processFrom, "widget")) {
                LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
                C552410Lem c552410Lem2 = this.$currentDynamicConfig;
                if (c552410Lem2 != null) {
                    strLJ = c552410Lem2.LJ();
                } else {
                    strLJ = null;
                }
                if (loaderUtil.isNotNullOrEmpty(strLJ) && (c552410Lem = this.$currentDynamicConfig) != null && (numLJFF = c552410Lem.LJFF()) != null && numLJFF.intValue() == 0) {
                    String strLJ2 = this.$currentDynamicConfig.LJ();
                    this.label = 1;
                    final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                    cancellableContinuationImpl.initCancellability();
                    if (strLJ2 != null && strLJ2.length() != 0) {
                        Fresco.getImagePipeline().fetchDecodedImage(ImageRequest.fromUri(strLJ2), "animatedImage").subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0yno
                            @Override // com.facebook.datasource.BaseDataSubscriber
                            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                                CancellableContinuation<List<Bitmap>> cancellableContinuation = cancellableContinuationImpl;
                                Result.m1866constructorimpl(null);
                                cancellableContinuation.resumeWith(null);
                                C1748600vUl.LJ("getWebpRemoteViewList onFailureImpl", null);
                                C20551015Mz.LIZ(0, "onFailureImpl");
                            }

                            @Override // com.facebook.datasource.BaseDataSubscriber
                            public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                CloseableImage closeableImage;
                                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                                Throwable th = null;
                                if (dataSource.isFinished() && dataSource.hasResult()) {
                                    CloseableReference<CloseableImage> result = dataSource.getResult();
                                    if (result != null && (closeableImage = result.get()) != null) {
                                        CancellableContinuation<List<Bitmap>> cancellableContinuation = cancellableContinuationImpl;
                                        try {
                                            if (closeableImage instanceof CloseableAnimatedImage) {
                                                Lazy lazy = ImStreakPetWebpDowngradeStrategy.LIZ;
                                                CloseableAnimatedImage image = (CloseableAnimatedImage) closeableImage;
                                                Intrinsics.checkNotNullParameter(image, "image");
                                                List<Bitmap> listLIZ = ((AbstractC1877520yqh) ImStreakPetWebpDowngradeStrategy.LIZ.getValue()).LIZ(image, new ArrayList());
                                                C20551015Mz.LIZ(1, null);
                                                Result.m1866constructorimpl(listLIZ);
                                                cancellableContinuation.resumeWith(listLIZ);
                                            } else {
                                                C1748600vUl.LJ("getWebpRemoteViewList onNewResultImpl not CloseableAnimatedImage", null);
                                                C20551015Mz.LIZ(0, "onNewResultImpl not CloseableAnimatedImage");
                                                Result.m1866constructorimpl(null);
                                                cancellableContinuation.resumeWith(null);
                                            }
                                            CloseableKt.closeFinally(closeableImage, null);
                                        } finally {
                                        }
                                    } else {
                                        CancellableContinuation<List<Bitmap>> cancellableContinuation2 = cancellableContinuationImpl;
                                        Result.m1866constructorimpl(null);
                                        cancellableContinuation2.resumeWith(null);
                                    }
                                } else {
                                    C1748600vUl.LJ("getWebpRemoteViewList onNewResultImpl not finished", null);
                                    C20551015Mz.LIZ(0, "onNewResultImpl not finished");
                                    CancellableContinuation<List<Bitmap>> cancellableContinuation3 = cancellableContinuationImpl;
                                    Result.m1866constructorimpl(null);
                                    cancellableContinuation3.resumeWith(null);
                                }
                            }
                        }, TTExecutors.getCPUThreadPool());
                    } else {
                        Result.m1866constructorimpl(null);
                        cancellableContinuationImpl.resumeWith(null);
                    }
                    obj = cancellableContinuationImpl.getResult();
                    if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        }
        return obj;
    }
}
