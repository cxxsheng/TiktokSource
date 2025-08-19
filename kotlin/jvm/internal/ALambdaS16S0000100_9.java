package kotlin.jvm.internal;

import X.C413970G4y;
import X.C418770GNk;
import X.C916460Zqb;
import android.os.SystemClock;
import androidx.collection.RenamedLruCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS16S0000100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS16S0000100_9 aLambdaS16S0000100_9, Object obj) {
        return Long.valueOf(aLambdaS16S0000100_9.j0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0000100_9(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S0000100_9 aLambdaS16S0000100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("cost", aLambdaS16S0000100_9.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S0000100_9 aLambdaS16S0000100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("cost", aLambdaS16S0000100_9.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS16S0000100_9 aLambdaS16S0000100_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.music(new ALambdaS17S0000100_12(aLambdaS16S0000100_9.j0, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS16S0000100_9 aLambdaS16S0000100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("dur_ms", SystemClock.elapsedRealtime() - aLambdaS16S0000100_9.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS16S0000100_9 aLambdaS16S0000100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("dur_ms", SystemClock.elapsedRealtime() - aLambdaS16S0000100_9.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS16S0000100_9 aLambdaS16S0000100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("template_id", aLambdaS16S0000100_9.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS16S0000100_9 aLambdaS16S0000100_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.music(new ALambdaS17S0000100_12(aLambdaS16S0000100_9.j0, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS16S0000100_9 aLambdaS16S0000100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS16S0000100_9.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S0000100_9 aLambdaS16S0000100_9, Object obj) {
        C916460Zqb model = (C916460Zqb) obj;
        RenamedLruCache<Long, C916460Zqb> renamedLruCache = C413970G4y.LIZ;
        long j = aLambdaS16S0000100_9.j0;
        Intrinsics.checkNotNull(model);
        Intrinsics.checkNotNullParameter(model, "model");
        C413970G4y.LIZ.put(Long.valueOf(j), model);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("vs_preview_preload_success", new HashMap(), "com.ss.android.ugc.aweme.live.vs.VSLivePreloadProcessor", "com.ss.android.ugc.aweme.live.vs.VSLivePreloadProcessor$tryPreloadVSIfNeeded$d$2", "invoke", "(Lcom/ss/android/ugc/aweme/live/vs/VSPreviewPreloadModel;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS16S0000100_9 aLambdaS16S0000100_9, Object obj) {
        C418770GNk postState = (C418770GNk) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C418770GNk.LIZ(postState, null, null, aLambdaS16S0000100_9.j0, null, null, null, null, null, null, null, false, false, false, null, null, false, null, null, null, 0, null, false, 0, 8388603);
    }
}
