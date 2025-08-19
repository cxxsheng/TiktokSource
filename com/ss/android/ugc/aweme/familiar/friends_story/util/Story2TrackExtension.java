package com.ss.android.ugc.aweme.familiar.friends_story.util;

import X.C03AH;
import X.C1056070dTm;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class Story2TrackExtension implements IExtendTrackExtension {
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like", "like_cancel", "video_play", "video_play_finish", "play_time", "post_comment", "like_comment", "click_comment_button", "enter_personal_detail", "post_reply_comment", "tap_comment", "enter_text", "click_pic_comment", "comment_duration", "interaction_tag", "comment_at_when_publish", "comment_list_sli", "comment_publish_sli"});
    public static final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time", "enter_personal_detail"});
    public static final Set<String> LIZJ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like_comment", "tap_comment", "click_pic_comment"});
    public static volatile Story2TrackExtension LIZLLL;

    public static Story2TrackExtension LIZJ() {
        if (LIZLLL == null) {
            synchronized (Story2TrackExtension.class) {
                if (LIZLLL == null) {
                    LIZLLL = new Story2TrackExtension();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return LIZ.contains(eventName);
    }

    public static boolean LIZLLL(String str, C03AH c03ah) {
        C1056070dTm c1056070dTm;
        if (FamiliarTabService.INSTANCE.baseService().LLIL() || ((LIZIZ.contains(str) && (c1056070dTm = (C1056070dTm) c03ah.get(C1056070dTm.class)) != null && c1056070dTm.LIZIZ) || FamiliarStoryFlowService.INSTANCE.storyFlowPageMob(null, Boolean.TRUE))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001d  */
    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r12, X.C03B7 r13, X.C03AH r14) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.friends_story.util.Story2TrackExtension.LIZ(java.lang.String, X.03B7, X.03AH):void");
    }
}
