package com.ss.android.ugc.aweme.feed.trackextension;

import X.C03AH;
import X.C03B7;
import X.C1068800doJ;
import X.C1690690tzM;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import java.util.Arrays;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PlayDurationTrackExtension implements IExtendTrackExtension {
    public static volatile PlayDurationTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"enter_personal_detail", "like", "like_cancel", "favourite_video", "cancel_favourite_video", "click_more_button", "follow", "follow_cancel", "click_comment_button", "post_comment"});

    public static PlayDurationTrackExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (PlayDurationTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PlayDurationTrackExtension();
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
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        int i = 0;
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration() > 0) {
            String str = String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf((((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 1.0f) / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            C1068800doJ.LIZ(params, "percent", str, InterfaceC1992507kW.LIZ);
        }
        C1068800doJ.LIZ(params, "percent_duration", String.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition()), InterfaceC1992507kW.LIZ);
        if (TextUtils.equals(eventName, "click_more_button")) {
            if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIILJJIL() > 0) {
                i = 1;
            }
            C1068800doJ.LIZ(params, "is_finish", String.valueOf(i), InterfaceC1992507kW.LIZ);
        }
    }
}
