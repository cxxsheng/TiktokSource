package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import X.C03O8;
import X.C1691120u03;
import X.C1691490u0e;
import X.C1691750u14;
import X.C1692510u2I;
import X.C1692870u2s;
import X.C1692920u2x;
import X.C1697090u9g;
import X.C2189808bF;
import X.C8203032g;
import X.C8206032j;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS38S0200000_25;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.api.INewIAAClickFreeUtilService;
import com.ss.android.ugc.aweme.payment.experiment.GuidanceButtonCancelTimesSetting;
import com.ss.android.ugc.aweme.payment.model.GuideWatchAllShowEndAction;
import com.ss.android.ugc.aweme.payment.service.NewIAAClickFreeUtilService;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService;
import com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService;
import com.ss.android.ugc.aweme.playlet.service.PlayletHelperService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.service.RecommendSeriesFlowVMService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentButtonSwitchConfig;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;

/* loaded from: classes19.dex */
public final class PlayletGuidanceBottomActionDelegate extends BaseBottomActionDelegate {
    public ViewModel LJIIIIZZ;
    public C1691750u14 LJIIIZ;
    public PlayletGuidanceBottomActionDelegateStatus LJIIJ;
    public DuxTextView LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public boolean LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LIZ() {
        super.LIZ();
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJJI = null;
        this.LJIILJJIL = false;
    }

    public final EntertainmentButtonInfo LJIJJLI() {
        return (EntertainmentButtonInfo) this.LJIILLIIL.getValue();
    }

    public final Keva LJIL() {
        return (Keva) this.LJIILL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILLIIL() {
        if (C1692510u2I.LIZ(this.LIZLLL)) {
            LJJIII();
        } else {
            LJJIIJ();
        }
        if (LJJII()) {
            LJJIIZ(true);
        } else {
            LJJIIZ(false);
        }
    }

    public final void LJJIII() {
        LifecycleCoroutineScope lifecycleScope;
        PlayletGuidanceBottomActionDelegateStatus playletGuidanceBottomActionDelegateStatus = this.LJIIJ;
        PlayletGuidanceBottomActionDelegateStatus playletGuidanceBottomActionDelegateStatus2 = PlayletGuidanceBottomActionDelegateStatus.MANUAL_ENTER_EMPHASIZE;
        if (playletGuidanceBottomActionDelegateStatus == playletGuidanceBottomActionDelegateStatus2) {
            return;
        }
        if (playletGuidanceBottomActionDelegateStatus == PlayletGuidanceBottomActionDelegateStatus.AUTO_ENTER) {
            LJJIIZ(false);
        }
        this.LJIIJ = playletGuidanceBottomActionDelegateStatus2;
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new PlayletGuidanceBottomActionDelegate$tryMoveToBlockManualEnter$1(this, null), 3, null);
    }

    public final void LJJIIJ() {
        String str;
        LifecycleCoroutineScope lifecycleScope;
        if (this.LJIIJ == PlayletGuidanceBottomActionDelegateStatus.AUTO_ENTER) {
            LJJIIZ(false);
        }
        this.LJIIJJI = null;
        this.LJIIL = -1L;
        this.LJIILIIL = -1L;
        this.LJIIJ = PlayletGuidanceBottomActionDelegateStatus.MANUAL_ENTER;
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new PlayletGuidanceBottomActionDelegate$tryMoveToManualEnter$1(this, null), 3, null);
        }
        EntertainmentButtonInfo entertainmentButtonInfoLJIJJLI = LJIJJLI();
        if (entertainmentButtonInfoLJIJJLI == null || (str = entertainmentButtonInfoLJIJJLI.richText) == null) {
            str = "";
        }
        LJJIFFI("bottom_one_button", str);
    }

    public final C03O8 LJJ() {
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        C03O8 c03o8 = new C03O8();
        Aweme aweme = this.LIZLLL;
        VideoItemParams videoItemParams = this.LJ;
        FeedParam feedParamLJJ3 = null;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        c03o8.LIZ(new C1691120u03("PlayletGuidanceBottomActionDelegate", feedParamLJJ, aweme));
        c03o8.LIZ(new C1692870u2s(this.LIZLLL, "PlayletGuidanceBottomActionDelegate"));
        c03o8.LIZ(new C1692920u2x(this.LIZLLL, "PlayletGuidanceBottomActionDelegate"));
        c03o8.LIZ(new C8203032g("PlayletGuidanceBottomActionDelegate"));
        VideoItemParams videoItemParams2 = this.LJ;
        if (videoItemParams2 != null) {
            feedParamLJJ2 = videoItemParams2.LJJ();
        } else {
            feedParamLJJ2 = null;
        }
        c03o8.LIZ(new C1691490u0e(feedParamLJJ2, "PlayletGuidanceBottomActionDelegate"));
        Aweme aweme2 = this.LIZLLL;
        VideoItemParams videoItemParams3 = this.LJ;
        if (videoItemParams3 != null) {
            feedParamLJJ3 = videoItemParams3.LJJ();
        }
        c03o8.LIZ(new C8206032j("PlayletGuidanceBottomActionDelegate", feedParamLJJ3, aweme2));
        return c03o8;
    }

    public final void LJJIIJZLJL() throws JSONException {
        String str;
        boolean z;
        EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig;
        if (this.LJIIJ != PlayletGuidanceBottomActionDelegateStatus.AUTO_ENTER) {
            return;
        }
        long j = this.LJIIL;
        if (j >= 0) {
            long j2 = this.LJIILIIL;
            if (j2 >= 0) {
                if (j > j2) {
                    LJJIIJ();
                    return;
                }
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS856S0100000_25(this, 250));
                if (this.LJIIL < 500) {
                    EntertainmentButtonInfo entertainmentButtonInfoLJIJJLI = LJIJJLI();
                    if (entertainmentButtonInfoLJIJJLI != null) {
                        str = entertainmentButtonInfoLJIJJLI.schema;
                    } else {
                        str = null;
                    }
                    EntertainmentButtonInfo entertainmentButtonInfoLJIJJLI2 = LJIJJLI();
                    if (entertainmentButtonInfoLJIJJLI2 != null && (entertainmentButtonSwitchConfig = entertainmentButtonInfoLJIJJLI2.guideWatchAllSwitchConfig) != null && entertainmentButtonSwitchConfig.showEndAction == GuideWatchAllShowEndAction.ENTER_AND_PLAY_NEXT_EPISODE.getValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    LJIIL(this, str, "guidance_double_bottom_button_auto_enter", z);
                    LJJI("bottom_double_button", "auto_enter", (String) this.LJIJI.getValue());
                    LJJIIJ();
                }
            }
        }
    }

    public final boolean LJJII() {
        Boolean boolValueOf;
        EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig;
        EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig2;
        int i = LJIL().getInt("auto_enter_cancel_times", 0);
        long j = LJIL().getLong("auto_enter_cacel_timestamp", 0L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptShowAutoEnter: ");
        sb.append(i);
        sb.append(", ");
        sb.append(j);
        sb.append(", duration=");
        sb.append(System.currentTimeMillis() - j);
        sb.append(", max times=");
        Lazy lazy = GuidanceButtonCancelTimesSetting.LIZ;
        sb.append(((Number) lazy.getValue()).intValue());
        ALog.i("PlayletGuidanceBottomActionDelegate", StringBuilderCache.release(sb));
        if (j > 0 && System.currentTimeMillis() - j < 86400000) {
            if (i > ((Number) lazy.getValue()).intValue()) {
                return false;
            }
        } else {
            LJIL().storeInt("auto_enter_cancel_times", 0);
            LJIL().storeLong("auto_enter_cacel_timestamp", 0L);
        }
        EntertainmentButtonInfo entertainmentButtonInfoLJIJJLI = LJIJJLI();
        if (entertainmentButtonInfoLJIJJLI != null && (entertainmentButtonSwitchConfig2 = entertainmentButtonInfoLJIJJLI.guideWatchAllSwitchConfig) != null && entertainmentButtonSwitchConfig2.needCountdownText) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryMoveToAutoEnter: do not need count down return ");
        EntertainmentButtonInfo entertainmentButtonInfoLJIJJLI2 = LJIJJLI();
        if (entertainmentButtonInfoLJIJJLI2 != null && (entertainmentButtonSwitchConfig = entertainmentButtonInfoLJIJJLI2.guideWatchAllSwitchConfig) != null) {
            boolValueOf = Boolean.valueOf(entertainmentButtonSwitchConfig.needCountdownText);
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        ALog.i("PlayletGuidanceBottomActionDelegate", StringBuilderCache.release(sb2));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIIZILJ(DuxTextView duxTextView) {
        SpannableStringBuilder spannableStringBuilderLJIIIZ = LJIIIZ(12, 0, "", (String) this.LJIJI.getValue(), "#8B3312");
        if (TextUtils.isEmpty(spannableStringBuilderLJIIIZ)) {
            if (duxTextView != null) {
                ViewExtensionsKt.makeGone(duxTextView);
            }
        } else if (duxTextView != null) {
            duxTextView.setText(spannableStringBuilderLJIIIZ);
            ViewExtensionsKt.LJIIIIZZ(duxTextView);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJ(DuxTextView duxTextView) {
        String str;
        String str2;
        PlayletGuidanceBottomActionDelegateStatus playletGuidanceBottomActionDelegateStatus = this.LJIIJ;
        if ((playletGuidanceBottomActionDelegateStatus == PlayletGuidanceBottomActionDelegateStatus.MANUAL_ENTER || playletGuidanceBottomActionDelegateStatus == PlayletGuidanceBottomActionDelegateStatus.MANUAL_ENTER_EMPHASIZE) && duxTextView != null) {
            EntertainmentButtonInfo entertainmentButtonInfoLJIJJLI = LJIJJLI();
            String str3 = "";
            if (entertainmentButtonInfoLJIJJLI == null || (str = entertainmentButtonInfoLJIJJLI.text) == null) {
                str = "";
            }
            EntertainmentButtonInfo entertainmentButtonInfoLJIJJLI2 = LJIJJLI();
            if (entertainmentButtonInfoLJIJJLI2 != null && (str2 = entertainmentButtonInfoLJIJJLI2.richText) != null) {
                str3 = str2;
            }
            duxTextView.setText(LJIIIZ(13, 2, str, str3, "#FFDB7F"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS38S0200000_25(duxTextView, this, 4));
        }
    }

    public final void LJJIIZ(boolean z) {
        Boolean boolValueOf;
        IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ;
        IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ2 = RecommendSeriesFlowVMService.LJIIIIZZ();
        if (iRecommondSeriesFlowVMServiceLJIIIIZZ2 != null) {
            boolValueOf = Boolean.valueOf(iRecommondSeriesFlowVMServiceLJIIIIZZ2.LJII(this.LJIIIIZZ));
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.valueOf(z)) && (iRecommondSeriesFlowVMServiceLJIIIIZZ = RecommendSeriesFlowVMService.LJIIIIZZ()) != null) {
            iRecommondSeriesFlowVMServiceLJIIIIZZ.LJI(this.LJIIIIZZ, z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletGuidanceBottomActionDelegate(IFeedBottomBtnAbility feedBottomBtnAbility) {
        super(feedBottomBtnAbility);
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        this.LJIIJ = PlayletGuidanceBottomActionDelegateStatus.NONE;
        this.LJIIL = -1L;
        this.LJIILIIL = -1L;
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(807));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 245));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 249));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 244));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 243));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 246));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 248));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 247));
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJI(DuxTextView duxTextView, DuxTextView duxTextView2) throws JSONException {
        if (this.LJIIJ == PlayletGuidanceBottomActionDelegateStatus.AUTO_ENTER) {
            if (duxTextView != null) {
                duxTextView.setText("取消");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS26S0200000_13(duxTextView, this, 76));
            }
            if (duxTextView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS38S0200000_25(duxTextView2, this, 3));
            }
            this.LJIIJJI = duxTextView2;
            LJJIIJZLJL();
        }
    }

    public final void LJJIFFI(String str, String str2) {
        String eventType;
        FeedParam feedParamLJJ;
        if (this.LJIILJJIL) {
            return;
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("style_type", str), TuplesKt.to("coin_count", str2));
        mapMutableMapOf.putAll(LJJ().LIZIZ());
        VideoItemParams videoItemParams = this.LJ;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            eventType = feedParamLJJ.getEventType();
        } else {
            eventType = null;
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_enter_inner_btn_show", mapMutableMapOf, this.LIZLLL, null);
        this.LJIILJJIL = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0106  */
    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam r12, java.lang.String r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.PlayletGuidanceBottomActionDelegate.LJIJJ(com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILL(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        ViewModel viewModelLIZIZ;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LJIILL(qContext, videoItemParams, aweme);
        IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ = RecommendSeriesFlowVMService.LJIIIIZZ();
        if (iRecommondSeriesFlowVMServiceLJIIIIZZ != null) {
            viewModelLIZIZ = iRecommondSeriesFlowVMServiceLJIIIIZZ.LIZIZ(videoItemParams.fragment);
        } else {
            viewModelLIZIZ = null;
        }
        this.LJIIIIZZ = viewModelLIZIZ;
        this.LJIIIZ = (C1691750u14) ViewModelProviders.of(qContext.activity()).get(C1691750u14.class);
        this.LJIIJ = PlayletGuidanceBottomActionDelegateStatus.NONE;
        this.LJIILJJIL = false;
    }

    public final void LJJI(String str, String str2, String str3) {
        String eventType;
        FeedParam feedParamLJJ;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("style_type", str), TuplesKt.to("button_name", str2), TuplesKt.to("coin_count", str3));
        mapMutableMapOf.putAll(LJJ().LIZIZ());
        VideoItemParams videoItemParams = this.LJ;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            eventType = feedParamLJJ.getEventType();
        } else {
            eventType = null;
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_enter_inner_btn_click", mapMutableMapOf, this.LIZLLL, null);
    }

    public static void LJIIL(PlayletGuidanceBottomActionDelegate playletGuidanceBottomActionDelegate, String str, String str2, boolean z) throws JSONException {
        boolean z2;
        String eventType;
        Context context;
        String eventType2;
        String eventType3;
        String groupId;
        String string;
        int i;
        String eventType4;
        IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ;
        String seriesId;
        String seriesId2;
        GrantByStrategyConfig grantByStrategyConfig;
        String str3;
        String seriesId3;
        String eventType5;
        String aid;
        SeriesPlayDetailInfo seriesPlayDetailInfo;
        INewIAAClickFreeUtilService iNewIAAClickFreeUtilServiceLIZIZ;
        String str4;
        Context context2;
        LifecycleOwner lifecycleOwner;
        FeedParam feedParamLJJ;
        VideoItemParams videoItemParams;
        IPlayletHelperService iPlayletHelperServiceLJJJI;
        if (!z && (videoItemParams = playletGuidanceBottomActionDelegate.LJ) != null && (iPlayletHelperServiceLJJJI = PlayletHelperService.LJJJI()) != null) {
            iPlayletHelperServiceLJJJI.LIZLLL(videoItemParams);
        }
        EntertainmentButtonInfo entertainmentButtonInfoLJIJJLI = playletGuidanceBottomActionDelegate.LJIJJLI();
        if (entertainmentButtonInfoLJIJJLI != null && entertainmentButtonInfoLJIJJLI.type == CeButtonType.BUTTON_TYPE_GUIDE_WATCH_ALL_BLOCK_BOTTOM.getValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String eventType6 = null;
        if (z2) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INewIAAClickFreeUtilService.class, false);
            if (serviceFromMap != null) {
                iNewIAAClickFreeUtilServiceLIZIZ = (INewIAAClickFreeUtilService) serviceFromMap;
            } else {
                iNewIAAClickFreeUtilServiceLIZIZ = NewIAAClickFreeUtilService.LIZIZ();
            }
            if (iNewIAAClickFreeUtilServiceLIZIZ != null) {
                EntertainmentButtonInfo entertainmentButtonInfoLJIJJLI2 = playletGuidanceBottomActionDelegate.LJIJJLI();
                if (entertainmentButtonInfoLJIJJLI2 != null) {
                    str4 = entertainmentButtonInfoLJIJJLI2.schema;
                } else {
                    str4 = null;
                }
                QContext qContext = playletGuidanceBottomActionDelegate.LJFF;
                if (qContext != null) {
                    context2 = qContext.context();
                } else {
                    context2 = null;
                }
                QContext qContext2 = playletGuidanceBottomActionDelegate.LJFF;
                if (qContext2 != null) {
                    lifecycleOwner = qContext2.lifecycleOwner();
                } else {
                    lifecycleOwner = null;
                }
                Aweme aweme = playletGuidanceBottomActionDelegate.LIZLLL;
                VideoItemParams videoItemParams2 = playletGuidanceBottomActionDelegate.LJ;
                if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
                    eventType6 = feedParamLJJ.getEventType();
                }
                iNewIAAClickFreeUtilServiceLIZIZ.LIZ(str4, context2, lifecycleOwner, aweme, eventType6, playletGuidanceBottomActionDelegate.LJIIIZ, playletGuidanceBottomActionDelegate.LJIIIIZZ, "new_iaa_click_free_watch_btn", str2);
            }
        } else if (str != null) {
            VideoItemParams videoItemParams3 = playletGuidanceBottomActionDelegate.LJ;
            String str5 = "";
            if (videoItemParams3 == null || (eventType = videoItemParams3.getEventType()) == null) {
                eventType = "";
            }
            String seriesId4 = null;
            String strLJIL = C1697090u9g.LJIL(playletGuidanceBottomActionDelegate.LIZLLL, str, eventType, "feed_freebtn", null, null);
            if (strLJIL != null) {
                IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
                QContext qContext3 = playletGuidanceBottomActionDelegate.LJFF;
                if (qContext3 != null) {
                    context = qContext3.context();
                } else {
                    context = null;
                }
                Uri.Builder builderBuildUpon = Uri.parse(strLJIL).buildUpon();
                VideoItemParams videoItemParams4 = playletGuidanceBottomActionDelegate.LJ;
                if (videoItemParams4 != null) {
                    eventType2 = videoItemParams4.getEventType();
                } else {
                    eventType2 = null;
                }
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("from", eventType2).appendQueryParameter("enter_method", str2);
                VideoItemParams videoItemParams5 = playletGuidanceBottomActionDelegate.LJ;
                if (videoItemParams5 != null) {
                    eventType3 = videoItemParams5.getEventType();
                } else {
                    eventType3 = null;
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("previous_page", eventType3);
                Aweme aweme2 = playletGuidanceBottomActionDelegate.LIZLLL;
                if (aweme2 != null) {
                    groupId = aweme2.getGroupId();
                } else {
                    groupId = null;
                }
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("group_id", groupId).appendQueryParameter("hide_panel", ProfileManager.VERSION);
                Aweme aweme3 = playletGuidanceBottomActionDelegate.LIZLLL;
                if (aweme3 != null && (seriesPlayDetailInfo = aweme3.seriesPlayInfo) != null) {
                    string = Long.valueOf(seriesPlayDetailInfo.seriesAwemeIndex).toString();
                } else {
                    string = null;
                }
                Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("series_aweme_index", string).appendQueryParameter("enter_type", String.valueOf(0));
                if (!z) {
                    Aweme aweme4 = playletGuidanceBottomActionDelegate.LIZLLL;
                    if (aweme4 != null) {
                        aid = aweme4.getAid();
                    } else {
                        aid = null;
                    }
                    builderAppendQueryParameter4.appendQueryParameter("aid", aid);
                }
                VideoItemParams videoItemParams6 = playletGuidanceBottomActionDelegate.LJ;
                if (videoItemParams6 != null && (eventType5 = videoItemParams6.getEventType()) != null) {
                    str5 = eventType5;
                }
                Map<String, String> mapLJII = C1697090u9g.LJII(str5, null, null, playletGuidanceBottomActionDelegate.LIZLLL, null, Boolean.FALSE);
                if (mapLJII != null) {
                    for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                        builderAppendQueryParameter4.appendQueryParameter(entry.getKey(), entry.getValue());
                    }
                }
                long seriesCurrentEpisode = 0;
                if (z) {
                    Aweme aweme5 = playletGuidanceBottomActionDelegate.LIZLLL;
                    if (aweme5 != null) {
                        seriesCurrentEpisode = aweme5.getSeriesCurrentEpisode();
                    }
                    i = ((int) seriesCurrentEpisode) + 1;
                } else {
                    Aweme aweme6 = playletGuidanceBottomActionDelegate.LIZLLL;
                    if (aweme6 != null) {
                        seriesCurrentEpisode = aweme6.getSeriesCurrentEpisode();
                    }
                    i = (int) seriesCurrentEpisode;
                }
                builderAppendQueryParameter4.appendQueryParameter("from_order", String.valueOf(i));
                HashMap map = new HashMap();
                IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ2 = RecommendSeriesFlowVMService.LJIIIIZZ();
                if (iRecommondSeriesFlowVMServiceLJIIIIZZ2 != null) {
                    ViewModel viewModel = playletGuidanceBottomActionDelegate.LJIIIIZZ;
                    Aweme aweme7 = playletGuidanceBottomActionDelegate.LIZLLL;
                    if (aweme7 != null) {
                        seriesId3 = aweme7.getSeriesId();
                    } else {
                        seriesId3 = null;
                    }
                    String strLJFF = iRecommondSeriesFlowVMServiceLJIIIIZZ2.LJFF(seriesId3, viewModel);
                    if (strLJFF != null) {
                        map.put("pre_current_episode", strLJFF);
                    }
                }
                Aweme aweme8 = playletGuidanceBottomActionDelegate.LIZLLL;
                if (aweme8 != null && (grantByStrategyConfig = aweme8.grantByStrategyConfig) != null && (str3 = grantByStrategyConfig.grantStrategyType) != null) {
                    map.put("strategy_type", str3);
                }
                builderAppendQueryParameter4.appendQueryParameter("log_extra", FormatExtensionKtKt.toJSONString(map));
                IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ3 = RecommendSeriesFlowVMService.LJIIIIZZ();
                if (iRecommondSeriesFlowVMServiceLJIIIIZZ3 != null) {
                    ViewModel viewModel2 = playletGuidanceBottomActionDelegate.LJIIIIZZ;
                    Aweme aweme9 = playletGuidanceBottomActionDelegate.LIZLLL;
                    if (aweme9 != null) {
                        seriesId2 = aweme9.getSeriesId();
                    } else {
                        seriesId2 = null;
                    }
                    String strLIZ = iRecommondSeriesFlowVMServiceLJIIIIZZ3.LIZ(seriesId2, viewModel2);
                    if (strLIZ != null) {
                        builderAppendQueryParameter4.appendQueryParameter("recommend_info", strLIZ);
                    }
                }
                VideoItemParams videoItemParams7 = playletGuidanceBottomActionDelegate.LJ;
                if (videoItemParams7 != null) {
                    eventType4 = videoItemParams7.getEventType();
                } else {
                    eventType4 = null;
                }
                if (Intrinsics.areEqual(eventType4, "homepage_hot") && (iRecommondSeriesFlowVMServiceLJIIIIZZ = RecommendSeriesFlowVMService.LJIIIIZZ()) != null) {
                    ViewModel viewModel3 = playletGuidanceBottomActionDelegate.LJIIIIZZ;
                    Aweme aweme10 = playletGuidanceBottomActionDelegate.LIZLLL;
                    if (aweme10 != null) {
                        seriesId = aweme10.getSeriesId();
                    } else {
                        seriesId = null;
                    }
                    Long lLIZJ = iRecommondSeriesFlowVMServiceLJIIIIZZ.LIZJ(seriesId, viewModel3);
                    if (lLIZJ != null) {
                        builderAppendQueryParameter4.appendQueryParameter("pre_current_series_aweme_index", String.valueOf(lLIZJ.longValue()));
                    }
                    ViewModel viewModel4 = playletGuidanceBottomActionDelegate.LJIIIIZZ;
                    Aweme aweme11 = playletGuidanceBottomActionDelegate.LIZLLL;
                    if (aweme11 != null) {
                        seriesId4 = aweme11.getSeriesId();
                    }
                    Integer numLIZLLL = iRecommondSeriesFlowVMServiceLJIIIIZZ.LIZLLL(seriesId4, viewModel4);
                    if (numLIZLLL != null) {
                        builderAppendQueryParameter4.appendQueryParameter("pre_current_series_material_type", String.valueOf(numLIZLLL.intValue()));
                    }
                }
                iPlayletActivityStartServiceActivity.LIZ(context, builderAppendQueryParameter4.build(), true);
            }
        }
        playletGuidanceBottomActionDelegate.LJJIIJ();
    }

    public final SpannableStringBuilder LJIIIZ(int i, int i2, String str, String str2, String str3) {
        Context context;
        boolean z;
        boolean z2;
        boolean z3;
        String str4;
        boolean z4;
        QContext qContext = this.LJFF;
        if (qContext != null && (context = qContext.context()) != null) {
            try {
                if (str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (str2.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        return null;
                    }
                }
                if (str2.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return new SpannableStringBuilder(str);
                }
                if (str.length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    str4 = str;
                } else {
                    str4 = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str4);
                sb.append('_');
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                int length = str4.length() + 1;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3)), length, strRelease.length(), 18);
                spannableStringBuilder.setSpan(new StyleSpan(1), length, strRelease.length(), 18);
                Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f081594);
                if (drawable != null) {
                    float f = i;
                    drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    spannableStringBuilder.setSpan(new C2189808bF(drawable, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), str4.length(), str4.length() + 1, 18);
                }
                return spannableStringBuilder;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.PlayletGuidanceBottomActionDelegate", "buildButtonText", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("buildButtonText error: ");
                sb2.append(e.getMessage());
                sb2.append(", ");
                sb2.append(str);
                sb2.append(", ");
                sb2.append(str2);
                ALog.i("PlayletGuidanceBottomActionDelegate", StringBuilderCache.release(sb2));
            }
        }
        return null;
    }
}
