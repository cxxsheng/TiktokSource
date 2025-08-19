package com.ss.android.ugc.aweme.commercialize.feed.photo.components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.photo.components.SlidesProgressBarDecorator;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ImageAdData;
import com.ss.android.ugc.aweme.feed.model.ProgressBarConfig;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesProgressDecoratorModule extends QUIModule {
    public final ViewGroup a;
    public final int b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SlidesProgressDecoratorModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final int i = this.b;
        return new QPresenter(i) { // from class: X.0tTw
            public final int a;
            public SlidesProgressBarDecorator b;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
                SlidesProgressBarDecorator slidesProgressBarDecorator = this.b;
                if (slidesProgressBarDecorator != null) {
                    InterfaceC1667680tOF interfaceC1667680tOF = slidesProgressBarDecorator.LJIIIZ;
                    if (interfaceC1667680tOF != null) {
                        interfaceC1667680tOF.setProgressBarDrawPositionListener(null);
                    }
                    Pair<? extends SmartImageView, ? extends SmartImageView> pair = slidesProgressBarDecorator.LIZJ;
                    if (pair != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(slidesProgressBarDecorator.LIZ, pair.getFirst());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(slidesProgressBarDecorator.LIZ, pair.getSecond());
                    }
                    Pair<? extends SmartImageView, ? extends SmartImageView> pair2 = slidesProgressBarDecorator.LIZLLL;
                    if (pair2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(slidesProgressBarDecorator.LIZ, pair2.getFirst());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(slidesProgressBarDecorator.LIZ, pair2.getSecond());
                    }
                }
            }

            {
                this.a = i;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                Aweme aweme;
                ViewGroup viewGroup;
                AwemeRawAd awemeRawAdLIZIZ;
                ImageAdData imageAdData;
                List<ProgressBarConfig> progressBarAreaConfigs;
                VideoItemParams videoItemParams;
                ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), this.a);
                SlidesProgressBarDecorator slidesProgressBarDecorator = null;
                if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
                    aweme = videoItemParams.getAweme();
                } else {
                    aweme = null;
                }
                View view = getView();
                if (view instanceof ViewGroup) {
                    viewGroup = (ViewGroup) view;
                } else {
                    viewGroup = null;
                }
                if (aweme != null && viewGroup != null && viewGroup2 != null && CommonAdDataBaseUtils.LJL(aweme) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (imageAdData = awemeRawAdLIZIZ.getImageAdData()) != null && (progressBarAreaConfigs = imageAdData.getProgressBarAreaConfigs()) != null && !progressBarAreaConfigs.isEmpty()) {
                    slidesProgressBarDecorator = new SlidesProgressBarDecorator(viewGroup, viewGroup2);
                }
                this.b = slidesProgressBarDecorator;
                if (slidesProgressBarDecorator != null) {
                    slidesProgressBarDecorator.LIZIZ(aweme);
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidesProgressDecoratorModule(ViewGroup container) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
        this.b = R.id.progress_bar;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
