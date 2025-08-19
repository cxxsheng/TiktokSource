package com.tt.miniapp.util;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DiagnoseUtils {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final int isFirstPage(BdpAppContext bdpAppContext, String str) {
        return Companion.isFirstPage(bdpAppContext, str);
    }

    public static final class Companion {
        @JvmStatic
        public final int isFirstPage(BdpAppContext appContext, String str) {
            String entryPath;
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
            if (schemeInfo == null || (entryPath = schemeInfo.getStartPagePath()) == null) {
                AppConfig appConfigCache = ((AbsPkgSource) appContext.getService(AbsPkgSource.class)).getAppConfigCache();
                if (appConfigCache != null) {
                    entryPath = appConfigCache.getEntryPath();
                } else {
                    entryPath = "";
                }
            }
            return TextUtils.equals(str, entryPath) ? 1 : 0;
        }
    }
}
