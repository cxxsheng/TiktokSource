package kotlin.jvm.internal;

import X.C988403mx;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes12.dex */
public class ALambdaS55S0301000_1 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS55S0301000_1 aLambdaS55S0301000_1) throws Throwable {
        ((Ref.IntRef) aLambdaS55S0301000_1.l1).element = 0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Activity) aLambdaS55S0301000_1.l0), aLambdaS55S0301000_1.i3, (ViewGroup) aLambdaS55S0301000_1.l2, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS55S0301000_1 aLambdaS55S0301000_1) {
        ((Function0) aLambdaS55S0301000_1.l0).invoke();
        ((C988403mx) aLambdaS55S0301000_1.l2).d = CollectionsKt___CollectionsKt.toList((List) aLambdaS55S0301000_1.l1);
        C988403mx c988403mx = (C988403mx) aLambdaS55S0301000_1.l2;
        c988403mx.h = aLambdaS55S0301000_1.i3;
        c988403mx.g = ((List) aLambdaS55S0301000_1.l1).size();
        ((C988403mx) aLambdaS55S0301000_1.l2).notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS55S0301000_1(Function0 function0, Function0<Unit> function02, C988403mx c988403mx, List<? extends Face2FaceUser> list, int i) {
        super(0);
        this.$t = i;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = c988403mx;
        this.i3 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0301000_1(Ref.IntRef intRef, Activity activity, int i, ViewGroup viewGroup, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = intRef;
        this.l0 = activity;
        this.i3 = i;
        this.l2 = viewGroup;
    }
}
