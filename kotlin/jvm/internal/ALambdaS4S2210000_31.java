package kotlin.jvm.internal;

import X.C1526890pjA;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.sdk.xbridge.cn.utils.UGLogger;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class ALambdaS4S2210000_31 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS4S2210000_31 aLambdaS4S2210000_31) {
        Forest forest = (Forest) aLambdaS4S2210000_31.l2;
        String str = aLambdaS4S2210000_31.s0;
        RequestParams requestParams = ((C1526890pjA) aLambdaS4S2210000_31.l3).LIZLLL;
        forest.preload(str, requestParams, aLambdaS4S2210000_31.z4, aLambdaS4S2210000_31.s1, requestParams.LJIIJ, AFLambdaS389S0000000_31.get$arr$(27));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S2210000_31 aLambdaS4S2210000_31) throws JSONException {
        String strLJI;
        if (aLambdaS4S2210000_31.z4) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            String str = aLambdaS4S2210000_31.s0;
            hybridLogger.getClass();
            strLJI = HybridLogger.LJI(str);
        } else {
            strLJI = aLambdaS4S2210000_31.s0;
        }
        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
        String str2 = aLambdaS4S2210000_31.s1;
        Map map = (Map) aLambdaS4S2210000_31.l3;
        LoggerContext loggerContext = (LoggerContext) aLambdaS4S2210000_31.l2;
        hybridLogger2.getClass();
        String strLJFF = HybridLogger.LJFF(str2, map, loggerContext);
        UGLogger.INSTANCE.getClass();
        UGLogger.LIZ.d(strLJI, strLJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S2210000_31 aLambdaS4S2210000_31) throws JSONException {
        String strLJI;
        if (aLambdaS4S2210000_31.z4) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            String str = aLambdaS4S2210000_31.s0;
            hybridLogger.getClass();
            strLJI = HybridLogger.LJI(str);
        } else {
            strLJI = aLambdaS4S2210000_31.s0;
        }
        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
        String str2 = aLambdaS4S2210000_31.s1;
        Map map = (Map) aLambdaS4S2210000_31.l3;
        LoggerContext loggerContext = (LoggerContext) aLambdaS4S2210000_31.l2;
        hybridLogger2.getClass();
        String strLJFF = HybridLogger.LJFF(str2, map, loggerContext);
        UGLogger.INSTANCE.getClass();
        UGLogger.LIZ.e(strLJI, strLJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S2210000_31 aLambdaS4S2210000_31) throws JSONException {
        String strLJI;
        if (aLambdaS4S2210000_31.z4) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            String str = aLambdaS4S2210000_31.s0;
            hybridLogger.getClass();
            strLJI = HybridLogger.LJI(str);
        } else {
            strLJI = aLambdaS4S2210000_31.s0;
        }
        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
        String str2 = aLambdaS4S2210000_31.s1;
        Map map = (Map) aLambdaS4S2210000_31.l3;
        LoggerContext loggerContext = (LoggerContext) aLambdaS4S2210000_31.l2;
        hybridLogger2.getClass();
        String strLJFF = HybridLogger.LJFF(str2, map, loggerContext);
        UGLogger.INSTANCE.getClass();
        UGLogger.LIZ.i(strLJI, strLJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS4S2210000_31 aLambdaS4S2210000_31) throws JSONException {
        String strLJI;
        if (aLambdaS4S2210000_31.z4) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            String str = aLambdaS4S2210000_31.s0;
            hybridLogger.getClass();
            strLJI = HybridLogger.LJI(str);
        } else {
            strLJI = aLambdaS4S2210000_31.s0;
        }
        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
        String str2 = aLambdaS4S2210000_31.s1;
        Map map = (Map) aLambdaS4S2210000_31.l3;
        LoggerContext loggerContext = (LoggerContext) aLambdaS4S2210000_31.l2;
        hybridLogger2.getClass();
        String strLJFF = HybridLogger.LJFF(str2, map, loggerContext);
        UGLogger.INSTANCE.getClass();
        UGLogger.LIZ.w(strLJI, strLJFF);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2210000_31(Forest forest, String str, C1526890pjA c1526890pjA, boolean z, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = forest;
        this.s0 = str;
        this.l3 = c1526890pjA;
        this.z4 = z;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S2210000_31(boolean z, boolean z2, String str, String str2, Map<String, ? extends Object> map, LoggerContext loggerContext) {
        super(0);
        this.$t = loggerContext;
        this.z4 = z;
        this.s0 = z2;
        this.s1 = str;
        this.l3 = str2;
        this.l2 = map;
    }
}
