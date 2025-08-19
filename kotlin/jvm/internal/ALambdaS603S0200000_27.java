package kotlin.jvm.internal;

import X.C1246130iQK;
import com.bytedance.timon.douyin.netransdetect.NetSensitiveContentCacheSystem;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes21.dex */
public class ALambdaS603S0200000_27 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS603S0200000_27(NetSensitiveContentCacheSystem netSensitiveContentCacheSystem, C1246130iQK c1246130iQK, int i) {
        super(2);
        this.$t = i;
        this.l1 = netSensitiveContentCacheSystem;
        this.l0 = c1246130iQK;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS603S0200000_27 aLambdaS603S0200000_27, Object obj, Object obj2) {
        Integer numValueOf;
        String str = (String) obj;
        String str2 = (String) obj2;
        NetSensitiveContentCacheSystem netSensitiveContentCacheSystem = (NetSensitiveContentCacheSystem) aLambdaS603S0200000_27.l1;
        Pair[] pairArr = new Pair[2];
        C1246130iQK c1246130iQK = (C1246130iQK) aLambdaS603S0200000_27.l0;
        if (c1246130iQK != null) {
            numValueOf = Integer.valueOf(c1246130iQK.LIZ());
        } else {
            numValueOf = null;
        }
        pairArr[0] = TuplesKt.to("apiId", String.valueOf(numValueOf));
        pairArr[1] = TuplesKt.to("uri", str2);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        netSensitiveContentCacheSystem.getClass();
        NetSensitiveContentCacheSystem.LIZIZ("calendar", str, mapMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS603S0200000_27 aLambdaS603S0200000_27, Object obj, Object obj2) {
        Integer numValueOf;
        String str = (String) obj;
        String str2 = (String) obj2;
        NetSensitiveContentCacheSystem netSensitiveContentCacheSystem = (NetSensitiveContentCacheSystem) aLambdaS603S0200000_27.l1;
        Pair[] pairArr = new Pair[2];
        C1246130iQK c1246130iQK = (C1246130iQK) aLambdaS603S0200000_27.l0;
        if (c1246130iQK != null) {
            numValueOf = Integer.valueOf(c1246130iQK.LIZ());
        } else {
            numValueOf = null;
        }
        pairArr[0] = TuplesKt.to("apiId", String.valueOf(numValueOf));
        pairArr[1] = TuplesKt.to("uri", str2);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        netSensitiveContentCacheSystem.getClass();
        NetSensitiveContentCacheSystem.LIZIZ("contact", str, mapMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS603S0200000_27 aLambdaS603S0200000_27, Object obj, Object obj2) {
        Integer numValueOf;
        String str = (String) obj;
        String str2 = (String) obj2;
        NetSensitiveContentCacheSystem netSensitiveContentCacheSystem = (NetSensitiveContentCacheSystem) aLambdaS603S0200000_27.l1;
        Pair[] pairArr = new Pair[2];
        C1246130iQK c1246130iQK = (C1246130iQK) aLambdaS603S0200000_27.l0;
        if (c1246130iQK != null) {
            numValueOf = Integer.valueOf(c1246130iQK.LIZ());
        } else {
            numValueOf = null;
        }
        pairArr[0] = TuplesKt.to("apiId", String.valueOf(numValueOf));
        pairArr[1] = TuplesKt.to("uri", str2);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        netSensitiveContentCacheSystem.getClass();
        NetSensitiveContentCacheSystem.LIZIZ("contact", str, mapMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS603S0200000_27 aLambdaS603S0200000_27, Object obj, Object obj2) {
        Integer numValueOf;
        String str = (String) obj;
        String str2 = (String) obj2;
        NetSensitiveContentCacheSystem netSensitiveContentCacheSystem = (NetSensitiveContentCacheSystem) aLambdaS603S0200000_27.l1;
        Pair[] pairArr = new Pair[2];
        C1246130iQK c1246130iQK = (C1246130iQK) aLambdaS603S0200000_27.l0;
        if (c1246130iQK != null) {
            numValueOf = Integer.valueOf(c1246130iQK.LIZ());
        } else {
            numValueOf = null;
        }
        pairArr[0] = TuplesKt.to("apiId", String.valueOf(numValueOf));
        pairArr[1] = TuplesKt.to("uri", str2);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        netSensitiveContentCacheSystem.getClass();
        NetSensitiveContentCacheSystem.LIZIZ("message", str, mapMapOf);
        return Unit.INSTANCE;
    }
}
