package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.C0PRG;
import X.C12M5;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.linksecurity.CheckAudienceLinkersResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ALambdaS9S1100100_5 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S1100100_5 aLambdaS9S1100100_5, Object obj) {
        String str;
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        C0PRG c0prg = C0PRG.LIZIZ;
        LinkMonitorData linkMonitorData = LinkMonitorData.ApiGroupInvite;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS9S1100100_5.j2;
        if (abstractC19783912Ly == null || (str = abstractC19783912Ly.logId) == null) {
            str = "";
        }
        c0prg.LJIIJ(linkMonitorData, jCurrentTimeMillis, str, new JSONObject());
        ((KtvGroupViewModel) aLambdaS9S1100100_5.l1).k.put(aLambdaS9S1100100_5.s0, Long.valueOf(System.currentTimeMillis()));
        ToastUtil.centerToast("已发送邀请");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S1100100_5 aLambdaS9S1100100_5, Object obj) throws JSONException {
        C12M5 response = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String requestSource = aLambdaS9S1100100_5.s0;
        Intrinsics.checkNotNull(response);
        long j = aLambdaS9S1100100_5.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_source", requestSource);
        jSONObject.put("action_type", ((CheckAudienceLinkersResponse) response.LIZJ).getAction());
        TalkRoomBusinessFullLinkMonitor.LJJLIIIIJ(LinkMonitorData.LinkOnlineFloatWindowCheckAudienceLinkers, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), response.logId, jSONObject);
        CheckAudienceLinkersResponse checkAudienceLinkersResponse = (CheckAudienceLinkersResponse) response.LIZJ;
        if (checkAudienceLinkersResponse != null) {
            LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManager = (LinkmicOnlineFloatWindowManager) aLambdaS9S1100100_5.l1;
            if (checkAudienceLinkersResponse.getSleepSecond() > 1) {
                linkmicOnlineFloatWindowManager.U = checkAudienceLinkersResponse.getSleepSecond();
            }
            linkmicOnlineFloatWindowManager.LLJJJIL(checkAudienceLinkersResponse.getAction());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1100100_5(String str, long j, LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManager, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = linkmicOnlineFloatWindowManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1100100_5(long j, KtvGroupViewModel ktvGroupViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = ktvGroupViewModel;
        this.s0 = str;
    }
}
