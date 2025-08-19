package com.ss.android.ugc.aweme.comment.statistics;

import X.C03AH;
import X.C03B7;
import X.C03CW;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageCommentStruct;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommentTrackExtension implements IExtendTrackExtension {
    public static volatile CommentTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like", "video_play", "video_play_finish", "play_time"});

    public static CommentTrackExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (CommentTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommentTrackExtension();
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

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        Aweme aweme;
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
        if (c03cw != null && (aweme = c03cw.LIZ) != null) {
            ImageCommentStruct imageCommentStruct = aweme.imageComment;
            if (imageCommentStruct != null) {
                str = imageCommentStruct.commentId;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                params.LIZJ(ProfileManager.VERSION, "is_comment_share", false, "default");
            }
        }
    }
}
