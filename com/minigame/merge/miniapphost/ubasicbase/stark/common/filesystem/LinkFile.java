package com.minigame.merge.miniapphost.ubasicbase.stark.common.filesystem;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.FileLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.storage.StorageIntercepterManager;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LinkFile extends File {
    public final String TAG;

    @Override // java.io.File
    public boolean delete() {
        try {
            INVOKESPECIAL_com_minigame_merge_miniapphost_ubasicbase_stark_common_filesystem_LinkFile_com_ss_android_ugc_aweme_lancet_FileLancet_delete(this);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.com.fil20.lin37", "del", "java/lang/Exception", ProfileManager.VERSION);
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete link exception ");
            sb.append(e);
            BdpLogger.w(str, StringBuilderCache.release(sb));
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkFile(String linkPath) {
        super(linkPath);
        Intrinsics.checkNotNullParameter(linkPath, "linkPath");
        this.TAG = "LinkFile";
    }

    public static boolean INVOKESPECIAL_com_minigame_merge_miniapphost_ubasicbase_stark_common_filesystem_LinkFile_com_ss_android_ugc_aweme_lancet_FileLancet_delete(File file) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.min1.ubasicbase.sta.com.fil20.lin37", "INVOKESPECIAL_com_minigame_merge_miniapphost_ubasicbase_stark_common_filesystem_LinkFile_com_ss_android_ugc_aweme_lancet_FileLancet_delete", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return super.delete();
        }
        StorageIntercepterManager.StorageIntercepterConfig config = StorageIntercepterManager.getConfig();
        if (config == null) {
            if (FileLancet.interceptorFileDelete(file)) {
                return false;
            }
            return super.delete();
        }
        if (StorageIntercepterManager.needReportOnDelete(file.getAbsolutePath(), config)) {
            StorageIntercepterManager.tryUploadDelete(file, new RuntimeException(), "exception_delete_log", StorageIntercepterManager.reportPath(config));
        }
        if (StorageIntercepterManager.needDowngradeOnDelete(file.getAbsolutePath(), config)) {
            StorageIntercepterManager.tryUploadDelete(file, new RuntimeException(), "exception_handle", StorageIntercepterManager.reportPath(config));
            return false;
        }
        if (FileLancet.interceptorFileDelete(file)) {
            return false;
        }
        return super.delete();
    }
}
