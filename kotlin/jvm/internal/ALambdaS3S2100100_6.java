package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.C0C9I;
import X.C0CAA;
import X.C0CB7;
import X.C12M5;
import X.C309430Bxq;
import X.C316620CMn;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager;
import com.bytedance.android.live.livepkaudience.base.PkAdminLinkManager;
import com.bytedance.android.live.livepkaudience.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS3S2100100_6 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l2;
    public String s0;
    public String s1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS3S2100100_6 aLambdaS3S2100100_6, Object obj) throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String toUserId = aLambdaS3S2100100_6.s1;
        String str = aLambdaS3S2100100_6.s0;
        String fromSource = ((LinkSecurityManager.AckFromSource) aLambdaS3S2100100_6.l2).name();
        long j = aLambdaS3S2100100_6.j3;
        talkRoomBusinessFullLinkMonitor.getClass();
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        jSONObject.put("ack_message", str);
        jSONObject.put("from_source", fromSource);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.AckMsgApiMonitorData, jCurrentTimeMillis, (Throwable) obj, jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S2100100_6 aLambdaS3S2100100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        Iterator<C0C9I> it = ((AdminLinkManager) aLambdaS3S2100100_6.l2).f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0C9I next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.C5(aLambdaS3S2100100_6.s1);
        }
        InteractLinkFullLinkMonitor.LJIJI(System.currentTimeMillis() - aLambdaS3S2100100_6.j3, aLambdaS3S2100100_6.s1, c12m5.logId);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS3S2100100_6.s1;
        String str2 = aLambdaS3S2100100_6.s0;
        long j = aLambdaS3S2100100_6.j3;
        String str3 = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJJLI(j, str, str2, str3);
        String targetId = aLambdaS3S2100100_6.s1;
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("target_user_id", targetId);
        C0CB7.LJLJJL("kickout_audience_success", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S2100100_6 aLambdaS3S2100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        Iterator<C0C9I> it = ((AdminLinkManager) aLambdaS3S2100100_6.l2).f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0C9I next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LLLLIILL(aLambdaS3S2100100_6.s1, th);
        }
        InteractLinkFullLinkMonitor.LJIJ(System.currentTimeMillis() - aLambdaS3S2100100_6.j3, aLambdaS3S2100100_6.s1, th);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS3S2100100_6.s1;
        String str2 = aLambdaS3S2100100_6.s0;
        long j = aLambdaS3S2100100_6.j3;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJJL(str, j, str2, th);
        String targetId = aLambdaS3S2100100_6.s1;
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("target_user_id", targetId);
        C0CB7.LJJLI(th, linkedHashMap);
        C0CB7.LJLJJL("kickout_audience_failed", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS3S2100100_6 aLambdaS3S2100100_6, Object obj) throws JSONException {
        String toUserId = aLambdaS3S2100100_6.s1;
        String str = aLambdaS3S2100100_6.s0;
        String fromSource = ((LinkSecurityManager.AckFromSource) aLambdaS3S2100100_6.l2).name();
        long j = aLambdaS3S2100100_6.j3;
        String logId = ((AbstractC19783912Ly) obj).logId;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        jSONObject.put("ack_message", str);
        jSONObject.put("from_source", fromSource);
        jSONObject.put("log_id", logId);
        C316620CMn.LJJIIZI(System.currentTimeMillis() - j, "ack_message", "", jSONObject, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS3S2100100_6 aLambdaS3S2100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        String toUserId = aLambdaS3S2100100_6.s1;
        String str = aLambdaS3S2100100_6.s0;
        String fromSource = ((LinkSecurityManager.AckFromSource) aLambdaS3S2100100_6.l2).name();
        long j = aLambdaS3S2100100_6.j3;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        jSONObject.put("ack_message", str);
        jSONObject.put("from_source", fromSource);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (th != null) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                int errorCode = apiServerException.getErrorCode();
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg == null) {
                    errorMsg = "";
                }
                C316620CMn.LJJIIZI(jCurrentTimeMillis, "ack_message", errorMsg, jSONObject, errorCode);
            } else {
                C316620CMn.LJJIIZI(jCurrentTimeMillis, "ack_message", th.toString(), jSONObject, 1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S2100100_6 aLambdaS3S2100100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        ((AdminLinkManager) aLambdaS3S2100100_6.l2).g.remove(aLambdaS3S2100100_6.s1);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS3S2100100_6.s1;
        String str2 = aLambdaS3S2100100_6.s0;
        long j = aLambdaS3S2100100_6.j3;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJLIIIJLJLI(j, c12m5, str, str2);
        if (c12m5.LIZJ != 0) {
            AdminLinkManager adminLinkManager = (AdminLinkManager) aLambdaS3S2100100_6.l2;
            String str3 = aLambdaS3S2100100_6.s1;
            String str4 = aLambdaS3S2100100_6.s0;
            long j2 = aLambdaS3S2100100_6.j3;
            Iterator<C0C9I> it = adminLinkManager.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C0C9I next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.onPermitSuccess(str3);
            }
            InteractLinkFullLinkMonitor.LJJIJIIJI(str3, str4, System.currentTimeMillis() - j2, c12m5.logId, (PermitResponse) c12m5.LIZJ);
            C0CB7.LJJLIIIIJ(System.currentTimeMillis() - j2, str3);
        }
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            iKtvService.onPermitSuccess(aLambdaS3S2100100_6.s1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S2100100_6 aLambdaS3S2100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((AdminLinkManager) aLambdaS3S2100100_6.l2).g.remove(aLambdaS3S2100100_6.s1);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS3S2100100_6.s1;
        String str2 = aLambdaS3S2100100_6.s0;
        long j = aLambdaS3S2100100_6.j3;
        talkRoomBusinessFullLinkMonitor.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_user_id", str);
        jSONObject.put("target_sec_user_id", str2);
        TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.PermitApiMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), th, jSONObject);
        Iterator<C0C9I> it = ((AdminLinkManager) aLambdaS3S2100100_6.l2).f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0C9I next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJIILIIL(aLambdaS3S2100100_6.s1, th);
        }
        InteractLinkFullLinkMonitor.LJJIJ(aLambdaS3S2100100_6.s1, System.currentTimeMillis() - aLambdaS3S2100100_6.j3, aLambdaS3S2100100_6.s0, th);
        C0CB7.LJJLIIIJ(System.currentTimeMillis() - aLambdaS3S2100100_6.j3, aLambdaS3S2100100_6.s1, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS3S2100100_6 aLambdaS3S2100100_6, Object obj) throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String toUserId = aLambdaS3S2100100_6.s1;
        String str = aLambdaS3S2100100_6.s0;
        String fromSource = ((LinkSecurityManager.AckFromSource) aLambdaS3S2100100_6.l2).name();
        long j = aLambdaS3S2100100_6.j3;
        String logId = ((AbstractC19783912Ly) obj).logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        jSONObject.put("ack_message", str);
        jSONObject.put("from_source", fromSource);
        TalkRoomBusinessFullLinkMonitor.LJJLIIIIJ(LinkMonitorData.AckMsgApiMonitorData, System.currentTimeMillis() - j, logId, jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS3S2100100_6 aLambdaS3S2100100_6, Object obj) throws JSONException {
        String str;
        C12M5 c12m5 = (C12M5) obj;
        ((PkAdminLinkManager) aLambdaS3S2100100_6.l2).g.remove(aLambdaS3S2100100_6.s1);
        if (c12m5 != null && c12m5.LIZJ != 0) {
            PkAdminLinkManager pkAdminLinkManager = (PkAdminLinkManager) aLambdaS3S2100100_6.l2;
            String toUserId = aLambdaS3S2100100_6.s1;
            String str2 = aLambdaS3S2100100_6.s0;
            long j = aLambdaS3S2100100_6.j3;
            Iterator<C0CAA> it = pkAdminLinkManager.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C0CAA next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.onPermitSuccess(toUserId);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            if (pkAdminLinkManager.e) {
                str = "anchor";
            } else {
                str = "administrator";
            }
            Intrinsics.checkNotNullParameter(toUserId, "toUserId");
            JSONObject jSONObject = new JSONObject();
            toUserId.toString();
            BaseMonitor.LJIILJJIL(jSONObject, "to_user_id", toUserId);
            BaseMonitor.LJIILJJIL(jSONObject, "sec_to_user_id", String.valueOf(str2));
            BaseMonitor.LJIILJJIL(jSONObject, "permit_type", "");
            BaseMonitor.LJIILJJIL(jSONObject, "operate_role_type", str);
            C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_permit", "", jSONObject, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS3S2100100_6 aLambdaS3S2100100_6, Object obj) throws JSONException {
        String strLJJLI;
        List<IAnchorLinkUserBridge> linkedUsers;
        Map<Long, IRoomLinkerContentBridge> linkerContentMap;
        List<IAnchorLinkUserBridge> linkedUsers2;
        C12M5 c12m5 = (C12M5) obj;
        ((VoiceChatMuteManager) aLambdaS3S2100100_6.l2).g = false;
        com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager.LIZIZ(aLambdaS3S2100100_6.s1, ((ISilenceResponseBridge) c12m5.LIZJ).getAckMessage(), LinkSecurityManager.AckFromSource.VOICE_CHAT_SILENCE_API);
        InteractLinkFullLinkMonitor.LJJJJJL(System.currentTimeMillis() - aLambdaS3S2100100_6.j3, aLambdaS3S2100100_6.s1, c12m5.logId);
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        String str = aLambdaS3S2100100_6.s0;
        ISilenceResponseBridge iSilenceResponseBridge = (ISilenceResponseBridge) c12m5.LIZJ;
        String string = null;
        if (iSilenceResponseBridge != null && (linkedUsers2 = iSilenceResponseBridge.getLinkedUsers()) != null) {
            strLJJLI = C309430Bxq.LJJLI(linkedUsers2);
        } else {
            strLJJLI = null;
        }
        ISilenceResponseBridge iSilenceResponseBridge2 = (ISilenceResponseBridge) c12m5.LIZJ;
        if (iSilenceResponseBridge2 != null && (linkerContentMap = iSilenceResponseBridge2.getLinkerContentMap()) != null) {
            string = linkerContentMap.toString();
        }
        C0CB7.LJLJLLL(strLJJJJZI, str, strLJJLI, string);
        DataCenter dataCenter = ((VoiceChatMuteManager) aLambdaS3S2100100_6.l2).d;
        Boolean bool = Boolean.TRUE;
        dataCenter.lambda$put$1("data_self_is_silenced", bool);
        ISilenceResponseBridge iSilenceResponseBridge3 = (ISilenceResponseBridge) c12m5.LIZJ;
        if (iSilenceResponseBridge3 != null && (linkedUsers = iSilenceResponseBridge3.getLinkedUsers()) != null) {
            VoiceChatMuteManager voiceChatMuteManager = (VoiceChatMuteManager) aLambdaS3S2100100_6.l2;
            String str2 = aLambdaS3S2100100_6.s0;
            LinkUserInfoCenterV2 linkUserInfoCenterV2 = voiceChatMuteManager.c;
            ClientUIInfo clientUiInfo = ((ISilenceResponseBridge) c12m5.LIZJ).getClientUiInfo();
            long version = ((ISilenceResponseBridge) c12m5.LIZJ).getVersion();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("silence [");
            sb.append(str2);
            sb.append(']');
            linkUserInfoCenterV2.A(linkedUsers, clientUiInfo, version, StringBuilderCache.release(sb));
        }
        ((VoiceChatMuteManager) aLambdaS3S2100100_6.l2).e.qe(true, aLambdaS3S2100100_6.s0);
        ((VoiceChatMuteManager) aLambdaS3S2100100_6.l2).l.postValue(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS3S2100100_6 aLambdaS3S2100100_6, Object obj) throws JSONException {
        String str;
        Throwable th = (Throwable) obj;
        ((PkAdminLinkManager) aLambdaS3S2100100_6.l2).h.remove(aLambdaS3S2100100_6.s1);
        Iterator<C0CAA> it = ((PkAdminLinkManager) aLambdaS3S2100100_6.l2).f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CAA next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LLJJLIIIJLLLLLLLZ(aLambdaS3S2100100_6.s1, th);
        }
        String toUserId = aLambdaS3S2100100_6.s1;
        String str2 = aLambdaS3S2100100_6.s0;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS3S2100100_6.j3;
        if (((PkAdminLinkManager) aLambdaS3S2100100_6.l2).e) {
            str = "anchor";
        } else {
            str = "administrator";
        }
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        toUserId.toString();
        BaseMonitor.LJIILJJIL(jSONObject, "to_user_id", toUserId);
        BaseMonitor.LJIILJJIL(jSONObject, "sec_to_user_id", String.valueOf(str2));
        BaseMonitor.LJIILJJIL(jSONObject, "operate_role_type", str);
        if (th != null) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                int errorCode = apiServerException.getErrorCode();
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg == null) {
                    errorMsg = "";
                }
                C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_invite", errorMsg, jSONObject, errorCode);
            } else {
                C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_invite", th.toString(), jSONObject, 1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS3S2100100_6 aLambdaS3S2100100_6, Object obj) throws JSONException {
        String str;
        Throwable th = (Throwable) obj;
        ((PkAdminLinkManager) aLambdaS3S2100100_6.l2).g.remove(aLambdaS3S2100100_6.s1);
        Iterator<C0CAA> it = ((PkAdminLinkManager) aLambdaS3S2100100_6.l2).f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CAA next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJIILIIL(aLambdaS3S2100100_6.s1, th);
        }
        String toUserId = aLambdaS3S2100100_6.s1;
        String str2 = aLambdaS3S2100100_6.s0;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS3S2100100_6.j3;
        if (((PkAdminLinkManager) aLambdaS3S2100100_6.l2).e) {
            str = "anchor";
        } else {
            str = "administrator";
        }
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        String str3 = "";
        JSONObject jSONObject = new JSONObject();
        toUserId.toString();
        BaseMonitor.LJIILJJIL(jSONObject, "to_user_id", toUserId);
        BaseMonitor.LJIILJJIL(jSONObject, "sec_to_user_id", String.valueOf(str2));
        BaseMonitor.LJIILJJIL(jSONObject, "permit_type", "");
        BaseMonitor.LJIILJJIL(jSONObject, "operate_role_type", str);
        if (th != null) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                int errorCode = apiServerException.getErrorCode();
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg != null) {
                    str3 = errorMsg;
                }
                C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_permit", str3, jSONObject, errorCode);
            } else {
                C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_permit", th.toString(), jSONObject, 1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2100100_6(VoiceChatMuteManager voiceChatMuteManager, String str, long j, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = voiceChatMuteManager;
        this.s1 = str;
        this.j3 = j;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2100100_6(AdminLinkManager adminLinkManager, String str, String str2, long j, int i) {
        super(1);
        this.$t = i;
        this.l2 = adminLinkManager;
        this.s1 = str;
        this.s0 = str2;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2100100_6(String str, String str2, LinkSecurityManager.AckFromSource ackFromSource, long j, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = ackFromSource;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2100100_6(PkAdminLinkManager pkAdminLinkManager, String str, String str2, long j, int i) {
        super(1);
        this.$t = i;
        this.l2 = pkAdminLinkManager;
        this.s1 = str;
        this.s0 = str2;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2100100_6(String str, String str2, LinkSecurityManager.AckFromSource ackFromSource, long j, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = ackFromSource;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2100100_6(AdminLinkManager adminLinkManager, String str, long j, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = adminLinkManager;
        this.s1 = str;
        this.j3 = j;
        this.s0 = str2;
    }
}
