package com.ss.android.ugc.aweme.following.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes33.dex */
public final /* synthetic */ class SelfFollowerRelationFragment$initSearchGroup$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public SelfFollowerRelationFragment$initSearchGroup$1(Object obj) {
        super(0, obj, SelfFollowerRelationFragment.class, "showSearchEmptyView", "showSearchEmptyView()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        SelfFollowerRelationFragment selfFollowerRelationFragment = (SelfFollowerRelationFragment) this.receiver;
        selfFollowerRelationFragment.getStatusView().setBuilder(selfFollowerRelationFragment.z);
        selfFollowerRelationFragment.getStatusView().reset();
        selfFollowerRelationFragment.getStatusView().showEmpty();
    }
}
