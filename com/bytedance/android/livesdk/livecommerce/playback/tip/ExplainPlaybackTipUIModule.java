package com.bytedance.android.livesdk.livecommerce.playback.tip;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ExplainPlaybackTipUIModule extends QUIModule {
    public final Fragment a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ExplainPlaybackTipUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ExplainPlaybackTipPresenter(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackTipUIModule(Fragment fragment) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View view;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._46t_res_0x7f0ac9d7)) == null) {
            view = new View(context);
        }
        view.setVisibility(8);
        return view;
    }
}
