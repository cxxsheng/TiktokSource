package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage;

import X.C1202080hHH;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.input.AiInputRootModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.input.voice.AiVoiceInputRootModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.presenter.BaseAiPauseMiddlePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.presenter.HandleRSInvisiblePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.AiRSAreaModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.BaseAiCardModule;
import com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiViewUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchAiFeedMiddleRootModule extends BaseAiCardModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchAiFeedMiddleRootModule";
    }

    public SearchAiFeedMiddleRootModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new AiRSAreaModule(), new AiVoiceInputRootModule(), new AiInputRootModule());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C1202080hHH());
        qGroupPresenter2.add(new BaseAiPauseMiddlePresenter() { // from class: X.03hN
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
                C1201600hGV c1201600hGV = (C1201600hGV) getQContext().vmOfManager(C1201600hGV.class);
                if (c1201600hGV != null) {
                    c1201600hGV.c = null;
                }
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                NextLiveData<Boolean> nextLiveData;
                Fragment fragment;
                QUIManager uiManager;
                C1201600hGV c1201600hGV = (C1201600hGV) getQContext().vmOfManager(C1201600hGV.class);
                if (c1201600hGV != null) {
                    QContext qContext = getQContext();
                    InterfaceC957903i2 interfaceC957903i2 = null;
                    if (qContext != null && (uiManager = qContext.getUiManager()) != null) {
                        fragment = uiManager.getFragment();
                    } else {
                        fragment = null;
                    }
                    if (fragment instanceof InterfaceC957903i2) {
                        interfaceC957903i2 = (InterfaceC957903i2) fragment;
                    }
                    c1201600hGV.c = interfaceC957903i2;
                }
                getQuery().clickListener(new ACListenerS41S0100000_3(this, 402));
                C1201600hGV c1201600hGVT = T();
                if (c1201600hGVT != null && (nextLiveData = c1201600hGVT.f3059m) != null) {
                    nextLiveData.observe(getQContext().lifecycleOwner(), new C873603Mt(new ALambdaS885S0100000_1(this, 264)));
                }
            }
        });
        qGroupPresenter2.add(new BaseAiPauseMiddlePresenter() { // from class: X.04Gg
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) throws Resources.NotFoundException {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lwm);
                if (textView != null) {
                    SearchAiViewUtils.LIZJ(textView);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.xrz);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    C1111104Gc.LIZ(24, 24, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ftd);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    C1111104Gc.LIZ(40, 38, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                }
                AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4z8_res_0x7f0ac8c7);
                if (appCompatTextView != null) {
                    Lazy lazy = SearchAiViewUtils.LIZ;
                    float dimension = getQContext().context().getResources().getDimension(R.dimen.__res_0x7f0709ef);
                    float fFloatValue = ((Number) SearchAiViewUtils.LIZ.getValue()).floatValue();
                    if (fFloatValue > 0.0f) {
                        dimension *= fFloatValue;
                    }
                    appCompatTextView.setTextSize(0, dimension);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0nw_res_0x7f0aad94);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    C1111104Gc.LIZ(28, 28, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                }
                DeepThinkButton deepThinkButton = (DeepThinkButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ftf);
                if (deepThinkButton != null) {
                    deepThinkButton.LIZ();
                }
                DeepThinkButton deepThinkButton2 = (DeepThinkButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.fth);
                if (deepThinkButton2 != null) {
                    deepThinkButton2.LIZ();
                }
            }
        });
        qGroupPresenter2.add(new HandleRSInvisiblePresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2efd, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-1, -1));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
