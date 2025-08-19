package com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.notes;

import X.C1025120cfr;
import X.C1655810t56;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedImageView;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StoryMomentNotesPinchPresenter extends MomentSyncPresenter {
    public MomentRoundedImageView n;
    public C1655810t56 o;

    public StoryMomentNotesPinchPresenter() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void U(C1025120cfr itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        this.o = (C1655810t56) getQContext().vmOfFragment(C1655810t56.class, itemFragment);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (MomentRoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dx__res_0x7f0a1da6);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        C1655810t56 c1655810t56 = this.o;
        if (c1655810t56 != null) {
            c1655810t56.H = new ALambdaS860S0100000_29(this, 208);
        }
        C1655810t56 c1655810t562 = this.o;
        if (c1655810t562 != null) {
            c1655810t562.I = new ALambdaS860S0100000_29(this, 209);
        }
    }
}
