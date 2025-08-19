package kotlin.jvm.internal;

import X.C2274291DtI;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes24.dex */
public class ALambdaS78S0200100_29 extends Lambda implements Function2 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS78S0200100_29 aLambdaS78S0200100_29, Object obj, Object obj2) {
        String msg = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((NewCoverTextRootComponent) aLambdaS78S0200100_29.l1).O0(iIntValue, aLambdaS78S0200100_29.j2, ((Effect) aLambdaS78S0200100_29.l0).getEffect_id(), msg);
        CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF((NewCoverTextRootComponent) aLambdaS78S0200100_29.l1), "AI生成贴纸加载失败");
        ((NewCoverTextRootComponent) aLambdaS78S0200100_29.l1).s0((Effect) aLambdaS78S0200100_29.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS78S0200100_29 aLambdaS78S0200100_29, Object obj, Object obj2) {
        String msg = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((NewCoverTextRootComponent) aLambdaS78S0200100_29.l1).O0(iIntValue, aLambdaS78S0200100_29.j2, ((Effect) aLambdaS78S0200100_29.l0).getEffect_id(), msg);
        ((NewCoverTextRootComponent) aLambdaS78S0200100_29.l1).s0((Effect) aLambdaS78S0200100_29.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0200100_29(NewCoverTextRootComponent newCoverTextRootComponent, Effect effect, long j, int i) {
        super(2);
        this.$t = i;
        this.l1 = newCoverTextRootComponent;
        this.l0 = effect;
        this.j2 = j;
    }
}
