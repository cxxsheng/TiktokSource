package kotlin.jvm.internal;

import X.C08OV;
import X.C146D;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C191S;
import X.C191X;
import X.C191Y;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.commercialize.pitaya.controller.CtrModelController;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes40.dex */
public class ALambdaS74S0301000_44 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS74S0301000_44 aLambdaS74S0301000_44) {
        return Boolean.valueOf(((Activity) aLambdaS74S0301000_44.l2).startActivityIfNeeded((Intent) aLambdaS74S0301000_44.l0, aLambdaS74S0301000_44.i3, (Bundle) aLambdaS74S0301000_44.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS74S0301000_44 aLambdaS74S0301000_44) {
        C1673740tY1 c1673740tY1LIZ;
        C1673830tYA<Boolean> c1673830tYA;
        CtrModelController ctrModelController = (CtrModelController) aLambdaS74S0301000_44.l2;
        Aweme aweme = (Aweme) aLambdaS74S0301000_44.l0;
        int i = aLambdaS74S0301000_44.i3;
        C146D c146d = (C146D) aLambdaS74S0301000_44.l1;
        ctrModelController.getClass();
        C191X c191xLIZJ = C191S.LIZJ(aweme);
        if (c191xLIZJ.LIZ > 0 && C191S.LJFF(aweme)) {
            int i2 = c191xLIZJ.LIZ - i;
            Fragment fragment = c146d.getFragment();
            if ((fragment == null || (c1673740tY1LIZ = C08OV.LIZ(fragment, 6)) == null || (c1673830tYA = c1673740tY1LIZ.d) == null || !Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE)) && i2 > 0) {
                C191Y c191y = ctrModelController.LIZ;
                if (c191y != null) {
                    c191y.e = c191xLIZJ;
                }
                C191Y c191y2 = ctrModelController.LIZ;
                if (c191y2 != null) {
                    c191y2.c = i2;
                    c191y2.d = false;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0301000_44(CtrModelController ctrModelController, Aweme aweme, int i, C146D c146d, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = ctrModelController;
        this.l0 = aweme;
        this.i3 = i;
        this.l1 = c146d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0301000_44(Activity activity, Intent intent, int i, Bundle bundle, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = activity;
        this.l0 = intent;
        this.i3 = i;
        this.l1 = bundle;
    }
}
