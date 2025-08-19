package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar;

import X.C09CR;
import X.C1682540tmD;
import X.C1682550tmE;
import X.C2297708se;
import X.C2337208z1;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxSeekBarBrandColorAdaptExp;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.seekbar.LandscapeOSeekbarBottomPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.seekbar.LandscapeOSeekbarChapterDrawer;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.seekbar.LandscapeOSeekbarPaymentPreviewDrawer;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.bottombar.AppointmentModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.bottombar.LandscapeLockSeekBarModule;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.o.oseekbar.model.FramePreviewConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.SeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.uimodule.OSeekbarUIModule;
import com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes28.dex */
public final class LandscapeBottomBarModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeBottomBarModule";
    }

    public LandscapeBottomBarModule() {
        super(R.id.p5y, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            Fragment fragment = getUiManager().getFragment();
            Intrinsics.checkNotNull(fragment);
            return new C2297708se(fragment);
        }
        Fragment fragment2 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment2);
        return new LandscapeBottomBarPresenter(fragment2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        List<AbsSeekBarDrawer> listLJJJJI;
        List<QUIModule> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new PopTimeModule2(), new BottomLeftFunctionModule2(), new LandscapeBottomRightFunctionModule(), new AppointmentModule());
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C1682540tmD c1682540tmD = new C1682540tmD("landscape_bottom");
            c1682540tmD.LIZJ = R.id.p6m;
            c1682540tmD.LIZIZ.getSeekbarConfig().setEnableTimeOut(false);
            int i = C1682550tmE.LIZIZ;
            c1682540tmD.LJIJJ(i);
            c1682540tmD.LJJII(520093695);
            int i2 = C1682550tmE.LIZJ;
            c1682540tmD.LJIL(i2);
            c1682540tmD.LJJ(i2);
            int i3 = C1682550tmE.LJ;
            c1682540tmD.LJIJJLI(i3);
            SeekbarConfig defaultSeekbarStyle = c1682540tmD.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
            if (defaultSeekbarStyle != null) {
                defaultSeekbarStyle.LJI = i3;
            }
            int i4 = C1682550tmE.LIZLLL;
            c1682540tmD.LJJIIZ(i4, i4);
            c1682540tmD.LJJIIJZLJL(i);
            c1682540tmD.LJJIIJ(-1);
            FramePreviewConfig framePreviewConfig = c1682540tmD.LIZIZ.getFramePreviewConfig();
            if (framePreviewConfig != null) {
                framePreviewConfig.h = true;
            }
            c1682540tmD.LJJI(NitaOptAB.OPEN_ALL);
            c1682540tmD.LJIJI(872415231);
            c1682540tmD.LIZJ(i);
            c1682540tmD.LJII();
            c1682540tmD.LIZLLL(i2);
            c1682540tmD.LJ(i2);
            c1682540tmD.LJIIJJI(i4, i4);
            c1682540tmD.LJIIJ(i);
            c1682540tmD.LJIIIZ(-1);
            c1682540tmD.LJFF(NitaOptAB.OPEN_ALL);
            c1682540tmD.LIZIZ(872415231);
            c1682540tmD.LJJIJ(i2);
            c1682540tmD.LJJIZ();
            c1682540tmD.LJJIJIIJIL(i2);
            c1682540tmD.LJJIJIL(i2);
            int i5 = C1682550tmE.LJFF;
            c1682540tmD.LJJJIL(i5, i5);
            c1682540tmD.LJJJI(i2);
            c1682540tmD.LJJJ(-1);
            c1682540tmD.LJJIIZI(872415231);
            c1682540tmD.LJJIJLIJ(NitaOptAB.OPEN_ALL);
            if (JxSeekBarBrandColorAdaptExp.LIZ()) {
                c1682540tmD.LJJIL(ViewExtentionKt.getResToColor(R.color.__res_0x7f060156));
            }
            c1682540tmD.LIZIZ.getSeekbarConfig().LJII = true;
            c1682540tmD.LJJJJ(false);
            c1682540tmD.LIZIZ.getSeekbarConfig().setEnable(false);
            c1682540tmD.LJIIL(new LandscapeOSeekbarBottomPresenter(fragment));
            c1682540tmD.LJIIZILJ(new LandscapeOSeekbarChapterDrawer(new ALambdaS529S0200000_4(objectRef, (Ref.ObjectRef<C2337208z1>) this, (LandscapeBottomBarModule) 74)));
            List<AbsSeekBarDrawer> listLJJJJI2 = c1682540tmD.LJJJJI();
            if (listLJJJJI2 != null) {
                listLJJJJI2.add(new LandscapeOSeekbarPaymentPreviewDrawer());
            }
            if (objectRef.element == 0) {
                objectRef.element = C09CR.LIZ(getUiManager(), C2337208z1.class);
            }
            ILongVideoPlusService.LIZ.getClass();
            Object objLJJIFFI = ILongVideoPlusService.Companion.LIZ().LJJIFFI(objectRef.element);
            if ((objLJJIFFI instanceof AbsSeekBarDrawer) && objLJJIFFI != null && (listLJJJJI = c1682540tmD.LJJJJI()) != 0) {
                listLJJJJI.add(objLJJIFFI);
            }
            OSeekbarUIModule oSeekbarUIModuleLJIILJJIL = C1682540tmD.LJIILJJIL(c1682540tmD);
            if (oSeekbarUIModuleLJIILJJIL != null) {
                listMutableListOf.add(oSeekbarUIModuleLJIILJJIL);
            }
        }
        listMutableListOf.add(new LandscapeLockSeekBarModule());
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (LandscapeLayoutUIOpt.LIZJ()) {
            i = R.layout.__res_0x7f0d22fa;
        } else {
            i = R.layout.__res_0x7f0d22f9;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
