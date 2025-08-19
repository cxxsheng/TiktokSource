package com.tt.miniapp.base.file.handler;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.file.FileService;

/* loaded from: classes4.dex */
public final class CommandCopyFileHandler {
    public static final CommandCopyFileHandler INSTANCE = new CommandCopyFileHandler();

    private final boolean isOverSize(BdpAppContext bdpAppContext, long j) {
        return !((FileService) bdpAppContext.getService(FileService.class)).allocUserDirSpace(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0171, code lost:
    
        if (com.bytedance.bdp.bdpbase.util.IOUtils.copyFile(r11, r2, false) == 0) goto L77;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult handle(com.bytedance.bdp.appbase.context.BdpAppContext r12, com.bytedance.bdp.appbase.service.protocol.file.entity.CopyFileEntity$Request r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.base.file.handler.CommandCopyFileHandler.handle(com.bytedance.bdp.appbase.context.BdpAppContext, com.bytedance.bdp.appbase.service.protocol.file.entity.CopyFileEntity$Request):com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult");
    }
}
