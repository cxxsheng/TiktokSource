package com.ss.android.ugc.aweme.longvideoplus.feed.utils;

import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LongVideoFromGroupIdEventExtension implements IExtendTrackExtension {
    public static volatile LongVideoFromGroupIdEventExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time", "like", "follow", "dislike", "favourite_video", "click_comment_button", "share_video", "post_comment"});

    public static LongVideoFromGroupIdEventExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (LongVideoFromGroupIdEventExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LongVideoFromGroupIdEventExtension();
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033 A[PHI: r2
      0x0033: PHI (r2v4 com.ss.android.ugc.aweme.feed.model.Aweme) = (r2v0 com.ss.android.ugc.aweme.feed.model.Aweme), (r2v5 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:11:0x0031, B:7:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043 A[PHI: r2
      0x0043: PHI (r2v1 com.ss.android.ugc.aweme.feed.model.Aweme) = 
      (r2v0 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r2v4 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r2v4 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r2v4 com.ss.android.ugc.aweme.feed.model.Aweme)
     binds: [B:11:0x0031, B:13:0x0035, B:15:0x003b, B:17:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r5, X.C03B7 r6, X.C03AH r7) {
        /*
            r4 = this;
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "contextGetter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Class<X.0a9Y> r0 = X.C928210a9Y.class
            com.bytedance.ies.ugc.aweme.track.chain.ITrackContext r1 = r7.get(r0)
            X.0a9Y r1 = (X.C928210a9Y) r1
            java.lang.Class<X.03CW> r0 = X.C03CW.class
            com.bytedance.ies.ugc.aweme.track.chain.ITrackContext r3 = r7.get(r0)
            X.03CW r3 = (X.C03CW) r3
            if (r1 == 0) goto L2b
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r1.LIZ
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getAweme()
            if (r2 != 0) goto L33
        L2b:
            if (r3 == 0) goto L62
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r3.LIZ
            if (r2 == 0) goto L62
            if (r1 == 0) goto L43
        L33:
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r1.LIZ
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.getVideoItemParams()
            if (r0 == 0) goto L43
            java.lang.String r1 = r0.getEventType()
            if (r1 != 0) goto L4a
        L43:
            if (r3 == 0) goto L49
            java.lang.String r1 = r3.LIZIZ
            if (r1 != 0) goto L4a
        L49:
            return
        L4a:
            boolean r0 = r2.isCopyRightLongVideo()
            if (r0 != 0) goto L51
            return
        L51:
            com.ss.android.ugc.aweme.playlet.mob.MobTracker r0 = com.ss.android.ugc.aweme.playlet.mob.MobTracker.INSTANCE
            java.lang.String r3 = X.C1301740js1.LIZ(r0, r1, r2)
            if (r3 == 0) goto L61
            java.lang.String r2 = "from_group_id"
            r1 = 0
            java.lang.String r0 = "default"
            r6.LIZJ(r3, r2, r1, r0)
        L61:
            return
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideoplus.feed.utils.LongVideoFromGroupIdEventExtension.LIZ(java.lang.String, X.03B7, X.03AH):void");
    }
}
