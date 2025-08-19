package kotlin.jvm.internal;

import X.C1882940yzR;
import X.C21237017wz;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteMobUtils;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionFailType;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteNetworkState;
import com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class ALambdaS0S0401100_8 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public long j5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0401100_8 aLambdaS0S0401100_8, Object obj) {
        Throwable th = (Throwable) obj;
        boolean z = th instanceof Exception;
        ((RecentDeleteViewModel) aLambdaS0S0401100_8.l3).f.setValue(RecentDeleteNetworkState.Error);
        ToolsLogUtil.e(C1882940yzR.LIZIZ, "request recycle/action failed");
        ((Function2) aLambdaS0S0401100_8.l2).invoke(Integer.valueOf(aLambdaS0S0401100_8.i4), Integer.valueOf(RecentDeleteActionFailType.FULLY_FAIL.getValue()));
        ((Function2) aLambdaS0S0401100_8.l0).invoke(Integer.valueOf(aLambdaS0S0401100_8.i4), Boolean.FALSE);
        Lazy lazy = RecentDeleteMobUtils.LIZ;
        long j = aLambdaS0S0401100_8.j5;
        List list = (List) aLambdaS0S0401100_8.l1;
        int i = aLambdaS0S0401100_8.i4;
        Integer numValueOf = null;
        if (z && th != null) {
            numValueOf = Integer.valueOf(C21237017wz.LIZ(th));
        }
        RecentDeleteMobUtils.LJFF(j, list, i, 0, "collection", numValueOf, th.getMessage());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS0S0401100_8 r9, java.lang.Object r10) {
        /*
            com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionResponse r10 = (com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionResponse) r10
            java.util.List r4 = r10.LJJLIIIJLJLI()
            java.lang.Object r0 = r9.l1
            java.util.List r0 = (java.util.List) r0
            r6 = 0
            if (r0 == 0) goto Laf
            int r3 = r0.size()
        L11:
            java.lang.Object r2 = r9.l3
            com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel r2 = (com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel) r2
            java.lang.Object r1 = r9.l1
            java.util.List r1 = (java.util.List) r1
            int r0 = r9.i4
            r2.Zk1(r0, r1, r4)
            java.lang.Object r2 = r9.l3
            com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel r2 = (com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel) r2
            r2.getClass()
            r1 = 1
            if (r4 == 0) goto L3d
            boolean r0 = r4.isEmpty()
            if (r0 != r1) goto L3d
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r2 = r2.g
            com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteManagementMode r0 = com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteManagementMode.PREVIEW
            int r0 = r0.getMode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.setValue(r0)
        L3d:
            if (r3 <= 0) goto L90
            if (r4 == 0) goto L47
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L90
        L47:
            com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionFailType r0 = com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionFailType.SUCCESS
            int r6 = r0.getValue()
        L4d:
            r4 = r6
            r6 = 1
        L4f:
            java.lang.Object r3 = r9.l2
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            int r0 = r9.i4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r3.invoke(r2, r0)
            java.lang.Object r3 = r9.l0
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            int r0 = r9.i4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.invoke(r2, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteMobUtils.LIZ
            long r2 = r9.j5
            java.lang.Object r4 = r9.l1
            java.util.List r4 = (java.util.List) r4
            int r5 = r9.i4
            java.lang.String r7 = "collection"
            r9 = 0
            if (r6 != r1) goto L85
            r8 = r9
        L7f:
            com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteMobUtils.LJFF(r2, r4, r5, r6, r7, r8, r9)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L85:
            int r0 = r10.status_code
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            if (r6 == r1) goto L7f
            java.lang.String r9 = r10.message
            goto L7f
        L90:
            boolean r0 = X.C1748690vUu.LIZIZ(r4)
            if (r0 == 0) goto La0
            if (r3 <= r1) goto La0
            com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionFailType r0 = com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionFailType.PARTLY_FAIL
            int r4 = r0.getValue()
            r6 = 2
            goto L4f
        La0:
            if (r4 == 0) goto L4d
            int r0 = r4.size()
            if (r0 != r3) goto L4d
            com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionFailType r0 = com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionFailType.FULLY_FAIL
            int r4 = r0.getValue()
            goto L4f
        Laf:
            r3 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S0401100_8.invoke$0(kotlin.jvm.internal.ALambdaS0S0401100_8, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0000: IPUT (r10 I:int), (r2 I:kotlin.jvm.internal.ALambdaS0S0401100_8) (LINE:117637120) kotlin.jvm.internal.ALambdaS0S0401100_8.$t int, block:B:2:0x0000 */
    public ALambdaS0S0401100_8(List list, List<String> list2, RecentDeleteViewModel recentDeleteViewModel, int i, Function2<? super Integer, ? super Integer, Unit> function2, Function2<? super Integer, ? super Boolean, Unit> function22, long j) {
        int i2;
        super(1);
        this.$t = i2;
        this.l1 = list;
        this.l3 = list2;
        this.i4 = recentDeleteViewModel;
        this.l2 = i;
        this.l0 = function2;
        this.j5 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x000d: IPUT (r9 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0401100_8) (LINE:117702669) kotlin.jvm.internal.ALambdaS0S0401100_8.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S0401100_8(RecentDeleteViewModel recentDeleteViewModel, RecentDeleteViewModel recentDeleteViewModel2, Function2<? super Integer, ? super Integer, Unit> function2, int i, Function2<? super Integer, ? super Boolean, Unit> function22, long j, List<String> list) {
        Object obj;
        super(1);
        this.$t = list;
        this.l3 = recentDeleteViewModel;
        this.l2 = recentDeleteViewModel2;
        this.i4 = function2;
        this.l0 = i;
        this.j5 = function22;
        this.l1 = obj;
    }
}
