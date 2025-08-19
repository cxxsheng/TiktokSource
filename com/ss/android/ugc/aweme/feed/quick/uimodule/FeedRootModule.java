package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1654000t2B;
import X.C1672760tWR;
import X.C21621719cq;
import X.C21623519d8;
import X.C428901eu;
import X.C816140VtB;
import X.InterfaceC1653570t1U;
import X.InterfaceC1653790t1q;
import X.InterfaceC816060Vt3;
import X.InterfaceC816100Vt7;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.FeedPaymentIAASlideModeExp;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.OfflineMode.OfflineSkylightModule;
import com.ss.android.ugc.aweme.feed.debug.DebugInfoModule;
import com.ss.android.ugc.aweme.feed.experiment.LPPEnableCleanModeAB;
import com.ss.android.ugc.aweme.feed.experiment.SearchTagViewLevelExp;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pick.DefaultRootModulePicker;
import com.ss.android.ugc.aweme.feed.pick.IRootModulePicker;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModePresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.uimodule.FeedDanmakuActivityLayerModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.CleanModeExitModule;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabGuideDisableOldExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeConfig;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.module.FeedVideoPlayerCtrlModeRootModule;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.avoid.FeedAvoidModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.avoid.ab.FeedAvoidExperiment;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.extension.QConfig;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.service.PaymentUIService;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class FeedRootModule extends QUIModule implements InterfaceC1653570t1U {
    public final IRootModulePicker a = DefaultRootModulePicker.LIZLLL();
    public final Set<IExtendFeedRootUIModuleExtension> b;
    public final BaseFeedPageParams c;
    public final VideoItemParams d;
    public final View e;
    public final View f;
    public final int g;
    public final QGroupPresenter2 h;
    public final FeedRootModuleConfig i;
    public final LegacyParams j;
    public List<QUIModule> k;
    public final List<InterfaceC1653790t1q> l;

    /* renamed from: m, reason: collision with root package name */
    public CleanModePresenter f10059m;
    public InterfaceC816100Vt7 n;
    public View o;
    public int p;
    public int q;
    public String r;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x026b  */
    /* JADX WARN: Type inference failed for: r26v0, types: [com.ss.android.ugc.aweme.feed.quick.uimodule.FeedRootModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.List] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.kiwi.ui.QUIModule> subModules() {
        /*
            Method dump skipped, instructions count: 3002
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.uimodule.FeedRootModule.subModules():java.util.List");
    }

    public final List<QUIModule> LJIJ() {
        ArrayList arrayList = new ArrayList();
        if (this.r.equals("homepage_square")) {
            FeedC2InternalGuideModule.a.getClass();
            if (!C21623519d8.LIZ()) {
                arrayList.add(new FeedC2InternalGuideModule());
            }
        }
        if (!FluxExp.LJFF() && this.i.LJJIIZI) {
            arrayList.add(new FeedStickerModule(R.id.p_x, this.j, this.f));
        }
        Lazy lazy = FeedAvoidExperiment.LIZ;
        String str = this.r;
        if (((Boolean) FeedAvoidExperiment.LIZJ.getValue()).booleanValue() || (((Boolean) FeedAvoidExperiment.LIZIZ.getValue()).booleanValue() && "homepage_hot" == str)) {
            arrayList.add(new FeedAvoidModule());
        }
        DebugInfoModule.a.getClass();
        if (!DebugInfoModule.b) {
            arrayList.add(new DebugInfoModule());
        }
        FeedRootModuleConfig feedRootModuleConfig = this.i;
        if (!feedRootModuleConfig.LIZJ && !feedRootModuleConfig.LJ && !feedRootModuleConfig.LIZLLL && !feedRootModuleConfig.LJFF && !feedRootModuleConfig.LJIILIIL && TextUtils.equals(feedRootModuleConfig.LIZIZ, "homepage_familiar") && !C21621719cq.LJIJJLI(feedRootModuleConfig.LJII) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.h_l_res_0x7f0a3907) != null) {
            arrayList.add(FamiliarTabService.INSTANCE.getLastReadDataManager().LIZJ());
        }
        this.i.getClass();
        if (FeedRootModuleConfig.LIZ()) {
            arrayList.add(new FullFeedPoiModule());
        }
        arrayList.add(new FeedBottomSnackBarModule());
        if (FeedVideoPlayerCtrlModeManager.LIZ()) {
            FeedRootModuleConfig feedRootModuleConfig2 = this.i;
            feedRootModuleConfig2.getClass();
            List<String> listLIZIZ = FeedVideoPlayerCtrlModeConfig.LIZ().LIZIZ();
            if (listLIZIZ == null) {
                listLIZIZ = new ArrayList<>();
            }
            if (listLIZIZ.contains(feedRootModuleConfig2.LIZIZ)) {
                arrayList.add(new FeedVideoPlayerCtrlModeRootModule());
            }
        }
        arrayList.add(new FeedDanmakuActivityLayerModule());
        if (FeedPaymentIAASlideModeExp.LIZ() && TextUtils.equals("playlet", this.r)) {
            arrayList.add(PaymentUIService.LJIILL().LIZJ());
        }
        if (!FeedTabGuideDisableOldExperiment.LIZ() && this.i.LJJIIZ) {
            arrayList.add(new TabLandGuideModule(this.e));
        }
        if (LPPEnableCleanModeAB.LIZ()) {
            arrayList.add(new CleanModeExitModule(this.e));
        }
        if (C428901eu.LIZ()) {
            arrayList.add(new OfflineSkylightModule());
        }
        if (((Boolean) SearchTagViewLevelExp.LIZ.getValue()).booleanValue()) {
            arrayList.add(SearchEntranceService.INSTANCE.getVideoFeedSearchTag(R.id.ij6));
        }
        return arrayList;
    }

    @Override // X.InterfaceC1653570t1U
    public final void LJIILIIL(InterfaceC1653790t1q interfaceC1653790t1q) {
        ((ArrayList) this.l).add(interfaceC1653790t1q);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return C816140VtB.LIZIZ(qModel, this.i);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        super.init(context);
        if (((Boolean) FeedRootModuleInitOpt.LIZ.getValue()).booleanValue()) {
            LJIJJLI((ViewGroup) this.e, this.i, this.f, this.d);
        }
    }

    public final void LJIIZILJ(List list) {
        FeedRootModuleConfig feedRootModuleConfig = this.i;
        int i = 0;
        if (feedRootModuleConfig.LJIILJJIL && !feedRootModuleConfig.LJI) {
            Set<String> setKeySet = FeedPinchService.INSTANCE.getPinchModeWhiteListModule().keySet();
            while (true) {
                ArrayList arrayList = (ArrayList) list;
                if (i >= arrayList.size()) {
                    break;
                }
                List<QUIModule> listSubModules = ((QUIModule) arrayList.get(i)).subModules();
                if (setKeySet != null && setKeySet.size() != 0 && listSubModules != null && listSubModules.size() != 0) {
                    Iterator<QUIModule> it = listSubModules.iterator();
                    while (it.hasNext()) {
                        if (!setKeySet.contains(it.next().getClass().getName())) {
                            it.remove();
                        }
                    }
                }
                i++;
            }
        }
        C1654000t2B.LIZIZ(this, list, this.l);
        if (this.i.LJJIJIIJIL) {
            ArrayList arrayList2 = (ArrayList) list;
            if (!arrayList2.isEmpty()) {
                QConfig qConfigLIZ = C1672760tWR.LIZ();
                Intrinsics.checkNotNull(qConfigLIZ);
                InterfaceC816060Vt3 interfaceC816060Vt3LJI = qConfigLIZ.LJI();
                Set<String> setLIZIZ = interfaceC816060Vt3LJI.LIZIZ();
                Set<String> setLIZJ = interfaceC816060Vt3LJI.LIZJ();
                int iLIZ = interfaceC816060Vt3LJI.LIZ();
                if (setLIZIZ.isEmpty() && setLIZJ.isEmpty()) {
                    return;
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    QUIModule qUIModule = (QUIModule) it2.next();
                    if (iLIZ == 1) {
                        if (!setLIZIZ.contains(qUIModule.moduleName())) {
                            it2.remove();
                        }
                    } else if (iLIZ == 2 && setLIZJ.contains(qUIModule.moduleName())) {
                        it2.remove();
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(android.view.ViewGroup r15, com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig r16, android.view.View r17, com.ss.android.ugc.aweme.feed.model.VideoItemParams r18) {
        /*
            Method dump skipped, instructions count: 734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.uimodule.FeedRootModule.LJIJJLI(android.view.ViewGroup, com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig, android.view.View, com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    public FeedRootModule(View view, int i, FeedRootModuleConfig feedRootModuleConfig, LegacyParams legacyParams, View view2, BaseFeedPageParams baseFeedPageParams, VideoItemParams videoItemParams) {
        ServiceManager.get();
        this.b = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extend_IExtendFeedRootUIModuleExtension(true);
        this.h = new QGroupPresenter2();
        this.l = new ArrayList();
        this.f10059m = null;
        this.p = 0;
        this.e = view;
        this.f = view2;
        this.g = i;
        this.i = feedRootModuleConfig;
        this.c = baseFeedPageParams;
        this.d = videoItemParams;
        this.j = legacyParams;
        if (!((Boolean) FeedRootModuleInitOpt.LIZ.getValue()).booleanValue()) {
            LJIJJLI((ViewGroup) view, feedRootModuleConfig, view2, videoItemParams);
        }
    }
}
