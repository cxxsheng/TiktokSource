package com.ss.android.ugc.aweme.comment.statistics;

import X.AbstractC1045160dCB;
import X.C03B7;
import X.C1042140d7J;
import X.C1045260dCL;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentCommonParamsTrackExtension implements IExtendTrackExtension {
    public static volatile CommentCommonParamsTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like_comment", "cancel_like_comment", "dislike_comment", "cancel_dislike_comment", "enter_text", "post_comment", "post_comment_finish", "show_more_reply", "comment_action", "share_comment", "copy_comment", "report_comment"});

    public static CommentCommonParamsTrackExtension LIZLLL() {
        if (LIZIZ == null) {
            synchronized (CommentCommonParamsTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommentCommonParamsTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    public static void LIZJ(C03B7 c03b7, CommentRoot commentRoot, Comment comment) {
        AbstractC1045160dCB abstractC1045160dCBLIZIZ;
        int iLJI;
        if (comment == null || !C1042140d7J.LJIJ(comment)) {
            return;
        }
        String cid = comment.getCid();
        if (commentRoot != null && cid != null && (abstractC1045160dCBLIZIZ = C1045260dCL.LIZIZ(commentRoot)) != null && (iLJI = abstractC1045160dCBLIZIZ.LJI(cid)) != -1) {
            c03b7.LIZJ(Integer.valueOf(iLJI), "comment_rank", false, "default");
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0168  */
    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r5, X.C03B7 r6, X.C03AH r7) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.statistics.CommentCommonParamsTrackExtension.LIZ(java.lang.String, X.03B7, X.03AH):void");
    }
}
