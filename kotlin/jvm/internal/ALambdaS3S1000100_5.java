package kotlin.jvm.internal;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ALambdaS3S1000100_5 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1000100_5 aLambdaS3S1000100_5, Object obj) throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String requestSource = aLambdaS3S1000100_5.s0;
        long j = aLambdaS3S1000100_5.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_source", requestSource);
        TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.LinkOnlineFloatWindowCheckAudienceLinkers, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), (Throwable) obj, jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1000100_5 aLambdaS3S1000100_5, Object obj) {
        String currentFunctionType;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (currentFunctionType = iInteractService.getCurrentFunctionType()) != null) {
            sendEvent.put("function_type", currentFunctionType);
        }
        sendEvent.put("action_type", aLambdaS3S1000100_5.s0);
        sendEvent.put("video_id", String.valueOf(aLambdaS3S1000100_5.j1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1000100_5(String str, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j1 = j;
    }
}
