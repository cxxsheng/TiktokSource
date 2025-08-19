package com.ss.android.ugc.aweme.comment.helper.download;

import X.C05CI;
import X.C1053000dOp;
import X.C207636166t;
import android.app.Activity;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.experiment.CommentSaveImageNPESettings;
import com.ss.android.ugc.aweme.comment.helper.download.CmtImageProgressDownloadListener;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes38.dex */
public class CmtImageProgressDownloadListener implements IDownloadListener {
    public final Context a;
    public final AwemeCancelableProgressDialog b;
    public AwemeCancelableProgressDialog c;
    public Function0<Unit> d;

    public CmtImageProgressDownloadListener(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = null;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(final DownloadInfo downloadInfo) {
        C207636166t.LIZIZ(downloadInfo);
        if (downloadInfo == null) {
            return;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.166r
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AwemeCancelableProgressDialog awemeCancelableProgressDialog = this.a.c;
                if (awemeCancelableProgressDialog != null) {
                    awemeCancelableProgressDialog.setProgress(downloadInfo.getDownloadProcess());
                }
                if (downloadInfo.getRealDownloadTime() > 30000) {
                    CmtImageProgressDownloadListener cmtImageProgressDownloadListener = this.a;
                    cmtImageProgressDownloadListener.LIZ(cmtImageProgressDownloadListener.a, false);
                    Function0<Unit> function0 = this.a.d;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Download->Download Image Timeout,download time is ");
                    sb.append(downloadInfo.getRealDownloadTime());
                    sb.append("ms");
                    C1053000dOp.LJ(StringBuilderCache.release(sb));
                }
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        String url;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download->onCancel ");
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        C1053000dOp.LJ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo downloadInfo) {
        String url;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download->onFirstStart ");
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo downloadInfo) {
        String url;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download->onFirstSuccess ");
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) {
        String url;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download->onPause ");
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) {
        String url;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download->onStart ");
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        if (!NetworkUtils.isNetworkAvailable(this.a)) {
            Function0<Unit> function0 = this.d;
            if (function0 != null) {
                function0.invoke();
            }
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.166u
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CmtImageProgressDownloadListener cmtImageProgressDownloadListener = this.a;
                    cmtImageProgressDownloadListener.LIZ(cmtImageProgressDownloadListener.a, false);
                    C1053000dOp.LJ("Download->Network not available");
                }
            });
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.comment.helper.download.CmtImageProgressDownloadListener$onPrepare$1", f = "CmtImageProgressDownloadListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.comment.helper.download.CmtImageProgressDownloadListener$onPrepare$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CmtImageProgressDownloadListener.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CmtImageProgressDownloadListener cmtImageProgressDownloadListener = CmtImageProgressDownloadListener.this;
                AwemeCancelableProgressDialog awemeCancelableProgressDialogShow = cmtImageProgressDownloadListener.b;
                if (awemeCancelableProgressDialogShow == null) {
                    Context context = cmtImageProgressDownloadListener.a;
                    awemeCancelableProgressDialogShow = AwemeCancelableProgressDialog.show(context, context.getString(R.string.__res_0x7f110a61));
                }
                cmtImageProgressDownloadListener.c = awemeCancelableProgressDialogShow;
                CmtImageProgressDownloadListener cmtImageProgressDownloadListener2 = CmtImageProgressDownloadListener.this;
                AwemeCancelableProgressDialog awemeCancelableProgressDialog = cmtImageProgressDownloadListener2.c;
                if (awemeCancelableProgressDialog != null) {
                    awemeCancelableProgressDialog.setCancelViewVisible(true, 1.0f, cmtImageProgressDownloadListener2.a);
                }
                final CmtImageProgressDownloadListener cmtImageProgressDownloadListener3 = CmtImageProgressDownloadListener.this;
                AwemeCancelableProgressDialog awemeCancelableProgressDialog2 = cmtImageProgressDownloadListener3.c;
                if (awemeCancelableProgressDialog2 != null) {
                    awemeCancelableProgressDialog2.setOnCancelViewListener(new C05CI() { // from class: X.166p
                        @Override // X.C05CI
                        public final void LIZ() {
                            CmtImageProgressDownloadListener cmtImageProgressDownloadListener4 = cmtImageProgressDownloadListener3;
                            cmtImageProgressDownloadListener4.LIZ(cmtImageProgressDownloadListener4.a, false);
                            Function0<Unit> function0 = cmtImageProgressDownloadListener3.d;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            C1053000dOp.LJ("Download->User Cancel Download");
                        }
                    });
                }
                AwemeCancelableProgressDialog awemeCancelableProgressDialog3 = CmtImageProgressDownloadListener.this.c;
                if (awemeCancelableProgressDialog3 != null) {
                    awemeCancelableProgressDialog3.setIndeterminate(false);
                }
                AwemeCancelableProgressDialog awemeCancelableProgressDialog4 = CmtImageProgressDownloadListener.this.c;
                if (awemeCancelableProgressDialog4 != null) {
                    awemeCancelableProgressDialog4.setProgress(0);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
        String url;
        ComponentActivity componentActivity;
        LifecycleCoroutineScope lifecycleScope;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download->onPrepare ");
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        if (((Boolean) CommentSaveImageNPESettings.LIZ.getValue()).booleanValue()) {
            Context context = this.a;
            if (!(context instanceof FragmentActivity) || (componentActivity = (ComponentActivity) context) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(componentActivity)) == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AnonymousClass1(null), 3, null);
            return;
        }
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS873S0100000_42(this, 128));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
        C207636166t.LIZJ(downloadInfo, baseException);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
        C207636166t.LIZLLL(downloadInfo, baseException);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        C207636166t.LIZ(downloadInfo, baseException);
        LIZ(this.a, false);
    }

    public final void LIZ(final Context context, final boolean z) {
        if (context != null) {
            final AwemeCancelableProgressDialog awemeCancelableProgressDialog = this.c;
            if (awemeCancelableProgressDialog != null) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0je3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context2 = context;
                        if ((context2 instanceof Activity) && !((Activity) context2).isFinishing() && awemeCancelableProgressDialog.isShowing()) {
                            awemeCancelableProgressDialog.dismiss();
                        }
                    }
                });
            }
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0joY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (z) {
                        DmtToast.makePositiveToast(context, R.string.__res_0x7f110a60).show();
                    } else {
                        DmtToast.makeNegativeToast(context, R.string.__res_0x7f110a5f).show();
                    }
                }
            });
        }
    }
}
