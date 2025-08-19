package com.ss.android.ugc.aweme.mix.service;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AwemeWatchStatsServiceImpl implements IAwemeWatchStatsService {
    public static volatile AwemeWatchStatsServiceImpl LIZ;

    public static AwemeWatchStatsServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AwemeWatchStatsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AwemeWatchStatsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IAwemeWatchStatsService
    public final void LIZ(final Object obj, final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0KaZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                String key2 = key;
                Object obj2 = obj;
                Intrinsics.checkNotNullParameter(key2, "key");
                if (applicationContext != null) {
                    NativeProviderFactory.providerNativeStorage(applicationContext).setStorageItem(key2, obj2, null, "x.setStorageItem", null);
                }
            }
        });
    }
}
