package com.ss.android.ugc.aweme.forward.track;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ForwardAtTrackExtension extends C032S {
    public static volatile ForwardAtTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "like", "post_comment"});

    public static ForwardAtTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (ForwardAtTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ForwardAtTrackExtension();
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
        String str2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        List<TextExtraStruct> textExtra = aweme.getTextExtra();
        if (textExtra != null) {
            Iterator<T> it = textExtra.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((TextExtraStruct) next).getType() == 0) {
                    if (next != null) {
                        str2 = ProfileManager.VERSION;
                    }
                }
            }
            str2 = "0";
        } else {
            str2 = "0";
        }
        C1068800doJ.LIZ(params, "is_caption_at", str2, InterfaceC1992507kW.LIZ);
    }
}
