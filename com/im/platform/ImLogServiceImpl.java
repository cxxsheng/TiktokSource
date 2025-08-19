package com.im.platform;

import com.ss.android.ugc.aweme.im.service.service.IExternalLogService;

/* loaded from: classes12.dex */
public final class ImLogServiceImpl implements IExternalLogService {
    public static volatile ImLogServiceImpl LIZ;

    public static ImLogServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (ImLogServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ImLogServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
