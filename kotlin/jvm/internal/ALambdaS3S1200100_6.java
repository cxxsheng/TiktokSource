package kotlin.jvm.internal;

import X.C04YE;
import X.C0A2M;
import X.C0AK0;
import X.C0C62;
import X.C0C8B;
import X.C0C9D;
import X.C0CB2;
import X.C0CB7;
import X.C0CBI;
import X.C0CBJ;
import X.C0CCU;
import X.C0CHC;
import X.C0CKT;
import X.C12M5;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310650Bzo;
import X.C311320C2d;
import X.C941030aUE;
import X.InterfaceC1162304Zu;
import X.InterfaceC1616790s4A;
import X.InterfaceC292650BSi;
import X.InterfaceC313470CAk;
import X.InterfaceC316000CKd;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.linkcast.LinkCastAnchorWidget;
import com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastCloseResponse;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomAnchorWidget;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter;
import com.bytedance.android.live.liveinteract.videotalk.utils.panel.MultiLinkLynxEmojiPanelActionHandler;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout;
import com.bytedance.android.livesdk.chatroom.model.IInteractListResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUnSilenceResponseBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS3S1200100_6 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1200100_6 aLambdaS3S1200100_6, Object obj) throws JSONException {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ((C0CBJ) aLambdaS3S1200100_6.l2).e = false;
        InteractLinkFullLinkMonitor.LJJLIIIJL(System.currentTimeMillis() - aLambdaS3S1200100_6.j3, aLambdaS3S1200100_6.s0, throwable);
        C0CB7.LJLZ(aLambdaS3S1200100_6.s0, "", throwable);
        C0CCU c0ccu = ((C0CBJ) aLambdaS3S1200100_6.l2).b;
        if (c0ccu != null) {
            c0ccu.onUnSilenceFailed(aLambdaS3S1200100_6.s0, throwable);
        }
        C0CB2 c0cb2 = (C0CB2) aLambdaS3S1200100_6.l1;
        if (c0cb2 != null) {
            c0cb2.onError(throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1200100_6 aLambdaS3S1200100_6, Object obj) throws JSONException {
        String strLJJLI;
        C12M5 c12m5 = (C12M5) obj;
        ((C0CBJ) aLambdaS3S1200100_6.l2).e = false;
        InteractLinkFullLinkMonitor.LJJLIIIJLJLI(System.currentTimeMillis() - aLambdaS3S1200100_6.j3, aLambdaS3S1200100_6.s0, c12m5.logId);
        String str = aLambdaS3S1200100_6.s0;
        List<IAnchorLinkUserBridge> linkedUsers = ((IUnSilenceResponseBridge) c12m5.LIZJ).getLinkedUsers();
        String string = null;
        if (linkedUsers != null) {
            strLJJLI = C309430Bxq.LJJLI(linkedUsers);
        } else {
            strLJJLI = null;
        }
        Map<Long, IRoomLinkerContentBridge> linkerContentMap = ((IUnSilenceResponseBridge) c12m5.LIZJ).getLinkerContentMap();
        if (linkerContentMap != null) {
            string = linkerContentMap.toString();
        }
        C0CB7.LJLLLLLL(str, "", strLJJLI, string);
        C0CCU c0ccu = ((C0CBJ) aLambdaS3S1200100_6.l2).b;
        if (c0ccu != null) {
            c0ccu.onUnSilenceSuccess(aLambdaS3S1200100_6.s0);
        }
        C0CB2 c0cb2 = (C0CB2) aLambdaS3S1200100_6.l1;
        if (c0cb2 != null) {
            c0cb2.onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS3S1200100_6 aLambdaS3S1200100_6, Object obj) throws JSONException {
        CustomApiServerException customApiServerException;
        Throwable th = (Throwable) obj;
        InterfaceC316000CKd interfaceC316000CKd = (InterfaceC316000CKd) aLambdaS3S1200100_6.l1;
        if (interfaceC316000CKd != null) {
            if (th instanceof CustomApiServerException) {
                customApiServerException = (CustomApiServerException) th;
            } else {
                customApiServerException = null;
            }
            interfaceC316000CKd.LIZ(false, customApiServerException);
        }
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long id = ((LinkmicSubtitleBusinessWidget) aLambdaS3S1200100_6.l2).getRoom().getId();
        String content = aLambdaS3S1200100_6.s0;
        long j = aLambdaS3S1200100_6.j3;
        talkRoomBusinessFullLinkMonitor.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_id", id);
        jSONObject.put(MiPushMessage.KEY_CONTENT, content);
        TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.UpdateAudioSubtitleSettingMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), th, jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S1200100_6 aLambdaS3S1200100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C0CHC.LIZLLL(((LinkCastAnchorWidget) aLambdaS3S1200100_6.l2).k, false, aLambdaS3S1200100_6.s0, false);
        ((LinkCastAnchorWidget) aLambdaS3S1200100_6.l2).h = true;
        ToastUtil.centerToast(th.getMessage());
        ToastUtil.centerToast(R.string.__res_0x7f119f63);
        String source = aLambdaS3S1200100_6.s0;
        int typeValue = ((LinkScreenCastType) aLambdaS3S1200100_6.l1).getTypeValue();
        String programName = ((LinkCastAnchorWidget) aLambdaS3S1200100_6.l2).f5887m;
        Intrinsics.checkNotNull(th);
        long j = aLambdaS3S1200100_6.j3;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(programName, "programName");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source", source);
        jSONObject.put("program_type", String.valueOf(typeValue));
        jSONObject.put("program_name", programName);
        long jCurrentTimeMillis = 0;
        if (j > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - j;
        }
        C0CKT.LIZ.LJJ(LinkMonitorData.StopLinkCastData, C0CKT.LJIIZILJ(), jCurrentTimeMillis, th, jSONObject, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS3S1200100_6 aLambdaS3S1200100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((GuestLinkManager) aLambdaS3S1200100_6.l2).g = false;
        InteractLinkFullLinkMonitor.LJIJJLI(System.currentTimeMillis() - aLambdaS3S1200100_6.j3, aLambdaS3S1200100_6.s0, th);
        C0CB7.LJ(System.currentTimeMillis() - aLambdaS3S1200100_6.j3, aLambdaS3S1200100_6.s0, th);
        Iterator<C0C9D> it = ((GuestLinkManager) aLambdaS3S1200100_6.l2).e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0C9D next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJLIIL(aLambdaS3S1200100_6.s0, th);
        }
        C04YE c04ye = (C04YE) aLambdaS3S1200100_6.l1;
        if (c04ye != null) {
            c04ye.accept(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS3S1200100_6 aLambdaS3S1200100_6, Object obj) throws JSONException {
        InterfaceC313470CAk viewInterface;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ALogger.stacktrace(6, ((AudioManagerPresenter) aLambdaS3S1200100_6.l2).k, throwable.getStackTrace());
        ((AudioManagerPresenter) aLambdaS3S1200100_6.l2).g = false;
        InteractLinkFullLinkMonitor.LJJJJJ(System.currentTimeMillis() - aLambdaS3S1200100_6.j3, aLambdaS3S1200100_6.s0, throwable);
        C0CB7.LJLL(aLambdaS3S1200100_6.s0, "", throwable);
        if (((AudioManagerPresenter) aLambdaS3S1200100_6.l2).getViewInterface() != null && (viewInterface = ((AudioManagerPresenter) aLambdaS3S1200100_6.l2).getViewInterface()) != null) {
            viewInterface.onSilenceFailed(aLambdaS3S1200100_6.s0, throwable);
        }
        C0CB2 c0cb2 = (C0CB2) aLambdaS3S1200100_6.l1;
        if (c0cb2 != null) {
            c0cb2.onError(throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS3S1200100_6 aLambdaS3S1200100_6, Object obj) throws JSONException {
        InterfaceC313470CAk viewInterface;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ALogger.stacktrace(6, ((AudioManagerPresenter) aLambdaS3S1200100_6.l2).k, throwable.getStackTrace());
        ((AudioManagerPresenter) aLambdaS3S1200100_6.l2).h = false;
        InteractLinkFullLinkMonitor.LJJLIIIJL(System.currentTimeMillis() - aLambdaS3S1200100_6.j3, aLambdaS3S1200100_6.s0, throwable);
        C0CB7.LJLZ(aLambdaS3S1200100_6.s0, "", throwable);
        if (((AudioManagerPresenter) aLambdaS3S1200100_6.l2).getViewInterface() != null && (viewInterface = ((AudioManagerPresenter) aLambdaS3S1200100_6.l2).getViewInterface()) != null) {
            viewInterface.onUnSilenceFailed(aLambdaS3S1200100_6.s0, throwable);
        }
        C0CB2 c0cb2 = (C0CB2) aLambdaS3S1200100_6.l1;
        if (c0cb2 != null) {
            c0cb2.onError(throwable);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS3S1200100_6 aLambdaS3S1200100_6, Object obj) throws JSONException {
        C0AK0 digitAvatarEmojiData;
        InterfaceC1616790s4A<ITalkRoomDynamicEmojiFlex> interfaceC1616790s4AFl1;
        C12M5 c12m5 = (C12M5) obj;
        MultiLinkLynxEmojiPanelActionHandler.h = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji = (TalkRoomBaseDynamicEmoji) aLambdaS3S1200100_6.l2;
        long j = talkRoomBaseDynamicEmoji.emojiId;
        int i = talkRoomBaseDynamicEmoji.emojiType;
        long j2 = aLambdaS3S1200100_6.j3;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJL(i, j, j2, str);
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji2 = (TalkRoomBaseDynamicEmoji) aLambdaS3S1200100_6.l2;
        if (talkRoomBaseDynamicEmoji2 != null && (digitAvatarEmojiData = talkRoomBaseDynamicEmoji2.getDigitAvatarEmojiData()) != null) {
            int i2 = digitAvatarEmojiData.actionID;
            TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji3 = (TalkRoomBaseDynamicEmoji) aLambdaS3S1200100_6.l2;
            if (i2 > 0) {
                C311320C2d.q.getClass();
                C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                if (c311320C2dLIZ != null && (interfaceC1616790s4AFl1 = c311320C2dLIZ.fl1()) != null) {
                    interfaceC1616790s4AFl1.LIZ(talkRoomBaseDynamicEmoji3);
                }
            }
        }
        C0CB7.LJLJJI(((C0A2M) c12m5.LIZJ).LIZ.getMessageId(), (TalkRoomBaseDynamicEmoji) aLambdaS3S1200100_6.l2);
        MultiLinkLynxEmojiPanelActionHandler.a.LJIIIZ((DataCenter) aLambdaS3S1200100_6.l1, (C0A2M) c12m5.LIZJ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.List] */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS3S1200100_6 aLambdaS3S1200100_6, Object obj) throws JSONException {
        Long lValueOf;
        InterfaceC1162304Zu interfaceC1162304ZuLIZLLL;
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS3S1200100_6.j3;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIZ(j, response);
        ((Ref.ObjectRef) aLambdaS3S1200100_6.l1).element = ((IInteractListResponse) response.LIZJ).getInteractItems();
        MultiLinkVideoTalkRoomAnchorWidget multiLinkVideoTalkRoomAnchorWidget = (MultiLinkVideoTalkRoomAnchorWidget) aLambdaS3S1200100_6.l2;
        DataCenter dataCenter = multiLinkVideoTalkRoomAnchorWidget.dataCenter;
        IRoom mRoom = multiLinkVideoTalkRoomAnchorWidget.getMRoom();
        if (mRoom != null) {
            lValueOf = Long.valueOf(mRoom.getRoomId());
        } else {
            lValueOf = null;
        }
        C0C62 c0c62LJIIIIZZ = C309360Bxj.LJIIIIZZ(lValueOf, dataCenter);
        if (c0c62LJIIIIZZ != null && (interfaceC1162304ZuLIZLLL = c0c62LJIIIIZZ.LIZLLL()) != null) {
            interfaceC1162304ZuLIZLLL.setValue(((Ref.ObjectRef) aLambdaS3S1200100_6.l1).element);
        }
        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ != null) {
            Context context = ((MultiLinkVideoTalkRoomAnchorWidget) aLambdaS3S1200100_6.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DataCenter dataCenter2 = ((MultiLinkVideoTalkRoomAnchorWidget) aLambdaS3S1200100_6.l2).dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            interfaceC292650BSiLIZ.B01(context, dataCenter2, ((MultiLinkVideoTalkRoomAnchorWidget) aLambdaS3S1200100_6.l2).getMRoom(), (List) ((Ref.ObjectRef) aLambdaS3S1200100_6.l1).element, aLambdaS3S1200100_6.s0, (MultiLinkVideoTalkRoomAnchorWidget) aLambdaS3S1200100_6.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS3S1200100_6 aLambdaS3S1200100_6, Object obj) throws JSONException {
        String strLJJLI;
        List<IAnchorLinkUserBridge> linkedUsers;
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        InterfaceC313470CAk viewInterface;
        Map<Long, IRoomLinkerContentBridge> linkerContentMap;
        List<IAnchorLinkUserBridge> linkedUsers2;
        C12M5 c12m5 = (C12M5) obj;
        ((AudioManagerPresenter) aLambdaS3S1200100_6.l2).h = false;
        InteractLinkFullLinkMonitor.LJJLIIIJLJLI(System.currentTimeMillis() - aLambdaS3S1200100_6.j3, aLambdaS3S1200100_6.s0, c12m5.logId);
        String str = aLambdaS3S1200100_6.s0;
        IUnSilenceResponseBridge iUnSilenceResponseBridge = (IUnSilenceResponseBridge) c12m5.LIZJ;
        String string = null;
        if (iUnSilenceResponseBridge != null && (linkedUsers2 = iUnSilenceResponseBridge.getLinkedUsers()) != null) {
            strLJJLI = C309430Bxq.LJJLI(linkedUsers2);
        } else {
            strLJJLI = null;
        }
        IUnSilenceResponseBridge iUnSilenceResponseBridge2 = (IUnSilenceResponseBridge) c12m5.LIZJ;
        if (iUnSilenceResponseBridge2 != null && (linkerContentMap = iUnSilenceResponseBridge2.getLinkerContentMap()) != null) {
            string = linkerContentMap.toString();
        }
        C0CB7.LJLLLLLL(str, "", strLJJLI, string);
        if (((AudioManagerPresenter) aLambdaS3S1200100_6.l2).getViewInterface() != null && (viewInterface = ((AudioManagerPresenter) aLambdaS3S1200100_6.l2).getViewInterface()) != null) {
            viewInterface.onUnSilenceSuccess(aLambdaS3S1200100_6.s0);
        }
        IUnSilenceResponseBridge iUnSilenceResponseBridge3 = (IUnSilenceResponseBridge) c12m5.LIZJ;
        if (iUnSilenceResponseBridge3 != null && (linkedUsers = iUnSilenceResponseBridge3.getLinkedUsers()) != null && (linkUserInfoCenterV2 = ((AudioManagerPresenter) aLambdaS3S1200100_6.l2).i) != null) {
            linkUserInfoCenterV2.A(linkedUsers, ((IUnSilenceResponseBridge) c12m5.LIZJ).getClientUiInfo(), ((IUnSilenceResponseBridge) c12m5.LIZJ).getVersion(), "unSilence");
        }
        C0CB2 c0cb2 = (C0CB2) aLambdaS3S1200100_6.l1;
        if (c0cb2 != null) {
            c0cb2.onSuccess();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S1200100_6 aLambdaS3S1200100_6, Object obj) throws JSONException {
        int iIntValue;
        int targetUiLayout;
        Integer numValueOf;
        int targetUiLayout2;
        String liveCoreExtInfo;
        String rtcExtInfo;
        C941030aUE c941030aUE = (C941030aUE) obj;
        String source = aLambdaS3S1200100_6.s0;
        int typeValue = ((LinkScreenCastType) aLambdaS3S1200100_6.l1).getTypeValue();
        String programName = ((LinkCastAnchorWidget) aLambdaS3S1200100_6.l2).f5887m;
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        InteractiveScreenCastCloseResponse interactiveScreenCastCloseResponse = (InteractiveScreenCastCloseResponse) c941030aUE.data;
        if (interactiveScreenCastCloseResponse != null) {
            targetUiLayout = (int) interactiveScreenCastCloseResponse.getTargetUiLayout();
        } else {
            targetUiLayout = 0;
        }
        long j = aLambdaS3S1200100_6.j3;
        String logId = c941030aUE.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(programName, "programName");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source", source);
        jSONObject.put("program_type", String.valueOf(typeValue));
        jSONObject.put("program_name", programName);
        jSONObject.put("current_ui_layout", String.valueOf(iIntValue));
        jSONObject.put("target_ui_layout", String.valueOf(targetUiLayout));
        long jCurrentTimeMillis = 0;
        if (j > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - j;
        }
        String rtcExtInfo2 = null;
        C0CKT.LJJIFFI(LinkMonitorData.StopLinkCastData, null, jCurrentTimeMillis, logId, jSONObject, 98);
        InteractiveScreenCastCloseResponse interactiveScreenCastCloseResponse2 = (InteractiveScreenCastCloseResponse) c941030aUE.data;
        String liveCoreExtInfo2 = null;
        if (interactiveScreenCastCloseResponse2 != null) {
            numValueOf = Integer.valueOf((int) interactiveScreenCastCloseResponse2.getTargetUiLayout());
        } else {
            numValueOf = null;
        }
        if (Intrinsics.areEqual(numValueOf, C309430Bxq.LJI())) {
            InteractiveScreenCastCloseResponse interactiveScreenCastCloseResponse3 = (InteractiveScreenCastCloseResponse) c941030aUE.data;
            if (interactiveScreenCastCloseResponse3 == null || ((int) interactiveScreenCastCloseResponse3.getTargetUiLayout()) != 2) {
                InteractiveScreenCastCloseResponse interactiveScreenCastCloseResponse4 = (InteractiveScreenCastCloseResponse) c941030aUE.data;
                if (interactiveScreenCastCloseResponse4 != null) {
                    targetUiLayout2 = (int) interactiveScreenCastCloseResponse4.getTargetUiLayout();
                } else {
                    targetUiLayout2 = 0;
                }
                if (!LinkMicUILayout.isNewDynamicEqualWindow(targetUiLayout2)) {
                    InteractiveScreenCastCloseResponse interactiveScreenCastCloseResponse5 = (InteractiveScreenCastCloseResponse) c941030aUE.data;
                    if (interactiveScreenCastCloseResponse5 != null && (rtcExtInfo = interactiveScreenCastCloseResponse5.getRtcExtInfo()) != null && rtcExtInfo.length() != 0) {
                        C0CBI c0cbi = ((LinkCastAnchorWidget) aLambdaS3S1200100_6.l2).a;
                        InteractiveScreenCastCloseResponse interactiveScreenCastCloseResponse6 = (InteractiveScreenCastCloseResponse) c941030aUE.data;
                        if (interactiveScreenCastCloseResponse6 != null) {
                            rtcExtInfo2 = interactiveScreenCastCloseResponse6.getRtcExtInfo();
                        }
                        c0cbi.LJIIIIZZ(rtcExtInfo2);
                    }
                    InteractiveScreenCastCloseResponse interactiveScreenCastCloseResponse7 = (InteractiveScreenCastCloseResponse) c941030aUE.data;
                    if (interactiveScreenCastCloseResponse7 != null && (liveCoreExtInfo = interactiveScreenCastCloseResponse7.getLiveCoreExtInfo()) != null && liveCoreExtInfo.length() != 0) {
                        C0CBI c0cbi2 = ((LinkCastAnchorWidget) aLambdaS3S1200100_6.l2).a;
                        InteractiveScreenCastCloseResponse interactiveScreenCastCloseResponse8 = (InteractiveScreenCastCloseResponse) c941030aUE.data;
                        if (interactiveScreenCastCloseResponse8 != null) {
                            liveCoreExtInfo2 = interactiveScreenCastCloseResponse8.getLiveCoreExtInfo();
                        }
                        c0cbi2.LJJLIIIIJ(liveCoreExtInfo2);
                    }
                }
            }
            ((LinkCastAnchorWidget) aLambdaS3S1200100_6.l2).Jg(aLambdaS3S1200100_6.s0, false);
        } else {
            ((LinkCastAnchorWidget) aLambdaS3S1200100_6.l2).j = true;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS3S1200100_6) (LINE:84017161) kotlin.jvm.internal.ALambdaS3S1200100_6.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS3S1200100_6(GuestLinkManager guestLinkManager, GuestLinkManager guestLinkManager2, String str, long j, C04YE<Boolean> c04ye) {
        Object obj;
        super(1);
        this.$t = c04ye;
        this.l2 = guestLinkManager;
        this.s0 = guestLinkManager2;
        this.j3 = str;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1200100_6(String str, C0CBJ c0cbj, long j, C0CB2 c0cb2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = c0cbj;
        this.j3 = j;
        this.l1 = c0cb2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1200100_6(String str, LinkScreenCastType linkScreenCastType, LinkCastAnchorWidget linkCastAnchorWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = linkScreenCastType;
        this.l2 = linkCastAnchorWidget;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1200100_6(TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji, long j, DataCenter dataCenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = talkRoomBaseDynamicEmoji;
        this.j3 = j;
        this.l1 = dataCenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1200100_6(AudioManagerPresenter audioManagerPresenter, String str, long j, C0CB2 c0cb2, int i) {
        super(1);
        this.$t = i;
        this.l2 = audioManagerPresenter;
        this.s0 = str;
        this.j3 = j;
        this.l1 = c0cb2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1200100_6(InterfaceC316000CKd interfaceC316000CKd, LinkmicSubtitleBusinessWidget linkmicSubtitleBusinessWidget, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC316000CKd;
        this.l2 = linkmicSubtitleBusinessWidget;
        this.s0 = str;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1200100_6(LinkCastAnchorWidget linkCastAnchorWidget, String str, LinkScreenCastType linkScreenCastType, long j, int i) {
        super(1);
        this.$t = i;
        this.l2 = linkCastAnchorWidget;
        this.s0 = str;
        this.l1 = linkScreenCastType;
        this.j3 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS3S1200100_6) (LINE:84475907) kotlin.jvm.internal.ALambdaS3S1200100_6.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS3S1200100_6) (LINE:84475909) kotlin.jvm.internal.ALambdaS3S1200100_6.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS3S1200100_6, kotlin.jvm.internal.Lambda] */
    public ALambdaS3S1200100_6(long j, long j2, Ref.ObjectRef<List<ILinkmicInteractItem>> objectRef, MultiLinkVideoTalkRoomAnchorWidget multiLinkVideoTalkRoomAnchorWidget, String str) {
        long j3;
        Object obj;
        lambda.$t = str;
        lambda.j3 = j3;
        lambda.l1 = obj;
        lambda.l2 = objectRef;
        lambda.s0 = multiLinkVideoTalkRoomAnchorWidget;
        ?? lambda = new Lambda(1);
    }
}
