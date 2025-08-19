package com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel;

import X.C0U9H;
import X.C771720U8x;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniPixelTemplateComponent$sceneActions$1$11 extends FunctionReferenceImpl implements Function3<Integer, Integer, Integer, Unit> {
    public InfiniPixelTemplateComponent$sceneActions$1$11(Object obj) {
        super(3, obj, InfiniPixelTemplateComponent.class, "setVisiblePosition", "setVisiblePosition(III)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3) {
        invoke(num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2, int i3) {
        int size;
        List<C0U9H> list;
        C0U9H c0u9h;
        List<C0U9H> list2;
        C0U9H c0u9h2;
        List<C0U9H> list3;
        InfiniPixelTemplateComponent infiniPixelTemplateComponent = (InfiniPixelTemplateComponent) this.receiver;
        C771720U8x c771720U8x = infiniPixelTemplateComponent.z;
        if (c771720U8x != null && (list3 = c771720U8x.LIZ) != null) {
            size = list3.size();
        } else {
            size = 0;
        }
        if (i < size) {
            C771720U8x c771720U8x2 = infiniPixelTemplateComponent.z;
            if (c771720U8x2 != null && (list2 = c771720U8x2.LIZ) != null && (c0u9h2 = list2.get(i)) != null) {
                c0u9h2.LJFF = i2;
            }
            C771720U8x c771720U8x3 = infiniPixelTemplateComponent.z;
            if (c771720U8x3 != null && (list = c771720U8x3.LIZ) != null && (c0u9h = list.get(i)) != null) {
                c0u9h.LJI = i3;
            }
        }
    }
}
