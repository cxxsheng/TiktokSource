package com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.ext;

import X.C1318760kJT;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StoryMomentToProfilePresenter extends MomentSyncPresenter {
    public C1318760kJT n;
    public final Lazy o;

    public StoryMomentToProfilePresenter() {
        super(0);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 205));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        this.n = videoItemParams.mDataCenter;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1318760kJT c1318760kJT = this.n;
        if (c1318760kJT != null) {
            c1318760kJT.al1("to_profile", (Observer) this.o.getValue(), false);
        }
    }
}
