package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes5.dex */
public /* synthetic */ class TeenProfileMineHeadViewHelper$initViewModel$1 extends FunctionReferenceImpl implements Function1<Float, Unit> {
    public TeenProfileMineHeadViewHelper$initViewModel$1(Object obj) {
        super(1, obj, TeenProfileMineHeadViewHelper.class, "updateScrollPercent", "updateScrollPercent(F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        TeenProfileMineHeadViewHelper teenProfileMineHeadViewHelper = (TeenProfileMineHeadViewHelper) this.receiver;
        teenProfileMineHeadViewHelper.getClass();
        if (0.0f <= f && f <= 1.0f) {
            List list = (List) teenProfileMineHeadViewHelper.e.getValue();
            float f2 = 1.0f - f;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setAlpha(f2);
                }
            }
        }
    }
}
