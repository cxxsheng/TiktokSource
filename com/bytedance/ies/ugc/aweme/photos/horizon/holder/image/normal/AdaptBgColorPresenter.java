package com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal;

import X.C1166104aW;
import X.C1659230tAc;
import X.C1662890tGW;
import X.C1664320tIp;
import X.C1664870tJi;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class AdaptBgColorPresenter extends CommonVHPresenter {
    public final ExtendImageHolderAbility p;
    public final Lazy q;

    public void LJIIJ() {
        this.o.d.LIZJ(this.d, new C1166104aW(new ALambdaS917S0100000_33(this, 104)));
    }

    public final boolean LJIIIZ() {
        String str;
        ImageUrlStruct urlStruct;
        C1664320tIp c1664320tIp = C1664320tIp.LIZIZ;
        if (c1664320tIp.LJII((C1664870tJi) this.q.getValue())) {
            CommonHorizonStruct commonHorizonStruct = this.l;
            if (commonHorizonStruct != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null) {
                str = urlStruct.uri;
            } else {
                str = null;
            }
            C1659230tAc c1659230tAcLIZIZ = c1664320tIp.LIZIZ(this.k.getAweme(), str);
            if (c1659230tAcLIZIZ != null) {
                c1664320tIp.LIZLLL(this.a, c1659230tAcLIZIZ);
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptBgColorPresenter(C1662890tGW vhContext, ExtendImageHolderAbility extendImageHolderAbility) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.p = extendImageHolderAbility;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 113));
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        ExtendImageHolderAbility extendImageHolderAbility;
        Integer numLJII;
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (!LJIIIZ() && (extendImageHolderAbility = this.p) != null && (numLJII = extendImageHolderAbility.LJII(this.k)) != null && numLJII.intValue() > 0) {
            this.a.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.g, numLJII.intValue()));
        }
        LJIIJ();
    }
}
