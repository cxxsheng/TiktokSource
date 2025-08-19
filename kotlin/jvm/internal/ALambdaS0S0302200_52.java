package kotlin.jvm.internal;

import X.C2381771I5k;
import X.C941030aUE;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.channel.linkcore.ChannelLinkSecurityManager;
import com.bytedance.android.live.liveinteract.linksecurity.CheckAudienceLinkersResponse;
import com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class ALambdaS0S0302200_52 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public int i4;
    public long j5;
    public long j6;
    public Object l0;
    public Object l1;
    public Object l2;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0302200_52 aLambdaS0S0302200_52, Object obj) throws JSONException {
        C941030aUE c941030aUE = (C941030aUE) obj;
        long j = aLambdaS0S0302200_52.j5;
        long jLongValue = ((ChannelLinkSecurityManager) aLambdaS0S0302200_52.l2).LIZ.getChannelId().getValue().longValue();
        int i = aLambdaS0S0302200_52.i3;
        int i2 = aLambdaS0S0302200_52.i4;
        int iOrdinal = ((LinkSecurityApi.AudioCaptureType) aLambdaS0S0302200_52.l0).ordinal();
        int iOrdinal2 = ((LinkSecurityApi.AudioPublishType) aLambdaS0S0302200_52.l1).ordinal();
        long j2 = aLambdaS0S0302200_52.j6;
        String logId = c941030aUE.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_id", j);
        jSONObject.put("room_channel_id", jLongValue);
        jSONObject.put("link_type", i);
        jSONObject.put("silence_status", i2);
        jSONObject.put("audio_capture_type", iOrdinal);
        jSONObject.put("audio_publish_type", iOrdinal2);
        C2381771I5k.LJIILLIIL(LinkMonitorData.ChannelApiCheckAudienceLinkers, C2381771I5k.LJIIIZ(j2), logId, jSONObject);
        CheckAudienceLinkersResponse checkAudienceLinkersResponse = (CheckAudienceLinkersResponse) c941030aUE.data;
        if (checkAudienceLinkersResponse != null) {
            ChannelLinkSecurityManager channelLinkSecurityManager = (ChannelLinkSecurityManager) aLambdaS0S0302200_52.l2;
            if (checkAudienceLinkersResponse.getSleepSecond() > 1) {
                channelLinkSecurityManager.LJ = checkAudienceLinkersResponse.getSleepSecond();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0302200_52 aLambdaS0S0302200_52, Object obj) throws JSONException {
        long j = aLambdaS0S0302200_52.j5;
        long jLongValue = ((ChannelLinkSecurityManager) aLambdaS0S0302200_52.l2).LIZ.getChannelId().getValue().longValue();
        int i = aLambdaS0S0302200_52.i3;
        int i2 = aLambdaS0S0302200_52.i4;
        int iOrdinal = ((LinkSecurityApi.AudioCaptureType) aLambdaS0S0302200_52.l0).ordinal();
        int iOrdinal2 = ((LinkSecurityApi.AudioPublishType) aLambdaS0S0302200_52.l1).ordinal();
        long j2 = aLambdaS0S0302200_52.j6;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_id", j);
        jSONObject.put("room_channel_id", jLongValue);
        jSONObject.put("link_type", i);
        jSONObject.put("silence_status", i2);
        jSONObject.put("audio_capture_type", iOrdinal);
        jSONObject.put("audio_publish_type", iOrdinal2);
        C2381771I5k.LJIILL(LinkMonitorData.ChannelApiCheckAudienceLinkers, C2381771I5k.LJIIIZ(j2), (Throwable) obj, jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0302200_52(long j, ChannelLinkSecurityManager channelLinkSecurityManager, int i, int i2, LinkSecurityApi.AudioCaptureType audioCaptureType, LinkSecurityApi.AudioPublishType audioPublishType, long j2, int i3) {
        super(1);
        this.$t = i3;
        this.j5 = j;
        this.l2 = channelLinkSecurityManager;
        this.i3 = i;
        this.i4 = i2;
        this.l0 = audioCaptureType;
        this.l1 = audioPublishType;
        this.j6 = j2;
    }
}
