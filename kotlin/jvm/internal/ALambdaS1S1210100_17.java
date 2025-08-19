package kotlin.jvm.internal;

import X.C0S5E;
import X.C0S6S;
import X.C0SYZ;
import X.C0U8U;
import X.C1G59;
import X.C2259911DQs;
import X.InterfaceC1879520ytv;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMonitorHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes10.dex */
public class ALambdaS1S1210100_17 extends Lambda implements Function1 {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [F, T] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1210100_17 aLambdaS1S1210100_17, Object obj) {
        boolean z;
        C0SYZ it = (C0SYZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS1S1210100_17.j4;
        C0S5E c0s5e = C0S5E.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[loadTemplateResource:downloadTemplateResources] end ======>, cost = ");
        sb.append(jCurrentTimeMillis);
        sb.append(", isBuildIn = ");
        sb.append(aLambdaS1S1210100_17.z3);
        c0s5e.LIZ(StringBuilderCache.release(sb));
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS1S1210100_17.l2;
        ?? r0 = it.LIZ;
        objectRef.element = r0;
        Boolean bool = (Boolean) it.LIZIZ;
        Integer num = (Integer) it.LIZJ;
        String str = aLambdaS1S1210100_17.s0;
        Map map = (Map) r0;
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        Intrinsics.checkNotNull(bool);
        C0U8U.LJ(jCurrentTimeMillis, str, !z, bool.booleanValue(), num);
        if (((CancellableContinuation) aLambdaS1S1210100_17.l1).isActive()) {
            CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS1S1210100_17.l1;
            Pair pair = new Pair(((Ref.ObjectRef) aLambdaS1S1210100_17.l2).element, bool);
            Result.m1866constructorimpl(pair);
            cancellableContinuation.resumeWith(pair);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1210100_17 aLambdaS1S1210100_17, Object obj) {
        if (!FileUtils.LIZJ(aLambdaS1S1210100_17.s0)) {
            InterfaceC1879520ytv interfaceC1879520ytv = (InterfaceC1879520ytv) aLambdaS1S1210100_17.l2;
            if (interfaceC1879520ytv != null) {
                interfaceC1879520ytv.LIZIZ((AVMusic) aLambdaS1S1210100_17.l1, false);
            }
            StickPointMonitorHelper.LIZLLL(false, (AVMusic) aLambdaS1S1210100_17.l1, null);
            C1G59.LJI(C0S6S.LIZIZ, "downloadMusicFile error musicPath is exist");
        } else {
            if (!aLambdaS1S1210100_17.z3) {
                ((AVMusic) aLambdaS1S1210100_17.l1).path = aLambdaS1S1210100_17.s0;
            }
            InterfaceC1879520ytv interfaceC1879520ytv2 = (InterfaceC1879520ytv) aLambdaS1S1210100_17.l2;
            if (interfaceC1879520ytv2 != null) {
                interfaceC1879520ytv2.LIZIZ((AVMusic) aLambdaS1S1210100_17.l1, true);
            }
            StickPointMonitorHelper.LIZLLL(true, (AVMusic) aLambdaS1S1210100_17.l1, null);
            C1G59.LJIILIIL(C0S6S.LIZIZ, "downloadMusicFile success");
            String musicId = ((AVMusic) aLambdaS1S1210100_17.l1).getMusicId();
            Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
            UrlModel playUrl = ((AVMusic) aLambdaS1S1210100_17.l1).playUrl;
            Intrinsics.checkNotNullExpressionValue(playUrl, "playUrl");
            StickPointMobUtilsKt.LIZ(musicId, String.valueOf(C2259911DQs.LIZJ(playUrl)), false, System.currentTimeMillis() - aLambdaS1S1210100_17.j4, true, false, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS1S1210100_17) (LINE:100859907) kotlin.jvm.internal.ALambdaS1S1210100_17.j4 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:boolean), (r1 I:kotlin.jvm.internal.ALambdaS1S1210100_17) (LINE:100859909) kotlin.jvm.internal.ALambdaS1S1210100_17.z3 boolean, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS1S1210100_17, kotlin.jvm.internal.Lambda] */
    public ALambdaS1S1210100_17(long j, long j2, boolean z, Ref.ObjectRef<Map<String, String>> objectRef, String str, CancellableContinuation<? super Pair<? extends Map<String, String>, Boolean>> cancellableContinuation) {
        long j3;
        boolean z2;
        lambda.$t = cancellableContinuation;
        lambda.j4 = j3;
        lambda.z3 = z2;
        lambda.l2 = z;
        lambda.s0 = objectRef;
        lambda.l1 = str;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1210100_17(String str, InterfaceC1879520ytv interfaceC1879520ytv, AVMusic aVMusic, boolean z, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = interfaceC1879520ytv;
        this.l1 = aVMusic;
        this.z3 = z;
        this.j4 = j;
    }
}
