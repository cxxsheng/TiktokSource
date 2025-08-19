package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.IVideoStatusService;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VideoStatusServiceImpl implements IVideoStatusService {
    public static volatile VideoStatusServiceImpl LIZLLL;
    public boolean LIZIZ;
    public final String LIZ = "VideoStatusService";
    public final HashSet<String> LIZJ = new HashSet<>();

    public static VideoStatusServiceImpl LIZ() {
        if (LIZLLL == null) {
            synchronized (VideoStatusServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new VideoStatusServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.feed.IVideoStatusService
    public final void interceptVideoPause(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptVideoPause request from ");
        sb.append(requestId);
        ALog.i(str, StringBuilderCache.release(sb));
        this.LIZIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.IVideoStatusService
    public final boolean shouldInterceptVideoPause(String str) {
        if (this.LIZIZ) {
            this.LIZIZ = false;
            return true;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return this.LIZJ.remove(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.IVideoStatusService
    public final void interceptVideoPause(String requestId, String str) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (str != null && str.length() != 0) {
            String str2 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interceptVideoPause request from ");
            sb.append(requestId);
            sb.append('_');
            sb.append(str);
            ALog.i(str2, StringBuilderCache.release(sb));
            this.LIZJ.add(str);
        }
    }
}
