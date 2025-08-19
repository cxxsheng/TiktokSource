package kotlin.jvm.internal;

import X.AbstractC21111417cj;
import X.C17WV;
import X.C21084417Wd;
import X.InterfaceC21084317Wc;
import android.view.ViewGroup;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.DelegatingMVIBindingImpl;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.live.profit.fansclub.panel.FansClubPanelService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class ALambdaS90S0201000_43 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS90S0201000_43 aLambdaS90S0201000_43, Object obj) {
        boolean z;
        VIEW view = ((DelegatingMVIBindingImpl) obj).LIZLLL;
        ((AbstractC21111417cj) view).LJII = (STATE) aLambdaS90S0201000_43.l1;
        int i = aLambdaS90S0201000_43.i2;
        ((AbstractC21111417cj) view).LJIIIIZZ = i;
        AbstractC21111417cj abstractC21111417cj = (AbstractC21111417cj) view;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        abstractC21111417cj.LJIIIZ = z;
        ((ViewGroup) aLambdaS90S0201000_43.l0).addView(((AbstractC21111417cj) view).LJIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS90S0201000_43 aLambdaS90S0201000_43, Object obj) {
        C17WV f = (C17WV) obj;
        Intrinsics.checkNotNullParameter(f, "f");
        C21084417Wd c21084417WdLIZ = f.LIZ((FansClubEntranceParams) aLambdaS90S0201000_43.l0);
        List<InterfaceC21084317Wc> list = ((FansClubPanelService) aLambdaS90S0201000_43.l1).e;
        FansClubEntranceParams fansClubEntranceParams = (FansClubEntranceParams) aLambdaS90S0201000_43.l0;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((InterfaceC21084317Wc) it.next()).LIZ(fansClubEntranceParams, c21084417WdLIZ);
        }
        return f.LIZJ(aLambdaS90S0201000_43.i2, (FansClubEntranceParams) aLambdaS90S0201000_43.l0, c21084417WdLIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0201000_43(MVIState mVIState, int i, ViewGroup viewGroup, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = mVIState;
        this.i2 = i;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0201000_43(int i, FansClubEntranceParams fansClubEntranceParams, FansClubPanelService fansClubPanelService, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = fansClubEntranceParams;
        this.l1 = fansClubPanelService;
    }
}
