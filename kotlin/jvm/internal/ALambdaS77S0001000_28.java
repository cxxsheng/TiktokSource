package kotlin.jvm.internal;

import X.C1316930kGW;
import X.C1318070kIM;
import X.C1318080kIN;
import X.C1318310kIk;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AddictionHighRiskManager;
import kotlin.jvm.functions.Function2;

/* loaded from: classes22.dex */
public class ALambdaS77S0001000_28 extends Lambda implements Function2 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0001000_28(int i, int i2) {
        super(2);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS77S0001000_28 aLambdaS77S0001000_28, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        C1318080kIN rule = (C1318080kIN) obj2;
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (!rule.LJIIIIZZ()) {
            String str = AddictionHighRiskManager.LJFF;
            if (!AddictionHighRiskManager.Companion.LIZIZ(rule)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("block_mask-remind_type=");
                sb.append(aLambdaS77S0001000_28.i0);
                sb.append('-');
                sb.append(iIntValue);
                return new C1318310kIk(aLambdaS77S0001000_28.i0, iIntValue, StringBuilderCache.release(sb), rule.LIZIZ(), rule.LJII(), rule.LIZLLL(), rule.LJI(), rule.LIZJ(), rule.LJFF());
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("【阻断蒙层】配置无效 idx=");
        sb2.append(iIntValue);
        sb2.append(", rule=");
        sb2.append(rule);
        C1316930kGW.LJ(StringBuilderCache.release(sb2));
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS77S0001000_28 aLambdaS77S0001000_28, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        C1318070kIM rule = (C1318070kIM) obj2;
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (!rule.LJIIIZ()) {
            String str = AddictionHighRiskManager.LJFF;
            if (!AddictionHighRiskManager.Companion.LIZIZ(rule)) {
                if (rule.LJFF() > 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("【阻断蒙层管控】当前客户端版本只接受小于等于v");
                    sb.append(1);
                    sb.append("阻断策略, 配置无效 idx=");
                    sb.append(iIntValue);
                    sb.append(", rule=");
                    sb.append(rule);
                    C1316930kGW.LJ(StringBuilderCache.release(sb));
                    return null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("block_mask-remind_type=");
                sb2.append(aLambdaS77S0001000_28.i0);
                sb2.append('-');
                sb2.append(iIntValue);
                return new C1318310kIk(aLambdaS77S0001000_28.i0, iIntValue, StringBuilderCache.release(sb2), rule.LIZIZ(), rule.LJIIIIZZ(), rule.LIZLLL(), rule.LJII(), rule.LIZJ(), rule.LJI());
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("【阻断蒙层】配置无效 idx=");
        sb3.append(iIntValue);
        sb3.append(", rule=");
        sb3.append(rule);
        C1316930kGW.LJ(StringBuilderCache.release(sb3));
        return null;
    }
}
