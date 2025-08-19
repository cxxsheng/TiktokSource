package kotlin.jvm.internal;

import X.C1640310sg6;
import X.C21078917Ua;
import X.C21236917wy;
import X.C284160AyB;
import com.bytedance.android.live.profit.fansclub.transfer.FansClubApiDataSource;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class ALambdaS5S2200100_43 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S2200100_43 aLambdaS5S2200100_43, Object obj) {
        Throwable th = (Throwable) obj;
        String str = aLambdaS5S2200100_43.s1;
        String str2 = aLambdaS5S2200100_43.s0;
        long j = aLambdaS5S2200100_43.j4;
        Intrinsics.checkNotNull(th);
        String strLIZ = C284160AyB.LIZ(th);
        if (strLIZ == null) {
            strLIZ = "";
        }
        C1640310sg6.LJIILLIIL(C21236917wy.LIZ(th), j, ((FansClubApiDataSource) aLambdaS5S2200100_43.l3).LIZ.LIZJ(), str, str2, strLIZ);
        C21078917Ua c21078917Ua = (C21078917Ua) aLambdaS5S2200100_43.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error ");
        sb.append(th);
        c21078917Ua.LIZLLL(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S2200100_43 aLambdaS5S2200100_43, Object obj) {
        Throwable th = (Throwable) obj;
        String str = aLambdaS5S2200100_43.s1;
        String str2 = aLambdaS5S2200100_43.s0;
        long j = aLambdaS5S2200100_43.j4;
        Intrinsics.checkNotNull(th);
        String strLIZ = C284160AyB.LIZ(th);
        if (strLIZ == null) {
            strLIZ = "";
        }
        C1640310sg6.LJIILLIIL(C21236917wy.LIZ(th), j, ((FansClubApiDataSource) aLambdaS5S2200100_43.l3).LIZ.LIZJ(), str, str2, strLIZ);
        C21078917Ua c21078917Ua = (C21078917Ua) aLambdaS5S2200100_43.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error ");
        sb.append(th);
        c21078917Ua.LIZLLL(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S2200100_43(String str, String str2, long j, FansClubApiDataSource fansClubApiDataSource, C21078917Ua c21078917Ua, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.j4 = j;
        this.l3 = fansClubApiDataSource;
        this.l2 = c21078917Ua;
    }
}
