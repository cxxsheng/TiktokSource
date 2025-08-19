package com.ss.android.ugc.aweme.teen.commonfeed.more.share;

import X.C20728115x6;
import X.InterfaceC1312240k8x;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public /* synthetic */ class ShareServiceWrapper$realDownloadPhotos$1$3$1$2 extends FunctionReferenceImpl implements Function1<List<? extends Integer>, Unit> {
    public ShareServiceWrapper$realDownloadPhotos$1$3$1$2(Object obj) {
        super(1, obj, ShareServiceWrapper.class, "downloadPic", "downloadPic(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Integer> list) {
        invoke2((List<Integer>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<Integer> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ShareServiceWrapper shareServiceWrapper = (ShareServiceWrapper) this.receiver;
        InterfaceC1312240k8x interfaceC1312240k8x = shareServiceWrapper.LIZIZ;
        if (interfaceC1312240k8x != null) {
            C20728115x6 c20728115x6 = shareServiceWrapper.LJ;
            c20728115x6.LIZIZ = false;
            interfaceC1312240k8x.LJIIIIZZ(p0, c20728115x6);
        }
    }
}
