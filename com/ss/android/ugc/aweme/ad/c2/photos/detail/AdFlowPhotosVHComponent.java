package com.ss.android.ugc.aweme.ad.c2.photos.detail;

import X.C1069460dpN;
import X.C1072310dty;
import X.C1074950dyE;
import X.C1079290e5E;
import X.C19818112Zc;
import X.C507390JoM;
import X.InterfaceC1072110dte;
import X.InterfaceC1072330du0;
import X.InterfaceC1074910dyA;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.extend.AbsFlowPhotosVHComponent;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class AdFlowPhotosVHComponent extends AbsFlowPhotosVHComponent {
    public final Lazy LJ;
    public final C1069460dpN LJFF;
    public final OwnerViewModelLazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public int LJIIIZ;

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.extend.AbsFlowPhotosVHComponent, X.InterfaceC1074930dyC
    public final void LIZ() {
        super.LIZ();
        ((InterfaceC1072330du0) this.LJIIIIZZ.getValue()).LIZLLL((C1074950dyE) this.LJII.getValue());
    }

    @Override // X.InterfaceC1074930dyC
    public final void LIZIZ() {
        ((InterfaceC1072330du0) this.LJIIIIZZ.getValue()).LIZJ((C1074950dyE) this.LJII.getValue());
        LJ((C1069460dpN) this.LJI.getValue());
        C1069460dpN c1069460dpN = this.LJFF;
        if (c1069460dpN != null) {
            LJ(c1069460dpN);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFlowPhotosVHComponent(InterfaceC1074910dyA vhContext) {
        C1069460dpN c1069460dpN;
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.LJ = C1079290e5E.LIZIZ.LJ(Reflection.getOrCreateKotlinClass(InterfaceC1072110dte.class), new ALambdaS855S0100000_24(this, 173));
        if (this.LIZ.LLLLLLLLLL().LIZIZ) {
            c1069460dpN = (C1069460dpN) new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1069460dpN.class), new ALambdaS855S0100000_24(this, 172), null).getValue();
        } else {
            c1069460dpN = null;
        }
        this.LJFF = c1069460dpN;
        this.LJI = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1069460dpN.class), new ALambdaS855S0100000_24(this, 170), null);
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 171));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(40));
    }

    public final void LJ(C1069460dpN c1069460dpN) {
        c1069460dpN.a.LJFF(this.LIZIZ, new C507390JoM(new ALambdaS908S0100000_24(this, 96)));
        c1069460dpN.b.LJFF(this.LIZIZ, new C507390JoM(new ALambdaS908S0100000_24(this, 97)));
        c1069460dpN.c.LJFF(this.LIZIZ, new C507390JoM(new ALambdaS908S0100000_24(this, 98)));
        c1069460dpN.d.LJFF(this.LIZIZ, new C507390JoM(new ALambdaS908S0100000_24(this, 99)));
        c1069460dpN.e.LJFF(this.LIZIZ, new C507390JoM(new ALambdaS908S0100000_24(this, 100)));
    }

    public final void LJFF(String str, String str2) {
        Aweme aweme;
        C1072310dty c1072310dtyLIZJ = LIZJ();
        if (c1072310dtyLIZJ == null || (aweme = c1072310dtyLIZJ.LIZ) == null || !aweme.isAd()) {
            return;
        }
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), str, null);
        if (StringExtKt.isNotNullOrEmpty(str2)) {
            c19818112ZcLJ.LIZLLL(str2, "refer");
        }
        c19818112ZcLJ.LJIIIZ();
    }
}
