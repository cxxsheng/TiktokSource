package com.ss.android.ugc.aweme.inspire.detail.extension;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam;

/* loaded from: classes6.dex */
public final class RecordInspireDetailAnimExtension extends DetailFeedAnimExtension<RecordInspireDetailFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customExitingAnim() {
        getActivity().overridePendingTransition(0, R.anim.__res_0x7f0101d8);
        return true;
    }
}
