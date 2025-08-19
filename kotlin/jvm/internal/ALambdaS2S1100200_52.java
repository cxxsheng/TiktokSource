package kotlin.jvm.internal;

import X.C2381771I5k;
import X.C941030aUE;
import X.InterfaceC2381841I5r;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.channel.linkcore.ChannelLinkSecurityManager;
import com.bytedance.android.livesdk.link.model.ICheckLinkersResult;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class ALambdaS2S1100200_52 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public long j3;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1100200_52 aLambdaS2S1100200_52, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        InterfaceC2381841I5r value = ((ChannelLinkSecurityManager) aLambdaS2S1100200_52.l1).LIZ.el1().getValue();
        if (value != null) {
            value.LJIILLIIL("check_linkers", "failure");
        }
        long j = aLambdaS2S1100200_52.j2;
        long jLongValue = ((ChannelLinkSecurityManager) aLambdaS2S1100200_52.l1).LIZ.getChannelId().getValue().longValue();
        String linkmicIdList = aLambdaS2S1100200_52.s0;
        long j2 = aLambdaS2S1100200_52.j3;
        Intrinsics.checkNotNullParameter(linkmicIdList, "linkmicIdList");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_id", j);
        jSONObject.put("room_channel_id", jLongValue);
        jSONObject.put("linkmic_id_list", linkmicIdList);
        C2381771I5k.LJIILL(LinkMonitorData.ChannelApiCheckLinkers, C2381771I5k.LJIIIZ(j2), th, jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1100200_52 aLambdaS2S1100200_52, Object obj) throws JSONException {
        C941030aUE c941030aUE = (C941030aUE) obj;
        InterfaceC2381841I5r value = ((ChannelLinkSecurityManager) aLambdaS2S1100200_52.l1).LIZ.el1().getValue();
        if (value != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("room_id: ");
            sb.append(aLambdaS2S1100200_52.j2);
            sb.append(", channelId: ");
            sb.append(((ChannelLinkSecurityManager) aLambdaS2S1100200_52.l1).LIZ.getChannelId().getValue().longValue());
            sb.append(", listStr: ");
            sb.append(aLambdaS2S1100200_52.s0);
            sb.append(", logId: ");
            sb.append(c941030aUE.logId);
            value.LJIILLIIL("check_linkers", StringBuilderCache.release(sb));
        }
        long j = aLambdaS2S1100200_52.j2;
        long jLongValue = ((ChannelLinkSecurityManager) aLambdaS2S1100200_52.l1).LIZ.getChannelId().getValue().longValue();
        String linkmicIdList = aLambdaS2S1100200_52.s0;
        long j2 = aLambdaS2S1100200_52.j3;
        String logId = c941030aUE.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        Intrinsics.checkNotNullParameter(linkmicIdList, "linkmicIdList");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_id", j);
        jSONObject.put("room_channel_id", jLongValue);
        jSONObject.put("linkmic_id_list", linkmicIdList);
        C2381771I5k.LJIILLIIL(LinkMonitorData.ChannelApiCheckLinkers, C2381771I5k.LJIIIZ(j2), logId, jSONObject);
        ICheckLinkersResult iCheckLinkersResult = (ICheckLinkersResult) c941030aUE.data;
        if (iCheckLinkersResult != null) {
            ChannelLinkSecurityManager channelLinkSecurityManager = (ChannelLinkSecurityManager) aLambdaS2S1100200_52.l1;
            if (iCheckLinkersResult.getSleepTime() > 1) {
                channelLinkSecurityManager.LIZIZ = iCheckLinkersResult.getSleepTime();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1100200_52(ChannelLinkSecurityManager channelLinkSecurityManager, long j, String str, long j2, int i) {
        super(1);
        this.$t = i;
        this.l1 = channelLinkSecurityManager;
        this.j2 = j;
        this.s0 = str;
        this.j3 = j2;
    }
}
