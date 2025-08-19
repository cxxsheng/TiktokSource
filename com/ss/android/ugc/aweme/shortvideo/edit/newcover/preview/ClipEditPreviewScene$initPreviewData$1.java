package com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview;

import bolts.Task;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewViewLayout;
import com.ss.ugc.aweme.creative.CoverClipParams;
import java.util.concurrent.Callable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ClipEditPreviewScene$initPreviewData$1", f = "ClipEditPreviewScene.kt", i = {}, l = {320}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ClipEditPreviewScene$initPreviewData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CoverClipParams $coverClipParams;
    public int label;
    public final /* synthetic */ ClipEditPreviewScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipEditPreviewScene$initPreviewData$1(ClipEditPreviewScene clipEditPreviewScene, CoverClipParams coverClipParams, Continuation<? super ClipEditPreviewScene$initPreviewData$1> continuation) {
        super(2, continuation);
        this.this$0 = clipEditPreviewScene;
        this.$coverClipParams = coverClipParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClipEditPreviewScene$initPreviewData$1(this.this$0, this.$coverClipParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ClipEditPreviewScene clipEditPreviewScene = this.this$0;
        final PreviewViewLayout previewViewLayout = clipEditPreviewScene.f12462m;
        if (previewViewLayout != null) {
            final CoverClipParams coverClipParams = this.$coverClipParams;
            final boolean zLIZ = clipEditPreviewScene.LLJJIJIIJIL().LIZ();
            Intrinsics.checkNotNullParameter(coverClipParams, "coverClipParams");
            String previewCoverOriginPath = coverClipParams.getPreviewCoverOriginPath();
            if (previewCoverOriginPath != null && previewCoverOriginPath.length() != 0) {
                Task.callInBackground(new Callable() { // from class: X.0U0A
                    public final /* synthetic */ boolean d = false;

                    /* JADX WARN: Removed duplicated region for block: B:10:0x0078  */
                    @Override // java.util.concurrent.Callable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object call() throws java.lang.Throwable {
                        /*
                            r7 = this;
                            com.ss.ugc.aweme.creative.CoverClipParams r0 = r2
                            java.util.List r0 = r0.getPreviewClipRect()
                            int r1 = r0.size()
                            r0 = 4
                            if (r1 != r0) goto L89
                            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewViewLayout r6 = r3
                            android.graphics.RectF r4 = new android.graphics.RectF
                            com.ss.ugc.aweme.creative.CoverClipParams r0 = r2
                            java.util.List r1 = r0.getPreviewClipRect()
                            r0 = 0
                            java.lang.Object r0 = r1.get(r0)
                            java.lang.Number r0 = (java.lang.Number) r0
                            float r5 = r0.floatValue()
                            com.ss.ugc.aweme.creative.CoverClipParams r0 = r2
                            java.util.List r1 = r0.getPreviewClipRect()
                            r0 = 1
                            java.lang.Object r0 = r1.get(r0)
                            java.lang.Number r0 = (java.lang.Number) r0
                            float r3 = r0.floatValue()
                            com.ss.ugc.aweme.creative.CoverClipParams r0 = r2
                            java.util.List r1 = r0.getPreviewClipRect()
                            r0 = 2
                            java.lang.Object r0 = r1.get(r0)
                            java.lang.Number r0 = (java.lang.Number) r0
                            float r2 = r0.floatValue()
                            com.ss.ugc.aweme.creative.CoverClipParams r0 = r2
                            java.util.List r1 = r0.getPreviewClipRect()
                            r0 = 3
                            java.lang.Object r0 = r1.get(r0)
                            java.lang.Number r0 = (java.lang.Number) r0
                            float r0 = r0.floatValue()
                            r4.<init>(r5, r3, r2, r0)
                            r6.getClass()
                            X.0U0t r0 = r6.f
                            if (r0 == 0) goto L66
                            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewPinchView r0 = r0.a
                            r0.j = r4
                            r0.invalidate()
                        L66:
                            r3 = 0
                        L67:
                            java.io.File r1 = new java.io.File
                            com.ss.ugc.aweme.creative.CoverClipParams r0 = r2
                            java.lang.String r0 = r0.getPreviewCoverOriginPath()
                            r1.<init>(r0)
                            android.graphics.Bitmap r2 = com.bytedance.common.utility.BitmapUtils.decodeBitmap(r1)
                            if (r2 == 0) goto L86
                            X.0U0B r0 = new X.0U0B
                            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewViewLayout r1 = r3
                            boolean r4 = r4
                            boolean r5 = r7.d
                            r0.<init>()
                            X.C530420KkP.LIZIZ(r0)
                        L86:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L89:
                            com.ss.ugc.aweme.creative.CoverClipParams r0 = r2
                            java.util.List r0 = r0.getPreviewMatrix()
                            int r1 = r0.size()
                            r0 = 9
                            if (r1 != r0) goto L66
                            android.graphics.Matrix r3 = new android.graphics.Matrix
                            r3.<init>()
                            com.ss.ugc.aweme.creative.CoverClipParams r0 = r2
                            java.util.List r0 = r0.getPreviewMatrix()
                            float[] r0 = kotlin.collections.CollectionsKt.toFloatArray(r0)
                            r3.setValues(r0)
                            goto L67
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0U0A.call():java.lang.Object");
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }
}
