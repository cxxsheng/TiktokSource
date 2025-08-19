package com.bytedance.bdp.appbase.ui.contextservice;

import X.C497340JVp;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.bdp.appbase.ui.AlertBeforeUnloadConfigService;
import com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView;
import com.bytedance.bdp.appbase.ui.diyui.FloatingViewManager;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.AlertBeforeUnloadConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogBeforeUnloadConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogContentData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS0S3210100_11;
import kotlin.jvm.internal.ALambdaS2S2200100_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class BasicUiService extends ContextService<BdpAppContext> {
    public static final C497340JVp Companion = new Object() { // from class: X.0JVp
    };
    public final BdpAppContext context;
    public final Lazy toastManager$delegate;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void showFloatingView(BdpFloatingView floatingView, FloatingViewManager.ShowFloatingViewCallback showFloatingViewCallback) {
        Intrinsics.checkNotNullParameter(floatingView, "floatingView");
    }

    public final BdpAppContext getContext() {
        return this.context;
    }

    public final ToastManager getToastManager() {
        return (ToastManager) this.toastManager$delegate.getValue();
    }

    public void disableAlertBeforeUnload() {
        getAppContext().getLog().i("BasicUiService", "#disableAlertBeforeUnload");
        ((AlertBeforeUnloadConfigService) this.context.getService(AlertBeforeUnloadConfigService.class)).setAlertBeforeUnloadConfig(null);
    }

    public ViewGroup getContainerView() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null && (window = currentActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup)) {
            return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        }
        return null;
    }

    public void hideToast() {
        getAppContext().getLog().i("BasicUiService", "#hideToast");
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 271));
    }

    public final boolean getHasMask(int i) {
        return getToastManager().getHasMask(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicUiService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.toastManager$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(217));
    }

    public void showToast(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        showToast((String) null, title, 0L, (String) null);
    }

    public final void showToast(BdpToast toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        BdpPool.runOnMain(new ALambdaS536S0200000_11(this, toast, 47));
    }

    public void showToast(String title, long j) {
        Intrinsics.checkNotNullParameter(title, "title");
        showToast((String) null, title, j, (String) null);
    }

    public void enableCustomDialogConfigBeforeUnload(CustomDialogBeforeUnloadConfig config, ResultCallback callback) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        getAppContext().getLog().i("BasicUiService", "#enableDialogConfigBeforeUnload");
        if (CharacterUtils.getStringLength(config.getTitle()) > 16) {
            callback.onFailed(2, "title is too long");
            return;
        }
        String errMsg = ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).enableAlertBeforeUnload(config.getTitle(), config.getCancelText(), config.getConfirmText());
        if (!TextUtils.isEmpty(errMsg)) {
            Intrinsics.checkNotNullExpressionValue(errMsg, "errMsg");
            callback.onFailed(2, errMsg);
        } else if (config.getContentData().isEmpty()) {
            callback.onFailed(2, "content is empty");
        } else {
            ((AlertBeforeUnloadConfigService) this.context.getService(AlertBeforeUnloadConfigService.class)).setCustomDialogConfig(config, new ALambdaS948S0100000_11(callback, 221));
        }
    }

    public BaseOperateResult showModal(BdpModalConfig modalConfig, BdpShowModalCallback callback) {
        Intrinsics.checkNotNullParameter(modalConfig, "modalConfig");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#showModal params=");
        sb.append(modalConfig.params);
        log.i("BasicUiService", StringBuilderCache.release(sb));
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            hostUIModal(currentActivity, modalConfig, callback);
            return BaseOperateResult.Companion.createOK();
        }
        return BaseOperateResult.Companion.createInternalError("Activity is null, can't get current activity");
    }

    public BaseOperateResult showActionSheet(String str, String[] strArr, BdpShowActionSheetCallback bdpShowActionSheetCallback) {
        return showActionSheet(str, strArr, null, null, bdpShowActionSheetCallback);
    }

    public void hostUIModal(Activity activity, BdpModalConfig modalConfig, BdpShowModalCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(modalConfig, "modalConfig");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal(activity, modalConfig, callback);
    }

    public void showToast(String title, long j, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        showToast((String) null, title, j, str);
    }

    public void updateCustomDialogDataBeforeUnload(String str, boolean z, List<CustomDialogContentData> contentData, ResultCallback callback) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        getAppContext().getLog().i("BasicUiService", "#updateCustomDialogDataBeforeUnload");
        ((AlertBeforeUnloadConfigService) this.context.getService(AlertBeforeUnloadConfigService.class)).updateCustomDialogData(str, z, contentData, new ALambdaS948S0100000_11(callback, 222));
    }

    public void showToast(String str, String title, long j, String str2) {
        Intrinsics.checkNotNullParameter(title, "title");
        showToast(str, title, j, str2, null, false, null);
    }

    public void showToast(String title, long j, String str, Activity activity) {
        Intrinsics.checkNotNullParameter(title, "title");
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#showToast title=");
        sb.append(title);
        log.i("BasicUiService", StringBuilderCache.release(sb));
        BdpPool.runOnMain(new ALambdaS2S2200100_11(this, activity, title, j, str, 0));
    }

    public BaseOperateResult showActionSheet(String str, String[] strArr, String str2, String str3, BdpShowActionSheetCallback bdpShowActionSheetCallback) {
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#showActionSheet params=");
        sb.append(str);
        log.i("BasicUiService", StringBuilderCache.release(sb));
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            hostUIActionSheet(currentActivity, str, strArr, str2, str3, bdpShowActionSheetCallback);
            return BaseOperateResult.Companion.createOK();
        }
        return BaseOperateResult.Companion.createInternalError("Activity is null, can't get current activity");
    }

    public void enableAlertBeforeUnload(BdpAppContext context, String str, String str2, String str3, ResultCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        getAppContext().getLog().i("BasicUiService", "#enableAlertBeforeUnload");
        String errMsg = ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).enableAlertBeforeUnload(str, str2, str3);
        if (TextUtils.isEmpty(errMsg)) {
            ((AlertBeforeUnloadConfigService) context.getService(AlertBeforeUnloadConfigService.class)).setAlertBeforeUnloadConfig(new AlertBeforeUnloadConfig(true, str, str2, str3));
            callback.onSucceed();
        } else {
            Intrinsics.checkNotNullExpressionValue(errMsg, "errMsg");
            callback.onFailed(2, errMsg);
        }
    }

    public void hostUIActionSheet(Activity activity, String str, String[] strArr, String str2, String str3, BdpShowActionSheetCallback bdpShowActionSheetCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showActionSheet(activity, str, strArr, str2, str3, bdpShowActionSheetCallback);
    }

    public void showToast(String str, String title, long j, String str2, String str3, boolean z, ResultCallback resultCallback) {
        Intrinsics.checkNotNullParameter(title, "title");
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#showToast title=");
        sb.append(title);
        sb.append(" mask=");
        sb.append(z);
        log.i("BasicUiService", StringBuilderCache.release(sb));
        BdpPool.runOnMain(new ALambdaS0S3210100_11(this, title, j, str2, str3, z, resultCallback, 0));
    }
}
