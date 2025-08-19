package kotlin.jvm.internal;

import X.AbstractC1814990xDq;
import X.C0G0D;
import X.C1754270vdu;
import X.C1814420xCv;
import X.C1817110xHG;
import X.C1817500xHt;
import X.C1817510xHu;
import X.C1820690xN2;
import X.C1820770xNA;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1824500xTB;
import X.C1845250y0e;
import X.C1850990y9u;
import X.C1859830yOA;
import X.InterfaceC1745960vQV;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import X.InterfaceC2334901GLd;
import android.app.Activity;
import android.os.Bundle;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.ICalleeBusyChecker;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.stranger.StrangerBox;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.scheduler.fluency.FluencyTaskType;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolExperimentV1;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolMgr;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic$refreshRequester$1;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.StrangerBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveContent;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SharePanelRelationModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SortWeightRelationModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.flow.impl.im.FlowLocalSession;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class ALambdaS163S1200000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1200000_36(C1820690xN2 c1820690xN2, C1820770xNA c1820770xNA, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1820690xN2;
        this.l1 = c1820770xNA;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1200000_36(AvCallViewDelegate avCallViewDelegate, String str, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = avCallViewDelegate;
        this.s0 = str;
        this.l1 = xrTogetherFeedActivityCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S1200000_36(ICalleeBusyChecker.InFormatLiveRoom inFormatLiveRoom, ICalleeBusyChecker.InFormatLiveRoom inFormatLiveRoom2, String str, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = inFormatLiveRoom;
        this.s0 = inFormatLiveRoom2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S1200000_36(ICalleeBusyChecker.OnVoipCall onVoipCall, ICalleeBusyChecker.OnVoipCall onVoipCall2, String str, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = onVoipCall;
        this.s0 = onVoipCall2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1200000_36(String str, SharePanelRelationModel sharePanelRelationModel, RelationFilterParams relationFilterParams, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = sharePanelRelationModel;
        this.l1 = relationFilterParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1200000_36(String str, SortWeightRelationModel sortWeightRelationModel, RelationFilterParams relationFilterParams, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = sortWeightRelationModel;
        this.l1 = relationFilterParams;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        ((SessionListLogic) aLambdaS163S1200000_36.l2).deleteExternalInteract(aLambdaS163S1200000_36.s0, (TraceLog) aLambdaS163S1200000_36.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        IXrAudioPlayerAbility iXrAudioPlayerAbility = ((C1820690xN2) aLambdaS163S1200000_36.l2).LIZJ;
        if (iXrAudioPlayerAbility != null) {
            int i = ((C1820770xNA) aLambdaS163S1200000_36.l1).LIZ;
            String str = aLambdaS163S1200000_36.s0;
            Intrinsics.checkNotNull(str);
            iXrAudioPlayerAbility.preloadEffect(i, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
        StrangerBoxSessionInteract strangerBoxSessionInteract = new StrangerBoxSessionInteract((StrangerBox) aLambdaS163S1200000_36.l1, aLambdaS163S1200000_36.s0);
        TraceLog traceLog = (TraceLog) aLambdaS163S1200000_36.l2;
        c1859830yOALJIIIIZZ.getClass();
        C1859830yOA.LJIIL(strangerBoxSessionInteract, traceLog);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
        StrangerBoxSessionInteract strangerBoxSessionInteract = new StrangerBoxSessionInteract((StrangerBox) aLambdaS163S1200000_36.l1, aLambdaS163S1200000_36.s0);
        TraceLog traceLog = (TraceLog) aLambdaS163S1200000_36.l2;
        c1859830yOALJIIIIZZ.getClass();
        C1859830yOA.LJIIL(strangerBoxSessionInteract, traceLog);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        ICalleeBusyChecker.OnVoipCall onVoipCall = (ICalleeBusyChecker.OnVoipCall) aLambdaS163S1200000_36.l2;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ2 = C1817110xHG.LIZJ(aLambdaS163S1200000_36.s0);
        Pair[] pairArr = {TuplesKt.to("enter_method", "click_think_again_btn")};
        onVoipCall.getClass();
        C1824500xTB.LIZ("busy_answer_double_confirm_popup_button_click", xrRoomInfoLIZJ, xrRoomInfoLIZJ2, pairArr);
        ((Function0) aLambdaS163S1200000_36.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        ICalleeBusyChecker.InFormatLiveRoom inFormatLiveRoom = (ICalleeBusyChecker.InFormatLiveRoom) aLambdaS163S1200000_36.l2;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        inFormatLiveRoom.LIZIZ("busy_answer_double_confirm_popup_button_click", null, C1817110xHG.LIZJ(aLambdaS163S1200000_36.s0), TuplesKt.to("enter_method", "click_answer_btn"), TuplesKt.to("before_media_type", "format_live"));
        PlatformAbility.LIZIZ.getFormat().exitFormatLiveRoom((Function0) aLambdaS163S1200000_36.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        ICalleeBusyChecker.InFormatLiveRoom inFormatLiveRoom = (ICalleeBusyChecker.InFormatLiveRoom) aLambdaS163S1200000_36.l2;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        inFormatLiveRoom.LIZIZ("busy_answer_double_confirm_popup_button_click", null, C1817110xHG.LIZJ(aLambdaS163S1200000_36.s0), TuplesKt.to("enter_method", "click_think_again_btn"), TuplesKt.to("before_media_type", "format_live"));
        ((Function0) aLambdaS163S1200000_36.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        ICalleeBusyChecker.InFormatVoiceChatRoom inFormatVoiceChatRoom = (ICalleeBusyChecker.InFormatVoiceChatRoom) aLambdaS163S1200000_36.l2;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        inFormatVoiceChatRoom.LIZIZ("busy_answer_double_confirm_popup_button_click", null, C1817110xHG.LIZJ(aLambdaS163S1200000_36.s0), TuplesKt.to("enter_method", "click_answer_btn"), TuplesKt.to("before_media_type", "format_voice_chat"));
        PlatformAbility.LIZIZ.getFormat().LIZIZ((Function0) aLambdaS163S1200000_36.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        ICalleeBusyChecker.InFormatVoiceChatRoom inFormatVoiceChatRoom = (ICalleeBusyChecker.InFormatVoiceChatRoom) aLambdaS163S1200000_36.l2;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        inFormatVoiceChatRoom.LIZIZ("busy_answer_double_confirm_popup_button_click", null, C1817110xHG.LIZJ(aLambdaS163S1200000_36.s0), TuplesKt.to("enter_method", "click_think_again_btn"), TuplesKt.to("before_media_type", "format_voice_chat"));
        ((Function0) aLambdaS163S1200000_36.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        ICalleeBusyChecker.InLivingRoom inLivingRoom = (ICalleeBusyChecker.InLivingRoom) aLambdaS163S1200000_36.l2;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        inLivingRoom.LIZIZ("busy_answer_double_confirm_popup_button_click", null, C1817110xHG.LIZJ(aLambdaS163S1200000_36.s0), TuplesKt.to("enter_method", "click_think_again_btn"), TuplesKt.to("before_media_type", "living"));
        ((Function0) aLambdaS163S1200000_36.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        ICalleeBusyChecker.OnVoipCall onVoipCall = (ICalleeBusyChecker.OnVoipCall) aLambdaS163S1200000_36.l2;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ2 = C1817110xHG.LIZJ(aLambdaS163S1200000_36.s0);
        Pair[] pairArr = {TuplesKt.to("enter_method", "click_answer_btn")};
        onVoipCall.getClass();
        C1824500xTB.LIZ("busy_answer_double_confirm_popup_button_click", xrRoomInfoLIZJ, xrRoomInfoLIZJ2, pairArr);
        ((Function0) aLambdaS163S1200000_36.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS163S1200000_36 aLambdaS163S1200000_36) throws JSONException {
        AbstractC1814990xDq abstractC1814990xDq;
        C1814420xCv c1814420xCv = new C1814420xCv(false, null, null, "386", "back_live_banner", 7);
        XrRoomInfo xrRoomInfo = ((AvCallViewDelegate) aLambdaS163S1200000_36.l2).e;
        if (xrRoomInfo != null && (abstractC1814990xDq = xrRoomInfo.LJJIIZ) != null) {
            abstractC1814990xDq.LIZIZ(c1814420xCv);
        }
        String str = C1817500xHt.LIZ;
        String str2 = aLambdaS163S1200000_36.s0;
        JSONObject jSONObject = new JSONObject();
        if (str2 != null) {
            try {
                jSONObject.put("room_id", str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplbactlive", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        C1817500xHt.LJJIIZI("livesdk_return_live_room", jSONObject);
        IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback = (IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback) aLambdaS163S1200000_36.l1;
        if (xrTogetherFeedActivityCallback != null) {
            xrTogetherFeedActivityCallback.onConsumed();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        Long lValueOf;
        long jLongValue;
        String timestamp = ((FriendActiveContent) aLambdaS163S1200000_36.l1).getTimestamp();
        Long lValueOf2 = null;
        if (timestamp != null) {
            lValueOf = Long.valueOf(Long.parseLong(timestamp));
        } else {
            lValueOf = null;
        }
        long jLJII = C0G0D.LJII(lValueOf);
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        Long lLJIIJ = UserActiveStatusManager.LJIIJ(aLambdaS163S1200000_36.s0);
        if (lLJIIJ != null) {
            jLongValue = lLJIIJ.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLJII > jLongValue) {
            String str = aLambdaS163S1200000_36.s0;
            String timestamp2 = ((FriendActiveContent) aLambdaS163S1200000_36.l1).getTimestamp();
            if (timestamp2 != null) {
                lValueOf2 = Long.valueOf(Long.parseLong(timestamp2));
            }
            UserActiveStatusManager.LJJIIZI(C0G0D.LJII(lValueOf2), System.currentTimeMillis(), str);
            C1754270vdu.LJI().LJIILL((FragmentActivity) aLambdaS163S1200000_36.l2);
            EventBusWrapper.post(new C1850990y9u(((FriendActiveContent) aLambdaS163S1200000_36.l1).getFromSecUid()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        C1845250y0e c1845250y0e = new C1845250y0e(aLambdaS163S1200000_36.s0);
        c1845250y0e.LIZ.LJIIIZ = new ALambdaS867S0100000_36((SharePanelRelationModel) aLambdaS163S1200000_36.l2, 700);
        c1845250y0e.LIZIZ(new ALambdaS920S0100000_36((RelationFilterParams) aLambdaS163S1200000_36.l1, 363));
        c1845250y0e.LJFF(new ALambdaS920S0100000_36((RelationFilterParams) aLambdaS163S1200000_36.l1, 364));
        c1845250y0e.LIZ(new ALambdaS920S0100000_36((RelationFilterParams) aLambdaS163S1200000_36.l1, 365));
        c1845250y0e.LJ(new ALambdaS920S0100000_36((RelationFilterParams) aLambdaS163S1200000_36.l1, 366));
        return c1845250y0e.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        C1845250y0e c1845250y0e = new C1845250y0e(aLambdaS163S1200000_36.s0);
        c1845250y0e.LIZ.LJIIIZ = new ALambdaS867S0100000_36((SortWeightRelationModel) aLambdaS163S1200000_36.l2, 705);
        c1845250y0e.LIZIZ(new ALambdaS920S0100000_36((RelationFilterParams) aLambdaS163S1200000_36.l1, 377));
        c1845250y0e.LJFF(new ALambdaS920S0100000_36((RelationFilterParams) aLambdaS163S1200000_36.l1, 378));
        c1845250y0e.LIZ(new ALambdaS920S0100000_36((RelationFilterParams) aLambdaS163S1200000_36.l1, 379));
        c1845250y0e.LJ(new ALambdaS920S0100000_36((RelationFilterParams) aLambdaS163S1200000_36.l1, 380));
        return c1845250y0e.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        FlowLocalSession flowLocalSession = (FlowLocalSession) aLambdaS163S1200000_36.l2;
        String str = aLambdaS163S1200000_36.s0;
        BaseCellModel baseCellModel = (BaseCellModel) aLambdaS163S1200000_36.l1;
        if (baseCellModel != null) {
            ((IIMBusinessSessionService) flowLocalSession.LIZJ.getValue()).deleteConversations(CollectionsKt__CollectionsKt.mutableListOf(baseCellModel), IIMBusinessSessionService.Source.FLOW);
        }
        Keva kevaLJ = flowLocalSession.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flow_session_service_is_not_display");
        sb.append(flowLocalSession.LIZLLL());
        sb.append(str);
        kevaLJ.storeBoolean(StringBuilderCache.release(sb), true);
        Keva kevaLJ2 = flowLocalSession.LJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("flow_session_service_not_display_ts");
        sb2.append(flowLocalSession.LIZLLL());
        sb2.append(str);
        kevaLJ2.storeLong(StringBuilderCache.release(sb2), System.currentTimeMillis());
        Bundle bundle = new Bundle();
        bundle.putString("enter_method", "long_press");
        bundle.putString("chat_type", "ai");
        FlowLocalSession.LJI("hide_chat", bundle);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        String localClassName;
        String strLIZ;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkAndShowFloatWindow, ActivityStack.getTopActivity()?.localClassName =");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            localClassName = topActivity.getLocalClassName();
        } else {
            localClassName = null;
        }
        sb.append(localClassName);
        sb.append(", activity =");
        sb.append((Activity) aLambdaS163S1200000_36.l1);
        sb.append(", XrHostUtils.checkAndGetTopChatConversationId() ");
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ != null) {
            strLIZ = interfaceC1817040xH9LJ.LIZ();
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append(", conversationId = ");
        sb.append(aLambdaS163S1200000_36.s0);
        C1822560xQ3.LIZLLL(xrRtcLogger, StringBuilderCache.release(sb), null, null, 6);
        Activity activity = (Activity) aLambdaS163S1200000_36.l1;
        if (activity != null) {
            activity.finish();
        }
        C1822620xQ9.LJFF(500L, new ALambdaS212S1100000_36(aLambdaS163S1200000_36.s0, (String) aLambdaS163S1200000_36.l2, (Function0<Unit>) 16));
        C1822560xQ3.LIZLLL(xrRtcLogger, "checkAndShowFloatWindow, ActivityStack.getTopActivity().finish()", null, null, 6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        ICalleeBusyChecker.InLivingRoom inLivingRoom = (ICalleeBusyChecker.InLivingRoom) aLambdaS163S1200000_36.l2;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        inLivingRoom.LIZIZ("busy_answer_double_confirm_popup_button_click", null, C1817110xHG.LIZJ(aLambdaS163S1200000_36.s0), TuplesKt.to("enter_method", "click_answer_btn"), TuplesKt.to("before_media_type", "living"));
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getLive().floatWindowIsShowing()) {
            platformAbility.getLive().dismissFloatWindow("answer call");
        }
        ((Function0) aLambdaS163S1200000_36.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS163S1200000_36 aLambdaS163S1200000_36) {
        SessionInteract sessionInteract = ((SessionListLogic) aLambdaS163S1200000_36.l1).getSessionInteracts().get(aLambdaS163S1200000_36.s0);
        if (sessionInteract != null || (sessionInteract = ((SessionListLogic) aLambdaS163S1200000_36.l1).getNoticeInteracts().get(aLambdaS163S1200000_36.s0)) != null) {
            sessionInteract.LJIIL();
            Integer numValueOf = null;
            final TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("SessionListLogic_refreshByInteractId", true);
            IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("opID", Long.valueOf(traceLog.LIZ));
            pairArr[1] = TuplesKt.to("id", sessionInteract.a);
            pairArr[2] = TuplesKt.to(MiPushMessage.KEY_TITLE, sessionInteract.LJIIJ().getTitle());
            UnreadState unreadStateLIZIZ = sessionInteract.LJIIJ().LIZIZ();
            if (unreadStateLIZIZ != null) {
                numValueOf = Integer.valueOf(unreadStateLIZIZ.LIZLLL());
            }
            pairArr[3] = TuplesKt.to("unreadCount", numValueOf);
            IMLog2.LJIIJ(iMModuleTag, "SessionListLogic_refreshByInteractId refresh One Item", MapsKt__MapsKt.mapOf(pairArr));
            if (IMFluencyTaskPoolExperimentV1.LIZ()) {
                InterfaceC1745960vQV interfaceC1745960vQVLIZLLL = IMFluencyTaskPoolMgr.LIZLLL("session_list");
                final SessionListLogic sessionListLogic = (SessionListLogic) aLambdaS163S1200000_36.l1;
                interfaceC1745960vQVLIZLLL.LIZJ(new InterfaceC2334901GLd() { // from class: X.0yQx
                    @Override // X.InterfaceC2334901GLd
                    public final boolean LIZ() {
                        return true;
                    }

                    @Override // X.InterfaceC2334901GLd
                    public final void doPause() {
                    }

                    @Override // X.InterfaceC2334901GLd
                    public final String getKey() {
                        return "SessionListLogic_refreshByInteractId";
                    }

                    @Override // X.InterfaceC2334901GLd
                    public final void doResume() {
                        LIZIZ();
                    }

                    @Override // X.InterfaceC2334901GLd
                    public final FluencyTaskType getScheduleType() {
                        return FluencyTaskType.DEFAULT;
                    }

                    @Override // X.InterfaceC2334901GLd
                    public final void LIZIZ() {
                        SessionListLogic.onRefreshUI$default(sessionListLogic, null, null, false, false, null, traceLog, "refreshReqId", 23, null);
                    }
                });
            } else {
                NoticeSessionUtilsKt.runOnMain((SessionListLogic$refreshRequester$1) aLambdaS163S1200000_36.l2, new ALambdaS561S0200000_36((SessionListLogic) aLambdaS163S1200000_36.l1, traceLog, 117));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1200000_36(SessionListLogic sessionListLogic, String str, SessionListLogic$refreshRequester$1 sessionListLogic$refreshRequester$1, int i) {
        super(0);
        this.$t = i;
        this.l1 = sessionListLogic;
        this.s0 = str;
        this.l2 = sessionListLogic$refreshRequester$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1200000_36(FriendActiveContent friendActiveContent, String str, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = friendActiveContent;
        this.s0 = str;
        this.l2 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1200000_36(StrangerBox strangerBox, String str, TraceLog traceLog, int i) {
        super(0);
        this.$t = i;
        this.l1 = strangerBox;
        this.s0 = str;
        this.l2 = traceLog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S1200000_36(Activity activity, Activity activity2, String str, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = activity;
        this.s0 = activity2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S1200000_36(ICalleeBusyChecker.InLivingRoom inLivingRoom, ICalleeBusyChecker.InLivingRoom inLivingRoom2, String str, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = inLivingRoom;
        this.s0 = inLivingRoom2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S1200000_36(ICalleeBusyChecker.InFormatVoiceChatRoom inFormatVoiceChatRoom, ICalleeBusyChecker.InFormatVoiceChatRoom inFormatVoiceChatRoom2, String str, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = inFormatVoiceChatRoom;
        this.s0 = inFormatVoiceChatRoom2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1200000_36(FlowLocalSession flowLocalSession, String str, BaseCellModel baseCellModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = flowLocalSession;
        this.s0 = str;
        this.l1 = baseCellModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1200000_36(SessionListLogic sessionListLogic, String str, TraceLog traceLog, int i) {
        super(0);
        this.$t = i;
        this.l2 = sessionListLogic;
        this.s0 = str;
        this.l1 = traceLog;
    }
}
