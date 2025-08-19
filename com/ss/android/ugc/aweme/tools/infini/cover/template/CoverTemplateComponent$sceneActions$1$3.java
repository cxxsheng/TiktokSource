package com.ss.android.ugc.aweme.tools.infini.cover.template;

import X.C0U9G;
import X.C0U9H;
import X.C771720U8x;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverTemplateComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function2<Integer, Integer, C0U9G> {
    public CoverTemplateComponent$sceneActions$1$3(Object obj) {
        super(2, obj, CoverTemplateComponent.class, "getTemplateByCIdAndPosition", "getTemplateByCIdAndPosition(II)Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/bean/Template;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ C0U9G invoke(Integer num, Integer num2) {
        return invoke(num.intValue(), num2.intValue());
    }

    public final C0U9G invoke(int i, int i2) {
        List<C0U9H> list;
        Object next;
        List<C0U9G> list2;
        C771720U8x c771720U8x = ((CoverTemplateComponent) this.receiver).f13254m;
        if (c771720U8x == null || (list = c771720U8x.LIZ) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C0U9H) next).LIZLLL == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0U9H c0u9h = (C0U9H) next;
        if (c0u9h == null || (list2 = c0u9h.LIZJ) == null || list2.size() < i2) {
            return null;
        }
        return list2.get(i2);
    }
}
