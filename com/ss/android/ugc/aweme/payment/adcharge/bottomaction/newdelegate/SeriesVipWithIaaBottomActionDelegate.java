package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import X.C1690800tzX;
import X.C1691200u0B;
import X.C1691350u0Q;
import X.C1691750u14;
import X.C1692470u2E;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1696440u8d;
import X.InterfaceC1691210u0C;
import X.InterfaceC1691260u0H;
import Y.ACListenerS7S0300000_6;
import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability.BaseIaaBottomActionAbility;
import com.ss.android.ugc.aweme.payment.experiment.HarWithSeriesVipExperiment;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService;
import com.ss.android.ugc.aweme.playlet.service.RecommendSeriesFlowVMService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes28.dex */
public class SeriesVipWithIaaBottomActionDelegate extends BaseBottomActionDelegate implements InterfaceC1691210u0C, InterfaceC1691260u0H {
    public C1691750u14 LJIIIIZZ;
    public ViewModel LJIIIZ;
    public SeriesVipWithIaaBottomActionDelegateStatus LJIIJ;
    public CeWatchStatus LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;

    public void LIZIZ() {
    }

    public void LIZJ() {
    }

    public void LIZLLL() {
    }

    public final BaseIaaBottomActionAbility LJIIL() {
        return (BaseIaaBottomActionAbility) this.LJIILIIL.getValue();
    }

    public final C1691200u0B LJIJJLI() {
        return (C1691200u0B) this.LJIIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LIZ() {
        LJIIL().LJIILLIIL();
        LJIJJLI().LJ();
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = SeriesVipWithIaaBottomActionDelegateStatus.NONE;
        super.LIZ();
    }

    public final CeWatchStatus LJIIIZ() {
        Aweme aweme;
        PreviewConfig previewConfigLJIJI;
        if (this.LJIIJJI == CeWatchStatus.NO_TRY && (aweme = this.LIZLLL) != null && (previewConfigLJIJI = C1693080u3D.LJIJI(aweme)) != null && previewConfigLJIJI.isPreview) {
            return CeWatchStatus.TRY;
        }
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIILLIIL() {
        if (C1690800tzX.LIZIZ(this.LIZLLL) && C1692470u2E.LJFF(this.LIZLLL)) {
            if (!LJJIII() && !LJJII()) {
                LJJIFFI();
            }
            if (this.LJIIJ == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL) {
                this.LJI.postDelayed(new Runnable() { // from class: X.0u0a
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJII();
                    }
                }, 1000L);
            }
        }
    }

    public final boolean LJJIFFI() {
        Aweme aweme;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        EntertainmentButtonInfo entertainmentButtonInfo;
        EntertainmentUIConfig entertainmentUIConfig3;
        List<EntertainmentButtonInfo> list3;
        EntertainmentButtonInfo entertainmentButtonInfo2;
        LifecycleCoroutineScope lifecycleScope;
        if (this.LJIIJ != SeriesVipWithIaaBottomActionDelegateStatus.NONE || (aweme = this.LIZLLL) == null || (entertainmentUIConfig = aweme.entertainmentUiConfig) == null || (list = entertainmentUIConfig.flowBottomButtons) == null || list.size() != 2) {
            return false;
        }
        this.LJIIJ = SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_DOUBLE;
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesVipWithIaaBottomActionDelegate$tryMoveToPreviewCurrentDouble$1(this, null), 3, null);
        }
        Aweme aweme2 = this.LIZLLL;
        if (aweme2 != null && (entertainmentUIConfig3 = aweme2.entertainmentUiConfig) != null && (list3 = entertainmentUIConfig3.flowBottomButtons) != null && (entertainmentButtonInfo2 = list3.get(0)) != null) {
            LJIL(entertainmentButtonInfo2, false);
        }
        Aweme aweme3 = this.LIZLLL;
        if (aweme3 != null && (entertainmentUIConfig2 = aweme3.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.flowBottomButtons) != null && (entertainmentButtonInfo = list2.get(1)) != null) {
            LJIL(entertainmentButtonInfo, true);
        }
        return true;
    }

    public final boolean LJJIII() {
        Aweme aweme;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        EntertainmentButtonInfo entertainmentButtonInfo;
        LifecycleCoroutineScope lifecycleScope;
        if (this.LJIIJ != SeriesVipWithIaaBottomActionDelegateStatus.NONE || !C1693090u3E.LJIL(this.LIZLLL) || (aweme = this.LIZLLL) == null || (entertainmentUIConfig = aweme.entertainmentUiConfig) == null || (list = entertainmentUIConfig.flowBottomButtons) == null || list.size() != 1) {
            return false;
        }
        this.LJIIJ = SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL;
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesVipWithIaaBottomActionDelegate$tryMoveToPreviewCurrentSingleNormal$1(this, null), 3, null);
        }
        Aweme aweme2 = this.LIZLLL;
        if (aweme2 != null && (entertainmentUIConfig2 = aweme2.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.flowBottomButtons) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
            LJIL(entertainmentButtonInfo, false);
        }
        return true;
    }

    public final boolean LJJII() {
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        LifecycleCoroutineScope lifecycleScope;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        EntertainmentUIConfig entertainmentUIConfig3;
        List<EntertainmentButtonInfo> list3;
        EntertainmentButtonInfo entertainmentButtonInfo2;
        LifecycleCoroutineScope lifecycleScope2;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus2 = SeriesVipWithIaaBottomActionDelegateStatus.NONE;
        if (seriesVipWithIaaBottomActionDelegateStatus != seriesVipWithIaaBottomActionDelegateStatus2 && seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL) {
            return false;
        }
        if (seriesVipWithIaaBottomActionDelegateStatus == seriesVipWithIaaBottomActionDelegateStatus2) {
            Aweme aweme = this.LIZLLL;
            if (aweme == null || (entertainmentUIConfig2 = aweme.entertainmentUiConfig) == null || (list2 = entertainmentUIConfig2.flowBottomButtons) == null || list2.size() != 1) {
                return false;
            }
            this.LJIIJ = SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_HIGHLIGHT;
            LifecycleOwner lifecycleOwnerLJ = LJ();
            if (lifecycleOwnerLJ != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new SeriesVipWithIaaBottomActionDelegate$tryMoveToPreviewCurrentSingleHighlight$1(this, null), 3, null);
            }
            Aweme aweme2 = this.LIZLLL;
            if (aweme2 != null && (entertainmentUIConfig3 = aweme2.entertainmentUiConfig) != null && (list3 = entertainmentUIConfig3.flowBottomButtons) != null && (entertainmentButtonInfo2 = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
                LJIL(entertainmentButtonInfo2, true);
            }
            return true;
        }
        if (seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL) {
            return false;
        }
        this.LJIIJ = SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_HIGHLIGHT;
        LifecycleOwner lifecycleOwnerLJ2 = LJ();
        if (lifecycleOwnerLJ2 != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ2)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesVipWithIaaBottomActionDelegate$tryMoveToPreviewCurrentSingleHighlight$3(this, null), 3, null);
        }
        Aweme aweme3 = this.LIZLLL;
        if (aweme3 != null && (entertainmentUIConfig = aweme3.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            LJIL(entertainmentButtonInfo, true);
        }
        return true;
    }

    public final void LJJI(SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus) {
        Intrinsics.checkNotNullParameter(seriesVipWithIaaBottomActionDelegateStatus, "<set-?>");
        this.LJIIJ = seriesVipWithIaaBottomActionDelegateStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesVipWithIaaBottomActionDelegate(IFeedBottomBtnAbility feedBottomBtnAbility) {
        super(feedBottomBtnAbility);
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        this.LJIIJ = SeriesVipWithIaaBottomActionDelegateStatus.NONE;
        this.LJIIJJI = CeWatchStatus.NO_TRY;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedBottomBtnAbility, 753));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedBottomBtnAbility, 752));
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIJ(DuxTextView duxTextView) {
        Aweme aweme;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        EntertainmentButtonInfo entertainmentButtonInfo2;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
        if (seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL) {
            Aweme aweme2 = this.LIZLLL;
            if (aweme2 != null && (entertainmentUIConfig2 = aweme2.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.flowBottomButtons) != null && (entertainmentButtonInfo2 = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                if (duxTextView != null) {
                    duxTextView.setText(entertainmentButtonInfo2.text);
                }
                if (HarWithSeriesVipExperiment.LIZ().length() > 0 && entertainmentButtonInfo2.type == 2 && C1696440u8d.LIZ()) {
                    if (duxTextView != null) {
                        duxTextView.setText(HarWithSeriesVipExperiment.LIZ());
                    } else {
                        return;
                    }
                } else if (duxTextView == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, this, entertainmentButtonInfo2, 42));
                return;
            }
            return;
        }
        if (seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_HIGHLIGHT && (aweme = this.LIZLLL) != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            if (duxTextView != null) {
                duxTextView.setText(entertainmentButtonInfo.text);
            }
            if (HarWithSeriesVipExperiment.LIZ().length() > 0 && entertainmentButtonInfo.type == 2 && C1696440u8d.LIZ()) {
                if (duxTextView != null) {
                    duxTextView.setText(HarWithSeriesVipExperiment.LIZ());
                } else {
                    return;
                }
            } else if (duxTextView == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, this, entertainmentButtonInfo, 43));
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIJJ(FeedPlayProgressParam param, String str) {
        PreviewConfig previewConfigLJIJI;
        PreviewConfig previewConfigLJIJI2;
        CeWatchStatus ceWatchStatus;
        Intrinsics.checkNotNullParameter(param, "param");
        Aweme aweme = this.LIZLLL;
        if (aweme != null && (previewConfigLJIJI = C1693080u3D.LJIJI(aweme)) != null) {
            long j = previewConfigLJIJI.endTime;
            Aweme aweme2 = this.LIZLLL;
            if (aweme2 != null && (previewConfigLJIJI2 = C1693080u3D.LJIJI(aweme2)) != null) {
                long j2 = previewConfigLJIJI2.startTime;
                long jLJ = param.LJ();
                if (j2 <= jLJ && jLJ <= j) {
                    ceWatchStatus = CeWatchStatus.TRY;
                } else {
                    ceWatchStatus = CeWatchStatus.TRY_END;
                }
                this.LJIIJJI = ceWatchStatus;
            }
        }
    }

    public final void LJIL(EntertainmentButtonInfo buttonInfo, boolean z) {
        CeButtonStatus ceButtonStatus;
        boolean z2;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        if (z) {
            ceButtonStatus = CeButtonStatus.EMPHASIZE;
        } else {
            ceButtonStatus = CeButtonStatus.TRANSPARENT;
        }
        CeWatchStatus ceWatchStatusLJIIIZ = LJIIIZ();
        CePaidEntrance cePaidEntrance = CePaidEntrance.TRY_BUTTON;
        Aweme aweme = this.LIZLLL;
        if (aweme != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && list.size() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1691350u0Q c1691350u0Q = new C1691350u0Q(ceButtonStatus, ceWatchStatusLJIIIZ, cePaidEntrance, z2);
        int i = buttonInfo.type;
        if (i == 1) {
            LJIIL().LJIIJJI(c1691350u0Q);
        } else if (i == 2) {
            LJIJJLI().LIZLLL(c1691350u0Q);
        } else {
            if (i != CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue()) {
                return;
            }
            LJIIL().LJIILL();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIJI(DuxTextView duxTextView, DuxTextView duxTextView2) {
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        if (this.LJIIJ == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_DOUBLE) {
            Aweme aweme = this.LIZLLL;
            EntertainmentButtonInfo entertainmentButtonInfo2 = null;
            if (aweme != null && (entertainmentUIConfig2 = aweme.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.flowBottomButtons) != null) {
                entertainmentButtonInfo2 = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
            }
            if (entertainmentButtonInfo2 != null) {
                if (duxTextView != null) {
                    duxTextView.setText(entertainmentButtonInfo2.text);
                }
                if (HarWithSeriesVipExperiment.LIZ().length() > 0 && entertainmentButtonInfo2.type == 2 && C1696440u8d.LIZ()) {
                    if (duxTextView != null) {
                        duxTextView.setText(HarWithSeriesVipExperiment.LIZ());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, this, entertainmentButtonInfo2, 40));
                    }
                } else if (duxTextView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, this, entertainmentButtonInfo2, 40));
                }
            }
            Aweme aweme2 = this.LIZLLL;
            if (aweme2 != null && (entertainmentUIConfig = aweme2.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && (entertainmentButtonInfo = list.get(1)) != null) {
                if (duxTextView2 != null) {
                    duxTextView2.setText(entertainmentButtonInfo.text);
                }
                if (HarWithSeriesVipExperiment.LIZ().length() > 0 && entertainmentButtonInfo.type == 2 && C1696440u8d.LIZ()) {
                    if (duxTextView2 != null) {
                        duxTextView2.setText(HarWithSeriesVipExperiment.LIZ());
                    } else {
                        return;
                    }
                } else if (duxTextView2 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS7S0300000_6(duxTextView2, this, entertainmentButtonInfo, 41));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIILL(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        ViewModel viewModelLIZIZ;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LJIILL(qContext, videoItemParams, aweme);
        this.LJIIIIZZ = (C1691750u14) ViewModelProviders.of(qContext.activity()).get(C1691750u14.class);
        this.LJIIJ = SeriesVipWithIaaBottomActionDelegateStatus.NONE;
        IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ = RecommendSeriesFlowVMService.LJIIIIZZ();
        if (iRecommondSeriesFlowVMServiceLJIIIIZZ != null) {
            viewModelLIZIZ = iRecommondSeriesFlowVMServiceLJIIIIZZ.LIZIZ(videoItemParams.fragment);
        } else {
            viewModelLIZIZ = null;
        }
        this.LJIIIZ = viewModelLIZIZ;
        LJIJJLI().LIZIZ(qContext, videoItemParams, aweme);
        C1691200u0B c1691200u0BLJIJJLI = LJIJJLI();
        c1691200u0BLJIJJLI.getClass();
        c1691200u0BLJIJJLI.f.add(this);
        LJIIL().LIZIZ(qContext, videoItemParams, aweme);
        BaseIaaBottomActionAbility baseIaaBottomActionAbilityLJIIL = LJIIL();
        baseIaaBottomActionAbilityLJIIL.getClass();
        baseIaaBottomActionAbilityLJIIL.g.add(this);
    }

    public final void LJJ(EntertainmentButtonInfo buttonInfo, boolean z, BtnUnitType btnUnitType) {
        CeButtonStatus ceButtonStatus;
        boolean z2;
        Context context;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        Intrinsics.checkNotNullParameter(btnUnitType, "btnUnitType");
        if (z) {
            ceButtonStatus = CeButtonStatus.EMPHASIZE;
        } else {
            ceButtonStatus = CeButtonStatus.TRANSPARENT;
        }
        CeWatchStatus ceWatchStatusLJIIIZ = LJIIIZ();
        CePaidEntrance cePaidEntrance = CePaidEntrance.TRY_BUTTON;
        Aweme aweme = this.LIZLLL;
        if (aweme != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && list.size() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1691350u0Q c1691350u0Q = new C1691350u0Q(ceButtonStatus, ceWatchStatusLJIIIZ, cePaidEntrance, z2);
        int i = buttonInfo.type;
        String eventType = null;
        if (i == 1) {
            LJIIL().LJIIZILJ(c1691350u0Q);
            BaseIaaBottomActionAbility.LJIIIZ(LJIIL(), c1691350u0Q, null, null, 6);
            return;
        }
        if (i == 2) {
            LJIJJLI().LJIIIIZZ(buttonInfo.schema, cePaidEntrance);
            LJIJJLI().LIZJ(c1691350u0Q, btnUnitType);
            return;
        }
        if (i != CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue()) {
            return;
        }
        String str = buttonInfo.schema;
        QContext qContext = this.LJFF;
        if (qContext != null) {
            context = qContext.context();
        } else {
            context = null;
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        Aweme aweme2 = this.LIZLLL;
        VideoItemParams videoItemParams = this.LJ;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        }
        NewIAAClickFreeUtil.LIZIZ(str, context, lifecycleOwnerLJ, aweme2, eventType, this.LJIIIIZZ, this.LJIIIZ, "new_iaa_click_free_watch_btn", null);
        LJIIL().LJIIL(btnUnitType);
    }
}
