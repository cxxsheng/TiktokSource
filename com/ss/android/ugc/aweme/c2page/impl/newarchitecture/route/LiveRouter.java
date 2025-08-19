package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route;

import X.AbstractC922680a0d;
import X.C569080MDn;
import X.C620150ODy;
import X.C923160a1P;
import X.C927110a7m;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.ugc.aweme.FallCardStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LiveRouter {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C2CardContext cardContext) {
        Room roomLIZ;
        String aid;
        C923160a1P c923160a1P;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Aweme aweme = cardContext.l;
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
            long roomId = roomLIZ.getRoomId();
            Context context = cardContext.c.getContext();
            if (context == null) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("client_rank", String.valueOf(cardContext.LJI() + 1));
            Aweme aweme2 = cardContext.l;
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            bundle.putString("entrance_video_id", aid);
            Room roomLIZ2 = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ2 != null) {
                C927110a7m.LIZ(aweme, roomLIZ2, bundle, 1);
            }
            FallCardStruct fallCardStruct = aweme.fallCardStruct;
            if (fallCardStruct != null && fallCardStruct.isTidy) {
                c923160a1P = new C923160a1P(context, roomId);
            } else {
                c923160a1P = new C923160a1P(context, aweme);
            }
            String strLIZ = C569080MDn.LIZ(cardContext.c);
            AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
            abstractC922680a0d.LJ = strLIZ;
            abstractC922680a0d.LJFF = "double_cover";
            c923160a1P.LIZ(cardContext.c.getArguments().LIZIZ.LJIIL.LIZLLL);
            c923160a1P.LIZIZ.LJII = bundle;
            Function2<String, Function2<? super String, ? super String, Unit>, Unit> function2 = cardContext.LJ().LJIIL.LIZJ.LIZ;
            if (function2 != null) {
                function2.invoke(cardContext.j, new ALambdaS956S0100000_19(c923160a1P, 27));
            }
            LiveOuterService.LLLLLLIL().LJJLIL();
            C620150ODy.LIZ.LIZJ(c923160a1P);
        }
    }
}
