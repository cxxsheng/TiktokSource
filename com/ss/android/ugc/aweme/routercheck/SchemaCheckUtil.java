package com.ss.android.ugc.aweme.routercheck;

import X.C16E5;
import X.C16KL;
import android.net.Uri;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.download.component_api.listener.IAutoUnzipListener;
import com.ss.android.ugc.aweme.poi.bean.PoiParamsVerify;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.routercheck.SchemaCheckUtil;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class SchemaCheckUtil {
    public static volatile boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(267));

    public static void LIZIZ() {
        PoiSetting poiSettingLIZ;
        PoiParamsVerify poiParamsVerifyLJJIII;
        if (!LIZ && (poiSettingLIZ = C16KL.LIZ()) != null && (poiParamsVerifyLJJIII = poiSettingLIZ.LJJIII()) != null) {
            final String settingsVersion = poiParamsVerifyLJJIII.LIZIZ();
            final String strLIZ = poiParamsVerifyLJJIII.LIZ();
            if (settingsVersion != null && settingsVersion.length() != 0 && strLIZ != null && strLIZ.length() != 0) {
                String str = C16E5.LIZ;
                Intrinsics.checkNotNullParameter(settingsVersion, "settingsVersion");
                Keva repo = Keva.getRepo("poi_repo");
                if ((repo != null && repo.getBoolean("poi_mob_check_forbidden_download_from_Settings", false)) || C16E5.LIZ().equals(settingsVersion)) {
                    LIZ = true;
                } else {
                    MainThreadExecutor.INSTANCE.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.routercheck.SchemaCheckUtil$tryInitDownloadManager$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MessageQueue messageQueueMyQueue = Looper.myQueue();
                            final String str2 = settingsVersion;
                            final String str3 = strLIZ;
                            messageQueueMyQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.ss.android.ugc.aweme.routercheck.SchemaCheckUtil$tryInitDownloadManager$1.1
                                @Override // android.os.MessageQueue.IdleHandler
                                public final boolean queueIdle() {
                                    String str4 = C16E5.LIZ;
                                    final String version = str2;
                                    String url = str3;
                                    final AFLambdaS340S0000000_42 onSuccess = AFLambdaS340S0000000_42.get$arr$(268);
                                    final AFLambdaS340S0000000_42 onFail = AFLambdaS340S0000000_42.get$arr$(269);
                                    Intrinsics.checkNotNullParameter(version, "version");
                                    Intrinsics.checkNotNullParameter(url, "url");
                                    Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                                    Intrinsics.checkNotNullParameter(onFail, "onFail");
                                    AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(url);
                                    absDownloadTaskWith.savePath(C16E5.LIZ);
                                    absDownloadTaskWith.autoDeleteAfterFailed(true);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(version);
                                    sb.append(".zip");
                                    absDownloadTaskWith.name(StringBuilderCache.release(sb));
                                    absDownloadTaskWith.needCommonParams(true);
                                    absDownloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.16E7
                                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onSuccessed(DownloadInfo downloadInfo) {
                                        }
                                    });
                                    absDownloadTaskWith.needUnzip(C16E5.LIZIZ, true, new IAutoUnzipListener() { // from class: X.16E6
                                        @Override // com.ss.android.ugc.aweme.download.component_api.listener.IAutoUnzipListener, X.InterfaceC1737520vCt
                                        public final void unZipFailed() {
                                            String str5 = C16E5.LIZ;
                                            Intrinsics.checkNotNullExpressionValue(str5, "<get-FILE_POI_MOB_CHECK_ZIP_DIR>(...)");
                                            C0HPY.LIZ(str5);
                                            onFail.invoke();
                                        }

                                        @Override // com.ss.android.ugc.aweme.download.component_api.listener.IAutoUnzipListener, X.InterfaceC1737520vCt
                                        public final void unZipSucceed(String str5) {
                                            String str6 = C16E5.LIZ;
                                            Intrinsics.checkNotNullExpressionValue(str6, "<get-FILE_POI_MOB_CHECK_ZIP_DIR>(...)");
                                            C0HPY.LIZ(str6);
                                            Keva.getRepo("poi_repo").storeString("poi_mob_check_local_version", version);
                                            onSuccess.invoke();
                                        }
                                    });
                                    absDownloadTaskWith.download(DownloadScene.ZIP);
                                    boolean z = SchemaCheckUtil.LIZ;
                                    SchemaCheckUtil.LIZ = true;
                                    return false;
                                }
                            });
                        }
                    });
                }
            }
        }
    }

    public static void LIZ(final String str) {
        if (str != null && str.length() != 0) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.167i
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objCreateFailure;
                    String str2 = str;
                    try {
                        if (C3155014c.LIZ()) {
                            SchemaCheckUtil.LIZIZ();
                            if (C16E5.LIZ().length() > 0) {
                                C20781916Du.LIZIZ();
                                if (C1498710ozi.LIZ != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        Uri uri = Uri.parse(str2);
                                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                                        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                                        for (String str3 : queryParameterNames) {
                                            jSONObject.put(str3, uri.getQueryParameter(str3));
                                        }
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rou5.sch22", "dohugratlisc", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                    InterfaceC1498720ozj interfaceC1498720ozj = C1498710ozi.LIZ;
                                    if (interfaceC1498720ozj != null) {
                                        interfaceC1498720ozj.LIZ("router_poi_ugc_rate_list", jSONObject);
                                    }
                                }
                            }
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.rou5.SchemaCheckUtil$handleUgcRateListSchema$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        C20781916Du.LIZ(thM1869exceptionOrNullimpl);
                    }
                }
            });
        }
    }
}
