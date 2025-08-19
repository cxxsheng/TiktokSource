package kotlin.jvm.internal;

import X.C1EGP;
import X.C1EGT;
import com.bytedance.android.blender.base.core.reload.BlenderReloadUtil;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class ALambdaS3S0601000_49 extends Lambda implements Function1 {
    public final int $t;
    public int i6;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0601000_49 aLambdaS3S0601000_49, Object obj) {
        Map mapLIZ = BlenderReloadUtil.LIZ((Pair) obj, null, (C1EGT) aLambdaS3S0601000_49.l3, (C1EGP) aLambdaS3S0601000_49.l0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) aLambdaS3S0601000_49.l5);
        linkedHashMap.putAll(mapLIZ);
        ((Function1) aLambdaS3S0601000_49.l2).invoke(linkedHashMap);
        BlenderReloadUtil.LIZJ(aLambdaS3S0601000_49.i6 + 1, (List) aLambdaS3S0601000_49.l4, (C1EGP) aLambdaS3S0601000_49.l0, (Function1) aLambdaS3S0601000_49.l2, (Function1) aLambdaS3S0601000_49.l1, linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0601000_49 aLambdaS3S0601000_49, Object obj) {
        Map mapLIZ = BlenderReloadUtil.LIZ(null, (Throwable) obj, (C1EGT) aLambdaS3S0601000_49.l3, (C1EGP) aLambdaS3S0601000_49.l0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) aLambdaS3S0601000_49.l5);
        linkedHashMap.putAll(mapLIZ);
        ((Function1) aLambdaS3S0601000_49.l2).invoke(linkedHashMap);
        BlenderReloadUtil.LIZJ(aLambdaS3S0601000_49.i6 + 1, (List) aLambdaS3S0601000_49.l4, (C1EGP) aLambdaS3S0601000_49.l0, (Function1) aLambdaS3S0601000_49.l2, (Function1) aLambdaS3S0601000_49.l1, linkedHashMap);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S0601000_49(C1EGT c1egt, C1EGT c1egt2, C1EGP c1egp, Function1<? super Map<String, ? extends Object>, Unit> function1, int i, List<C1EGT> list, Function1<? super Throwable, Unit> function12, Map<String, Object> map) {
        super(1);
        this.$t = map;
        this.l3 = c1egt;
        this.l0 = c1egt2;
        this.l2 = c1egp;
        this.i6 = function1;
        this.l4 = i;
        this.l1 = list;
        this.l5 = function12;
    }
}
