package com.ss.android.ugc.aweme.lego.processor;

import android.content.Context;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.common.LegoInterceptor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class RequestProcessor implements IProcessor {
    public static final RequestProcessor INSTANCE = new RequestProcessor();
    public static Context context;

    @Override // com.ss.android.ugc.aweme.lego.processor.IProcessor
    public void init(Context context2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        context = context2;
    }

    public final void runRequest(LegoRequest request, boolean z) {
        Intrinsics.checkNotNullParameter(request, "request");
        synchronized (request) {
            Lego lego = Lego.INSTANCE;
            LegoInterceptor legoInterceptor$lego_release = lego.getLegoInterceptor$lego_release();
            if (legoInterceptor$lego_release != null) {
                legoInterceptor$lego_release.begin(request);
            }
            Context context2 = context;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            request.request(context2, z);
            LegoInterceptor legoInterceptor$lego_release2 = lego.getLegoInterceptor$lego_release();
            if (legoInterceptor$lego_release2 != null) {
                legoInterceptor$lego_release2.end(request);
            }
        }
    }
}
