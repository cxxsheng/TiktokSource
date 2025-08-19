package com.ss.android.ugc.aweme.dsp.minibar;

import X.C11H8;
import X.C2189121AfD;
import X.C2189291AfU;
import X.C2192401AkV;
import X.C2193231Alq;
import X.C2194531Anw;
import X.C2194571Ao0;
import X.C2196141AqX;
import X.C2196301Aqn;
import X.C2196311Aqo;
import X.C2196321Aqp;
import X.C2196331Aqq;
import X.C2196351Aqs;
import X.C2196381Aqv;
import X.C2196421Aqz;
import X.C2196761ArX;
import X.C2196891Ark;
import X.C2197541Asn;
import X.C2197571Asq;
import X.C2199171AvQ;
import X.ViewOnClickListenerC1202304gM;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.MainTitleTagStyle;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.minibar.IMiniBarService;
import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS10S1310000_46;
import kotlin.jvm.internal.ALambdaS12S1310000_46;
import kotlin.jvm.internal.ALambdaS319S0300000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS5S1310000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MiniBarUtil implements IMiniBarService {
    public static MiniBarUtil LIZLLL() {
        return new MiniBarUtil();
    }

    @Override // com.ss.android.ugc.aweme.miniluna.minibar.IMiniBarService
    public final void LIZIZ(IPlayable currentDatasource, PageContext pageContext) {
        Intrinsics.checkNotNullParameter(currentDatasource, "currentDatasource");
        C2192401AkV.LIZ(new ALambdaS319S0300000_46(this, pageContext, currentDatasource, 8), null);
    }

    @Override // com.ss.android.ugc.aweme.miniluna.minibar.IMiniBarService
    public final void LIZJ(IPlayable currentDatasource, PageContext pageContext) {
        Intrinsics.checkNotNullParameter(currentDatasource, "currentDatasource");
        if (C2192401AkV.LIZ(new ALambdaS571S0200000_46(currentDatasource, pageContext, 40), null) == null) {
            MiniLunaLoggerUtil.LJIIL(pageContext);
        }
    }

    /* JADX WARN: Type inference failed for: r15v1, types: [X.0zvd, X.1Aqr, com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene] */
    public static void LJ(Context context, IPlayable iPlayable, PageContext pageContext) {
        IPlayable iPlayable2;
        boolean z;
        String playableId;
        String str;
        String serverValue;
        String enterFrom;
        String str2;
        HashMap mapHashMapOf;
        String string;
        String allArtistName;
        TrackPlayable trackPlayable;
        Track track;
        TrackPlayable trackPlayable2;
        Track track2;
        CharSequence charSequenceLJI;
        String str3;
        MobParam mobParam;
        NetMediaType netMediaTypeLJII;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z2 = iPlayable instanceof TrackPlayable;
        C2196421Aqz c2196421Aqz = null;
        boolean z3 = false;
        if (z2) {
            iPlayable2 = iPlayable;
        } else {
            iPlayable2 = null;
        }
        if (iPlayable2 == null) {
            z = true;
        } else {
            z = false;
        }
        if (iPlayable != null) {
            playableId = iPlayable.getPlayableId();
        } else {
            playableId = null;
        }
        String str4 = "";
        if (playableId == null) {
            str = "";
        } else {
            str = playableId;
        }
        C2196381Aqv c2196381Aqv = new C2196381Aqv("", "", null, null, null, str, null, null, null, null, 988);
        C2193231Alq c2193231Alq = new C2193231Alq(DiversionFromAction.MINI_LUNA_FREE_VIP_POPUP.getFrom());
        if (iPlayable == null || (netMediaTypeLJII = C2194531Anw.LJII(iPlayable)) == null || (serverValue = netMediaTypeLJII.getServerValue()) == null) {
            serverValue = NetMediaType.TRACK.getServerValue();
        }
        GuideUseLunaDialogScene.Companion.getClass();
        GuideUseLunaDialogScene guideUseLunaDialogScene = GuideUseLunaDialogScene.FREE_VIP;
        GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.MINI_BAR_GUIDE_BTN);
        if (pageContext == null || (mobParam = pageContext.c) == null || (enterFrom = mobParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        if (playableId == null) {
            str2 = "";
        } else {
            str2 = playableId;
        }
        C2196321Aqp c2196321Aqp = new C2196321Aqp(enterFrom, null, "mini_collect_sub_player", null, null, str2, null, null, DirectToLunaType.POPUP.getValue(), null, null, null, 7898);
        C11H8 c11h8 = new C11H8(DspType.MINI.getType());
        if (pageContext != null) {
            MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContext, DspType.MINI);
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("is_vip", MiniLunaCommonParams.LIZIZ());
            pairArr[1] = TuplesKt.to("has_free_vip", MiniLunaCommonParams.LIZ());
            MiniLunaEnterData miniLunaEnterData = miniLunaCommonParamsLIZ.LIZ;
            if (miniLunaEnterData != null && (str3 = miniLunaEnterData.a) != null) {
                str4 = str3;
            }
            pairArr[2] = TuplesKt.to("previous_page", str4);
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        } else {
            mapHashMapOf = null;
        }
        ?? r15 = 0;
        C2196311Aqo c2196311Aqo = new C2196311Aqo(c2196321Aqp, c2196421Aqz, z3 ? 1 : 0, r15, r15, c11h8, r15, mapHashMapOf, 990);
        if (z2 && (trackPlayable2 = (TrackPlayable) iPlayable) != null && (track2 = trackPlayable2.getTrack()) != null && (charSequenceLJI = C2194571Ao0.LJI(track2)) != null) {
            string = charSequenceLJI.toString();
        } else {
            string = null;
        }
        if (z2 && (trackPlayable = (TrackPlayable) iPlayable) != null && (track = trackPlayable.getTrack()) != null) {
            allArtistName = track.getAllArtistName("\u200b, ");
        } else {
            allArtistName = null;
        }
        C2196331Aqq c2196331Aqq = new C2196331Aqq(string, allArtistName, playableId, serverValue, guideUseLunaDialogScene.getValue(), (CollectDiversion) null, (String) null, false, true, (String) null, (String) null, 3808);
        C2196761ArX c2196761ArXLIZ = C2196891Ark.LIZ(new ALambdaS5S1310000_46(z, guideUseLunaSceneLIZ, c2193231Alq, c2196381Aqv, playableId, 1));
        ViewOnClickListenerC1202304gM viewOnClickListenerC1202304gM = new View.OnClickListener() { // from class: X.04gM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1202304gM.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1202304gM viewOnClickListenerC1202304gM2, View view) {
                String simpleName;
                viewOnClickListenerC1202304gM2.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1202304gM2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.min122.MiniBarUtil$showFreeVipPopUp$config$2", "com_ss_android_ugc_aweme_dsp_minibar_MiniBarUtil$showFreeVipPopUp$config$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        String strFetchCoverUrl = r15;
        if (iPlayable != null) {
            strFetchCoverUrl = iPlayable.fetchCoverUrl(null, null);
        }
        C2197541Asn c2197541AsnLIZ = GuideUseLunaUtils.LIZ(guideUseLunaDialogScene, c2196331Aqq, null, new C2196351Aqs(strFetchCoverUrl, null, false, MainTitleTagStyle.VIP, null, 1532), c2196761ArXLIZ, viewOnClickListenerC1202304gM, null, guideUseLunaSceneLIZ, c2196311Aqo, null, new ALambdaS12S1310000_46(z, guideUseLunaSceneLIZ, c2193231Alq, c2196381Aqv, playableId, 1), false, 2564);
        C2197571Asq c2197571Asq = C2197571Asq.LIZ;
        GuideUseLunaDialogScene guideUseLunaDialogScene2 = GuideUseLunaDialogScene.MINI_BOTTOM_BAR;
        ALambdaS10S1310000_46 aLambdaS10S1310000_46 = new ALambdaS10S1310000_46(z, guideUseLunaSceneLIZ, c2193231Alq, c2196381Aqv, playableId, 1);
        c2197571Asq.getClass();
        if (C2197571Asq.LIZ(context, c2197541AsnLIZ, guideUseLunaDialogScene2, aLambdaS10S1310000_46)) {
            MiniLunaLoggerUtil.LJIILIIL(c2196311Aqo, pageContext);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.miniluna.minibar.IMiniBarService
    public final void LIZ(Context context, IPlayable iPlayable, PageContext pageContext, C2189121AfD minibarScene) {
        IPlayable iPlayable2;
        boolean z;
        String playableId;
        String str;
        String serverValue;
        String enterFrom;
        String str2;
        HashMap mapHashMapOf;
        String string;
        String allArtistName;
        TrackPlayable trackPlayable;
        Track track;
        TrackPlayable trackPlayable2;
        Track track2;
        CharSequence charSequenceLJI;
        String str3;
        MobParam mobParam;
        NetMediaType netMediaTypeLJII;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(minibarScene, "minibarScene");
        C2196421Aqz c2196421Aqz = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Boolean bool = (Boolean) C2192401AkV.LIZ(new ALambdaS319S0300000_46(iPlayable, minibarScene, pageContext, 5), null);
        if (bool != null && bool.booleanValue()) {
            return;
        }
        boolean z2 = iPlayable instanceof TrackPlayable;
        if (z2) {
            iPlayable2 = iPlayable;
        } else {
            iPlayable2 = null;
        }
        if (iPlayable2 == null) {
            z = true;
        } else {
            z = false;
        }
        if (iPlayable != null) {
            playableId = iPlayable.getPlayableId();
        } else {
            playableId = null;
        }
        String str4 = "";
        if (playableId == null) {
            str = "";
        } else {
            str = playableId;
        }
        C2196381Aqv c2196381Aqv = new C2196381Aqv("", "", null, null, null, str, null, null, null, null, 988);
        C2193231Alq c2193231Alq = new C2193231Alq(DiversionFromAction.BUTTON.getFrom());
        if (iPlayable == null || (netMediaTypeLJII = C2194531Anw.LJII(iPlayable)) == null || (serverValue = netMediaTypeLJII.getServerValue()) == null) {
            serverValue = NetMediaType.TRACK.getServerValue();
        }
        GuideUseLunaDialogScene.Companion.getClass();
        GuideUseLunaDialogScene guideUseLunaDialogScene = GuideUseLunaDialogScene.MINI_BOTTOM_BAR;
        GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.MINI_BAR_GUIDE_BTN);
        if (pageContext == null || (mobParam = pageContext.c) == null || (enterFrom = mobParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        if (playableId == null) {
            str2 = "";
        } else {
            str2 = playableId;
        }
        C2196321Aqp c2196321Aqp = new C2196321Aqp(enterFrom, null, "mini_collect_sub_player", null, null, str2, null, null, DirectToLunaType.POPUP.getValue(), null, null, null, 7898);
        C11H8 c11h8 = new C11H8(DspType.MINI.getType());
        if (pageContext != null) {
            MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContext, DspType.MINI);
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("is_vip", MiniLunaCommonParams.LIZIZ());
            pairArr[1] = TuplesKt.to("has_free_vip", MiniLunaCommonParams.LIZ());
            MiniLunaEnterData miniLunaEnterData = miniLunaCommonParamsLIZ.LIZ;
            if (miniLunaEnterData != null && (str3 = miniLunaEnterData.a) != null) {
                str4 = str3;
            }
            pairArr[2] = TuplesKt.to("previous_page", str4);
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        } else {
            mapHashMapOf = null;
        }
        C2196311Aqo c2196311Aqo = new C2196311Aqo(c2196321Aqp, c2196421Aqz, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, c11h8, objArr == true ? 1 : 0, mapHashMapOf, 990);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (pageContext != null) {
            MiniLunaLoggerUtil.LIZ(eventMapBuilder, C2189291AfU.LIZ(pageContext, DspType.MINI));
        }
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) C2196301Aqn.LIZIZ(c2196311Aqo));
        MusicLoggerUtil.LIZLLL(eventMapBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mini_sub_player_btn_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMiniBarGuideBtnClickEvent", "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;Lcom/ss/android/ugc/aweme/player/player/PageContext;)V", "0");
        if (GuideUseLunaUtils.LJIL(false)) {
            C2196141AqX.LIZ(C2196141AqX.LIZ, z, guideUseLunaSceneLIZ, c2193231Alq, c2196381Aqv, playableId, false, null, 224);
            return;
        }
        if (z2 && (trackPlayable2 = (TrackPlayable) iPlayable) != null && (track2 = trackPlayable2.getTrack()) != null && (charSequenceLJI = C2194571Ao0.LJI(track2)) != null) {
            string = charSequenceLJI.toString();
        } else {
            string = null;
        }
        if (z2 && (trackPlayable = (TrackPlayable) iPlayable) != null && (track = trackPlayable.getTrack()) != null) {
            allArtistName = track.getAllArtistName("\u200b, ");
        } else {
            allArtistName = null;
        }
        C2197541Asn c2197541AsnLIZ = GuideUseLunaUtils.LIZ(guideUseLunaDialogScene, new C2196331Aqq(string, allArtistName, playableId, serverValue, guideUseLunaDialogScene.getValue(), (CollectDiversion) null, (String) null, false, false, (String) null, (String) null, 4064), null, (C2196351Aqs) C2192401AkV.LIZ(new ALambdaS877S0100000_46(iPlayable, 361), null), C2196891Ark.LIZ(new ALambdaS5S1310000_46(z, guideUseLunaSceneLIZ, c2193231Alq, c2196381Aqv, playableId, 0)), new View.OnClickListener() { // from class: X.04gL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1202204gL.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1202204gL viewOnClickListenerC1202204gL, View view) {
                String simpleName;
                viewOnClickListenerC1202204gL.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1202204gL.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.min122.MiniBarUtil$handleMinibarGuideButtonClicked$config$2", "com_ss_android_ugc_aweme_dsp_minibar_MiniBarUtil$handleMinibarGuideButtonClicked$config$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }, null, guideUseLunaSceneLIZ, c2196311Aqo, null, new ALambdaS12S1310000_46(z, guideUseLunaSceneLIZ, c2193231Alq, c2196381Aqv, playableId, 0), false, 2564);
        C2197571Asq c2197571Asq = C2197571Asq.LIZ;
        GuideUseLunaDialogScene guideUseLunaDialogScene2 = GuideUseLunaDialogScene.MINI_BOTTOM_BAR;
        ALambdaS10S1310000_46 aLambdaS10S1310000_46 = new ALambdaS10S1310000_46(z, guideUseLunaSceneLIZ, c2193231Alq, c2196381Aqv, playableId, 0);
        c2197571Asq.getClass();
        if (C2197571Asq.LIZ(context, c2197541AsnLIZ, guideUseLunaDialogScene2, aLambdaS10S1310000_46)) {
            MiniLunaLoggerUtil.LJIILIIL(c2196311Aqo, pageContext);
        }
    }
}
