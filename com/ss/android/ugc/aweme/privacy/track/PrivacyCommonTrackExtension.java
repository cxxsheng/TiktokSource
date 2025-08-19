package com.ss.android.ugc.aweme.privacy.track;

import X.C032P;
import X.C03AH;
import X.C03B7;
import X.C03CW;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PrivacyCommonTrackExtension implements IExtendTrackExtension {
    public static volatile PrivacyCommonTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like", "like_cancel", "post_comment", "click_more_button", "favourite_video", "send_message", "send_message_response", "video_play", "confirm_delete_video"});

    public static PrivacyCommonTrackExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (PrivacyCommonTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PrivacyCommonTrackExtension();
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
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        if (eventName.equals("click_more_button")) {
            C032P c032p = (C032P) contextGetter.get(C032P.class);
            if (c032p == null || (aweme = c032p.LIZ) == null) {
                return;
            }
        } else {
            C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
            if (c03cw == null || (aweme = c03cw.LIZ) == null) {
                return;
            }
        }
        params.LIZJ(PrivacyPermissionService.LIZIZ.LJI(aweme), "privacy_status", false, "default");
    }
}
