package com.ss.android.ugc.aweme.bullet.initialize;

import X.C0WR6;
import X.C1081320e8V;
import X.C1087670eIk;
import X.C1430450nDc;
import X.C1430480nDf;
import X.C1430490nDg;
import X.C1527100pjV;
import X.C1534570pvY;
import X.C1536460pyb;
import X.C1536470pyc;
import X.C1536570pym;
import X.C1566290qki;
import X.C20713715um;
import X.C20714015up;
import X.C537390Kve;
import X.C964960b6p;
import X.InterfaceC1084240eDD;
import X.InterfaceC20714115uq;
import X.InterfaceC830000WaR;
import Y.ACallableS399S0100000_12;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import android.webkit.WebView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imageformat.ImageFormatChecker;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.impl.AnnieXSheetAction;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXActionService;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.share.CommonSharePanel;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import defpackage.v2;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS112S1300000_20;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: classes38.dex */
public final class DefaultAnnieXActionService extends C1536570pym {

    /* loaded from: classes21.dex */
    public interface UploadScreenshotApi {
        @Multipart
        @POST("/seclink/v1/report/screenshot")
        Call<Object> reportImage(@Part("report_id") RequestBody requestBody, @Part("ts") RequestBody requestBody2, @Part("token") RequestBody requestBody3, @Part MultipartBody.Part part);
    }

    @Override // X.C1536570pym
    public final View.OnLongClickListener LJJLIL(final Context context, final C0WR6 config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!(context instanceof FragmentActivity)) {
            return null;
        }
        return new View.OnLongClickListener() { // from class: X.0WF7
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C0WF7.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C0WF7 c0wf7, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0wf7.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.DefaultAnnieXActionService$provideLongClickListener$1", "com_ss_android_ugc_aweme_bullet_initialize_DefaultAnnieXActionService$provideLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                c0wf7.getClass();
                boolean z = false;
                if (view instanceof WebView) {
                    WebView.HitTestResult hitTestResult = ((WebView) view).getHitTestResult();
                    Intrinsics.checkNotNullExpressionValue(hitTestResult, "getHitTestResult(...)");
                    if (hitTestResult.getType() == 5 || hitTestResult.getType() == 8) {
                        AnnieX.INSTANCE.getClass();
                        MonitorCenter monitorCenter = MonitorCenter.LIZJ;
                        monitorCenter.onEvent(config.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_press"), TuplesKt.to("event_source", "event_source_press_picture_panel")), null);
                        String extra = hitTestResult.getExtra();
                        if (NetworkUtils.LIZJ(extra)) {
                            DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                            DefaultAnnieXActionService defaultAnnieXActionService = this;
                            Context context2 = context;
                            C0WR6 c0wr6 = config;
                            DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                            Intrinsics.checkNotNull(extra);
                            defaultAnnieXActionService.getClass();
                            if (!c0wr6.LIZIZ) {
                                String string = context2.getString(R.string.__res_0x7f11b87f);
                                final ALambdaS112S1300000_20 aLambdaS112S1300000_20 = new ALambdaS112S1300000_20(c0wr6, defaultAnnieXActionService, context2, extra, 0);
                                duxActionSheetBuilder.addAction(string, null, new Function2<View, DialogFragment, Unit>(aLambdaS112S1300000_20) { // from class: X.0WF8
                                    public final Function2<View, DialogFragment, Unit> a;
                                    public long b;

                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        Intrinsics.checkNotNullParameter(aLambdaS112S1300000_20, "originListener");
                                        this.a = aLambdaS112S1300000_20;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Unit invoke(View view2, DialogFragment dialogFragment) {
                                        Intrinsics.checkNotNullParameter(view2, "view");
                                        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
                                        long jUptimeMillis = SystemClock.uptimeMillis();
                                        if (jUptimeMillis - this.b > 500) {
                                            this.b = jUptimeMillis;
                                            this.a.invoke(view2, dialogFragment);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                            String string2 = context2.getString(R.string.__res_0x7f11b87e);
                            final ALambdaS112S1300000_20 aLambdaS112S1300000_202 = new ALambdaS112S1300000_20(c0wr6, extra, defaultAnnieXActionService, context2, 1);
                            duxActionSheetBuilder.addAction(string2, null, new Function2<View, DialogFragment, Unit>(aLambdaS112S1300000_202) { // from class: X.0WF8
                                public final Function2<View, DialogFragment, Unit> a;
                                public long b;

                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    Intrinsics.checkNotNullParameter(aLambdaS112S1300000_202, "originListener");
                                    this.a = aLambdaS112S1300000_202;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Unit invoke(View view2, DialogFragment dialogFragment) {
                                    Intrinsics.checkNotNullParameter(view2, "view");
                                    Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                    if (jUptimeMillis - this.b > 500) {
                                        this.b = jUptimeMillis;
                                        this.a.invoke(view2, dialogFragment);
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                            duxActionSheetBuilder.build().show(((FragmentActivity) context).getSupportFragmentManager(), (String) null);
                            monitorCenter.onEvent(config.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_ui"), TuplesKt.to("event_source", "event_source_press_picture_panel")), null);
                            z = true;
                        }
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    @Override // X.C1536570pym
    public final void LJJLIIIJLLLLLLLZ(Context context, C1534570pvY copyData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(copyData, "copyData");
        String str = copyData.LIZ;
        if (str != null && str.length() != 0) {
            TMClipboardSuiteAbWrapper.setPrimaryClip((ClipboardManager) context.getSystemService("clipboard"), TokenCert.Companion.with("bpea-crossplatform_select_menu_clipboard"), ClipData.newPlainText(str, str));
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getString(R.string.__res_0x7f11b885), null, null, 0, true, null, false, 204, null);
        }
    }

    public static void LJJZ(final Context context, InterfaceC830000WaR interfaceC830000WaR) {
        DownloadScene downloadScene;
        final C537390Kve listener = interfaceC830000WaR.getListener();
        C20714015up c20714015up = new C20714015up(interfaceC830000WaR.getUrl());
        c20714015up.LIZ.LIZIZ = 1;
        AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.0Kvd
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) throws Throwable {
                if (downloadInfo != null) {
                    String savePath = downloadInfo.getSavePath();
                    String name = downloadInfo.getName();
                    if (savePath != null && savePath.length() != 0 && name != null && name.length() != 0) {
                        File file = new File(savePath, name);
                        ImageFormat imageFormat = ImageFormatChecker.getImageFormat(file.getAbsolutePath());
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        String path = file.getPath();
                        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(imageFormat.getFileExtension());
                        if (mimeTypeFromExtension == null) {
                            mimeTypeFromExtension = "image/jpeg";
                        }
                        C532070Kn4.LIZ(applicationContext, path, name2, mimeTypeFromExtension);
                        Task.call(new ACallableS399S0100000_12(listener, file, 9), Task.UI_THREAD_EXECUTOR);
                        return;
                    }
                }
                C537390Kve c537390Kve = listener;
                if (c537390Kve != null) {
                    new Throwable("download file path is null");
                    c537390Kve.LIZ();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                C537390Kve c537390Kve = listener;
                if (c537390Kve != null) {
                    c537390Kve.LIZ();
                }
            }
        };
        C20713715um c20713715um = c20714015up.LIZ;
        c20713715um.LJFF = absDownloadListener;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = c20713715um.LIZ;
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start download, data: ");
        sb.append(c20713715um);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "DefaultAnnieXActionService");
        String absolutePath = c20713715um.LIZJ;
        if (!StringExtKt.isNotNullOrEmpty(absolutePath) || absolutePath == null) {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
                absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
            } else {
                absolutePath = null;
            }
        }
        String strGuessFileName = c20713715um.LIZLLL;
        if (!StringExtKt.isNotNullOrEmpty(strGuessFileName) || strGuessFileName == null) {
            strGuessFileName = URLUtil.guessFileName(str, null, null);
        }
        if (c20713715um.LIZIZ == 1) {
            downloadScene = DownloadScene.IMAGE;
        } else {
            downloadScene = DownloadScene.DEFAULT;
        }
        AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(str);
        absDownloadTaskWith.savePath(absolutePath);
        absDownloadTaskWith.name(strGuessFileName);
        absDownloadTaskWith.monitorScene("cross_platform_action_service_download");
        final IDownloadListener iDownloadListener = c20713715um.LJFF;
        if (iDownloadListener != null) {
            if (c20713715um.LJ) {
                absDownloadTaskWith.mainThreadListener(new IDownloadListener(iDownloadListener) { // from class: X.12O6
                    public final IDownloadListener a;
                    public long b;

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFirstStart(DownloadInfo downloadInfo) {
                        this.a.onFirstStart(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFirstSuccess(DownloadInfo downloadInfo) {
                        this.a.onFirstSuccess(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onProgress(DownloadInfo downloadInfo) {
                        this.a.onProgress(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                        this.a.onRetry(downloadInfo, baseException);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    @Deprecated(message = "Deprecated in Java")
                    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                        this.a.onRetryDelay(downloadInfo, baseException);
                    }

                    {
                        Intrinsics.checkNotNullParameter(iDownloadListener, "listener");
                        this.a = iDownloadListener;
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onCanceled(DownloadInfo downloadInfo) {
                        Integer numValueOf;
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("on download canceled, id: ");
                        if (downloadInfo != null) {
                            numValueOf = Integer.valueOf(downloadInfo.getId());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(", duration: ");
                        sb2.append(SystemClock.uptimeMillis() - this.b);
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "DefaultAnnieXActionService");
                        this.a.onCanceled(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onPause(DownloadInfo downloadInfo) {
                        Integer numValueOf;
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("on download pause, id: ");
                        if (downloadInfo != null) {
                            numValueOf = Integer.valueOf(downloadInfo.getId());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "DefaultAnnieXActionService");
                        this.a.onPause(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onPrepare(DownloadInfo downloadInfo) {
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("on download prepare, entity: ");
                        sb2.append(downloadInfo);
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "DefaultAnnieXActionService");
                        this.b = SystemClock.uptimeMillis();
                        this.a.onPrepare(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onStart(DownloadInfo downloadInfo) {
                        Integer numValueOf;
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("on download start, id: ");
                        if (downloadInfo != null) {
                            numValueOf = Integer.valueOf(downloadInfo.getId());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "DefaultAnnieXActionService");
                        this.a.onStart(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        Integer numValueOf;
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("on download successed, id: ");
                        if (downloadInfo != null) {
                            numValueOf = Integer.valueOf(downloadInfo.getId());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(", duration: ");
                        sb2.append(SystemClock.uptimeMillis() - this.b);
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "DefaultAnnieXActionService");
                        this.a.onSuccessed(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        Integer numValueOf;
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("on download failed, id: ");
                        if (downloadInfo != null) {
                            numValueOf = Integer.valueOf(downloadInfo.getId());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(", duration: ");
                        sb2.append(SystemClock.uptimeMillis() - this.b);
                        sb2.append(", error: ");
                        sb2.append(baseException);
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.E, "DefaultAnnieXActionService");
                        this.a.onFailed(downloadInfo, baseException);
                    }
                });
            } else {
                absDownloadTaskWith.subThreadListener(new IDownloadListener(iDownloadListener) { // from class: X.12O6
                    public final IDownloadListener a;
                    public long b;

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFirstStart(DownloadInfo downloadInfo) {
                        this.a.onFirstStart(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFirstSuccess(DownloadInfo downloadInfo) {
                        this.a.onFirstSuccess(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onProgress(DownloadInfo downloadInfo) {
                        this.a.onProgress(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                        this.a.onRetry(downloadInfo, baseException);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    @Deprecated(message = "Deprecated in Java")
                    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                        this.a.onRetryDelay(downloadInfo, baseException);
                    }

                    {
                        Intrinsics.checkNotNullParameter(iDownloadListener, "listener");
                        this.a = iDownloadListener;
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onCanceled(DownloadInfo downloadInfo) {
                        Integer numValueOf;
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("on download canceled, id: ");
                        if (downloadInfo != null) {
                            numValueOf = Integer.valueOf(downloadInfo.getId());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(", duration: ");
                        sb2.append(SystemClock.uptimeMillis() - this.b);
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "DefaultAnnieXActionService");
                        this.a.onCanceled(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onPause(DownloadInfo downloadInfo) {
                        Integer numValueOf;
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("on download pause, id: ");
                        if (downloadInfo != null) {
                            numValueOf = Integer.valueOf(downloadInfo.getId());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "DefaultAnnieXActionService");
                        this.a.onPause(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onPrepare(DownloadInfo downloadInfo) {
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("on download prepare, entity: ");
                        sb2.append(downloadInfo);
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "DefaultAnnieXActionService");
                        this.b = SystemClock.uptimeMillis();
                        this.a.onPrepare(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onStart(DownloadInfo downloadInfo) {
                        Integer numValueOf;
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("on download start, id: ");
                        if (downloadInfo != null) {
                            numValueOf = Integer.valueOf(downloadInfo.getId());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "DefaultAnnieXActionService");
                        this.a.onStart(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        Integer numValueOf;
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("on download successed, id: ");
                        if (downloadInfo != null) {
                            numValueOf = Integer.valueOf(downloadInfo.getId());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(", duration: ");
                        sb2.append(SystemClock.uptimeMillis() - this.b);
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "DefaultAnnieXActionService");
                        this.a.onSuccessed(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        Integer numValueOf;
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("on download failed, id: ");
                        if (downloadInfo != null) {
                            numValueOf = Integer.valueOf(downloadInfo.getId());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(", duration: ");
                        sb2.append(SystemClock.uptimeMillis() - this.b);
                        sb2.append(", error: ");
                        sb2.append(baseException);
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.E, "DefaultAnnieXActionService");
                        this.a.onFailed(downloadInfo, baseException);
                    }
                });
            }
        }
        absDownloadTaskWith.download(downloadScene);
    }

    @Override // X.C1536570pym
    public final void LJJLIIJ(Context context, C1430490nDg moreData) {
        Activity activity;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moreData, "moreData");
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && (str = moreData.LIZ) != null) {
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("web");
            String string = context.getString(R.string.__res_0x7f11b887);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            builder.LJI(string);
            builder.LJ = str;
            builder.LJFF = str;
            builder.LJI = str;
            builder.LIZLLL = str;
            ShareDependService.LIZ.getClass();
            WebSharePackage webSharePackageLJJJIL = C1081320e8V.LIZ().LJJJIL(builder);
            if (webSharePackageLJJJIL != null) {
                String str2 = moreData.LIZIZ;
                if (str2 == null) {
                    str2 = "";
                }
                final String str3 = moreData.LIZJ;
                CommonSharePanel.Builder builder2 = new CommonSharePanel.Builder(activity, webSharePackageLJJJIL, C1087670eIk.LIZ(new InterfaceC1084240eDD() { // from class: X.15ul
                    @Override // X.InterfaceC1084240eDD
                    public final void LIZ(Context context2, SharePackage sharePackage) {
                        C1091790ePO.LIZ(sharePackage, context2);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void LIZIZ(Context context2, SharePackage sharePackage) {
                        C1091790ePO.LIZJ(sharePackage, context2);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context2) {
                        C1091790ePO.LIZIZ(this, sharePackage, context2);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void onChannelShare(String channelKey, boolean z, SharePackage sharePackage, Context context2) {
                        String str4;
                        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context2, "context");
                        if (z) {
                            str4 = "success";
                        } else {
                            str4 = "fail";
                        }
                        if (Intrinsics.areEqual(channelKey, "chat_merge")) {
                            channelKey = "chat";
                        }
                        AnnieX.INSTANCE.getClass();
                        MonitorCenter.LIZJ.onEvent(str3, MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_click"), TuplesKt.to("event_source", "event_source_share_panel"), TuplesKt.to("action_result", str4), TuplesKt.to("button_name", channelKey)), null);
                    }
                }, null, -1));
                ShareDependService.LIZ.getClass();
                ImChannel imChannelLJJJI = C1081320e8V.LIZ().LJJJI(webSharePackageLJJJIL, str2, -1, null);
                if (imChannelLJJJI != null) {
                    builder2.LIZIZ(imChannelLJJJI);
                }
                List<C1566290qki> list = moreData.LIZLLL;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        builder2.LIZLLL(new AnnieXSheetAction((C1566290qki) it.next()));
                    }
                }
                builder2.setSchemaType(11);
                new CommonSharePanel(builder2).LIZ(AFLambdaS399S0000000_41.get$arr$(25));
            }
        }
    }

    @Override // X.C1536570pym
    public final void LJJLJLI(final Context context, final C1527100pjV reportData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reportData, "reportData");
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        AnnieX.INSTANCE.getClass();
        MonitorCenter monitorCenter = MonitorCenter.LIZJ;
        String str = reportData.LIZ;
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_click"), TuplesKt.to("event_source", "event_source_seclink_report_btn"));
        Pair[] pairArr = new Pair[4];
        String str2 = reportData.LJFF;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to("argus_seclink_scene", str2);
        String str4 = reportData.LIZLLL;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[1] = TuplesKt.to("argus_container_trace_id", str4);
        String str5 = reportData.LJ;
        if (str5 == null) {
            str5 = "";
        }
        pairArr[2] = TuplesKt.to("argus_view_trace_id", str5);
        String str6 = reportData.LIZIZ;
        if (str6 != null) {
            str3 = str6;
        }
        pairArr[3] = TuplesKt.to("argus_report_url", str3);
        monitorCenter.onEvent(str, mapMapOf, MapsKt__MapsKt.mapOf(pairArr));
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title("系统将对当前页面进行截图，这将有助于举报通过");
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "拒绝", new DialogInterface.OnClickListener() { // from class: X.15uo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                DefaultAnnieXActionService defaultAnnieXActionService = this.a;
                Context context2 = context;
                String str7 = string;
                InterfaceC20714115uq interfaceC20714115uq = reportData;
                defaultAnnieXActionService.getClass();
                DefaultAnnieXActionService.LJJZZI(context2, str7, interfaceC20714115uq);
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "同意", new DialogInterface.OnClickListener() { // from class: X.15un
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                AhaUtil.Companion.getClass();
                final String str7 = string;
                final String str8 = strValueOf;
                final DefaultAnnieXActionService defaultAnnieXActionService = this.a;
                C0WV5.LIZ(new C0WV7() { // from class: X.0jga
                    @Override // X.C0WV7
                    public final void onFailure() {
                        HybridLogger.INSTANCE.e("DefaultAnnieXActionService", "capture screenshot failed", null, null);
                    }

                    @Override // X.C0WV7
                    public final void onSuccess(Bitmap bitmap) throws NoSuchAlgorithmException {
                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                        RequestBody requestBodyCreate = RequestBody.create(MediaType.get("text/plain"), str7);
                        RequestBody requestBodyCreate2 = RequestBody.create(MediaType.get("text/plain"), str8);
                        MediaType mediaType = MediaType.get("text/plain");
                        DefaultAnnieXActionService defaultAnnieXActionService2 = defaultAnnieXActionService;
                        String str9 = str7;
                        String str10 = str8;
                        defaultAnnieXActionService2.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str9);
                        sb.append('|');
                        sb.append(str10);
                        sb.append("|report");
                        String strRelease = StringBuilderCache.release(sb);
                        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                        byte[] bytes = strRelease.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        byte[] bArrDigest = messageDigest.digest(bytes);
                        StringBuilder sb2 = new StringBuilder();
                        for (byte b : bArrDigest) {
                            String str11 = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                            sb2.append(str11);
                        }
                        String string2 = sb2.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        RequestBody requestBodyCreate3 = RequestBody.create(mediaType, string2);
                        MultipartBody.Part partCreateFormData = MultipartBody.Part.createFormData("screenshot", "screenshot", RequestBody.create(MediaType.parse("image/png"), byteArrayOutputStream.toByteArray()));
                        DefaultAnnieXActionService.UploadScreenshotApi uploadScreenshotApi = (DefaultAnnieXActionService.UploadScreenshotApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://rc.zijieapi.com").create(DefaultAnnieXActionService.UploadScreenshotApi.class);
                        Intrinsics.checkNotNull(requestBodyCreate);
                        Intrinsics.checkNotNull(requestBodyCreate2);
                        Intrinsics.checkNotNull(requestBodyCreate3);
                        Intrinsics.checkNotNull(partCreateFormData);
                        uploadScreenshotApi.reportImage(requestBodyCreate, requestBodyCreate2, requestBodyCreate3, partCreateFormData).enqueue(new Callback<Object>() { // from class: X.0NUq
                            @Override // com.bytedance.retrofit2.Callback
                            public final void onResponse(Call<Object> call, SsResponse<Object> response) {
                                Intrinsics.checkNotNullParameter(call, "call");
                                Intrinsics.checkNotNullParameter(response, "response");
                            }

                            @Override // com.bytedance.retrofit2.Callback
                            public final void onFailure(Call<Object> call, Throwable t2) {
                                Intrinsics.checkNotNullParameter(call, "call");
                                Intrinsics.checkNotNullParameter(t2, "t");
                                HybridLogger.INSTANCE.e("DefaultAnnieXActionService", "upload screenshot failed", null, null);
                            }
                        });
                    }
                });
                DefaultAnnieXActionService defaultAnnieXActionService2 = this.a;
                Context context2 = context;
                String str9 = string;
                InterfaceC20714115uq interfaceC20714115uq = reportData;
                defaultAnnieXActionService2.getClass();
                DefaultAnnieXActionService.LJJZZI(context2, str9, interfaceC20714115uq);
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.cancelable(true);
        duxAlertDialogBuilder.show();
    }

    @Override // X.C1536570pym
    public final void LJJLL(Context context, C1430450nDc searchData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Bitmap bitmap = searchData.LIZIZ;
        if (bitmap != null) {
            VisualSearchParams visualSearchParams = new VisualSearchParams(null, null, null, null, null, null, null, "result", 0, Float.valueOf(-1.0f), null, null, 0, 0, Boolean.FALSE, null, null, 0, 0L, null, null, null, Boolean.FALSE, null, null, null, "scan", null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null);
            visualSearchParams.setPageType("result");
            visualSearchParams.setEnterFrom(searchData.LIZJ);
            visualSearchParams.setSearchFrom(searchData.LIZLLL);
            visualSearchParams.setEnterFromSecond("visual_longpress_h5");
            visualSearchParams.setShowBg(1);
            visualSearchParams.setShowSelector(1);
            ((ISearchService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchService.class))).LLLLLJLJLL(context, visualSearchParams, bitmap);
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://search");
        String str = searchData.LIZ;
        if (str == null) {
            str = "";
        }
        smartRouteBuildRoute.withParam("keyword", str);
        smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("enter_from", searchData.LIZJ);
        smartRouteBuildRoute.withParam("enter_method", searchData.LIZLLL);
        smartRouteBuildRoute.open();
    }

    public static void LJJZZI(Context context, String str, InterfaceC20714115uq interfaceC20714115uq) {
        String scene = interfaceC20714115uq.getScene();
        String strLIZIZ = interfaceC20714115uq.LIZIZ();
        String strLIZ = interfaceC20714115uq.LIZ();
        String url = interfaceC20714115uq.getUrl();
        ABManager aBManager = ABManager.getInstance();
        C1536470pyc c1536470pyc = C1536460pyb.LIZ;
        C1536470pyc c1536470pyc2 = (C1536470pyc) aBManager.getValueSafely(true, "seclink_report_page_config", 31744, C1536470pyc.class, c1536470pyc);
        if (c1536470pyc2 != null) {
            c1536470pyc = c1536470pyc2;
        }
        Uri uriBuild = Uri.parse(c1536470pyc.LIZIZ()).buildUpon().appendQueryParameter("report_id", str).appendQueryParameter(Scene.SCENE_SERVICE, scene).appendQueryParameter("view_trace_id", strLIZIZ).appendQueryParameter("container_trace_id", strLIZ).appendQueryParameter("report_url", url).build();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://webview?url=");
        sb.append(uriBuild);
        sb.append("&hide_nav_bar=1");
        BulletService.createIBulletServicebyMonsterPlugin(false).open(context, StringBuilderCache.release(sb));
    }

    @Override // X.C1536570pym
    public final List<C964960b6p> LJJLJ(Context context, Menu menu, C1430480nDf config) {
        String lowerCase;
        CharSequence title;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(config, "config");
        int size = menu.size();
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            MenuItem item = menu.getItem(i);
            if (item != null && (title = item.getTitle()) != null && (string = title.toString()) != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                lowerCase = string.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = "";
            }
            if (ArraysKt___ArraysKt.contains(new String[]{"复制", "拷贝", "copy"}, lowerCase)) {
                z = true;
            }
            if (ArraysKt___ArraysKt.contains(new String[]{"剪切", "cut", "粘贴", "paste"}, lowerCase)) {
                z2 = true;
            }
        }
        if (z && !z2) {
            ArrayList arrayList = new ArrayList();
            String string2 = context.getString(R.string.__res_0x7f11b884);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(new C964960b6p(string2, new ALambdaS254S0300000_31(this, context, config, 26)));
            if (config.LIZIZ) {
                String string3 = context.getString(R.string.__res_0x7f11b886);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                arrayList.add(new C964960b6p(string3, new ALambdaS253S0300000_30(this, context, config, 51)));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
