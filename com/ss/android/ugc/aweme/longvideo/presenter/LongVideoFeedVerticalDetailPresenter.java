package com.ss.android.ugc.aweme.longvideo.presenter;

import X.AbstractC2293708s0;
import X.C2297908sg;
import X.InterfaceC1659530tB6;
import Y.ACListenerS4S0300000_2;
import Y.AObserverS238S0100000_4;
import android.app.Dialog;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideo.vm.LongVideoFeedItemFragmentVM;
import com.ss.android.ugc.aweme.modules.videoInfo.meta.LongVideoDetailInfoDialog;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes45.dex */
public final class LongVideoFeedVerticalDetailPresenter extends AbstractC2293708s0 {
    public LongVideoDetailInfoDialog b;

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Dialog dialog;
        LongVideoDetailInfoDialog longVideoDetailInfoDialog;
        super.onUnBind();
        LongVideoDetailInfoDialog longVideoDetailInfoDialog2 = this.b;
        if (longVideoDetailInfoDialog2 != null && (dialog = longVideoDetailInfoDialog2.getDialog()) != null && dialog.isShowing() && (longVideoDetailInfoDialog = this.b) != null) {
            longVideoDetailInfoDialog.dismissAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        View view = getView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0300000_2(view, this, videoItemParams, 117));
    }

    public final void V(VideoItemParams videoItemParams) {
        if (!NetworkUtils.isNetworkAvailable(getQContext().context())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(QPresenterKt.getContext(this), R.string.__res_0x7f117533, 0));
        } else {
            BuildersKt__Builders_commonKt.launch$default(QPresenterKt.LIZ(this), null, null, new LongVideoFeedVerticalDetailPresenter$openDetailDialog$1$1(this, videoItemParams, getQContext().activity().getSupportFragmentManager(), null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        String aid;
        QLiveData qLiveData;
        super.observeVM(fragment);
        if (fragment != null) {
            ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).b.observe(fragment, new AObserverS238S0100000_4(this, 64));
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
                Aweme aweme = videoItemParams.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                LongVideoFeedItemFragmentVM longVideoFeedItemFragmentVMLIZIZ = C2297908sg.LIZIZ(interfaceC1659530tB6, aid);
                if (longVideoFeedItemFragmentVMLIZIZ != null && (qLiveData = (QLiveData) longVideoFeedItemFragmentVMLIZIZ.h.getValue()) != null) {
                    qLiveData.observe(fragment, new AObserverS238S0100000_4(this, 65));
                }
            }
        }
    }
}
