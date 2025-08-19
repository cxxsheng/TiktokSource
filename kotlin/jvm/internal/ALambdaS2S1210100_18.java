package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.sticker.image.ResourceInfo;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes11.dex */
public class ALambdaS2S1210100_18 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1210100_18 aLambdaS2S1210100_18, Object obj) {
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS2S1210100_18.j4);
        creativeMobEvent.appendParam("retouch_id", (Long) aLambdaS2S1210100_18.l2);
        creativeMobEvent.appendParam("enter_from", aLambdaS2S1210100_18.s0);
        ResourceInfo resourceInfo = (ResourceInfo) aLambdaS2S1210100_18.l1;
        int i2 = 1;
        if (resourceInfo != null && resourceInfo.getZipCache()) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("zip_cache", i);
        ResourceInfo resourceInfo2 = (ResourceInfo) aLambdaS2S1210100_18.l1;
        if (resourceInfo2 == null || !resourceInfo2.getResCache()) {
            i2 = 0;
        }
        creativeMobEvent.appendParam("resource_cache", i2);
        creativeMobEvent.appendParam("ve_build", aLambdaS2S1210100_18.z3 ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:0|2|57|3|(17:20|(1:22)|23|27|(1:29)(1:33)|30|(1:32)(1:36)|37|(1:39)(1:40)|41|(1:43)(1:44)|45|(1:47)|48|(1:50)|55|56)(4:9|64|10|11)|62|24|(1:26)(1:23)|27|(0)(0)|30|(0)(0)|37|(0)(0)|41|(0)(0)|45|(0)|48|(0)|55|56|(2:(0)|(1:59))) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0074, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0075, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r13, "c.s.a.u.ga.ed.eff.fet.ImageTemplateResourceDownload$downloadTemplate$2$1", "inv1", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r12 = X.C0S5E.LIZJ;
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("zip size error ");
        r1.append(r13.getMessage());
        r12.LJ(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0063 A[Catch: Exception -> 0x0074, TryCatch #3 {Exception -> 0x0074, blocks: (B:24:0x0053, B:27:0x005d, B:29:0x0063, B:30:0x0069, B:32:0x006d, B:26:0x0059), top: B:62:0x0053, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006d A[Catch: Exception -> 0x0074, TryCatch #3 {Exception -> 0x0074, blocks: (B:24:0x0053, B:27:0x005d, B:29:0x0063, B:30:0x0069, B:32:0x006d, B:26:0x0059), top: B:62:0x0053, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0091 A[PHI: r11
      0x0091: PHI (r11v2 java.lang.String) = (r11v1 java.lang.String), (r11v4 java.lang.String) binds: [B:35:0x0075, B:31:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e3 A[Catch: Exception -> 0x010d, TryCatch #0 {Exception -> 0x010d, blocks: (B:3:0x000c, B:5:0x0015, B:7:0x001b, B:9:0x0021, B:11:0x003a, B:37:0x0092, B:41:0x00b7, B:45:0x00cf, B:47:0x00e3, B:48:0x00e7, B:50:0x00fc, B:35:0x0075, B:18:0x0049, B:19:0x004c, B:24:0x0053, B:27:0x005d, B:29:0x0063, B:30:0x0069, B:32:0x006d, B:26:0x0059, B:10:0x0036), top: B:57:0x000c, inners: #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fc A[Catch: Exception -> 0x010d, TRY_LEAVE, TryCatch #0 {Exception -> 0x010d, blocks: (B:3:0x000c, B:5:0x0015, B:7:0x001b, B:9:0x0021, B:11:0x003a, B:37:0x0092, B:41:0x00b7, B:45:0x00cf, B:47:0x00e3, B:48:0x00e7, B:50:0x00fc, B:35:0x0075, B:18:0x0049, B:19:0x004c, B:24:0x0053, B:27:0x005d, B:29:0x0063, B:30:0x0069, B:32:0x006d, B:26:0x0059, B:10:0x0036), top: B:57:0x000c, inners: #3, #4 }] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, kotlin.Triple] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS2S1210100_18 r16, java.lang.Object r17) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S1210100_18.invoke$0(kotlin.jvm.internal.ALambdaS2S1210100_18, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:boolean), (r1 I:kotlin.jvm.internal.ALambdaS2S1210100_18) (LINE:100859911) kotlin.jvm.internal.ALambdaS2S1210100_18.z3 boolean, block:B:2:0x0000 */
    public ALambdaS2S1210100_18(String str, String str2, long j, boolean z, Ref.ObjectRef<Triple<String, String, Boolean>> objectRef, CancellableContinuation<? super Triple<String, String, Boolean>> cancellableContinuation) {
        boolean z2;
        super(1);
        this.$t = cancellableContinuation;
        this.s0 = str;
        this.j4 = str2;
        this.z3 = z2;
        this.l2 = z;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1210100_18(long j, Long l, String str, ResourceInfo resourceInfo, boolean z, int i) {
        super(1);
        this.$t = i;
        this.j4 = j;
        this.l2 = l;
        this.s0 = str;
        this.l1 = resourceInfo;
        this.z3 = z;
    }
}
