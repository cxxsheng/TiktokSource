package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import X.C1684710tpi;
import X.C1690800tzX;
import X.C1691200u0B;
import X.C1691350u0Q;
import X.C1691750u14;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1696440u8d;
import X.C960800b07;
import X.InterfaceC1691210u0C;
import Y.ACListenerS7S0300000_6;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.experiment.HarWithSeriesVipExperiment;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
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
public final class SeriesVipBottomActionDelegate extends BaseBottomActionDelegate implements InterfaceC1691210u0C {
    public SeriesVipBottomActionDelegateStatus LJIIIIZZ;
    public CeWatchStatus LJIIIZ;
    public final Lazy LJIIJ;

    @Override // X.InterfaceC1691210u0C
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJI(DuxTextView duxTextView, DuxTextView duxTextView2) {
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LIZ() {
        LJIIIZ().LJ();
        this.LJIIIIZZ = SeriesVipBottomActionDelegateStatus.NONE;
        super.LIZ();
    }

    public final C1691200u0B LJIIIZ() {
        return (C1691200u0B) this.LJIIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILLIIL() {
        Aweme aweme;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        EntertainmentButtonInfo entertainmentButtonInfo;
        LifecycleCoroutineScope lifecycleScope;
        if (!C1690800tzX.LIZIZ(this.LIZLLL)) {
            return;
        }
        if (this.LJIIIIZZ == SeriesVipBottomActionDelegateStatus.NONE && C1693090u3E.LJIL(this.LIZLLL) && (aweme = this.LIZLLL) != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && list.size() == 1) {
            this.LJIIIIZZ = SeriesVipBottomActionDelegateStatus.PREVIEW_CURRENT_NORMAL;
            LifecycleOwner lifecycleOwnerLJ = LJ();
            if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesVipBottomActionDelegate$tryMoveToPreviewCurrentNormal$1(this, null), 3, null);
            }
            Aweme aweme2 = this.LIZLLL;
            if (aweme2 != null && (entertainmentUIConfig2 = aweme2.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.flowBottomButtons) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                LJIIL(entertainmentButtonInfo, false);
            }
        } else {
            LJIL();
        }
        if (this.LJIIIIZZ == SeriesVipBottomActionDelegateStatus.PREVIEW_CURRENT_NORMAL) {
            this.LJI.postDelayed(new Runnable() { // from class: X.0u0E
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIL();
                }
            }, 1000L);
        }
    }

    public final void LJIL() {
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
        SeriesVipBottomActionDelegateStatus seriesVipBottomActionDelegateStatus = this.LJIIIIZZ;
        SeriesVipBottomActionDelegateStatus seriesVipBottomActionDelegateStatus2 = SeriesVipBottomActionDelegateStatus.NONE;
        if (seriesVipBottomActionDelegateStatus != seriesVipBottomActionDelegateStatus2 && seriesVipBottomActionDelegateStatus != SeriesVipBottomActionDelegateStatus.PREVIEW_CURRENT_NORMAL) {
            return;
        }
        if (seriesVipBottomActionDelegateStatus == seriesVipBottomActionDelegateStatus2) {
            Aweme aweme = this.LIZLLL;
            if (aweme != null && (entertainmentUIConfig2 = aweme.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.flowBottomButtons) != null && list2.size() == 1) {
                this.LJIIIIZZ = SeriesVipBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT;
                LifecycleOwner lifecycleOwnerLJ = LJ();
                if (lifecycleOwnerLJ != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                    BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new SeriesVipBottomActionDelegate$tryMoveToPreviewCurrentHighlight$1(this, null), 3, null);
                }
                Aweme aweme2 = this.LIZLLL;
                if (aweme2 != null && (entertainmentUIConfig3 = aweme2.entertainmentUiConfig) != null && (list3 = entertainmentUIConfig3.flowBottomButtons) != null && (entertainmentButtonInfo2 = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
                    LJIIL(entertainmentButtonInfo2, true);
                    return;
                }
                return;
            }
            return;
        }
        if (seriesVipBottomActionDelegateStatus == SeriesVipBottomActionDelegateStatus.PREVIEW_CURRENT_NORMAL) {
            this.LJIIIIZZ = SeriesVipBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT;
            LifecycleOwner lifecycleOwnerLJ2 = LJ();
            if (lifecycleOwnerLJ2 != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ2)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesVipBottomActionDelegate$tryMoveToPreviewCurrentHighlight$3(this, null), 3, null);
            }
            Aweme aweme3 = this.LIZLLL;
            if (aweme3 != null && (entertainmentUIConfig = aweme3.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                LJIIL(entertainmentButtonInfo, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, X.InterfaceC1691190u0A
    public final void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIIZ = CeWatchStatus.TRY;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, X.InterfaceC1691190u0A
    public final void LJIIJJI(C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIIZ = CeWatchStatus.TRY_END;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesVipBottomActionDelegate(IFeedBottomBtnAbility feedBottomBtnAbility) {
        super(feedBottomBtnAbility);
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        this.LJIIIIZZ = SeriesVipBottomActionDelegateStatus.NONE;
        this.LJIIIZ = CeWatchStatus.NO_TRY;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedBottomBtnAbility, 751));
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJ(DuxTextView duxTextView) {
        Aweme aweme;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        EntertainmentButtonInfo entertainmentButtonInfo2;
        SeriesVipBottomActionDelegateStatus seriesVipBottomActionDelegateStatus = this.LJIIIIZZ;
        if (seriesVipBottomActionDelegateStatus == SeriesVipBottomActionDelegateStatus.PREVIEW_CURRENT_NORMAL) {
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, this, entertainmentButtonInfo2, 38));
                return;
            }
            return;
        }
        if (seriesVipBottomActionDelegateStatus == SeriesVipBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT && (aweme = this.LIZLLL) != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, this, entertainmentButtonInfo, 39));
        }
    }

    public final void LJIIL(EntertainmentButtonInfo entertainmentButtonInfo, boolean z) {
        CeWatchStatus ceWatchStatus;
        CeButtonStatus ceButtonStatus;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        Aweme aweme;
        PreviewConfig previewConfigLJIJI;
        if (entertainmentButtonInfo.type == 2) {
            boolean z2 = true;
            if (this.LJIIIZ == CeWatchStatus.NO_TRY && (aweme = this.LIZLLL) != null && (previewConfigLJIJI = C1693080u3D.LJIJI(aweme)) != null && previewConfigLJIJI.isPreview) {
                ceWatchStatus = CeWatchStatus.TRY;
            } else {
                ceWatchStatus = this.LJIIIZ;
            }
            if (z) {
                ceButtonStatus = CeButtonStatus.EMPHASIZE;
            } else {
                ceButtonStatus = CeButtonStatus.TRANSPARENT;
            }
            CePaidEntrance cePaidEntrance = CePaidEntrance.TRY_BUTTON;
            Aweme aweme2 = this.LIZLLL;
            if (aweme2 == null || (entertainmentUIConfig = aweme2.entertainmentUiConfig) == null || (list = entertainmentUIConfig.flowBottomButtons) == null || list.size() != 2) {
                z2 = false;
            }
            LJIIIZ().LIZLLL(new C1691350u0Q(ceButtonStatus, ceWatchStatus, cePaidEntrance, z2));
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILL(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LJIILL(qContext, videoItemParams, aweme);
        ViewModelProviders.of(qContext.activity()).get(C1691750u14.class);
        this.LJIIIIZZ = SeriesVipBottomActionDelegateStatus.NONE;
        LJIIIZ().LIZIZ(qContext, videoItemParams, aweme);
        C1691200u0B c1691200u0BLJIIIZ = LJIIIZ();
        c1691200u0BLJIIIZ.getClass();
        c1691200u0BLJIIIZ.f.add(this);
    }

    public final void LJIJJLI(EntertainmentButtonInfo entertainmentButtonInfo, boolean z, BtnUnitType btnUnitType) {
        CeWatchStatus ceWatchStatus;
        CeButtonStatus ceButtonStatus;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        Aweme aweme;
        PreviewConfig previewConfigLJIJI;
        if (entertainmentButtonInfo.type == 2) {
            C1691200u0B c1691200u0BLJIIIZ = LJIIIZ();
            String str = entertainmentButtonInfo.schema;
            CePaidEntrance cePaidEntrance = CePaidEntrance.TRY_BUTTON;
            c1691200u0BLJIIIZ.LJIIIIZZ(str, cePaidEntrance);
            boolean z2 = true;
            if (this.LJIIIZ == CeWatchStatus.NO_TRY && (aweme = this.LIZLLL) != null && (previewConfigLJIJI = C1693080u3D.LJIJI(aweme)) != null && previewConfigLJIJI.isPreview) {
                ceWatchStatus = CeWatchStatus.TRY;
            } else {
                ceWatchStatus = this.LJIIIZ;
            }
            if (z) {
                ceButtonStatus = CeButtonStatus.EMPHASIZE;
            } else {
                ceButtonStatus = CeButtonStatus.TRANSPARENT;
            }
            Aweme aweme2 = this.LIZLLL;
            if (aweme2 == null || (entertainmentUIConfig = aweme2.entertainmentUiConfig) == null || (list = entertainmentUIConfig.flowBottomButtons) == null || list.size() != 2) {
                z2 = false;
            }
            LJIIIZ().LIZJ(new C1691350u0Q(ceButtonStatus, ceWatchStatus, cePaidEntrance, z2), btnUnitType);
        }
    }
}
