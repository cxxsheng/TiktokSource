package kotlin.jvm.internal;

import X.C0A2M;
import X.C0AK0;
import X.C0AZ6;
import X.C0BV3;
import X.C0BY4;
import X.C0BYG;
import X.C0C7H;
import X.C0CB7;
import X.C0CHC;
import X.C0CIQ;
import X.C0CKR;
import X.C0CKT;
import X.C0CN9;
import X.C0CNF;
import X.C0CNL;
import X.C0CNS;
import X.C12M5;
import X.C1417120ms7;
import X.C1428350nAE;
import X.C1621630sBy;
import X.C270050AbQ;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310650Bzo;
import X.C311320C2d;
import X.C312330C6a;
import X.C313120C9b;
import X.C316620CMn;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC313280C9r;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListPresenter;
import com.bytedance.android.live.liveinteract.linkcast.LinkCastAnchorWidget;
import com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastOpenResponse;
import com.bytedance.android.live.liveinteract.linkpanel.presenter.BaseTalkInviteListPresenter;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.vm.AdminInviteAndApplyViewModel;
import com.bytedance.android.live.liveinteract.linkpanel.vm.VideoRoomAudiencePreApplyViewModel;
import com.bytedance.android.live.liveinteract.manager.MultiLinkAdminManager;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomAnchorWidget;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.live.liveinteract.voicechat.emoji.panel.InteractEmojiPanelPresenter;
import com.bytedance.android.live.livepkaudience.vm.PkAudiencePreApplyViewModel;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomAnchorWidget;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomGuestWidget;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkerUpdatePositionResult;
import com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.RoomLinkMicAnchorSettings;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUnSilenceResponseBridge;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import io.reactivex.SingleEmitter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS23S0200100_6 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0200100_6(C0CN9 c0cn9, TalkRoomDynamicEmoji talkRoomDynamicEmoji, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0cn9;
        this.l0 = talkRoomDynamicEmoji;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0200100_6(C0CNF c0cnf, TalkRoomDynamicEmoji talkRoomDynamicEmoji, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0cnf;
        this.l0 = talkRoomDynamicEmoji;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0200100_6(BaseTalkApplyListPresenter baseTalkApplyListPresenter, long j, IRoom iRoom, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseTalkApplyListPresenter;
        this.j2 = j;
        this.l0 = iRoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0200100_6(com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter baseTalkApplyListPresenter, long j, IRoom iRoom, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseTalkApplyListPresenter;
        this.j2 = j;
        this.l0 = iRoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0200100_6(BaseTalkInviteListPresenter baseTalkInviteListPresenter, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseTalkInviteListPresenter;
        this.l0 = iLinkPlayerInfoBridge;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0200100_6(MultiLinkAdminManager multiLinkAdminManager, C313120C9b c313120C9b, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = multiLinkAdminManager;
        this.l0 = c313120C9b;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0200100_6(LinkScreenCastType linkScreenCastType, LinkCastAnchorWidget linkCastAnchorWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = linkScreenCastType;
        this.l1 = linkCastAnchorWidget;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0200100_6(ILinkPlayerInfoBridge iLinkPlayerInfoBridge, long j, BaseTalkInviteListPresenter baseTalkInviteListPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = iLinkPlayerInfoBridge;
        this.j2 = j;
        this.l1 = baseTalkInviteListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0200100_6(InteractEmojiPanelPresenter interactEmojiPanelPresenter, ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = interactEmojiPanelPresenter;
        this.l0 = iTalkRoomDynamicEmojiFlex;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS23S0200100_6) kotlin.jvm.internal.ALambdaS23S0200100_6.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS23S0200100_6(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, long j, MultiLinkVideoTalkRoomAnchorWidget multiLinkVideoTalkRoomAnchorWidget) {
        Object obj;
        super(1);
        this.$t = multiLinkVideoTalkRoomAnchorWidget;
        this.l0 = objectRef;
        this.j2 = objectRef2;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS23S0200100_6) kotlin.jvm.internal.ALambdaS23S0200100_6.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS23S0200100_6(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, long j, MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget) {
        Object obj;
        super(1);
        this.$t = multiLinkVideoTalkRoomGuestWidget;
        this.l0 = objectRef;
        this.j2 = objectRef2;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS23S0200100_6) kotlin.jvm.internal.ALambdaS23S0200100_6.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS23S0200100_6(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, long j, MultiLinkVoiceChatRoomAnchorWidget multiLinkVoiceChatRoomAnchorWidget) {
        Object obj;
        super(1);
        this.$t = multiLinkVoiceChatRoomAnchorWidget;
        this.l0 = objectRef;
        this.j2 = objectRef2;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS23S0200100_6) kotlin.jvm.internal.ALambdaS23S0200100_6.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS23S0200100_6(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, long j, MultiLinkVoiceChatRoomGuestWidget multiLinkVoiceChatRoomGuestWidget) {
        Object obj;
        super(1);
        this.$t = multiLinkVoiceChatRoomGuestWidget;
        this.l0 = objectRef;
        this.j2 = objectRef2;
        this.l1 = obj;
    }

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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        InteractLinkFullLinkMonitor.LJJJJ(100101, System.currentTimeMillis() - aLambdaS23S0200100_6.j2, throwable);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        C0CIQ c0ciq = (C0CIQ) aLambdaS23S0200100_6.l0;
        long j = aLambdaS23S0200100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJLJ(c0ciq, j, throwable);
        ALogger.stacktrace(6, ((LinkUserInfoCenterV2) aLambdaS23S0200100_6.l1).c, throwable.getStackTrace());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        InteractLinkFullLinkMonitor.LJJJJ(100102, System.currentTimeMillis() - aLambdaS23S0200100_6.j2, throwable);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        C0CIQ c0ciq = (C0CIQ) aLambdaS23S0200100_6.l0;
        long j = aLambdaS23S0200100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJLJ(c0ciq, j, throwable);
        ALogger.stacktrace(6, ((LinkUserInfoCenterV2) aLambdaS23S0200100_6.l1).c, throwable.getStackTrace());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = (String) ((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element;
        long j = aLambdaS23S0200100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIIZILJ(j, str, th);
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && prompt.length() != 0) {
            ToastUtil.centerToast(apiServerException.getPrompt());
        } else {
            ExceptionUtils.handleException(((MultiLinkVideoTalkRoomAnchorWidget) aLambdaS23S0200100_6.l1).context, th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = (String) ((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element;
        long j = aLambdaS23S0200100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIIZILJ(j, str, th);
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && prompt.length() != 0) {
            ToastUtil.centerToast(apiServerException.getPrompt());
        } else {
            ExceptionUtils.handleException(((MultiLinkVideoTalkRoomGuestWidget) aLambdaS23S0200100_6.l1).context, th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        ((C0CNF) aLambdaS23S0200100_6.l1).e = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long emojiId = ((TalkRoomDynamicEmoji) aLambdaS23S0200100_6.l0).getEmojiId();
        int emojiType = ((TalkRoomDynamicEmoji) aLambdaS23S0200100_6.l0).getEmojiType();
        long j = aLambdaS23S0200100_6.j2;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJL(emojiType, emojiId, j, str);
        C0CNL viewInterface = ((C0CNF) aLambdaS23S0200100_6.l1).getViewInterface();
        if (viewInterface != null) {
            viewInterface.onSendDynamicEmojiSuccess((C0A2M) c12m5.LIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((C0CNF) aLambdaS23S0200100_6.l1).e = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long emojiId = ((TalkRoomDynamicEmoji) aLambdaS23S0200100_6.l0).getEmojiId();
        int emojiType = ((TalkRoomDynamicEmoji) aLambdaS23S0200100_6.l0).getEmojiType();
        long j = aLambdaS23S0200100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJJLL(emojiType, emojiId, j, th);
        C0CNL viewInterface = ((C0CNF) aLambdaS23S0200100_6.l1).getViewInterface();
        if (viewInterface != null) {
            Intrinsics.checkNotNull(th);
            viewInterface.onSendDynamicEmojiFailure(th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        ((C0CN9) aLambdaS23S0200100_6.l1).b = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long emojiId = ((TalkRoomDynamicEmoji) aLambdaS23S0200100_6.l0).getEmojiId();
        int emojiType = ((TalkRoomDynamicEmoji) aLambdaS23S0200100_6.l0).getEmojiType();
        long j = aLambdaS23S0200100_6.j2;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJL(emojiType, emojiId, j, str);
        C0CNS viewInterface = ((C0CN9) aLambdaS23S0200100_6.l1).getViewInterface();
        if (viewInterface != null) {
            viewInterface.onSendInteractEmojiSuccess((C0A2M) c12m5.LIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((C0CN9) aLambdaS23S0200100_6.l1).b = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long emojiId = ((TalkRoomDynamicEmoji) aLambdaS23S0200100_6.l0).getEmojiId();
        int emojiType = ((TalkRoomDynamicEmoji) aLambdaS23S0200100_6.l0).getEmojiType();
        long j = aLambdaS23S0200100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJJLL(emojiType, emojiId, j, th);
        C0CNS viewInterface = ((C0CN9) aLambdaS23S0200100_6.l1).getViewInterface();
        if (viewInterface != null) {
            Intrinsics.checkNotNull(th);
            viewInterface.onSendInteractEmojiFailed(th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = (String) ((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element;
        long j = aLambdaS23S0200100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIIZILJ(j, str, th);
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && prompt.length() != 0) {
            ToastUtil.centerToast(apiServerException.getPrompt());
        } else {
            ExceptionUtils.handleException(((MultiLinkVoiceChatRoomAnchorWidget) aLambdaS23S0200100_6.l1).context, th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = (String) ((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element;
        long j = aLambdaS23S0200100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIIZILJ(j, str, th);
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && prompt.length() != 0) {
            ToastUtil.centerToast(apiServerException.getPrompt());
        } else {
            ExceptionUtils.handleException(((MultiLinkVoiceChatRoomGuestWidget) aLambdaS23S0200100_6.l1).context, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        IBaseUser user = ((ILinkPlayerInfoBridge) aLambdaS23S0200100_6.l0).getUser();
        Intrinsics.checkNotNull(user);
        String idString = user.getIdString();
        IBaseUser user2 = ((ILinkPlayerInfoBridge) aLambdaS23S0200100_6.l0).getUser();
        Intrinsics.checkNotNull(user2);
        String secUid = user2.getSecUid();
        long j = aLambdaS23S0200100_6.j2;
        SimpleDateFormat simpleDateFormat = LinkPanelUtilKt.LIZ;
        InteractLinkFullLinkMonitor.LJIIL(idString, System.currentTimeMillis() - j, secUid, th);
        ExceptionUtils.handleException(((BaseTalkInviteListPresenter) aLambdaS23S0200100_6.l1).LIZIZ.getContext(), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS23S0200100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIL(j, th);
        long id = ((IRoom) aLambdaS23S0200100_6.l0).getId();
        String ownerUserIdString = ((IRoom) aLambdaS23S0200100_6.l0).getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        C0CB7.LJJJI(id, ownerUserIdString, th);
        ((AdminInviteAndApplyViewModel) aLambdaS23S0200100_6.l1).f.setValue(new Pair<>(null, th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((BaseTalkApplyListPresenter) aLambdaS23S0200100_6.l1).LJFF = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS23S0200100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIL(j, th);
        long id = ((IRoom) aLambdaS23S0200100_6.l0).getId();
        String anchorId = ((IRoom) aLambdaS23S0200100_6.l0).getAnchorId();
        Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
        C0CB7.LJJJI(id, anchorId, th);
        C0BYG c0byg = (C0BYG) ((BaseTalkApplyListPresenter) aLambdaS23S0200100_6.l1).LIZIZ;
        Intrinsics.checkNotNull(th);
        c0byg.onFailed(th);
        ((C0BYG) ((BaseTalkApplyListPresenter) aLambdaS23S0200100_6.l1).LIZIZ).vV(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        C0AK0 digitAvatarEmojiData;
        InterfaceC1616790s4A<ITalkRoomDynamicEmojiFlex> interfaceC1616790s4AFl1;
        C12M5 c12m5 = (C12M5) obj;
        ((InteractEmojiPanelPresenter) aLambdaS23S0200100_6.l1).b = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long emojiId = ((ITalkRoomDynamicEmojiFlex) aLambdaS23S0200100_6.l0).getEmojiId();
        int emojiType = ((ITalkRoomDynamicEmojiFlex) aLambdaS23S0200100_6.l0).getEmojiType();
        long j = aLambdaS23S0200100_6.j2;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJL(emojiType, emojiId, j, str);
        ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex = (ITalkRoomDynamicEmojiFlex) aLambdaS23S0200100_6.l0;
        if (iTalkRoomDynamicEmojiFlex != null && (digitAvatarEmojiData = iTalkRoomDynamicEmojiFlex.getDigitAvatarEmojiData()) != null) {
            int i = digitAvatarEmojiData.actionID;
            ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex2 = (ITalkRoomDynamicEmojiFlex) aLambdaS23S0200100_6.l0;
            if (i > 0) {
                C311320C2d.q.getClass();
                C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                if (c311320C2dLIZ != null && (interfaceC1616790s4AFl1 = c311320C2dLIZ.fl1()) != null) {
                    interfaceC1616790s4AFl1.LIZ(iTalkRoomDynamicEmojiFlex2);
                }
            }
        }
        C0CB7.LJLJJI(((C0A2M) c12m5.LIZJ).LIZ.getMessageId(), (ITalkRoomDynamicEmojiFlex) aLambdaS23S0200100_6.l0);
        C0AZ6 viewInterface = ((InteractEmojiPanelPresenter) aLambdaS23S0200100_6.l1).getViewInterface();
        if (viewInterface != null) {
            viewInterface.onSendInteractEmojiSuccess((C0A2M) c12m5.LIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        IRoomLinkMicSyncData iRoomLinkMicSyncData = (IRoomLinkMicSyncData) obj;
        long j = aLambdaS23S0200100_6.j2;
        long version = ((IJoinChannelResultBridge) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).getVersion();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("join_channel", j, version, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Success);
        ((IJoinChannelResultBridge) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).setLinkedUsers(iRoomLinkMicSyncData.getMLinkUsers());
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess((C12M5) aLambdaS23S0200100_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        long j = aLambdaS23S0200100_6.j2;
        long version = ((IJoinChannelResultBridge) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).getVersion();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("join_channel", j, version, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Timeout);
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess((C12M5) aLambdaS23S0200100_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        IRoomLinkMicSyncData iRoomLinkMicSyncData = (IRoomLinkMicSyncData) obj;
        long j = aLambdaS23S0200100_6.j2;
        long version = ((NewPlayerInfoListData) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).getVersion();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("list_v2", j, version, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Success);
        ((NewPlayerInfoListData) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).setMPlayerInfo(iRoomLinkMicSyncData.getMLinkUsers());
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess((C12M5) aLambdaS23S0200100_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        Throwable throwable = (Throwable) obj;
        C0CHC.LIZJ(((LinkCastAnchorWidget) aLambdaS23S0200100_6.l1).k, null, 0, false);
        LinkCastAnchorWidget linkCastAnchorWidget = (LinkCastAnchorWidget) aLambdaS23S0200100_6.l1;
        linkCastAnchorWidget.h = false;
        linkCastAnchorWidget.i = false;
        Intrinsics.checkNotNull(throwable);
        String strLIZIZ = C1428350nAE.LIZIZ(throwable);
        if (strLIZIZ == null) {
            strLIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119f68);
        }
        ToastUtil.centerToast(strLIZIZ);
        int typeValue = ((LinkScreenCastType) aLambdaS23S0200100_6.l0).getTypeValue();
        String programName = ((LinkCastAnchorWidget) aLambdaS23S0200100_6.l1).f5887m;
        long j = aLambdaS23S0200100_6.j2;
        Intrinsics.checkNotNullParameter(programName, "programName");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("program_type", String.valueOf(typeValue));
        jSONObject.put("program_name", programName);
        long jCurrentTimeMillis = 0;
        if (j > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - j;
        }
        C0CKT.LIZ.LJJ(LinkMonitorData.StartLinkCastData, C0CKT.LJIIZILJ(), jCurrentTimeMillis, throwable, jSONObject, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        long j = aLambdaS23S0200100_6.j2;
        long version = ((NewPlayerInfoListData) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).getVersion();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("list_v2", j, version, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Timeout);
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess((C12M5) aLambdaS23S0200100_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        long j = aLambdaS23S0200100_6.j2;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("list_v2", j, 0L, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Timeout);
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess(((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        long j = aLambdaS23S0200100_6.j2;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("get_settings", j, 0L, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Timeout);
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess(((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        IRoomLinkMicSyncData iRoomLinkMicSyncData = (IRoomLinkMicSyncData) obj;
        long j = aLambdaS23S0200100_6.j2;
        long version = ((ISilenceResponseBridge) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).getVersion();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("silence", j, version, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Success);
        ((ISilenceResponseBridge) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).setLinkedUsers(iRoomLinkMicSyncData.getMLinkUsers());
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess((C12M5) aLambdaS23S0200100_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        long j = aLambdaS23S0200100_6.j2;
        long version = ((ISilenceResponseBridge) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).getVersion();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("silence", j, version, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Timeout);
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess((C12M5) aLambdaS23S0200100_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        IRoomLinkMicSyncData iRoomLinkMicSyncData = (IRoomLinkMicSyncData) obj;
        long j = aLambdaS23S0200100_6.j2;
        long version = ((ISwitchSceneResponse) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).getVersion();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("switch_scene", j, version, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Success);
        ((ISwitchSceneResponse) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).setLinkedUsers(iRoomLinkMicSyncData.getMLinkUsers());
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess((C12M5) aLambdaS23S0200100_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        long j = aLambdaS23S0200100_6.j2;
        long version = ((ISwitchSceneResponse) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).getVersion();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("switch_scene", j, version, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Timeout);
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess((C12M5) aLambdaS23S0200100_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        IRoomLinkMicSyncData iRoomLinkMicSyncData = (IRoomLinkMicSyncData) obj;
        long j = aLambdaS23S0200100_6.j2;
        long version = ((IUnSilenceResponseBridge) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).getVersion();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("unSilence", j, version, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Success);
        ((IUnSilenceResponseBridge) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).setLinkedUsers(iRoomLinkMicSyncData.getMLinkUsers());
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess((C12M5) aLambdaS23S0200100_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter) aLambdaS23S0200100_6.l1).LJFF = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS23S0200100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIL(j, th);
        long id = ((IRoom) aLambdaS23S0200100_6.l0).getId();
        String ownerUserIdString = ((IRoom) aLambdaS23S0200100_6.l0).getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        C0CB7.LJJJI(id, ownerUserIdString, th);
        C0BY4 c0by4 = (C0BY4) ((com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter) aLambdaS23S0200100_6.l1).LIZIZ;
        Intrinsics.checkNotNull(th);
        c0by4.onFailed(th);
        ((C0BY4) ((com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter) aLambdaS23S0200100_6.l1).LIZIZ).Jg(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        long j = aLambdaS23S0200100_6.j2;
        long version = ((IUnSilenceResponseBridge) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).getVersion();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("unSilence", j, version, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Timeout);
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess((C12M5) aLambdaS23S0200100_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        IRoomLinkMicSyncData iRoomLinkMicSyncData = (IRoomLinkMicSyncData) obj;
        long j = aLambdaS23S0200100_6.j2;
        long version = ((ILinkerUpdatePositionResult) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).getVersion();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("update_position", j, version, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Success);
        ILinkerUpdatePositionResult iLinkerUpdatePositionResult = (ILinkerUpdatePositionResult) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ;
        List<IAnchorLinkUserBridge> mLinkUsers = iRoomLinkMicSyncData.getMLinkUsers();
        Intrinsics.checkNotNullExpressionValue(mLinkUsers, "getMLinkUsers(...)");
        iLinkerUpdatePositionResult.setLinkUsers(mLinkUsers);
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess((C12M5) aLambdaS23S0200100_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        long j = aLambdaS23S0200100_6.j2;
        long version = ((ILinkerUpdatePositionResult) ((C12M5) aLambdaS23S0200100_6.l0).LIZJ).getVersion();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("update_position", j, version, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Timeout);
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess((C12M5) aLambdaS23S0200100_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        Throwable th = (Throwable) obj;
        new C1417120ms7(2, new ALambdaS531S0200000_6((PkAudiencePreApplyViewModel) aLambdaS23S0200100_6.l1, (Room) aLambdaS23S0200100_6.l0, 27), AFLambdaS302S0000000_6.get$arr$(178)).LIZJ(th);
        ALogger.w("PkAudiencePreApplyViewModel", "", th);
        C0C7H.LJIIJ().LJIILL(0);
        if (!(th instanceof ApiServerException)) {
            ToastUtil.centerToast(R.string.__res_0x7f11a1cb);
        }
        C316620CMn.LJJI(System.currentTimeMillis() - aLambdaS23S0200100_6.j2, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        C0BV3 c0bv3 = (C0BV3) ((BaseTalkInviteListPresenter) aLambdaS23S0200100_6.l1).LIZIZ;
        if (c0bv3 != null) {
            IBaseUser user = ((ILinkPlayerInfoBridge) aLambdaS23S0200100_6.l0).getUser();
            Intrinsics.checkNotNull(user);
            c0bv3.CV(user, ((ILinkMultiInviteResponse) c12m5.LIZJ).getNoticeInfoList());
        }
        IBaseUser user2 = ((ILinkPlayerInfoBridge) aLambdaS23S0200100_6.l0).getUser();
        Intrinsics.checkNotNull(user2);
        String idString = user2.getIdString();
        IBaseUser user3 = ((ILinkPlayerInfoBridge) aLambdaS23S0200100_6.l0).getUser();
        Intrinsics.checkNotNull(user3);
        String secUid = user3.getSecUid();
        long j = aLambdaS23S0200100_6.j2;
        SimpleDateFormat simpleDateFormat = LinkPanelUtilKt.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        String str = c12m5.logId;
        DATA data = c12m5.LIZJ;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        InteractLinkFullLinkMonitor.LJIILIIL(idString, secUid, jCurrentTimeMillis, str, (ILinkMultiInviteResponse) data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        String idString;
        String secUid;
        C12M5 c12m5 = (C12M5) obj;
        C0BV3 c0bv3 = (C0BV3) ((BaseTalkInviteListPresenter) aLambdaS23S0200100_6.l1).LIZIZ;
        if (c0bv3 != null) {
            IBaseUser user = ((ILinkPlayerInfoBridge) aLambdaS23S0200100_6.l0).getUser();
            Intrinsics.checkNotNull(user);
            c0bv3.CV(user, ((ILinkMultiInviteResponse) c12m5.LIZJ).getNoticeInfoList());
        }
        IBaseUser user2 = ((ILinkPlayerInfoBridge) aLambdaS23S0200100_6.l0).getUser();
        if (user2 == null || (idString = user2.getIdString()) == null) {
            idString = "";
        }
        IBaseUser user3 = ((ILinkPlayerInfoBridge) aLambdaS23S0200100_6.l0).getUser();
        if (user3 != null) {
            secUid = user3.getSecUid();
        } else {
            secUid = null;
        }
        long j = aLambdaS23S0200100_6.j2;
        SimpleDateFormat simpleDateFormat = LinkPanelUtilKt.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        String str = c12m5.logId;
        DATA data = c12m5.LIZJ;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        InteractLinkFullLinkMonitor.LJIILIIL(idString, secUid, jCurrentTimeMillis, str, (ILinkMultiInviteResponse) data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        String idString;
        String secUid;
        Throwable th = (Throwable) obj;
        IBaseUser user = ((ILinkPlayerInfoBridge) aLambdaS23S0200100_6.l0).getUser();
        if (user == null || (idString = user.getIdString()) == null) {
            idString = "";
        }
        IBaseUser user2 = ((ILinkPlayerInfoBridge) aLambdaS23S0200100_6.l0).getUser();
        if (user2 != null) {
            secUid = user2.getSecUid();
        } else {
            secUid = null;
        }
        String strValueOf = String.valueOf(secUid);
        long j = aLambdaS23S0200100_6.j2;
        SimpleDateFormat simpleDateFormat = LinkPanelUtilKt.LIZ;
        InteractLinkFullLinkMonitor.LJIIL(idString, System.currentTimeMillis() - j, strValueOf, th);
        ExceptionUtils.handleException(((BaseTalkInviteListPresenter) aLambdaS23S0200100_6.l1).LIZIZ.getContext(), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        Throwable th = (Throwable) obj;
        new C1417120ms7(2, new ALambdaS531S0200000_6((VideoRoomAudiencePreApplyViewModel) aLambdaS23S0200100_6.l1, (IRoom) aLambdaS23S0200100_6.l0, 5), AFLambdaS302S0000000_6.get$arr$(134)).LIZJ(th);
        ALogger.w("VideoTalkLinkIntegrationWidget", th);
        C0C7H.LJIIJ().LJIILL(0);
        if (!(th instanceof ApiServerException)) {
            ToastUtil.centerToast(R.string.__res_0x7f11a1cb);
        }
        C0CKR.LJJI(th, System.currentTimeMillis() - aLambdaS23S0200100_6.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        int iIntValue;
        Integer numValueOf;
        C941030aUE c941030aUE = (C941030aUE) obj;
        int typeValue = ((LinkScreenCastType) aLambdaS23S0200100_6.l0).getTypeValue();
        String programName = ((LinkCastAnchorWidget) aLambdaS23S0200100_6.l1).f5887m;
        Integer numLJI = C309430Bxq.LJI();
        int targetUiLayout = 0;
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        InteractiveScreenCastOpenResponse interactiveScreenCastOpenResponse = (InteractiveScreenCastOpenResponse) c941030aUE.data;
        if (interactiveScreenCastOpenResponse != null) {
            targetUiLayout = (int) interactiveScreenCastOpenResponse.getTargetUiLayout();
        }
        long j = aLambdaS23S0200100_6.j2;
        String logId = c941030aUE.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        Intrinsics.checkNotNullParameter(programName, "programName");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("program_type", String.valueOf(typeValue));
        jSONObject.put("program_name", programName);
        jSONObject.put("current_ui_layout", String.valueOf(iIntValue));
        jSONObject.put("target_ui_layout", String.valueOf(targetUiLayout));
        long jCurrentTimeMillis = 0;
        if (j > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - j;
        }
        C0CKT.LJJIFFI(LinkMonitorData.StartLinkCastData, null, jCurrentTimeMillis, logId, jSONObject, 98);
        LinkCastAnchorWidget linkCastAnchorWidget = (LinkCastAnchorWidget) aLambdaS23S0200100_6.l1;
        InteractiveScreenCastOpenResponse interactiveScreenCastOpenResponse2 = (InteractiveScreenCastOpenResponse) c941030aUE.data;
        linkCastAnchorWidget.p = interactiveScreenCastOpenResponse2;
        if (interactiveScreenCastOpenResponse2 != null) {
            numValueOf = Integer.valueOf((int) interactiveScreenCastOpenResponse2.getTargetUiLayout());
        } else {
            numValueOf = null;
        }
        if (Intrinsics.areEqual(numValueOf, C309430Bxq.LJI())) {
            ((LinkCastAnchorWidget) aLambdaS23S0200100_6.l1).Ig();
        } else {
            ((LinkCastAnchorWidget) aLambdaS23S0200100_6.l1).j = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        ToastUtil.centerToast(R.string.__res_0x7f119cf7);
        ((MultiLinkAdminManager) aLambdaS23S0200100_6.l1).k.remove(((C313120C9b) aLambdaS23S0200100_6.l0).LIZIZ());
        String strLIZIZ = ((C313120C9b) aLambdaS23S0200100_6.l0).LIZIZ();
        String strLIZ = ((C313120C9b) aLambdaS23S0200100_6.l0).LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS23S0200100_6.j2;
        String str = c12m5.logId;
        DATA data = c12m5.LIZJ;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        InteractLinkFullLinkMonitor.LJIILIIL(strLIZIZ, strLIZ, jCurrentTimeMillis, str, (ILinkMultiInviteResponse) data);
        String strLIZIZ2 = ((C313120C9b) aLambdaS23S0200100_6.l0).LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "getUserId(...)");
        long jCurrentTimeMillis2 = System.currentTimeMillis() - aLambdaS23S0200100_6.j2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pos=");
        sb.append(((C313120C9b) aLambdaS23S0200100_6.l0).LIZLLL);
        sb.append(", teamId=");
        sb.append(((C313120C9b) aLambdaS23S0200100_6.l0).LJ);
        sb.append(", msgBoardItemId=");
        sb.append(((C313120C9b) aLambdaS23S0200100_6.l0).LJI);
        C0CB7.LJJ(jCurrentTimeMillis2, strLIZIZ2, StringBuilderCache.release(sb));
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String strLIZIZ3 = ((C313120C9b) aLambdaS23S0200100_6.l0).LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ3, "getUserId(...)");
        String strLIZ2 = ((C313120C9b) aLambdaS23S0200100_6.l0).LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ2, "getSecUid(...)");
        Intrinsics.checkNotNull(c12m5);
        long j = aLambdaS23S0200100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJJIZL(j, c12m5, strLIZIZ3, strLIZ2);
        CopyOnWriteArrayList<InterfaceC313280C9r> copyOnWriteArrayList = ((MultiLinkAdminManager) aLambdaS23S0200100_6.l1).f5911m;
        C313120C9b c313120C9b = (C313120C9b) aLambdaS23S0200100_6.l0;
        Iterator<InterfaceC313280C9r> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            InterfaceC313280C9r next = it.next();
            IBaseUser iBaseUser = c313120C9b.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(iBaseUser, "getUser(...)");
            next.N(iBaseUser, ((ILinkMultiInviteResponse) c12m5.LIZJ).getNoticeInfoList());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) throws JSONException {
        ApiServerException apiServerException;
        Throwable th = (Throwable) obj;
        ((MultiLinkAdminManager) aLambdaS23S0200100_6.l1).k.remove(((C313120C9b) aLambdaS23S0200100_6.l0).LIZIZ());
        String strLIZIZ = ((C313120C9b) aLambdaS23S0200100_6.l0).LIZIZ();
        String strLIZ = ((C313120C9b) aLambdaS23S0200100_6.l0).LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getSecUid(...)");
        InteractLinkFullLinkMonitor.LJIIL(strLIZIZ, System.currentTimeMillis() - aLambdaS23S0200100_6.j2, strLIZ, th);
        String strLIZIZ2 = ((C313120C9b) aLambdaS23S0200100_6.l0).LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "getUserId(...)");
        C0CB7.LJJI(strLIZIZ2, th, System.currentTimeMillis() - aLambdaS23S0200100_6.j2);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String strLIZIZ3 = ((C313120C9b) aLambdaS23S0200100_6.l0).LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ3, "getUserId(...)");
        String strLIZ2 = ((C313120C9b) aLambdaS23S0200100_6.l0).LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ2, "getSecUid(...)");
        long j = aLambdaS23S0200100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJJI(strLIZIZ3, j, strLIZ2, th);
        if (((C313120C9b) aLambdaS23S0200100_6.l0).LJI != 0) {
            RxBus.LIZJ().LIZ(new C270050AbQ(false));
        }
        CopyOnWriteArrayList<InterfaceC313280C9r> copyOnWriteArrayList = ((MultiLinkAdminManager) aLambdaS23S0200100_6.l1).f5911m;
        C313120C9b c313120C9b = (C313120C9b) aLambdaS23S0200100_6.l0;
        Iterator<InterfaceC313280C9r> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            InterfaceC313280C9r next = it.next();
            IBaseUser iBaseUser = c313120C9b.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(iBaseUser, "getUser(...)");
            next.ia(iBaseUser, th);
        }
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            String prompt = apiServerException.getPrompt();
            if (prompt == null) {
                prompt = C1621630sBy.LJJIII(R.string.__res_0x7f11a711);
            }
            ToastUtil.centerToast(prompt);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        IRoom value;
        RoomLinkMicAnchorSettings roomLinkMicAnchorSettings = (RoomLinkMicAnchorSettings) obj;
        long j = aLambdaS23S0200100_6.j2;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("get_settings", j, 0L, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Success);
        ((IAudienceSetting) ((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element).setSettingsExt(roomLinkMicAnchorSettings.settings);
        List<ILinkmicSetting> list = roomLinkMicAnchorSettings.settings;
        if (list != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS23S0200100_6.l0;
            for (ILinkmicSetting iLinkmicSetting : list) {
                boolean z = false;
                switch (iLinkmicSetting.getKey()) {
                    case 8:
                        ((IAudienceSetting) objectRef.element).setIsTurnOn(iLinkmicSetting.getValue());
                        break;
                    case 9:
                        IAudienceSetting iAudienceSetting = (IAudienceSetting) objectRef.element;
                        if (iLinkmicSetting.getValue() == 1) {
                            z = true;
                        }
                        iAudienceSetting.setAcceptNeedVerified(z);
                        break;
                    case 12:
                        IAudienceSetting iAudienceSetting2 = (IAudienceSetting) objectRef.element;
                        if (iLinkmicSetting.getValue() == 1) {
                            z = true;
                        }
                        iAudienceSetting2.setIntimateOnlyAcceptFollowerApply(z);
                        break;
                    case 14:
                        IAudienceSetting iAudienceSetting3 = (IAudienceSetting) objectRef.element;
                        if (iLinkmicSetting.getValue() == 1) {
                            z = true;
                        }
                        iAudienceSetting3.setIntimateChatOnlyJoinThroughInvitation(z);
                        break;
                    case 15:
                        IAudienceSetting iAudienceSetting4 = (IAudienceSetting) objectRef.element;
                        if (iLinkmicSetting.getValue() == 1) {
                            z = true;
                        }
                        iAudienceSetting4.setIntimateChatAcceptNeedVerified(z);
                        break;
                    case 16:
                        IAudienceSetting iAudienceSetting5 = (IAudienceSetting) objectRef.element;
                        if (iLinkmicSetting.getValue() == 1) {
                            z = true;
                        }
                        iAudienceSetting5.setAudioChatAcceptNeedVerified(z);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        IAudienceSetting iAudienceSetting6 = (IAudienceSetting) objectRef.element;
                        if (iLinkmicSetting.getValue() == 1) {
                            z = true;
                        }
                        iAudienceSetting6.setAudioChatOnlyAcceptFollowerApply(z);
                        break;
                }
            }
        }
        ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess(((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS23S0200100_6 aLambdaS23S0200100_6, Object obj) {
        long roomId;
        long selfDisciplineStartTime;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent;
        IListUserContentBridge content;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent2;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent3;
        IRoom value;
        IRoomLinkMicSyncData iRoomLinkMicSyncData = (IRoomLinkMicSyncData) obj;
        long j = aLambdaS23S0200100_6.j2;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C312330C6a.LIZ("list_v2", j, 0L, currentUserIdStr, roomId, TalkRoomBusinessFullLinkMonitor.WrdsStatusType.Success);
        if (iRoomLinkMicSyncData.getLinkerBaseInfo() == null) {
            ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess(((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element);
        } else {
            List<IAnchorLinkUserBridge> mLinkUsers = iRoomLinkMicSyncData.getMLinkUsers();
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZJ = C309360Bxj.LJFF().LIZJ();
            if (interfaceC1162204ZtLIZJ != null) {
                interfaceC1162204ZtLIZJ.setValue(Boolean.TRUE);
            }
            if (mLinkUsers != null) {
                for (IAnchorLinkUserBridge iAnchorLinkUserBridge : mLinkUsers) {
                    IListUserContentBridge content2 = iAnchorLinkUserBridge.getContent();
                    if (content2 != null && (linkMicAudienceContent3 = content2.getLinkMicAudienceContent()) != null) {
                        selfDisciplineStartTime = linkMicAudienceContent3.getSelfDisciplineStartTime();
                    } else {
                        selfDisciplineStartTime = 0;
                    }
                    if (selfDisciplineStartTime != 0 && (content = iAnchorLinkUserBridge.getContent()) != null && (linkMicAudienceContent2 = content.getLinkMicAudienceContent()) != null) {
                        linkMicAudienceContent2.setSelfDisciplineDurationTime((TimeUtil.LIZJ() - selfDisciplineStartTime) / 1000);
                    }
                    IListUserContentBridge content3 = iAnchorLinkUserBridge.getContent();
                    if (content3 != null && (linkMicAudienceContent = content3.getLinkMicAudienceContent()) != null) {
                        linkMicAudienceContent.setCurrentTime(TimeUtil.LIZJ() / 1000);
                    }
                }
            }
            ((NewPlayerInfoListData) ((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element).setMPlayerInfo(mLinkUsers);
            ((NewPlayerInfoListData) ((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element).setLinkerContentMap(iRoomLinkMicSyncData.getLinkerContentMap());
            ((NewPlayerInfoListData) ((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element).setLockedPositions(iRoomLinkMicSyncData.getLockedPositions());
            ((NewPlayerInfoListData) ((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element).setPositions(iRoomLinkMicSyncData.getPositions());
            ((NewPlayerInfoListData) ((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element).setHasMore(false);
            ((NewPlayerInfoListData) ((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element).setTotalCount(0L);
            ((NewPlayerInfoListData) ((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element).setPreOnlineList(new ArrayList());
            ((NewPlayerInfoListData) ((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element).setClientUiInfo(iRoomLinkMicSyncData.getClientUIInfo());
            ((SingleEmitter) aLambdaS23S0200100_6.l1).onSuccess(((Ref.ObjectRef) aLambdaS23S0200100_6.l0).element);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS23S0200100_6) (LINE:67239939) kotlin.jvm.internal.ALambdaS23S0200100_6.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS23S0200100_6) (LINE:67239941) kotlin.jvm.internal.ALambdaS23S0200100_6.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS23S0200100_6, kotlin.jvm.internal.Lambda] */
    public ALambdaS23S0200100_6(long j, long j2, Ref.ObjectRef<IAudienceSetting> objectRef, SingleEmitter<IAudienceSetting> singleEmitter) {
        long j3;
        Object obj;
        lambda.$t = singleEmitter;
        lambda.j2 = j3;
        lambda.l0 = obj;
        lambda.l1 = objectRef;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0200100_6(long j, C0CIQ c0ciq, LinkUserInfoCenterV2 linkUserInfoCenterV2, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = c0ciq;
        this.l1 = linkUserInfoCenterV2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS23S0200100_6) (LINE:67371011) kotlin.jvm.internal.ALambdaS23S0200100_6.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS23S0200100_6) (LINE:67371013) kotlin.jvm.internal.ALambdaS23S0200100_6.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS23S0200100_6, kotlin.jvm.internal.Lambda] */
    public ALambdaS23S0200100_6(long j, long j2, C12M5<IJoinChannelResultBridge> c12m5, SingleEmitter<C12M5<IJoinChannelResultBridge>> singleEmitter) {
        long j3;
        Object obj;
        lambda.$t = singleEmitter;
        lambda.j2 = j3;
        lambda.l0 = obj;
        lambda.l1 = c12m5;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0200100_6(long j, IRoom iRoom, AdminInviteAndApplyViewModel adminInviteAndApplyViewModel, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = iRoom;
        this.l1 = adminInviteAndApplyViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0200100_6(long j, PkAudiencePreApplyViewModel pkAudiencePreApplyViewModel, Room room, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = pkAudiencePreApplyViewModel;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0200100_6(long j, VideoRoomAudiencePreApplyViewModel videoRoomAudiencePreApplyViewModel, IRoom iRoom, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = videoRoomAudiencePreApplyViewModel;
        this.l0 = iRoom;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS23S0200100_6) (LINE:67633155) kotlin.jvm.internal.ALambdaS23S0200100_6.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS23S0200100_6) (LINE:67633157) kotlin.jvm.internal.ALambdaS23S0200100_6.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS23S0200100_6, kotlin.jvm.internal.Lambda] */
    public ALambdaS23S0200100_6(long j, long j2, SingleEmitter<NewPlayerInfoListData> singleEmitter, Ref.ObjectRef<NewPlayerInfoListData> objectRef) {
        long j3;
        Object obj;
        lambda.$t = objectRef;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = singleEmitter;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0200100_6(LinkCastAnchorWidget linkCastAnchorWidget, LinkScreenCastType linkScreenCastType, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = linkCastAnchorWidget;
        this.l0 = linkScreenCastType;
        this.j2 = j;
    }
}
