package kotlin.jvm.internal;

import X.AbstractC902740ZMv;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import com.bytedance.android.livesdk.feedback.service.FeedbackCommonObserver;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdkapi.model.PlayerSpmLoggerConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class ALambdaS79S0100100_22 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS79S0100100_22 aLambdaS79S0100100_22) {
        ((LivePlayerClient) aLambdaS79S0100100_22.l0).getPlayerContext().f.LJI.setValue(Long.valueOf(aLambdaS79S0100100_22.j1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS79S0100100_22 aLambdaS79S0100100_22) {
        ((LivePlayerClient) aLambdaS79S0100100_22.l0).getPlayerContext().f.LJI.setValue(Long.valueOf(aLambdaS79S0100100_22.j1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS79S0100100_22 aLambdaS79S0100100_22) {
        ITTLivePlayer iTTLivePlayer = ((LivePlayerClient) aLambdaS79S0100100_22.l0).getPlayerContext().f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setProcessAudioAddr(aLambdaS79S0100100_22.j1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS79S0100100_22 aLambdaS79S0100100_22) {
        FeedbackCommonObserver feedbackCommonObserver = (FeedbackCommonObserver) aLambdaS79S0100100_22.l0;
        feedbackCommonObserver.LIZJ = false;
        final DataCenter dataCenter = feedbackCommonObserver.getDataCenter();
        final long j = aLambdaS79S0100100_22.j1;
        AbstractC902740ZMv abstractC902740ZMv = new AbstractC902740ZMv(j, dataCenter) { // from class: X.0ZRx
            public final long e;
            public final TriggerId f;
            public final List<Integer> g;
            public final List<String> h;

            @Override // X.AbstractC902740ZMv
            public final List<String> LJI() {
                return this.h;
            }

            @Override // X.AbstractC902740ZMv
            public final List<Integer> LJII() {
                return this.g;
            }

            @Override // X.C0ZS4
            public final TriggerId getId() {
                return this.f;
            }

            @Override // X.AbstractC902740ZMv
            public final void LJIIIIZZ(IMessage msg) {
                RoomStatsMessage roomStatsMessage;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if ((msg instanceof RoomStatsMessage) && (roomStatsMessage = (RoomStatsMessage) msg) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("on PcuTrigger receive msg, displayType:");
                    sb.append(roomStatsMessage.getDisplayType());
                    sb.append(", displayValue: ");
                    sb.append(roomStatsMessage.getDisplayValue());
                    sb.append(", pcuThreshold:");
                    sb.append(this.e);
                    LIZJ(StringBuilderCache.release(sb), new Pair[0]);
                    if (((int) roomStatsMessage.getDisplayType()) == RoomViewStats.DisplayType.DisplayTypePCU && roomStatsMessage.getDisplayValue() >= this.e) {
                        ALogger.d("BaseFeedbackTrigger", "on action：pcu");
                        LJ(null);
                    }
                }
            }

            {
                super(dataCenter);
                this.e = j;
                this.f = TriggerId.Pcu;
                this.g = CollectionsKt__CollectionsKt.emptyList();
                this.h = CollectionsKt__CollectionsJVMKt.listOf("WebcastRoomStatsMessage");
            }
        };
        feedbackCommonObserver.bindThisHandleAction(abstractC902740ZMv, new ALambdaS906S0100000_22((FeedbackCommonObserver) aLambdaS79S0100100_22.l0, 216));
        return abstractC902740ZMv;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS79S0100100_22 aLambdaS79S0100100_22) {
        if (!((PlayerSpmLoggerConfig) LivePlayerService.INSTANCE.getConfig(PlayerSpmLoggerConfig.class)).getUnusedLogOptV2()) {
            LivePlayerClient.log$default((LivePlayerClient) aLambdaS79S0100100_22.l0, "onAudioRenderStallNew", null, false, 6, null);
        }
        ((LivePlayerClient) aLambdaS79S0100100_22.l0).getPlayerContext().f.LJJIIZ.setValue(Long.valueOf(aLambdaS79S0100100_22.j1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS79S0100100_22 aLambdaS79S0100100_22) {
        if (!((PlayerSpmLoggerConfig) LivePlayerService.INSTANCE.getConfig(PlayerSpmLoggerConfig.class)).getUnusedLogOptV2()) {
            LivePlayerClient.log$default((LivePlayerClient) aLambdaS79S0100100_22.l0, "onVideoRenderStallNew", null, false, 6, null);
        }
        ((LivePlayerClient) aLambdaS79S0100100_22.l0).getPlayerContext().f.LJJIIJ.setValue(Long.valueOf(aLambdaS79S0100100_22.j1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0100100_22(FeedbackCommonObserver feedbackCommonObserver, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedbackCommonObserver;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0100100_22(LivePlayerClient livePlayerClient, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePlayerClient;
        this.j1 = j;
    }
}
