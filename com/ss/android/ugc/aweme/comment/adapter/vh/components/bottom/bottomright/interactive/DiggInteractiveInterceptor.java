package com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive;

import X.C1038190d0w;
import X.C1040250d4G;
import X.C1040280d4J;
import X.C1040310d4M;
import X.C1044620dBJ;
import X.C1052020dNF;
import X.C14R0;
import X.C2255111D8g;
import X.InterfaceC1040260d4H;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.PartSeeScene;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DiggInteractiveInterceptor implements InterfaceC1040260d4H {
    @Override // X.InterfaceC1040260d4H
    public final boolean LIZ(C1040280d4J params, Function0<Unit> resume) {
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(resume, "resume");
        C1040310d4M c1040310d4M = params.LIZ;
        CommentRoot<?> commentRoot = params.LIZJ;
        Comment comment = c1040310d4M.LIZ;
        C1038190d0w c1038190d0w = new C1038190d0w(PartSeeScene.DIGG);
        c1038190d0w.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(comment.getUser());
        Object obj = null;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        C14R0 c14r0 = new C14R0(awemeLIZIZ, c1038190d0w, AFLambdaS382S0000000_24.get$arr$(24), new ALambdaS855S0100000_24(resume, 238));
        if (c1040310d4M.LIZLLL == 1 && !C1044620dBJ.LJJII(comment)) {
            C2255111D8g.LIZIZ.LIZLLL(c14r0);
            return false;
        }
        for (Object obj2 : C1040250d4G.LIZ(c1040310d4M)) {
            int iIntValue = ((Number) obj2).intValue();
            if (iIntValue == 1 || iIntValue == 2) {
                obj = obj2;
                break;
            }
        }
        Integer num = (Integer) obj;
        if (num == null || num.intValue() != 1 || !c1040310d4M.LIZ.isUserDigged()) {
            return true;
        }
        return false;
    }
}
