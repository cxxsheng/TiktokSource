package com.minigame.merge.miniapp.base.path;

import X.C483530Iqy;
import X.C483540Iqz;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.path.DirType;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class MiniGamePathServiceImpl extends PathService {
    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean getUserDirStrategy() {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public File getCurrentContextInstallDir() {
        C483530Iqy c483530Iqy = C483530Iqy.LIZ;
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        File file = new File(c483530Iqy.LIZIZ(appContext, DirType.DIR_CODE_ROOT));
        C483530Iqy.LIZ(file);
        return file;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public File getCurrentContextTempDir() {
        C483530Iqy c483530Iqy = C483530Iqy.LIZ;
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        File file = new File(c483530Iqy.LIZIZ(appContext, DirType.DIR_TEMP));
        C483530Iqy.LIZ(file);
        return file;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public File getCurrentContextUserDir() {
        C483530Iqy c483530Iqy = C483530Iqy.LIZ;
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        File file = new File(c483530Iqy.LIZIZ(appContext, DirType.DIR_USER));
        C483530Iqy.LIZ(file);
        return file;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public void preHot() {
        C483530Iqy.LIZ.LIZIZ(getAppContext(), DirType.DIR_TEMP);
        C483530Iqy.LIZ.LIZIZ(getAppContext(), DirType.DIR_USER);
        C483530Iqy.LIZ.LIZIZ(getAppContext(), DirType.DIR_CODE_ROOT);
        C483530Iqy.LIZ.LIZIZ(getAppContext(), DirType.DIR_SDCARD_ROOT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGamePathServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isReadable(File localFile) {
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        return C483530Iqy.LIZ.LIZLLL(getAppContext(), localFile);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isWritable(File localFile) {
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        return C483530Iqy.LIZ.LJ(getAppContext(), localFile);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public String toRealPath(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        return C483530Iqy.LIZ.LJFF(getAppContext(), schemePath);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isDirCodeRootPath(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        C483530Iqy c483530Iqy = C483530Iqy.LIZ;
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return PathUtil.isPathEqualsOrStartsWithPrefix(c483530Iqy.LJFF(appContext, schemePath), c483530Iqy.LIZIZ(appContext, DirType.DIR_CODE_ROOT));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isReadable(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        return isReadable(new File(toRealPath(schemePath)));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isWritable(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        return isWritable(new File(toRealPath(schemePath)));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isParentDirExists(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        C483530Iqy c483530Iqy = C483530Iqy.LIZ;
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        File parentFile = new File(c483530Iqy.LJFF(appContext, filePath)).getParentFile();
        if (parentFile == null) {
            return false;
        }
        return parentFile.exists();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isSchemaFile(String str) {
        C483530Iqy c483530Iqy = C483530Iqy.LIZ;
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        boolean zStartsWith$default = false;
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Intrinsics.checkNotNull(str);
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://user", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://temp", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, c483530Iqy.LIZIZ(appContext, DirType.DIR_CODE_ROOT), false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, c483530Iqy.LIZIZ(appContext, DirType.DIR_USER), false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, c483530Iqy.LIZIZ(appContext, DirType.DIR_TEMP), false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, c483530Iqy.LIZIZ(appContext, DirType.DIR_SDCARD_ROOT), false, 2, null)) {
                zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://sc", false, 2, null);
                return zStartsWith$default;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.ba.pat.MiniGamePathUtils", "isscfi", "java/lang/Throwable", ProfileManager.VERSION);
            return zStartsWith$default;
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public String toSchemePath(String absolutePath) throws JSONException {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        C483530Iqy c483530Iqy = C483530Iqy.LIZ;
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        try {
            if (!TextUtils.isEmpty(absolutePath)) {
                if (StringsKt__StringsJVMKt.startsWith$default(absolutePath, c483530Iqy.LIZIZ(appContext, DirType.DIR_USER), false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ttfile://user");
                    String strSubstring = absolutePath.substring(c483530Iqy.LIZIZ(appContext, DirType.DIR_USER).length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    return StringBuilderCache.release(sb);
                }
                if (StringsKt__StringsJVMKt.startsWith$default(absolutePath, c483530Iqy.LIZIZ(appContext, DirType.DIR_TEMP), false, 2, null)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ttfile://temp");
                    String strSubstring2 = absolutePath.substring(c483530Iqy.LIZIZ(appContext, DirType.DIR_TEMP).length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    sb2.append(strSubstring2);
                    return StringBuilderCache.release(sb2);
                }
                if (StringsKt__StringsJVMKt.startsWith$default(absolutePath, c483530Iqy.LIZIZ(appContext, DirType.DIR_CODE_ROOT), false, 2, null)) {
                    if (absolutePath.length() - c483530Iqy.LIZIZ(appContext, DirType.DIR_CODE_ROOT).length() > 0) {
                        String strSubstring3 = absolutePath.substring(c483530Iqy.LIZIZ(appContext, DirType.DIR_CODE_ROOT).length() + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        return strSubstring3;
                    }
                    String strSubstring4 = absolutePath.substring(c483530Iqy.LIZIZ(appContext, DirType.DIR_CODE_ROOT).length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                    return strSubstring4;
                }
                return absolutePath;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.ba.pat.MiniGamePathUtils", "tschpat", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.e("MiniGamePathUtils", th);
            C483540Iqz.LIZ(appContext, "realToScheme", th);
        }
        return "";
    }
}
