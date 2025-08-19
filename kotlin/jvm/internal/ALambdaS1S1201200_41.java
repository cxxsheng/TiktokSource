package kotlin.jvm.internal;

import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.mi.IMSdkModelServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class ALambdaS1S1201200_41 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public long j4;
    public long j5;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1201200_41 aLambdaS1S1201200_41) {
        return ((IMSdkModelServiceImpl) aLambdaS1S1201200_41.l2).LIZ.LJIIIZ().LIZLLL().queryOlderMessageListForClean(aLambdaS1S1201200_41.s0, aLambdaS1S1201200_41.j5, aLambdaS1S1201200_41.j4, aLambdaS1S1201200_41.i3, (int[]) aLambdaS1S1201200_41.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1201200_41 aLambdaS1S1201200_41) {
        IMLogInternal iMLogInternal = ((IMSdkModelServiceImpl) aLambdaS1S1201200_41.l2).LIZ.getIMLogInternal();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryOlderMessageList ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        iMLogInternal.i(StringBuilderCache.release(sb));
        return ((IMSdkModelServiceImpl) aLambdaS1S1201200_41.l2).LIZ.LJIIIZ().LIZLLL().queryOlderMessageList(aLambdaS1S1201200_41.s0, aLambdaS1S1201200_41.j5, aLambdaS1S1201200_41.j4, aLambdaS1S1201200_41.i3, (int[]) aLambdaS1S1201200_41.l1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1201200_41(IMSdkModelServiceImpl iMSdkModelServiceImpl, String str, long j, long j2, int i, int[] iArr, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = iMSdkModelServiceImpl;
        this.s0 = str;
        this.j5 = j;
        this.j4 = j2;
        this.i3 = i;
        this.l1 = iArr;
    }
}
