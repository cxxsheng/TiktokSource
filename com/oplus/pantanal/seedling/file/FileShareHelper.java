package com.oplus.pantanal.seedling.file;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.oplus.pantanal.seedling.util.Logger;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FileShareHelper implements IFileShare {
    public static final FileShareHelper INSTANCE = new FileShareHelper();
    public static final String[] PACKAGES_ARRAY = {"com.android.systemui", "com.coloros.assistantscreen", "com.android.launcher", "com.oplus.pantanal.ums", "com.oplus.secondaryhome", "com.oplus.ocar", "com.oplus.aod", "com.coloros.calendar", "com.heytap.speechassist", "com.oplus.seedling.hostapp", "com.heytap.quicksearchbox"};
    public static final String[] MULTI_USER_RUN_IN_SINGLE_PROCESS = {"com.android.systemui"};

    private final File createDefaultFile(Context context) {
        File file = new File(getDefaultSharePath(context));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    private final String getDefaultFilePath(String str, Context context) {
        return createDefaultFile(context).getAbsolutePath() + ((Object) File.separator) + str;
    }

    private final String getDefaultSharePath(Context context) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).toString() + ((Object) File.separator) + "share_images";
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public void deleteDefaultShareFile(String fileName, Context context) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(getDefaultFilePath(fileName, context));
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public Uri getDefaultFileUri(String fileName, Context context) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(context, "context");
        return getShareFileUri(getDefaultFilePath(fileName, context), context);
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public File getDefaultShareFileByName(String fileName, Context context) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(getDefaultFilePath(fileName, context));
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public File getDefaultShareFileDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createDefaultFile(context);
    }

    public final String[] getMULTI_USER_RUN_IN_SINGLE_PROCESS$seedling_support_liteRelease() {
        return MULTI_USER_RUN_IN_SINGLE_PROCESS;
    }

    public final String[] getPACKAGES_ARRAY$seedling_support_liteRelease() {
        return PACKAGES_ARRAY;
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public Uri getShareFileUri(String path, Context context) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", "getShareFileUri");
        return permissionUri(path, context, Intrinsics.stringPlus(context.getPackageName(), ".FileShareProvider"));
    }

    @Override // com.oplus.pantanal.seedling.file.IFileShare
    public Uri getShareFileUriByAuthority(String path, Context context, String authority) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authority, "authority");
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", "getShareFileUriByAuthority");
        return permissionUri(path, context, authority);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.net.Uri permissionUri(java.lang.String r23, android.content.Context r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.file.FileShareHelper.permissionUri(java.lang.String, android.content.Context, java.lang.String):android.net.Uri");
    }
}
