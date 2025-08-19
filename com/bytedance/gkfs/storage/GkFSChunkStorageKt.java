package com.bytedance.gkfs.storage;

import android.system.Os;
import android.system.OsConstants;
import java.io.InputStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes32.dex */
public final class GkFSChunkStorageKt {
    public static final Function0<InputStream> LIZ;

    static {
        Os.sysconf(OsConstants._SC_PAGE_SIZE);
        LIZ = AFLambdaS335S0000000_37.get$arr$(97);
    }
}
