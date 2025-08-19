package com.ss.android.ugc.aweme.tools.infini.cover.selector;

import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverUpdateSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverSelectorOperateUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function2<Float, CoverUpdateSource, Unit> {
    public CoverSelectorOperateUIComponent$sceneActions$1$1(Object obj) {
        super(2, obj, CoverSelectorOperateUIComponent.class, "updateCoverFrame", "updateCoverFrame(FLcom/ss/android/ugc/aweme/tools/infini/cover/selector/utils/CoverUpdateSource;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Float f, CoverUpdateSource coverUpdateSource) {
        invoke(f.floatValue(), coverUpdateSource);
        return Unit.INSTANCE;
    }

    public final void invoke(float f, CoverUpdateSource p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((CoverSelectorOperateUIComponent) this.receiver).N0(f, p1);
    }
}
