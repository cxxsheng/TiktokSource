package com.ss.android.ugc.aweme.interaction.api.mentionfeed;

import X.C412990G1e;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class MentionFeedServiceDefault implements IMentionFeedService {
    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LIZJ(Context context, Bundle bundle, String uid, String secUid, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LIZLLL(String str, String str2) {
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LJ(FragmentActivity context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LJFF(Context context, Bundle bundle, String aid, User fromUser, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(fromUser, "fromUser");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LJI(Integer num, Integer num2, C412990G1e c412990G1e) {
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LJII(FragmentActivity context, Bundle bundle, String aid, User fromUser, String cid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(fromUser, "fromUser");
        Intrinsics.checkNotNullParameter(cid, "cid");
    }
}
