package kotlin.jvm.internal;

import X.C1501120p3b;
import X.C1747680vTH;
import X.C970260bFN;
import android.util.LruCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.streak.pet.cache.PetInviteCache;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public class ALambdaS5S0201100_31 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public long j3;
    public Object l0;
    public Object l1;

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
    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Pair] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0201100_31 aLambdaS5S0201100_31, Object obj) {
        ((Boolean) obj).booleanValue();
        LruCache<Long, C1501120p3b> lruCache = PetInviteCache.LIZ;
        JsonObject jsonObjectLIZJ = PetInviteCache.LIZJ(aLambdaS5S0201100_31.j3);
        if (jsonObjectLIZJ != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS5S0201100_31.l1;
            int i = aLambdaS5S0201100_31.i2;
            Function3 function3 = (Function3) aLambdaS5S0201100_31.l0;
            ?? LJFF = C1747680vTH.LJFF(i, jsonObjectLIZJ);
            objectRef.element = LJFF;
            function3.invoke(LJFF.getFirst(), ((Pair) objectRef.element).getSecond(), Boolean.TRUE);
        } else {
            ((Function3) aLambdaS5S0201100_31.l0).invoke(null, null, Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Pair] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0201100_31 aLambdaS5S0201100_31, Object obj) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LJFF = C1747680vTH.LJFF(aLambdaS5S0201100_31.i2, (JsonObject) obj);
        objectRef.element = LJFF;
        if (LJFF.getFirst() != null && ((Pair) objectRef.element).getSecond() != null) {
            ((Function3) aLambdaS5S0201100_31.l0).invoke(((Pair) objectRef.element).getFirst(), ((Pair) objectRef.element).getSecond(), Boolean.FALSE);
        } else {
            LruCache<Long, C1501120p3b> lruCache = PetInviteCache.LIZ;
            C970260bFN dataContext = (C970260bFN) aLambdaS5S0201100_31.l1;
            ALambdaS5S0201100_31 aLambdaS5S0201100_312 = new ALambdaS5S0201100_31(aLambdaS5S0201100_31.j3, (long) objectRef, (Ref.ObjectRef<Pair<String, String>>) aLambdaS5S0201100_31.i2, (int) aLambdaS5S0201100_31.l0, (Function3<? super String, ? super String, ? super Boolean, Unit>) 0);
            Intrinsics.checkNotNullParameter(dataContext, "dataContext");
            PetInviteCache.LIZ(dataContext, PetInviteCache.LIZIZ(dataContext), "client force update", aLambdaS5S0201100_312);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS5S0201100_31) (LINE:84017152) kotlin.jvm.internal.ALambdaS5S0201100_31.$t int, block:B:2:0x0000 */
    public ALambdaS5S0201100_31(int i, int i2, C970260bFN c970260bFN, Function3<? super String, ? super String, ? super Boolean, Unit> function3, long j) {
        int i3;
        super(1);
        this.$t = i3;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = c970260bFN;
        this.j3 = function3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS5S0201100_31) (LINE:84082691) kotlin.jvm.internal.ALambdaS5S0201100_31.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS5S0201100_31) (LINE:84082693) kotlin.jvm.internal.ALambdaS5S0201100_31.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS5S0201100_31, kotlin.jvm.internal.Lambda] */
    public ALambdaS5S0201100_31(long j, long j2, Ref.ObjectRef<Pair<String, String>> objectRef, int i, Function3<? super String, ? super String, ? super Boolean, Unit> function3) {
        long j3;
        Object obj;
        lambda.$t = function3;
        lambda.j3 = j3;
        lambda.l1 = obj;
        lambda.i2 = objectRef;
        lambda.l0 = i;
        ?? lambda = new Lambda(1);
    }
}
