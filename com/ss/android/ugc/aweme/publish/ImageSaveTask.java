package com.ss.android.ugc.aweme.publish;

import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ImageSaveTask extends AbsSaveTask {
    public CallbackRunnable _d_p;

    @Override // com.ss.android.ugc.aweme.publish.AbsSaveTask
    public final Object LJIIZILJ(VideoPublishEditModel videoPublishEditModel, Continuation<? super String> continuation) {
        return LJIJJLI(this, videoPublishEditModel, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    @Override // com.ss.android.ugc.aweme.publish.AbsSaveTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL() {
        /*
            r5 = this;
            P r1 = r5.c
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r1
            if (r1 == 0) goto L28
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r1.getImageAlbumData()
            if (r0 == 0) goto L36
            java.util.List r0 = r0.getImageAlbumItems()
            if (r0 == 0) goto L36
            int r4 = r0.size()
        L16:
            int r1 = r5.LJIIL()
            r0 = 3
            if (r1 != r0) goto L29
            java.lang.String r3 = "both"
        L1f:
            java.lang.String r2 = "video_edit_page"
            r1 = 68
            java.lang.String r0 = "multi_photo"
            X.C526560KeB.LIZLLL(r1, r4, r0, r3, r2)
        L28:
            return
        L29:
            int r1 = r5.LJIIL()
            r0 = 2
            if (r1 != r0) goto L33
            java.lang.String r3 = "cloud"
            goto L1f
        L33:
            java.lang.String r3 = "local"
            goto L1f
        L36:
            com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData r0 = r1.canvasVideoData
            if (r0 == 0) goto L45
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r0 = r0.getSourceInfo()
            if (r0 == 0) goto L45
            r4 = 1
            goto L16
        L45:
            r4 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.ImageSaveTask.LJIILL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageSaveTask(Context context, String str) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object LJIJJLI(com.ss.android.ugc.aweme.publish.ImageSaveTask r14, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r15, kotlin.coroutines.Continuation<? super java.lang.String> r16) throws java.io.FileNotFoundException {
        /*
            r3 = r16
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.publish.ImageSaveTask$onSave$1
            if (r0 == 0) goto L7a
            r4 = r3
            com.ss.android.ugc.aweme.publish.ImageSaveTask$onSave$1 r4 = (com.ss.android.ugc.aweme.publish.ImageSaveTask$onSave$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7a
            int r2 = r2 - r1
            r4.label = r2
        L14:
            java.lang.Object r5 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r0 = 1
            if (r1 == 0) goto L28
            if (r1 == r0) goto L38
            if (r1 != r2) goto L80
            kotlin.ResultKt.throwOnFailure(r5)
        L27:
            return r5
        L28:
            kotlin.ResultKt.throwOnFailure(r5)
            r4.L$0 = r14
            r4.L$1 = r15
            r4.label = r0
            java.lang.Object r5 = r14.LJIIJ(r15, r4)
            if (r5 != r3) goto L41
            return r3
        L38:
            java.lang.Object r15 = r4.L$1
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r15 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r15
            java.lang.Object r14 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r5)
        L41:
            java.util.List r5 = (java.util.List) r5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onSave get imageResults: "
            r1.append(r0)
            r6 = 0
            r9 = 0
            r0 = 618(0x26a, float:8.66E-43)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r11 = kotlin.jvm.internal.AFLambdaS365S0000000_12.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r11 = (kotlin.jvm.internal.AFLambdaS365S0000000_12) r11
            r12 = 31
            r7 = r6
            r8 = r6
            r10 = r6
            r13 = r6
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r14.getClass()
            com.ss.android.ugc.aweme.publish.AbsTask.LIZJ(r0)
            r4.L$0 = r6
            r4.L$1 = r6
            r4.label = r2
            java.lang.Object r5 = com.ss.android.ugc.aweme.publish.AbsSaveTask.LJIILIIL(r15, r5)
            if (r5 != r3) goto L27
            return r3
        L7a:
            com.ss.android.ugc.aweme.publish.ImageSaveTask$onSave$1 r4 = new com.ss.android.ugc.aweme.publish.ImageSaveTask$onSave$1
            r4.<init>(r14, r3)
            goto L14
        L80:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.ImageSaveTask.LJIJJLI(com.ss.android.ugc.aweme.publish.ImageSaveTask, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
