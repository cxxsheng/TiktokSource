package com.tt.miniapp.manager.basebundle.prettrequest;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.tt.miniapp.AppbrandConstant;
import java.io.File;
import java.io.FileFilter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public final class PrefetchFileUtil {
    public static final PrefetchFileUtil INSTANCE = new PrefetchFileUtil();

    public final void deleteAllPrefetchFiles(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IOUtils.delete(getPrefetchCacheFolder(context));
    }

    public final void deleteAllPrefetchFilesByAppId(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        IOUtils.delete(getPrefetchFolderByAppId(appId));
    }

    public final File getPrefetchCacheFolder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(AppbrandConstant.getMiniAppRootDir(context), ".prefetch_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final File getPrefetchFolderByAppId(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        return new File(getPrefetchCacheFolder(application), appId);
    }

    public final File[] listAllPrefetchFilesByAppId(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        File[] fileArrListFiles = getPrefetchFolderByAppId(appId).listFiles(new FileFilter() { // from class: com.tt.miniapp.manager.basebundle.prettrequest.PrefetchFileUtil.listAllPrefetchFilesByAppId.1
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "file.name");
                return StringsKt__StringsJVMKt.endsWith$default(name, ".prefetch", false, 2, null);
            }
        });
        if (fileArrListFiles == null) {
            return new File[0];
        }
        return fileArrListFiles;
    }

    public final String writePrefetchFile(PrefetchRuleList prefetchRuleList, boolean z) {
        Intrinsics.checkNotNullParameter(prefetchRuleList, "prefetchRuleList");
        if (prefetchRuleList.getPrefetchRules().isEmpty()) {
            return null;
        }
        PrefetchFile prefetchFile = new PrefetchFile(prefetchRuleList.getTempFile());
        prefetchRuleList.writeToFile(prefetchFile);
        prefetchFile.renameTo(prefetchRuleList.getFile());
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(prefetchRuleList.getFile());
        }
        return prefetchRuleList.getFile().getCanonicalPath();
    }
}
