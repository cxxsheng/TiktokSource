package com.ss.android.ugc.aweme.feed.quick.uimodule.poi;

import X.AbstractC816780VuD;
import Y.ACListenerS79S0100000_42;
import Y.AObjectS166S0100000_29;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.poi.model.AnchorAlienationButton;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FeedPoiBottomModule extends FeedBottomActionClientModule {
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 41;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d0995;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPoiBottomModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 9950;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return new AbstractC816780VuD() { // from class: X.15zQ
            public RemoteImageView n;
            public DuxTextView o;
            public View p;
            public AnchorAlienationButton q;

            @Override // X.C818380Vwn, X.C818150VwQ
            public final void observeVM(Fragment fragment) {
                QArchLiveData<C1075890dzk> qArchLiveData;
                QLiveData<Boolean> qLiveData;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                super.observeVM(fragment);
                FeedItemFragmentVM feedItemFragmentVM = this.e;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                    qLiveData.observe(fragment, new AObjectS166S0100000_29(this, 138));
                }
                C1655810t56 c1655810t56 = this.f;
                if (c1655810t56 != null && (qArchLiveData = c1655810t56.s) != null) {
                    qArchLiveData.observe(fragment, new AObjectS166S0100000_29(this, 139));
                }
            }

            @Override // X.C818380Vwn
            public final void initView(View rootView) {
                AnchorAlienationButton anchorAlienationButton;
                UrlModel urlModel;
                String text;
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                this.n = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.esx);
                this.o = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.esy);
                this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.esw);
                RemoteImageView remoteImageView = this.n;
                if (remoteImageView != null && this.o != null && (anchorAlienationButton = this.q) != null) {
                    UrlStruct icon = anchorAlienationButton.getIcon();
                    if (icon != null) {
                        urlModel = new UrlModel();
                        urlModel.setUri(icon.getUriImpl());
                        urlModel.setUrlList(icon.getUrlListImpl());
                    } else {
                        urlModel = null;
                    }
                    FrescoHelper.LJIIJJI(urlModel, remoteImageView);
                    DuxTextView duxTextView = this.o;
                    if (duxTextView != null) {
                        AnchorAlienationButton anchorAlienationButton2 = this.q;
                        if (anchorAlienationButton2 == null || (text = anchorAlienationButton2.getText()) == null) {
                            text = "";
                        }
                        duxTextView.setText(text);
                    }
                }
                View view = this.p;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS79S0100000_42(this, 26));
                }
            }

            @Override // X.InterfaceC816740Vu9
            public final boolean shouldShow(VideoItemParams videoItemParams) {
                PoiStruct poiStruct;
                PoiExtJsonStruct poiExtJsonStruct;
                PoiItemExtStruct poiItemExtStruct;
                PoiItemAnchorInfo poiItemAnchorInfo;
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                if (BottomActionReverseConfig.LIZIZ(videoItemParams.getAweme(), this.f2351m.LIZ(videoItemParams), videoItemParams.getEventType(), null)) {
                    return false;
                }
                Aweme aweme = videoItemParams.getAweme();
                if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null && poiItemAnchorInfo.getStyleType() == 4 && poiItemAnchorInfo.getAlienationBottomBt() != null) {
                    this.q = poiItemAnchorInfo.getAlienationBottomBt();
                    View view = this.b;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    return true;
                }
                this.q = null;
                return false;
            }
        };
    }
}
