package com.bytedance.im.core.internal.db.wcdb;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tencent.wcdb.base.WCDBCorruptOrIOException;
import com.tencent.wcdb.base.WCDBException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DiskFullCleanAndRetry {
    public static final DiskFullCleanAndRetry LIZ = new DiskFullCleanAndRetry();

    public static Object LIZ(IMSdkContext context, String action, Function0 block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke();
        } catch (WCDBCorruptOrIOException e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.wc.DiskFullCleanAndRetry", "cal", "com/tencent/wcdb/base/WCDBCorruptOrIOException", ProfileManager.VERSION);
            if ((e.code == WCDBException.Code.IOError || e.code == WCDBException.Code.Full) && context.getBridge().onDiskFullDbCorruption(true, action, e, null)) {
                return block.invoke();
            }
            throw e;
        }
    }
}
