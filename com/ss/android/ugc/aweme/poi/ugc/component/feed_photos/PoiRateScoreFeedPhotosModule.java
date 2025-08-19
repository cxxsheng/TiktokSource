package com.ss.android.ugc.aweme.poi.ugc.component.feed_photos;

import X.C818380Vwn;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.settings.PoiCommentAsNoteExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.LifeEvaluationImageInfo;
import com.ss.ugc.aweme.SpecialImageStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class PoiRateScoreFeedPhotosModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PoiRateScoreFeedPhotosModule";
    }

    public PoiRateScoreFeedPhotosModule() {
        super(R.id.fkp);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C818380Vwn() { // from class: X.0tS3

            /* renamed from: m, reason: collision with root package name */
            public TextView f3611m;
            public SmartImageView n;
            public DuxTextView o;

            @Override // X.C818380Vwn
            public final void initView(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                this.f3611m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.t80);
                this.n = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.t8z);
                this.o = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.t8y);
            }

            @Override // X.C818380Vwn
            public final void bind(VideoItemParams videoItemParams) {
                Aweme aweme;
                SpecialImageStruct specialImageStruct;
                LifeEvaluationImageInfo lifeEvaluationImageInfo;
                UrlModel urlModel;
                int i;
                if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (specialImageStruct = aweme.specialImageInfo) == null || specialImageStruct.imageType != 4 || (lifeEvaluationImageInfo = specialImageStruct.lifeEvaluationInfo) == null || (urlModel = lifeEvaluationImageInfo.evaluationLevel) == null) {
                    return;
                }
                TextView textView = this.f3611m;
                if (textView != null) {
                    if (((Boolean) PoiCommentAsNoteExperiment.RateType.LIZ.getValue()).booleanValue()) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    textView.setVisibility(i);
                }
                DuxTextView duxTextView = this.o;
                if (duxTextView != null) {
                    String str = lifeEvaluationImageInfo.orderDesc;
                    if (str == null) {
                        str = "";
                    }
                    duxTextView.setText(str);
                }
                SmartImageView smartImageView = this.n;
                if (smartImageView != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                    lightenImageRequestBuilderLoad.with(smartImageView.getContext());
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.display();
                }
                float fApplyDimension = TypedValue.applyDimension(2, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                C1670070tS6 c1670070tS6LJIILJJIL = C21620319cc.LIZIZ.LIZJ().LJIILJJIL();
                int i2 = 90;
                int i3 = 16;
                if (c1670070tS6LJIILJJIL != null) {
                    fApplyDimension = TypedValue.applyDimension(1, c1670070tS6LJIILJJIL.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    i3 = c1670070tS6LJIILJJIL.LIZ;
                    i2 = (int) ((90 / 16) * i3);
                }
                TextView textView2 = this.f3611m;
                if (textView2 != null) {
                    textView2.setTextSize(0, fApplyDimension);
                }
                DuxTextView duxTextView2 = this.o;
                if (duxTextView2 != null) {
                    duxTextView2.setTextSize(0, fApplyDimension);
                }
                SmartImageView smartImageView2 = this.n;
                if (smartImageView2 != null) {
                    smartImageView2.setMinimumHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    smartImageView2.setMinimumWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                View view = this.b;
                if (view != null) {
                    view.setPadding(iRoundToInt2, iRoundToInt, iRoundToInt2, iRoundToInt);
                    view.getLayoutParams().height = -2;
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Aweme aweme;
        SpecialImageStruct specialImageStruct;
        LifeEvaluationImageInfo lifeEvaluationImageInfo;
        if (qModel == null || !(qModel instanceof VideoItemParams) || (aweme = ((VideoItemParams) qModel).getAweme()) == null || (specialImageStruct = aweme.specialImageInfo) == null || specialImageStruct.imageType != 4 || (lifeEvaluationImageInfo = specialImageStruct.lifeEvaluationInfo) == null || lifeEvaluationImageInfo.evaluationLevel == null) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2996, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
