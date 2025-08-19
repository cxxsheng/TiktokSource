package kotlin.jvm.internal;

import X.C1947407dF;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.resolution.tips.stall.GameStallSceneStrategy;
import com.bytedance.android.livesdk.chatroom.resolution.tips.stall.VSStallSceneStrategy;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes34.dex */
public class ALambdaS75S1300000_3 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS75S1300000_3 aLambdaS75S1300000_3) {
        long id;
        LiveCoreSDKData.Quality qualityLIZIZ = AudienceVideoResolutionManager.LIZIZ();
        AudienceVideoResolutionManager audienceVideoResolutionManager = AudienceVideoResolutionManager.LIZ;
        String str = aLambdaS75S1300000_3.s0;
        Intrinsics.checkNotNull(str);
        DataCenter dataCenter = ((VSStallSceneStrategy) aLambdaS75S1300000_3.l3).LIZIZ;
        audienceVideoResolutionManager.getClass();
        AudienceVideoResolutionManager.LJJI(dataCenter, str, "stallMonitor_downgrade", false);
        VSStallSceneStrategy vSStallSceneStrategy = (VSStallSceneStrategy) aLambdaS75S1300000_3.l3;
        LiveCoreSDKData.Quality quality = (LiveCoreSDKData.Quality) aLambdaS75S1300000_3.l1;
        Room room = (Room) aLambdaS75S1300000_3.l2;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        vSStallSceneStrategy.getClass();
        C1947407dF.LIZ(qualityLIZIZ, quality, id);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS75S1300000_3 aLambdaS75S1300000_3) {
        long id;
        LiveCoreSDKData.Quality qualityLIZIZ = AudienceVideoResolutionManager.LIZIZ();
        AudienceVideoResolutionManager audienceVideoResolutionManager = AudienceVideoResolutionManager.LIZ;
        String str = aLambdaS75S1300000_3.s0;
        Intrinsics.checkNotNull(str);
        GameStallSceneStrategy gameStallSceneStrategy = (GameStallSceneStrategy) aLambdaS75S1300000_3.l3;
        DataCenter dataCenter = gameStallSceneStrategy.LIZIZ;
        boolean zLIZIZ = gameStallSceneStrategy.LIZJ.LIZIZ();
        audienceVideoResolutionManager.getClass();
        AudienceVideoResolutionManager.LJJI(dataCenter, str, "stallMonitor_downgrade", zLIZIZ);
        String str2 = aLambdaS75S1300000_3.s0;
        Intrinsics.checkNotNull(str2);
        AudienceVideoResolutionManager.LJIJ(str2, qualityLIZIZ, "stallMonitor_downgrade", "manual", "manual");
        GameStallSceneStrategy gameStallSceneStrategy2 = (GameStallSceneStrategy) aLambdaS75S1300000_3.l3;
        LiveCoreSDKData.Quality quality = (LiveCoreSDKData.Quality) aLambdaS75S1300000_3.l1;
        Room room = (Room) aLambdaS75S1300000_3.l2;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        gameStallSceneStrategy2.getClass();
        C1947407dF.LIZ(qualityLIZIZ, quality, id);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S1300000_3(String str, GameStallSceneStrategy gameStallSceneStrategy, LiveCoreSDKData.Quality quality, Room room, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = gameStallSceneStrategy;
        this.l1 = quality;
        this.l2 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S1300000_3(String str, VSStallSceneStrategy vSStallSceneStrategy, LiveCoreSDKData.Quality quality, Room room, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = vSStallSceneStrategy;
        this.l1 = quality;
        this.l2 = room;
    }
}
