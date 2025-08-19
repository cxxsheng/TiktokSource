package com.tt.miniapp.base.file.document;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.file.DocumentService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionService;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class DocumentServiceImpl extends DocumentService {
    public final String TAG;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "DocumentServiceImpl";
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.DocumentService
    public void openDocument(String filePath, String str, String str2, DocumentService.ResultLessCallback callback) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (TextUtils.isEmpty(filePath)) {
            callback.onFailed(1, "Empty file path.");
            return;
        }
        PathService pathService = (PathService) getAppContext().getService(PathService.class);
        if (StringsKt__StringsJVMKt.startsWith$default(filePath, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(filePath)) {
            callback.onFailed(2, "No file read permission");
            return;
        }
        if (!pathService.isReadable(filePath)) {
            callback.onFailed(2, "No file read permission");
            return;
        }
        if (pathService.isDirCodeRootPath(filePath)) {
            if (!((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).syncGetPkgFileList(filePath).isEmpty()) {
                callback.onFailed(4, "not file");
                return;
            }
            pathService.syncExtractFile(filePath);
        }
        String realPath = pathService.toRealPath(filePath);
        File file = new File(realPath);
        if (!file.exists()) {
            callback.onFailed(1, "file not exist");
            return;
        }
        if (!file.isFile()) {
            callback.onFailed(4, "not file");
            return;
        }
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            callback.onFailed(3, "Can't get current activity");
            return;
        }
        Intent intent = new Intent(currentActivity, (Class<?>) AppbrandOpenDocumentActivity.class);
        intent.putExtra("filePath", realPath);
        intent.putExtra("fileName", str);
        intent.putExtra("fileType", str2);
        intent.putExtra("hasOpenDocumentPermission", ((PermissionService) getAppContext().getService(PermissionService.class)).hasWhiteListApiPermission("openDocument"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
        callback.onSucceed();
    }
}
