package com.bytedance.minigame.merge.appbase.service.shortcut;

import android.app.Activity;
import android.app.Dialog;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain;
import com.bytedance.minigame.merge.appbase.service.shortcut.chain.ProcessChainCheckStatus;
import com.bytedance.minigame.merge.appbase.service.shortcut.chain.ProcessChainInstall;
import com.bytedance.minigame.merge.appbase.service.shortcut.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.shortcut.experiment.AddShortcutExperiment;
import com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ShortcutManager {
    public final BdpAppContext context;
    public Dialog mGuideDialog;
    public final Lazy mHandlerThread$delegate;
    public final Lazy mInstallQueue$delegate;
    public volatile ShortcutEntity mLastAddFailEntity;
    public boolean mOpenSettingPage;
    public final String sPrefixShortcutThread;
    public final String sTAG;
    public final AtomicInteger sThreadNo;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.PERMISSION_DENY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.ShortcutManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.ROM_PERMISSION_DENY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.se.sho2.ShortcutManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FEATURE_UNSUPPORTED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.app.se.sho2.ShortcutManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.TIME_OUT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.app.se.sho2.ShortcutManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final BdpAppContext getContext() {
        return this.context;
    }

    public final class ShortcutInstallQueue {
        public final int STATUS_RUNNING = 1;
        public final int STATUS_RELEASE = 3;
        public final LinkedHashMap<String, ArrayList<ShortcutResultCallback>> mCallbackMap = new LinkedHashMap<>();
        public final Queue<ShortcutRequest> mRequest = new LinkedList();
        public final int STATUS_IDLE;
        public int mState = this.STATUS_IDLE;

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ResultType.values().length];
                try {
                    iArr[ResultType.INSTALL_SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.ShortcutManager$ShortcutInstallQueue$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private final int getState() {
            int i;
            synchronized (this) {
                i = this.mState;
            }
            return i;
        }

        private final boolean isAlive() {
            if (getState() != this.STATUS_RELEASE && ThreadMethodProxy.isAlive(ShortcutManager.this.getMHandlerThread())) {
                return true;
            }
            return false;
        }

        public final void release() {
            synchronized (this) {
                setState(this.STATUS_RELEASE);
                this.mCallbackMap.clear();
                this.mRequest.clear();
            }
        }

        private final void startInternal() {
            ShortcutRequest shortcutRequestPoll;
            if (!isAlive()) {
                BdpLogger.d(ShortcutManager.this.sTAG, "ShortcutInstallQueue has been release");
                return;
            }
            synchronized (this) {
                shortcutRequestPoll = this.mRequest.poll();
                if (shortcutRequestPoll != null) {
                    setState(this.STATUS_RUNNING);
                } else {
                    setState(this.STATUS_IDLE);
                }
            }
            final ShortcutRequest shortcutRequest = shortcutRequestPoll;
            if (shortcutRequest != null) {
                final ShortcutManager shortcutManager = ShortcutManager.this;
                BdpAppContext context = shortcutManager.getContext();
                Looper looper = shortcutManager.getMHandlerThread().getLooper();
                Intrinsics.checkNotNullExpressionValue(looper, "mHandlerThread.looper");
                new ProcessChainInstall(context, shortcutRequest, looper).proceed(new AbstractProcessChain.Callback() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutManager$ShortcutInstallQueue$startInternal$2$1
                    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain.Callback
                    public void onShowDialog() {
                        shortcutManager.showGuideDialog();
                        shortcutManager.mLastAddFailEntity = shortcutRequest.getShortcutEntity();
                    }

                    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain.Callback
                    public void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                        this.this$0.callbackAndPoll(shortcutRequest, ResultType.INSTALL_SUCCESS);
                    }

                    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain.Callback
                    public void onFail(ResultType resultType) {
                        Intrinsics.checkNotNullParameter(resultType, "resultType");
                        this.this$0.callbackAndPoll(shortcutRequest, resultType);
                        shortcutManager.mLastAddFailEntity = shortcutRequest.getShortcutEntity();
                    }
                });
            }
        }

        private final void setState(int i) {
            synchronized (this) {
                this.mState = i;
            }
        }

        public ShortcutInstallQueue() {
        }

        public final void start(ShortcutRequest request, ShortcutResultCallback shortcutResultCallback) {
            Intrinsics.checkNotNullParameter(request, "request");
            if (!isAlive()) {
                BdpLogger.d(ShortcutManager.this.sTAG, "ShortcutInstallQueue has been release");
                return;
            }
            enqueue(request, shortcutResultCallback);
            if (getState() == this.STATUS_RUNNING) {
                return;
            }
            startInternal();
        }

        private final void enqueue(ShortcutRequest shortcutRequest, ShortcutResultCallback shortcutResultCallback) {
            String identify = CustomShortcutManagerCompat.getShortcutIdentify(shortcutRequest.getShortcutEntity());
            ShortcutManager shortcutManager = ShortcutManager.this;
            synchronized (this) {
                if (!isAlive()) {
                    BdpLogger.d(shortcutManager.sTAG, "ShortcutInstallQueue has been release");
                    return;
                }
                ArrayList<ShortcutResultCallback> arrayList = this.mCallbackMap.get(identify);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.mRequest.offer(shortcutRequest);
                    LinkedHashMap<String, ArrayList<ShortcutResultCallback>> linkedHashMap = this.mCallbackMap;
                    Intrinsics.checkNotNullExpressionValue(identify, "identify");
                    linkedHashMap.put(identify, arrayList);
                }
                if (shortcutResultCallback != null) {
                    arrayList.add(shortcutResultCallback);
                }
            }
        }

        public final void callbackAndPoll(ShortcutRequest shortcutRequest, ResultType resultType) {
            ArrayList<ShortcutResultCallback> arrayListRemove;
            String shortcutIdentify = CustomShortcutManagerCompat.getShortcutIdentify(shortcutRequest.getShortcutEntity());
            synchronized (this) {
                arrayListRemove = this.mCallbackMap.remove(shortcutIdentify);
            }
            ArrayList<ShortcutResultCallback> arrayList = arrayListRemove;
            if (arrayList != null) {
                ShortcutManager shortcutManager = ShortcutManager.this;
                Iterator<ShortcutResultCallback> it = arrayList.iterator();
                while (it.hasNext()) {
                    ShortcutResultCallback next = it.next();
                    if (WhenMappings.$EnumSwitchMapping$0[resultType.ordinal()] == 1) {
                        next.onSuccess(null);
                    } else {
                        next.onFail(shortcutManager.toSimpleFailType(resultType));
                    }
                }
                arrayList.clear();
            }
            startInternal();
        }
    }

    private final ShortcutInstallQueue getMInstallQueue() {
        return (ShortcutInstallQueue) this.mInstallQueue$delegate.getValue();
    }

    public final HandlerThread getMHandlerThread() {
        Object value = this.mHandlerThread$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mHandlerThread>(...)");
        return (HandlerThread) value;
    }

    public final void showGuideDialog() {
        if (AddShortcutExperiment.INSTANCE.isExp()) {
            showNewDialog();
        } else {
            showOldDialog();
        }
    }

    private final void addForeBackGroundListener() {
        ((ForeBackgroundService) this.context.getService(ForeBackgroundService.class)).registerForeBackgroundListener(new ForeBackgroundService.DefaultForeBackgroundListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutManager.addForeBackGroundListener.1
            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onBackground() {
                AppBrandLogger.d(ShortcutManager.this.sTAG, "onBackground");
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onForeground() {
                ShortcutManager shortcutManager = ShortcutManager.this;
                if (shortcutManager.mOpenSettingPage) {
                    shortcutManager.mOpenSettingPage = false;
                    shortcutManager.addShortcutAuto();
                }
            }
        });
    }

    public final void addShortcutAuto() {
        ShortcutService shortcutService = (ShortcutService) this.context.getService(ShortcutService.class);
        ShortcutEntity shortcutEntity = this.mLastAddFailEntity;
        if (shortcutEntity != null) {
            shortcutService.onlyAddShortcut(new ShortcutRequest(4, shortcutEntity), null);
            this.mLastAddFailEntity = null;
        }
    }

    private final void showOldDialog() {
        if (this.context.getCurrentActivity() == null) {
            return;
        }
        Dialog dialog = this.mGuideDialog;
        if (dialog != null && dialog.isShowing()) {
            return;
        }
        this.mGuideDialog = ShortcutGuideDialogUtil.showDialog(this.context, new OnShortcutDialogEventListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutManager.showOldDialog.1
            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.OnShortcutDialogEventListener
            public void onDialogShow() {
                ShortcutEventReporter.reportDialogShow(ShortcutManager.this.getContext());
            }

            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.OnShortcutDialogEventListener
            public void onClickEvent(int i) {
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            ShortcutEventReporter.reportDialogOption(ShortcutManager.this.getContext(), "back");
                            ShortcutManager.this.mGuideDialog = null;
                            return;
                        }
                        return;
                    }
                    ShortcutEventReporter.reportDialogOption(ShortcutManager.this.getContext(), "go_configuration");
                    ShortcutManager shortcutManager = ShortcutManager.this;
                    shortcutManager.mOpenSettingPage = true;
                    shortcutManager.mGuideDialog = null;
                    return;
                }
                ShortcutEventReporter.reportDialogOption(ShortcutManager.this.getContext(), "learn_more");
                ShortcutEventReporter.reportLearnMore(ShortcutManager.this.getContext());
            }
        });
    }

    private final void showNewDialog() {
        FragmentActivity fragmentActivity;
        Activity currentActivity = this.context.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        FragmentManager supportFragmentManager = null;
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        }
        if (!currentActivity.isFinishing() && !currentActivity.isDestroyed() && supportFragmentManager != null && !supportFragmentManager.isStateSaved()) {
            Dialog dialog = this.mGuideDialog;
            if (dialog != null && dialog.isShowing()) {
                return;
            }
            ShortcutPermissionGuideNewDialog shortcutPermissionGuideNewDialog = new ShortcutPermissionGuideNewDialog();
            this.mGuideDialog = shortcutPermissionGuideNewDialog.getDialog();
            Activity currentActivity2 = this.context.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            shortcutPermissionGuideNewDialog.showDialog((FragmentActivity) currentActivity2, new OnShortcutDialogEventListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutManager.showNewDialog.1
                @Override // com.bytedance.minigame.merge.appbase.service.shortcut.OnShortcutDialogEventListener
                public void onDialogShow() {
                    ShortcutEventReporter.reportDialogShow(ShortcutManager.this.getContext());
                }

                @Override // com.bytedance.minigame.merge.appbase.service.shortcut.OnShortcutDialogEventListener
                public void onClickEvent(int i) {
                    if (i != 1) {
                        if (i != 98) {
                            if (i == 99) {
                                ShortcutEventReporter.reportDialogOption(ShortcutManager.this.getContext(), "close");
                                ShortcutManager.this.mGuideDialog = null;
                                return;
                            }
                            return;
                        }
                        ShortcutEventReporter.reportDialogOption(ShortcutManager.this.getContext(), "back");
                        ShortcutManager.this.mGuideDialog = null;
                        return;
                    }
                    ShortcutEventReporter.reportDialogOption(ShortcutManager.this.getContext(), "go_configuration");
                    ShortcutManager shortcutManager = ShortcutManager.this;
                    shortcutManager.mOpenSettingPage = true;
                    shortcutManager.mGuideDialog = null;
                }
            });
        }
    }

    public final void release() {
        Dialog dialog;
        Dialog dialog2 = this.mGuideDialog;
        if (dialog2 != null && dialog2.isShowing() && (dialog = this.mGuideDialog) != null) {
            dialog.dismiss();
        }
        getMInstallQueue().release();
        try {
            ThreadMethodProxy.quitSafely(getMHandlerThread().getLooper());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.sho81", "rel", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e(this.sTAG, "release with exception", e);
        }
    }

    public final ShortcutResultCallback.ShortcutError toSimpleFailType(ResultType resultType) {
        int i = WhenMappings.$EnumSwitchMapping$0[resultType.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return ShortcutResultCallback.ShortcutError.FAIL;
                }
                return ShortcutResultCallback.ShortcutError.TIMEOUT;
            }
            return ShortcutResultCallback.ShortcutError.FEATURE_UNSUPPORTED;
        }
        return ShortcutResultCallback.ShortcutError.PERMISSION_DENY;
    }

    public ShortcutManager(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.sTAG = "ShortcutManager";
        this.sPrefixShortcutThread = "bdp_shortcut#";
        this.sThreadNo = new AtomicInteger();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.mHandlerThread$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS841S0100000_10(this, 100));
        this.mInstallQueue$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS841S0100000_10(this, 101));
        addForeBackGroundListener();
    }

    public final void install(ShortcutRequest request, ShortcutResultCallback shortcutResultCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        getMInstallQueue().start(request, shortcutResultCallback);
    }

    public final void checkStatus(ShortcutRequest request, final ShortcutResultCallback shortcutResultCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (getMHandlerThread().getLooper() == null) {
            if (shortcutResultCallback != null) {
                shortcutResultCallback.onFail(ShortcutResultCallback.ShortcutError.FAIL);
            }
        } else {
            BdpAppContext bdpAppContext = this.context;
            Looper looper = getMHandlerThread().getLooper();
            Intrinsics.checkNotNullExpressionValue(looper, "mHandlerThread.looper");
            new ProcessChainCheckStatus(bdpAppContext, request, looper).proceed(new AbstractProcessChain.Callback() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutManager.checkStatus.1
                @Override // com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain.Callback
                public void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                    ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                    if (shortcutResultCallback2 != null) {
                        shortcutResultCallback2.onSuccess(shortcutInfo);
                    }
                }

                @Override // com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain.Callback
                public void onFail(ResultType resultType) {
                    Intrinsics.checkNotNullParameter(resultType, "resultType");
                    ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                    if (shortcutResultCallback2 != null) {
                        shortcutResultCallback2.onFail(this.toSimpleFailType(resultType));
                    }
                }
            });
        }
    }
}
