package kotlin.jvm.internal;

import X.C1637570sbg;
import X.C2381771I5k;
import X.C941030aUE;
import X.C945080aal;
import Y.AConsumerS139S0100000_52;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.channel.api.IChannelLinkApi;
import com.bytedance.android.live.liveinteract.channel.business.ChannelLinkConnectManager;
import com.bytedance.android.live.network.LiveClient;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.Single;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes49.dex */
public class ALambdaS16S0100200_52 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S0100200_52 aLambdaS16S0100200_52) {
        ((ChannelLinkConnectManager) aLambdaS16S0100200_52.l0).LJ(aLambdaS16S0100200_52.j2, aLambdaS16S0100200_52.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S0100200_52 aLambdaS16S0100200_52) throws JSONException {
        C2381771I5k.LJII(aLambdaS16S0100200_52.j2, aLambdaS16S0100200_52.j1, LiveAudienceAvatarConfig.DEFAULT, LinkMonitorData.ChannelApiStartLinkApply);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((ChannelLinkConnectManager) aLambdaS16S0100200_52.l0).h = true;
        Single<C941030aUE<Object>> singleLinkMicApply = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).linkMicApply(aLambdaS16S0100200_52.j2, aLambdaS16S0100200_52.j1);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((ChannelLinkConnectManager) aLambdaS16S0100200_52.l0).e.add(singleLinkMicApply.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS1S0100300_52(aLambdaS16S0100200_52.j2, aLambdaS16S0100200_52.j1, jCurrentTimeMillis, (ChannelLinkConnectManager) aLambdaS16S0100200_52.l0, 0), 0), new AConsumerS139S0100000_52((Function1) new ALambdaS1S0100300_52(aLambdaS16S0100200_52.j2, aLambdaS16S0100200_52.j1, jCurrentTimeMillis, (ChannelLinkConnectManager) aLambdaS16S0100200_52.l0, 1), 0)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0100200_52(ChannelLinkConnectManager channelLinkConnectManager, long j, long j2, int i) {
        super(0);
        this.$t = i;
        this.l0 = channelLinkConnectManager;
        this.j2 = j;
        this.j1 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0100200_52(long j, long j2, ChannelLinkConnectManager channelLinkConnectManager, int i) {
        super(0);
        this.$t = i;
        this.j2 = j;
        this.j1 = j2;
        this.l0 = channelLinkConnectManager;
    }
}
