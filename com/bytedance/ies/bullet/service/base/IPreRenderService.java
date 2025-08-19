package com.bytedance.ies.bullet.service.base;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import java.util.HashSet;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "内部解耦用的临时接口，随时下线，请勿使用")
/* loaded from: classes26.dex */
public interface IPreRenderService {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    public static final class DefaultImpls {
        public static void clearCaches(IPreRenderService iPreRenderService, HashSet<String> cacheKeys) {
            Intrinsics.checkNotNullParameter(cacheKeys, "cacheKeys");
        }
    }

    void clearCaches(HashSet<String> hashSet);

    CacheItem fetch(Uri uri, boolean z, boolean z2, View view);

    IPreRenderConfig getConfig();

    void preRender(Uri uri, Context context, long j, IPreRenderCallback iPreRenderCallback);

    void preRender(Uri uri, Context context, long j, IPreRenderCallback iPreRenderCallback, Function2<? super String, ? super Function2<? super CacheItemStatus, ? super CacheItem, Unit>, Unit> function2);

    void preRender(Uri uri, Context context, IPreRenderCallback iPreRenderCallback);

    PoolResult reUse(Uri uri, View view);
}
