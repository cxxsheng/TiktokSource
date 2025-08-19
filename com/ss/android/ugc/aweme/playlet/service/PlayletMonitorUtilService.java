package com.ss.android.ugc.aweme.playlet.service;

import X.C1695090u6S;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletMonitorUtilService implements IPlayletMonitorUtilService {
    public static volatile PlayletMonitorUtilService LIZ;

    public static PlayletMonitorUtilService LIZLLL() {
        if (LIZ == null) {
            synchronized (PlayletMonitorUtilService.class) {
                if (LIZ == null) {
                    LIZ = new PlayletMonitorUtilService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletMonitorUtilService
    public final void LIZIZ(Aweme aweme, Map map) {
        C1695090u6S.LIZIZ("general_search", aweme, map);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletMonitorUtilService
    public final void LIZ(String str, Aweme aweme, Map map) {
        C1695090u6S.LJ(str, aweme, map);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletMonitorUtilService
    public final void LIZJ(String str, String str2, String str3, String str4, String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str4);
        eventMapBuilderNewBuilder.appendParam("previous_page", str3);
        eventMapBuilderNewBuilder.appendParam("playlet_id", str);
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        eventMapBuilderNewBuilder.appendParam("platform", channel);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_playlet", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "sharePlayletToOutside", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
