package kotlin.jvm.internal;

import X.C1417120ms7;
import X.C1621630sBy;
import X.C1E2J;
import X.C2381771I5k;
import X.C2381861I5t;
import X.C941030aUE;
import X.InterfaceC1162304Zu;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.channel.business.ChannelLinkConnectManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class ALambdaS1S0100300_52 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public long j2;
    public long j3;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0100300_52 aLambdaS1S0100300_52, Object obj) throws JSONException {
        long j = aLambdaS1S0100300_52.j2;
        long j2 = aLambdaS1S0100300_52.j1;
        LinkMonitorData linkMonitorData = LinkMonitorData.ChannelApiLinkApply;
        long j3 = aLambdaS1S0100300_52.j3;
        String logId = ((C941030aUE) obj).logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        C2381771I5k.LIZLLL(j, j2, LiveAudienceAvatarConfig.DEFAULT, linkMonitorData, j3, logId);
        ((ChannelLinkConnectManager) aLambdaS1S0100300_52.l0).h = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S0100300_52 aLambdaS1S0100300_52, Object obj) throws JSONException {
        long j = aLambdaS1S0100300_52.j2;
        long j2 = aLambdaS1S0100300_52.j1;
        LinkMonitorData linkMonitorData = LinkMonitorData.ChannelApiLinkApplyCancel;
        long j3 = aLambdaS1S0100300_52.j3;
        String logId = ((C941030aUE) obj).logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        C2381771I5k.LIZLLL(j, j2, LiveAudienceAvatarConfig.DEFAULT, linkMonitorData, j3, logId);
        ((ChannelLinkConnectManager) aLambdaS1S0100300_52.l0).i = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0100300_52 aLambdaS1S0100300_52, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C2381771I5k.LIZJ(aLambdaS1S0100300_52.j2, aLambdaS1S0100300_52.j1, LiveAudienceAvatarConfig.DEFAULT, LinkMonitorData.ChannelApiLinkApply, aLambdaS1S0100300_52.j3, th);
        new C1417120ms7(2, new ALambdaS16S0100200_52((ChannelLinkConnectManager) aLambdaS1S0100300_52.l0, aLambdaS1S0100300_52.j2, aLambdaS1S0100300_52.j1, 0), AFLambdaS350S0000000_52.get$arr$(89)).LIZJ(th);
        ((ChannelLinkConnectManager) aLambdaS1S0100300_52.l0).h = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S0100300_52 aLambdaS1S0100300_52, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C2381771I5k.LIZJ(aLambdaS1S0100300_52.j2, aLambdaS1S0100300_52.j1, LiveAudienceAvatarConfig.DEFAULT, LinkMonitorData.ChannelApiLinkApplyCancel, aLambdaS1S0100300_52.j3, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        ((ChannelLinkConnectManager) aLambdaS1S0100300_52.l0).i = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1S0100300_52 aLambdaS1S0100300_52, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        long j = aLambdaS1S0100300_52.j2;
        long j2 = aLambdaS1S0100300_52.j1;
        long j3 = aLambdaS1S0100300_52.j3;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        C2381771I5k.LJIILL(LinkMonitorData.ChannelApiJoinLinkChannel, C2381771I5k.LJIIIZ(j3), th, jSONObject);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        ((ChannelLinkConnectManager) aLambdaS1S0100300_52.l0).d.LJ(false);
        ((ChannelLinkConnectManager) aLambdaS1S0100300_52.l0).n = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1S0100300_52 aLambdaS1S0100300_52, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C2381771I5k.LIZ(aLambdaS1S0100300_52.j2, aLambdaS1S0100300_52.j1, LiveAudienceAvatarConfig.DEFAULT, aLambdaS1S0100300_52.j3, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        ((ChannelLinkConnectManager) aLambdaS1S0100300_52.l0).d.LIZJ(false);
        ((ChannelLinkConnectManager) aLambdaS1S0100300_52.l0).o = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1S0100300_52 aLambdaS1S0100300_52, Object obj) throws JSONException {
        boolean z;
        C941030aUE c941030aUE = (C941030aUE) obj;
        long j = aLambdaS1S0100300_52.j2;
        long j2 = aLambdaS1S0100300_52.j1;
        long j3 = aLambdaS1S0100300_52.j3;
        String logId = c941030aUE.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        C2381771I5k.LJIILLIIL(LinkMonitorData.ChannelApiJoinLinkChannel, C2381771I5k.LJIIIZ(j3), logId, jSONObject);
        C2381861I5t c2381861I5t = (C2381861I5t) c941030aUE.data;
        if (c2381861I5t != null) {
            ChannelLinkConnectManager channelLinkConnectManager = (ChannelLinkConnectManager) aLambdaS1S0100300_52.l0;
            if (((int) c2381861I5t.LIZ()) != 0) {
                z = true;
            } else {
                z = false;
            }
            channelLinkConnectManager.LJIIJ(z);
            C1E2J c1e2j = channelLinkConnectManager.a;
            ((InterfaceC1162304Zu) c1e2j.g.LIZ(c1e2j, C1E2J.f4762m[5])).setValue(2);
            channelLinkConnectManager.d.LJ(true);
        }
        ((ChannelLinkConnectManager) aLambdaS1S0100300_52.l0).n = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1S0100300_52 aLambdaS1S0100300_52, Object obj) throws JSONException {
        C941030aUE c941030aUE = (C941030aUE) obj;
        long j = aLambdaS1S0100300_52.j2;
        long j2 = aLambdaS1S0100300_52.j1;
        long j3 = aLambdaS1S0100300_52.j3;
        String logId = c941030aUE.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        C2381771I5k.LIZIZ(j, j2, j3, LiveAudienceAvatarConfig.DEFAULT, logId);
        if (c941030aUE.data != 0) {
            ChannelLinkConnectManager channelLinkConnectManager = (ChannelLinkConnectManager) aLambdaS1S0100300_52.l0;
            channelLinkConnectManager.d.LIZJ(true);
            channelLinkConnectManager.c.LJIIIIZZ(false);
            channelLinkConnectManager.LJIIIZ(2, false);
            C1E2J c1e2j = channelLinkConnectManager.a;
            ((InterfaceC1162304Zu) c1e2j.g.LIZ(c1e2j, C1E2J.f4762m[5])).setValue(0);
        }
        ((ChannelLinkConnectManager) aLambdaS1S0100300_52.l0).o = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0100300_52(long j, long j2, long j3, ChannelLinkConnectManager channelLinkConnectManager, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.j1 = j2;
        this.j3 = j3;
        this.l0 = channelLinkConnectManager;
    }
}
