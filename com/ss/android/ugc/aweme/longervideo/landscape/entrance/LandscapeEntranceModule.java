package com.ss.android.ugc.aweme.longervideo.landscape.entrance;

import X.AbstractC795450V2e;
import X.C1093580eSH;
import X.C19452010wl;
import X.C19QG;
import X.C795480V2h;
import X.C818150VwQ;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.FeedLandscapeLargeFontExp;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class LandscapeEntranceModule extends QUIModule implements C19QG {
    public final QGroupPresenter a;
    public final C795480V2h b;
    public final QAvoidModuleType c;

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeEntranceModule";
    }

    @Override // X.C19QG
    public final AbstractC795450V2e LIZJ() {
        return this.b;
    }

    @Override // X.C19QG
    public final QAvoidModuleType LJI() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    public LandscapeEntranceModule() {
        super(R.id.i01);
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new C818150VwQ() { // from class: X.08WH
            public ImageView a;
            public TextView b;

            @Override // X.C818150VwQ
            public final void unBindSafe() {
                super.unBindSafe();
            }

            @Override // X.C818150VwQ
            public final void onBindSafe(QModel qModel) {
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.LayoutParams layoutParams2;
                ViewGroup.LayoutParams layoutParams3;
                ViewGroup.LayoutParams layoutParams4;
                ViewGroup.LayoutParams layoutParams5;
                super.onBindSafe(qModel);
                this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n8a);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n7__res_0x7f0a5edc);
                this.b = textView;
                if (textView != null) {
                    textView.setText(R.string.__res_0x7f111ac6);
                }
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.setImageDrawable(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f0814b3));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS42S0100000_4(this, 397));
                TextView textView2 = this.b;
                if (textView2 == null || (layoutParams5 = textView2.getLayoutParams()) == null || layoutParams5.width != -2) {
                    TextView textView3 = this.b;
                    if (textView3 != null && (layoutParams = textView3.getLayoutParams()) != null) {
                        layoutParams.width = -2;
                    }
                    TextView textView4 = this.b;
                    if (textView4 != null) {
                        textView4.setAlpha(1.0f);
                    }
                    TextView textView5 = this.b;
                    if (textView5 != null) {
                        textView5.requestLayout();
                    }
                }
                TextView textView6 = this.b;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                }
                C21620319cc c21620319cc = C21620319cc.LIZIZ;
                if (c21620319cc.LIZJ().LJIIZILJ() != null) {
                    TextView textView7 = this.b;
                    if (textView7 != null) {
                        textView7.setTextSize(1, r5.LIZLLL);
                    }
                    ImageView imageView2 = this.a;
                    if (imageView2 != null && (layoutParams4 = imageView2.getLayoutParams()) != null) {
                        layoutParams4.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r5.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r5.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    getView().setBackgroundResource(R.drawable.__res_0x7f0812ed);
                    ImageView imageView3 = this.a;
                    if (imageView3 != null) {
                        imageView3.requestLayout();
                        return;
                    }
                    return;
                }
                if (LargeFontModeService.LIZ().isElderModeEnable()) {
                    TextView textView8 = this.b;
                    if (textView8 != null) {
                        textView8.setTextSize(1, 18.0f);
                    }
                    ImageView imageView4 = this.a;
                    if (imageView4 != null && (layoutParams3 = imageView4.getLayoutParams()) != null) {
                        float f = 26;
                        layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    getView().setBackgroundResource(R.drawable.__res_0x7f0812ed);
                    ImageView imageView5 = this.a;
                    if (imageView5 == null) {
                        return;
                    }
                    imageView5.requestLayout();
                    return;
                }
                if (!c21620319cc.LIZLLL() || !FeedLandscapeLargeFontExp.LIZ() || c21620319cc.LIZIZ() == FeedFontMode.SCALE_100) {
                    return;
                }
                TextView textView9 = this.b;
                if (textView9 != null) {
                    textView9.setTextSize(1, 14.0f);
                }
                ImageView imageView6 = this.a;
                if (imageView6 != null && (layoutParams2 = imageView6.getLayoutParams()) != null) {
                    float f2 = 23;
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                getView().setBackgroundResource(R.drawable.__res_0x7f0812ed);
                ImageView imageView7 = this.a;
                if (imageView7 == null) {
                    return;
                }
                imageView7.requestLayout();
            }
        });
        if (LongerVideoProxyService.landscapeService().LJFF().LJIILLIIL()) {
            qGroupPresenter.add(new LandscapeAutoRotateEnterPresenter());
        }
        this.a = qGroupPresenter;
        this.b = C795480V2h.LIZIZ;
        this.c = QAvoidModuleType.Component;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (C1093580eSH.LIZIZ.LIZIZ().LJIIIIZZ(videoItemParams.getAweme(), videoItemParams.getEventType()) || C19452010wl.LIZIZ.LJFF().LJ(videoItemParams.getAweme())) {
                return 8;
            }
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0898, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-2, LongerVideoProxyService.landscapeService().LJIILIIL()));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "also(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
