package com.ss.android.ugc.aweme.closefriends.feed.component;

import X.C03DM;
import X.C1025120cfr;
import X.C1403060mVR;
import X.C21629519e6;
import X.C968603jl;
import X.C979603lX;
import X.InterfaceC1659530tB6;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledImageView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CloseFriendsFeedComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CloseFriendsFeedComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloseFriendsFeedComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean qJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C21629519e6.LJJJJLL(aweme)) {
            return true;
        }
        MomentUtilsInnerKt.LJIILIIL();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        VisibilityControlledImageView visibilityControlledImageView;
        View view;
        super.onPageSelected(i);
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null && (view = fragmentP.getView()) != null) {
            visibilityControlledImageView = (VisibilityControlledImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_t);
        } else {
            visibilityControlledImageView = null;
        }
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            return;
        }
        if (C21629519e6.LJIJI(currentAweme)) {
            if (visibilityControlledImageView != null) {
                visibilityControlledImageView.LIZ(8, UserPublishActiveness.INVALID_VALUE);
            }
        } else {
            if (visibilityControlledImageView == null) {
                return;
            }
            visibilityControlledImageView.LIZ(-1, UserPublishActiveness.INVALID_VALUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean rq(Aweme aweme) {
        String aid;
        VideoItemParams videoItemParams;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (Intrinsics.areEqual(getEventType(), "close_friends_moment")) {
            if (!C21629519e6.LJJJJLL(aweme) && !C1403060mVR.LIZIZ(aweme)) {
                IFeedViewHolder currentViewHolder = getCurrentViewHolder();
                C1025120cfr c1025120cfr = null;
                if (currentViewHolder != null && (aweme2 = currentViewHolder.getAweme()) != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, aweme.getAid())) {
                    if (currentViewHolder != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null) {
                        c1025120cfr = videoItemParams.feedItemFragment;
                    }
                    C968603jl c968603jlLIZ = C03DM.LIZ(c1025120cfr);
                    if (c968603jlLIZ != null) {
                        c968603jlLIZ.d.setValue(new C979603lX<>("click_pic"));
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return false;
    }
}
