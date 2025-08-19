package com.bytedance.android.xr.impl;

import android.content.Context;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl;
import com.bytedance.common.utility.tools.SafelyLibraryLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.utils.LibraryLoader;

/* loaded from: classes31.dex */
public class XrSdkInitImpl {
    public void initSdk(final Context context) {
        if (XrtcHostInquireServiceImpl.LIZ().LJFF()) {
            return;
        }
        LibraryLoader.setupLibraryLoader(new LibraryLoader.Loader() { // from class: X.0xMN
            @Override // com.ss.avframework.utils.LibraryLoader.Loader
            public final boolean loadLibraryFromPath(String str) {
                return true;
            }

            @Override // com.ss.avframework.utils.LibraryLoader.Loader
            public final boolean loadLibrary(String str) {
                boolean zLoadLibrary = SafelyLibraryLoader.loadLibrary(context, str);
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("xrtc, LiveCore_libraryLoader, load so, name=");
                sb.append(str);
                sb.append(", res=");
                sb.append(zLoadLibrary);
                xrRtcLogger.LJI("XrSdkInitImpl", StringBuilderCache.release(sb));
                return zLoadLibrary;
            }
        }, context);
    }
}
