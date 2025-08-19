package com.ss.android.ugc.aweme.feed.ecom.store;

import X.AbstractC795450V2e;
import X.C0V26;
import X.C0V27;
import X.C0V28;
import X.C1318760kJT;
import X.C19QG;
import X.C819040Vxr;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class EcomStoreModule extends FeedEntryModule implements C19QG {
    public static final /* synthetic */ int d = 0;
    public final C0V27 b;
    public final QAvoidModuleType c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "EcomStoreModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 1;
    }

    @Override // X.C19QG
    public final AbstractC795450V2e LIZJ() {
        return this.b;
    }

    @Override // X.InterfaceC1666740tMj
    public final QEntry LJ() {
        return QEntry.COCREATORS;
    }

    @Override // X.C19QG
    public final QAvoidModuleType LJI() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new EcomStorePresenter();
    }

    public EcomStoreModule() {
        super(R.id.d10);
        this.b = C0V27.LIZIZ;
        this.c = QAvoidModuleType.Component;
    }

    @Override // X.InterfaceC1666740tMj
    public final C819040Vxr LIZ(QModel qModel) {
        return C819040Vxr.LIZIZ;
    }

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
        C1318760kJT c1318760kJT;
        if ((videoItemParams instanceof VideoItemParams) && videoItemParams != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
            C0V26.LIZ(c1318760kJT, 8);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            return C0V28.LIZ(qModel);
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0885, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
