package com.bytedance.ies.ugc.aweme.classroom.course;

import X.AbstractC844450Wxk;
import X.C409020Fu5;
import X.C841650WtE;
import X.C844480Wxn;
import X.C844490Wxo;
import android.graphics.Bitmap;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.bean.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.AudioLessonPlayingPresenter$subscribeCourseRequest$1$2", f = "AudioLessonPlayingPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class AudioLessonPlayingPresenter$subscribeCourseRequest$1$2 extends SuspendLambda implements Function2<AbstractC844450Wxk, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C841650WtE this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioLessonPlayingPresenter$subscribeCourseRequest$1$2(C841650WtE c841650WtE, Continuation<? super AudioLessonPlayingPresenter$subscribeCourseRequest$1$2> continuation) {
        super(2, continuation);
        this.this$0 = c841650WtE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AudioLessonPlayingPresenter$subscribeCourseRequest$1$2 audioLessonPlayingPresenter$subscribeCourseRequest$1$2 = new AudioLessonPlayingPresenter$subscribeCourseRequest$1$2(this.this$0, continuation);
        audioLessonPlayingPresenter$subscribeCourseRequest$1$2.L$0 = obj;
        return audioLessonPlayingPresenter$subscribeCourseRequest$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC844450Wxk abstractC844450Wxk, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(abstractC844450Wxk, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZ;
        List<ImageInfo> squareCover;
        List<ImageInfo> squareCoverBlur;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractC844450Wxk abstractC844450Wxk = (AbstractC844450Wxk) this.L$0;
            if ((abstractC844450Wxk instanceof C844480Wxn) && (abstractC844450Wxk.LIZ instanceof C844490Wxo)) {
                Course course = m0().hl1().getCourse();
                String strLIZ2 = null;
                if (course != null && (squareCoverBlur = course.getSquareCoverBlur()) != null) {
                    strLIZ = C409020Fu5.LIZ(squareCoverBlur);
                } else {
                    strLIZ = null;
                }
                Course course2 = m0().hl1().getCourse();
                if (course2 != null && (squareCover = course2.getSquareCover()) != null) {
                    strLIZ2 = C409020Fu5.LIZ(squareCover);
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) strLIZ);
                lightenImageRequestBuilderLoad.into((SmartImageView) getQuery().find(R.id.op7).viewNullable());
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.display();
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) strLIZ2);
                lightenImageRequestBuilderLoad2.into((SmartImageView) getQuery().find(R.id.op8).viewNullable());
                lightenImageRequestBuilderLoad2.display();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
