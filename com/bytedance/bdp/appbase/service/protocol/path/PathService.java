package com.bytedance.bdp.appbase.service.protocol.path;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class PathService extends ContextService<BdpAppContext> {
    public abstract File getCurrentContextInstallDir();

    public abstract File getCurrentContextTempDir();

    public abstract File getCurrentContextUserDir();

    public abstract boolean getUserDirStrategy();

    public abstract boolean isDirCodeRootPath(String str);

    public abstract boolean isParentDirExists(String str);

    public abstract boolean isReadable(File file);

    public abstract boolean isReadable(String str);

    public boolean isSchemaFile(String str) {
        return false;
    }

    public abstract boolean isWritable(File file);

    public abstract boolean isWritable(String str);

    public abstract void preHot();

    public void syncExtractFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
    }

    public abstract String toRealPath(String str);

    public abstract String toSchemePath(String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
