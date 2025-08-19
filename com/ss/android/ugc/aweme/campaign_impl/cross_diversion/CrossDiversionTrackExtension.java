package com.ss.android.ugc.aweme.campaign_impl.cross_diversion;

import X.C032S;
import X.C03B7;
import X.InterfaceC964403j5;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CrossDiversionTrackExtension extends C032S {
    public static volatile CrossDiversionTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsJVMKt.setOf("video_play");

    public static CrossDiversionTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (CrossDiversionTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CrossDiversionTrackExtension();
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

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        ConcurrentHashMap<String, InterfaceC964403j5> concurrentHashMap = CrossDiversionManager.LJIIJ;
        if (!concurrentHashMap.isEmpty()) {
            Iterator<Map.Entry<String, InterfaceC964403j5>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().LIZJ(params, aweme);
            }
        }
    }
}
