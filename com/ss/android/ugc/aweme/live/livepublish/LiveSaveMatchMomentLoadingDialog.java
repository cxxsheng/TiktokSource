package com.ss.android.ugc.aweme.live.livepublish;

import X.C12IS;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.SpinnerProgressDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LiveSaveMatchMomentLoadingDialog extends DialogFragment implements IDownloadListener {
    public View closeBtn;
    public final C12IS listener;
    public ImageView progressView;
    public TextView progresstv;
    public final SpinnerProgressDrawable spinnerDrawable;
    public final DownloadTask task;
    public int taskId;

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onFirstStart(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onFirstSuccess(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onPause(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
    }

    public final C12IS getListener() {
        return this.listener;
    }

    public final SpinnerProgressDrawable getSpinnerDrawable() {
        return this.spinnerDrawable;
    }

    public final DownloadTask getTask() {
        return this.task;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onStart(DownloadInfo downloadInfo) {
        C12IS c12is = this.listener;
        if (c12is != null) {
            c12is.onStart();
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onCanceled(DownloadInfo downloadInfo) {
        dismissAllowingStateLoss();
        C12IS c12is = this.listener;
        if (c12is != null) {
            c12is.onCanceled();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onPrepare(DownloadInfo downloadInfo) {
        int id;
        if (downloadInfo != null) {
            id = downloadInfo.getId();
        } else {
            id = 0;
        }
        this.taskId = id;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onSuccessed(DownloadInfo downloadInfo) {
        dismissAllowingStateLoss();
        C12IS c12is = this.listener;
        if (c12is != null) {
            c12is.LIZ(downloadInfo);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout((int) UIUtils.dip2Px(window.getContext(), 104.0f), (int) UIUtils.dip2Px(window.getContext(), 88.0f));
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onProgress(DownloadInfo downloadInfo) {
        int downloadProcess;
        TextView textView = this.progresstv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progresstv");
            textView = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        int downloadProcess2 = 0;
        if (downloadInfo != null) {
            downloadProcess = downloadInfo.getDownloadProcess();
        } else {
            downloadProcess = 0;
        }
        sb.append(downloadProcess);
        sb.append('%');
        textView.setText(StringBuilderCache.release(sb));
        SpinnerProgressDrawable spinnerProgressDrawable = this.spinnerDrawable;
        if (downloadInfo != null) {
            downloadProcess2 = downloadInfo.getDownloadProcess();
        }
        spinnerProgressDrawable.setProgress(downloadProcess2);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        dismissAllowingStateLoss();
        C12IS c12is = this.listener;
        if (c12is != null) {
            c12is.onFail();
        }
    }

    public LiveSaveMatchMomentLoadingDialog(DownloadTask task, C12IS c12is) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.task = task;
        this.listener = c12is;
        this.spinnerDrawable = new SpinnerProgressDrawable();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kif);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.progressView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xwy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.progresstv = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.closeBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ImageView imageView = this.progressView;
        View view2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            imageView = null;
        }
        imageView.setImageDrawable(this.spinnerDrawable);
        View view3 = this.closeBtn;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
        } else {
            view2 = view3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 520));
        this.task.mainThreadListener(this);
        this.task.download();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout((int) UIUtils.dip2Px(getContext(), 104.0f), (int) UIUtils.dip2Px(getContext(), 88.0f));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d435f, viewGroup, false);
    }
}
