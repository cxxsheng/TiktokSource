package com.ss.android.ugc.aweme.tools.infini.cover.change;

import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class CoverChangeThumbsComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public CoverChangeThumbsComponent$sceneActions$1$1(Object obj) {
        super(1, obj, CoverChangeThumbsComponent.class, "onImageClick", "onImageClick(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        CoverChangeThumbsComponent coverChangeThumbsComponent = (CoverChangeThumbsComponent) this.receiver;
        if (i >= 0) {
            if (i < coverChangeThumbsComponent.s0().Ae().LJJIJLIJ().size()) {
                coverChangeThumbsComponent.s0().j70(coverChangeThumbsComponent.s0().Ae().LJJIJLIJ().get(i), true, true, true, false, false, null, InfiniWindowsPreviewApi.PackFrom.COVER_CHANGE);
                return;
            }
            return;
        }
        coverChangeThumbsComponent.getClass();
    }
}
