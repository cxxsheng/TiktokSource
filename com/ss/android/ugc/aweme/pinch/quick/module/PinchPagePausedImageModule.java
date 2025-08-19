package com.ss.android.ugc.aweme.pinch.quick.module;

import X.C1072620duT;
import X.C1656030t5S;
import X.C21629519e6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pinch.independency.ui.PinchDetailActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PinchPagePausedImageModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PinchPagePausedImageModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1656030t5S();
    }

    public PinchPagePausedImageModule(int i) {
        super(i);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        FragmentActivity activity;
        String aid;
        Aweme awemeY91;
        if (!(qModel instanceof VideoItemParams)) {
            return 8;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        Fragment fragment = videoItemParams.fragment;
        String aid2 = null;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        if ((activity instanceof PinchDetailActivity) && !videoItemParams.LJJJLL() && !C21629519e6.LJJJIL(videoItemParams.getAweme())) {
            IPinchViewModel iPinchViewModelLIZ = C1072620duT.LIZ(videoItemParams.fragment.getActivity(), videoItemParams.getEventType());
            if (iPinchViewModelLIZ != null && (awemeY91 = iPinchViewModelLIZ.y91()) != null) {
                aid = awemeY91.getAid();
            } else {
                aid = null;
            }
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            if (Intrinsics.areEqual(aid, aid2)) {
                return 0;
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d10b5, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
