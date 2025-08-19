package com.ss.android.ugc.aweme.pinch.track;

import X.C032S;
import X.C03AH;
import X.C03B7;
import X.C1068800doJ;
import X.C1072670duY;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PinchTrackExtension extends C032S {
    public static volatile PinchTrackExtension LIZJ;
    public final String LIZ = "change_speed_mode";
    public final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_pause", "video_play_pause", "video_play", "video_play_finish", "play_time", "click_video_play", "change_speed_mode"});

    public static PinchTrackExtension LJ() {
        if (LIZJ == null) {
            synchronized (PinchTrackExtension.class) {
                if (LIZJ == null) {
                    LIZJ = new PinchTrackExtension();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        C1072670duY c1072670duY;
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        if (!Intrinsics.areEqual(this.LIZ, eventName) || (c1072670duY = (C1072670duY) contextGetter.get(C1072670duY.class)) == null) {
            return;
        }
        if (FeedPinchService.INSTANCE.isPinchStableView(c1072670duY.LIZ, c1072670duY.LIZIZ)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1068800doJ.LIZ(params, "pinch_zoom", str, InterfaceC1992507kW.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f2  */
    @Override // X.C032S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r21, X.C03B7 r22, com.ss.android.ugc.aweme.feed.model.Aweme r23, java.lang.String r24, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r25) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.track.PinchTrackExtension.LIZLLL(java.lang.String, X.03B7, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }
}
