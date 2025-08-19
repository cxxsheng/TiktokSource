package com.ss.android.ugc.aweme.longvideo.presenter;

import X.AbstractC2293708s0;
import X.AnonymousClass0944;
import X.C2145808Mb;
import X.C2314008vH;
import Y.ACListenerS4S0300000_2;
import Y.ADListenerS698S0100000_4;
import Y.AObserverS238S0100000_4;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.modules.videoInfo.panel.LongVideoEpisodeDialogPanel;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongVideoFeedSelectEpisodePresenter extends AbstractC2293708s0 {
    public BottomSheetDialogFragment b;

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Dialog dialog;
        BottomSheetDialogFragment bottomSheetDialogFragment;
        super.onUnBind();
        BottomSheetDialogFragment bottomSheetDialogFragment2 = this.b;
        if (bottomSheetDialogFragment2 != null && (dialog = bottomSheetDialogFragment2.getDialog()) != null && dialog.isShowing() && (bottomSheetDialogFragment = this.b) != null) {
            bottomSheetDialogFragment.dismissAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        if (fragment != null) {
            ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).b.observe(fragment, new AObserverS238S0100000_4(this, 63));
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
    public final void bind(VideoItemParams videoItemParams) {
        TextView textView;
        LVideoBriefStruct lVideoBriefStruct;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        AlbumInfoStruct albumInfoStruct = null;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null) {
            albumInfoStruct = lVideoBriefStruct.albumInfo;
        }
        String strLJFF = C2314008vH.LJFF(albumInfoStruct);
        if (strLJFF.length() <= 0) {
            strLJFF = "集";
        }
        View view = getView();
        if ((view instanceof DuxTextView) && (textView = (TextView) view) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 36873);
            sb.append(strLJFF);
            textView.setText(StringBuilderCache.release(sb));
        }
        View view2 = getView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS4S0300000_2(view2, this, videoItemParams, 116));
    }

    public final void V(final AnonymousClass0944 anonymousClass0944, final VideoItemParams videoItemParams, FragmentManager fragmentManager) {
        final LongVideoEpisodeDialogPanel longVideoEpisodeDialogPanel;
        BottomSheetDialogFragment bottomSheetDialogFragment = (BottomSheetDialogFragment) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(new ALambdaS279S0300000_4(anonymousClass0944, videoItemParams, this, 8), new ALambdaS279S0300000_4(anonymousClass0944, videoItemParams, this, 9));
        this.b = bottomSheetDialogFragment;
        if ((bottomSheetDialogFragment instanceof LongVideoEpisodeDialogPanel) && (longVideoEpisodeDialogPanel = (LongVideoEpisodeDialogPanel) bottomSheetDialogFragment) != null) {
            longVideoEpisodeDialogPanel.setOnDismissListener(new ADListenerS698S0100000_4(videoItemParams, 6));
            longVideoEpisodeDialogPanel.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.08vK
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    LongVideoEpisodeDialogPanel longVideoEpisodeDialogPanel2 = longVideoEpisodeDialogPanel;
                    List<EpisodeInfoStructNew> list = anonymousClass0944.b;
                    Aweme aweme = videoItemParams.getAweme();
                    Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                    longVideoEpisodeDialogPanel2.scrollToSelectItem(list, aweme);
                }
            });
            if (!C2145808Mb.LIZ(videoItemParams.feedItemFragment).g) {
                longVideoEpisodeDialogPanel.show(fragmentManager);
                C2145808Mb.LIZ(videoItemParams.feedItemFragment).g = true;
            }
        }
    }
}
