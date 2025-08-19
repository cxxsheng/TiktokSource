package com.ss.android.ugc.aweme.feed.vr.detail.quick;

import X.C1682540tmD;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.vr.detail.VRDetailFragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.o.oseekbar.model.BackgroundConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.SeekbarConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VRDetailRootModule extends QUIModule {
    public final VRDetailFragment a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VRDetailRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QGroupPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        BackgroundConfig backgroundConfig;
        ArrayList arrayList = new ArrayList();
        QUIModule[] qUIModuleArr = new QUIModule[2];
        DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.VR_VIDEO);
        builderDSL.LJFF(new ALambdaS917S0100000_33(this, 307));
        builderDSL.LIZ(new ALambdaS917S0100000_33(this, 308));
        builderDSL.LJ(AFLambdaS391S0000000_33.get$arr$(141));
        builderDSL.LJII(AFLambdaS446S0000000_33.get$arr$(30));
        DClientConfig dClientConfigLIZJ = builderDSL.LIZJ();
        qUIModuleArr[0] = new DVideoContainerModule(dClientConfigLIZJ, dClientConfigLIZJ.LJ, dClientConfigLIZJ.LJFF);
        C1682540tmD c1682540tmD = new C1682540tmD(0);
        c1682540tmD.LIZJ = R.id._42n_res_0x7f0ac92a;
        c1682540tmD.LIZIZ.getSeekbarConfig().LJII = true;
        c1682540tmD.LJIL(DimensUtilKt.getDp(20));
        c1682540tmD.LJJ(DimensUtilKt.getDp(20));
        c1682540tmD.LJJIII();
        c1682540tmD.LJIJJ(DimensUtilKt.getDp(3));
        c1682540tmD.LJIJ(51);
        c1682540tmD.LJJI(115);
        c1682540tmD.LIZLLL(DimensUtilKt.getDp(20));
        c1682540tmD.LJ(DimensUtilKt.getDp(20));
        c1682540tmD.LIZJ(DimensUtilKt.getDp(4));
        c1682540tmD.LIZ(51);
        c1682540tmD.LJFF(255);
        c1682540tmD.LJJIJIIJIL(DimensUtilKt.getDp(20));
        c1682540tmD.LJJIJIL(DimensUtilKt.getDp(20));
        c1682540tmD.LJJIJ(DimensUtilKt.getDp(12));
        SeekbarConfig dragSeekbarStyle = c1682540tmD.LIZIZ.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle != null && (backgroundConfig = dragSeekbarStyle.getBackgroundConfig()) != null) {
            backgroundConfig.setAlpha(51);
        }
        c1682540tmD.LJJIJLIJ(255);
        c1682540tmD.LJJJJL(16.0f, 2);
        c1682540tmD.LJJJJLL(16.0f, 2);
        c1682540tmD.LJJJJIZL(DimensUtilKt.getDp(62));
        ((ArrayList) c1682540tmD.LIZIZ.c).add(new VRDetailSeekBarPresenter());
        qUIModuleArr[1] = c1682540tmD.LJIILIIL();
        arrayList.addAll(CollectionsKt__CollectionsKt.arrayListOf(qUIModuleArr));
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VRDetailRootModule(VRDetailFragment fragment) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d09f1, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
