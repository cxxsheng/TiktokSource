package com.ss.android.ugc.aweme.im.document.api;

import android.content.Context;
import com.bd.im.model.IReaderViewProxy;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.document.proxy.DocumentProxyServiceImpl;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface IDocumentProxyService {
    public static final Companion Companion = Companion.LIZ;

    List<String> LIZ();

    IReaderViewProxy createReaderView(Context context);

    void ensureDocumentPlugin(Function0<Unit> function0, Function0<Unit> function02, boolean z);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public final IDocumentProxyService get() {
            IDocumentProxyService iDocumentProxyServiceLIZIZ;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDocumentProxyService.class, false);
            if (serviceFromMap != null) {
                iDocumentProxyServiceLIZIZ = (IDocumentProxyService) serviceFromMap;
            } else {
                iDocumentProxyServiceLIZIZ = DocumentProxyServiceImpl.LIZIZ();
            }
            Intrinsics.checkNotNullExpressionValue(iDocumentProxyServiceLIZIZ, "getService(...)");
            return iDocumentProxyServiceLIZIZ;
        }
    }
}
