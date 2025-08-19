package com.bytedance.locallife.live.goodsshelves.topbar.creator;

import X.AbstractC2341871Gf0;
import X.C1511300pK1;
import X.C1GSS;
import X.C2321541FnJ;
import X.C2341531GeS;
import X.C2342301Gfh;
import X.C2343681Ghv;
import android.content.Context;
import android.view.View;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LynxTopBarCreator extends AbstractC2341871Gf0<C2321541FnJ> {
    public C1GSS LIZIZ;
    public final String LIZJ;
    public Map<String, Object> LIZLLL;
    public Map<String, ? extends Object> LJ;
    public Map<String, ? extends Object> LJFF;
    public boolean LJI;
    public final Lazy LJII;
    public final String LJIIIIZZ;

    @Override // X.AbstractC2341871Gf0
    public final boolean LIZIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        C2343681Ghv c2343681GhvLJFF;
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        if (this.LJIIIIZZ.length() > 0 && !this.LJI && ((c2343681GhvLJFF = C2342301Gfh.LJFF()) == null || c2343681GhvLJFF.LJIILL() == 0)) {
            return true;
        }
        return false;
    }

    public LynxTopBarCreator(C1GSS c1gss, String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZIZ = c1gss;
        this.LIZJ = uniqueKey;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 195));
        this.LJIIIIZZ = C2342301Gfh.LJIILIIL();
    }

    @Override // X.AbstractC2341871Gf0
    public final View LIZJ(Context context, LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        C2321541FnJ c2321541FnJ;
        C2341531GeS c2341531GeSHl1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        liveGoodsShelvesResponse.getLive_room_type();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.LIZJ);
        if (liveLocalLifeViewModelLIZ != null && (c2341531GeSHl1 = liveLocalLifeViewModelLIZ.hl1()) != null) {
            c2321541FnJ = c2341531GeSHl1.LIZIZ(context);
        } else {
            c2321541FnJ = new C2321541FnJ(14, context, null);
        }
        if (c2321541FnJ.getParent() != null) {
            c2321541FnJ = new C2321541FnJ(6, context, this.LIZJ);
        }
        c2321541FnJ.setTag("view_type_lynx_topbar");
        return c2321541FnJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0100  */
    /* JADX WARN: Type inference failed for: r1v31, types: [java.lang.Number] */
    @Override // X.AbstractC2341871Gf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse r12, java.lang.String r13, androidx.fragment.app.Fragment r14, int r15, com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r16) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.topbar.creator.LynxTopBarCreator.LIZ(com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse, java.lang.String, androidx.fragment.app.Fragment, int, com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel):void");
    }
}
