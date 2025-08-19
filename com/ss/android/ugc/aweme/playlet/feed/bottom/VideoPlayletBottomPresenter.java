package com.ss.android.ugc.aweme.playlet.feed.bottom;

import X.C1025120cfr;
import X.C1298800jnH;
import X.C1696090u84;
import X.C1696230u8I;
import X.C1696930u9Q;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV5;
import com.ss.android.ugc.aweme.feed.lynx.bottom.BaseLynxBottomPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playlet.videodetail.enter.PlayletBottomBarEnterOptExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;

/* loaded from: classes28.dex */
public final class VideoPlayletBottomPresenter extends BaseLynxBottomPresenter<PlayletRawData> {
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 941));
    public int v = UserPublishActiveness.INVALID_VALUE;
    public boolean w;

    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.BaseLynxBottomPresenter
    public final void LJJJJJL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.BaseLynxBottomPresenter
    public final String LJJJI() {
        return BottomBarName.PLAYLET.getNameValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.BaseLynxBottomPresenter
    public final void LJJJ() {
        FragmentActivity fragmentActivity;
        Context context = getView().getContext();
        String aid = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            QArchLiveData<String> playletBarClickLiveData = ((FeedItemFragmentVM) ViewModelProviders.of(fragmentActivity).get(FeedItemFragmentVM.class)).getPlayletBarClickLiveData();
            Aweme aweme = this.g;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            playletBarClickLiveData.setValue(aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.BaseLynxBottomPresenter
    public final Bundle LJJJIL() {
        Lazy lazy = SeriesLynxBarAsyncLoadExperiment.LIZ;
        if (((Boolean) SeriesLynxBarAsyncLoadExperiment.LIZ.getValue()).booleanValue()) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("render_temp_in_main", false);
            bundle.putBoolean("read_res_info_in_main", false);
            return bundle;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.BaseLynxBottomPresenter
    public final void LJJJJIZL() {
        String eventType;
        Aweme aweme;
        VideoItemParams videoItemParams;
        String seriesId;
        VideoItemParams videoItemParams2;
        VideoItemParams videoItemParams3 = this.i;
        String eventType2 = null;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        } else {
            eventType = null;
        }
        if (TextUtils.equals(eventType, "general_search")) {
            if ((getView().getContext() instanceof DetailActivity) && PlayletBottomBarEnterOptExperiment.LIZ() && (videoItemParams2 = this.i) != null) {
                C1696930u9Q.LIZJ(videoItemParams2);
            }
        } else {
            if (PlayletBottomBarEnterOptExperiment.LIZ() && (videoItemParams = this.i) != null) {
                C1696930u9Q.LIZJ(videoItemParams);
            }
            VideoItemParams videoItemParams4 = this.i;
            if (videoItemParams4 != null && (aweme = videoItemParams4.getAweme()) != null && aweme.grantByStrategyConfig != null) {
                C1696090u84.LIZ = aweme;
            }
        }
        Aweme aweme2 = this.g;
        if (aweme2 != null) {
            seriesId = aweme2.getSeriesId();
        } else {
            seriesId = null;
        }
        C1696230u8I c1696230u8ILIZ = C1298800jnH.LIZ(seriesId, "series_play_page");
        VideoItemParams videoItemParams5 = this.i;
        if (videoItemParams5 != null) {
            eventType2 = videoItemParams5.getEventType();
        }
        c1696230u8ILIZ.LJIIJJI(UGCMonitor.TYPE_VIDEO, eventType2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.BaseLynxBottomPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJJJ() {
        /*
            r7 = this;
            java.lang.String r0 = X.C244100qC.LIZ
            java.lang.String r0 = X.C244100qC.LIZ
            r6 = 0
            r3 = 0
            r4 = 1
            if (r0 == 0) goto La5
            int r1 = r0.length()
            if (r1 <= 0) goto La5
        Lf:
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r2 = r0.buildUpon()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.i
            if (r0 == 0) goto La2
            java.lang.String r0 = r0.getEventType()
        L1f:
            java.lang.String r5 = "homepage_playlet_stream"
            boolean r0 = android.text.TextUtils.equals(r0, r5)
            if (r0 != 0) goto L37
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.i
            if (r0 == 0) goto La0
            java.lang.String r1 = r0.getEventType()
        L2f:
            java.lang.String r0 = "playlet_center_page_stream"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L94
        L37:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.i
            if (r0 == 0) goto L46
            java.lang.String r1 = r0.getEventType()
            if (r1 != 0) goto L48
        L46:
            java.lang.String r1 = ""
        L48:
            java.lang.String r0 = "first_page"
            r4.put(r0, r1)
            java.lang.String r1 = "entrance"
            java.lang.String r0 = "playlet_bottom_bar"
            r4.put(r1, r0)
            java.lang.String r1 = "sub_enter_method"
            java.lang.String r0 = "feed"
            r4.put(r1, r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.i
            if (r0 == 0) goto L63
            java.lang.String r3 = r0.getEventType()
        L63:
            boolean r0 = android.text.TextUtils.equals(r3, r5)
            if (r0 == 0) goto L87
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r0 == 0) goto L9e
            int r1 = r0.getTabCount()
        L73:
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r0 == 0) goto L7d
            int r6 = r0.getTabPosition(r5)
        L7d:
            int r1 = r1 - r6
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r0 = "rank_num"
            r4.put(r0, r1)
        L87:
            com.google.gson.Gson r0 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.String r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r4)
            java.lang.String r0 = "log_extra"
            r2.appendQueryParameter(r0, r1)
        L94:
            java.lang.String r1 = r2.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L9e:
            r1 = 0
            goto L73
        La0:
            r1 = r3
            goto L2f
        La2:
            r0 = r3
            goto L1f
        La5:
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            java.lang.String r0 = "aweme://lynxview/?channel=fe_lynx_playlet_bar&bundle=template.js&dynamic=1&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fies%2Fdouyin%2Ffe_lynx_playlet_bar%2Ffe_lynx_playlet_bar%2Ftemplate.js&ab_params=video_single_card_layout_adjust_style,search_ui_quality_upgrade,search_ui_quality_native_card,enable_hot_spot_media_toutiao_article&loader_name=forest&forest_download_engine=downloader"
            r1.value = r0
            r2.setHasMatched(r4)
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto Lcc
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            java.lang.String r0 = "aweme://lynxview/?channel=fe_lynx_playlet_bar&bundle=template.js&dynamic=1"
            r1.value = r0
        Lcc:
            com.ss.aweme.paas.CallResult r0 = r2.getCallResult()
            T r0 = r0.value
            java.lang.String r0 = (java.lang.String) r0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.VideoPlayletBottomPresenter.LJJJJ():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:244:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04df  */
    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.BaseLynxBottomPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.playlet.feed.bottom.PlayletRawData LJJJJI() {
        /*
            Method dump skipped, instructions count: 1250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.VideoPlayletBottomPresenter.LJJJJI():com.ss.android.ugc.aweme.playlet.feed.bottom.PlayletRawData");
    }

    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.BaseLynxBottomPresenter, com.ss.android.ugc.aweme.feed.lynx.bottom.VideoBottomFeedPresenter
    public final void LJJIJIL(QModel qModel) {
        String eventType;
        LifecycleOwner lifecycleOwner;
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Float> qLiveData;
        String eventType2;
        String eventType3;
        String eventType4;
        String eventType5;
        super.LJJIJIL(qModel);
        FpsMonitorFactory.Companion.create("series_bar_fps").LIZ("lynx", "type").LJIIIIZZ(500L);
        VideoItemParams videoItemParams2 = this.i;
        String eventType6 = null;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        if (!TextUtils.equals(eventType, "homepage_hot")) {
            VideoItemParams videoItemParams3 = this.i;
            if (videoItemParams3 != null) {
                eventType2 = videoItemParams3.getEventType();
            } else {
                eventType2 = null;
            }
            if (!TextUtils.equals(eventType2, "homepage_fresh")) {
                VideoItemParams videoItemParams4 = this.i;
                if (videoItemParams4 != null) {
                    eventType3 = videoItemParams4.getEventType();
                } else {
                    eventType3 = null;
                }
                if (!TextUtils.equals(eventType3, "homepage_follow")) {
                    VideoItemParams videoItemParams5 = this.i;
                    if (videoItemParams5 != null) {
                        eventType4 = videoItemParams5.getEventType();
                    } else {
                        eventType4 = null;
                    }
                    if (!TextUtils.equals(eventType4, "homepage_playlet_stream")) {
                        VideoItemParams videoItemParams6 = this.i;
                        if (videoItemParams6 != null) {
                            eventType5 = videoItemParams6.getEventType();
                        } else {
                            eventType5 = null;
                        }
                        if (!TextUtils.equals(eventType5, "playlet_center_page_stream")) {
                            VideoItemParams videoItemParams7 = this.i;
                            if (videoItemParams7 != null) {
                                eventType6 = videoItemParams7.getEventType();
                            }
                            if (!TextUtils.equals(eventType6, "homepage_familiar")) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        if (ViewLeakFixV5.LIZ()) {
            VideoItemParams videoItemParams8 = this.i;
            if (videoItemParams8 != null) {
                lifecycleOwner = videoItemParams8.feedItemFragment;
                if (lifecycleOwner != null && (videoItemParams = this.i) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.getActivity() != null && (feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr)) != null && (qLiveData = feedItemFragmentVM.u2) != null) {
                    qLiveData.observe(lifecycleOwner, new AObserverS263S0100000_33(this, 161));
                }
            }
        } else {
            VideoItemParams videoItemParams9 = this.i;
            if (videoItemParams9 != null) {
                lifecycleOwner = videoItemParams9.fragment;
                if (lifecycleOwner != null) {
                    qLiveData.observe(lifecycleOwner, new AObserverS263S0100000_33(this, 161));
                }
            }
        }
        Aweme aweme = this.g;
        if (aweme != null) {
            aweme.getSeriesId();
        }
    }
}
