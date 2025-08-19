package com.ss.cast.plugin.dy.utils;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.cast.plugin.dy.factory.DouYinSourceFactory;
import com.ss.cast.plugin.dy.factory.DyLiteSourceFactory;
import com.ss.cast.plugin.dy.factory.SourceFactory;

/* loaded from: classes43.dex */
public final class FactoryUtil {
    public static synchronized SourceFactory newDefaultSourceFactoryInst() {
        if (PlatformUtil.isDouYin()) {
            return new DouYinSourceFactory();
        }
        if (PlatformUtil.isDouYinLite()) {
            return new DyLiteSourceFactory();
        }
        AppContextManager.INSTANCE.getClientType();
        return new DouYinSourceFactory();
    }
}
