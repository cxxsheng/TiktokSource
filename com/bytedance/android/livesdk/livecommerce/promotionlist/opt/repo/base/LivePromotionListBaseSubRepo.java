package com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.base;

import X.AbstractC2211121BZb;
import X.AbstractC2346201Glz;
import X.InterfaceC2345531Gku;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS95S0201000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public abstract class LivePromotionListBaseSubRepo {
    public static final /* synthetic */ int LIZIZ = 0;
    public final InterfaceC2345531Gku LIZ;

    public final PromotionListController LJIIIIZZ() {
        return this.LIZ.LIZIZ().invoke().LJJIIJ().LJJIJL();
    }

    public LivePromotionListBaseSubRepo(InterfaceC2345531Gku repositoryContext) {
        Intrinsics.checkNotNullParameter(repositoryContext, "repositoryContext");
        this.LIZ = repositoryContext;
    }

    public final void LJIIJJI(AbstractC2211121BZb abstractC2211121BZb) {
        Intrinsics.checkNotNullParameter(abstractC2211121BZb, "<this>");
        this.LIZ.getMonitor().LIZ(abstractC2211121BZb);
    }

    public final void LJIIIZ(int i, Integer num) {
        new ALambdaS95S0201000_51(num, i, this, 0).invoke(this.LIZ.LIZLLL());
    }

    public final void LJIIJ(AbstractC2346201Glz abstractC2346201Glz, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(abstractC2346201Glz, "<this>");
        this.LIZ.getMonitor().LIZIZ(abstractC2346201Glz, map);
    }
}
