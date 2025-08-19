package kotlin.jvm.internal;

import X.InterfaceC717540RyX;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV3;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.navigation.UnifyEditorTopNavigationComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS78S0100100_18 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS78S0100100_18 aLambdaS78S0100100_18) {
        ((UnifyEditorTopNavigationComponent) aLambdaS78S0100100_18.l0).t0().m70(false);
        UnifyEditorTopNavigationComponent unifyEditorTopNavigationComponent = (UnifyEditorTopNavigationComponent) aLambdaS78S0100100_18.l0;
        long j = aLambdaS78S0100100_18.j1;
        unifyEditorTopNavigationComponent.getClass();
        CreativeMonitorExperiment.LJII("tool_performance_crop_apply", new ALambdaS7S0100200_16(SystemClock.elapsedRealtime(), j, unifyEditorTopNavigationComponent, 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS78S0100100_18 aLambdaS78S0100100_18) {
        InterfaceC717540RyX interfaceC717540RyX;
        InfiniPackLivePhotoData livePhotoData;
        LiveData<Boolean> liveDataLIZLLL;
        if (!CreationReviewerExtKt.j(((InfiniLivePhotoComponentV3) aLambdaS78S0100100_18.l0).getCreationData()) && InfiniPackDataReviewerExtKt.LJJJLL(((InfiniLivePhotoComponentV3) aLambdaS78S0100100_18.l0).t0().r5().getData()) && (((interfaceC717540RyX = ((InfiniLivePhotoComponentV3) aLambdaS78S0100100_18.l0).f13412m) == null || (liveDataLIZLLL = interfaceC717540RyX.LIZLLL()) == null || !Intrinsics.areEqual(liveDataLIZLLL.getValue(), Boolean.TRUE)) && (livePhotoData = ((InfiniLivePhotoComponentV3) aLambdaS78S0100100_18.l0).t0().r5().getData().getLivePhotoData()) != null)) {
            long videoDuration = livePhotoData.getVideoDuration() * 1000;
            long j = aLambdaS78S0100100_18.j1;
            if (0 <= j && j < 100001) {
                InfiniLivePhotoComponentV3 infiniLivePhotoComponentV3 = (InfiniLivePhotoComponentV3) aLambdaS78S0100100_18.l0;
                if (infiniLivePhotoComponentV3.n) {
                    infiniLivePhotoComponentV3.n = false;
                    infiniLivePhotoComponentV3.t0().nU0(0L, "onPlayTime", false, false, false);
                }
            }
            long j2 = aLambdaS78S0100100_18.j1;
            if (videoDuration <= j2 && j2 <= 100000 + videoDuration) {
                InfiniLivePhotoComponentV3 infiniLivePhotoComponentV32 = (InfiniLivePhotoComponentV3) aLambdaS78S0100100_18.l0;
                if (!infiniLivePhotoComponentV32.n) {
                    infiniLivePhotoComponentV32.n = true;
                    infiniLivePhotoComponentV32.t0().oS(videoDuration, true, false, false, false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0100100_18(UnifyEditorTopNavigationComponent unifyEditorTopNavigationComponent, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = unifyEditorTopNavigationComponent;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0100100_18(InfiniLivePhotoComponentV3 infiniLivePhotoComponentV3, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniLivePhotoComponentV3;
        this.j1 = j;
    }
}
