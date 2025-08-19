package com.bytedance.bdp.app.miniapp.reader;

import X.C2223111Bsw;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeViewRenderParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final /* synthetic */ class ReaderComponent$onCreateView$reader$1 extends FunctionReferenceImpl implements Function1<NativeViewRenderParams, Unit> {
    public ReaderComponent$onCreateView$reader$1(Object obj) {
        super(1, obj, C2223111Bsw.class, "publicNativeViewRenderToWebView", "publicNativeViewRenderToWebView(Lcom/tt/miniapp/component/nativeview/NativeViewRenderParams;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NativeViewRenderParams nativeViewRenderParams) {
        invoke2(nativeViewRenderParams);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(NativeViewRenderParams p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((BaseAppComponent) this.receiver).publicNativeViewRenderToWebView(p0);
    }
}
