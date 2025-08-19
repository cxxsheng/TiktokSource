package com.ss.android.ugc.aweme.playlet.cinema.repository.transformer;

import X.C1700390uF0;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DataTransformerManager {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(764));

    public final List<C2Model> LIZ(List<? extends PlayletCinemaCardFeedStruct> cardList) {
        Object next;
        C1700390uF0 c1700390uF0LIZIZ;
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        ArrayList arrayList = new ArrayList();
        for (PlayletCinemaCardFeedStruct playletCinemaCardFeedStruct : cardList) {
            Iterator it = ((List) this.LIZ.getValue()).iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            } while (!((ICardTransformer) next).LIZ(playletCinemaCardFeedStruct));
            ICardTransformer iCardTransformer = (ICardTransformer) next;
            if (iCardTransformer != null && (c1700390uF0LIZIZ = iCardTransformer.LIZIZ(playletCinemaCardFeedStruct)) != null) {
                arrayList.add(c1700390uF0LIZIZ);
            }
        }
        return arrayList;
    }
}
