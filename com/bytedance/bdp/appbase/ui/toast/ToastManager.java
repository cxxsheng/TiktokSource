package com.bytedance.bdp.appbase.ui.toast;

import X.C1CEJ;
import X.HandlerC473380Iab;
import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.settingservice.IBdpSettingService;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.appbase.ui.toast.BdpToastService;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS320S0300000_47;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ToastManager {
    public static final Companion Companion = new Companion();
    public static final ToastManager globalInstance = new ToastManager();
    public boolean pendingTimeoutMessage;
    public final ConcurrentHashMap<Integer, WeakReference<BdpToast>> toasts = new ConcurrentHashMap<>();
    public final Lazy handler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 273));
    public final Lazy minDuration$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(205));

    @JvmStatic
    public static final ToastManager getGlobalInstance() {
        return Companion.getGlobalInstance();
    }

    /* loaded from: classes28.dex */
    public static final class Companion {
        @JvmStatic
        public final ToastManager getGlobalInstance() {
            return ToastManager.globalInstance;
        }
    }

    private final HandlerC473380Iab getHandler() {
        return (HandlerC473380Iab) this.handler$delegate.getValue();
    }

    private final int getMinDuration() {
        return ((Number) this.minDuration$delegate.getValue()).intValue();
    }

    public final void clearToast() {
        runOnUiThread(new ALambdaS878S0100000_47(this, 71));
    }

    public final void hideToast() {
        runOnUiThread(new ALambdaS878S0100000_47(this, 72));
    }

    private final void cancelTimeoutLocked() {
        if (this.pendingTimeoutMessage) {
            QmiHandler.removeMessages2(getHandler(), 10000);
            this.pendingTimeoutMessage = false;
        }
    }

    public final void onVideoAdClose() {
        BdpLogger.d("ToastManager", "#onVideoAdClose");
        runOnUiThread(new ALambdaS878S0100000_47(this, 73));
    }

    public final void onVideoAdShow() {
        BdpLogger.d("ToastManager", "#onVideoAdShow");
        runOnUiThread(new ALambdaS878S0100000_47(this, 74));
    }

    public final void removeAllToast() {
        synchronized (this.toasts) {
            Iterator<WeakReference<BdpToast>> it = this.toasts.values().iterator();
            while (it.hasNext()) {
                BdpToast bdpToast = it.next().get();
                if (bdpToast != null) {
                    bdpToast.cancel();
                }
            }
            this.toasts.clear();
        }
    }

    private final boolean isSupportCustomToast(Context context) {
        if ((context instanceof Activity) && BdpToast.getContainerView((Activity) context) != null) {
            return true;
        }
        return false;
    }

    private final void runOnUiThread(final Function0<Unit> function0) {
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnUIThread(new Runnable() { // from class: X.0JaC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    public final void addToast(BdpToast bdpToast) {
        int iHashCode = bdpToast.hashCode();
        this.toasts.put(Integer.valueOf(iHashCode), new WeakReference<>(bdpToast));
        if (getMinDuration() > 0) {
            setTimeoutLock(getMinDuration(), iHashCode);
        }
    }

    public final boolean getHasMask(int i) {
        BdpToast bdpToast;
        WeakReference<BdpToast> weakReference = this.toasts.get(Integer.valueOf(i));
        if (weakReference == null || (bdpToast = weakReference.get()) == null || !bdpToast.getHasMask()) {
            return false;
        }
        return true;
    }

    public final void removeToast(BdpToast bdpToast) {
        this.toasts.remove(Integer.valueOf(bdpToast.hashCode()));
        cancelTimeoutLocked();
    }

    private final long isToastShowDuration(BdpToast bdpToast) {
        if (!bdpToast.isShowing() || bdpToast.isAlreadyReported()) {
            return -1L;
        }
        long[] toastDuration = bdpToast.getToastDuration();
        Intrinsics.checkNotNullExpressionValue(toastDuration, "toastDuration");
        long j = toastDuration[0];
        long j2 = toastDuration[1];
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("duration = ");
            sb.append(j2);
            BdpLogger.d("ToastManager", StringBuilderCache.release(sb));
        }
        if (j == -1) {
            return -1L;
        }
        return j2;
    }

    public final void handleTimeoutLocked(int i) {
        BdpToast bdpToast;
        String contextId;
        if (this.pendingTimeoutMessage) {
            this.pendingTimeoutMessage = false;
            WeakReference<BdpToast> weakReference = this.toasts.get(Integer.valueOf(i));
            if (weakReference != null && (bdpToast = weakReference.get()) != null && !bdpToast.isBackground() && isToastShowDuration(bdpToast) >= getMinDuration() * 1000 && (contextId = bdpToast.getContextId()) != null && contextId.length() > 0) {
                ((IBdpScreenshotFeedbackService) BdpManager.getInst().getService(IBdpScreenshotFeedbackService.class)).checkRuntimeException(contextId, new IBdpScreenshotFeedbackService.VoucherParams(null, 3, null, null, null, null, null));
            }
        }
    }

    private final void setTimeoutLock(int i, int i2) {
        if (!this.pendingTimeoutMessage) {
            Message messageObtainMessage = getHandler().obtainMessage(10000);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "handler.obtainMessage(MSG_TIMEOUT_MSG)");
            messageObtainMessage.arg1 = i2;
            getHandler().sendMessageAtTime(messageObtainMessage, SystemClock.uptimeMillis() + ((i + 1) * 1000));
            this.pendingTimeoutMessage = true;
        }
    }

    public final void showToast(Context context, CharSequence text) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        showToast(context, text, 0L, null, null);
    }

    public final void showToast(Activity activity, BdpToast toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        runOnUiThread(new ALambdaS320S0300000_47(this, (ToastManager) new WeakReference(activity), (WeakReference<Activity>) toast, (BdpToast) 11));
    }

    public final void showToast(Context context, CharSequence text, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        showToast(context, text, j, null, null);
    }

    public final void checkAndReportPopupDuration(AppInfo appInfo, String str, String str2, ViewGroup viewGroup) {
        WeakReference<BdpToast> weakReference;
        BdpToast bdpToast;
        if (((IBdpSettingService) BdpManager.getInst().getService(IBdpSettingService.class)).getPopupDetectionSettings() == 0) {
            BdpLogger.d("ToastManager", "skip popup duration detecting");
            return;
        }
        BdpLogger.d("ToastManager", "start popup duration detecting");
        if (viewGroup != null && (weakReference = this.toasts.get(Integer.valueOf(viewGroup.hashCode()))) != null && (bdpToast = weakReference.get()) != null) {
            long jIsToastShowDuration = isToastShowDuration(bdpToast);
            if (jIsToastShowDuration != -1) {
                C1CEJ c1cej = new C1CEJ();
                c1cej.LIZIZ = jIsToastShowDuration;
                String title = bdpToast.getTitle();
                Intrinsics.checkNotNullExpressionValue(title, "toast.title");
                c1cej.LIZJ = title;
                c1cej.LIZLLL = bdpToast.getDuration();
                if (str == null) {
                    str = "";
                }
                c1cej.LIZ = str;
                if (str2 == null) {
                    str2 = "";
                }
                c1cej.LJ = str2;
                BdpLogger.d("ToastManager", "report popup detection result");
                BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_popup_detection", appInfo);
                builder.kv("page_path", c1cej.LIZ);
                builder.kv("duration", Long.valueOf(c1cej.LIZIZ));
                builder.kv("param_title", c1cej.LIZJ);
                builder.kv("param_duration", Long.valueOf(c1cej.LIZLLL));
                builder.kv("page_url", c1cej.LJ);
                builder.build().flush();
                bdpToast.setAlreadyReported();
            }
        }
    }

    public final void showToast(Context context, CharSequence text, long j, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        showToast(context, text, j, str, null);
    }

    public final void showToast(Context context, CharSequence text, long j, String str, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        showToast(null, context, text, j, str, null, viewGroup, false, null);
    }

    public final void showToast(final BdpAppContext bdpAppContext, Context context, final CharSequence text, final long j, final String str, final String str2, final ViewGroup viewGroup, final boolean z, final BdpToastService.CreateToastCallback createToastCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        final Context applicationContext = context.getApplicationContext();
        final boolean zIsSupportCustomToast = isSupportCustomToast(context);
        final WeakReference weakReference = null;
        if ((context instanceof Activity) && context != null) {
            weakReference = new WeakReference(context);
        }
        runOnUiThread(new Function0<Unit>() { // from class: com.bytedance.bdp.appbase.ui.toast.ToastManager.showToast.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Activity activity;
                if (zIsSupportCustomToast && bdpAppContext != null) {
                    this.removeAllToast();
                    WeakReference<Activity> weakReference2 = weakReference;
                    if (weakReference2 != null && (activity = weakReference2.get()) != null && !activity.isFinishing() && !activity.isDestroyed()) {
                        BdpToastService bdpToastService = (BdpToastService) bdpAppContext.getService(BdpToastService.class);
                        CharSequence charSequence = text;
                        long j2 = j;
                        String str3 = str;
                        String str4 = str2;
                        final boolean z2 = z;
                        final ViewGroup viewGroup2 = viewGroup;
                        final BdpToastService.CreateToastCallback createToastCallback2 = createToastCallback;
                        final ToastManager toastManager = this;
                        bdpToastService.makeText(activity, charSequence, j2, str3, str4, new BdpToastService.CreateToastCallback() { // from class: X.1CEL
                            @Override // com.bytedance.bdp.appbase.ui.toast.BdpToastService.CreateToastCallback
                            public final void onSucceed() {
                            }

                            @Override // com.bytedance.bdp.appbase.ui.toast.BdpToastService.CreateToastCallback
                            public final void onFailed(String message) {
                                Intrinsics.checkNotNullParameter(message, "message");
                                BdpToastService.CreateToastCallback createToastCallback3 = createToastCallback2;
                                if (createToastCallback3 != null) {
                                    createToastCallback3.onFailed("image is invalid");
                                }
                            }

                            @Override // com.bytedance.bdp.appbase.ui.toast.BdpToastService.CreateToastCallback
                            public final void onSucceed(BdpToast toast) {
                                Intrinsics.checkNotNullParameter(toast, "toast");
                                toast.setHasMask(z2);
                                toast.setGravity(17);
                                toast.setContainerView(viewGroup2);
                                final ToastManager toastManager2 = toastManager;
                                toast.setLifecycleCallback(new C1CES() { // from class: X.1CEQ
                                    @Override // X.C1CES
                                    public final void LIZ(BdpToast toast2) {
                                        Intrinsics.checkNotNullParameter(toast2, "toast");
                                        toastManager2.removeToast(toast2);
                                    }

                                    @Override // X.C1CES
                                    public final void LIZIZ(BdpToast toast2) {
                                        Intrinsics.checkNotNullParameter(toast2, "toast");
                                        toastManager2.addToast(toast2);
                                    }
                                });
                                toast.show();
                                BdpToastService.CreateToastCallback createToastCallback3 = createToastCallback2;
                                if (createToastCallback3 != null) {
                                    createToastCallback3.onSucceed();
                                }
                            }
                        });
                    }
                } else {
                    int i = 1;
                    if (((int) j) != 1) {
                        i = 0;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(applicationContext, text, i));
                    BdpToastService.CreateToastCallback createToastCallback3 = createToastCallback;
                    if (createToastCallback3 != null) {
                        createToastCallback3.onSucceed();
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
