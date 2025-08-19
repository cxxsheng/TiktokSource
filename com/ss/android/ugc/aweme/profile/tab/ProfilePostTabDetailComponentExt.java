package com.ss.android.ugc.aweme.profile.tab;

import X.C3123012w;
import X.C564430LyA;
import X.C566690M4i;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentGroup;
import com.ss.android.ugc.aweme.profile.experiment.PreloadPostLocateExp;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocatePreLoadKevaUtil;
import com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam;

/* loaded from: classes6.dex */
public final class ProfilePostTabDetailComponentExt extends DetailFeedComponentExtension<ProfileDetailParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public DetailFeedComponentGroup<ProfileDetailParam> createDetailFeedComponent() {
        DetailFeedComponentGroup<ProfileDetailParam> detailFeedComponentGroup = new DetailFeedComponentGroup<>(getDetailFeedContext());
        if (C3123012w.LIZ) {
            detailFeedComponentGroup.addComponent(new C564430LyA(detailFeedComponentGroup.getDetailFeedContext()));
        }
        if (PostLocatePreLoadKevaUtil.LIZ() && PreloadPostLocateExp.LIZ()) {
            detailFeedComponentGroup.addComponent(new C566690M4i(detailFeedComponentGroup.getDetailFeedContext()));
        }
        return detailFeedComponentGroup;
    }
}
