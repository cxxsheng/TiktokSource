package com.ss.android.ugc.aweme.pad_impl.feed;

import X.C0IIG;
import X.C109X;
import X.C1227850hwq;
import X.C1299580joX;
import X.C1919570zwW;
import X.C1I11;
import X.C21647519h0;
import X.C781160Udr;
import X.InterfaceC1297170jke;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService;
import com.ss.android.ugc.aweme.pad_impl.experiment.LargeScreenCommonExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.business.feed.progress_bar.PadProgressBarHotAreaExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.business.feed.progress_bar.PadSeekBarHotZoneAB;
import com.ss.android.ugc.aweme.pad_impl.feed.component.MPFPadCommonComponent;
import com.ss.android.ugc.aweme.pad_impl.feed.module.PadBusinessControlModule;
import com.ss.android.ugc.aweme.pad_impl.feed.module.PadFeedItemLeftBreakPointModule;
import com.ss.android.ugc.aweme.pad_impl.feed.seekbar.PadSeekbarBaselineCalculator;
import com.ss.android.ugc.aweme.pad_impl.feed.seekbar.PadStoryProgressBarStyleExperiment;
import com.ss.android.ugc.aweme.pad_impl.feed.unread.PadReplaceUnreadExperiment;
import com.ss.android.ugc.aweme.pad_impl.feed.unread.ReplaceRequestDispatcher;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS187S0101000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PadBusinessFeedServiceImpl implements IPadBusinessFeedService {
    public static volatile PadBusinessFeedServiceImpl LIZ;

    public static PadBusinessFeedServiceImpl LJIJ() {
        if (LIZ == null) {
            synchronized (PadBusinessFeedServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadBusinessFeedServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final boolean LJII() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final int LJIIJ() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final QUIModule LJIILLIIL(View mLandscapeEnterContainer, View mLeftAboveView, View mBarrageContainer) {
        Intrinsics.checkNotNullParameter(mLandscapeEnterContainer, "mLandscapeEnterContainer");
        Intrinsics.checkNotNullParameter(mLeftAboveView, "mLeftAboveView");
        Intrinsics.checkNotNullParameter(mBarrageContainer, "mBarrageContainer");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final Object LIZJ() {
        return new MPFPadCommonComponent();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final QUIModule LJFF() {
        return new PadBusinessControlModule(0);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final void LIZ() {
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = C21647519h0.LIZ;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final boolean LJ() {
        if (LargeScreenCommonExperiment.LIZ().LJIILL() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final boolean LJIILJJIL() {
        if (LargeScreenCommonExperiment.LIZ().LJII() == 1) {
            return true;
        }
        return false;
    }

    public static IPadBusinessFeedService LJIIZILJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadBusinessFeedService.class, false);
        if (serviceFromMap != null) {
            return (IPadBusinessFeedService) serviceFromMap;
        }
        return LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final boolean LJIILL() {
        Lazy lazy = PadStoryProgressBarStyleExperiment.LIZ;
        if (((Number) PadStoryProgressBarStyleExperiment.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final boolean LJIILIIL() {
        C1919570zwW c1919570zwW = (C1919570zwW) PadProgressBarHotAreaExperiment.LIZ.getValue();
        if ((c1919570zwW != null && c1919570zwW.LIZIZ()) || ((C1919570zwW) PadSeekBarHotZoneAB.LIZIZ.getValue()).LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final Pair<Integer, Integer> LJIIIIZZ() {
        int iLIZLLL;
        Lazy lazy = PadProgressBarHotAreaExperiment.LIZ;
        Lazy lazy2 = PadSeekBarHotZoneAB.LIZIZ;
        if (((C1919570zwW) lazy2.getValue()).LIZIZ()) {
            return new Pair<>(Integer.valueOf(((C1919570zwW) lazy2.getValue()).LIZLLL()), Integer.valueOf(((C1919570zwW) lazy2.getValue()).LIZ()));
        }
        Lazy lazy3 = PadProgressBarHotAreaExperiment.LIZ;
        C1919570zwW c1919570zwW = (C1919570zwW) lazy3.getValue();
        int iLIZ = 40;
        if (c1919570zwW != null) {
            iLIZLLL = c1919570zwW.LIZLLL();
        } else {
            iLIZLLL = 40;
        }
        Integer numValueOf = Integer.valueOf(iLIZLLL);
        C1919570zwW c1919570zwW2 = (C1919570zwW) lazy3.getValue();
        if (c1919570zwW2 != null) {
            iLIZ = c1919570zwW2.LIZ();
        }
        return new Pair<>(numValueOf, Integer.valueOf(iLIZ));
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final void LJIIIZ(int i) {
        C1299580joX.LIZJ = i;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final QUIModule LIZLLL(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return new PadFeedItemLeftBreakPointModule(rootView);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final Function4<Boolean, String, Object, Function4<? super String, ? super Boolean, ? super Boolean, ? super Integer, Unit>, Unit> LJIIL(int i) {
        if (!LJ()) {
            return (PadBusinessFeedServiceImpl$newSeekbarBaselineOffsetCalculator$1) new Function4<Boolean, String, Object, Function4<? super String, ? super Boolean, ? super Boolean, ? super Integer, ? extends Unit>, Unit>() { // from class: com.ss.android.ugc.aweme.pad_impl.feed.PadBusinessFeedServiceImpl$newSeekbarBaselineOffsetCalculator$1
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, Object obj, Function4<? super String, ? super Boolean, ? super Boolean, ? super Integer, ? extends Unit> function4) {
                    Intrinsics.checkNotNullParameter(function4, "<unused var>");
                    return Unit.INSTANCE;
                }
            };
        }
        return new PadSeekbarBaselineCalculator(i);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final void LIZIZ(Fragment feedRecommendFragment) {
        final FragmentActivity activity;
        Intrinsics.checkNotNullParameter(feedRecommendFragment, "feedRecommendFragment");
        if (((C781160Udr) PadReplaceUnreadExperiment.LIZIZ.getValue()).LIZIZ() && (activity = feedRecommendFragment.getActivity()) != null) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1227850hwq c1227850hwq = new C1227850hwq(activity);
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.19gz
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    Integer num;
                    Integer num2;
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    if (ActivityStack.getMainActivity() == ActivityStack.getTopActivity()) {
                        C788130Up6 c788130Up6 = C788130Up6.LIZ;
                        FragmentActivity fragmentActivity = activity;
                        c788130Up6.getClass();
                        InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, fragmentActivity);
                        if (interfaceC1005800cAh != null && interfaceC1005800cAh.isUnderRecommendFeed()) {
                            if (C21647519h0.LIZIZ != null && C21647519h0.LIZJ != null) {
                                DuxWindowAdaptManager duxWindowAdaptManager2 = DuxWindowAdaptManager.INSTANCE;
                                FragmentActivity fragmentActivity2 = activity;
                                duxWindowAdaptManager2.getClass();
                                int iLJIIL = DuxWindowAdaptManager.LJIIL(fragmentActivity2);
                                Integer num3 = C21647519h0.LIZIZ;
                                if ((num3 == null || iLJIIL != num3.intValue()) && (iLJIIL != 2 ? !(iLJIIL != 1 || (num = C21647519h0.LIZIZ) == null || num.intValue() != 2) : !((num2 = C21647519h0.LIZIZ) == null || num2.intValue() != 1)) && PadReplaceUnreadExperiment.LIZ("split_screen")) {
                                    ReplaceRequestDispatcher.LIZ(new ALambdaS187S0101000_44(iLJIIL, (Context) activity, 8), windowSizeUpdate.LIZIZ);
                                }
                                int iLJIIIIZZ = DuxWindowAdaptManager.LJIIIIZZ(activity);
                                Integer num4 = C21647519h0.LIZJ;
                                if ((num4 == null || iLJIIIIZZ != num4.intValue()) && PadReplaceUnreadExperiment.LIZ("fold_status")) {
                                    ReplaceRequestDispatcher.LIZ(new ALambdaS187S0101000_44(iLJIIL, (Context) activity, 8), windowSizeUpdate.LIZIZ);
                                }
                                windowSizeUpdate.LIZIZ.getWidth();
                                windowSizeUpdate.LIZIZ.getHeight();
                                if (windowSizeUpdate.LIZIZ.getWidth() > windowSizeUpdate.LIZIZ.getHeight() && PadReplaceUnreadExperiment.LIZ("rotate")) {
                                    ReplaceRequestDispatcher.LIZ(new ALambdaS187S0101000_44(iLJIIL, (Context) activity, 8), windowSizeUpdate.LIZIZ);
                                }
                                C21647519h0.LIZIZ = Integer.valueOf(iLJIIL);
                                C21647519h0.LIZJ = Integer.valueOf(iLJIIIIZZ);
                                return;
                            }
                            DuxWindowAdaptManager duxWindowAdaptManager3 = DuxWindowAdaptManager.INSTANCE;
                            FragmentActivity fragmentActivity3 = activity;
                            duxWindowAdaptManager3.getClass();
                            C21647519h0.LIZIZ = Integer.valueOf(DuxWindowAdaptManager.LJIIL(fragmentActivity3));
                            C21647519h0.LIZJ = Integer.valueOf(DuxWindowAdaptManager.LJIIIIZZ(activity));
                            windowSizeUpdate.LIZIZ.getWidth();
                            windowSizeUpdate.LIZIZ.getHeight();
                        }
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            C21647519h0.LIZ = DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final void LJIIJJI(View view, Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        if (view != null && C0IIG.LIZ() && configuration.orientation == 2 && (view.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            C109X.LIZ("PadBusinessFeedService", "in pad mode,setDetailFragmentPanelLayout");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e5  */
    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(android.content.Context r24, android.view.View r25, com.ss.android.ugc.aweme.feed.model.Aweme r26, com.ss.android.ugc.aweme.feed.model.Video r27, int r28, int r29, X.C1665370tKW r30, com.ss.android.ugc.aweme.feed.model.OcrLocation r31, int r32, int r33, java.lang.String r34, Y.AObjectS828S0100000_40 r35) {
        /*
            Method dump skipped, instructions count: 1631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.feed.PadBusinessFeedServiceImpl.LJI(android.content.Context, android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.Video, int, int, X.0tKW, com.ss.android.ugc.aweme.feed.model.OcrLocation, int, int, java.lang.String, Y.AObjectS828S0100000_40):boolean");
    }
}
