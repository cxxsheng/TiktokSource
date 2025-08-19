package kotlin.jvm.internal;

import X.C1417120ms7;
import X.C1621630sBy;
import X.C2381771I5k;
import X.C941030aUE;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.channel.business.ChannelLinkConnectManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class ALambdaS0S1110300_52 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public long j4;
    public long j5;
    public Object l1;
    public String s0;
    public boolean z2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1110300_52 aLambdaS0S1110300_52, Object obj) throws JSONException {
        long j = aLambdaS0S1110300_52.j4;
        long j2 = aLambdaS0S1110300_52.j3;
        String toUserId = aLambdaS0S1110300_52.s0;
        boolean z = aLambdaS0S1110300_52.z2;
        long j3 = aLambdaS0S1110300_52.j5;
        String logId = ((C941030aUE) obj).logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put("target_user_id", toUserId);
        jSONObject.put("is_permit", z);
        C2381771I5k.LJIILLIIL(LinkMonitorData.ChannelApiLinkApplyReply, C2381771I5k.LJIIIZ(j3), logId, jSONObject);
        ((ChannelLinkConnectManager) aLambdaS0S1110300_52.l1).j = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1110300_52 aLambdaS0S1110300_52, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ExceptionUtils.handleException(((ChannelLinkConnectManager) aLambdaS0S1110300_52.l1).b, th);
        long j = aLambdaS0S1110300_52.j4;
        long j2 = aLambdaS0S1110300_52.j3;
        String toUserId = aLambdaS0S1110300_52.s0;
        boolean z = aLambdaS0S1110300_52.z2;
        long j3 = aLambdaS0S1110300_52.j5;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put("target_user_id", toUserId);
        jSONObject.put("is_permit", z);
        C2381771I5k.LJIILL(LinkMonitorData.ChannelApiLinkApplyReply, C2381771I5k.LJIIIZ(j3), th, jSONObject);
        ((ChannelLinkConnectManager) aLambdaS0S1110300_52.l1).j = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1110300_52 aLambdaS0S1110300_52, Object obj) throws JSONException {
        C941030aUE c941030aUE = (C941030aUE) obj;
        long j = aLambdaS0S1110300_52.j4;
        long j2 = aLambdaS0S1110300_52.j3;
        String toUserId = aLambdaS0S1110300_52.s0;
        boolean z = aLambdaS0S1110300_52.z2;
        long j3 = aLambdaS0S1110300_52.j5;
        String logId = c941030aUE.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put("target_user_id", toUserId);
        jSONObject.put("is_permit", z);
        C2381771I5k.LJIILLIIL(LinkMonitorData.ChannelApiLinkInviteReply, C2381771I5k.LJIIIZ(j3), logId, jSONObject);
        if (c941030aUE.data != 0) {
            boolean z2 = aLambdaS0S1110300_52.z2;
            ChannelLinkConnectManager channelLinkConnectManager = (ChannelLinkConnectManager) aLambdaS0S1110300_52.l1;
            if (z2) {
                channelLinkConnectManager.LJI(channelLinkConnectManager.a.dl1().getValue().longValue(), channelLinkConnectManager.a.getChannelId().getValue().longValue());
            }
        }
        ((ChannelLinkConnectManager) aLambdaS0S1110300_52.l1).f5835m = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S1110300_52 aLambdaS0S1110300_52, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        long j = aLambdaS0S1110300_52.j4;
        long j2 = aLambdaS0S1110300_52.j3;
        String toUserId = aLambdaS0S1110300_52.s0;
        boolean z = aLambdaS0S1110300_52.z2;
        long j3 = aLambdaS0S1110300_52.j5;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put("target_user_id", toUserId);
        jSONObject.put("is_permit", z);
        C2381771I5k.LJIILL(LinkMonitorData.ChannelApiLinkInviteReply, C2381771I5k.LJIIIZ(j3), th, jSONObject);
        final ChannelLinkConnectManager channelLinkConnectManager = (ChannelLinkConnectManager) aLambdaS0S1110300_52.l1;
        final long j4 = aLambdaS0S1110300_52.j4;
        final long j5 = aLambdaS0S1110300_52.j3;
        final String str = aLambdaS0S1110300_52.s0;
        final boolean z2 = aLambdaS0S1110300_52.z2;
        new C1417120ms7(2, new Function0<Unit>() { // from class: com.bytedance.android.live.liveinteract.channel.business.ChannelLinkConnectManager$linkMicInviteReply$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                channelLinkConnectManager.LJFF(j4, j5, str, z2);
                return Unit.INSTANCE;
            }
        }, AFLambdaS350S0000000_52.get$arr$(90)).LIZJ(th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        ((ChannelLinkConnectManager) aLambdaS0S1110300_52.l1).f5835m = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1110300_52(ChannelLinkConnectManager channelLinkConnectManager, long j, long j2, String str, boolean z, long j3, int i) {
        super(1);
        this.$t = i;
        this.l1 = channelLinkConnectManager;
        this.j4 = j;
        this.j3 = j2;
        this.s0 = str;
        this.z2 = z;
        this.j5 = j3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1110300_52(long j, long j2, String str, boolean z, long j3, ChannelLinkConnectManager channelLinkConnectManager, int i) {
        super(1);
        this.$t = i;
        this.j4 = j;
        this.j3 = j2;
        this.s0 = str;
        this.z2 = z;
        this.j5 = j3;
        this.l1 = channelLinkConnectManager;
    }
}
