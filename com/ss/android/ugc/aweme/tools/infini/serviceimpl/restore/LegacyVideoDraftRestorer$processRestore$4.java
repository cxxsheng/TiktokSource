package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KMutableProperty0;

/* loaded from: classes11.dex */
public /* synthetic */ class LegacyVideoDraftRestorer$processRestore$4 extends FunctionReferenceImpl implements Function1<LivePhotoDraftModel, Unit> {
    public LegacyVideoDraftRestorer$processRestore$4(Object obj) {
        super(1, obj, KMutableProperty0.class, "set", "set(Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(LivePhotoDraftModel livePhotoDraftModel) {
        invoke2(livePhotoDraftModel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(LivePhotoDraftModel livePhotoDraftModel) {
        ((KMutableProperty0) this.receiver).set(livePhotoDraftModel);
    }
}
