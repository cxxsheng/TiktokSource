package com.ss.android.ugc.aweme.fe.method.commerce;

import X.InterfaceC19587411dV;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.fe.method.commerce.OpenPublishMethod;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.effectmanager.common.utils.MD5Utils;
import java.io.File;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS110S1200000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class OpenPublishMethod extends BaseCommonJavaMethod {
    public final String a;
    public String b;
    public String c;
    public String d;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public OpenPublishMethod(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.a = string;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, com.ss.android.socialbase.downloader.model.DownloadTask] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.12gS] */
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
        String str;
        if (jSONObject == null) {
            if (iReturn != null) {
                iReturn.onFailed(-1, "no params found");
                return;
            }
            return;
        }
        IExternalService.Companion companion = IExternalService.Companion;
        final IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(companion, null, 1, null);
        String string = JSONObjectProtectorUtils.getString(jSONObject, "fileUrl");
        final JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "challenges");
        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "extra_info");
        String string2 = JSONObjectProtectorUtils.getString(jSONObject2, "enter_from");
        this.c = JSONObjectProtectorUtils.getString(jSONObject2, "shoot_way");
        this.d = JSONObjectProtectorUtils.getString(jSONObject2, "content_type");
        String str2 = this.c;
        if (str2 != null && str2.length() != 0 && (str = this.d) != null && str.length() != 0 && string2 != null && string2.length() != 0 && string != null && string.length() != 0 && jSONArray.length() > 0) {
            companion.asyncSpi(null).execute(new ALambdaS110S1200000_28(string2, this, orDefault$default, 1));
            final ?? r5 = new InterfaceC19587411dV() { // from class: X.12gS
                @Override // X.InterfaceC19587411dV
                public final void LIZ() {
                    boolean z;
                    String str3 = this.LIZ.b;
                    int i = 0;
                    if (str3 != null && str3.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                        if (iReturn2 != null) {
                            iReturn2.onFailed(-1, "param is illegal");
                            return;
                        }
                        return;
                    }
                    OpenPublishMethod openPublishMethod = this.LIZ;
                    String str4 = openPublishMethod.b;
                    Intrinsics.checkNotNull(str4);
                    JSONArray jSONArray2 = jSONArray;
                    Intrinsics.checkNotNull(jSONArray2);
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray2 != null && jSONArray2.length() > 0) {
                        int length = jSONArray2.length();
                        while (true) {
                            if (i < length) {
                                JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i);
                                if (Intrinsics.areEqual("", JSONObjectProtectorUtils.getString(jSONObject3, "challenge_id")) || Intrinsics.areEqual("", JSONObjectProtectorUtils.getString(jSONObject3, "challenge_name"))) {
                                    break;
                                }
                                AVChallenge aVChallenge = new AVChallenge();
                                aVChallenge.challengeName = JSONObjectProtectorUtils.getString(jSONObject3, "challenge_name");
                                arrayList.add(aVChallenge);
                                i++;
                            } else {
                                EditReportModel editReportModel = new EditReportModel();
                                editReportModel.setContentSource("upload");
                                String str5 = openPublishMethod.d;
                                Intrinsics.checkNotNull(str5);
                                editReportModel.setContentType(str5);
                                String str6 = openPublishMethod.c;
                                Intrinsics.checkNotNull(str6);
                                editReportModel.setShootWay(str6);
                                VideoPublishConfig.Builder builder = new VideoPublishConfig.Builder(str4);
                                builder.creationId(openPublishMethod.a);
                                builder.shootWay(openPublishMethod.c);
                                builder.challenges(arrayList);
                                builder.showCancel(true);
                                builder.reportModel(editReportModel);
                                VideoPublishConfig videoPublishConfigBuild = builder.build();
                                if (videoPublishConfigBuild != null) {
                                    orDefault$default.publishService().enterPublishPage(this.LIZ.getActContext(), videoPublishConfigBuild);
                                    OpenPublishMethod openPublishMethod2 = this.LIZ;
                                    openPublishMethod2.getClass();
                                    IExternalService orDefault$default2 = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
                                    orDefault$default2.modelService().publishModelService().setCreatorWeeklyFile(openPublishMethod2.b);
                                    orDefault$default2.modelService().publishModelService().setCreatorWeeklyCreateId(openPublishMethod2.a);
                                    BaseCommonJavaMethod.IReturn iReturn3 = iReturn;
                                    if (iReturn3 == null) {
                                        return;
                                    }
                                    iReturn3.onSuccess(null, 1, "jump to publish success");
                                    return;
                                }
                            }
                        }
                    }
                    BaseCommonJavaMethod.IReturn iReturn4 = iReturn;
                    if (iReturn4 != null) {
                        iReturn4.onFailed(-1, "param is illegal");
                    }
                }
            };
            StringBuilder sb = StringBuilderCache.get();
            sb.append(IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().shortVideoService().getCreatorWeeklyDir());
            String mD5String = MD5Utils.getMD5String(string);
            if (mD5String == null) {
                mD5String = String.valueOf(System.currentTimeMillis());
            }
            sb.append(mD5String);
            this.b = StringBuilderCache.release(sb);
            File file = new File(this.b);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? With = BaseDownloader.with(getActContext());
            With.url(string);
            With.ignoreDataVerify(true);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(file.getParent());
            sb2.append(File.separator);
            With.savePath(StringBuilderCache.release(sb2));
            With.name(file.getName());
            With.monitorScene("video_merge_resource_1");
            With.mainThreadListener(new IDownloadListener() { // from class: X.11dU
                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onCanceled(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFirstStart(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFirstSuccess(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onPause(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onPrepare(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onProgress(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onStart(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    DownloadTask downloadTask = objectRef.element;
                    if (downloadTask != null) {
                        Intrinsics.checkNotNull(downloadInfo);
                        downloadTask.removeDownloadListener(downloadInfo.getId(), this, ListenerType.MAIN, true);
                    }
                    r5.LIZ();
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                    if (iReturn2 != null) {
                        iReturn2.onFailed(-1, "download file failed");
                    }
                }
            });
            objectRef.element = With;
            With.download();
            return;
        }
        if (iReturn != null) {
            iReturn.onFailed(-1, "param is illegal");
        }
    }
}
