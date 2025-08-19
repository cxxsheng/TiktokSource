package com.tt.miniapp.debug.devtool.handler;

import com.tt.miniapp.debug.devtool.BdpDebugHttpReader;
import com.tt.miniapp.debug.devtool.BdpDebugHttpRequest;
import com.tt.miniapp.debug.devtool.BdpDebugHttpResponse;
import com.tt.miniapp.debug.devtool.BdpDebugHttpWriter;
import com.tt.miniapp.debug.devtool.BdpDebugRequestHandler;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DefaultRequestHandler extends BdpDebugRequestHandler {
    @Override // com.tt.miniapp.debug.devtool.BdpDebugRequestHandler
    public boolean accept(BdpDebugHttpRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return true;
    }

    @Override // com.tt.miniapp.debug.devtool.BdpDebugRequestHandler
    public boolean handle(BdpDebugHttpRequest request, BdpDebugHttpReader reader, BdpDebugHttpWriter writer) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.write(new BdpDebugHttpResponse(BdpDebugHttpRequest.Companion.getHTTP_NOT_IMPLEMENTED(), "Not Implemented", new HashMap(), "Not supported request\n", "text/plain"));
        return request.isKeepAlive();
    }
}
