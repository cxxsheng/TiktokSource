package com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui;

import X.InterfaceC741680SwN;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniThumbnailContainer$onFinishInflate$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniThumbnailContainer$onFinishInflate$1$1(Object obj) {
        super(0, obj, InfiniThumbnailContainer.class, "onUnFoldFinish", "onUnFoldFinish()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniThumbnailContainer infiniThumbnailContainer = (InfiniThumbnailContainer) this.receiver;
        if (infiniThumbnailContainer.L) {
            InterfaceC741680SwN interfaceC741680SwN = infiniThumbnailContainer.M;
            if (interfaceC741680SwN != null) {
                infiniThumbnailContainer.LJI(interfaceC741680SwN, true);
            }
            infiniThumbnailContainer.L = false;
        }
    }
}
