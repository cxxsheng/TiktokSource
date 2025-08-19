package com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.module;

import X.C1682540tmD;
import X.C2229508he;
import X.C2230208hl;
import Y.AObserverS238S0100000_4;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.EntStyle;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeConfig;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.presenter.abs.BaseFeedVideoPlayerCtrlPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.presenter.player.adaptation.FeedVideoPlayerCtrlAdaptionPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.presenter.player.duration.FeedVideoPlayerCtrlDurationPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.presenter.player.seekbar.FeedVideoPlayerModeSeekBarPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.o.oseekbar.model.SeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class FeedVideoPlayerCtrlModeRootModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedVideoPlayerCtrlModeRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 0;
    }

    public FeedVideoPlayerCtrlModeRootModule() {
        super(R.id._4hi_res_0x7f0ac5d9);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new FeedVideoPlayerModeSeekBarPresenter());
        qGroupPresenter2.add(new BaseFeedVideoPlayerCtrlPresenter() { // from class: X.08c7
            @Override // X.C1348700l5l
            public final void LJJIJLIJ(Fragment fragment) {
                QLiveData<Boolean> qLiveDataPi1;
                if (fragment == null) {
                    return;
                }
                IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                InterfaceC2038207rt interfaceC2038207rtU0 = iDanmakuServiceLIZ.u0((C1025120cfr) fragment);
                if (interfaceC2038207rtU0 != null && (qLiveDataPi1 = interfaceC2038207rtU0.pi1()) != null) {
                    qLiveDataPi1.observe(fragment, new AObserverS238S0100000_4(this, 100));
                }
            }
        });
        qGroupPresenter2.add(new FeedVideoPlayerCtrlAdaptionPresenter());
        qGroupPresenter2.add(R.id._4ht_res_0x7f0ac5e4, new C2229508he());
        if (FeedVideoPlayerCtrlModeConfig.LIZ().LJII() == 1) {
            qGroupPresenter2.add(R.id._4hq_res_0x7f0ac5e1, new C2230208hl());
        } else {
            qGroupPresenter2.add(R.id._4hn_res_0x7f0ac5de, new C2230208hl());
        }
        qGroupPresenter2.add(R.id._4hl_res_0x7f0ac5dc, new FeedVideoPlayerCtrlDurationPresenter());
        qGroupPresenter2.add(R.id._4hs_res_0x7f0ac5e3, new BaseFeedVideoPlayerCtrlPresenter() { // from class: X.08c9
            /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
            @Override // X.C1348700l5l
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r4) {
                /*
                    r3 = this;
                    if (r4 == 0) goto L43
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
                    if (r0 == 0) goto L43
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L43
                    int r1 = r0.getWidth()
                    int r0 = r0.getHeight()
                    if (r1 <= r0) goto L44
                    X.0tT0 r1 = X.C1670630tT0.LIZ
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
                    r1.getClass()
                    boolean r0 = X.C1670630tT0.LIZJ(r0)
                    if (r0 == 0) goto L44
                    com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r1 = r3.getQuery()
                    r0 = 0
                    r1.LJJIJLIJ(r0)
                L2f:
                    com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r3.getQuery()
                    android.view.View r2 = r0.LJJIJL()
                    if (r2 == 0) goto L43
                    Y.ACListenerS18S0200000_4 r1 = new Y.ACListenerS18S0200000_4
                    r0 = 372(0x174, float:5.21E-43)
                    r1.<init>(r2, r3, r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
                L43:
                    return
                L44:
                    com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r3.getQuery()
                    r0.LJIIL()
                    goto L2f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2195408c9.LJJJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
            }
        });
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        C1682540tmD c1682540tmD = new C1682540tmD(0);
        c1682540tmD.LIZJ = R.id.ijb;
        c1682540tmD.LJJIIJ(ExtKt.LIZ(R.color.ConstTextInverse));
        float f = 8;
        c1682540tmD.LJJIIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJIIIZ(ExtKt.LIZ(R.color.ConstTextInverse));
        c1682540tmD.LJIIJJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJJJ(ExtKt.LIZ(R.color.ConstTextInverse));
        float f2 = 6;
        c1682540tmD.LJJJIL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJJJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJIIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJJIIJZLJL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJJIFFI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8CFFFFFF"));
        c1682540tmD.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8CFFFFFF"));
        c1682540tmD.LJJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF"));
        c1682540tmD.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40FFFFFF"));
        c1682540tmD.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40FFFFFF"));
        c1682540tmD.LJJIIZI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1FFFFFFF"));
        float f3 = 12;
        c1682540tmD.LJIJJLI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        SeekbarConfig activeSeekbarStyle = c1682540tmD.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null) {
            activeSeekbarStyle.LJII = iRoundToInt;
        }
        c1682540tmD.LJJIJIIJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        float f4 = 4;
        c1682540tmD.LJIJJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJIL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LIZLLL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJJIJIIJIL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJJIJIL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1682540tmD.LJJJJ(true);
        c1682540tmD.LIZIZ.getSeekbarConfig().LJIIL = true;
        c1682540tmD.LJJJJIZL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        arrayList.add(c1682540tmD.LJIILIIL());
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        QUIModule qUIModuleL0 = iDanmakuServiceLIZ.l0(R.id._4hr_res_0x7f0ac5e2, EntStyle.FeedPlayerMode, null);
        if (qUIModuleL0 != null) {
            arrayList.add(qUIModuleL0);
        }
        if (FeedVideoPlayerCtrlModeConfig.LIZ().LIZ() == 1) {
            arrayList.add(new FeedVideoPlayerCtrlAnchorGroupModule());
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0908, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
