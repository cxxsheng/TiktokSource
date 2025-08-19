package kotlin.jvm.internal;

import X.C0CB7;
import X.C0CBJ;
import X.C0CCU;
import X.C0CKL;
import X.C12M5;
import X.C1417120ms7;
import X.C1621630sBy;
import X.C309430Bxq;
import X.C310650Bzo;
import X.C311320C2d;
import X.C312410C6i;
import X.C316620CMn;
import X.C941030aUE;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.plantform.camera.SwitchCameraManager;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineWidget;
import com.bytedance.android.live.livepkaudience.vm.LinkPkSwitchCameraManager;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeApplyResponse;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS4S1101100_6 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public long j3;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1101100_6 aLambdaS4S1101100_6, Object obj) throws JSONException {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ((C0CBJ) aLambdaS4S1101100_6.l1).d = false;
        InteractLinkFullLinkMonitor.LJJJJJ(System.currentTimeMillis() - aLambdaS4S1101100_6.j3, aLambdaS4S1101100_6.s0, throwable);
        C0CB7.LJLL(aLambdaS4S1101100_6.s0, "", throwable);
        C0CCU c0ccu = ((C0CBJ) aLambdaS4S1101100_6.l1).b;
        if (c0ccu != null) {
            c0ccu.onSilenceFailed(aLambdaS4S1101100_6.s0, throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS4S1101100_6 aLambdaS4S1101100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS4S1101100_6.s0;
        int i = aLambdaS4S1101100_6.i2;
        long j = aLambdaS4S1101100_6.j3;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJZI(j, i, str, th);
        final SwitchCameraManager switchCameraManager = (SwitchCameraManager) aLambdaS4S1101100_6.l1;
        final String str2 = aLambdaS4S1101100_6.s0;
        final int i2 = aLambdaS4S1101100_6.i2;
        new C1417120ms7(0, new Function0<Unit>() { // from class: com.bytedance.android.live.liveinteract.plantform.camera.SwitchCameraManager$replyCamera$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                switchCameraManager.LJIIIIZZ(i2, str2);
                return Unit.INSTANCE;
            }
        }, AFLambdaS302S0000000_6.get$arr$(140)).LIZJ(th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS4S1101100_6 aLambdaS4S1101100_6, Object obj) throws JSONException {
        C941030aUE c941030aUE = (C941030aUE) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS4S1101100_6.i2;
        Integer numLIZ = LiveInfraPluginProperties.SELF_DISCIPLINE_SETTING_STATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        int iIntValue = numLIZ.intValue();
        String str = C312410C6i.LIZ.LIZ;
        long j = aLambdaS4S1101100_6.j3;
        Intrinsics.checkNotNull(c941030aUE);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LLFF(i, iIntValue, str, j, c941030aUE);
        ((SelfDisciplineWidget) aLambdaS4S1101100_6.l1).onSetStatusSuccess(aLambdaS4S1101100_6.i2, aLambdaS4S1101100_6.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS4S1101100_6 aLambdaS4S1101100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        InteractLinkFullLinkMonitor.LJJLIIJ(System.currentTimeMillis() - aLambdaS4S1101100_6.j3, aLambdaS4S1101100_6.i2, aLambdaS4S1101100_6.s0, th);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS4S1101100_6.s0;
        int i = aLambdaS4S1101100_6.i2;
        long j = aLambdaS4S1101100_6.j3;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLZ(j, i, str, th);
        C0CB7.LJZ(aLambdaS4S1101100_6.i2, aLambdaS4S1101100_6.s0, th);
        Function1 function1 = (Function1) aLambdaS4S1101100_6.l1;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1101100_6 aLambdaS4S1101100_6, Object obj) throws JSONException {
        String strLJJLI;
        C12M5 c12m5 = (C12M5) obj;
        if (Intrinsics.areEqual(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), aLambdaS4S1101100_6.s0) && aLambdaS4S1101100_6.i2 == 0) {
            C0CKL.LJIILJJIL(C0CKL.LJFF);
        }
        ((C0CBJ) aLambdaS4S1101100_6.l1).d = false;
        LinkSecurityManager.LIZIZ(aLambdaS4S1101100_6.s0, ((ISilenceResponseBridge) c12m5.LIZJ).getAckMessage(), LinkSecurityManager.AckFromSource.TALK_ROOM_SILENCE_API);
        C0CCU c0ccu = ((C0CBJ) aLambdaS4S1101100_6.l1).b;
        if (c0ccu != null) {
            c0ccu.onSilenceSuccess(aLambdaS4S1101100_6.s0);
        }
        InteractLinkFullLinkMonitor.LJJJJJL(System.currentTimeMillis() - aLambdaS4S1101100_6.j3, aLambdaS4S1101100_6.s0, c12m5.logId);
        String str = aLambdaS4S1101100_6.s0;
        List<IAnchorLinkUserBridge> linkedUsers = ((ISilenceResponseBridge) c12m5.LIZJ).getLinkedUsers();
        String string = null;
        if (linkedUsers != null) {
            strLJJLI = C309430Bxq.LJJLI(linkedUsers);
        } else {
            strLJJLI = null;
        }
        Map<Long, IRoomLinkerContentBridge> linkerContentMap = ((ISilenceResponseBridge) c12m5.LIZJ).getLinkerContentMap();
        if (linkerContentMap != null) {
            string = linkerContentMap.toString();
        }
        C0CB7.LJLJLLL(str, "", strLJJLI, string);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S1101100_6 aLambdaS4S1101100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS4S1101100_6.s0;
        int i = aLambdaS4S1101100_6.i2;
        long j = aLambdaS4S1101100_6.j3;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJZL(i, j, c12m5, str);
        if (aLambdaS4S1101100_6.i2 == ReplyType.Agree.ordinal()) {
            if (C309430Bxq.LJJIJL()) {
                C311320C2d.q.getClass();
                C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                if (c311320C2dLIZ != null) {
                    c311320C2dLIZ.o = true;
                }
                C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                if (c311320C2dLIZ2 != null) {
                    c311320C2dLIZ2.ll1(VideoShowMode.VIDEO);
                }
            } else {
                ((SwitchCameraManager) aLambdaS4S1101100_6.l1).LJFF(true, false, true, false, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS4S1101100_6 aLambdaS4S1101100_6, Object obj) throws JSONException {
        String strRelease;
        String toUserId = aLambdaS4S1101100_6.s0;
        int i = aLambdaS4S1101100_6.i2;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS4S1101100_6.j3;
        String logId = ((C12M5) obj).logId;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "to_user_id", toUserId);
        BaseMonitor.LJIILJJIL(jSONObject, "api_log_id", logId);
        ReplyType replyType = ReplyType.Agree;
        if (i == replyType.ordinal()) {
            strRelease = "agree";
        } else if (i == ReplyType.Reject.ordinal()) {
            strRelease = "reject";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown: ");
            sb.append(i);
            strRelease = StringBuilderCache.release(sb);
        }
        BaseMonitor.LJIILJJIL(jSONObject, "reply_type", strRelease);
        C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_update_link_type_reply", "", jSONObject, 0);
        if (aLambdaS4S1101100_6.i2 == replyType.ordinal()) {
            ((LinkPkSwitchCameraManager) aLambdaS4S1101100_6.l1).LJFF(true, false, true, false, false, true, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS4S1101100_6 aLambdaS4S1101100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyUpdateLinkType:");
        sb.append(aLambdaS4S1101100_6.i2);
        ALogger.i("switchPushStream", StringBuilderCache.release(sb));
        LinkSecurityManager.LIZIZ(aLambdaS4S1101100_6.s0, ((UpdateLinkTypeApplyResponse) c12m5.LIZJ).ackMessage, LinkSecurityManager.AckFromSource.KTV_CAMERA_API);
        InteractLinkFullLinkMonitor.LJJLIL(aLambdaS4S1101100_6.i2, System.currentTimeMillis() - aLambdaS4S1101100_6.j3, aLambdaS4S1101100_6.s0, c12m5.logId);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS4S1101100_6.s0;
        int i = aLambdaS4S1101100_6.i2;
        long j = aLambdaS4S1101100_6.j3;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJZ(i, j, c12m5, str);
        C0CB7.LJZ(aLambdaS4S1101100_6.i2, aLambdaS4S1101100_6.s0, null);
        Function1 function1 = (Function1) aLambdaS4S1101100_6.l1;
        DATA data = c12m5.LIZJ;
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeApplyResponse");
        function1.invoke(data);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS4S1101100_6) (LINE:84017161) kotlin.jvm.internal.ALambdaS4S1101100_6.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS4S1101100_6(int i, int i2, String str, long j, Function1<? super UpdateLinkTypeApplyResponse, Unit> function1) {
        Object obj;
        super(1);
        this.$t = function1;
        this.i2 = i;
        this.s0 = i2;
        this.j3 = str;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1101100_6(int i, long j, SelfDisciplineWidget selfDisciplineWidget, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.j3 = j;
        this.l1 = selfDisciplineWidget;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1101100_6(String str, int i, long j, LinkPkSwitchCameraManager linkPkSwitchCameraManager, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.j3 = j;
        this.l1 = linkPkSwitchCameraManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1101100_6(String str, int i, long j, SwitchCameraManager switchCameraManager, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.j3 = j;
        this.l1 = switchCameraManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1101100_6(String str, int i, C0CBJ c0cbj, long j, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.l1 = c0cbj;
        this.j3 = j;
    }
}
