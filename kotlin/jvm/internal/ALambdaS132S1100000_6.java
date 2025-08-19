package kotlin.jvm.internal;

import X.C0AQ0;
import X.C0BZS;
import X.C0CB7;
import X.C0CMZ;
import X.C0CNF;
import X.C0CNL;
import X.C12M5;
import X.C1430760nE7;
import X.C1621630sBy;
import X.C309430Bxq;
import X.C311330C2e;
import X.InterfaceC1162204Zt;
import X.InterfaceC316810CNg;
import Y.AOSubscribeS12S2000000_12;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.widget.LiveMultiCameraServiceWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.ui.SelfDisciplineTimerView;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager;
import com.bytedance.android.live.livepkaudience.emoji.LinkPKGameInteractPanel;
import com.bytedance.android.live.livepkaudience.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.livepkaudience.presenter.LinkPkAudioManagerPresenter;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.service.prerequest.PreRequestManager;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UnSilenceResponse;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUnSilenceResponseBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.padutils.PadOrientationHelperKt;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.player.preload.model.PlayerPreloadRequest;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS132S1100000_6 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1100000_6(SelfDisciplineTimerView selfDisciplineTimerView, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = selfDisciplineTimerView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1100000_6(String str, C0CNF c0cnf, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c0cnf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1100000_6(String str, VoiceChatMuteManager voiceChatMuteManager, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = voiceChatMuteManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1100000_6(String str, LinkPKGameInteractPanel linkPKGameInteractPanel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = linkPKGameInteractPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1100000_6(String str, PreRequestManager preRequestManager, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = preRequestManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1100000_6(String str, Message message, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S1100000_6(String str, String str2, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S1100000_6(String str, String str2, Set<String> set) {
        super(1);
        this.$t = set;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        SharedPreferences.Editor edit = (SharedPreferences.Editor) obj;
        Intrinsics.checkNotNullParameter(edit, "$this$edit");
        edit.putString(aLambdaS132S1100000_6.s0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject((Map) aLambdaS132S1100000_6.l1)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        SharedPreferences.Editor edit = (SharedPreferences.Editor) obj;
        Intrinsics.checkNotNullParameter(edit, "$this$edit");
        edit.putStringSet(aLambdaS132S1100000_6.s0, (Set) aLambdaS132S1100000_6.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((C0CNF) aLambdaS132S1100000_6.l1).d = false;
        String str = aLambdaS132S1100000_6.s0;
        str.toString();
        C0CB7.LJLZ(str, "self_panel", th);
        C0CNL viewInterface = ((C0CNF) aLambdaS132S1100000_6.l1).getViewInterface();
        if (viewInterface != null) {
            String str2 = aLambdaS132S1100000_6.s0;
            Intrinsics.checkNotNull(th);
            viewInterface.onUnSilenceFailed(str2, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((LinkPKGameInteractPanel) aLambdaS132S1100000_6.l1).mIsSilencing = false;
        String str = aLambdaS132S1100000_6.s0;
        str.toString();
        C0CB7.LJLL(str, "self_panel", th);
        LinkPKGameInteractPanel linkPKGameInteractPanel = (LinkPKGameInteractPanel) aLambdaS132S1100000_6.l1;
        Intrinsics.checkNotNull(th);
        linkPKGameInteractPanel.tryShowServerToast(th);
        ((LinkPKGameInteractPanel) aLambdaS132S1100000_6.l1).dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        String strLIZ;
        List<IAnchorLinkUserBridge> linkedUsers;
        C12M5 c12m5 = (C12M5) obj;
        ((LinkPKGameInteractPanel) aLambdaS132S1100000_6.l1).mIsUnSilencing = false;
        String str = aLambdaS132S1100000_6.s0;
        str.toString();
        IUnSilenceResponseBridge iUnSilenceResponseBridge = (IUnSilenceResponseBridge) c12m5.LIZJ;
        if (iUnSilenceResponseBridge != null && (linkedUsers = iUnSilenceResponseBridge.getLinkedUsers()) != null) {
            strLIZ = C0AQ0.LIZ(linkedUsers);
        } else {
            strLIZ = null;
        }
        C0CB7.LJLLLLLL(str, "self_panel", strLIZ, null);
        LinkPKGameInteractPanel linkPKGameInteractPanel = (LinkPKGameInteractPanel) aLambdaS132S1100000_6.l1;
        DATA data = c12m5.LIZJ;
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.interact.UnSilenceResponse");
        linkPKGameInteractPanel.realUnSilence((UnSilenceResponse) data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((LinkPKGameInteractPanel) aLambdaS132S1100000_6.l1).mIsUnSilencing = false;
        String str = aLambdaS132S1100000_6.s0;
        str.toString();
        C0CB7.LJLZ(str, "self_panel", th);
        LinkPKGameInteractPanel linkPKGameInteractPanel = (LinkPKGameInteractPanel) aLambdaS132S1100000_6.l1;
        Intrinsics.checkNotNull(th);
        linkPKGameInteractPanel.tryShowServerToast(th);
        ((LinkPKGameInteractPanel) aLambdaS132S1100000_6.l1).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        PlayerPreloadRequest.Builder builder = new PlayerPreloadRequest.Builder();
        builder.LIZIZ = 0;
        String streamData = aLambdaS132S1100000_6.s0;
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        builder.LIZJ = streamData;
        builder.resolution((String) obj);
        LivePlayer.playerService().getPreloadService().LIZ(builder.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        LiveMultiCameraServiceWidget liveMultiCameraServiceWidget = (LiveMultiCameraServiceWidget) aLambdaS132S1100000_6.l1;
        String str = aLambdaS132S1100000_6.s0;
        String str2 = liveMultiCameraServiceWidget.e;
        DataCenter dataCenter = liveMultiCameraServiceWidget.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_switch_camera_view", new String[]{str, str2});
        }
        liveMultiCameraServiceWidget.b.LJFF = str;
        PadOrientationHelperKt.centerToast("切换成功");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        String url = (String) obj;
        Intrinsics.checkNotNullParameter(url, "url");
        String uri = aLambdaS132S1100000_6.s0;
        Message message = (Message) aLambdaS132S1100000_6.l1;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(message, "message");
        Observable observableCreate = Observable.create(new AOSubscribeS12S2000000_12(uri, url, 2));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("event_name", aLambdaS132S1100000_6.s0);
        creativeMobEvent.appendParam("shoot_way", (String) ((Map) aLambdaS132S1100000_6.l1).get("shoot_way"));
        creativeMobEvent.appendParam("scene_name", "id or page null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        int size = ((List) aLambdaS132S1100000_6.l1).size();
        Iterator it = ((List) aLambdaS132S1100000_6.l1).iterator();
        long jLIZJ = 0;
        while (it.hasNext()) {
            jLIZJ += ((BriefAwemeDraft) it.next()).LIZJ();
        }
        creativeMobEvent.appendParam("draft_count", size);
        creativeMobEvent.appendParam("draft_size", jLIZJ);
        creativeMobEvent.appendParam("enter_from", aLambdaS132S1100000_6.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C309430Bxq.LJJIZ(((VoiceChatMuteManager) aLambdaS132S1100000_6.l1).i, th);
        InteractLinkFullLinkMonitor.LJJLIIIJL(System.currentTimeMillis() - ((VoiceChatMuteManager) aLambdaS132S1100000_6.l1).n, aLambdaS132S1100000_6.s0, th);
        ALogger.i("voice_chat", "forceUnSilence failed");
        C0CB7.LJLZ(aLambdaS132S1100000_6.s0, "ktv forceUnSilence", th);
        ((VoiceChatMuteManager) aLambdaS132S1100000_6.l1).h = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C309430Bxq.LJJIZ(((VoiceChatMuteManager) aLambdaS132S1100000_6.l1).i, th);
        InteractLinkFullLinkMonitor.LJJJJJ(System.currentTimeMillis() - ((VoiceChatMuteManager) aLambdaS132S1100000_6.l1).n, aLambdaS132S1100000_6.s0, th);
        ALogger.i("voice_chat", "resetSilenceStatus failed");
        String targetId = aLambdaS132S1100000_6.s0;
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("target_user_id", targetId);
        C0CB7.LJJLI(th, linkedHashMap);
        C0CB7.LJLJJL("resume_last_silence_failed", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((C0CNF) aLambdaS132S1100000_6.l1).c = false;
        String str = aLambdaS132S1100000_6.s0;
        str.toString();
        C0CB7.LJLL(str, "self_panel", th);
        C0CNL viewInterface = ((C0CNF) aLambdaS132S1100000_6.l1).getViewInterface();
        if (viewInterface != null) {
            String str2 = aLambdaS132S1100000_6.s0;
            Intrinsics.checkNotNull(th);
            viewInterface.onSilenceFailed(str2, th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        String strLIZ;
        List<IAnchorLinkUserBridge> linkedUsers;
        C12M5 c12m5 = (C12M5) obj;
        LinkSecurityManager.LIZIZ(aLambdaS132S1100000_6.s0, ((ISilenceResponseBridge) c12m5.LIZJ).getAckMessage(), LinkSecurityManager.AckFromSource.PK_WITH_AUDIENCE_SILENCE_API);
        ((LinkPKGameInteractPanel) aLambdaS132S1100000_6.l1).mIsSilencing = false;
        C0CMZ.LJI(C0CMZ.LIZJ);
        String str = aLambdaS132S1100000_6.s0;
        str.toString();
        ISilenceResponseBridge iSilenceResponseBridge = (ISilenceResponseBridge) c12m5.LIZJ;
        if (iSilenceResponseBridge != null && (linkedUsers = iSilenceResponseBridge.getLinkedUsers()) != null) {
            strLIZ = C0AQ0.LIZ(linkedUsers);
        } else {
            strLIZ = null;
        }
        C0CB7.LJLJLLL(str, "self_panel", strLIZ, null);
        LinkPKGameInteractPanel linkPKGameInteractPanel = (LinkPKGameInteractPanel) aLambdaS132S1100000_6.l1;
        DATA data = c12m5.LIZJ;
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse");
        linkPKGameInteractPanel.realSilence((SilenceResponse) data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        InterfaceC316810CNg viewInterface;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ALogger.stacktrace(6, ((LinkPkAudioManagerPresenter) aLambdaS132S1100000_6.l1).g, throwable.getStackTrace());
        ((LinkPkAudioManagerPresenter) aLambdaS132S1100000_6.l1).e = false;
        String str = aLambdaS132S1100000_6.s0;
        str.toString();
        C0CB7.LJLL(str, "", throwable);
        if (((LinkPkAudioManagerPresenter) aLambdaS132S1100000_6.l1).getViewInterface() != null && (viewInterface = ((LinkPkAudioManagerPresenter) aLambdaS132S1100000_6.l1).getViewInterface()) != null) {
            viewInterface.onSilenceFailed(aLambdaS132S1100000_6.s0, throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        String strLIZ;
        InterfaceC316810CNg viewInterface;
        ((LinkPkAudioManagerPresenter) aLambdaS132S1100000_6.l1).f = false;
        String str = aLambdaS132S1100000_6.s0;
        str.toString();
        List<IAnchorLinkUserBridge> linkedUsers = ((IUnSilenceResponseBridge) ((C12M5) obj).LIZJ).getLinkedUsers();
        if (linkedUsers != null) {
            strLIZ = C0AQ0.LIZ(linkedUsers);
        } else {
            strLIZ = null;
        }
        C0CB7.LJLLLLLL(str, "", strLIZ, null);
        if (((LinkPkAudioManagerPresenter) aLambdaS132S1100000_6.l1).getViewInterface() != null && (viewInterface = ((LinkPkAudioManagerPresenter) aLambdaS132S1100000_6.l1).getViewInterface()) != null) {
            viewInterface.onUnSilenceSuccess(aLambdaS132S1100000_6.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        InterfaceC316810CNg viewInterface;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ALogger.stacktrace(6, ((LinkPkAudioManagerPresenter) aLambdaS132S1100000_6.l1).g, throwable.getStackTrace());
        ((LinkPkAudioManagerPresenter) aLambdaS132S1100000_6.l1).f = false;
        String str = aLambdaS132S1100000_6.s0;
        str.toString();
        C0CB7.LJLZ(str, "", throwable);
        if (((LinkPkAudioManagerPresenter) aLambdaS132S1100000_6.l1).getViewInterface() != null && (viewInterface = ((LinkPkAudioManagerPresenter) aLambdaS132S1100000_6.l1).getViewInterface()) != null) {
            viewInterface.onUnSilenceFailed(aLambdaS132S1100000_6.s0, throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) throws Exception {
        SharedPreferences.Editor edit = (SharedPreferences.Editor) obj;
        Intrinsics.checkNotNullParameter(edit, "$this$edit");
        Object obj2 = aLambdaS132S1100000_6.l1;
        if (obj2 instanceof Integer) {
            edit.putInt(aLambdaS132S1100000_6.s0, ((Number) obj2).intValue());
        } else if (obj2 instanceof String) {
            edit.putString(aLambdaS132S1100000_6.s0, (String) obj2);
        } else if (obj2 instanceof Float) {
            edit.putFloat(aLambdaS132S1100000_6.s0, ((Number) obj2).floatValue());
        } else if (obj2 instanceof Long) {
            edit.putLong(aLambdaS132S1100000_6.s0, ((Number) obj2).longValue());
        } else if (obj2 instanceof Boolean) {
            edit.putBoolean(aLambdaS132S1100000_6.s0, ((Boolean) obj2).booleanValue());
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("this key: ");
            sb.append(aLambdaS132S1100000_6.s0);
            sb.append(" value: ");
            sb.append(aLambdaS132S1100000_6.l1);
            sb.append(" not save succeed!!");
            throw new Exception(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        String strLIZ;
        List<IAnchorLinkUserBridge> linkedUsers;
        C12M5 c12m5 = (C12M5) obj;
        LinkSecurityManager.LIZIZ(aLambdaS132S1100000_6.s0, ((ISilenceResponseBridge) c12m5.LIZJ).getAckMessage(), LinkSecurityManager.AckFromSource.PK_WITH_AUDIENCE_SILENCE_API);
        ((C0CNF) aLambdaS132S1100000_6.l1).c = false;
        C0CMZ.LJI(C0CMZ.LIZJ);
        String str = aLambdaS132S1100000_6.s0;
        str.toString();
        ISilenceResponseBridge iSilenceResponseBridge = (ISilenceResponseBridge) c12m5.LIZJ;
        if (iSilenceResponseBridge != null && (linkedUsers = iSilenceResponseBridge.getLinkedUsers()) != null) {
            strLIZ = C0AQ0.LIZ(linkedUsers);
        } else {
            strLIZ = null;
        }
        C0CB7.LJLJLLL(str, "self_panel", strLIZ, null);
        C0CNF c0cnf = (C0CNF) aLambdaS132S1100000_6.l1;
        DATA data = c12m5.LIZJ;
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse");
        c0cnf.LJJJJL((SilenceResponse) data);
        C0CNL viewInterface = ((C0CNF) aLambdaS132S1100000_6.l1).getViewInterface();
        if (viewInterface != null) {
            viewInterface.onSilenceSuccess(aLambdaS132S1100000_6.s0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        String strLIZ;
        List<IAnchorLinkUserBridge> linkedUsers;
        C12M5 c12m5 = (C12M5) obj;
        ((C0CNF) aLambdaS132S1100000_6.l1).d = false;
        String str = aLambdaS132S1100000_6.s0;
        str.toString();
        IUnSilenceResponseBridge iUnSilenceResponseBridge = (IUnSilenceResponseBridge) c12m5.LIZJ;
        if (iUnSilenceResponseBridge != null && (linkedUsers = iUnSilenceResponseBridge.getLinkedUsers()) != null) {
            strLIZ = C0AQ0.LIZ(linkedUsers);
        } else {
            strLIZ = null;
        }
        C0CB7.LJLLLLLL(str, "self_panel", strLIZ, null);
        C0CNF c0cnf = (C0CNF) aLambdaS132S1100000_6.l1;
        DATA data = c12m5.LIZJ;
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.interact.UnSilenceResponse");
        c0cnf.LJJJJLI((UnSilenceResponse) data);
        C0CNL viewInterface = ((C0CNF) aLambdaS132S1100000_6.l1).getViewInterface();
        if (viewInterface != null) {
            viewInterface.onUnSilenceSuccess(aLambdaS132S1100000_6.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        String currentUserIdStr;
        long roomId;
        String str;
        IRoom value;
        IRoom value2;
        IBaseUser owner;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("进房预请求成功: 预请求uid   ");
        sb.append(aLambdaS132S1100000_6.s0);
        ALogger.i("NewUserProfile_ProfilePre", StringBuilderCache.release(sb));
        ((HashMap) ((PreRequestManager) aLambdaS132S1100000_6.l1).LIZJ).put(aLambdaS132S1100000_6.s0, c1430760nE7);
        String str2 = aLambdaS132S1100000_6.s0;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        String idString = null;
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        String strValueOf = String.valueOf(currentUserIdStr);
        InterfaceC1162204Zt<IRoom> room = ((PreRequestManager) aLambdaS132S1100000_6.l1).LIZ.getRoom();
        if (room != null && (value2 = room.getValue()) != null && (owner = value2.getOwner()) != null) {
            idString = owner.getIdString();
        }
        String strValueOf2 = String.valueOf(idString);
        InterfaceC1162204Zt<IRoom> room2 = ((PreRequestManager) aLambdaS132S1100000_6.l1).LIZ.getRoom();
        if (room2 != null && (value = room2.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        if (c1430760nE7 == null || (str = c1430760nE7.logId) == null) {
            str = "";
        }
        C0BZS.LIZIZ(roomId, str2, strValueOf, strValueOf2, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        String message;
        String currentUserIdStr;
        long roomId;
        String xTtLogId;
        CustomApiServerException customApiServerException;
        IRoom value;
        IRoom value2;
        IBaseUser owner;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreRequestManager request error: ");
        String idString = null;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        sb.append(' ');
        ALogger.e("NewUserProfile_ProfilePre", StringBuilderCache.release(sb));
        String preRequestUid = aLambdaS132S1100000_6.s0;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        String currentId = String.valueOf(currentUserIdStr);
        InterfaceC1162204Zt<IRoom> room = ((PreRequestManager) aLambdaS132S1100000_6.l1).LIZ.getRoom();
        if (room != null && (value2 = room.getValue()) != null && (owner = value2.getOwner()) != null) {
            idString = owner.getIdString();
        }
        String anchorId = String.valueOf(idString);
        InterfaceC1162204Zt<IRoom> room2 = ((PreRequestManager) aLambdaS132S1100000_6.l1).LIZ.getRoom();
        if (room2 != null && (value = room2.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        if (!(th instanceof CustomApiServerException) || (customApiServerException = (CustomApiServerException) th) == null || (xTtLogId = customApiServerException.getXTtLogId()) == null) {
            xTtLogId = "";
        }
        Intrinsics.checkNotNullParameter(preRequestUid, "preRequestUid");
        Intrinsics.checkNotNullParameter(currentId, "currentId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("pre_uid", String.valueOf(preRequestUid)), TuplesKt.to("current_id", currentId), TuplesKt.to("anchor_id", anchorId), TuplesKt.to("room_id", String.valueOf(roomId)), TuplesKt.to("log_id", xTtLogId));
        C0BZS.LIZ(mapMutableMapOf);
        MiddlewareLiveLogger.inst().sendLog("livesdk_profile_pre_request_fail", mapMutableMapOf, new Object[0]);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS132S1100000_6 r10, java.lang.Object r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS132S1100000_6.invoke$5(kotlin.jvm.internal.ALambdaS132S1100000_6, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS132S1100000_6 aLambdaS132S1100000_6, Object obj) {
        long selfDisciplineDuration;
        long selfDisciplineTargetDuration;
        Long l = ((SelfDisciplineTimerView) aLambdaS132S1100000_6.l1).getMDurationHolder().get(aLambdaS132S1100000_6.s0);
        if (l != null) {
            selfDisciplineDuration = l.longValue();
        } else {
            ILinkPlayerInfoBridge mPlayerInfo = ((SelfDisciplineTimerView) aLambdaS132S1100000_6.l1).getMPlayerInfo();
            if (mPlayerInfo != null) {
                selfDisciplineDuration = mPlayerInfo.getSelfDisciplineDuration();
            } else {
                selfDisciplineDuration = 0;
            }
        }
        TextView textView = (TextView) ((SelfDisciplineTimerView) aLambdaS132S1100000_6.l1).LIZ(R.id._3e3_res_0x7f0abf23);
        if (textView != null) {
            ((SelfDisciplineTimerView) aLambdaS132S1100000_6.l1).getClass();
            textView.setText(SelfDisciplineTimerView.LJ(selfDisciplineDuration));
        }
        SelfDisciplineContext.i.getClass();
        int iLIZIZ = C311330C2e.LIZIZ();
        ILinkPlayerInfoBridge mPlayerInfo2 = ((SelfDisciplineTimerView) aLambdaS132S1100000_6.l1).getMPlayerInfo();
        if (mPlayerInfo2 != null) {
            selfDisciplineTargetDuration = mPlayerInfo2.getSelfDisciplineTargetDuration();
        } else {
            selfDisciplineTargetDuration = 0;
        }
        if (iLIZIZ == 1) {
            if (selfDisciplineTargetDuration == 0) {
                ImageView imageView = (ImageView) ((SelfDisciplineTimerView) aLambdaS132S1100000_6.l1).LIZ(R.id.npt);
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                View viewLIZ = ((SelfDisciplineTimerView) aLambdaS132S1100000_6.l1).LIZ(R.id._0j3_res_0x7f0aacfb);
                if (viewLIZ != null) {
                    viewLIZ.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08719f));
                }
            } else {
                long j = selfDisciplineDuration - selfDisciplineTargetDuration;
                if (0 <= j && j < 4) {
                    ImageView imageView2 = (ImageView) ((SelfDisciplineTimerView) aLambdaS132S1100000_6.l1).LIZ(R.id.npt);
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    View viewLIZ2 = ((SelfDisciplineTimerView) aLambdaS132S1100000_6.l1).LIZ(R.id._0j3_res_0x7f0aacfb);
                    if (viewLIZ2 != null) {
                        viewLIZ2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0871a0));
                    }
                } else if (selfDisciplineDuration > selfDisciplineTargetDuration) {
                    ImageView imageView3 = (ImageView) ((SelfDisciplineTimerView) aLambdaS132S1100000_6.l1).LIZ(R.id.npt);
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    View viewLIZ3 = ((SelfDisciplineTimerView) aLambdaS132S1100000_6.l1).LIZ(R.id._0j3_res_0x7f0aacfb);
                    if (viewLIZ3 != null) {
                        viewLIZ3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08719f));
                    }
                } else {
                    ImageView imageView4 = (ImageView) ((SelfDisciplineTimerView) aLambdaS132S1100000_6.l1).LIZ(R.id.npt);
                    if (imageView4 != null) {
                        imageView4.setVisibility(8);
                    }
                    View viewLIZ4 = ((SelfDisciplineTimerView) aLambdaS132S1100000_6.l1).LIZ(R.id._0j3_res_0x7f0aacfb);
                    if (viewLIZ4 != null) {
                        viewLIZ4.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08719f));
                    }
                }
            }
        }
        ((SelfDisciplineTimerView) aLambdaS132S1100000_6.l1).getMDurationHolder().put(aLambdaS132S1100000_6.s0, Long.valueOf(selfDisciplineDuration + 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1100000_6(Room room, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = room;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1100000_6(LinkPKGameInteractPanel linkPKGameInteractPanel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = linkPKGameInteractPanel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1100000_6(VoiceChatMuteManager voiceChatMuteManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = voiceChatMuteManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S1100000_6(List list, List<? extends BriefAwemeDraft> list2, String str) {
        super(1);
        this.$t = str;
        this.l1 = list;
        this.s0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S1100000_6(Object obj, T t2, String str) {
        super(1);
        this.$t = str;
        this.l1 = obj;
        this.s0 = t2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1100000_6(C0CNF c0cnf, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0cnf;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1100000_6(LiveMultiCameraServiceWidget liveMultiCameraServiceWidget, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveMultiCameraServiceWidget;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1100000_6(LinkPkAudioManagerPresenter linkPkAudioManagerPresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = linkPkAudioManagerPresenter;
        this.s0 = str;
    }
}
