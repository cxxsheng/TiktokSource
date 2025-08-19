package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar;

import X.C1025120cfr;
import X.C1401510mSw;
import X.C968603jl;
import Y.AObjectS166S0100000_29;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.service.security.IMSendMessageLinkUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPageBottomReplyNewStylePresenter extends CloseFriendsBaseBottomReplyPresenter {
    public View n;
    public View o;
    public final AObjectS166S0100000_29 p = new AObjectS166S0100000_29(this, 71);

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void unBind() {
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.CloseFriendsBaseBottomReplyPresenter
    public final int a0() {
        float f;
        int iLIZIZ;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        if (C1401510mSw.LIZ()) {
            f = 96.0f;
        } else {
            f = 84.0f;
        }
        int iDip2Px = (int) UIUtils.dip2Px(fragmentActivityActivity, f);
        FragmentActivity activity = getQContext().activity();
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!DeviceUtils.hasNavBar(activity)) {
            iLIZIZ = (int) UIUtils.dip2Px(activity, 12.0f);
        } else {
            iLIZIZ = MomentUtilsInnerKt.LIZIZ(activity);
        }
        return iDip2Px + iLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        String authorUid;
        C968603jl c968603jl;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null && (c968603jl = this.a.LIZJ) != null) {
            c968603jl.Yk1(c1025120cfr, this.p);
        }
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        View view = this.n;
        if (view != null) {
            IMSendMessageLinkUtils.LIZIZ(view, authorUid);
        }
        View view2 = this.o;
        if (view2 != null) {
            IMSendMessageLinkUtils.LIZIZ(view2, authorUid);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.CloseFriendsBaseBottomReplyPresenter, com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1sq_res_0x7f0ab4b3);
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS913S0100000_29(this, 173));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1so_res_0x7f0ab4b1);
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS913S0100000_29(this, 174));
        }
    }
}
