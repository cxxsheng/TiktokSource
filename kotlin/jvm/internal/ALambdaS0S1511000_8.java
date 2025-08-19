package kotlin.jvm.internal;

import X.C0GNG;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AICreationQueueTaskResponse;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class ALambdaS0S1511000_8 extends Lambda implements Function1 {
    public final int $t;
    public int i7;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public boolean z6;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1511000_8 aLambdaS0S1511000_8, Object obj) {
        AICreationQueueServiceImpl.LJIL(aLambdaS0S1511000_8.z6, (C0GNG) aLambdaS0S1511000_8.l3, (Function2) aLambdaS0S1511000_8.l1, aLambdaS0S1511000_8.i7, (Set) aLambdaS0S1511000_8.l4, (Map) aLambdaS0S1511000_8.l5, (Function0) aLambdaS0S1511000_8.l2, true, aLambdaS0S1511000_8.s0, (AICreationQueueTaskResponse) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1511000_8 aLambdaS0S1511000_8, Object obj) {
        AICreationQueueServiceImpl.LJIL(aLambdaS0S1511000_8.z6, (C0GNG) aLambdaS0S1511000_8.l3, (Function2) aLambdaS0S1511000_8.l1, aLambdaS0S1511000_8.i7, (Set) aLambdaS0S1511000_8.l4, (Map) aLambdaS0S1511000_8.l5, (Function0) aLambdaS0S1511000_8.l2, false, aLambdaS0S1511000_8.s0, (AICreationQueueTaskResponse) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1511000_8(String str, String str2, boolean z, C0GNG c0gng, Function2<? super Integer, ? super String, Unit> function2, int i, Set<String> set, Map<String, AICreationTaskInfo> map, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.s0 = str;
        this.z6 = str2;
        this.l3 = z;
        this.l1 = c0gng;
        this.i7 = function2;
        this.l4 = i;
        this.l5 = set;
        this.l2 = map;
    }
}
