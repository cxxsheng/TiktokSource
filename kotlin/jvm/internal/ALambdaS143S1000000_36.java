package kotlin.jvm.internal;

import X.AbstractC1838200xpH;
import X.C1070370dqq;
import com.ss.android.ugc.aweme.im.sdk.group.recommend.NormalGroupRecommendManager;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes31.dex */
public class ALambdaS143S1000000_36 extends Lambda implements Function2 {
    public final int $t;
    public String s0;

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
    public ALambdaS143S1000000_36(String str, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS143S1000000_36 aLambdaS143S1000000_36, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        NormalGroupRecommendManager.LIZ.getClass();
        ((Set) NormalGroupRecommendManager.LIZJ.getValue()).add(aLambdaS143S1000000_36.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS143S1000000_36 aLambdaS143S1000000_36, Object obj, Object obj2) {
        AbstractC1838200xpH callbackStatus = (AbstractC1838200xpH) obj;
        Intrinsics.checkNotNullParameter(callbackStatus, "callbackStatus");
        if (callbackStatus instanceof C1070370dqq) {
            NormalGroupRecommendManager normalGroupRecommendManager = NormalGroupRecommendManager.LIZ;
            String str = aLambdaS143S1000000_36.s0;
            normalGroupRecommendManager.getClass();
            NormalGroupRecommendManager.LJ(str, true);
        }
        return Unit.INSTANCE;
    }
}
