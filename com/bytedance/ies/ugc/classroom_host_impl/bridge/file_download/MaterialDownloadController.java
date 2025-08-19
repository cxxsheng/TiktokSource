package com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download;

import O.O;
import X.C1277380jEj;
import X.C527230KfG;
import X.C527240KfH;
import X.C527250KfI;
import X.C527260KfJ;
import X.InterfaceC508501rk;
import android.app.Application;
import com.bytedance.classroom.classroom_base.tools.constant.ClassroomDirs;
import com.bytedance.classroom.hostapi.ClassroomSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.facebook.common.statfs.StatFsHelper;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.File;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes5.dex */
public final class MaterialDownloadController extends AbsDownloadController {
    public final long LIZIZ;
    public final Lazy LIZJ;
    public final C527240KfH LIZLLL;

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0KfH] */
    public MaterialDownloadController() {
        long jLIZ;
        C527250KfI c527250KfILIZJ;
        ClassroomSettings.INSTANCE.getClass();
        C527260KfJ c527260KfJ = ClassroomSettings.LIZ;
        if (c527260KfJ != null && (c527250KfILIZJ = c527260KfJ.LIZJ()) != null) {
            jLIZ = c527250KfILIZJ.LIZ();
        } else {
            jLIZ = 209715200;
        }
        this.LIZIZ = jLIZ;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 20));
        this.LIZLLL = new C527230KfG() { // from class: X.0KfH
            {
                super("log_tag_material");
            }

            @Override // X.C527230KfG, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo entity) throws JSONException {
                Intrinsics.checkNotNullParameter(entity, "entity");
                super.onCanceled(entity);
                try {
                    C1277380jEj c1277380jEj = (C1277380jEj) this.b.LIZJ.getValue();
                    if (c1277380jEj != null) {
                        c1277380jEj.LJIILIIL(entity.getName());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.cla3.br.fil39.MaterialDownloadController$downloadListener$1", "ocan3", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(6, this.a, O.C("MaterialDownloadListener.onCanceled -> DisLruManager remove '", entity.getName(), "' failed with exception: ", e.getMessage()));
                }
            }

            @Override // X.C527230KfG, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                try {
                    C1277380jEj c1277380jEj = (C1277380jEj) this.b.LIZJ.getValue();
                    if (c1277380jEj != null) {
                        c1277380jEj.LJFF(entity.getName());
                    }
                    super.onSuccessed(entity);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.cla3.br.fil39.MaterialDownloadController$downloadListener$1", "osuc3", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(6, this.a, O.C("MaterialDownloadListener.onSuccessed -> DisLruManager put '", entity.getName(), "' failed with exception: ", e.getMessage()));
                    DownloadServiceManager.INSTANCE.getDownloadService().cancel(entity.getId());
                }
            }
        };
    }

    @Override // com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.AbsDownloadController
    public final void LIZIZ(Map<String, ? extends Object> params, CompletionBlock<InterfaceC508501rk> callback) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = params.get("url");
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
        if (str != null && str.length() != 0) {
            if (str2 != null && str2.length() != 0) {
                long availableStorageSpace = StatFsHelper.getInstance().getAvailableStorageSpace(StatFsHelper.StorageType.INTERNAL);
                if (availableStorageSpace <= 5368709120L) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("User's disk space '");
                    sb.append(availableStorageSpace);
                    sb.append("' not enough (<=5G).");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, StringBuilderCache.release(sb), null, 4, null);
                    return;
                }
                AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(str, "");
                Application applicationLIZJ = LIZJ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZJ, "<get-application>(...)");
                absDownloadTaskWith.savePath(ClassroomDirs.LIZJ(applicationLIZJ).getAbsolutePath());
                absDownloadTaskWith.name(str2);
                absDownloadTaskWith.retryCount(3);
                absDownloadTaskWith.monitorScene("material");
                absDownloadTaskWith.mainThreadListener(this.LIZLLL);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, AbsDownloadController.LIZ(TuplesKt.to("downloadId", Integer.valueOf(absDownloadTaskWith.download()))), null, 2, null);
                return;
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The param 'name' is empty.", null, 4, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The param 'url' is empty.", null, 4, null);
    }

    @Override // com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.AbsDownloadController
    public final void LJ(Map<String, ? extends Object> params, CompletionBlock<InterfaceC508501rk> callback) {
        String str;
        File file;
        C1277380jEj c1277380jEj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = params.get("name");
        if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
            try {
                c1277380jEj = (C1277380jEj) this.LIZJ.getValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.cla3.br.fil39.mat20", "isdow3", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ClassroomFileDownloadControlMethod.isDownloaded -> DisLruManager get '");
                sb.append(str);
                sb.append("' failed with exception: ");
                sb.append(e.getMessage());
                CrashlyticsWrapper.log(6, "log_tag_material", StringBuilderCache.release(sb));
            }
            if (c1277380jEj != null) {
                file = c1277380jEj.LIZIZ(str);
                if (file == null) {
                    Application applicationLIZJ = LIZJ();
                    Intrinsics.checkNotNullExpressionValue(applicationLIZJ, "<get-application>(...)");
                    file = new File(ClassroomDirs.LIZJ(applicationLIZJ), str);
                }
            } else {
                Application applicationLIZJ2 = LIZJ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZJ2, "<get-application>(...)");
                file = new File(ClassroomDirs.LIZJ(applicationLIZJ2), str);
            }
            CompletionBlock.DefaultImpls.onSuccess$default(callback, AbsDownloadController.LIZ(TuplesKt.to("isDownloaded", Boolean.valueOf(file.exists())), TuplesKt.to("filePath", file.getAbsolutePath())), null, 2, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "The param 'name' is empty.", null, 4, null);
    }
}
