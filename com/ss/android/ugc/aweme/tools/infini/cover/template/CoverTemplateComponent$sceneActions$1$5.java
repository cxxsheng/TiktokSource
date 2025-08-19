package com.ss.android.ugc.aweme.tools.infini.cover.template;

import X.C0U9G;
import X.C0U9H;
import X.C771720U8x;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverTemplateComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function1<Integer, List<? extends C0U9G>> {
    public CoverTemplateComponent$sceneActions$1$5(Object obj) {
        super(1, obj, CoverTemplateComponent.class, "getTemplateListByCId", "getTemplateListByCId(I)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends C0U9G> invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final List<C0U9G> invoke(int i) {
        List<C0U9H> list;
        Object next;
        C771720U8x c771720U8x = ((CoverTemplateComponent) this.receiver).f13254m;
        if (c771720U8x == null || (list = c771720U8x.LIZ) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C0U9H) next).LIZ, String.valueOf(i))) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0U9H c0u9h = (C0U9H) next;
        if (c0u9h == null) {
            return null;
        }
        return c0u9h.LIZJ;
    }
}
