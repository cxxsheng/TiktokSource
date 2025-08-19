package com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download;

import X.C527230KfG;
import X.InterfaceC508501rk;
import Y.ACListenerS247S0200000_12;
import android.app.Activity;
import android.net.Uri;
import androidx.appcompat.app.AlertDialog;
import bytedance.io.BdMediaFileSystem;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.MediaDownloadController;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS141S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class MediaDownloadController extends AbsDownloadController {
    public final MediaDownloadController$downloadListener$1 LIZIZ = new C527230KfG() { // from class: com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.MediaDownloadController$downloadListener$1
        {
            super("log_tag_homework");
        }

        @Override // X.C527230KfG, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onSuccessed(DownloadInfo entity) {
            Uri uriLIZIZ;
            Intrinsics.checkNotNullParameter(entity, "entity");
            Number number = this.b.LIZJ;
            if (Intrinsics.areEqual((Object) number, (Object) 0)) {
                uriLIZIZ = BdMediaFileSystem.createImageUri(this.b.LIZJ(), this.b.LIZLLL);
            } else if (Intrinsics.areEqual((Object) number, (Object) 1)) {
                uriLIZIZ = BdMediaFileSystem.LIZJ(this.b.LIZJ(), this.b.LIZLLL);
            } else {
                if (Intrinsics.areEqual((Object) number, (Object) 2)) {
                    uriLIZIZ = BdMediaFileSystem.LIZIZ(this.b.LIZJ(), this.b.LIZLLL);
                }
                CrashlyticsWrapper.log(6, this.a, "HomeworkDownloadController.downloadListener.onSuccessed -> Create media uri failed.");
                DownloadServiceManager.INSTANCE.getDownloadService().cancel(entity.getId());
            }
            if (uriLIZIZ != null) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MediaDownloadController$downloadListener$1$onSuccessed$1(this.b, uriLIZIZ, entity, this, null), 2, null);
                return;
            }
            CrashlyticsWrapper.log(6, this.a, "HomeworkDownloadController.downloadListener.onSuccessed -> Create media uri failed.");
            DownloadServiceManager.INSTANCE.getDownloadService().cancel(entity.getId());
        }
    };
    public Number LIZJ;
    public String LIZLLL;
    public AlertDialog LJ;

    @Override // com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.AbsDownloadController
    public final void LIZIZ(Map<String, ? extends Object> params, final CompletionBlock<InterfaceC508501rk> callback) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = params.get("url");
        Number number = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = params.get("name");
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        this.LIZLLL = str2;
        Object obj3 = params.get("type");
        if (obj3 instanceof Number) {
            number = (Number) obj3;
        }
        this.LIZJ = number;
        if (str != null && str.length() != 0) {
            String str3 = this.LIZLLL;
            if (str3 != null && str3.length() != 0) {
                if (this.LIZJ == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The param 'type' is empty.", null, 4, null);
                    return;
                }
                final Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "Can't get the top activity.", null, 4, null);
                    return;
                } else {
                    TimonMedia.withWritePermission(topActivity, "bpea-classroom_download_request_storage", new TimonMediaCallback<Unit>() { // from class: X.0KvZ
                        @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
                        public final void LIZ(int i, Unit unit, String str4) {
                            String str5 = str4;
                            if (i != ResultCode.NoPermission.getValue() && i != ResultCode.DeniedPermission.getValue()) {
                                CompletionBlock<InterfaceC508501rk> completionBlock = callback;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -999, str5, null, 4, null);
                                return;
                            }
                            MediaDownloadController mediaDownloadController = this.LIZ;
                            AlertDialog alertDialogCreate = mediaDownloadController.LJ;
                            if (alertDialogCreate == null) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(topActivity);
                                builder.setMessage(R.string.__res_0x7f110662);
                                builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS247S0200000_12(callback, this.LIZ, 0));
                                builder.setPositiveButton(R.string.__res_0x7f111e64, new ACListenerS247S0200000_12(topActivity, this.LIZ, 1));
                                alertDialogCreate = builder.create();
                                Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
                            }
                            mediaDownloadController.LJ = alertDialogCreate;
                            AlertDialog alertDialog = this.LIZ.LJ;
                            if (alertDialog == null) {
                                return;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialog);
                        }
                    }, new ALambdaS141S1200000_12(str, (String) this, (MediaDownloadController) callback, (CompletionBlock<InterfaceC508501rk>) 1));
                    return;
                }
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The param 'name' is empty.", null, 4, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The param 'url' is empty.", null, 4, null);
    }

    @Override // com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.AbsDownloadController
    public final void LJ(Map<String, ? extends Object> params, CompletionBlock<InterfaceC508501rk> callback) throws Throwable {
        String str;
        Uri uriLJI;
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = params.get("name");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = params.get("fileType");
        if (!(obj2 instanceof Number)) {
            obj2 = null;
        }
        if (str != null && str.length() != 0) {
            if (obj2 == null) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The param 'fileType' is empty.", null, 4, null);
                return;
            }
            if (Intrinsics.areEqual(obj2, (Object) 0)) {
                uriLJI = BdMediaFileSystem.LJFF(LIZJ(), str);
            } else if (Intrinsics.areEqual(obj2, (Object) 1)) {
                uriLJI = BdMediaFileSystem.LJIIIIZZ(LIZJ(), str);
            } else if (Intrinsics.areEqual(obj2, (Object) 2)) {
                uriLJI = BdMediaFileSystem.LJI(LIZJ(), str);
            } else {
                uriLJI = null;
            }
            Pair[] pairArr = new Pair[2];
            if (uriLJI != null) {
                z = true;
            } else {
                z = false;
            }
            pairArr[0] = TuplesKt.to("isDownloaded", Boolean.valueOf(z));
            pairArr[1] = TuplesKt.to("filePath", BdFileUtils.convertUriToPath(LIZJ(), uriLJI));
            CompletionBlock.DefaultImpls.onSuccess$default(callback, AbsDownloadController.LIZ(pairArr), null, 2, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The param 'name' is empty.", null, 4, null);
    }
}
