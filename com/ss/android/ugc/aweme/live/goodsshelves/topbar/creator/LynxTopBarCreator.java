package com.ss.android.ugc.aweme.live.goodsshelves.topbar.creator;

import X.AbstractC2341881Gf1;
import X.C1GS9;
import X.C2321471FnC;
import X.C2321491FnE;
import X.C2342311Gfi;
import X.C2343671Ghu;
import X.C857530Xdk;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LynxTopBarCreator extends AbstractC2341881Gf1<C2321491FnE> {
    public C1GS9 LIZIZ;
    public final String LIZJ;
    public Map<String, Object> LIZLLL;
    public Map<String, ? extends Object> LJ;
    public Map<String, ? extends Object> LJFF;
    public boolean LJI;
    public final Lazy LJII;
    public final String LJIIIIZZ;

    @Override // X.AbstractC2341881Gf1
    public final boolean LIZIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        C2343671Ghu c2343671Ghu;
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        if (this.LJIIIIZZ.length() > 0 && !this.LJI && ((c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null)) == null || c2343671Ghu.LJIILL() == 0)) {
            return true;
        }
        return false;
    }

    public LynxTopBarCreator(C1GS9 c1gs9, String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZIZ = c1gs9;
        this.LIZJ = uniqueKey;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 283));
        this.LJIIIIZZ = C2342311Gfi.LJIJI();
    }

    @Override // X.AbstractC2341881Gf1
    public final View LIZJ(Context context, LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        C2321491FnE c2321491FnE;
        C2321471FnC c2321471FnCHl1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        liveGoodsShelvesResponse.getLive_room_type();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.LIZJ);
        if (liveLocalLifeViewModelLIZ != null && (c2321471FnCHl1 = liveLocalLifeViewModelLIZ.hl1()) != null) {
            c2321491FnE = c2321471FnCHl1.LIZJ(context);
        } else {
            c2321491FnE = new C2321491FnE(14, context, null);
        }
        if (c2321491FnE.getParent() != null) {
            c2321491FnE = new C2321491FnE(6, context, this.LIZJ);
        }
        c2321491FnE.setTag("view_type_lynx_topbar");
        return c2321491FnE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0104  */
    /* JADX WARN: Type inference failed for: r1v31, types: [java.lang.Number] */
    @Override // X.AbstractC2341881Gf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse r12, java.lang.String r13, androidx.fragment.app.Fragment r14, int r15, com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r16) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.goodsshelves.topbar.creator.LynxTopBarCreator.LIZ(com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse, java.lang.String, androidx.fragment.app.Fragment, int, com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel):void");
    }
}
