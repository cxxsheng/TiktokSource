package kotlin.jvm.internal;

import X.C12M5;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.linksecurity.CheckAudienceLinkersResponse;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ALambdaS0S2000100_5 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2000100_5 aLambdaS0S2000100_5, Object obj) throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String requestSource = aLambdaS0S2000100_5.s1;
        String reason = aLambdaS0S2000100_5.s0;
        long j = aLambdaS0S2000100_5.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_source", requestSource);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.LiveLinkCheckAudienceLinkers, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), (Throwable) obj, jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2000100_5 aLambdaS0S2000100_5, Object obj) throws JSONException {
        C12M5 response = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String requestSource = aLambdaS0S2000100_5.s1;
        String reason = aLambdaS0S2000100_5.s0;
        Intrinsics.checkNotNull(response);
        long j = aLambdaS0S2000100_5.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_source", requestSource);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        jSONObject.put("action", ((CheckAudienceLinkersResponse) response.LIZJ).getAction());
        TalkRoomBusinessFullLinkMonitor.LJJLIIIIJ(LinkMonitorData.LiveLinkCheckAudienceLinkers, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), response.logId, jSONObject);
        CheckAudienceLinkersResponse checkAudienceLinkersResponse = (CheckAudienceLinkersResponse) response.LIZJ;
        if (checkAudienceLinkersResponse != null && checkAudienceLinkersResponse.getSleepSecond() > 1) {
            LinkSecurityManager.LIZ = checkAudienceLinkersResponse.getSleepSecond();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2000100_5(String str, String str2, long j, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.j2 = j;
    }
}
