package com.bytedance.minigame.merge.appbase.service.shortcut.chain;

import android.app.Application;
import android.os.Looper;
import android.os.Message;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutEventReporter;
import com.bytedance.minigame.merge.appbase.service.shortcut.SystemShortcutDialogWatcher;
import com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain;
import com.bytedance.minigame.merge.appbase.service.shortcut.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess;
import com.bytedance.minigame.merge.appbase.service.shortcut.processer.ProcessInstall;
import com.bytedance.minigame.merge.appbase.service.shortcut.processer.ProcessPermission;
import com.bytedance.minigame.merge.appbase.service.shortcut.processer.ProcessPrepare;
import com.bytedance.minigame.merge.appbase.service.shortcut.processer.ProcessStatusCheck;
import com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ProcessChainInstall extends AbstractProcessChain {
    public static final Companion Companion = new Companion();
    public boolean mHasShowGuideDialog;
    public int mStatus;
    public volatile boolean mSystemDialogShow;
    public SystemShortcutDialogWatcher mSystemShortcutDialogWatcher;
    public final String sTAG;

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.NATIVE_EXCEPTION.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.cha5.ProcessChainInstall$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FEATURE_UNSUPPORTED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.se.sho2.cha5.ProcessChainInstall$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.ROM_PERMISSION_DENY.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.app.se.sho2.cha5.ProcessChainInstall$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.INSTALL_FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.app.se.sho2.cha5.ProcessChainInstall$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.DEVICE_UNSUPPORTED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.app.se.sho2.cha5.ProcessChainInstall$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.PERMISSION_DENY.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.mi.me.app.se.sho2.cha5.ProcessChainInstall$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.TIME_OUT.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.b.mi.me.app.se.sho2.cha5.ProcessChainInstall$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.USER_CANCEL.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.b.mi.me.app.se.sho2.cha5.ProcessChainInstall$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.PROCESS_FINISH.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.b.mi.me.app.se.sho2.cha5.ProcessChainInstall$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NEED_UPDATE.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
                CatcherTrace.reportThrowable(e10, "c.b.mi.me.app.se.sho2.cha5.ProcessChainInstall$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.SAME_SHORTCUT.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
                CatcherTrace.reportThrowable(e11, "c.b.mi.me.app.se.sho2.cha5.ProcessChainInstall$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.INSTALL_SUCCESS.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
                CatcherTrace.reportThrowable(e12, "c.b.mi.me.app.se.sho2.cha5.ProcessChainInstall$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final int getStatus() {
        int i;
        synchronized (this) {
            i = this.mStatus;
        }
        return i;
    }

    private final void handleGuideDialog() {
        if (getRequest().isShowGuideDialog() && !this.mHasShowGuideDialog) {
            BdpLogger.i(this.sTAG, "handleGuideDailog");
            this.mHasShowGuideDialog = true;
            callbackShowDialogOnUIThread();
        }
    }

    private final void watchSystemDialog() {
        if (this.mSystemShortcutDialogWatcher == null) {
            this.mSystemShortcutDialogWatcher = new SystemShortcutDialogWatcher();
        }
        SystemShortcutDialogWatcher systemShortcutDialogWatcher = this.mSystemShortcutDialogWatcher;
        if (systemShortcutDialogWatcher != null) {
            systemShortcutDialogWatcher.setTargetActivity(getContext().getCurrentActivity());
        }
        SystemShortcutDialogWatcher systemShortcutDialogWatcher2 = this.mSystemShortcutDialogWatcher;
        if (systemShortcutDialogWatcher2 != null) {
            Application applicationContext = getContext().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            systemShortcutDialogWatcher2.startWatch(applicationContext, new SystemShortcutDialogWatcher.OnDialogStateChangedListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.chain.ProcessChainInstall.watchSystemDialog.1
                @Override // com.bytedance.minigame.merge.appbase.service.shortcut.SystemShortcutDialogWatcher.OnDialogStateChangedListener
                public void onHide() {
                    ProcessChainInstall.this.mSystemDialogShow = false;
                    QmiHandler.removeMessages2(ProcessChainInstall.this.getHandler$minigame_basic_release(), 1001);
                    QmiHandler.removeMessages2(ProcessChainInstall.this.getHandler$minigame_basic_release(), 1004);
                    BdpHandler handler$minigame_basic_release = ProcessChainInstall.this.getHandler$minigame_basic_release();
                    final ProcessChainInstall processChainInstall = ProcessChainInstall.this;
                    handler$minigame_basic_release.postDelayed(new Runnable() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.chain.ProcessChainInstall$watchSystemDialog$1$onHide$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (processChainInstall.getStatus() == 1) {
                                processChainInstall.onCompleted(ResultType.USER_CANCEL, null);
                            }
                        }
                    }, 500L);
                }

                @Override // com.bytedance.minigame.merge.appbase.service.shortcut.SystemShortcutDialogWatcher.OnDialogStateChangedListener
                public void onShow() {
                    ProcessChainInstall.this.mSystemDialogShow = true;
                    ProcessChainInstall.this.removeAndSendTimeoutMessage(20000L);
                    BdpLogger.i(ProcessChainInstall.this.sTAG, "onSystemDialog show");
                    ProcessChainInstall.this.removeMessage(1002);
                }
            });
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain
    public void onRelease() {
        Iterator<T> it = getMProcessList$minigame_basic_release().iterator();
        while (it.hasNext()) {
            ((AbstractProcess) it.next()).onRelease();
        }
        getMProcessList$minigame_basic_release().clear();
        SystemShortcutDialogWatcher systemShortcutDialogWatcher = this.mSystemShortcutDialogWatcher;
        if (systemShortcutDialogWatcher != null) {
            Application applicationContext = getContext().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            systemShortcutDialogWatcher.stopWatch(applicationContext);
        }
        sendMessage(1003, 500L);
    }

    private final void proceedInternal() {
        try {
            String str = this.sTAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current thread:");
            sb.append(ThreadMethodProxy.currentThread().getName());
            AppBrandLogger.d(str, StringBuilderCache.release(sb));
            if (!getRequest().isTriggerByMicroApk()) {
                ShortcutEventReporter.reportClick(getContext(), ShortcutEventReporter.getTriggerType(getRequest().getRequestCaller()));
            }
            AbstractProcess processInstall = new ProcessInstall(this, null);
            AbstractProcess processStatusCheck = new ProcessStatusCheck(this, processInstall);
            AbstractProcess processPermission = new ProcessPermission(this, processStatusCheck);
            AbstractProcess processPrepare = new ProcessPrepare(this, processPermission);
            getMProcessList$minigame_basic_release().add(processPrepare);
            getMProcessList$minigame_basic_release().add(processPermission);
            getMProcessList$minigame_basic_release().add(processStatusCheck);
            getMProcessList$minigame_basic_release().add(processInstall);
            processPrepare.proceed(null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.cha5.pro183", "pro26int1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e(this.sTAG, e);
            onCompleted(ResultType.NATIVE_EXCEPTION, e);
        }
    }

    public final void setStatus(int i) {
        synchronized (this) {
            this.mStatus = i;
        }
    }

    public final void removeAndSendTimeoutMessage(long j) {
        QmiHandler.removeMessages2(getHandler$minigame_basic_release(), 1001);
        sendMessage(1004, j);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain
    public void proceed(AbstractProcessChain.Callback callback) {
        super.proceed(callback);
        sendMessage(1000, 0L);
        sendMessage(1001, PageSessionHandleDelay.DEFAULT);
        watchSystemDialog();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain
    public boolean handleMessage(Message m2) {
        String str;
        Intrinsics.checkNotNullParameter(m2, "m");
        switch (m2.what) {
            case 1000:
                setStatus(1);
                proceedInternal();
                break;
            case 1001:
            case 1004:
                if (CustomShortcutManagerCompat.getShortcutState(getContext().getApplicationContext(), getRequest().getShortcutEntity()).exist) {
                    onCompleted(ResultType.INSTALL_SUCCESS, null);
                    break;
                } else {
                    ResultType resultType = ResultType.TIME_OUT;
                    if (m2.what == 1001) {
                        str = "timeout because no dialog show";
                    } else {
                        str = "timeout because user has no operation in 20s";
                    }
                    onCompleted(resultType, str);
                    break;
                }
            case 1002:
                handleGuideDialog();
                break;
            case 1003:
                releaseHandler();
                break;
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain
    public void onCompleted(ResultType res, Object obj) {
        String strRelease;
        Intrinsics.checkNotNullParameter(res, "res");
        String str = this.sTAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCompleted");
        sb.append(res);
        AppBrandLogger.d(str, StringBuilderCache.release(sb));
        setStatus(3);
        if (QmiHandler.hasMessages2(getHandler$minigame_basic_release(), 1001)) {
            QmiHandler.removeMessages2(getHandler$minigame_basic_release(), 1001);
        }
        if (QmiHandler.hasMessages2(getHandler$minigame_basic_release(), 1004)) {
            QmiHandler.removeMessages2(getHandler$minigame_basic_release(), 1004);
        }
        switch (WhenMappings.$EnumSwitchMapping$0[res.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                if (obj instanceof Throwable) {
                    strRelease = StackUtil.getStackInfoFromThrowable((Throwable) obj, 0, 5);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(": ");
                    sb2.append(obj);
                    strRelease = StringBuilderCache.release(sb2);
                }
                BdpAppContext context = getContext();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(res.getValue());
                sb3.append(strRelease);
                ShortcutEventReporter.reportResult(context, "fail", StringBuilderCache.release(sb3), ShortcutEventReporter.getTriggerType(getRequest().getRequestCaller()), "shortcut");
                if (res != ResultType.USER_CANCEL && res != ResultType.TIME_OUT) {
                    handleGuideDialog();
                }
                callbackFail(res);
                break;
            case 10:
            case 11:
            case 12:
                ShortcutEventReporter.reportResult(getContext(), "success", res.getValue(), ShortcutEventReporter.getTriggerType(getRequest().getRequestCaller()), "shortcut");
                callbackSuccess(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessChainInstall(BdpAppContext context, ShortcutRequest request, Looper looper) {
        super(context, request, looper);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.sTAG = "ProcessChainInstall";
    }
}
