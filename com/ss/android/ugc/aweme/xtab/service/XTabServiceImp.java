package com.ss.android.ugc.aweme.xtab.service;

import com.ss.android.ugc.aweme.xtab.IXTabService;

/* loaded from: classes12.dex */
public final class XTabServiceImp implements IXTabService {
    public static volatile XTabServiceImp LIZ;

    public static XTabServiceImp LIZ() {
        if (LIZ == null) {
            synchronized (XTabServiceImp.class) {
                if (LIZ == null) {
                    LIZ = new XTabServiceImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.xtab.IXTabService
    public final String getShowingXTabChannel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.xtab.IXTabService
    public final String getXTabName() {
        return "homepage_fresh";
    }
}
