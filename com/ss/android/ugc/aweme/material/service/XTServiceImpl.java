package com.ss.android.ugc.aweme.material.service;

import android.content.Context;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.aweme.material.IXTService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class XTServiceImpl implements IXTService {
    public static volatile XTServiceImpl LIZ;

    public static XTServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (XTServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new XTServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.material.IXTService
    public final boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ToolUtils.isInstalledApp(context, "com.xt.retouch");
    }
}
