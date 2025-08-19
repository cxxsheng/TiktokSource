package com.ss.android.ugc.aweme.im.filescan;

import X.C0I88;
import X.C0L1B;
import X.C1745020vOz;
import X.C19586211dJ;
import X.C2376081Ht5;
import X.C536320Ktv;
import X.C536350Kty;
import X.InterfaceC536340Ktx;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.im.filescan.model.EnterFileDownloadAndScanParams;
import com.ss.android.ugc.aweme.im.filescan.setting.StoragePermissionExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS633S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FileDownloadAndScanViewModel extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public final EnterFileDownloadAndScanParams a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public volatile int e;
    public final MutableLiveData<Integer> f;
    public final MutableLiveData<Integer> g;
    public final C536320Ktv h;

    public final File Yk1() {
        String str = (String) this.b.getValue();
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return new File((String) value, str);
    }

    public final void Zk1() {
        if (C0L1B.LIZ(this.a.getFileType())) {
            this.f.postValue(6);
        } else {
            this.f.postValue(5);
        }
    }

    public final void bl1() {
        if (this.e != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pause taskId=");
            sb.append(this.e);
            IMLog.i(StringBuilderCache.release(sb));
            PlatformAbility.LIZIZ.getDownload().pause(this.e);
        }
    }

    public final void cl1() {
        if (this.e != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resume taskId=");
            sb.append(this.e);
            IMLog.i(StringBuilderCache.release(sb));
            PlatformAbility.LIZIZ.getDownload().resume(this.e);
        }
    }

    public final void dl1() {
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            el1();
            return;
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (((Boolean) StoragePermissionExp.LIZ.getValue()).booleanValue()) {
            InterfaceC536340Ktx permission = PlatformAbility.LIZIZ.getPermission();
            Intrinsics.checkNotNull(validTopActivity);
            permission.LJI(validTopActivity, new ALambdaS941S0100000_4(validTopActivity, 61), new ALambdaS633S0200000_12(validTopActivity, this, 5), new ALambdaS843S0100000_12(this, 143));
        } else {
            InterfaceC536340Ktx permission2 = PlatformAbility.LIZIZ.getPermission();
            Intrinsics.checkNotNull(validTopActivity);
            permission2.LIZLLL(validTopActivity, new ALambdaS941S0100000_4(validTopActivity, 62), new ALambdaS633S0200000_12(this, validTopActivity, 6));
        }
    }

    public final void el1() {
        String str = (String) this.b.getValue();
        C19586211dJ c19586211dJLIZIZ = PlatformAbility.LIZIZ.getDownload().LIZIZ(this.a.getUrl());
        c19586211dJLIZIZ.LIZIZ.name(str);
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        c19586211dJLIZIZ.LIZIZ.savePath((String) value);
        c19586211dJLIZIZ.LIZIZ.monitorScene("js_file_im_download_method_from_im");
        c19586211dJLIZIZ.LIZIZ.subThreadListener(this.h);
        this.e = c19586211dJLIZIZ.LJIILLIIL();
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0Ktv] */
    public FileDownloadAndScanViewModel(EnterFileDownloadAndScanParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 142));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(205));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(204));
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new IDownloadListener() { // from class: X.0Ktv
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCanceled entity:");
                sb.append(downloadInfo);
                IMLog.i(StringBuilderCache.release(sb));
                this.a.f.postValue(1);
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstStart(DownloadInfo downloadInfo) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFirstStart entity:");
                sb.append(downloadInfo);
                IMLog.i(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstSuccess(DownloadInfo downloadInfo) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFirstSuccess entity:");
                sb.append(downloadInfo);
                IMLog.i(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPause entity:");
                sb.append(downloadInfo);
                IMLog.i(StringBuilderCache.release(sb));
                this.a.f.postValue(3);
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPrepare entity:");
                sb.append(downloadInfo);
                IMLog.i(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStart entity:");
                sb.append(downloadInfo);
                IMLog.i(StringBuilderCache.release(sb));
                this.a.f.postValue(2);
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                int downloadProcess;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onProgress entity:");
                sb.append(downloadInfo);
                IMLog.LIZ(StringBuilderCache.release(sb));
                MutableLiveData<Integer> mutableLiveData = this.a.g;
                if (downloadInfo != null) {
                    downloadProcess = downloadInfo.getDownloadProcess();
                } else {
                    downloadProcess = 0;
                }
                mutableLiveData.postValue(Integer.valueOf(downloadProcess));
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSuccessed entity:");
                sb.append(downloadInfo);
                IMLog.i(StringBuilderCache.release(sb));
                this.a.e = 0;
                if (downloadInfo == null || downloadInfo.getSavePath() == null || downloadInfo.getName() == null) {
                    return;
                }
                File file = new File(downloadInfo.getSavePath(), downloadInfo.getName());
                AhaUtil.Companion.getClass();
                Object value = this.a.d.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                C2376081Ht5.LIZ(file, new File((String) value, downloadInfo.getName()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                this.a.Zk1();
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRetry entity:");
                sb.append(downloadInfo);
                sb.append(" e:");
                sb.append(baseException);
                IMLog.i(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRetryDelay entity:");
                sb.append(downloadInfo);
                sb.append(" e:");
                sb.append(baseException);
                IMLog.i(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFailed entity:");
                sb.append(downloadInfo);
                sb.append(" e:");
                sb.append(baseException);
                IMLog.i(StringBuilderCache.release(sb));
                this.a.f.postValue(4);
            }
        };
    }

    public final void al1(FileDownloadAndScanActivity context) {
        Integer value;
        Intrinsics.checkNotNullParameter(context, "context");
        Integer value2 = this.f.getValue();
        if ((value2 != null && value2.intValue() == 5) || ((value = this.f.getValue()) != null && value.intValue() == 6)) {
            AhaUtil.Companion.getClass();
            File file = Yk1();
            Intrinsics.checkNotNullParameter(file, "file");
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            Uri uriLIZ = C0I88.LIZ(ActivityStack.getTopActivity(), file);
            Intrinsics.checkNotNullExpressionValue(uriLIZ, "getFileProviderUri(...)");
            if (Build.VERSION.SDK_INT > 24) {
                intent.addFlags(1);
            }
            intent.addFlags(268435456);
            String str = (String) ((LinkedHashMap) C2376081Ht5.LIZ).get(C536350Kty.LIZIZ(file.getPath()));
            intent.setDataAndType(uriLIZ, str);
            if (str != null && str.length() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                return;
            } else {
                C1745020vOz.LJIIIIZZ(context, "没有找到打开该文件的应用程序", 0, 12);
                return;
            }
        }
        C1745020vOz.LJIIIIZZ(context, "请在文件下载完成后重试", 0, 12);
    }
}
