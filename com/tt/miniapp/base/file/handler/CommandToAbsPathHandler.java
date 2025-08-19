package com.tt.miniapp.base.file.handler;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ProtocolToAbsPathEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ProtocolToAbsPathEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CommandToAbsPathHandler {
    public static final CommandToAbsPathHandler INSTANCE = new CommandToAbsPathHandler();

    @JvmStatic
    public static final ProtocolToAbsPathEntity$Result handle(BdpAppContext appContext, ProtocolToAbsPathEntity$Request request) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        return new ProtocolToAbsPathEntity$Result(ResultType.SUCCESS, request.protocolPath);
    }
}
