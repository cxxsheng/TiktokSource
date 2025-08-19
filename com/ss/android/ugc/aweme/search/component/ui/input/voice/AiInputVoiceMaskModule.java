package com.ss.android.ugc.aweme.search.component.ui.input.voice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.component.framework.BaseAiQuickModule;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.config.VoiceConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiInputVoiceMaskModule extends BaseAiQuickModule {
    public final VoiceConfig a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiInputVoiceMaskModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new AiInputVoiceRecordingPresenter());
        final VoiceConfig voiceConfig = this.a;
        qGroupPresenter2.add(new BaseAiInputPresenter(voiceConfig) { // from class: X.0hGQ
            public final VoiceConfig i;
            public View j;

            {
                this.i = voiceConfig;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                this.j = getQuery().findViewByIdFromParent(R.id.i___res_0x7f0a3fd7);
                VoiceConfig voiceConfig2 = this.i;
                if (voiceConfig2 != null) {
                    int maskLayoutResId = voiceConfig2.getMaskLayoutResId();
                    View view = this.j;
                    if (view != null) {
                        view.setBackgroundResource(maskLayoutResId);
                    }
                }
            }
        });
        return qGroupPresenter2;
    }

    public AiInputVoiceMaskModule(VoiceConfig voiceConfig) {
        super(R.id._4yc_res_0x7f0ac87f, null);
        this.a = voiceConfig;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d021f, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
