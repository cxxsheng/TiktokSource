package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity;

import X.C092L;
import X.C2293908s2;
import Y.AConsumerS92S0100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeCacheHelper;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeSupportPiPExp;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeFeedCachePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeMixDataPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePanelPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LoadMoreFooterPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.OLandscapePagerPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.SVLandscapePageCastDataPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.StatusPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.ml.video.api.LongVideoApi;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeActivityPagerModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeActivityPagerModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 0;
    }

    public LandscapeActivityPagerModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Context context = getUiManager().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity");
        final LandscapeFeedActivity landscapeFeedActivity = (LandscapeFeedActivity) context;
        C2293908s2 c2293908s2 = new C2293908s2();
        c2293908s2.add(new OLandscapePagerPresenter());
        c2293908s2.add(new StatusPresenter());
        c2293908s2.add(R.id.s73, new LoadMoreFooterPresenter());
        c2293908s2.add(new SVLandscapePageCastDataPresenter());
        LandscapeActivityVM landscapeActivityVM = (LandscapeActivityVM) ViewModelProviders.of(landscapeFeedActivity, landscapeFeedActivity.getFactory()).get(LandscapeActivityVM.class);
        if (Intrinsics.areEqual(landscapeActivityVM.y2, "video_hall")) {
            c2293908s2.add(new LandscapeActivityBasePresenter(landscapeFeedActivity) { // from class: X.09FW
                public final Lazy g;
                public boolean h;

                @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                public final void onUnBind() {
                    super.onUnBind();
                    if (!this.h) {
                        return;
                    }
                    this.h = false;
                    ((InterfaceC880270YYk) this.g.getValue()).gD();
                }

                @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
                public final void Z() {
                    if (!Intrinsics.areEqual(V().y2, "video_hall")) {
                        return;
                    }
                    ((InterfaceC880270YYk) this.g.getValue()).f00(MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", V().g1), TuplesKt.to("previous_page", V().p1), TuplesKt.to("is_landscape_status", ProfileManager.VERSION)));
                    ((InterfaceC880270YYk) this.g.getValue()).vT();
                    this.h = true;
                }

                {
                    Intrinsics.checkNotNullParameter(landscapeFeedActivity, "activity");
                    this.g = LVTServiceImpl.LJJI().LJIILL(landscapeFeedActivity);
                }
            });
        }
        if (landscapeActivityVM.zl1()) {
            c2293908s2.add(new LandscapeActivityBasePresenter() { // from class: X.0948
                public final AnonymousClass0947 g = new ByteXGenericLifecycleObserver() { // from class: X.0947
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_STOP) {
                            onStop();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                    public final void onStop() {
                        LVideoBriefStruct lVideoBriefStruct;
                        AlbumInfoStruct albumInfoStruct;
                        String str;
                        EpisodeInfoStructNew episodeInfoStructNew;
                        String str2;
                        HashMap<String, EpisodeInfoStructNew> map;
                        EpisodeInfoStructNew episodeInfoStructNew2;
                        AnonymousClass0948 anonymousClass0948 = this.a;
                        Aweme currentAweme = anonymousClass0948.V().getCurrentAweme();
                        if (currentAweme != null && currentAweme.isCopyRightLongVideo() && (lVideoBriefStruct = currentAweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str = albumInfoStruct.albumId) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (str2 = episodeInfoStructNew.episodeId) != null && (episodeInfoStructNew2 = (map = C092P.LIZJ).get(str2)) != null) {
                            int i = episodeInfoStructNew2.seq;
                            EpisodeInfoStructNew episodeInfoStructNew3 = map.get(str2);
                            if (episodeInfoStructNew3 != null) {
                                long j = episodeInfoStructNew3.duration;
                                LandscapeActivityVM landscapeActivityVMV = anonymousClass0948.V();
                                String value = anonymousClass0948.V().B.getValue();
                                if (value == null) {
                                    value = "";
                                }
                                int iOl1 = (int) (1000 * j * (landscapeActivityVMV.ol1(value) / 100));
                                LongVideoApi longVideoApi = LongVideoApi.LIZ;
                                LongVideoApi.LIZ().submitHistory(str, str2, i, iOl1, ((int) j) * 1000, 0, "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(420), 23), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(421), 23));
                            }
                        }
                    }
                };

                @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
                public final void Z() {
                    getQContext().lifecycleOwner().getLifecycle().addObserver(this.g);
                }

                @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                public final void onUnBind() {
                    super.onUnBind();
                    getQContext().lifecycleOwner().getLifecycle().removeObserver(this.g);
                }
            });
            c2293908s2.add(new C092L());
        }
        c2293908s2.add(new LandscapePanelPresenter());
        if (landscapeActivityVM.H3 && ((Boolean) LandscapeCacheHelper.LIZIZ.getValue()).booleanValue()) {
            c2293908s2.add(new LandscapeFeedCachePresenter());
        }
        if (LandscapeSupportPiPExp.LIZ()) {
            c2293908s2.add(new LandscapePiPPresenter());
            c2293908s2.add(new LandscapePiPBgPlayPresenter());
        } else if (BgAudioPlaybackModeConfig.LIZIZ()) {
            c2293908s2.add(new LandscapePiPBgPlayPresenter());
        }
        c2293908s2.add(new LandscapeMixDataPresenter());
        return c2293908s2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d22f1, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
