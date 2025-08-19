package com.ss.android.ugc.aweme.recuser.core.adapter;

import X.AbstractC192281104e;
import X.C102X;
import X.C102Y;
import X.C102Z;
import X.C192280104d;
import X.C192282104f;
import X.C192285104i;
import X.C192291104o;
import X.C192293104q;
import X.C192294104r;
import X.C192295104s;
import X.C192296104t;
import X.C192297104u;
import X.C192298104v;
import X.C192299104w;
import X.C192300104x;
import com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserHorizontalUserItemView;
import com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserMateCardView;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.RecUserUserItemView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS975S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecUserAdapterFactory {
    public static final /* synthetic */ int LIZ = 0;

    public static RecUserAdapter LIZ(C192285104i recUserContext) {
        Class cls;
        Intrinsics.checkNotNullParameter(recUserContext, "recUserContext");
        C102Y c102y = recUserContext.b.LIZJ;
        if (Intrinsics.areEqual(c102y, C102Z.LIZ)) {
            AbstractC192281104e abstractC192281104e = recUserContext.b.LIZ;
            if (Intrinsics.areEqual(abstractC192281104e, C192282104f.LIZ)) {
                cls = RecUserMateCardView.class;
            } else if (Intrinsics.areEqual(abstractC192281104e, C192280104d.LIZ)) {
                cls = RecUserHorizontalUserItemView.class;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else if (Intrinsics.areEqual(c102y, C102X.LIZ)) {
            cls = RecUserUserItemView.class;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        RecUserAdapter recUserAdapter = new RecUserAdapter(recUserContext, cls, new ALambdaS975S0100000_38(recUserContext, 28));
        recUserAdapter.LLLLLZIL(C192300104x.class);
        C102Y c102y2 = recUserContext.b.LIZJ;
        c102y2.getClass();
        if (c102y2 instanceof C102Z) {
            recUserAdapter.LLLLLZIL(C192293104q.class);
            recUserAdapter.LLLLLZIL(C192291104o.class);
            recUserAdapter.LLLLLZIL(C192296104t.class);
            recUserAdapter.LLLLLZIL(C192298104v.class);
            return recUserAdapter;
        }
        recUserAdapter.LLLLLZIL(C192299104w.class);
        recUserAdapter.LLLLLZIL(C192295104s.class);
        recUserAdapter.LLLLLZIL(C192294104r.class);
        recUserAdapter.LLLLLZIL(C192297104u.class);
        return recUserAdapter;
    }
}
