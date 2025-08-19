package com.ss.android.ugc.aweme.socialnotice.fans;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes33.dex */
public /* synthetic */ class FansNoticeListModuleV2$fansNoticeAdapter$2$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public FansNoticeListModuleV2$fansNoticeAdapter$2$2(Object obj) {
        super(1, obj, FansNoticeListModuleV2.class, "removeFansNotice", "removeFansNotice(I)V", 0);
    }

    public final void invoke(int i) {
        ((FansNoticeListModuleV2) this.receiver).LJIILL(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
