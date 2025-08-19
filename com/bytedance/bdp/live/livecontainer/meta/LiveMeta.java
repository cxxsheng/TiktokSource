package com.bytedance.bdp.live.livecontainer.meta;

import com.bytedance.bdp.live.livecontainer.meta.metainfo.MetaInfoResult;
import java.io.File;

/* loaded from: classes25.dex */
public final class LiveMeta {
    public static final LiveMeta INSTANCE = new LiveMeta();
    public static final String LIZ = "parse_params";
    public static final String LIZIZ = "fetch_info";
    public static final String LIZJ = "download";
    public static final String LIZLLL = "active";

    /* loaded from: classes30.dex */
    public interface LiveMetaListener {
        void onMetaDownloadProgress(int i, long j, long j2);

        void onMetaDownloadSuccess(File file);

        void onMetaFail(String str, String str2);

        void onMetaInfoSuccess(MetaInfoResult metaInfoResult);

        void onMetaPackageAvailable(File file);
    }

    public final String getSTAGE_ACTIVE() {
        return LIZLLL;
    }

    public final String getSTAGE_DOWNLOAD() {
        return LIZJ;
    }

    public final String getSTAGE_FETCH_INFO() {
        return LIZIZ;
    }

    public final String getSTAGE_PARSE_PARAMS() {
        return LIZ;
    }
}
