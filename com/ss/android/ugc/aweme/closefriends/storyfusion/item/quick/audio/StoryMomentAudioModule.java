package com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.audio;

import X.C1398560mOB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.audio.wave.AudioWaveService;
import com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveProgressWidget;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioViewContext;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryMomentAudioModule extends QUIModule {
    public final List<QIPresenter> a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StoryMomentAudioModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.addAll(this.a);
        qGroupPresenter2.add(new MomentSyncPresenter() { // from class: X.0mRk
            public View n;
            public IAudioWaveProgressWidget o;

            @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
            public final void initView(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.a_c_res_0x7f0a0c4c);
                if (viewGroup != null) {
                    this.o = AudioWaveService.INSTANCE.createAudioWaveWidget(viewGroup);
                } else {
                    viewGroup = null;
                }
                this.n = viewGroup;
            }

            @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
            public final void bind(VideoItemParams videoItemParams) {
                InterfaceC1400810mRo interfaceC1400810mRo;
                Video video;
                UrlModel originCover;
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                super.bind(videoItemParams);
                IMomentPost iMomentPost = this.a.LJII;
                IAudioViewContext iAudioViewContextBindUI = null;
                if ((iMomentPost instanceof InterfaceC1400810mRo) && (interfaceC1400810mRo = (InterfaceC1400810mRo) iMomentPost) != null) {
                    IAudioWaveProgressWidget iAudioWaveProgressWidget = this.o;
                    if (iAudioWaveProgressWidget != null) {
                        iAudioViewContextBindUI = iAudioWaveProgressWidget.bindUI(new C1400800mRn(getQContext().context(), interfaceC1400810mRo), new C1406520mb1(getQContext().context(), interfaceC1400810mRo));
                    }
                    C1399130mP6 c1399130mP6LIZ = C1398540mO9.LIZ(videoItemParams.feedItemFragment);
                    if (c1399130mP6LIZ != null) {
                        c1399130mP6LIZ.a = iAudioViewContextBindUI;
                        c1399130mP6LIZ.c = this.o;
                        c1399130mP6LIZ.Yk1();
                    }
                    Aweme aweme = this.l;
                    if (aweme != null) {
                        List<ImageUrlStruct> list = aweme.images;
                        if ((list == null || list.size() == 0) && (video = aweme.getVideo()) != null && (originCover = video.getOriginCover()) != null) {
                            ImageUrlStruct imageUrlStruct = new ImageUrlStruct();
                            imageUrlStruct.uri = originCover.getUri();
                            imageUrlStruct.urlList = originCover.getUrlList();
                            Integer height = originCover.getHeight();
                            Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                            imageUrlStruct.height = height.intValue();
                            Integer width = originCover.getWidth();
                            Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
                            imageUrlStruct.width = width.intValue();
                            aweme.images = CollectionsKt__CollectionsJVMKt.listOf(imageUrlStruct);
                        }
                    }
                }
            }
        });
        qGroupPresenter2.add(new C1398560mOB());
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMomentAudioModule(List extraPresenters) {
        super(R.id.dyb);
        Intrinsics.checkNotNullParameter(extraPresenters, "extraPresenters");
        this.a = extraPresenters;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2621, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
