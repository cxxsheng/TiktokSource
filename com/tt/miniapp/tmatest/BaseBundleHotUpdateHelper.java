package com.tt.miniapp.tmatest;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.download.BdpDownloadCallback;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import com.tt.miniapp.process.manager.base.ProcessType;
import java.io.File;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS12S2400000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BaseBundleHotUpdateHelper {
    public static final BaseBundleHotUpdateHelper INSTANCE = new BaseBundleHotUpdateHelper();
    public static long bundleUpdateTime = -1;
    public static final HandlerThread mHandlerThread = new PthreadHandlerThreadV2("debug basebundle");
    public static final Lazy mHandler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(624));
    public static final AtomicInteger mPollingId = new AtomicInteger(0);

    private final Handler getMHandler() {
        return (Handler) mHandler$delegate.getValue();
    }

    public final void updateBaseBundle(Context context, Uri uri) {
        Long lValueOf;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        HandlerThread handlerThread = mHandlerThread;
        if (handlerThread.getState() == Thread.State.NEW) {
            ThreadMethodProxy.start(handlerThread);
        }
        QmiHandler.removeCallbacksAndMessages2(getMHandler(), null);
        String queryParameter = uri.getQueryParameter("server_url");
        String queryParameter2 = uri.getQueryParameter("restart_type");
        String queryParameter3 = uri.getQueryParameter("interval");
        if (queryParameter3 != null) {
            lValueOf = Long.valueOf(Long.parseLong(queryParameter3));
        } else {
            lValueOf = null;
        }
        String queryParameter4 = uri.getQueryParameter("times");
        if (queryParameter4 != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(queryParameter4));
        } else {
            numValueOf = null;
        }
        if (queryParameter != null && queryParameter2 != null && lValueOf != null && numValueOf != null) {
            showToast$default(this, context, "connect success", 0L, 4, null);
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS12S2400000_11(queryParameter, context, uri, queryParameter2, lValueOf, numValueOf, 1));
        } else {
            showToast$default(this, context, "schema error", 0L, 4, null);
        }
    }

    public final void restartMiniApp(Context context, String str) {
        Object next;
        Object next2;
        String appXContextCurrentUrl;
        MiniAppLaunchConfig bindLaunchConfig;
        BdpStartUpParam startUpParam;
        MiniAppViewService miniAppViewService;
        AppbrandViewWindowRoot viewWindowRoot;
        Iterator<T> it = MiniAppLaunchInfoPool.getUsingLaunchBindInfoList(ProcessType.Host).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((LaunchBindInfo) next).isForeground) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LaunchBindInfo launchBindInfo = (LaunchBindInfo) next;
        if (launchBindInfo != null) {
            BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(launchBindInfo.appId);
            if (appContextByAppId != null && (miniAppViewService = (MiniAppViewService) appContextByAppId.getService(MiniAppViewService.class)) != null && (viewWindowRoot = miniAppViewService.getViewWindowRoot()) != null) {
                appXContextCurrentUrl = viewWindowRoot.getCurrentPageUrl();
            } else {
                appXContextCurrentUrl = null;
            }
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("restartMiniApp found host schema= ");
                sb.append(launchBindInfo.launchInfo.getBindSchema());
                BdpLogger.d("BaseBundleHotUpdateHelper", StringBuilderCache.release(sb));
            }
        } else {
            Iterator<T> it2 = MiniAppLaunchInfoPool.getUsingLaunchBindInfoList(ProcessType.MiniAppX).iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (((LaunchBindInfo) next2).isForeground) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            launchBindInfo = (LaunchBindInfo) next2;
            if (launchBindInfo != null) {
                appXContextCurrentUrl = InnerMiniAppProcessBridge.getAppXContextCurrentUrl(launchBindInfo.appId);
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("restartMiniApp found appX schema= ");
                    sb2.append(launchBindInfo.launchInfo.getBindSchema());
                    BdpLogger.d("BaseBundleHotUpdateHelper", StringBuilderCache.release(sb2));
                }
            } else {
                return;
            }
        }
        SchemaInfo bindSchema = launchBindInfo.launchInfo.getBindSchema();
        if (bindSchema != null && (bindLaunchConfig = launchBindInfo.launchInfo.getBindLaunchConfig()) != null && (startUpParam = bindLaunchConfig.getStartUpParam()) != null) {
            MiniAppLaunchInfoPool.finishAllApp();
            Thread.sleep(500L);
            if (Intrinsics.areEqual(str, "current") && appXContextCurrentUrl != null && appXContextCurrentUrl.length() != 0) {
                SchemaInfo.Builder builder = new SchemaInfo.Builder(bindSchema.toUri());
                builder.appId(bindSchema.getAppId());
                builder.scene(bindSchema.getScene());
                builder.bdpLogLaunchFrom(bindSchema.getLaunchFrom());
                builder.bdpLogLocation(bindSchema.getLocation());
                if (appXContextCurrentUrl == null) {
                    appXContextCurrentUrl = "";
                }
                builder.startPageAndQuery(appXContextCurrentUrl, new HashMap());
                SchemaInfo schemaInfoBuild = builder.build();
                if (schemaInfoBuild != null) {
                    bindSchema = schemaInfoBuild;
                }
            }
            ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).open(bindSchema.toSchema(), startUpParam, null);
        }
    }

    private final void showToast(Context context, String str, long j) {
        ToastManager.Companion.getGlobalInstance().showToast(context, str, j);
        BdpLogger.i("BaseBundleHotUpdateHelper", str);
    }

    public final void downloadBaseBundle(JSONObject jSONObject, final Context context, BdpNetworkManager bdpNetworkManager, final String str) {
        showToast$default(this, context, "start to download", 0L, 4, null);
        try {
            bundleUpdateTime = jSONObject.optLong("updateTime");
            String downloadUrl = jSONObject.optString("url");
            File file = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "basebundle").getAbsolutePath(), "bundle.zip");
            BdpDownloadRequest.Builder builder = new BdpDownloadRequest.Builder(null, BdpFromSource.test);
            Intrinsics.checkNotNullExpressionValue(downloadUrl, "downloadUrl");
            builder.url(downloadUrl);
            builder.targetFile(file);
            bdpNetworkManager.queueDownload(builder.build(), new BdpDownloadCallback() { // from class: com.tt.miniapp.tmatest.BaseBundleHotUpdateHelper.downloadBaseBundle.1
                @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                public void onCancel(int i, BdpDownloadRequest request) {
                    Intrinsics.checkNotNullParameter(request, "request");
                }

                @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                public void onProgress(int i, long j, long j2) {
                }

                @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                public void onStart(int i) {
                }

                @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                public void onFinish(int i, BdpDownloadRequest request, BdpDownloadResponse response) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.isSuccessful()) {
                        BaseBundleHotUpdateHelper baseBundleHotUpdateHelper = BaseBundleHotUpdateHelper.INSTANCE;
                        BaseBundleHotUpdateHelper.showToast$default(baseBundleHotUpdateHelper, context, "download success", 0L, 4, null);
                        MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
                        Context context2 = context;
                        miniAppBaseBundleManager.getClass();
                        MiniAppBaseBundleManager.LJFF().prepareDebugBaseBundle(context2);
                        baseBundleHotUpdateHelper.restartMiniApp(context, str);
                        return;
                    }
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("download fail, response=");
                        sb.append(response);
                        BdpLogger.d("BaseBundleHotUpdateHelper", StringBuilderCache.release(sb));
                    }
                    BaseBundleHotUpdateHelper.showToast$default(BaseBundleHotUpdateHelper.INSTANCE, context, "download fail", 0L, 4, null);
                }
            });
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tma.bas228", "dowbasbun", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("BaseBundleHotUpdateHelper", "parsing pooling response catch JSON error", e);
        }
    }

    public static /* synthetic */ void showToast$default(BaseBundleHotUpdateHelper baseBundleHotUpdateHelper, Context context, String str, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 0;
        }
        baseBundleHotUpdateHelper.showToast(context, str, j);
    }

    public final void polling(final String str, final BdpNetworkManager bdpNetworkManager, final Context context, final String str2, final long j, final int i, final int i2) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BaseBundleHotUpdateHelper", "call polling");
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        do {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            Runnable runnable = new Runnable() { // from class: com.tt.miniapp.tmatest.BaseBundleHotUpdateHelper$polling$runnable$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strRelease;
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("BaseBundleHotUpdateHelper", "call runnable.run()");
                    }
                    try {
                        if (BaseBundleHotUpdateHelper.bundleUpdateTime > 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("?updateTime=");
                            sb.append(BaseBundleHotUpdateHelper.bundleUpdateTime);
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            strRelease = str;
                        }
                        BdpNetResponse bdpNetResponse = bdpNetworkManager.get((BdpAppContext) null, strRelease, BdpFromSource.test, new HashMap(), j);
                        if (i2 == BaseBundleHotUpdateHelper.mPollingId.get()) {
                            if (bdpNetResponse.isSuccessful()) {
                                intRef.element = i;
                                if (DebugUtil.DEBUGLOG) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("response is success, response=");
                                    sb2.append(bdpNetResponse);
                                    BdpLogger.d("BaseBundleHotUpdateHelper", StringBuilderCache.release(sb2));
                                }
                                countDownLatch.countDown();
                                JSONObject jSONObjectJsonBody = bdpNetResponse.jsonBody();
                                if (jSONObjectJsonBody != null && jSONObjectJsonBody.has("url")) {
                                    BaseBundleHotUpdateHelper.INSTANCE.downloadBaseBundle(jSONObjectJsonBody, context, bdpNetworkManager, str2);
                                    return;
                                } else {
                                    if (DebugUtil.DEBUGLOG) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("json is null or empty, json=");
                                        sb3.append(jSONObjectJsonBody);
                                        BdpLogger.d("BaseBundleHotUpdateHelper", StringBuilderCache.release(sb3));
                                        return;
                                    }
                                    return;
                                }
                            }
                            intRef.element--;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("response is fail, response=");
                            sb4.append(bdpNetResponse);
                            BdpLogger.e("BaseBundleHotUpdateHelper", StringBuilderCache.release(sb4));
                            return;
                        }
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("BaseBundleHotUpdateHelper", "receive old response, no handle");
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.tma.BaseBundleHotUpdateHelper$polling$runnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("BaseBundleHotUpdateHelper", "GET request catch exception", e);
                        }
                    }
                }
            };
            if (i2 != mPollingId.get()) {
                BdpLogger.w("BaseBundleHotUpdateHelper", "another polling insert, stop");
                return;
            } else {
                getMHandler().post(runnable);
                countDownLatch.await(j, TimeUnit.MILLISECONDS);
            }
        } while (intRef.element > 0);
        BdpLogger.w("BaseBundleHotUpdateHelper", "Failed abort count reached, end polling");
        QmiHandler.removeCallbacksAndMessages2(getMHandler(), null);
    }
}
