package com.ss.android.ugc.aweme.feedliveshare.api.service;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DefaultMobService implements IMobService {
    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService
    public final String LIZ(Activity activity) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService
    public final void LIZIZ(String enterFrom, String anchorId, String str, String roomId, String privacyStatus, String str2, String str3, String str4, String str5, Integer num, Long l) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(privacyStatus, "privacyStatus");
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService
    public final void LIZJ(Long l, String str, String str2, Long l2, Long l3, String str3, String str4, String str5, String str6) {
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService
    public final FeedLiveShareParams LIZLLL(Fragment fragment) {
        return new FeedLiveShareParams();
    }
}
