package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.above;

import X.C1682540tmD;
import X.C1682550tmE;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.settings.FeedVideoSeekBarLargeModeExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oseekbar.model.ChapterConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.FramePreviewConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.uimodule.OSeekbarContainerUIModule;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public final class LandscapeThumbModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeThumbModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public LandscapeThumbModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        if (getUiManager().getFragment() == null) {
            return null;
        }
        C1682540tmD c1682540tmD = new C1682540tmD("landscape_thumb");
        c1682540tmD.LIZIZ.b = Integer.valueOf(R.layout.__res_0x7f0d234a);
        OSeekbarConfig oSeekbarConfig = c1682540tmD.LIZIZ;
        oSeekbarConfig.f = false;
        oSeekbarConfig.getSeekbarConfig().LIZIZ = Integer.valueOf(R.layout.__res_0x7f0d2349);
        c1682540tmD.LJJJJJL(R.layout.__res_0x7f0d234b);
        int i = C1682550tmE.LIZIZ;
        c1682540tmD.LJIJJ(i);
        c1682540tmD.LJJII(520093695);
        int i2 = C1682550tmE.LIZJ;
        c1682540tmD.LJIL(i2);
        c1682540tmD.LJJ(i2);
        int i3 = C1682550tmE.LIZLLL;
        c1682540tmD.LJJIIZ(i3, i3);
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
        c1682540tmD.LJIIJJI(i3, i3);
        c1682540tmD.LJIIJ(i);
        c1682540tmD.LJIIIZ(-1);
        c1682540tmD.LJFF(NitaOptAB.OPEN_ALL);
        c1682540tmD.LIZIZ(872415231);
        c1682540tmD.LJJIJ(i2);
        c1682540tmD.LJJIZ();
        c1682540tmD.LJJIJIIJIL(i2);
        c1682540tmD.LJJIJIL(i2);
        int i4 = C1682550tmE.LJFF;
        c1682540tmD.LJJJIL(i4, i4);
        c1682540tmD.LJJJI(i2);
        c1682540tmD.LJJJ(-1);
        c1682540tmD.LJJIIZI(872415231);
        c1682540tmD.LJJIJLIJ(NitaOptAB.OPEN_ALL);
        c1682540tmD.LIZIZ.getSeekbarConfig().LJII = true;
        c1682540tmD.LJJJJ(false);
        c1682540tmD.LIZIZ.getSeekbarConfig().setEnableTimeOut(false);
        c1682540tmD.LIZIZ.getSeekbarConfig().LJIILL = false;
        c1682540tmD.LIZIZ.e = true;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 220, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        FramePreviewConfig framePreviewConfig2 = c1682540tmD.LIZIZ.getFramePreviewConfig();
        if (framePreviewConfig2 != null) {
            framePreviewConfig2.b = Integer.valueOf(iRoundToInt);
        }
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 112, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        FramePreviewConfig framePreviewConfig3 = c1682540tmD.LIZIZ.getFramePreviewConfig();
        if (framePreviewConfig3 != null) {
            framePreviewConfig3.c = Integer.valueOf(iRoundToInt2);
        }
        OSeekbarConfig oSeekbarConfig2 = c1682540tmD.LIZIZ;
        if (oSeekbarConfig2 != null) {
            oSeekbarConfig2.f11465m = true;
        }
        ImageView.ScaleType scrollType = ImageView.ScaleType.CENTER_CROP;
        Intrinsics.checkNotNullParameter(scrollType, "scrollType");
        FramePreviewConfig framePreviewConfig4 = c1682540tmD.LIZIZ.getFramePreviewConfig();
        if (framePreviewConfig4 != null) {
            framePreviewConfig4.d = scrollType;
        }
        AFLambdaS353S0000000_1 chapterTextCustomer = AFLambdaS353S0000000_1.get$arr$(331);
        Intrinsics.checkNotNullParameter(chapterTextCustomer, "chapterTextCustomer");
        ChapterConfig chapterConfig = c1682540tmD.LIZIZ.getChapterConfig();
        if (chapterConfig != null) {
            chapterConfig.f = chapterTextCustomer;
        }
        if (FeedVideoSeekBarLargeModeExp.LIZ()) {
            c1682540tmD.LJIILLIIL(TypedValue.applyDimension(1, 12 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            c1682540tmD.LJIILL(TypedValue.applyDimension(1, 15 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f = 16;
            c1682540tmD.LJJJJL(TypedValue.applyDimension(1, RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f) * f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0);
            c1682540tmD.LJJJJLL(TypedValue.applyDimension(1, f * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0);
            c1682540tmD.LJJJJLI(TuplesKt.to(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))));
        }
        OSeekbarContainerUIModule oSeekbarContainerUIModuleLJIILIIL = c1682540tmD.LJIILIIL();
        if (oSeekbarContainerUIModuleLJIILIIL == null) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(oSeekbarContainerUIModuleLJIILIIL);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }
}
