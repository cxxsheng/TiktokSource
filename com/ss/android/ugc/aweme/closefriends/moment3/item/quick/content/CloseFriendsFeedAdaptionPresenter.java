package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content;

import X.C14HE;
import X.C1658040t8h;
import X.C2248551Css;
import X.C818380Vwn;
import X.C920003bv;
import Y.AObserverS263S0100000_33;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CloseFriendsFeedAdaptionPresenter extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public final Function4<Boolean, String, Object, Function4<? super String, ? super Boolean, ? super Boolean, ? super Integer, Unit>, Unit> f8930m = C2248551Css.LIZIZ.LJIIL(1);
    public Boolean n;

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Integer> doAdaptation;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (doAdaptation = feedItemFragmentVM.getDoAdaptation()) != null) {
            doAdaptation.observe(fragment, new AObserverS263S0100000_33(this, 80));
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        String aid;
        Aweme aweme;
        int i = C14HE.LJIIL;
        W(Boolean.valueOf(C920003bv.LIZ.LJIIIIZZ));
        Function4<Boolean, String, Object, Function4<? super String, ? super Boolean, ? super Boolean, ? super Integer, Unit>, Unit> function4 = this.f8930m;
        Boolean bool = this.n;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        function4.invoke(bool, aid, videoItemParams, new Function4<String, Boolean, Boolean, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsFeedAdaptionPresenter.bind.1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool2, Boolean bool3, Integer num) {
                int iIntValue = num.intValue();
                CloseFriendsFeedAdaptionPresenter.this.V(str, iIntValue);
                return Unit.INSTANCE;
            }
        });
    }

    public final void W(Boolean bool) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int iDip2Px;
        Boolean bool2 = this.n;
        this.n = bool;
        if (!Intrinsics.areEqual(bool2, bool)) {
            EventBusWrapper.post(new C1658040t8h(Intrinsics.areEqual(this.n, Boolean.FALSE)));
            View view = this.b;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rh7)) != null) {
                if (Intrinsics.areEqual(this.n, Boolean.TRUE)) {
                    iDip2Px = 0;
                } else {
                    iDip2Px = (int) UIUtils.dip2Px(getQContext().context(), 58.0f);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, iDip2Px);
            }
        }
    }

    public final void V(String str, int i) {
        String aid;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int iDip2Px;
        Aweme aweme;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && (view = this.b) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rh7)) != null) {
            if (Intrinsics.areEqual(this.n, Boolean.TRUE)) {
                iDip2Px = 0;
            } else {
                iDip2Px = (int) UIUtils.dip2Px(getQContext().context(), 58.0f);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, iDip2Px + i);
        }
    }
}
