package com.ss.android.ugc.aweme.ad.log;

import X.AbstractC1056020dTh;
import X.C03AH;
import X.C03B7;
import X.C03CW;
import X.C1046770dEm;
import X.C1052020dNF;
import X.C1054400dR5;
import X.C1054740dRd;
import X.C1055650dT6;
import X.C1056060dTl;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentEventTrackExtension extends AbstractC1056020dTh {
    public static volatile CommentEventTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like_comment", "post_comment", "comment_duration", "click_comment_button", "post_reply_comment", "add_comment_at"});

    public static CommentEventTrackExtension LIZLLL() {
        if (LIZIZ == null) {
            synchronized (CommentEventTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommentEventTrackExtension();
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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.AbstractC1056020dTh
    public final void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        C1054400dR5 c1054400dR5;
        PublishMobParam publishMobParam;
        C1054740dRd c1054740dRd;
        CommentRoot<?> commentRoot;
        C1056060dTl c1056060dTl;
        CommentRoot<?> commentRoot2;
        C03CW c03cw;
        C1055650dT6 c1055650dT6;
        CommentRoot<?> commentRoot3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        Aweme awemeLIZIZ = null;
        awemeLIZIZ = null;
        awemeLIZIZ = null;
        awemeLIZIZ = null;
        CommentRoot<?> commentRoot4 = null;
        awemeLIZIZ = null;
        awemeLIZIZ = null;
        awemeLIZIZ = null;
        awemeLIZIZ = null;
        awemeLIZIZ = null;
        awemeLIZIZ = null;
        awemeLIZIZ = null;
        awemeLIZIZ = null;
        awemeLIZIZ = null;
        awemeLIZIZ = null;
        awemeLIZIZ = null;
        awemeLIZIZ = null;
        switch (eventName.hashCode()) {
            case -1642623552:
                if (eventName.equals("post_comment") && (c1054400dR5 = (C1054400dR5) contextGetter.get(C1054400dR5.class)) != null && (publishMobParam = c1054400dR5.LIZ) != null) {
                    awemeLIZIZ = publishMobParam.LIZIZ();
                    break;
                }
                break;
            case -1348026953:
                if (eventName.equals("like_comment") && (c1054740dRd = (C1054740dRd) contextGetter.get(C1054740dRd.class)) != null && (commentRoot = c1054740dRd.LIZ) != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                    break;
                }
                break;
            case -1330248535:
                if (eventName.equals("click_comment_button") && (c1056060dTl = (C1056060dTl) contextGetter.get(C1056060dTl.class)) != null && (commentRoot2 = c1056060dTl.LIZ) != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2);
                    break;
                }
                break;
            case 583135403:
                if (eventName.equals("post_reply_comment") && (c03cw = (C03CW) contextGetter.get(C03CW.class)) != null) {
                    awemeLIZIZ = c03cw.LIZ;
                    break;
                }
                break;
            case 772819828:
                if (eventName.equals("comment_duration")) {
                    C1046770dEm c1046770dEm = (C1046770dEm) contextGetter.get(C1046770dEm.class);
                    if (c1046770dEm != null) {
                        commentRoot4 = c1046770dEm.LIZ;
                    }
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot4);
                    break;
                }
                break;
            case 940757105:
                if (eventName.equals("add_comment_at") && (c1055650dT6 = (C1055650dT6) contextGetter.get(C1055650dT6.class)) != null && (commentRoot3 = c1055650dT6.LIZ) != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot3);
                    break;
                }
                break;
        }
        params.LIZJ(AdAppendLogUtils.LJIIIIZZ().LJFF(awemeLIZIZ), "clue_is_biz_account", false, "default");
    }
}
