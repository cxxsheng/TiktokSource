package com.ss.android.ugc.aweme.live.multitab;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final /* synthetic */ class MultiTabGuideUtils$initViewModel$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public MultiTabGuideUtils$initViewModel$1(Object obj) {
        super(1, obj, MultiTabGuideUtils.class, "expandOrCloseTab", "expandOrCloseTab(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws JSONException {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) throws JSONException {
        MultiTabPageFragment multiTabPageFragment = ((MultiTabGuideUtils) this.receiver).LIZIZ.d.c;
        if (multiTabPageFragment != null) {
            MultiTabPageFragment.vV(multiTabPageFragment, z, 300L, true, 2);
        }
    }
}
