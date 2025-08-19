package com.ss.android.ugc.aweme.poi.module;

import X.C21629519e6;
import X.C818380Vwn;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.poi.widget.LifeRateView;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ugc.aweme.LifeEvaluationImageInfo;
import com.ss.ugc.aweme.SpecialImageStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PhotoLeftLifeRateModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PhotoLeftLifeRateModule";
    }

    public PhotoLeftLifeRateModule() {
        super(R.id.fkp);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C818380Vwn() { // from class: X.04Dx

            /* renamed from: m, reason: collision with root package name */
            public LifeRateView f1158m;

            @Override // X.C818380Vwn
            public final void initView(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                LifeRateView lifeRateView = (LifeRateView) getQuery().find(R.id.ora).viewNullable();
                this.f1158m = lifeRateView;
                if (lifeRateView != null) {
                    lifeRateView.setTextColor(R.color.__res_0x7f060289);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(lifeRateView, new ACListenerS18S0200000_4(lifeRateView, this, 373));
                }
            }

            @Override // X.C818380Vwn
            public final void bind(VideoItemParams videoItemParams) {
                SpecialImageStruct specialImageStruct;
                LifeEvaluationImageInfo lifeEvaluationImageInfo;
                List<String> urlList;
                int iFloatValue;
                LifeRateView lifeRateView = this.f1158m;
                if (lifeRateView != null) {
                    Aweme aweme = this.j;
                    if (aweme != null && (specialImageStruct = aweme.specialImageInfo) != null && (lifeEvaluationImageInfo = specialImageStruct.lifeEvaluationInfo) != null) {
                        UrlModel urlModel = lifeEvaluationImageInfo.evaluationLevel;
                        boolean z = false;
                        boolean z2 = true;
                        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && !urlList.isEmpty()) {
                            String str = lifeEvaluationImageInfo.evaluationPrefix;
                            if (str != null && str.length() != 0) {
                                lifeRateView.a.setText(lifeEvaluationImageInfo.evaluationPrefix);
                                ViewExtensionsKt.LJIIIIZZ(lifeRateView.a);
                            } else {
                                ViewExtensionsKt.makeGone(lifeRateView.a);
                            }
                            ViewExtensionsKt.LJIIIIZZ(lifeRateView.b);
                            SmartImageView smartImageView = lifeRateView.b;
                            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                            int i = LifeRateView.d;
                            layoutParams.height = i;
                            if (urlModel.getWidth().intValue() > 0 && urlModel.getHeight().intValue() > 0) {
                                float f = i;
                                Integer width = urlModel.getWidth();
                                Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
                                float fFloatValue = width.floatValue() * 1.0f;
                                Integer height = urlModel.getHeight();
                                Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                                iFloatValue = (int) (f * (fFloatValue / height.floatValue()));
                            } else {
                                iFloatValue = LifeRateView.e;
                            }
                            layoutParams.width = iFloatValue;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                            lightenImageRequestBuilderLoad.into(lifeRateView.b);
                            lightenImageRequestBuilderLoad.display();
                            z = true;
                        } else {
                            ViewExtensionsKt.makeGone(lifeRateView.a);
                            ViewExtensionsKt.makeGone(lifeRateView.b);
                        }
                        lifeRateView.c.setText(lifeEvaluationImageInfo.orderDesc);
                        if (!StringUtilsKt.isNonNullOrEmpty(lifeEvaluationImageInfo.orderDesc)) {
                            z2 = z;
                        }
                        ViewExtentionKt.LIZIZ(lifeRateView, z2);
                        return;
                    }
                    ViewExtensionsKt.makeGone(lifeRateView);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel == null || !(qModel instanceof VideoItemParams)) {
            return 8;
        }
        Aweme aweme = ((VideoItemParams) qModel).getAweme();
        if (C21629519e6.LJJJJ(aweme)) {
            SpecialImageStruct specialImageStruct = aweme.specialImageInfo;
            if (specialImageStruct.imageType == 2 && specialImageStruct.lifeEvaluationInfo != null) {
                return 0;
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d27b7, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
