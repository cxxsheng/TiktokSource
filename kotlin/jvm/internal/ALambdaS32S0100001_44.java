package kotlin.jvm.internal;

import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes40.dex */
public class ALambdaS32S0100001_44 extends Lambda implements Function0 {
    public final int $t;
    public float f1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S0100001_44 aLambdaS32S0100001_44) {
        View view = ((AsyncQuery) aLambdaS32S0100001_44.l0).LIZ;
        if (view != null) {
            view.setAlpha(aLambdaS32S0100001_44.f1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S0100001_44 aLambdaS32S0100001_44) {
        View view = ((AsyncQuery) aLambdaS32S0100001_44.l0).LIZ;
        if (view instanceof TextView) {
            ((TextView) view).setTextSize(aLambdaS32S0100001_44.f1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100001_44(AsyncQuery asyncQuery, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = asyncQuery;
        this.f1 = f;
    }
}
