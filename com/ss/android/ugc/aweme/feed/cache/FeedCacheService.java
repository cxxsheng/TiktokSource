package com.ss.android.ugc.aweme.feed.cache;

import X.C1240650iHU;
import X.InterfaceC2221041Bpb;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.service.IFeedCacheService;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;

/* loaded from: classes21.dex */
public final class FeedCacheService implements IFeedCacheService {
    public static volatile FeedCacheService LIZ;

    public static FeedCacheService LIZIZ() {
        if (LIZ == null) {
            synchronized (FeedCacheService.class) {
                if (LIZ == null) {
                    LIZ = new FeedCacheService();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0iHU] */
    @Override // com.ss.android.ugc.aweme.feed.service.IFeedCacheService
    public final C1240650iHU LIZ() {
        return new InterfaceC2221041Bpb() { // from class: X.0iHU
            @Override // X.InterfaceC2221041Bpb
            public final String getModule() {
                return "RESOURCE";
            }

            @Override // X.InterfaceC2221041Bpb
            public final long LIZ() {
                String strLIZLLL = LIZLLL();
                if (strLIZLLL == null) {
                    return 0L;
                }
                return FileHelper.LJFF(strLIZLLL);
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                String strLIZLLL = LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                return new File(strLIZLLL);
            }

            @Override // X.InterfaceC2221041Bpb
            public final boolean LIZJ() {
                FeedCacheLoader.LIZ.getClass();
                synchronized (FeedCacheLoader.LIZJ) {
                    FeedCacheLoader.LIZLLL().LIZIZ();
                }
                return true;
            }

            public static String LIZLLL() {
                String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
                if (!TextUtils.isEmpty(absolutePath)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(absolutePath);
                    sb.append(File.separator);
                    sb.append("feedCache");
                    return StringBuilderCache.release(sb);
                }
                return null;
            }
        };
    }
}
