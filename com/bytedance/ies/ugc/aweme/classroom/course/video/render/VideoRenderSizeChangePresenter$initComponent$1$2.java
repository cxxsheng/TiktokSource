package com.bytedance.ies.ugc.aweme.classroom.course.video.render;

import X.C0BQ2;
import X.C844860WyP;
import android.view.View;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ChangeVideoHeight;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.render.VideoRenderSizeChangePresenter$initComponent$1$2", f = "VideoRenderSizeChangePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class VideoRenderSizeChangePresenter$initComponent$1$2 extends SuspendLambda implements Function2<ChangeVideoHeight, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ VideoRenderSizeChangePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoRenderSizeChangePresenter$initComponent$1$2(VideoRenderSizeChangePresenter videoRenderSizeChangePresenter, Continuation<? super VideoRenderSizeChangePresenter$initComponent$1$2> continuation) {
        super(2, continuation);
        this.this$0 = videoRenderSizeChangePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoRenderSizeChangePresenter$initComponent$1$2 videoRenderSizeChangePresenter$initComponent$1$2 = new VideoRenderSizeChangePresenter$initComponent$1$2(this.this$0, continuation);
        videoRenderSizeChangePresenter$initComponent$1$2.L$0 = obj;
        return videoRenderSizeChangePresenter$initComponent$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ChangeVideoHeight changeVideoHeight, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(changeVideoHeight, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ChangeVideoHeight changeVideoHeight = (ChangeVideoHeight) this.L$0;
            int i = C0BQ2.LIZ[changeVideoHeight.getTargetHeight().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    C844860WyP c844860WyP = this.this$0.r;
                    if (c844860WyP != null) {
                        c844860WyP.LIZIZ();
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                final C844860WyP c844860WyP2 = this.this$0.r;
                if (c844860WyP2 != null) {
                    final boolean animator = changeVideoHeight.getAnimator();
                    if (c844860WyP2.LJII >= c844860WyP2.LJ) {
                        c844860WyP2.LIZ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0WyO
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                                view.removeOnLayoutChangeListener(this);
                                C844860WyP c844860WyP3 = c844860WyP2;
                                float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(c844860WyP3.LJII - c844860WyP3.LJ, 0.0f);
                                if (animator) {
                                    c844860WyP2.LIZ.getScrollView().smoothScrollBy(0, (int) fCoerceAtLeast, LivePhotoEditExperiments.DEFAULT);
                                } else {
                                    c844860WyP2.LIZ.getScrollView().scrollBy(0, (int) fCoerceAtLeast);
                                }
                            }
                        });
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
