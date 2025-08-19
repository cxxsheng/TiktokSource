package com.ss.android.ugc.aweme.profile.cover;

import X.C19588611dh;
import X.C483580Ir3;
import Y.ACallableS425S0100000_38;
import Y.ACallableS429S0100000_42;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class VideoDownloadHelper extends AbsDownloadListener implements ByteXGenericLifecycleObserver {
    public final Activity a;
    public AwemeCancelableProgressDialog b;
    public String c;
    public String d;
    public String e;
    public int f;
    public Function1<? super String, Unit> g;
    public final Lazy h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onActivityDestroy();
        }
    }

    public final void LIZ() {
        AwemeCancelableProgressDialog awemeCancelableProgressDialog = this.b;
        if (awemeCancelableProgressDialog != null && awemeCancelableProgressDialog.isShowing()) {
            awemeCancelableProgressDialog.dismiss();
        }
        this.b = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onActivityDestroy() {
        ComponentCallbacks2 componentCallbacks2 = this.a;
        Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        ((LifecycleOwner) componentCallbacks2).getLifecycle().removeObserver(this);
        ((C19588611dh) this.h.getValue()).LIZLLL(this.a);
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo downloadInfo) {
        int downloadProcess;
        super.onProgress(downloadInfo);
        if (downloadInfo != null) {
            downloadProcess = downloadInfo.getDownloadProcess();
        } else {
            downloadProcess = 0;
        }
        this.f = downloadProcess;
        Task.call(new ACallableS425S0100000_38(this, 3), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        super.onSuccessed(downloadInfo);
        ((C19588611dh) this.h.getValue()).LIZLLL(this.a);
        if (downloadInfo != null) {
            Function1<? super String, Unit> function1 = this.g;
            if (function1 != null) {
                function1.invoke(downloadInfo.getTargetFilePath());
            }
            this.g = null;
        }
        LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoDownloadHelper(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.d = "";
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, LivePhotoEditExperiments.DEFAULT));
        String strLIZ = C483580Ir3.LIZ(activity);
        if (strLIZ != null) {
            File file = new File(strLIZ);
            if (!file.exists()) {
                file.mkdirs();
            }
        } else {
            strLIZ = null;
        }
        this.c = strLIZ;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        ((LifecycleOwner) activity).getLifecycle().addObserver(this);
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        super.onFailed(downloadInfo, baseException);
        ((C19588611dh) this.h.getValue()).LIZLLL(this.a);
        Task.call(new ACallableS429S0100000_42(this, 16), Task.UI_THREAD_EXECUTOR);
    }
}
