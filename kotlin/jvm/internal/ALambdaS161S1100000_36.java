package kotlin.jvm.internal;

import X.C0FQE;
import X.C1754050vdY;
import X.C1815490xEe;
import X.C1815600xEp;
import X.C1817500xHt;
import X.C1822560xQ3;
import X.C1835810xlQ;
import X.C1845650y1I;
import X.C1847250y3s;
import X.C1851590yAs;
import X.C1854550yFe;
import X.C1857370yKC;
import X.C407270FrG;
import X.C500380Jd3;
import X.C776370UQu;
import X.InterfaceC1845390y0s;
import X.RunnableC1811350x7y;
import Y.AConsumerS123S0100000_36;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.view.MotionEventCompat;
import com.bd.im.model.group.join.NormalGroupRecommendUpdateResponse;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.AvCallPanelContainer;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.fusion.XrAvCallManager;
import com.bytedance.android.xr.fusion.feedshare.XrClockCorrectConfig;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.clock.XrGuestRoomClock;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.RTMClockMsg;
import com.bytedance.android.xr.xrsdk_api.model.RTMClockMsgType;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgChannel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgModel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgMonitorInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditFragment;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatGroupReceiveViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatGroupReceiveCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SupportSearchRelationModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene;
import com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget;
import com.ss.android.ugc.aweme.im.search.ui.SearchResultContactVH;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineFolderLogic;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class ALambdaS161S1100000_36 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(AvCallViewDelegate avCallViewDelegate, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = avCallViewDelegate;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(XrGuestRoomClock xrGuestRoomClock, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = xrGuestRoomClock;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(GroupInfoEditFragment groupInfoEditFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = groupInfoEditFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(IncentiveChatGroupReceiveViewHolder incentiveChatGroupReceiveViewHolder, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = incentiveChatGroupReceiveViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(SharePanelWidget sharePanelWidget, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = sharePanelWidget;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(SearchResultContactVH searchResultContactVH, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchResultContactVH;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(ADVEditorEffectPanelMobHelper aDVEditorEffectPanelMobHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aDVEditorEffectPanelMobHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(GenericTemplateMobHelper genericTemplateMobHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = genericTemplateMobHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(String str, TopOnlineFolderLogic topOnlineFolderLogic, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = topOnlineFolderLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS161S1100000_36(String str, String str2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.s0 = str;
        this.l1 = str2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        List list = (List) obj;
        InterfaceC1845390y0s interfaceC1845390y0s = ((SupportSearchRelationModel) aLambdaS161S1100000_36.l1).k;
        if (interfaceC1845390y0s != null) {
            Intrinsics.checkNotNull(list);
            interfaceC1845390y0s.LLI(aLambdaS161S1100000_36.s0, list);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        List list = (List) obj;
        InterfaceC1845390y0s interfaceC1845390y0s = ((SupportSearchRelationModel) aLambdaS161S1100000_36.l1).k;
        if (interfaceC1845390y0s != null) {
            Intrinsics.checkNotNull(list);
            interfaceC1845390y0s.LLI(aLambdaS161S1100000_36.s0, list);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SharePanelWidget) aLambdaS161S1100000_36.l1).LJIILL(aLambdaS161S1100000_36.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        String secUid;
        IMUser iMUser = (IMUser) obj;
        SearchResultContactVH searchResultContactVH = (SearchResultContactVH) aLambdaS161S1100000_36.l1;
        String str = aLambdaS161S1100000_36.s0;
        if (iMUser != null) {
            secUid = iMUser.getSecUid();
        } else {
            secUid = null;
        }
        searchResultContactVH.h2(C1857370yKC.LIZIZ(str, secUid));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((GenericTemplateMobHelper) aLambdaS161S1100000_36.l1).LJIJJ(aLambdaS161S1100000_36.s0).builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        String answer = (String) obj;
        Intrinsics.checkNotNullParameter(answer, "answer");
        IMEnterGroupDialog iMEnterGroupDialog = (IMEnterGroupDialog) aLambdaS161S1100000_36.l1;
        iMEnterGroupDialog.groupAnswer = answer;
        iMEnterGroupDialog.applyToEnterGroup(aLambdaS161S1100000_36.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        String string;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start group chat directly, convShortId=");
        sb.append(aLambdaS161S1100000_36.s0);
        sb.append(", ");
        if (c1835810xlQ != null) {
            string = c1835810xlQ.toString();
        } else {
            string = null;
        }
        sb.append(string);
        IMLog.i("IncentiveChatService", StringBuilderCache.release(sb));
        Function0 function0 = (Function0) aLambdaS161S1100000_36.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        String displayName;
        IMMember iMMember = (IMMember) obj;
        DuxTextView title = ((IncentiveChatGroupReceiveCellUI) aLambdaS161S1100000_36.l1).getTitle();
        if (title != null) {
            String str = aLambdaS161S1100000_36.s0;
            Intrinsics.checkNotNull(str);
            Object[] objArr = new Object[1];
            IncentiveChatGroupReceiveCellUI incentiveChatGroupReceiveCellUI = (IncentiveChatGroupReceiveCellUI) aLambdaS161S1100000_36.l1;
            if (iMMember != null) {
                displayName = iMMember.getDisplayName();
            } else {
                displayName = null;
            }
            objArr[0] = incentiveChatGroupReceiveCellUI.checkLength(displayName);
            String str2 = String.format(str, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            title.setText(str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            IMUser iMUser2 = (IMUser) aLambdaS161S1100000_36.l1;
            String str = aLambdaS161S1100000_36.s0;
            if (iMUser2.getFollowStatus() == 0) {
                iMUser2.setBlock(iMUser.isBlock());
            }
            RelationFetchManager.a.getClass();
            if (str == null || (!str.equals(RelationFetchScene.COLDUP_FULL))) {
                iMUser2.setUserNotSee(iMUser.getUserNotSee());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        String uid;
        int followStatus;
        IMUser iMUser = (IMUser) obj;
        String strR2 = ((SearchResultContactVH) aLambdaS161S1100000_36.l1).r2();
        String str = aLambdaS161S1100000_36.s0;
        str.toString();
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, C0FQE.LIZ())) {
            followStatus = 0;
        } else if (iMUser != null) {
            followStatus = iMUser.getFollowStatus();
        } else {
            followStatus = -1;
        }
        C1851590yAs.LIZIZ(followStatus, strR2, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xxxx wyh folder refreshAndSaveRequest, from: ");
        sb.append(aLambdaS161S1100000_36.s0);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        TopOnlineFolderLogic topOnlineFolderLogic = (TopOnlineFolderLogic) aLambdaS161S1100000_36.l1;
        if (!topOnlineFolderLogic.isRequest) {
            topOnlineFolderLogic.mobShowOrClick(true, topOnlineFolderLogic.getState(), ((TopOnlineFolderLogic) aLambdaS161S1100000_36.l1).textProvider.LIZIZ);
            ((TopOnlineFolderLogic) aLambdaS161S1100000_36.l1).isRequest = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        GenericEffectPanelMob.LIZ(((GenericEffectPanelMobHelper) aLambdaS161S1100000_36.l1).a, creativeMobEvent);
        creativeMobEvent.appendParam("tab_name", aLambdaS161S1100000_36.s0);
        creativeMobEvent.appendParam("panel_type", "main_panel");
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((GenericEffectPanelMobHelper) aLambdaS161S1100000_36.l1).d);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        Throwable th = (Throwable) obj;
        ((Function2) aLambdaS161S1100000_36.l1).invoke(Boolean.FALSE, null);
        C1847250y3s.LJ(-1, -1L, "reflow", aLambdaS161S1100000_36.s0, "share_token_info", th.getMessage());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchIncentiveShareDialogInfo fail, error=");
        sb.append(th.getMessage());
        IMLog.e("IncentiveChatService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        String string;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start private chat success, convShortId=");
        sb.append(aLambdaS161S1100000_36.s0);
        sb.append(", ");
        if (c1835810xlQ != null) {
            string = c1835810xlQ.toString();
        } else {
            string = null;
        }
        sb.append(string);
        IMLog.i("IncentiveChatService", StringBuilderCache.release(sb));
        Function0 function0 = (Function0) aLambdaS161S1100000_36.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        String string;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start group chat, convShortId=");
        sb.append(aLambdaS161S1100000_36.s0);
        sb.append(", ");
        if (c1835810xlQ != null) {
            string = c1835810xlQ.toString();
        } else {
            string = null;
        }
        sb.append(string);
        IMLog.i("IncentiveChatService", StringBuilderCache.release(sb));
        Function0 function0 = (Function0) aLambdaS161S1100000_36.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) throws JSONException {
        String str;
        ServerRoom serverRoom;
        ((Boolean) obj).booleanValue();
        AvCallPanelContainer avCallPanelContainer = ((AvCallViewDelegate) aLambdaS161S1100000_36.l1).A;
        String roomId = null;
        if (avCallPanelContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
            avCallPanelContainer = null;
        }
        avCallPanelContainer.getClass();
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallPanelContainer", "showEffectSwitchBubble. ", 1);
        TimonTransmit.android_view_View_postDelayed(avCallPanelContainer.LJIIL(), new RunnableC1811350x7y(avCallPanelContainer), 500L);
        String str2 = C1817500xHt.LIZ;
        XrRoomInfo xrRoomInfo = ((AvCallViewDelegate) aLambdaS161S1100000_36.l1).e;
        if (xrRoomInfo != null && xrRoomInfo.LJJIIZI()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        XrRoomInfo xrRoomInfo2 = ((AvCallViewDelegate) aLambdaS161S1100000_36.l1).e;
        if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        }
        C1817500xHt.LJIJJLI(aLambdaS161S1100000_36.s0, "", roomId, str, ProfileManager.VERSION, null, "personal", "self", 576);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS161S1100000_36 r5, java.lang.Object r6) throws org.json.JSONException {
        /*
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r6 = (com.bytedance.android.xr.chatroom.data.server.ServerRoom) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.List r0 = r6.getParticipantList()
            r3 = 0
            if (r0 == 0) goto L31
            java.lang.String r4 = r5.s0
            java.util.Iterator r2 = r0.iterator()
        L14:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L31
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant r0 = (com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant) r0
            java.lang.Long r0 = r0.getUserId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L14
            if (r1 != 0) goto L4a
        L31:
            com.bytedance.android.xr.business.event.XrRtcMonitorHelper r0 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LIZ
            java.lang.Object r0 = r5.l1
            com.bytedance.android.xr.fusion.XrAvCallManager r0 = (com.bytedance.android.xr.fusion.XrAvCallManager) r0
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r0.c
            if (r0 == 0) goto L4d
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            if (r0 == 0) goto L4d
            java.lang.String r2 = r0.getRoomId()
        L43:
            java.lang.String r1 = "unexpect_join"
            r0 = 60
            com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJIILIIL(r2, r1, r3, r0)
        L4a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4d:
            r2 = r3
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS161S1100000_36.invoke$1(kotlin.jvm.internal.ALambdaS161S1100000_36, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        String string;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start private chat success, convShortId=");
        sb.append(aLambdaS161S1100000_36.s0);
        sb.append(", ");
        if (c1835810xlQ != null) {
            string = c1835810xlQ.toString();
        } else {
            string = null;
        }
        sb.append(string);
        IMLog.i("IncentiveChatService", StringBuilderCache.release(sb));
        Function0 function0 = (Function0) aLambdaS161S1100000_36.l1;
        if (function0 != null) {
            function0.invoke();
        }
        C1847250y3s.LJ(0, null, "reflow", "private", "send_invite", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        String strRelease;
        IMMember iMMember = (IMMember) obj;
        DuxTextView duxTextView = ((IncentiveChatGroupReceiveViewHolder) aLambdaS161S1100000_36.l1).N4;
        if (duxTextView != null) {
            String str = aLambdaS161S1100000_36.s0;
            Intrinsics.checkNotNull(str);
            Object[] objArr = new Object[1];
            IncentiveChatGroupReceiveViewHolder incentiveChatGroupReceiveViewHolder = (IncentiveChatGroupReceiveViewHolder) aLambdaS161S1100000_36.l1;
            if (iMMember != null) {
                strRelease = iMMember.getDisplayName();
            } else {
                strRelease = null;
            }
            incentiveChatGroupReceiveViewHolder.getClass();
            if (strRelease == null) {
                strRelease = "";
            } else if (strRelease.length() > 5) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) strRelease.subSequence(0, 4));
                sb.append("...");
                strRelease = StringBuilderCache.release(sb);
            }
            objArr[0] = strRelease;
            String str2 = String.format(str, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            duxTextView.setText(str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        Boolean boolValueOf;
        NormalGroupRecommendUpdateResponse normalGroupRecommendUpdateResponse = (NormalGroupRecommendUpdateResponse) obj;
        IMModuleTag iMModuleTag = IMModuleTag.RECOMMEND_GROUP_CELL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call updateRemote success with needHideNextTime: ");
        if (normalGroupRecommendUpdateResponse != null) {
            boolValueOf = Boolean.valueOf(normalGroupRecommendUpdateResponse.LJJLIIIJLJLI());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" body ");
        sb.append((C407270FrG) aLambdaS161S1100000_36.l1);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (normalGroupRecommendUpdateResponse != null && normalGroupRecommendUpdateResponse.LJJLIIIJLJLI()) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ, "get(...)");
            C1845650y1I.LIZIZ(new ALambdaS87S1000000_36(aLambdaS161S1100000_36.s0, 1), AFLambdaS394S0000000_36.get$arr$(95), c1754050vdYLJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        XrGuestRoomClock xrGuestRoomClock = (XrGuestRoomClock) aLambdaS161S1100000_36.l1;
        xrGuestRoomClock.LJII++;
        xrGuestRoomClock.LJIIIIZZ = 0L;
        String targetUserId = aLambdaS161S1100000_36.s0;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startCorrectClockWithTargetUser targetUid = ");
        sb.append(targetUserId);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "xr_clock_guest", StringBuilderCache.release(sb), 1);
        if (xrGuestRoomClock.LJFF()) {
            xrGuestRoomClock.LJI = targetUserId;
            XrClockCorrectConfig xrClockCorrectConfig = C1815490xEe.LIZ;
            xrGuestRoomClock.LJIIIZ = Observable.intervalRange(0L, xrClockCorrectConfig.getHandCount() * 1, 0L, xrClockCorrectConfig.getIntervalNextTime() * 1, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS161S1100000_36(xrGuestRoomClock, targetUserId, 3), 2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        String strLJJJLZIJ;
        int role;
        Conversation conversationLIZIZ;
        Member member;
        Conversation conversationLIZIZ2;
        Integer num = (Integer) obj;
        GroupInfoEditFragment groupInfoEditFragment = (GroupInfoEditFragment) aLambdaS161S1100000_36.l1;
        String str = groupInfoEditFragment.r;
        String str2 = groupInfoEditFragment.u;
        ConversationModelImpl conversationModelImpl = groupInfoEditFragment.s;
        if (conversationModelImpl != null && (conversationLIZIZ2 = conversationModelImpl.LIZIZ()) != null) {
            strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLIZIZ2);
        } else {
            strLJJJLZIJ = "";
        }
        ConversationModelImpl conversationModelImpl2 = ((GroupInfoEditFragment) aLambdaS161S1100000_36.l1).s;
        if (conversationModelImpl2 != null && (conversationLIZIZ = conversationModelImpl2.LIZIZ()) != null && (member = conversationLIZIZ.getMember()) != null) {
            role = member.getRole();
        } else {
            role = -1;
        }
        C1854550yFe.LJJJJI(role, str, str2, "click_button", strLJJJLZIJ);
        ((GroupInfoEditFragment) aLambdaS161S1100000_36.l1).GV(num, aLambdaS161S1100000_36.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        String strLJJJLZIJ;
        int role;
        Conversation conversationLIZIZ;
        Member member;
        Conversation conversationLIZIZ2;
        Integer num = (Integer) obj;
        GroupInfoEditFragment groupInfoEditFragment = (GroupInfoEditFragment) aLambdaS161S1100000_36.l1;
        String str = groupInfoEditFragment.r;
        String str2 = groupInfoEditFragment.u;
        ConversationModelImpl conversationModelImpl = groupInfoEditFragment.s;
        if (conversationModelImpl != null && (conversationLIZIZ2 = conversationModelImpl.LIZIZ()) != null) {
            strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLIZIZ2);
        } else {
            strLJJJLZIJ = "";
        }
        ConversationModelImpl conversationModelImpl2 = ((GroupInfoEditFragment) aLambdaS161S1100000_36.l1).s;
        if (conversationModelImpl2 != null && (conversationLIZIZ = conversationModelImpl2.LIZIZ()) != null && (member = conversationLIZIZ.getMember()) != null) {
            role = member.getRole();
        } else {
            role = -1;
        }
        C1854550yFe.LJJJJI(role, str, str2, "click_popup", strLJJJLZIJ);
        ((GroupInfoEditFragment) aLambdaS161S1100000_36.l1).GV(num, aLambdaS161S1100000_36.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a1, code lost:
    
        r1 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType.UNKNOWN;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$22(kotlin.jvm.internal.ALambdaS161S1100000_36 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r8 = (com.ss.android.ugc.aweme.app.event.EventMapBuilder) r8
            java.lang.String r0 = "$this$creativeMobEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper r0 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.a
            com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob.LIZ(r0, r8)
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper r0 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.a
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper.LIZ(r0, r8)
            java.lang.String r1 = "category_name"
            java.lang.String r0 = r7.s0
            r8.appendParam(r1, r0)
            java.lang.String r1 = "panel_type"
            java.lang.String r0 = "main_panel"
            r8.appendParam(r1, r0)
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper r0 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper) r0
            r0.LJIILJJIL(r8)
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper r0 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper) r0
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r0.b
            java.util.List r0 = r0.getCategoryList()
            r4 = 0
            if (r0 == 0) goto L80
            java.lang.String r3 = r7.s0
            java.util.Iterator r2 = r0.iterator()
        L41:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7e
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel r0 = (com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel) r0
            java.lang.String r0 = r0.getName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L41
        L58:
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel r1 = (com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel) r1
        L5a:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel.ADVGenericEffectCategoryModel
            if (r0 == 0) goto Lc9
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel$ADVGenericEffectCategoryModel r1 = (com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel.ADVGenericEffectCategoryModel) r1
            if (r1 == 0) goto Lc9
            java.lang.Object r6 = r7.l1
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper r6 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper) r6
            java.lang.String r7 = r7.s0
            com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel r1 = r1.getCategoryModel()
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r1 = r1.getExtra()
            if (r1 == 0) goto La4
            int r0 = r1.length()
            if (r0 == 0) goto La4
            goto L82
        L7e:
            r1 = r4
            goto L58
        L80:
            r1 = r4
            goto L5a
        L82:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> La7
            r2.<init>(r1)     // Catch: java.lang.Exception -> La7
            java.lang.String r1 = "categoryType"
            r0 = -1
            int r5 = r2.optInt(r1, r0)     // Catch: java.lang.Exception -> La7
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType[] r4 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType.values()     // Catch: java.lang.Exception -> La7
            int r3 = r4.length     // Catch: java.lang.Exception -> La7
            r2 = 0
        L94:
            if (r2 >= r3) goto La1
            r1 = r4[r2]     // Catch: java.lang.Exception -> La7
            int r0 = r1.getType()     // Catch: java.lang.Exception -> La7
            if (r0 == r5) goto Lba
            int r2 = r2 + 1
            goto L94
        La1:
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType r1 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType.UNKNOWN     // Catch: java.lang.Exception -> La7
            goto Lba
        La4:
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType r1 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType.UNKNOWN
            goto Lba
        La7:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.t.inf.adv.v2.ef.ADVEditorEffectExtKt"
            java.lang.String r0 = "getCategoryType"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            X.0RzN r0 = X.C718060RzN.LIZIZ
            X.C1G59.LJIIIZ(r0, r4)
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType r1 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType.UNKNOWN
        Lba:
            r6.getClass()
            java.lang.String r0 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper.LJJI(r1)
            if (r0 == 0) goto Lc4
            r7 = r0
        Lc4:
            java.lang.String r0 = "tab_name"
            r8.appendParam(r0, r7)
        Lc9:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS161S1100000_36.invoke$22(kotlin.jvm.internal.ALambdaS161S1100000_36, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS161S1100000_36 aLambdaS161S1100000_36, Object obj) {
        int i;
        XrGuestRoomClock xrGuestRoomClock = (XrGuestRoomClock) aLambdaS161S1100000_36.l1;
        if (xrGuestRoomClock.LJIIJJI) {
            xrGuestRoomClock.LJIIIIZZ++;
            xrGuestRoomClock.LIZLLL = SystemClock.elapsedRealtime();
            String roomId = null;
            RTMClockMsg rTMClockMsg = new RTMClockMsg(Integer.valueOf(RTMClockMsgType.REQUEST.getValue()), Double.valueOf(((XrGuestRoomClock) aLambdaS161S1100000_36.l1).LIZLLL), Double.valueOf(0.0d));
            if (Math.random() < C776370UQu.LIZ.getMsgReportSample()) {
                i = 1;
            } else {
                i = 0;
            }
            ServerRoom serverRoom = ((XrGuestRoomClock) aLambdaS161S1100000_36.l1).LIZ;
            String roomId2 = null;
            if (serverRoom != null) {
                roomId = serverRoom.getRoomId();
            }
            String strValueOf = String.valueOf(XrUserManager.LIZJ());
            XrFeedShareSceneManager.a.getClass();
            XrMsgModel xrMsgModel = new XrMsgModel(C500380Jd3.LIZ(), Integer.valueOf(XrMsgType.CLOCK.getValue()), GsonUtil.toJson(rTMClockMsg), GsonUtil.toJson(new XrMsgMonitorInfo(strValueOf, Long.valueOf(XrFeedShareSceneManager.LJIIL()), Integer.valueOf(i), roomId)));
            XrGuestRoomClock xrGuestRoomClock2 = (XrGuestRoomClock) aLambdaS161S1100000_36.l1;
            if (xrGuestRoomClock2.LIZIZ != null) {
                XrMsgChannel xrMsgChannel = XrMsgChannel.RTM;
                ServerRoom serverRoom2 = xrGuestRoomClock2.LIZ;
                if (serverRoom2 != null) {
                    roomId2 = serverRoom2.getRoomId();
                }
                C1815600xEp.LIZLLL(xrMsgChannel, roomId2, aLambdaS161S1100000_36.s0, xrMsgModel);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(IncentiveChatGroupReceiveCellUI incentiveChatGroupReceiveCellUI, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = incentiveChatGroupReceiveCellUI;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(XrAvCallManager xrAvCallManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = xrAvCallManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(C407270FrG c407270FrG, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c407270FrG;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(IMEnterGroupDialog iMEnterGroupDialog, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = iMEnterGroupDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS161S1100000_36(Function2 function2, Function2<? super Boolean, ? super AppCompatDialog, Unit> function22, String str) {
        super(1);
        this.$t = str;
        this.l1 = function2;
        this.s0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(SupportSearchRelationModel supportSearchRelationModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = supportSearchRelationModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(GenericEffectPanelMobHelper genericEffectPanelMobHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = genericEffectPanelMobHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S1100000_36(IMUser iMUser, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = iMUser;
        this.s0 = str;
    }
}
