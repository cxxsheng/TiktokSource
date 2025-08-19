package kotlin.jvm.internal;

import X.C1621630sBy;
import X.C2381771I5k;
import X.C941030aUE;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.channel.business.ChannelLinkConnectManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class ALambdaS1S1100300_52 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public long j3;
    public long j4;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1100300_52 aLambdaS1S1100300_52, Object obj) throws JSONException {
        long j = aLambdaS1S1100300_52.j3;
        long j2 = aLambdaS1S1100300_52.j2;
        String str = aLambdaS1S1100300_52.s0;
        LinkMonitorData linkMonitorData = LinkMonitorData.ChannelApiLinkInvite;
        long j3 = aLambdaS1S1100300_52.j4;
        String logId = ((C941030aUE) obj).logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        C2381771I5k.LJFF(j, j2, str, linkMonitorData, j3, logId);
        ((ChannelLinkConnectManager) aLambdaS1S1100300_52.l1).k = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S1100300_52 aLambdaS1S1100300_52, Object obj) throws JSONException {
        long j = aLambdaS1S1100300_52.j3;
        long j2 = aLambdaS1S1100300_52.j2;
        String str = aLambdaS1S1100300_52.s0;
        LinkMonitorData linkMonitorData = LinkMonitorData.ChannelApiLinkInviteCancel;
        long j3 = aLambdaS1S1100300_52.j4;
        String logId = ((C941030aUE) obj).logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        C2381771I5k.LJFF(j, j2, str, linkMonitorData, j3, logId);
        ((ChannelLinkConnectManager) aLambdaS1S1100300_52.l1).l = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1100300_52 aLambdaS1S1100300_52, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C2381771I5k.LJ(aLambdaS1S1100300_52.j3, aLambdaS1S1100300_52.j2, aLambdaS1S1100300_52.s0, LinkMonitorData.ChannelApiLinkInvite, aLambdaS1S1100300_52.j4, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        ((ChannelLinkConnectManager) aLambdaS1S1100300_52.l1).k = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S1100300_52 aLambdaS1S1100300_52, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C2381771I5k.LJ(aLambdaS1S1100300_52.j3, aLambdaS1S1100300_52.j2, aLambdaS1S1100300_52.s0, LinkMonitorData.ChannelApiLinkInviteCancel, aLambdaS1S1100300_52.j4, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        ((ChannelLinkConnectManager) aLambdaS1S1100300_52.l1).l = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1S1100300_52 aLambdaS1S1100300_52, Object obj) throws JSONException {
        long j = aLambdaS1S1100300_52.j3;
        long j2 = aLambdaS1S1100300_52.j2;
        String toUserId = aLambdaS1S1100300_52.s0;
        long j3 = aLambdaS1S1100300_52.j4;
        String logId = ((C941030aUE) obj).logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put("target_user_id", toUserId);
        C2381771I5k.LJIILLIIL(LinkMonitorData.ChannelApiKickOut, C2381771I5k.LJIIIZ(j3), logId, jSONObject);
        ((ChannelLinkConnectManager) aLambdaS1S1100300_52.l1).p = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1S1100300_52 aLambdaS1S1100300_52, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        long j = aLambdaS1S1100300_52.j3;
        long j2 = aLambdaS1S1100300_52.j2;
        String toUserId = aLambdaS1S1100300_52.s0;
        long j3 = aLambdaS1S1100300_52.j4;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put("target_user_id", toUserId);
        C2381771I5k.LJIILL(LinkMonitorData.ChannelApiKickOut, C2381771I5k.LJIIIZ(j3), th, jSONObject);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        ((ChannelLinkConnectManager) aLambdaS1S1100300_52.l1).p = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1100300_52(long j, long j2, String str, long j3, ChannelLinkConnectManager channelLinkConnectManager, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.j2 = j2;
        this.s0 = str;
        this.j4 = j3;
        this.l1 = channelLinkConnectManager;
    }
}
