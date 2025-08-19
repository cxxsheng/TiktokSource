package com.ss.android.ugc.aweme.longvideo.modules.vertical.below;

import Y.ACListenerS18S0200000_4;
import android.animation.Animator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongVideoFeedVerticalTitleModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongVideoFeedVerticalTitleModule";
    }

    public LongVideoFeedVerticalTitleModule() {
        super(R.id.p_e);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbsLVFeedPresenter() { // from class: X.08rx
            public LottieAnimationView b;

            @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
                LottieAnimationView lottieAnimationView = this.b;
                if (lottieAnimationView != null) {
                    lottieAnimationView.cancelAnimation();
                }
            }

            @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
            public final void bind(VideoItemParams videoItemParams) {
                LVideoBriefStruct lVideoBriefStruct;
                Integer numValueOf;
                int i;
                boolean z;
                String str;
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Query queryFind = getQuery().find(R.id.p_g);
                Aweme aweme = videoItemParams.getAweme();
                Integer num = null;
                String strRelease = "";
                if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null) {
                    AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
                    if (albumInfoStruct != null && (str = albumInfoStruct.title) != null) {
                        strRelease = str;
                    }
                    String strLJFF = C2314008vH.LJFF(albumInfoStruct);
                    EpisodeInfoStructNew episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
                    if (episodeInfoStructNew != null) {
                        numValueOf = Integer.valueOf(episodeInfoStructNew.seq);
                    } else {
                        numValueOf = null;
                    }
                    AlbumInfoStruct albumInfoStruct2 = lVideoBriefStruct.albumInfo;
                    if (albumInfoStruct2 != null) {
                        i = albumInfoStruct2.seqsCount;
                        List<Integer> list = albumInfoStruct2.typeList;
                        if (list != null) {
                            num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                        }
                    } else {
                        i = 0;
                    }
                    if (C0G0D.LJI(num) > 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i > 1 && z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append(" 第");
                        sb.append(numValueOf);
                        sb.append(strLJFF);
                        strRelease = StringBuilderCache.release(sb);
                    }
                }
                queryFind.text(strRelease);
                View view = getQuery().find(R.id.p_g).view();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(view, videoItemParams, 235));
                if (this.videoItemParams.isFeedLongVideoCardInLandscape) {
                    LottieAnimationView lottieAnimationView = this.b;
                    if (lottieAnimationView != null) {
                        lottieAnimationView.cancelAnimation();
                        return;
                    }
                    return;
                }
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) getQuery().find(R.id.p_f).view();
                this.b = lottieAnimationView2;
                if (lottieAnimationView2 == null) {
                    return;
                }
                if (lottieAnimationView2.isAnimating()) {
                    lottieAnimationView2.cancelAnimation();
                }
                lottieAnimationView2.setImageAssetsFolder("feed_share");
                lottieAnimationView2.setAnimation("feed_share/feed_share_wave_lottie.json");
                LottieAnimationView lottieAnimationView3 = this.b;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.setAlpha(0.6f);
                }
                lottieAnimationView2.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.08ry
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }
                });
                lottieAnimationView2.setFrame(0);
                lottieAnimationView2.setRepeatCount(UserPublishActiveness.INVALID_VALUE);
                lottieAnimationView2.playAnimation();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2c8a, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
