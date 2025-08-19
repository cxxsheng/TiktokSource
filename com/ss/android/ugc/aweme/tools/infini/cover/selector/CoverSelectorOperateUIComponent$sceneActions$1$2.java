package com.ss.android.ugc.aweme.tools.infini.cover.selector;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverSelectorOperateUIComponent$sceneActions$1$2 extends AdaptedFunctionReference implements Function1<Long, Unit> {
    public CoverSelectorOperateUIComponent$sceneActions$1$2(Object obj) {
        super(1, obj, CoverSelectorOperateUIComponent.class, "seek", "seek(JLkotlin/jvm/functions/Function0;)V", 0);
    }

    public final void invoke(long j) {
        CoverSelectorOperateUIComponent coverSelectorOperateUIComponent = (CoverSelectorOperateUIComponent) this.receiver;
        KProperty<Object>[] kPropertyArr = CoverSelectorOperateUIComponent.z;
        coverSelectorOperateUIComponent.I0(j, null);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }
}
