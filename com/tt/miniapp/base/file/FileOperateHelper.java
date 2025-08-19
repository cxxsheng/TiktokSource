package com.tt.miniapp.base.file;

import O.O;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FileOperateHelper {
    public static final FileOperateHelper INSTANCE = new FileOperateHelper();

    public final boolean isUserDirRootPath(File file, PathService service, String tag) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            String canonicalPath = file.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath, "file.canonicalPath");
            String canonicalPath2 = service.getCurrentContextUserDir().getCanonicalPath();
            if (TextUtils.equals(canonicalPath, canonicalPath2)) {
                return true;
            }
            new StringBuilder();
            if (TextUtils.equals(canonicalPath, O.C(canonicalPath2, File.separator))) {
                return true;
            }
            return false;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.fil31", "isusdirroopat", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e(tag, e);
            return false;
        }
    }
}
