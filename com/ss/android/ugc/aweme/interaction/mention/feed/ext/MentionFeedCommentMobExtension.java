package com.ss.android.ugc.aweme.interaction.mention.feed.ext;

import X.C03AH;
import X.C03B7;
import X.C1054400dR5;
import X.C1054740dRd;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.interaction.mention.experiment.MentionFeedBottomBarTypeExp;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MentionFeedCommentMobExtension implements IExtendTrackExtension {
    public static volatile MentionFeedCommentMobExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"post_reply_comment", "like_comment"});

    public static MentionFeedCommentMobExtension LIZLLL() {
        if (LIZIZ == null) {
            synchronized (MentionFeedCommentMobExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MentionFeedCommentMobExtension();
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

    public static void LIZJ(C03B7 c03b7, Comment comment) {
        List<TextExtraStruct> textExtra = comment.getTextExtra();
        if (textExtra != null) {
            for (Object obj : textExtra) {
                if (((TextExtraStruct) obj).getType() == 0) {
                    if (obj != null) {
                        C1068800doJ.LIZ(c03b7, "is_mention", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        C1054400dR5 c1054400dR5;
        PublishMobParam publishMobParam;
        Comment comment;
        Comment comment2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        if (MentionFeedBottomBarTypeExp.LIZ() == 1 || MentionFeedBottomBarTypeExp.LIZ() == 2) {
            if (Intrinsics.areEqual(eventName, "like_comment")) {
                C1054740dRd c1054740dRd = (C1054740dRd) contextGetter.get(C1054740dRd.class);
                if (c1054740dRd != null && (comment2 = c1054740dRd.LIZIZ) != null) {
                    LIZJ(params, comment2);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(eventName, "post_reply_comment") || (c1054400dR5 = (C1054400dR5) contextGetter.get(C1054400dR5.class)) == null || (publishMobParam = c1054400dR5.LIZ) == null || (comment = publishMobParam.LJI) == null) {
                return;
            }
            LIZJ(params, comment);
        }
    }
}
