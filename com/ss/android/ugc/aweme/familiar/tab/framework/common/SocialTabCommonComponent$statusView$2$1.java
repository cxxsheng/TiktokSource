package com.ss.android.ugc.aweme.familiar.tab.framework.common;

import X.C1D1J;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public /* synthetic */ class SocialTabCommonComponent$statusView$2$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public SocialTabCommonComponent$statusView$2$1(Object obj) {
        super(1, obj, SocialTabCommonComponent.class, "showOrHideContent", "showOrHideContent(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        C1D1J c1d1j;
        SocialTabCommonComponent socialTabCommonComponent = (SocialTabCommonComponent) this.receiver;
        if (z) {
            c1d1j = socialTabCommonComponent.f;
        } else {
            c1d1j = socialTabCommonComponent.g;
        }
        RecyclerView recyclerView = socialTabCommonComponent.e;
        if (recyclerView != null && !Intrinsics.areEqual(recyclerView.getAdapter(), c1d1j) && c1d1j != null) {
            recyclerView.setAdapter(c1d1j);
        }
    }
}
