package kotlin.jvm.internal;

import X.C0TF3;
import X.C2132108Gu;
import X.C505580JlR;
import X.C505610JlU;
import X.C505620JlV;
import X.C505700Jld;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.AutoAddVegaHashTagSettings;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes5.dex */
public class ALambdaS3S1301000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1301000_12 aLambdaS3S1301000_12, Object obj) {
        String strLIZLLL;
        String strLIZ;
        C505580JlR c505580JlRLIZIZ;
        C2132108Gu c2132108Gu = (C2132108Gu) obj;
        if (c2132108Gu != null && c2132108Gu.LIZIZ() == 0) {
            C505620JlV c505620JlVLIZ = c2132108Gu.LIZ();
            List<String> listEmptyList = null;
            if (c505620JlVLIZ != null) {
                strLIZLLL = c505620JlVLIZ.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            C505620JlV c505620JlVLIZ2 = c2132108Gu.LIZ();
            if (c505620JlVLIZ2 != null) {
                strLIZ = c505620JlVLIZ2.LIZ();
            } else {
                strLIZ = null;
            }
            C505620JlV c505620JlVLIZ3 = c2132108Gu.LIZ();
            if (c505620JlVLIZ3 != null) {
                c505580JlRLIZIZ = c505620JlVLIZ3.LIZIZ();
            } else {
                c505580JlRLIZIZ = null;
            }
            C505620JlV c505620JlVLIZ4 = c2132108Gu.LIZ();
            if (c505620JlVLIZ4 != null) {
                listEmptyList = c505620JlVLIZ4.LIZJ();
            }
            ((Function3) aLambdaS3S1301000_12.l1).invoke(aLambdaS3S1301000_12.s0, Integer.valueOf(aLambdaS3S1301000_12.i4), new C505610JlU(strLIZLLL, strLIZ, null, null, null, c505580JlRLIZIZ));
            if (AutoAddVegaHashTagSettings.LIZ()) {
                Function2 function2 = (Function2) aLambdaS3S1301000_12.l2;
                Integer numValueOf = Integer.valueOf(aLambdaS3S1301000_12.i4);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                function2.invoke(numValueOf, listEmptyList);
            }
        }
        ((Function1) aLambdaS3S1301000_12.l3).invoke(Integer.valueOf(aLambdaS3S1301000_12.i4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1301000_12 aLambdaS3S1301000_12, Object obj) {
        Throwable th = (Throwable) obj;
        C0TF3 c0tf3 = ((C505700Jld) aLambdaS3S1301000_12.l3).LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS3S1301000_12.s0);
        sb.append(" network error: ");
        sb.append(ObjectExtKt.getStatusCode(-1, th));
        sb.append(",\n ");
        sb.append(th.getStackTrace());
        sb.append(",\n ");
        sb.append(th);
        c0tf3.LIZ(StringBuilderCache.release(sb));
        if (AutoAddVegaHashTagSettings.LIZ()) {
            ((Function2) aLambdaS3S1301000_12.l1).invoke(Integer.valueOf(aLambdaS3S1301000_12.i4), CollectionsKt__CollectionsKt.emptyList());
        }
        ((Function1) aLambdaS3S1301000_12.l2).invoke(Integer.valueOf(aLambdaS3S1301000_12.i4));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S1301000_12(C505700Jld c505700Jld, C505700Jld c505700Jld2, String str, Function2<? super Integer, ? super List<String>, Unit> function2, int i, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = c505700Jld;
        this.s0 = c505700Jld2;
        this.l1 = str;
        this.i4 = function2;
        this.l2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S1301000_12(Function3 function3, Function3<? super String, ? super Integer, ? super C505610JlU, Unit> function32, String str, int i, Function2<? super Integer, ? super List<String>, Unit> function2, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = function3;
        this.s0 = function32;
        this.i4 = str;
        this.l2 = i;
        this.l3 = function2;
    }
}
