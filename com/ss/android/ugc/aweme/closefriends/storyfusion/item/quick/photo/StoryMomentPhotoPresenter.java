package com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.photo;

import X.C1025120cfr;
import X.C1401650mTA;
import X.C1655810t56;
import android.view.View;
import android.view.ViewParent;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.closefriends.feed.utils.MomentResizeUtil;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedImageView;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsBasePhotoPresenter;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class StoryMomentPhotoPresenter extends CloseFriendsBasePhotoPresenter {
    public C1655810t56 p;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsBasePhotoPresenter
    public final float Z() {
        return MomentUtilsInnerKt.LJII();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsBasePhotoPresenter
    public final void f0() {
        ViewParent parent;
        VerticalViewPager verticalViewPagerLJFF = this.d.mFeedContext.feedViewPagerContext().LJFF();
        MomentRoundedImageView momentRoundedImageView = this.n;
        View view = null;
        if (momentRoundedImageView != null) {
            parent = momentRoundedImageView.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view = (View) parent;
        }
        MomentResizeUtil.LJFF(view, verticalViewPagerLJFF, this.a.LJI);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsBasePhotoPresenter
    public final void c0(int i) {
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null) {
            c1401650mTA.Zk1(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void U(C1025120cfr itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        this.p = (C1655810t56) ViewModelProviders.of(itemFragment).get(C1655810t56.class);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsBasePhotoPresenter, com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        C1655810t56 c1655810t56 = this.p;
        if (c1655810t56 != null) {
            c1655810t56.I = new ALambdaS860S0100000_29(this, 210);
        }
        C1655810t56 c1655810t562 = this.p;
        if (c1655810t562 != null) {
            c1655810t562.H = new ALambdaS860S0100000_29(this, 211);
        }
    }
}
