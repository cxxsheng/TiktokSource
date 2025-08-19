package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import X.C1684710tpi;
import X.C1691350u0Q;
import X.C1691750u14;
import X.C1692470u2E;
import X.C1693090u3E;
import X.C960800b07;
import X.InterfaceC1691260u0H;
import Y.ACListenerS37S0200000_24;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.exp.PlayletInnerFpsOptExperiment;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability.BaseIaaBottomActionAbility;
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
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes28.dex */
public class SeriesIaaBottomActionDelegate extends BaseBottomActionDelegate implements InterfaceC1691260u0H {
    public CeWatchStatus LJIIIIZZ;
    public SeriesIaaBottomActionDelegateStatus LJIIIZ;
    public C1691750u14 LJIIJ;
    public final Lazy LJIIJJI;

    public void LIZIZ() {
    }

    public void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIIZILJ(DuxTextView duxTextView) {
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIJI(DuxTextView duxTextView, DuxTextView duxTextView2) {
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIJJ(FeedPlayProgressParam param, String str) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public final CeButtonStatus LJIIIZ() {
        if (this.LJIIIZ == SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT) {
            return CeButtonStatus.TRANSPARENT;
        }
        return CeButtonStatus.EMPHASIZE;
    }

    public final BaseIaaBottomActionAbility LJIJJLI() {
        return (BaseIaaBottomActionAbility) this.LJIIJJI.getValue();
    }

    public final CeWatchStatus LJIIL() {
        Aweme aweme;
        if (this.LJIIIIZZ == CeWatchStatus.NO_TRY && (aweme = this.LIZLLL) != null && C1693090u3E.LJ(aweme)) {
            return CeWatchStatus.TRY;
        }
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LIZ() {
        MutableLiveData<Pair<Boolean, String>> mutableLiveData;
        String aid;
        this.LJIIIZ = SeriesIaaBottomActionDelegateStatus.NONE;
        this.LJIIIIZZ = CeWatchStatus.NO_TRY;
        LJIJJLI().LJIILLIIL();
        C1691750u14 c1691750u14 = this.LJIIJ;
        if (c1691750u14 != null && (mutableLiveData = c1691750u14.c) != null) {
            Boolean bool = Boolean.FALSE;
            Aweme aweme = this.LIZLLL;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            mutableLiveData.postValue(new Pair<>(bool, aid));
        }
        super.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIILLIIL() {
        if (!C1692470u2E.LJFF(this.LIZLLL)) {
            return;
        }
        if (LJIIIIZZ()) {
            ALog.i("SeriesIaaBottomActionDelegate", "afterPageSelected delay");
            this.LJI.postDelayed(new Runnable() { // from class: X.0u0v
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIILLIIL();
                }
            }, PlayletInnerFpsOptExperiment.LIZ());
            return;
        }
        if (!LJIL()) {
            LJJ();
        }
        if (this.LJIIIZ == SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT) {
            this.LJI.postDelayed(new Runnable() { // from class: X.0u0w
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJ();
                }
            }, 1000L);
        }
    }

    public final boolean LJIL() {
        CeWatchStatus ceWatchStatus;
        Aweme aweme;
        PreviewConfig previewConfigLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        LifecycleCoroutineScope lifecycleScope;
        if (this.LJIIIZ != SeriesIaaBottomActionDelegateStatus.NONE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMoveToPreviewCurrent: fail, currentUnlockStatus=");
            sb.append(this.LJIIIZ);
            ALog.i("SeriesIaaBottomActionDelegate", StringBuilderCache.release(sb));
            return false;
        }
        if (!C1693090u3E.LJ(this.LIZLLL)) {
            return false;
        }
        if (LJIIIIZZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryMoveToPreviewCurrent: delay, currentUnlockStatus=");
            sb2.append(this.LJIIIZ);
            ALog.i("SeriesIaaBottomActionDelegate", StringBuilderCache.release(sb2));
            this.LJI.postDelayed(new Runnable() { // from class: X.0u0x
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIL();
                }
            }, PlayletInnerFpsOptExperiment.LIZ());
            return false;
        }
        this.LJIIIZ = SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT;
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesIaaBottomActionDelegate$tryMoveToPreviewCurrent$2(this, null), 3, null);
        }
        C1691750u14 c1691750u142 = this.LJIIJ;
        if (c1691750u142 != null && (mutableLiveData = c1691750u142.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (c1691750u14 = this.LJIIJ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
            mutableLiveData2.postValue(Boolean.FALSE);
        }
        if (this.LJIIIIZZ == CeWatchStatus.NO_TRY && (aweme = this.LIZLLL) != null && (previewConfigLIZ = C1693090u3E.LIZ(aweme)) != null && previewConfigLIZ.isPreview) {
            ceWatchStatus = CeWatchStatus.TRY;
        } else {
            ceWatchStatus = this.LJIIIIZZ;
        }
        LJIJJLI().LJIIJJI(new C1691350u0Q(LJIIIZ(), ceWatchStatus, CePaidEntrance.TRY_BUTTON, false));
        return true;
    }

    public final void LJJ() {
        CeWatchStatus ceWatchStatus;
        Aweme aweme;
        PreviewConfig previewConfigLIZ;
        LifecycleCoroutineScope lifecycleScope;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus = this.LJIIIZ;
        if (seriesIaaBottomActionDelegateStatus != SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT && seriesIaaBottomActionDelegateStatus != SeriesIaaBottomActionDelegateStatus.NONE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMoveToPreviewCurrentHighlight: fail, currentUnlockStatus=");
            sb.append(this.LJIIIZ);
            ALog.i("SeriesIaaBottomActionDelegate", StringBuilderCache.release(sb));
            return;
        }
        if (LJIIIIZZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryMoveToPreviewCurrentHighlight: delay, currentUnlockStatus=");
            sb2.append(this.LJIIIZ);
            ALog.i("SeriesIaaBottomActionDelegate", StringBuilderCache.release(sb2));
            this.LJI.postDelayed(new Runnable() { // from class: X.0u0y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJ();
                }
            }, PlayletInnerFpsOptExperiment.LIZ());
            return;
        }
        this.LJIIIZ = SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT;
        C1691750u14 c1691750u142 = this.LJIIJ;
        if (c1691750u142 != null && (mutableLiveData = c1691750u142.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (c1691750u14 = this.LJIIJ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
            mutableLiveData2.postValue(Boolean.FALSE);
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesIaaBottomActionDelegate$tryMoveToPreviewCurrentHighlight$2(this, null), 3, null);
        }
        if (this.LJIIIIZZ == CeWatchStatus.NO_TRY && (aweme = this.LIZLLL) != null && (previewConfigLIZ = C1693090u3E.LIZ(aweme)) != null && previewConfigLIZ.isPreview) {
            ceWatchStatus = CeWatchStatus.TRY;
        } else {
            ceWatchStatus = this.LJIIIIZZ;
        }
        LJIJJLI().LJIIJJI(new C1691350u0Q(LJIIIZ(), ceWatchStatus, CePaidEntrance.TRY_BUTTON, false));
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, X.InterfaceC1691190u0A
    public final void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIIIZZ = CeWatchStatus.TRY;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, X.InterfaceC1691190u0A
    public final void LJIIJJI(C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIIIZZ = CeWatchStatus.TRY_END;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesIaaBottomActionDelegate(IFeedBottomBtnAbility feedBottomBtnAbility) {
        super(feedBottomBtnAbility);
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        this.LJIIIIZZ = CeWatchStatus.NO_TRY;
        this.LJIIIZ = SeriesIaaBottomActionDelegateStatus.NONE;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedBottomBtnAbility, 748));
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIJ(DuxTextView duxTextView) {
        String str;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus = this.LJIIIZ;
        if ((seriesIaaBottomActionDelegateStatus == SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT || seriesIaaBottomActionDelegateStatus == SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT) && duxTextView != null) {
            Aweme aweme = this.LIZLLL;
            if (aweme == null || (entertainmentUIConfig = aweme.entertainmentUiConfig) == null || (list = entertainmentUIConfig.flowBottomButtons) == null || (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (str = entertainmentButtonInfo.text) == null) {
                str = "看广告解锁本集";
            }
            duxTextView.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS37S0200000_24(this, duxTextView, 70));
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIILL(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        MutableLiveData<Pair<Boolean, String>> mutableLiveData;
        String aid;
        MutableLiveData<Boolean> mutableLiveData2;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LJIILL(qContext, videoItemParams, aweme);
        this.LJIIIIZZ = CeWatchStatus.NO_TRY;
        this.LJIIIZ = SeriesIaaBottomActionDelegateStatus.NONE;
        C1691750u14 c1691750u14 = (C1691750u14) ViewModelProviders.of(qContext.activity()).get(C1691750u14.class);
        this.LJIIJ = c1691750u14;
        if (c1691750u14 != null && (mutableLiveData2 = c1691750u14.b) != null) {
            mutableLiveData2.postValue(Boolean.FALSE);
        }
        C1691750u14 c1691750u142 = this.LJIIJ;
        if (c1691750u142 != null && (mutableLiveData = c1691750u142.c) != null) {
            Boolean bool = Boolean.FALSE;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            mutableLiveData.postValue(new Pair<>(bool, aid));
        }
        LJIJJLI().LIZIZ(qContext, videoItemParams, aweme);
        BaseIaaBottomActionAbility baseIaaBottomActionAbilityLJIJJLI = LJIJJLI();
        baseIaaBottomActionAbilityLJIJJLI.getClass();
        baseIaaBottomActionAbilityLJIJJLI.g.add(this);
    }
}
