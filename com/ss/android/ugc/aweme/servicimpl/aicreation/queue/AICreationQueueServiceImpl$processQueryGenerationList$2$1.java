package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GNG;
import X.C416870GGc;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$processQueryGenerationList$2$1", f = "AICreationQueueServiceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 13, 13, 13, 13, 13, 14, 14, 14, 15, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, MotionEventCompat.AXIS_LTRIGGER, MotionEventCompat.AXIS_LTRIGGER, MotionEventCompat.AXIS_LTRIGGER, MotionEventCompat.AXIS_LTRIGGER, MotionEventCompat.AXIS_LTRIGGER, MotionEventCompat.AXIS_LTRIGGER, MotionEventCompat.AXIS_LTRIGGER, MotionEventCompat.AXIS_LTRIGGER, MotionEventCompat.AXIS_LTRIGGER, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, MotionEventCompat.AXIS_GAS, MotionEventCompat.AXIS_GAS, MotionEventCompat.AXIS_GAS, MotionEventCompat.AXIS_GAS, MotionEventCompat.AXIS_GAS, MotionEventCompat.AXIS_GAS, MotionEventCompat.AXIS_GAS, MotionEventCompat.AXIS_GAS, MotionEventCompat.AXIS_GAS, MotionEventCompat.AXIS_GAS, MotionEventCompat.AXIS_GAS, MotionEventCompat.AXIS_BRAKE, MotionEventCompat.AXIS_BRAKE, MotionEventCompat.AXIS_BRAKE, MotionEventCompat.AXIS_BRAKE, MotionEventCompat.AXIS_BRAKE, MotionEventCompat.AXIS_BRAKE, MotionEventCompat.AXIS_BRAKE, MotionEventCompat.AXIS_BRAKE, MotionEventCompat.AXIS_BRAKE, MotionEventCompat.AXIS_BRAKE, MotionEventCompat.AXIS_BRAKE, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, MotionEventCompat.AXIS_TILT, MotionEventCompat.AXIS_TILT, MotionEventCompat.AXIS_TILT, MotionEventCompat.AXIS_TILT, MotionEventCompat.AXIS_TILT, MotionEventCompat.AXIS_TILT, MotionEventCompat.AXIS_TILT, MotionEventCompat.AXIS_TILT, MotionEventCompat.AXIS_TILT, 26, 26, 26, 26, 26, 26, 26, GsonReflectExperiment.GSON_REDEX_CACHE_NEED, GsonReflectExperiment.GSON_REDEX_CACHE_NEED, GsonReflectExperiment.GSON_REDEX_CACHE_NEED, GsonReflectExperiment.GSON_REDEX_CACHE_NEED, GsonReflectExperiment.GSON_REDEX_CACHE_NEED, GsonReflectExperiment.GSON_REDEX_CACHE_NEED, GsonReflectExperiment.GSON_REDEX_CACHE_NEED, 28, 28, 28, 28, 28, 28, 29, 29}, l = {754, 757, 769, 779, 798, 816, 826, 851, 861, 873, 891, 911, 934, 946, 961, 991, 1010, 1013, 1021, 1032, 1051, 1069, 1079, 1100, 1110, 1122, 1140, 1150, 1163, 1192}, m = "invokeSuspend", n = {"resultList", "it", "taskInfo", "id", "mediaList", "picCount", "videoCount", "fileName", "supportUnify", "taskStartTime", "resultList", "it", "taskInfo", "mediaList", "picCount", "videoCount", "supportUnify", "taskStartTime", "resultList", "it", "taskInfo", "id", "mediaList", "multiImageList", "picCount", "videoCount", "supportUnify", "taskStartTime", "aiType", "resultList", "it", "taskInfo", "id", "mediaList", "multiImageList", "picCount", "videoCount", "fileName", "supportUnify", "taskStartTime", "aiType", "index$iv", "resultList", "it", "taskInfo", "id", "mediaList", "multiImageList", "picCount", "videoCount", "fileName", "supportUnify", "taskStartTime", "aiType", "index$iv", "resultList", "it", "taskInfo", "mediaList", "multiImageList", "picCount", "videoCount", "supportUnify", "taskStartTime", "aiType", "resultList", "it", "taskInfo", "mediaList", "multiImageList", "picCount", "videoCount", "fileName", "supportUnify", "taskStartTime", "resultList", "it", "taskInfo", "id", "mediaList", "picCount", "videoCount", "supportUnify", "taskStartTime", "aiType", "resultList", "it", "taskInfo", "id", "mediaList", "picCount", "videoCount", "fileName", "supportUnify", "taskStartTime", "aiType", "index$iv", "resultList", "it", "taskInfo", "mediaList", "picCount", "videoCount", "supportUnify", "taskStartTime", "resultList", "it", "taskInfo", "mediaList", "supportUnify", "taskStartTime", "result", "resultList", "it", "taskInfo", "supportUnify", "taskStartTime", "result", "resultList", "taskInfo", "supportUnify", "taskStartTime", "resultList", "it", "taskInfo", "supportUnify", "taskStartTime", "resultList", "taskInfo", "taskStartTime", "resultList", "resultList", "it", "taskInfo", "id", "mediaList", "picCount", "videoCount", "fileName", "result", "supportUnify", "taskStartTime", "resultList", "it", "taskInfo", "mediaList", "picCount", "videoCount", "result", "supportUnify", "taskStartTime", "resultList", "it", "taskInfo", "id", "mediaList", "multiImageList", "picCount", "videoCount", "result", "supportUnify", "taskStartTime", "aiType", "resultList", "it", "taskInfo", "id", "mediaList", "multiImageList", "picCount", "videoCount", "fileName", "result", "supportUnify", "taskStartTime", "aiType", "index$iv", "resultList", "it", "taskInfo", "id", "mediaList", "multiImageList", "picCount", "videoCount", "fileName", "result", "supportUnify", "taskStartTime", "aiType", "index$iv", "resultList", "it", "taskInfo", "mediaList", "multiImageList", "picCount", "videoCount", "result", "supportUnify", "taskStartTime", "aiType", "resultList", "it", "taskInfo", "mediaList", "multiImageList", "picCount", "videoCount", "fileName", "result", "supportUnify", "taskStartTime", "resultList", "it", "taskInfo", "id", "mediaList", "picCount", "videoCount", "result", "supportUnify", "taskStartTime", "aiType", "resultList", "it", "taskInfo", "id", "mediaList", "picCount", "videoCount", "fileName", "result", "supportUnify", "taskStartTime", "aiType", "index$iv", "resultList", "it", "taskInfo", "mediaList", "picCount", "videoCount", "result", "supportUnify", "taskStartTime", "resultList", "it", "taskInfo", "mediaList", "result", "supportUnify", "taskStartTime", "resultList", "it", "taskInfo", "mediaList", "result", "supportUnify", "taskStartTime", "resultList", "it", "taskInfo", "result", "supportUnify", "taskStartTime", "resultList", "taskInfo"}, s = {"L$0", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$1", "J$0", "L$0", "L$5", "L$6", "L$7", "L$8", "L$9", "I$1", "J$0", "L$0", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$1", "J$0", "I$2", "L$0", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$14", "I$1", "J$0", "I$2", "I$3", "L$0", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$14", "I$1", "J$0", "I$2", "I$3", "L$0", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$1", "J$0", "I$2", "L$0", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$1", "J$0", "L$0", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$1", "J$0", "I$2", "L$0", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$13", "I$1", "J$0", "I$2", "I$3", "L$0", "L$5", "L$6", "L$7", "L$8", "L$9", "I$1", "J$0", "L$0", "L$5", "L$6", "L$7", "I$1", "J$0", "I$2", "L$0", "L$5", "L$6", "I$1", "J$0", "I$2", "L$0", "L$5", "I$1", "J$0", "L$0", "L$5", "L$6", "I$1", "J$0", "L$0", "L$5", "J$0", "L$0", "L$0", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "I$1", "J$0", "L$0", "L$5", "L$6", "L$8", "L$9", "L$10", "L$11", "I$1", "J$0", "L$0", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$13", "I$1", "J$0", "I$2", "L$0", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$15", "L$16", "I$1", "J$0", "I$2", "I$3", "L$0", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "L$15", "L$16", "I$1", "J$0", "I$2", "I$3", "L$0", "L$5", "L$6", "L$8", "L$9", "L$10", "L$11", "L$12", "I$1", "J$0", "I$2", "L$0", "L$5", "L$6", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$1", "J$0", "L$0", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$12", "I$1", "J$0", "I$2", "L$0", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "L$14", "L$15", "I$1", "J$0", "I$2", "I$3", "L$0", "L$5", "L$6", "L$8", "L$9", "L$10", "L$11", "I$1", "J$0", "L$0", "L$5", "L$6", "L$7", "L$8", "I$1", "J$0", "L$0", "L$5", "L$6", "L$8", "L$9", "I$1", "J$0", "L$0", "L$5", "L$6", "L$7", "I$1", "J$0", "L$0", "L$5"})
/* loaded from: classes2.dex */
public final class AICreationQueueServiceImpl$processQueryGenerationList$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<List<AICreationTaskInfo>> $continuation;
    public final /* synthetic */ C0GNG $procedure;
    public final /* synthetic */ List<C416870GGc> $responseList;
    public final /* synthetic */ int $scene;
    public final /* synthetic */ Set<String> $taskIdList;
    public final /* synthetic */ Map<String, AICreationTaskInfo> $taskInfoMap;
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$10;
    public Object L$11;
    public Object L$12;
    public Object L$13;
    public Object L$14;
    public Object L$15;
    public Object L$16;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AICreationQueueServiceImpl$processQueryGenerationList$2$1(List<C416870GGc> list, CancellableContinuation<? super List<AICreationTaskInfo>> cancellableContinuation, Map<String, AICreationTaskInfo> map, Set<String> set, int i, C0GNG c0gng, Continuation<? super AICreationQueueServiceImpl$processQueryGenerationList$2$1> continuation) {
        super(2, continuation);
        this.$responseList = list;
        this.$continuation = cancellableContinuation;
        this.$taskInfoMap = map;
        this.$taskIdList = set;
        this.$scene = i;
        this.$procedure = c0gng;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$processQueryGenerationList$2$1(this.$responseList, this.$continuation, this.$taskInfoMap, this.$taskIdList, this.$scene, this.$procedure, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:646:0x1829, code lost:
    
        r12 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:648:0x0498, code lost:
    
        com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper.LJIIJJI((com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo) r3.element, r14);
        ((com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo) r3.element).setTaskStatus(-1);
        com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper.LJIIL((com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo) r3.element, r20, false, r14, kotlin.coroutines.jvm.internal.Boxing.boxInt(-100016), "task failed, savePath error");
        r6.add(r3.element);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:167:0x0693, B:94:0x0507], limit reached: 680 */
    /* JADX WARN: Path cross not found for [B:32:0x033a, B:34:0x0344], limit reached: 680 */
    /* JADX WARN: Path cross not found for [B:34:0x0344, B:32:0x033a], limit reached: 680 */
    /* JADX WARN: Path cross not found for [B:436:0x13e1, B:437:0x13e3], limit reached: 680 */
    /* JADX WARN: Path cross not found for [B:437:0x13e3, B:436:0x13e1], limit reached: 680 */
    /* JADX WARN: Path cross not found for [B:447:0x1424, B:449:0x142e], limit reached: 680 */
    /* JADX WARN: Path cross not found for [B:449:0x142e, B:447:0x1424], limit reached: 680 */
    /* JADX WARN: Path cross not found for [B:475:0x15a0, B:476:0x15a2], limit reached: 680 */
    /* JADX WARN: Path cross not found for [B:51:0x03f8, B:73:0x0478], limit reached: 680 */
    /* JADX WARN: Path cross not found for [B:73:0x0478, B:51:0x03f8], limit reached: 680 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x02cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0962  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0975  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0a96  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0ae6  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0c02  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0cdb  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0d28 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0d29  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0e35  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0f50  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0f7d  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0f89  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0fa7  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0ffd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0ffe  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x1001  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x1004  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x1022 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x1051  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x10a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:384:0x10a5  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x10bc  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x1116 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x1117  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x117e  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x125b  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x12c0  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x12d8  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x12e7  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x132d  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x1339  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x139f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x13a2  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x13a4  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x13e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x13ee  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x1424  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x143c  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x15b7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x1628 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:488:0x1656  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x16ca  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x16dd  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x17e3  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x181b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x182f  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x192e  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x1948  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x1973 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:544:0x1988  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x19dd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:548:0x19de  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x1a3d  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x1ba5  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x1bef A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:575:0x1bf0  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x1d29  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x1d3c  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x1e3c  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x1e72  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x1e90  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x1ee0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:635:0x1ee1  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x1ee4  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x1f33  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x1f45  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x052d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:672:0x0498 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x049e  */
    /* JADX WARN: Type inference failed for: r0v512, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v123 */
    /* JADX WARN: Type inference failed for: r5v124 */
    /* JADX WARN: Type inference failed for: r5v125 */
    /* JADX WARN: Type inference failed for: r5v52, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v86 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:173:0x0716 -> B:76:0x0498). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:269:0x0a94 -> B:252:0x096f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:270:0x0a96 -> B:252:0x096f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:292:0x0c00 -> B:278:0x0ae0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:293:0x0c02 -> B:278:0x0ae0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:353:0x0f4e -> B:336:0x0e2f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:354:0x0f50 -> B:336:0x0e2f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:414:0x12e5 -> B:423:0x1331). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:418:0x131f -> B:419:0x1320). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:475:0x15a0 -> B:76:0x0498). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x03f1 -> B:76:0x0498). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:512:0x17e1 -> B:495:0x16d7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:513:0x17e3 -> B:495:0x16d7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:622:0x1e3a -> B:605:0x1d36). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:623:0x1e3c -> B:605:0x1d36). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r47) {
        /*
            Method dump skipped, instructions count: 8082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$processQueryGenerationList$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
