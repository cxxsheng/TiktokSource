package com.ss.android.ugc.aweme.publish;

import X.C526560KeB;
import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class VideoSaveTask extends AbsSaveTask {
    public CallbackRunnable _d_p;

    @Override // com.ss.android.ugc.aweme.publish.AbsSaveTask
    public final Object LJIIZILJ(VideoPublishEditModel videoPublishEditModel, Continuation<? super String> continuation) {
        return LJIJJLI(this, videoPublishEditModel, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.publish.AbsSaveTask
    public final void LJIILL() {
        String str;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) this.c;
        if (videoPublishEditModel != null) {
            if (LJIIL() == 3) {
                str = "both";
            } else if (LJIIL() == 2) {
                str = "cloud";
            } else {
                str = "local";
            }
            C526560KeB.LIZLLL(VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel), 1, VideoPublishEditModelExtKt.LJIL(videoPublishEditModel), str, "video_edit_page");
        }
    }

    @Override // com.ss.android.ugc.aweme.publish.AbsSaveTask
    public final String LJIILLIIL(VideoPublishEditModel param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String strLJIILLIIL = super.LJIILLIIL(param);
        if (strLJIILLIIL == null) {
            return AbsSaveTask.LJIIIZ(param);
        }
        return strLJIILLIIL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoSaveTask(Context context, String str) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LJIJJLI(com.ss.android.ugc.aweme.publish.VideoSaveTask r7, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r8, kotlin.coroutines.Continuation<? super java.lang.String> r9) throws java.io.FileNotFoundException {
        /*
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.publish.VideoSaveTask$onSave$1
            if (r0 == 0) goto L5e
            r6 = r9
            com.ss.android.ugc.aweme.publish.VideoSaveTask$onSave$1 r6 = (com.ss.android.ugc.aweme.publish.VideoSaveTask$onSave$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5e
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 1
            r2 = 2
            r1 = 0
            if (r0 == 0) goto L27
            if (r0 == r3) goto L43
            if (r0 != r2) goto L64
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            return r5
        L27:
            kotlin.ResultKt.throwOnFailure(r5)
            r7.getClass()
            java.lang.String r0 = ""
            java.lang.String r0 = X.C1FEY.LIZJ(r0)
            com.ss.android.ugc.tools.utils.FileUtils.LJII(r0, r3)
            r6.L$0 = r7
            r6.L$1 = r8
            r6.label = r3
            java.lang.Object r5 = r7.LJIIJJI(r8, r1, r0, r6)
            if (r5 != r4) goto L4c
            return r4
        L43:
            java.lang.Object r8 = r6.L$1
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r8 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r8
            java.lang.Object r7 = r6.L$0
            kotlin.ResultKt.throwOnFailure(r5)
        L4c:
            java.lang.String r5 = (java.lang.String) r5
            r6.L$0 = r1
            r6.L$1 = r1
            r6.label = r2
            r7.getClass()
            java.lang.Object r5 = com.ss.android.ugc.aweme.publish.AbsSaveTask.LJIILJJIL(r8, r5)
            if (r5 != r4) goto L26
            return r4
        L5e:
            com.ss.android.ugc.aweme.publish.VideoSaveTask$onSave$1 r6 = new com.ss.android.ugc.aweme.publish.VideoSaveTask$onSave$1
            r6.<init>(r7, r9)
            goto L12
        L64:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.VideoSaveTask.LJIJJLI(com.ss.android.ugc.aweme.publish.VideoSaveTask, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
