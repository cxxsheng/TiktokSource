package kotlin.jvm.internal;

import X.C0SGL;
import X.C0SQX;
import X.C0T2Q;
import X.C0T3S;
import X.C0U9W;
import X.C1EHE;
import X.C693630R2o;
import X.C738080SqZ;
import androidx.core.view.MotionEventCompat;
import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LaunchMemoriesListConfig;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.MiniAppShareBgmViewState;
import com.ss.android.ugc.gamora.editor.cutmusic.EditMusicCutState;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS32S0001000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0001000_17(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        MiniAppShareBgmViewState setState = (MiniAppShareBgmViewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.shareBgm, aLambdaS32S0001000_17.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        LaunchMemoriesListConfig memoriesListConfig = (LaunchMemoriesListConfig) obj;
        Intrinsics.checkNotNullParameter(memoriesListConfig, "$this$memoriesListConfig");
        memoriesListConfig.setInitialIndex(aLambdaS32S0001000_17.i0);
        List<Aweme> list = MemoriesDataCenter.LIZ;
        memoriesListConfig.setPlayerConfig(MemoriesDataCenter.LJII);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        EditMusicCutState setState = (EditMusicCutState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.musicWaveData, setState.enterFromLyric, setState.enterFromShareMusic, Integer.valueOf(aLambdaS32S0001000_17.i0), setState.enterFromChooseMusicCut, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C738080SqZ setState = (C738080SqZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C738080SqZ.LIZ(setState, null, null, new UIEvent(Integer.valueOf(aLambdaS32S0001000_17.i0)), 47);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C0SQX setState = (C0SQX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SQX.LIZ(setState, false, 0, aLambdaS32S0001000_17.i0, null, 11);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C0U9W setState = (C0U9W) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9W.LIZ(setState, aLambdaS32S0001000_17.i0, null, null, null, null, null, null, 126);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C0T2Q setState = (C0T2Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T2Q.LIZ(setState, null, null, null, null, null, new C693630R2o(new Pair(Integer.valueOf(aLambdaS32S0001000_17.i0), -1)), null, null, null, null, null, null, null, 8159);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C0T2Q setState = (C0T2Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T2Q.LIZ(setState, null, null, null, null, null, null, Integer.valueOf(aLambdaS32S0001000_17.i0), null, null, null, null, null, null, 8127);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C0T2Q setState = (C0T2Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T2Q.LIZ(setState, null, null, null, null, null, null, null, null, null, new C693630R2o(Integer.valueOf(aLambdaS32S0001000_17.i0)), null, null, null, 7679);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T3S.LIZ(setState, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new C693630R2o(Integer.valueOf(aLambdaS32S0001000_17.i0)), null, null, null, 65011711);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, aLambdaS32S0001000_17.i0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, -1, 98301);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, aLambdaS32S0001000_17.i0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -268435457, 131071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, aLambdaS32S0001000_17.i0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -1073741825, 131071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, aLambdaS32S0001000_17.i0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -262145, 131071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, aLambdaS32S0001000_17.i0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -262145, 131071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, aLambdaS32S0001000_17.i0 ^ 16, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -2, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, aLambdaS32S0001000_17.i0 ^ 16, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -2, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, aLambdaS32S0001000_17.i0 ^ 16, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -2, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS32S0001000_17 aLambdaS32S0001000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, aLambdaS32S0001000_17.i0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -262145, 131071);
    }
}
