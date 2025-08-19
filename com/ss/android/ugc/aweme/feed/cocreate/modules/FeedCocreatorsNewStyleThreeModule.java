package com.ss.android.ugc.aweme.feed.cocreate.modules;

import X.AbstractC795450V2e;
import X.C19QG;
import X.C791260Uu9;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedCocreatorsNewStyleThreeModule extends FeedCocreatorBaseModule implements C19QG {
    public static final /* synthetic */ int d = 0;
    public final QAvoidModuleType b = QAvoidModuleType.Component;
    public final C791260Uu9 c = C791260Uu9.LIZIZ;

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedCocreatorsNewStyleThreeModule";
    }

    @Override // X.C19QG
    public final AbstractC795450V2e LIZJ() {
        return this.c;
    }

    @Override // X.C19QG
    public final QAvoidModuleType LJI() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedCocreatorsNewStyleThreePresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0889, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
