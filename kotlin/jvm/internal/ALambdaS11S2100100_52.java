package kotlin.jvm.internal;

import X.C0A8U;
import X.C0A8V;
import X.C2381761I5j;
import X.C2381771I5k;
import X.C941030aUE;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class ALambdaS11S2100100_52 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S2100100_52 aLambdaS11S2100100_52, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ExceptionUtils.handleException(((C2381761I5j) aLambdaS11S2100100_52.l2).b, th);
        String targetUserId = aLambdaS11S2100100_52.s1;
        String reason = aLambdaS11S2100100_52.s0;
        long j = aLambdaS11S2100100_52.j3;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_user_id", targetUserId);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        C2381771I5k.LJIILL(LinkMonitorData.ChannelApiSilence, C2381771I5k.LJIIIZ(j), th, jSONObject);
        ((C2381761I5j) aLambdaS11S2100100_52.l2).i = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS11S2100100_52 aLambdaS11S2100100_52, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ExceptionUtils.handleException(((C2381761I5j) aLambdaS11S2100100_52.l2).b, th);
        String targetUserId = aLambdaS11S2100100_52.s1;
        String reason = aLambdaS11S2100100_52.s0;
        long j = aLambdaS11S2100100_52.j3;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_user_id", targetUserId);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        C2381771I5k.LJIILL(LinkMonitorData.ChannelApiUnSilence, C2381771I5k.LJIIIZ(j), th, jSONObject);
        ((C2381761I5j) aLambdaS11S2100100_52.l2).j = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S2100100_52 aLambdaS11S2100100_52, Object obj) throws JSONException {
        C941030aUE c941030aUE = (C941030aUE) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("silence success, version = ");
        sb.append(((C0A8U) c941030aUE.data).LIZ());
        ALogger.e("LinkService", StringBuilderCache.release(sb));
        String targetUserId = aLambdaS11S2100100_52.s1;
        String reason = aLambdaS11S2100100_52.s0;
        long j = aLambdaS11S2100100_52.j3;
        String logId = c941030aUE.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_user_id", targetUserId);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        C2381771I5k.LJIILLIIL(LinkMonitorData.ChannelApiSilence, C2381771I5k.LJIIIZ(j), logId, jSONObject);
        if (Intrinsics.areEqual(aLambdaS11S2100100_52.s1, ((C2381761I5j) aLambdaS11S2100100_52.l2).LJ())) {
            ((C2381761I5j) aLambdaS11S2100100_52.l2).e.LJ(((C0A8U) c941030aUE.data).LIZ(), true);
            ((C2381761I5j) aLambdaS11S2100100_52.l2).LJIIJ(false);
        }
        ((C2381761I5j) aLambdaS11S2100100_52.l2).i = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S2100100_52 aLambdaS11S2100100_52, Object obj) throws JSONException {
        C941030aUE c941030aUE = (C941030aUE) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unSilence success, version = ");
        sb.append(((C0A8V) c941030aUE.data).LIZ());
        ALogger.e("LinkService", StringBuilderCache.release(sb));
        String targetUserId = aLambdaS11S2100100_52.s1;
        String reason = aLambdaS11S2100100_52.s0;
        long j = aLambdaS11S2100100_52.j3;
        String logId = c941030aUE.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_user_id", targetUserId);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        C2381771I5k.LJIILLIIL(LinkMonitorData.ChannelApiUnSilence, C2381771I5k.LJIIIZ(j), logId, jSONObject);
        if (Intrinsics.areEqual(aLambdaS11S2100100_52.s1, ((C2381761I5j) aLambdaS11S2100100_52.l2).LJ())) {
            ((C2381761I5j) aLambdaS11S2100100_52.l2).e.LJ(((C0A8V) c941030aUE.data).LIZ(), false);
            ((C2381761I5j) aLambdaS11S2100100_52.l2).LJIIJ(true);
        }
        ((C2381761I5j) aLambdaS11S2100100_52.l2).j = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S2100100_52(C2381761I5j c2381761I5j, String str, String str2, long j, int i) {
        super(1);
        this.$t = i;
        this.l2 = c2381761I5j;
        this.s1 = str;
        this.s0 = str2;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S2100100_52(String str, String str2, long j, C2381761I5j c2381761I5j, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.j3 = j;
        this.l2 = c2381761I5j;
    }
}
