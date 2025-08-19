package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.seekbar;

import X.C1682540tmD;
import X.C1688500tvp;
import X.C2384211IEu;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.settings.FeedVideoSeekBarLargeModeExp;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxSeekBarBrandColorAdaptExp;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.SeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public final class PlayableCardSeekbarModuleV2 extends QUIModule {
    public final int a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PlayableCardSeekbarModuleV2";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    public PlayableCardSeekbarModuleV2() {
        super(R.id.sm_);
        this.a = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        C1682540tmD c1682540tmD = new C1682540tmD(0);
        c1682540tmD.LIZJ = R.id.tjt;
        c1682540tmD.LJJIIJ(R.color.transparent);
        float f = 0;
        c1682540tmD.LJJIIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJIIIZ(R.color.transparent);
        c1682540tmD.LJIIJJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJJJ(ExtKt.LIZ(R.color.ConstTextInverse));
        float f2 = 6;
        float f3 = 16;
        c1682540tmD.LJJJIL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJJJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJJIFFI(ExtKt.LIZ(R.color.__res_0x7f060156));
        c1682540tmD.LJI(ExtKt.LIZ(R.color.__res_0x7f060156));
        c1682540tmD.LJJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF"));
        c1682540tmD.LJIJI(ExtKt.LIZ(R.color.__res_0x7f0600fc));
        c1682540tmD.LIZIZ(ExtKt.LIZ(R.color.__res_0x7f0600fc));
        c1682540tmD.LJJIIZI(ExtKt.LIZ(R.color.__res_0x7f06009d));
        c1682540tmD.LJIJJLI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        SeekbarConfig activeSeekbarStyle = c1682540tmD.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null) {
            activeSeekbarStyle.LJII = iRoundToInt;
        }
        c1682540tmD.LJJIJIIJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJIJJ(this.a);
        c1682540tmD.LIZJ(this.a);
        c1682540tmD.LJIL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LIZLLL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        float f4 = 12;
        c1682540tmD.LJJIJIIJIL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJJIJIL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        float f5 = 46;
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        SeekbarConfig defaultSeekbarStyle = c1682540tmD.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null) {
            defaultSeekbarStyle.LJI = iRoundToInt2;
        }
        c1682540tmD.LJJIJL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        C1682540tmD.LJJJJJ(c1682540tmD, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 2);
        OSeekbarConfig oSeekbarConfig = c1682540tmD.LIZIZ;
        if (oSeekbarConfig != null) {
            oSeekbarConfig.n = true;
        }
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        SeekbarConfig activeSeekbarStyle2 = c1682540tmD.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle2 != null) {
            activeSeekbarStyle2.LJI = iRoundToInt3;
        }
        c1682540tmD.LJJJJ(true);
        c1682540tmD.LIZIZ.getSeekbarConfig().LJIIL = true;
        if (FeedVideoSeekBarLargeModeExp.LIZ()) {
            c1682540tmD.LJIILLIIL(TypedValue.applyDimension(1, f4 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            c1682540tmD.LJIILL(TypedValue.applyDimension(1, 15 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            c1682540tmD.LJJJJL(TypedValue.applyDimension(1, RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f) * f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0);
            c1682540tmD.LJJJJLL(TypedValue.applyDimension(1, f3 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0);
            c1682540tmD.LJJJJLI(TuplesKt.to(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))));
        }
        if (JxSeekBarBrandColorAdaptExp.LIZ()) {
            c1682540tmD.LJJIL(ViewExtentionKt.getResToColor(R.color.__res_0x7f060156));
        }
        return CollectionsKt__CollectionsJVMKt.listOf(c1682540tmD.LJIILIIL());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(R.id.tjt);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.seekbar.PlayableCardSeekbarModuleV2.onCreateView()");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 80);
        if (!C1688500tvp.LIZJ() || !C2384211IEu.LIZIZ.LJIIJ(context)) {
            View view = new View(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 80));
            view.setBackgroundResource(R.color.__res_0x7f0600d5);
            frameLayout.addView(view);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        return frameLayout;
    }
}
