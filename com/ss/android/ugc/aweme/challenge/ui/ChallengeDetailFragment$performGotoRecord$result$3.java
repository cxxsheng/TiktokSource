package com.ss.android.ugc.aweme.challenge.ui;

import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public /* synthetic */ class ChallengeDetailFragment$performGotoRecord$result$3 extends FunctionReferenceImpl implements Function0<Bundle> {
    public ChallengeDetailFragment$performGotoRecord$result$3(Object obj) {
        super(0, obj, ChallengeDetailFragment.class, "createCusSameBundle", "createCusSameBundle()Landroid/os/Bundle;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Bundle invoke() {
        ChallengeDetailFragment challengeDetailFragment = (ChallengeDetailFragment) this.receiver;
        challengeDetailFragment.getClass();
        Bundle bundle = new Bundle();
        ChallengeDetailParam challengeDetailParam = challengeDetailFragment.o;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam = null;
        }
        bundle.putString("last_group_id", challengeDetailParam.getAwemeId());
        Challenge challenge = challengeDetailFragment.s;
        if (challenge != null && challenge.isCommerce()) {
            int activityVideoType = challengeDetailFragment.BV().b.getActivityVideoType();
            String activityExtraJsonStr = challengeDetailFragment.BV().b.getActivityExtraJsonStr();
            if (activityVideoType > 0 && !TextUtils.isEmpty(activityExtraJsonStr)) {
                bundle.putInt("activity_video_type", activityVideoType);
                bundle.putString("activity_extra_json", activityExtraJsonStr);
            }
        }
        return bundle;
    }
}
