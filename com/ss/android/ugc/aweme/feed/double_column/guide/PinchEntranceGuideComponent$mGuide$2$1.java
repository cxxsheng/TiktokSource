package com.ss.android.ugc.aweme.feed.double_column.guide;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes12.dex */
public /* synthetic */ class PinchEntranceGuideComponent$mGuide$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public PinchEntranceGuideComponent$mGuide$2$1(Object obj) {
        super(0, obj, PinchEntranceGuideComponent.class, "startDoubleColumnActivity", "startDoubleColumnActivity()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        DoubleColumnGuideVM doubleColumnGuideVM;
        AbsFeedComponent absFeedComponent = (AbsFeedComponent) this.receiver;
        absFeedComponent.getClass();
        Fragment fragment = absFeedComponent.getFragment();
        if (fragment != null && fragment.isAdded() && (doubleColumnGuideVM = (DoubleColumnGuideVM) ViewModelProviders.of(fragment).get(DoubleColumnGuideVM.class)) != null) {
            ((QLiveData) doubleColumnGuideVM.a.getValue()).setValue(Boolean.TRUE);
        }
    }
}
