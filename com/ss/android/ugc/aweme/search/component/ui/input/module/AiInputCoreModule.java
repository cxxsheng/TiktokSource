package com.ss.android.ugc.aweme.search.component.ui.input.module;

import X.C1201490hGK;
import X.C1202190hHS;
import X.C1202640hIB;
import X.C1202830hIU;
import X.C1202900hIb;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.component.framework.BaseAiQuickModule;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig;
import com.ss.android.ugc.aweme.search.component.ui.input.content.AiInputContentHintPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.content.AiInputContentPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.core.AiInputBorderHandlePresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.core.AiInputExtendLinePresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.core.AiInputMaxHeightPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.core.AiInputSendPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.deepthink.AiInputDeepThinkSchemaPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.AiInputAutoOpenKeyboardPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.AiInputKeyboardShowNewPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.AiInputSchemaInputModePresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.plus.AiInputPlusPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.search.component.ui.input.voice.AiInputVoiceBoxPresenter;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiInitiativeEnterFromSettings;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiVoiceSearchSourceSettings;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiInputCoreModule extends BaseAiQuickModule {
    public final BaseAiInputConfig a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiInputCoreModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        QGroupPresenter2 qGroupPresenter22 = new QGroupPresenter2();
        qGroupPresenter22.add(new AiInputContentPresenter(this.a));
        qGroupPresenter22.add(new AiInputContentHintPresenter());
        qGroupPresenter22.add(new BaseAiInputPresenter() { // from class: X.0hIX
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                NextLiveData<String> nextLiveData;
                C1202670hIE c1202670hIEX = X();
                if (c1202670hIEX != null && (nextLiveData = c1202670hIEX.f3064m) != null) {
                    nextLiveData.observe(getQContext().lifecycleOwner(), new C03KJ(new ALambdaS910S0100000_26(this, 440)));
                }
            }
        });
        qGroupPresenter22.add(new C1202830hIU());
        qGroupPresenter2.add(qGroupPresenter22);
        qGroupPresenter2.add(new AiInputSendPresenter());
        if (this.a.getShouldShowDeepThink()) {
            qGroupPresenter2.add(new C1202640hIB());
        }
        qGroupPresenter2.add(new AiInputDeepThinkSchemaPresenter());
        qGroupPresenter2.add(new AiInputKeyboardShowNewPresenter());
        QGroupPresenter2 qGroupPresenter23 = new QGroupPresenter2();
        qGroupPresenter23.add(new C1202190hHS(this.a));
        qGroupPresenter23.add(new AiInputVoiceBoxPresenter(this.a));
        qGroupPresenter23.add(new AiInputHandleVoiceImageMarginPresenter());
        qGroupPresenter2.add(qGroupPresenter23);
        qGroupPresenter2.add(new AiInputExtendLinePresenter());
        if (this.a.getShouldShowPlusArea()) {
            QGroupPresenter2 qGroupPresenter24 = new QGroupPresenter2();
            qGroupPresenter24.add(new AiInputPlusPresenter());
            qGroupPresenter24.add(new C1201490hGK());
            qGroupPresenter2.add(qGroupPresenter24);
        }
        qGroupPresenter2.add(new AiInputMaxHeightPresenter());
        qGroupPresenter2.add(new AiInputBorderHandlePresenter(this.a));
        qGroupPresenter2.add(new C1202900hIb());
        qGroupPresenter2.add(new BaseAiInputPresenter() { // from class: X.0hHV
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                String str;
                C1201820hGr c1201820hGrA0 = a0();
                if (c1201820hGrA0 != null) {
                    InputMode inputModeLIZ = C1202130hHM.LIZ();
                    if (inputModeLIZ == InputMode.UNDEFINE) {
                        if (C230900o4.LIZ) {
                            if (C231000o5.LIZ) {
                                inputModeLIZ = InputMode.VOICE;
                            } else {
                                inputModeLIZ = InputMode.MANUAL;
                            }
                        } else {
                            String str2 = null;
                            String string = C1202130hHM.LIZIZ().getString("last_search_source", null);
                            if (string != null) {
                                if (SearchAiVoiceSearchSourceSettings.LIZ(string)) {
                                    inputModeLIZ = InputMode.VOICE;
                                } else {
                                    inputModeLIZ = InputMode.MANUAL;
                                }
                            } else {
                                C1202670hIE c1202670hIEX = X();
                                if (c1202670hIEX != null) {
                                    str = c1202670hIEX.b;
                                } else {
                                    str = null;
                                }
                                C1202670hIE c1202670hIEX2 = X();
                                if (c1202670hIEX2 != null) {
                                    str2 = c1202670hIEX2.c;
                                }
                                if (SearchAiInitiativeEnterFromSettings.LIZ(str, str2) || C230800o3.LIZ) {
                                    inputModeLIZ = InputMode.VOICE;
                                } else {
                                    inputModeLIZ = InputMode.MANUAL;
                                }
                            }
                        }
                    }
                    c1201820hGrA0.Yk1(inputModeLIZ, false);
                }
            }
        });
        qGroupPresenter2.add(new AiInputSchemaInputModePresenter());
        qGroupPresenter2.add(new AiInputAutoOpenKeyboardPresenter());
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiInputCoreModule(BaseAiInputConfig config) {
        super(R.id._c_res_0x7f0a0603, null);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), this.a.getInputCoreLayout(), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
