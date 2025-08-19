package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route;

import X.AnonymousClass1463;
import X.C2226908hE;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route.MLSmallCardDetailAnim;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class MLSmallCardDetailAnim extends DetailFeedAnimExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customScaleExitTransition() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customEnteringAnim() {
        AnonymousClass1463 anonymousClass1463;
        final FrameLayout frameLayoutC0;
        String urlKey;
        UrlModel originCover;
        Video video;
        UrlModel originCover2;
        KeyEventDispatcher.Component activity = getActivity();
        List<String> urlList = null;
        if (activity instanceof AnonymousClass1463) {
            anonymousClass1463 = (AnonymousClass1463) activity;
        } else {
            anonymousClass1463 = null;
        }
        if (anonymousClass1463 == null || (frameLayoutC0 = anonymousClass1463.C0()) == null) {
            return false;
        }
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.__res_0x7f0d2611, frameLayoutC0);
        final Aweme awemeById = AwemeService.LJIJI().getAwemeById(getFeedParam().getAid());
        final CoverImageView coverImageView = (CoverImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rgk);
        if (awemeById != null && (video = awemeById.getVideo()) != null && (originCover2 = video.getOriginCover()) != null) {
            urlKey = originCover2.getUrlKey();
        } else {
            urlKey = null;
            if (awemeById != null) {
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(urlKey, urlList));
            lightenImageRequestBuilderLoad.callerId("VideoViewHolder");
            lightenImageRequestBuilderLoad.into(coverImageView);
            lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.ConstBGInverse));
            lightenImageRequestBuilderLoad.display();
            TimonTransmit.android_view_View_post(frameLayoutC0, new Runnable() { // from class: X.0Lk0
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v10, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
                @Override // java.lang.Runnable
                public final void run() {
                    View viewFindViewById = this.a.getActivity().findViewById(R.id.viewpager);
                    if (viewFindViewById != null) {
                        FrameLayout frameLayout = frameLayoutC0;
                        MLSmallCardDetailAnim mLSmallCardDetailAnim = this.a;
                        Aweme aweme = awemeById;
                        CoverImageView coverImageView2 = coverImageView;
                        int iLJIIJJI = C14HE.LJIIJJI();
                        C14HE c14he = C920003bv.LIZ;
                        FragmentActivity activity2 = mLSmallCardDetailAnim.getActivity();
                        c14he.getClass();
                        UIUtils.updateLayoutMargin(frameLayout, 0, iLJIIJJI, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIIZ(activity2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        if (LongerVideoSizeUtils.isHorizontal(aweme)) {
                            new C20279914Gs().LJIJJLI(mLSmallCardDetailAnim.getActivity(), aweme, coverImageView2, viewFindViewById.getHeight(), 0, mLSmallCardDetailAnim.getFeedParam().getEventType());
                        }
                    }
                    ViewExtensionsKt.LJIIIIZZ(frameLayoutC0);
                }
            });
            return false;
        }
        Video video2 = awemeById.getVideo();
        if (video2 != null && (originCover = video2.getOriginCover()) != null) {
            urlList = originCover.getUrlList();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new C2226908hE(urlKey, urlList));
        lightenImageRequestBuilderLoad2.callerId("VideoViewHolder");
        lightenImageRequestBuilderLoad2.into(coverImageView);
        lightenImageRequestBuilderLoad2.LJIIZILJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.ConstBGInverse));
        lightenImageRequestBuilderLoad2.display();
        TimonTransmit.android_view_View_post(frameLayoutC0, new Runnable() { // from class: X.0Lk0
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v10, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
            @Override // java.lang.Runnable
            public final void run() {
                View viewFindViewById = this.a.getActivity().findViewById(R.id.viewpager);
                if (viewFindViewById != null) {
                    FrameLayout frameLayout = frameLayoutC0;
                    MLSmallCardDetailAnim mLSmallCardDetailAnim = this.a;
                    Aweme aweme = awemeById;
                    CoverImageView coverImageView2 = coverImageView;
                    int iLJIIJJI = C14HE.LJIIJJI();
                    C14HE c14he = C920003bv.LIZ;
                    FragmentActivity activity2 = mLSmallCardDetailAnim.getActivity();
                    c14he.getClass();
                    UIUtils.updateLayoutMargin(frameLayout, 0, iLJIIJJI, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIIZ(activity2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    if (LongerVideoSizeUtils.isHorizontal(aweme)) {
                        new C20279914Gs().LJIJJLI(mLSmallCardDetailAnim.getActivity(), aweme, coverImageView2, viewFindViewById.getHeight(), 0, mLSmallCardDetailAnim.getFeedParam().getEventType());
                    }
                }
                ViewExtensionsKt.LJIIIIZZ(frameLayoutC0);
            }
        });
        return false;
    }
}
