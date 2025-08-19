package com.minigame.merge.miniapp.document;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.DocumentService;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DocumentServiceImpl extends DocumentService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.DocumentService
    public void openDocument(String filePath, String str, String str2, DocumentService.ResultLessCallback callback) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (TextUtils.isEmpty(filePath)) {
            callback.onFailed(DocumentService.Companion.getCAUSE_NO_SUCH_FILE(), "Empty file path.");
            return;
        }
        PathService pathService = (PathService) getAppContext().getService(PathService.class);
        if (!pathService.isReadable(filePath)) {
            callback.onFailed(DocumentService.Companion.getCAUSE_FILE_PERMISSION_DENIED(), "No file read permission");
            return;
        }
        String realPath = pathService.toRealPath(filePath);
        if (new File(realPath).exists()) {
            File file = new File(realPath);
            if (!file.exists()) {
                callback.onFailed(DocumentService.Companion.getCAUSE_NO_SUCH_FILE(), "No such file.");
                return;
            }
            if (!TextUtils.equals(realPath, realPath)) {
                File file2 = new File(realPath);
                if (file2.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
                file.renameTo(file2);
            }
            Activity currentActivity = getAppContext().getCurrentActivity();
            if (currentActivity == null) {
                callback.onFailed(DocumentService.Companion.getCAUSE_INTERNAL_ERROR(), "Can't get current activity");
                return;
            }
            Intent intent = new Intent(currentActivity, (Class<?>) AppbrandOpenDocumentActivity.class);
            intent.putExtra("filePath", realPath);
            intent.putExtra("fileName", str);
            intent.putExtra("fileType", str2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
            callback.onSucceed();
            return;
        }
        callback.onFailed(DocumentService.Companion.getCAUSE_INTERNAL_ERROR(), "Failed to find file from package by stream loader");
    }
}
