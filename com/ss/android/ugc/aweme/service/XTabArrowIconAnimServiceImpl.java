package com.ss.android.ugc.aweme.service;

/* loaded from: classes12.dex */
public final class XTabArrowIconAnimServiceImpl implements IXTabArrowIconAnimService {
    public static volatile XTabArrowIconAnimServiceImpl LIZ;

    public static XTabArrowIconAnimServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (XTabArrowIconAnimServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new XTabArrowIconAnimServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
