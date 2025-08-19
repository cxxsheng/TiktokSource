package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar;

import X.InterfaceC1400690mRc;
import X.InterfaceC1401270mSY;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CloseFriendsFeedBottomSharePresenter extends MomentSyncPresenter {
    public View n;
    public final boolean o;

    public CloseFriendsFeedBottomSharePresenter() {
        super(0);
        this.o = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJLZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mn4);
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS913S0100000_29(this, 167));
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        float f;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        View view = this.n;
        if (view != null) {
            InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
            if (!(interfaceC1400690mRc instanceof InterfaceC1401270mSY)) {
                interfaceC1400690mRc = null;
            }
            InterfaceC1401270mSY interfaceC1401270mSY = (InterfaceC1401270mSY) interfaceC1400690mRc;
            if (interfaceC1401270mSY != null && interfaceC1401270mSY.LJIIIIZZ()) {
                f = 1.0f;
            } else {
                f = 0.3f;
            }
            view.setAlpha(f);
        }
    }
}
