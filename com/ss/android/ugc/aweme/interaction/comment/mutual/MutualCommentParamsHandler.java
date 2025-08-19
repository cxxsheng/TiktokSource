package com.ss.android.ugc.aweme.interaction.comment.mutual;

import com.ss.android.ugc.aweme.comment.services.IVideoCommentPageParamHandler;

/* loaded from: classes18.dex */
public final class MutualCommentParamsHandler implements IVideoCommentPageParamHandler {
    public static volatile MutualCommentParamsHandler LIZ;

    public static MutualCommentParamsHandler LIZIZ() {
        if (LIZ == null) {
            synchronized (MutualCommentParamsHandler.class) {
                if (LIZ == null) {
                    LIZ = new MutualCommentParamsHandler();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0138  */
    @Override // com.ss.android.ugc.aweme.comment.services.IVideoCommentPageParamHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final com.ss.android.ugc.aweme.feed.model.Aweme r9, final android.content.Context r10, final com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r11) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.comment.mutual.MutualCommentParamsHandler.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, android.content.Context, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam):void");
    }
}
