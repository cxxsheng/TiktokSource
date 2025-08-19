package kotlin.jvm.internal;

import X.C411800FyZ;
import X.C412020Fyv;
import X.C412030Fyw;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.specact.undertake.UnderTakeTaskManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public class ALambdaS141S1000000_9 extends Lambda implements Function2 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1000000_9(String str, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS141S1000000_9 aLambdaS141S1000000_9, Object obj, Object obj2) {
        HashMap<String, String> map = (HashMap) obj;
        ConcurrentHashMap<String, String> concurrentHashMap = (ConcurrentHashMap) obj2;
        if (concurrentHashMap == null) {
            return Boolean.FALSE;
        }
        C412020Fyv c412020FyvLIZ = C412030Fyw.LIZ(aLambdaS141S1000000_9.s0);
        if (c412020FyvLIZ != null) {
            c412020FyvLIZ.LIZIZ(map, concurrentHashMap);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS141S1000000_9 aLambdaS141S1000000_9, Object obj, Object obj2) {
        HashMap<String, String> map = (HashMap) obj;
        ConcurrentHashMap<String, String> concurrentHashMap = (ConcurrentHashMap) obj2;
        if (concurrentHashMap == null) {
            return Boolean.FALSE;
        }
        C412020Fyv c412020FyvLIZ = C412030Fyw.LIZ(aLambdaS141S1000000_9.s0);
        if (c412020FyvLIZ != null) {
            c412020FyvLIZ.LIZIZ(map, concurrentHashMap);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS141S1000000_9 aLambdaS141S1000000_9, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C411800FyZ c411800FyZ = (C411800FyZ) obj2;
        if (zBooleanValue) {
            UnderTakeTaskManager.INSTANCE.addTasK(aLambdaS141S1000000_9.s0, c411800FyZ);
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ask Task info ");
        sb.append(zBooleanValue);
        campaignLogger.d("UnderTakeServiceImpl", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
