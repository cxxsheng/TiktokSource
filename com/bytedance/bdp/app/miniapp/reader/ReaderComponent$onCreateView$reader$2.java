package com.bytedance.bdp.app.miniapp.reader;

import X.C2223111Bsw;
import com.tt.miniapp.component.nativeview.BaseNativeComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final /* synthetic */ class ReaderComponent$onCreateView$reader$2 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    public ReaderComponent$onCreateView$reader$2(Object obj) {
        super(2, obj, C2223111Bsw.class, "publishEventToWebView", "publishEventToWebView(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((BaseNativeComponent) this.receiver).publishEventToWebView(p0, p1);
    }
}
