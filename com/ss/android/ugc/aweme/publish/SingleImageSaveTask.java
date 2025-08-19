package com.ss.android.ugc.aweme.publish;

import X.C526560KeB;
import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SingleImageSaveTask extends AbsSaveTask {
    public CallbackRunnable _d_p;

    @Override // com.ss.android.ugc.aweme.publish.AbsSaveTask
    public final void LJIILL() {
        String str;
        if (LJIIL() == 3) {
            str = "both";
        } else if (LJIIL() == 2) {
            str = "cloud";
        } else {
            str = "local";
        }
        C526560KeB.LIZLLL(68, 1, "multi_photo", str, "video_edit_page");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleImageSaveTask(Context context, String str) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00e0  */
    @Override // com.ss.android.ugc.aweme.publish.AbsSaveTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIZILJ(final com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r15, kotlin.coroutines.Continuation<? super java.lang.String> r16) throws java.io.FileNotFoundException {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.SingleImageSaveTask.LJIIZILJ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
