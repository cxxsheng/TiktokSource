package kotlin.jvm.internal;

import X.C503050JhM;
import X.C766860Tvt;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.NLETrackEditorRuntimeImpl;
import com.ss.android.ugc.gamora.editor.next.task.TaskNavigator;
import io.reactivex.ObservableEmitter;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class ALambdaS14S0300100_18 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S0300100_18 aLambdaS14S0300100_18, Object obj) {
        C503050JhM c503050JhM = (C503050JhM) obj;
        NLETrackEditorRuntimeImpl nLETrackEditorRuntimeImpl = (NLETrackEditorRuntimeImpl) aLambdaS14S0300100_18.l2;
        C766860Tvt c766860Tvt = nLETrackEditorRuntimeImpl.LJIIIIZZ;
        Bitmap bitmap = c503050JhM.LIZ;
        Pair pair = TuplesKt.to(((Pair) aLambdaS14S0300100_18.l1).getFirst(), ((Pair) aLambdaS14S0300100_18.l1).getSecond());
        long j = aLambdaS14S0300100_18.j3;
        c766860Tvt.getClass();
        nLETrackEditorRuntimeImpl.LJIIIIZZ = new C766860Tvt(bitmap, pair, j);
        ((ObservableEmitter) aLambdaS14S0300100_18.l0).onNext(c503050JhM);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S0300100_18 aLambdaS14S0300100_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", SystemClock.elapsedRealtime() - aLambdaS14S0300100_18.j3);
        if (((Ref.BooleanRef) aLambdaS14S0300100_18.l1).element) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_success", str);
        creativeMobEvent.appendParam("error_reason", (String) ((Ref.ObjectRef) aLambdaS14S0300100_18.l0).element);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((TaskNavigator) aLambdaS14S0300100_18.l2).LIZIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS14S0300100_18) (LINE:84017155) kotlin.jvm.internal.ALambdaS14S0300100_18.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS14S0300100_18) (LINE:84017157) kotlin.jvm.internal.ALambdaS14S0300100_18.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS14S0300100_18, kotlin.jvm.internal.Lambda] */
    public ALambdaS14S0300100_18(long j, long j2, Ref.BooleanRef booleanRef, Ref.ObjectRef<String> objectRef, TaskNavigator taskNavigator) {
        long j3;
        Object obj;
        lambda.$t = taskNavigator;
        lambda.j3 = j3;
        lambda.l1 = obj;
        lambda.l0 = booleanRef;
        lambda.l2 = objectRef;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS14S0300100_18) (LINE:84082697) kotlin.jvm.internal.ALambdaS14S0300100_18.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS14S0300100_18(NLETrackEditorRuntimeImpl nLETrackEditorRuntimeImpl, NLETrackEditorRuntimeImpl nLETrackEditorRuntimeImpl2, Pair<Integer, Integer> pair, long j, ObservableEmitter<C503050JhM> observableEmitter) {
        Object obj;
        super(1);
        this.$t = observableEmitter;
        this.l2 = nLETrackEditorRuntimeImpl;
        this.l1 = nLETrackEditorRuntimeImpl2;
        this.j3 = pair;
        this.l0 = obj;
    }
}
