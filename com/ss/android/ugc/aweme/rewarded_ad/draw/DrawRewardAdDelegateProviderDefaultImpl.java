package com.ss.android.ugc.aweme.rewarded_ad.draw;

import X.C19OA;
import X.C19OM;
import X.C19OP;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.draw.api.IDrawRewardAdDelegateProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DrawRewardAdDelegateProviderDefaultImpl implements IDrawRewardAdDelegateProvider {
    public static volatile DrawRewardAdDelegateProviderDefaultImpl LIZ;

    public static DrawRewardAdDelegateProviderDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (DrawRewardAdDelegateProviderDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new DrawRewardAdDelegateProviderDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.draw.api.IDrawRewardAdDelegateProvider
    public final C19OA create(FragmentActivity activity, List<Aweme> awemelist, C19OP c19op, C19OM rewardCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(awemelist, "awemelist");
        Intrinsics.checkNotNullParameter(rewardCallback, "rewardCallback");
        return null;
    }
}
