package com.ss.android.excitingvideo.view;

import X.C1067503zi;
import X.C21456118rE;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.view.LoadingDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;
import org.json.JSONException;

/* loaded from: classes40.dex */
public final class LoadingDialogFragment extends DialogFragment implements SceneInterface {
    public static WeakReference<LoadingDialogFragment> dialogFragment;
    public Map<Integer, View> _$_findViewCache;
    public ExcitingAdParamsModel paramsModel;
    public boolean showProgress;
    public long startTimestamp;
    public int style;
    public CountDownTimer timer;
    public boolean useAppStype;
    public static final C21456118rE Companion = new C21456118rE();
    public static Map<String, Regex> regexMap = new LinkedHashMap();

    public static CountDownTimer android_os_CountDownTimer_fork_by_transmit_start(CountDownTimer countDownTimer) {
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
        }
        return countDownTimer.start();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = map.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) == null) {
                return null;
            }
            map.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/excitingvideo/view/LoadingDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LoadingDialogFragment";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public LoadingDialogFragment() {
        this(0, null);
    }

    private final void setProgress() {
        CountDownTimer countDownTimer = new CountDownTimer() { // from class: X.18wf
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    this.LIZ.setProgressBar(99);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            {
                super(2000L, 10L);
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
                this.LIZ.setProgressBar(RangesKt___RangesKt.coerceAtMost((int) (((2000 - j) / 2000.0f) * 100), 99));
            }
        };
        this.timer = countDownTimer;
        android_os_CountDownTimer_fork_by_transmit_start(countDownTimer);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (this.showProgress) {
            setProgressBar(100);
            super.dismissAllowingStateLoss();
        } else {
            super.dismissAllowingStateLoss();
        }
    }

    private final void fitStatusBar(Window window) {
        if (window == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
        window.setStatusBarColor(0);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120775);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) throws JSONException {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.useAppStype) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.u2a);
            Animation animation = view_$_findCachedViewById.getAnimation();
            if (animation != null) {
                animation.cancel();
            }
            view_$_findCachedViewById.setAnimation(null);
            CountDownTimer countDownTimer = this.timer;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.timer = null;
        }
        ExcitingSdkMonitorUtils.monitorLoadingDialog(this.paramsModel, "bdar_request_loading_hide", this.style, System.currentTimeMillis() - this.startTimestamp);
        super.onDismiss(dialog);
    }

    public final void setProgressBar(int i) {
        ((CircleProgressBar) _$_findCachedViewById(R.id.u2a)).setProgress(i);
        TextView textView = (TextView) _$_findCachedViewById(R.id.v3j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('%');
        textView.setText(StringBuilderCache.release(sb));
    }

    private final void tryShowAppStyle(Context context) {
        int style;
        C1067503zi c1067503ziCreateLoadingView;
        ColorDrawable colorDrawable;
        Window window;
        int i = this.style;
        LoadingDialogStyle loadingDialogStyle = LoadingDialogStyle.FULL_SCREEN_APP_STYLE;
        if (i != loadingDialogStyle.getStyle() && this.style != LoadingDialogStyle.CENTRAL_DIALOG_APP_STYLE.getStyle()) {
            return;
        }
        IAdHostUIDepend iAdHostUIDepend = (IAdHostUIDepend) ExtensionsKt.LIZ(IAdHostUIDepend.class);
        if (iAdHostUIDepend != null && (c1067503ziCreateLoadingView = iAdHostUIDepend.createLoadingView(context)) != null) {
            this.useAppStype = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) _$_findCachedViewById(R.id.f1n));
            ((ViewGroup) _$_findCachedViewById(R.id.f1n)).addView(c1067503ziCreateLoadingView);
            if (this.style == loadingDialogStyle.getStyle()) {
                colorDrawable = new ColorDrawable(ResourcesCompat.getColor(context.getResources(), R.color.__res_0x7f061700, null));
            } else {
                colorDrawable = new ColorDrawable(0);
            }
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setBackgroundDrawable(colorDrawable);
                return;
            }
            return;
        }
        if (this.style == loadingDialogStyle.getStyle()) {
            style = LoadingDialogStyle.FULL_SCREEN_NO_PROGRESS.getStyle();
        } else {
            style = LoadingDialogStyle.CENTRAL_DIALOG_NO_PROGRESS.getStyle();
        }
        this.style = style;
    }

    public LoadingDialogFragment(int i, ExcitingAdParamsModel excitingAdParamsModel) {
        this._$_findViewCache = new LinkedHashMap();
        this.style = i;
        this.paramsModel = excitingAdParamsModel;
        this.startTimestamp = System.currentTimeMillis();
    }

    public static final void onCreateView$lambda$0(LoadingDialogFragment this$0, DialogInterface dialogInterface) throws JSONException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startTimestamp = System.currentTimeMillis();
        ExcitingSdkMonitorUtils.monitorLoadingDialog(this$0.paramsModel, "bdar_request_loading_show", this$0.style, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if (context != null && this.style != LoadingDialogStyle.NO_LOADING.getStyle()) {
            ColorDrawable colorDrawable = new ColorDrawable(ResourcesCompat.getColor(context.getResources(), R.color.__res_0x7f061700, null));
            Drawable colorDrawable2 = new ColorDrawable(0);
            if (this.style == LoadingDialogStyle.CENTRAL_DIALOG_NO_PROGRESS.getStyle() || this.style == LoadingDialogStyle.CENTRAL_DIALOG_WITH_PROGRESS.getStyle()) {
                colorDrawable = new ColorDrawable(0);
                colorDrawable2 = ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f0843db, null);
            }
            if (this.style == LoadingDialogStyle.CENTRAL_DIALOG_WITH_PROGRESS.getStyle() || this.style == LoadingDialogStyle.FULL_SCREEN_WITH_PROGRESS.getStyle()) {
                this.showProgress = true;
            }
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setBackgroundDrawable(colorDrawable);
            }
            _$_findCachedViewById(R.id.f1n).setBackground(colorDrawable2);
            tryShowAppStyle(context);
            if (this.useAppStype) {
                return;
            }
            if (this.showProgress) {
                setProgress();
                return;
            }
            _$_findCachedViewById(R.id.v3j).setVisibility(8);
            CircleProgressBar progressBar = (CircleProgressBar) _$_findCachedViewById(R.id.u2a);
            Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
            progressBar.f = true;
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(progressBar.getContext(), R.drawable.__res_0x7f081cbd);
            progressBar.setAnimation(animationLoadAnimation);
            progressBar.setBackground(ResourcesCompat.getDrawable(progressBar.getContext().getResources(), R.drawable.__res_0x7f081cbd, null));
            animationLoadAnimation.start();
            animationLoadAnimation.setDuration(2000L);
            animationLoadAnimation.setRepeatCount(-1);
            animationLoadAnimation.setRepeatMode(1);
            return;
        }
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        fitStatusBar(window);
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.18vt
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) throws JSONException {
                    LoadingDialogFragment.onCreateView$lambda$0(this.a, dialogInterface);
                }
            });
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d22b3, viewGroup, false);
    }
}
