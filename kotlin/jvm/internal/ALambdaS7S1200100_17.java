package kotlin.jvm.internal;

import X.C428700Gkj;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingMobUtils;
import com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingResponse;
import com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingUtils;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.HashtagStickerMobUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.AVCheckHashTagResponse;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.restore.HashtagStickerRestoreComponentV2;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes10.dex */
public class ALambdaS7S1200100_17 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S1200100_17 aLambdaS7S1200100_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("module", ((InfiniSaveDraftApi.SaveDraftThrottleModule) aLambdaS7S1200100_17.l2).getModule());
        creativeMobEvent.appendParam(MiPushCommandMessage.KEY_REASON, aLambdaS7S1200100_17.s0);
        creativeMobEvent.appendParam("cost_time", aLambdaS7S1200100_17.j3);
        creativeMobEvent.appendParam((Map<? extends String, ? extends String>) aLambdaS7S1200100_17.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S1200100_17 aLambdaS7S1200100_17, Object obj) {
        int size;
        String strLJJLIIIJLJLI = ((ContentUnderstandingResponse) obj).LJJLIIIJLJLI();
        C428700Gkj c428700Gkj = new C428700Gkj(strLJJLIIIJLJLI, "");
        System.currentTimeMillis();
        Lazy lazy = ContentUnderstandingMobUtils.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS7S1200100_17.j3;
        List list = (List) aLambdaS7S1200100_17.l2;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        ContentUnderstandingMobUtils.LIZ(1, size, jCurrentTimeMillis, "preload");
        ContentUnderstandingUtils contentUnderstandingUtils = ContentUnderstandingUtils.LIZ;
        List<String> list2 = (List) aLambdaS7S1200100_17.l2;
        String str = aLambdaS7S1200100_17.s0;
        ContentUnderstandingUtils.LJFF = list2;
        ContentUnderstandingUtils.LIZJ = str;
        ContentUnderstandingUtils.LJ = strLJJLIIIJLJLI;
        ((CancellableContinuation) aLambdaS7S1200100_17.l1).resume(c428700Gkj, AFLambdaS373S0000000_17.get$arr$(180));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S1200100_17 aLambdaS7S1200100_17, Object obj) {
        AVCheckHashTagResponse aVCheckHashTagResponse = (AVCheckHashTagResponse) obj;
        if (Intrinsics.areEqual(aVCheckHashTagResponse.LIZ(), Boolean.FALSE)) {
            ((HashtagStickerRestoreComponentV2) aLambdaS7S1200100_17.l2).D0();
            ((HashtagStickerRestoreComponentV2) aLambdaS7S1200100_17.l2).t0(aLambdaS7S1200100_17.s0);
        } else {
            ((Function0) aLambdaS7S1200100_17.l1).invoke();
        }
        Lazy lazy = HashtagStickerMobUtils.LIZ;
        HashtagStickerMobUtils.LIZIZ(1, Long.valueOf(System.currentTimeMillis() - aLambdaS7S1200100_17.j3), Integer.valueOf(Intrinsics.areEqual(aVCheckHashTagResponse.LIZ(), Boolean.TRUE) ? 1 : 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS7S1200100_17) (LINE:84017161) kotlin.jvm.internal.ALambdaS7S1200100_17.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS7S1200100_17(InfiniSaveDraftApi.SaveDraftThrottleModule saveDraftThrottleModule, InfiniSaveDraftApi.SaveDraftThrottleModule saveDraftThrottleModule2, String str, long j, Map<String, String> map) {
        Object obj;
        super(1);
        this.$t = map;
        this.l2 = saveDraftThrottleModule;
        this.s0 = saveDraftThrottleModule2;
        this.j3 = str;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS7S1200100_17) (LINE:84082688) kotlin.jvm.internal.ALambdaS7S1200100_17.$t int, block:B:2:0x0000 */
    public ALambdaS7S1200100_17(HashtagStickerRestoreComponentV2 hashtagStickerRestoreComponentV2, HashtagStickerRestoreComponentV2 hashtagStickerRestoreComponentV22, String str, Function0<Unit> function0, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l2 = hashtagStickerRestoreComponentV2;
        this.s0 = hashtagStickerRestoreComponentV22;
        this.l1 = str;
        this.j3 = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS7S1200100_17) (LINE:84148227) kotlin.jvm.internal.ALambdaS7S1200100_17.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS7S1200100_17) (LINE:84148229) kotlin.jvm.internal.ALambdaS7S1200100_17.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS7S1200100_17, kotlin.jvm.internal.Lambda] */
    public ALambdaS7S1200100_17(long j, long j2, List<String> list, String str, CancellableContinuation<? super C428700Gkj> cancellableContinuation) {
        long j3;
        Object obj;
        lambda.$t = cancellableContinuation;
        lambda.j3 = j3;
        lambda.l2 = obj;
        lambda.s0 = list;
        lambda.l1 = str;
        ?? lambda = new Lambda(1);
    }
}
