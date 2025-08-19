package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.file;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.document.api.IDocumentProxyService;
import com.ss.android.ugc.aweme.im.document.proxy.DocumentProxyServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S0400000_12;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class BdpDocumentServiceImpl implements BdpDocumentService {
    public final IDocumentProxyService a;

    public static final class a {
    }

    public BdpDocumentServiceImpl() {
        IDocumentProxyService iDocumentProxyServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDocumentProxyService.class, false);
        if (serviceFromMap != null) {
            iDocumentProxyServiceLIZIZ = (IDocumentProxyService) serviceFromMap;
        } else {
            iDocumentProxyServiceLIZIZ = DocumentProxyServiceImpl.LIZIZ();
        }
        this.a = iDocumentProxyServiceLIZIZ;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService
    public final void createReaderView(Context context, Function1<? super BdpDocumentService.IReaderViewWrapper, Unit> onSuccess, Function1<? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        this.a.ensureDocumentPlugin(new ALambdaS132S0400000_12(this, (BdpDocumentServiceImpl) context, (Context) onSuccess, (Function1<? super BdpDocumentService.IReaderViewWrapper, Unit>) onFail, (Function1<? super String, Unit>) 13), new ALambdaS842S0100000_11(onFail, (Function1<? super Bundle, Unit>) 484), false);
    }
}
