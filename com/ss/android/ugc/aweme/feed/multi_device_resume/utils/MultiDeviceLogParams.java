package com.ss.android.ugc.aweme.feed.multi_device_resume.utils;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.C1679480thH;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MultiDeviceLogParams extends C032S {
    public static boolean LIZIZ;
    public static volatile MultiDeviceLogParams LIZJ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time"});

    public static MultiDeviceLogParams LJ() {
        if (LIZJ == null) {
            synchronized (MultiDeviceLogParams.class) {
                if (LIZJ == null) {
                    LIZJ = new MultiDeviceLogParams();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (C1679480thH.LIZ) {
            C1068800doJ.LIZ(params, "url_source", "app_continued", InterfaceC1992507kW.LIZ);
        }
    }
}
