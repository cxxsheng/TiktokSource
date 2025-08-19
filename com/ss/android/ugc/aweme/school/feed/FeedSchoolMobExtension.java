package com.ss.android.ugc.aweme.school.feed;

import X.C032S;
import X.C03B7;
import X.C2025607pr;
import X.C2025707ps;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedSchoolMobExtension extends C032S {
    public static volatile FeedSchoolMobExtension LIZ;

    public static FeedSchoolMobExtension LJ() {
        if (LIZ == null) {
            synchronized (FeedSchoolMobExtension.class) {
                if (LIZ == null) {
                    LIZ = new FeedSchoolMobExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return Intrinsics.areEqual(eventName, "enter_personal_detail");
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (Intrinsics.areEqual(eventName, "enter_personal_detail")) {
            SchoolService schoolService = SchoolService.INSTANCE;
            params.LIZJ(Integer.valueOf(schoolService.LJIILIIL()), "school_tag_type", false, "default");
            C2025607pr c2025607pr = new C2025607pr();
            c2025607pr.LIZIZ = str;
            schoolService.LJ(aweme, new C2025707ps(c2025607pr), new ALambdaS938S0100000_1(params, 24));
        }
    }
}
