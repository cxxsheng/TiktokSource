package kotlin.jvm.internal;

import com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AddictionHighRiskManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class ALambdaS22S1001000_28 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S1001000_28 aLambdaS22S1001000_28) {
        List list = (List) ((LinkedHashMap) AirCompressManager.LJIILIIL).get(aLambdaS22S1001000_28.s0);
        if (list != null) {
            int i = aLambdaS22S1001000_28.i1;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((IAirCompressListener) it.next()).LIZ(i);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S1001000_28 aLambdaS22S1001000_28) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【时间锁变更感知】UID变更, lastUid:");
        sb.append(AddictionHighRiskManager.LJFF);
        sb.append(", lastTimeLockValue:");
        sb.append(AddictionHighRiskManager.LJI);
        sb.append(", curUserId:");
        sb.append(aLambdaS22S1001000_28.s0);
        sb.append(", currentValue:");
        sb.append(aLambdaS22S1001000_28.i1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S1001000_28 aLambdaS22S1001000_28) {
        Iterator it;
        Map map = (Map) ((ConcurrentHashMap) AirCompressManager.LJIILJJIL).get(aLambdaS22S1001000_28.s0);
        if (map != null && (it = map.entrySet().iterator()) != null) {
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("还原完成, downloadBtnTextUpdate ");
                sb.append(entry);
                GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
                ((IAirCompressListener) entry.getValue()).LIZ(aLambdaS22S1001000_28.i1);
                it.remove();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S1001000_28(String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }
}
