package kotlin.jvm.internal;

import X.C1690690tzM;
import android.view.ViewGroup;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes15.dex */
public class ALambdaS31S0010000_21 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0010000_21(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S0010000_21 aLambdaS31S0010000_21, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setClipToPadding(aLambdaS31S0010000_21.z0);
        it.setClipChildren(aLambdaS31S0010000_21.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S0010000_21 aLambdaS31S0010000_21, Object obj) {
        DetailFeedRouter detailFeedRouter;
        SmartRoute it = (SmartRoute) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof DetailFeedRouter) && (detailFeedRouter = (DetailFeedRouter) it) != null && aLambdaS31S0010000_21.z0) {
            detailFeedRouter.continuePlay(C1690690tzM.LIZJ(), -1L);
        }
        return Unit.INSTANCE;
    }
}
