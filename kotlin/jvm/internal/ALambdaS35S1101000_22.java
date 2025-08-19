package kotlin.jvm.internal;

import X.C0ZUV;
import X.C905480ZXj;
import X.C907040ZbP;
import X.InterfaceC903910ZRi;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.PlayerEventHub;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes16.dex */
public class ALambdaS35S1101000_22 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S1101000_22 aLambdaS35S1101000_22) {
        ((LivePlayerClient) aLambdaS35S1101000_22.l1).getPlayerContext().f.LJJJJZI.setValue(new Pair<>(Integer.valueOf(aLambdaS35S1101000_22.i2), aLambdaS35S1101000_22.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S1101000_22 aLambdaS35S1101000_22) {
        String str;
        Map<String, Object> qualityBySdkKey;
        PlayerEventHub playerEventHub;
        C907040ZbP<Integer> c907040ZbP;
        InterfaceC903910ZRi interfaceC903910ZRiAppLog;
        LivePlayerClient livePlayerClient = (LivePlayerClient) aLambdaS35S1101000_22.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAbrSwitch new resolution: ");
        sb.append(aLambdaS35S1101000_22.s0);
        sb.append(", reason: ");
        sb.append(aLambdaS35S1101000_22.i2);
        LivePlayerClient.log$default(livePlayerClient, StringBuilderCache.release(sb), null, false, 6, null);
        IPlayerLogger iPlayerLoggerLogger = ((LivePlayerClient) aLambdaS35S1101000_22.l1).logger();
        Object obj = null;
        if (iPlayerLoggerLogger != null && (interfaceC903910ZRiAppLog = iPlayerLoggerLogger.appLog()) != null) {
            String currentResolution = ((LivePlayerClient) aLambdaS35S1101000_22.l1).getCurrentResolution();
            String str2 = aLambdaS35S1101000_22.s0;
            if (str2 == null) {
                str2 = "unknown";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("live_player_abr_");
            sb2.append(aLambdaS35S1101000_22.i2);
            interfaceC903910ZRiAppLog.LJIIJJI(currentResolution, str2, StringBuilderCache.release(sb2), null);
        }
        C905480ZXj playerContext = ((LivePlayerClient) aLambdaS35S1101000_22.l1).getPlayerContext();
        if (playerContext != null && (playerEventHub = playerContext.f) != null && (c907040ZbP = playerEventHub.LJJIJIIJIL) != null) {
            c907040ZbP.setValue(Integer.valueOf(aLambdaS35S1101000_22.i2));
        }
        C905480ZXj playerContext2 = ((LivePlayerClient) aLambdaS35S1101000_22.l1).getPlayerContext();
        if (playerContext2 != null) {
            String str3 = aLambdaS35S1101000_22.s0;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            C0ZUV c0zuv = new C0ZUV(str3, "6", null, 12);
            LivePlayerClient livePlayerClient2 = (LivePlayerClient) aLambdaS35S1101000_22.l1;
            ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
            if (iLivePlayerHostServiceHostService != null && (qualityBySdkKey = iLivePlayerHostServiceHostService.getQualityBySdkKey(livePlayerClient2.getIdentifier(), c0zuv.LIZ)) != null) {
                obj = qualityBySdkKey.get("name");
            }
            if ((obj instanceof String) && (str = (String) obj) != null) {
                str4 = str;
            }
            c0zuv.LIZLLL = str4;
            playerContext2.L = c0zuv;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S1101000_22(LivePlayerClient livePlayerClient, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = livePlayerClient;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S1101000_22(LivePlayerClient livePlayerClient, String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = livePlayerClient;
        this.s0 = str;
        this.i2 = i;
    }
}
