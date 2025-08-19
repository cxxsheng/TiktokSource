package kotlin.jvm.internal;

import X.C0C3E;
import X.C0CB7;
import X.C0CKL;
import X.C0CKM;
import X.C12M5;
import X.C1621630sBy;
import X.C292570BSa;
import X.C309430Bxq;
import X.C312800C7v;
import X.C313420CAf;
import X.C313820CBt;
import X.C313830CBu;
import X.C316620CMn;
import X.InterfaceC304590Bq2;
import X.InterfaceC309820ByT;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.videotalk.utils.panel.MultiLinkLynxEmojiPanelActionHandler;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUnSilenceResponseBridge;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS4S1000100_6 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1000100_6 aLambdaS4S1000100_6, Object obj) throws JSONException {
        InteractLinkFullLinkMonitor.LJIL(System.currentTimeMillis() - aLambdaS4S1000100_6.j1, aLambdaS4S1000100_6.s0, ((C12M5) obj).logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1000100_6 aLambdaS4S1000100_6, Object obj) throws JSONException {
        String str = aLambdaS4S1000100_6.s0;
        InteractLinkFullLinkMonitor.LJIJJLI(System.currentTimeMillis() - aLambdaS4S1000100_6.j1, str, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S1000100_6 aLambdaS4S1000100_6, Object obj) throws JSONException {
        String str = aLambdaS4S1000100_6.s0;
        InteractLinkFullLinkMonitor.LJIJJLI(System.currentTimeMillis() - aLambdaS4S1000100_6.j1, str, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS4S1000100_6 aLambdaS4S1000100_6, Object obj) throws JSONException {
        String token = aLambdaS4S1000100_6.s0;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS4S1000100_6.j1;
        Intrinsics.checkNotNullParameter(token, "token");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "token", token);
        C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_notify_join_rtc", "", jSONObject, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS4S1000100_6 aLambdaS4S1000100_6, Object obj) throws JSONException {
        VoiceChatMuteManager voiceChatMuteManager;
        Throwable th = (Throwable) obj;
        MultiLinkLynxEmojiPanelActionHandler.i = false;
        MultiLinkLynxEmojiPanelActionHandler multiLinkLynxEmojiPanelActionHandler = MultiLinkLynxEmojiPanelActionHandler.a;
        Intrinsics.checkNotNull(th);
        multiLinkLynxEmojiPanelActionHandler.getClass();
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
            }
        }
        String str = aLambdaS4S1000100_6.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        InteractLinkFullLinkMonitor.LJJJJJ(System.currentTimeMillis() - aLambdaS4S1000100_6.j1, str, th);
        String str3 = aLambdaS4S1000100_6.s0;
        if (str3 != null) {
            str2 = str3;
        }
        C0CB7.LJLL(str2, "self_panel", th);
        InterfaceC304590Bq2 interfaceC304590Bq2LIZJ = MultiLinkLynxEmojiPanelActionHandler.LIZJ();
        if ((interfaceC304590Bq2LIZJ instanceof VoiceChatMuteManager) && (voiceChatMuteManager = (VoiceChatMuteManager) interfaceC304590Bq2LIZJ) != null) {
            voiceChatMuteManager.LJIIL(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS4S1000100_6 aLambdaS4S1000100_6, Object obj) throws JSONException {
        VoiceChatMuteManager voiceChatMuteManager;
        Throwable th = (Throwable) obj;
        MultiLinkLynxEmojiPanelActionHandler.j = false;
        MultiLinkLynxEmojiPanelActionHandler multiLinkLynxEmojiPanelActionHandler = MultiLinkLynxEmojiPanelActionHandler.a;
        Intrinsics.checkNotNull(th);
        multiLinkLynxEmojiPanelActionHandler.getClass();
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
            }
        }
        String str = aLambdaS4S1000100_6.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        InteractLinkFullLinkMonitor.LJJLIIIJL(System.currentTimeMillis() - aLambdaS4S1000100_6.j1, str, th);
        String str3 = aLambdaS4S1000100_6.s0;
        if (str3 != null) {
            str2 = str3;
        }
        C0CB7.LJLZ(str2, "self_panel", th);
        InterfaceC304590Bq2 interfaceC304590Bq2LIZJ = MultiLinkLynxEmojiPanelActionHandler.LIZJ();
        if ((interfaceC304590Bq2LIZJ instanceof VoiceChatMuteManager) && (voiceChatMuteManager = (VoiceChatMuteManager) interfaceC304590Bq2LIZJ) != null) {
            voiceChatMuteManager.LJIIL(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS4S1000100_6 aLambdaS4S1000100_6, Object obj) throws JSONException {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS4S1000100_6.j1;
        String token = aLambdaS4S1000100_6.s0;
        Intrinsics.checkNotNullParameter(token, "token");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "token", token);
        if (throwable instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) throwable;
            int errorCode = apiServerException.getErrorCode();
            String errorMsg = apiServerException.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = "";
            }
            C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_notify_join_rtc", errorMsg, jSONObject, errorCode);
        } else {
            C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_notify_join_rtc", throwable.toString(), jSONObject, 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS4S1000100_6 aLambdaS4S1000100_6, Object obj) throws JSONException {
        String strLJJLI;
        List<IAnchorLinkUserBridge> arrayList;
        Map<Long, IRoomLinkerContentBridge> linkerContentMap;
        List<IAnchorLinkUserBridge> linkedUsers;
        C12M5 c12m5 = (C12M5) obj;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        String str = aLambdaS4S1000100_6.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (Intrinsics.areEqual(currentUserIdStr, str)) {
            C0C3E c0c3eLIZ = C292570BSa.LIZ();
            if (c0c3eLIZ != null && c0c3eLIZ.oh()) {
                C0CKL.LJIILJJIL(C0CKL.LJFF);
            } else {
                C0C3E c0c3eLIZ2 = C292570BSa.LIZ();
                if (c0c3eLIZ2 != null && c0c3eLIZ2.Qg()) {
                    C0CKM.LJIILJJIL(C0CKM.LJFF);
                }
            }
        }
        MultiLinkLynxEmojiPanelActionHandler.i = false;
        String str3 = aLambdaS4S1000100_6.s0;
        if (str3 == null) {
            str3 = "";
        }
        InteractLinkFullLinkMonitor.LJJJJJL(System.currentTimeMillis() - aLambdaS4S1000100_6.j1, str3, c12m5.logId);
        String str4 = aLambdaS4S1000100_6.s0;
        if (str4 == null) {
            str4 = "";
        }
        LinkSecurityManager.LIZIZ(str4, ((ISilenceResponseBridge) c12m5.LIZJ).getAckMessage(), LinkSecurityManager.AckFromSource.TALK_ROOM_SILENCE_API);
        String str5 = aLambdaS4S1000100_6.s0;
        if (str5 != null) {
            str2 = str5;
        }
        ISilenceResponseBridge iSilenceResponseBridge = (ISilenceResponseBridge) c12m5.LIZJ;
        String string = null;
        if (iSilenceResponseBridge != null && (linkedUsers = iSilenceResponseBridge.getLinkedUsers()) != null) {
            strLJJLI = C309430Bxq.LJJLI(linkedUsers);
        } else {
            strLJJLI = null;
        }
        ISilenceResponseBridge iSilenceResponseBridge2 = (ISilenceResponseBridge) c12m5.LIZJ;
        if (iSilenceResponseBridge2 != null && (linkerContentMap = iSilenceResponseBridge2.getLinkerContentMap()) != null) {
            string = linkerContentMap.toString();
        }
        C0CB7.LJLJLLL(str2, "self_panel", strLJJLI, string);
        ToastUtil.centerToast(R.string.__res_0x7f11a20f);
        C0C3E c0c3eLIZ3 = C292570BSa.LIZ();
        if (c0c3eLIZ3 != null && c0c3eLIZ3.oh()) {
            if (C309430Bxq.LJIIL()) {
                InterfaceC309910Byc.n2.getClass();
                InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ != null) {
                    List<IAnchorLinkUserBridge> linkedUsers2 = ((ISilenceResponseBridge) c12m5.LIZJ).getLinkedUsers();
                    if (linkedUsers2 == null) {
                        linkedUsers2 = new ArrayList<>();
                    }
                    interfaceC309910BycLIZ.LLLLZ(true, linkedUsers2, ((ISilenceResponseBridge) c12m5.LIZJ).getClientUiInfo(), ((ISilenceResponseBridge) c12m5.LIZJ).getVersion(), ((ISilenceResponseBridge) c12m5.LIZJ).getLinkerContentMap());
                }
            } else {
                InterfaceC309940Byf.o2.getClass();
                InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                if (interfaceC309940ByfLIZ != null) {
                    List<IAnchorLinkUserBridge> linkedUsers3 = ((ISilenceResponseBridge) c12m5.LIZJ).getLinkedUsers();
                    if (linkedUsers3 == null) {
                        linkedUsers3 = new ArrayList<>();
                    }
                    interfaceC309940ByfLIZ.LLLLZ(true, linkedUsers3, ((ISilenceResponseBridge) c12m5.LIZJ).getClientUiInfo(), ((ISilenceResponseBridge) c12m5.LIZJ).getVersion(), ((ISilenceResponseBridge) c12m5.LIZJ).getLinkerContentMap());
                }
            }
        } else {
            if (C309430Bxq.LJIIL()) {
                InterfaceC309820ByT.LJJJJL.getClass();
                InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                if (interfaceC309820ByTLIZ != null) {
                    interfaceC309820ByTLIZ.switchAudioByClient(true, ((ISilenceResponseBridge) c12m5.LIZJ).getLinkedUsers(), ((ISilenceResponseBridge) c12m5.LIZJ).getClientUiInfo(), ((ISilenceResponseBridge) c12m5.LIZJ).getVersion(), ((ISilenceResponseBridge) c12m5.LIZJ).getLinkerContentMap(), "self_panel");
                }
            } else {
                IVoiceChatGuestService.Companion.getClass();
                IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                if (iVoiceChatGuestServiceLIZ != null) {
                    iVoiceChatGuestServiceLIZ.switchAudioByClient(true, ((ISilenceResponseBridge) c12m5.LIZJ).getLinkedUsers(), ((ISilenceResponseBridge) c12m5.LIZJ).getClientUiInfo(), ((ISilenceResponseBridge) c12m5.LIZJ).getVersion(), ((ISilenceResponseBridge) c12m5.LIZJ).getLinkerContentMap(), "self_panel");
                }
            }
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null) {
                List<IAnchorLinkUserBridge> linkedUsers4 = ((ISilenceResponseBridge) c12m5.LIZJ).getLinkedUsers();
                if (linkedUsers4 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) linkedUsers4)) == null) {
                    arrayList = new ArrayList<>();
                }
                iKtvService.switchAudioByClient(true, arrayList, ((ISilenceResponseBridge) c12m5.LIZJ).getClientUiInfo(), ((ISilenceResponseBridge) c12m5.LIZJ).getVersion(), ((ISilenceResponseBridge) c12m5.LIZJ).getLinkerContentMap(), "self_panel");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS4S1000100_6 aLambdaS4S1000100_6, Object obj) throws JSONException {
        String strLJJLI;
        List<IAnchorLinkUserBridge> arrayList;
        Map<Long, IRoomLinkerContentBridge> linkerContentMap;
        List<IAnchorLinkUserBridge> linkedUsers;
        C12M5 c12m5 = (C12M5) obj;
        MultiLinkLynxEmojiPanelActionHandler.j = false;
        String str = aLambdaS4S1000100_6.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        InteractLinkFullLinkMonitor.LJJLIIIJLJLI(System.currentTimeMillis() - aLambdaS4S1000100_6.j1, str, c12m5.logId);
        String str3 = aLambdaS4S1000100_6.s0;
        if (str3 != null) {
            str2 = str3;
        }
        IUnSilenceResponseBridge iUnSilenceResponseBridge = (IUnSilenceResponseBridge) c12m5.LIZJ;
        String string = null;
        if (iUnSilenceResponseBridge != null && (linkedUsers = iUnSilenceResponseBridge.getLinkedUsers()) != null) {
            strLJJLI = C309430Bxq.LJJLI(linkedUsers);
        } else {
            strLJJLI = null;
        }
        IUnSilenceResponseBridge iUnSilenceResponseBridge2 = (IUnSilenceResponseBridge) c12m5.LIZJ;
        if (iUnSilenceResponseBridge2 != null && (linkerContentMap = iUnSilenceResponseBridge2.getLinkerContentMap()) != null) {
            string = linkerContentMap.toString();
        }
        C0CB7.LJLLLLLL(str2, "self_panel", strLJJLI, string);
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b25e));
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null && c0c3eLIZ.oh()) {
            if (C309430Bxq.LJIIL()) {
                InterfaceC309910Byc.n2.getClass();
                InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ != null) {
                    List<IAnchorLinkUserBridge> linkedUsers2 = ((IUnSilenceResponseBridge) c12m5.LIZJ).getLinkedUsers();
                    if (linkedUsers2 == null) {
                        linkedUsers2 = new ArrayList<>();
                    }
                    interfaceC309910BycLIZ.LLLLZ(false, linkedUsers2, ((IUnSilenceResponseBridge) c12m5.LIZJ).getClientUiInfo(), ((IUnSilenceResponseBridge) c12m5.LIZJ).getVersion(), ((IUnSilenceResponseBridge) c12m5.LIZJ).getLinkerContentMap());
                }
            } else {
                InterfaceC309940Byf.o2.getClass();
                InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                if (interfaceC309940ByfLIZ != null) {
                    List<IAnchorLinkUserBridge> linkedUsers3 = ((IUnSilenceResponseBridge) c12m5.LIZJ).getLinkedUsers();
                    if (linkedUsers3 == null) {
                        linkedUsers3 = new ArrayList<>();
                    }
                    interfaceC309940ByfLIZ.LLLLZ(false, linkedUsers3, ((IUnSilenceResponseBridge) c12m5.LIZJ).getClientUiInfo(), ((IUnSilenceResponseBridge) c12m5.LIZJ).getVersion(), ((IUnSilenceResponseBridge) c12m5.LIZJ).getLinkerContentMap());
                }
            }
        } else {
            if (C309430Bxq.LJIIL()) {
                InterfaceC309820ByT.LJJJJL.getClass();
                InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                if (interfaceC309820ByTLIZ != null) {
                    interfaceC309820ByTLIZ.switchAudioByClient(false, ((IUnSilenceResponseBridge) c12m5.LIZJ).getLinkedUsers(), ((IUnSilenceResponseBridge) c12m5.LIZJ).getClientUiInfo(), ((IUnSilenceResponseBridge) c12m5.LIZJ).getVersion(), ((IUnSilenceResponseBridge) c12m5.LIZJ).getLinkerContentMap(), "self_panel");
                }
            } else {
                IVoiceChatGuestService.Companion.getClass();
                IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                if (iVoiceChatGuestServiceLIZ != null) {
                    iVoiceChatGuestServiceLIZ.switchAudioByClient(false, ((IUnSilenceResponseBridge) c12m5.LIZJ).getLinkedUsers(), ((IUnSilenceResponseBridge) c12m5.LIZJ).getClientUiInfo(), ((IUnSilenceResponseBridge) c12m5.LIZJ).getVersion(), ((IUnSilenceResponseBridge) c12m5.LIZJ).getLinkerContentMap(), "self_panel");
                }
            }
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null) {
                List<IAnchorLinkUserBridge> linkedUsers4 = ((IUnSilenceResponseBridge) c12m5.LIZJ).getLinkedUsers();
                if (linkedUsers4 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) linkedUsers4)) == null) {
                    arrayList = new ArrayList<>();
                }
                iKtvService.switchAudioByClient(false, arrayList, ((IUnSilenceResponseBridge) c12m5.LIZJ).getClientUiInfo(), ((IUnSilenceResponseBridge) c12m5.LIZJ).getVersion(), ((IUnSilenceResponseBridge) c12m5.LIZJ).getLinkerContentMap(), "self_panel");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1000100_6(String str, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1000100_6(long j, String str, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.s0 = str;
    }
}
