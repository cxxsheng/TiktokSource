package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import X.C1691080tzz;
import X.C1691750u14;
import X.C1692480u2F;
import X.C1693080u3D;
import X.C1693090u3E;
import Y.ACListenerS25S0300000_24;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes19.dex */
public final class SeriesPlayAheadBottomActionDelegate extends BaseBottomActionDelegate {
    public SeriesPlayAheadStatus LJIIIIZZ;
    public CeWatchStatus LJIIIZ;
    public final Lazy LJIIJ;

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJI(DuxTextView duxTextView, DuxTextView duxTextView2) {
    }

    public final C1691080tzz LJIIL() {
        return (C1691080tzz) this.LJIIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LIZ() {
        this.LJIIIIZZ = SeriesPlayAheadStatus.NONE;
        this.LJIIIZ = CeWatchStatus.NO_TRY;
        C1691080tzz c1691080tzzLJIIL = LJIIL();
        c1691080tzzLJIIL.b = null;
        c1691080tzzLJIIL.c = null;
        c1691080tzzLJIIL.d = null;
        super.LIZ();
    }

    public final CeWatchStatus LJIIIZ() {
        Aweme aweme;
        PreviewConfig previewConfigLIZ;
        if (this.LJIIIZ == CeWatchStatus.NO_TRY && (aweme = this.LIZLLL) != null && (previewConfigLIZ = C1693090u3E.LIZ(aweme)) != null && previewConfigLIZ.isPreview) {
            return CeWatchStatus.TRY;
        }
        return this.LJIIIZ;
    }

    public final void LJIJJLI() {
        LifecycleCoroutineScope lifecycleScope;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        LifecycleCoroutineScope lifecycleScope2;
        SeriesPlayAheadStatus seriesPlayAheadStatus = this.LJIIIIZZ;
        if (seriesPlayAheadStatus == SeriesPlayAheadStatus.NONE) {
            Aweme aweme = this.LIZLLL;
            if (aweme != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && list.size() == 1) {
                this.LJIIIIZZ = SeriesPlayAheadStatus.PREVIEW_HIGHLIGHT;
                LifecycleOwner lifecycleOwnerLJ = LJ();
                if (lifecycleOwnerLJ != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                    BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new SeriesPlayAheadBottomActionDelegate$tryMoveToPreviewHighlight$1(this, null), 3, null);
                }
                Aweme aweme2 = this.LIZLLL;
                if (aweme2 != null && (entertainmentUIConfig2 = aweme2.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.flowBottomButtons) != null && CollectionsKt___CollectionsKt.firstOrNull((List) list2) != null) {
                    LJIIL().LIZLLL(LJIIIZ(), true);
                    return;
                }
                return;
            }
            return;
        }
        if (seriesPlayAheadStatus == SeriesPlayAheadStatus.PREVIEW_NORMAL) {
            this.LJIIIIZZ = SeriesPlayAheadStatus.PREVIEW_HIGHLIGHT;
            LifecycleOwner lifecycleOwnerLJ2 = LJ();
            if (lifecycleOwnerLJ2 == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ2)) == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesPlayAheadBottomActionDelegate$tryMoveToPreviewHighlight$3(this, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILLIIL() {
        Aweme aweme;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        LifecycleCoroutineScope lifecycleScope;
        if (C1693080u3D.LJIILJJIL(this.LIZLLL) && !C1693090u3E.LJIJJLI(this.LIZLLL)) {
            if (this.LJIIIIZZ == SeriesPlayAheadStatus.NONE && (aweme = this.LIZLLL) != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && list.size() == 1) {
                this.LJIIIIZZ = SeriesPlayAheadStatus.PREVIEW_NORMAL;
                LifecycleOwner lifecycleOwnerLJ = LJ();
                if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                    BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesPlayAheadBottomActionDelegate$tryMoveToPreviewNormal$1(this, null), 3, null);
                }
                Aweme aweme2 = this.LIZLLL;
                if (aweme2 != null && (entertainmentUIConfig2 = aweme2.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.flowBottomButtons) != null && CollectionsKt___CollectionsKt.firstOrNull((List) list2) != null) {
                    LJIIL().LIZLLL(LJIIIZ(), false);
                }
            } else {
                LJIJJLI();
            }
            if (this.LJIIIIZZ == SeriesPlayAheadStatus.PREVIEW_NORMAL) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SeriesPlayAheadBottomActionDelegate_afterPageSelected");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0ffB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIJJLI();
                    }
                }, 1000L);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesPlayAheadBottomActionDelegate(IFeedBottomBtnAbility feedBottomBtnAbility) {
        super(feedBottomBtnAbility);
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        this.LJIIIIZZ = SeriesPlayAheadStatus.NONE;
        this.LJIIIZ = CeWatchStatus.NO_TRY;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(feedBottomBtnAbility, 251));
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
        SeriesPlayAheadStatus seriesPlayAheadStatus = this.LJIIIIZZ;
        if (seriesPlayAheadStatus == SeriesPlayAheadStatus.PREVIEW_NORMAL) {
            Aweme aweme2 = this.LIZLLL;
            if (aweme2 != null && (entertainmentUIConfig2 = aweme2.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.flowBottomButtons) != null && (entertainmentButtonInfo2 = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null && duxTextView != null) {
                duxTextView.setText(entertainmentButtonInfo2.text);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS25S0300000_24(duxTextView, this, entertainmentButtonInfo2, 26));
                return;
            }
            return;
        }
        if (seriesPlayAheadStatus == SeriesPlayAheadStatus.PREVIEW_HIGHLIGHT && (aweme = this.LIZLLL) != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && duxTextView != null) {
            duxTextView.setText(entertainmentButtonInfo.text);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS25S0300000_24(duxTextView, this, entertainmentButtonInfo, 27));
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJJ(FeedPlayProgressParam param, String str) {
        CeWatchStatus ceWatchStatus;
        Intrinsics.checkNotNullParameter(param, "param");
        if (C1692480u2F.LIZ(this.LIZLLL, Integer.valueOf((int) param.LJ()))) {
            ceWatchStatus = CeWatchStatus.TRY_END;
        } else {
            ceWatchStatus = CeWatchStatus.TRY;
        }
        this.LJIIIZ = ceWatchStatus;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILL(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LJIILL(qContext, videoItemParams, aweme);
        ViewModelProviders.of(qContext.activity()).get(C1691750u14.class);
        this.LJIIIIZZ = SeriesPlayAheadStatus.NONE;
        this.LJIIIZ = CeWatchStatus.NO_TRY;
        LJIIL().LIZIZ(qContext, videoItemParams, aweme);
    }
}
