package com.ss.android.ugc.aweme.share.business;

import X.C03AH;
import X.C03B7;
import X.C03CW;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareTrackExtension implements IExtendTrackExtension {
    public static volatile ShareTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsJVMKt.setOf("video_play");

    public static ShareTrackExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (ShareTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ShareTrackExtension();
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
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
        if (c03cw != null && (aweme = c03cw.LIZ) != null) {
            AwemeControl awemeControl = aweme.getAwemeControl();
            String string = null;
            if (awemeControl != null) {
                boolValueOf = Boolean.valueOf(awemeControl.canShare());
            } else {
                boolValueOf = null;
            }
            params.LIZJ(boolValueOf, "can_share", false, "default");
            AwemeStatistics statistics = aweme.getStatistics();
            if (statistics != null) {
                string = Long.valueOf(statistics.getShareCount()).toString();
            }
            params.LIZJ(string, "share_count", false, "default");
        }
    }
}
