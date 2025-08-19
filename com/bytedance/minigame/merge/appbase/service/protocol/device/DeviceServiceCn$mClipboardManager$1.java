package com.bytedance.minigame.merge.appbase.service.protocol.device;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Patterns;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaClipboardService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.result.BpeaBaseOperateResult;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.result.BpeaExtendDataResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IClipboardManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DeviceServiceCn$mClipboardManager$1 implements IClipboardManager {
    public final /* synthetic */ BdpAppContext $context;
    public LifecycleObserver clipboardObserver;
    public boolean hasRegisteredChangeListener;
    public String lastGetClipboardData;
    public String lastSetClipboardData;
    public final /* synthetic */ DeviceServiceCn this$0;
    public long lastGetClipboardDataTimestamp = -1;
    public Set<Function1<String, Unit>> clipboardDataChangeListeners = new LinkedHashSet();

    private final void doRegisterClipboardContentChangeListener() {
        final DeviceServiceCn deviceServiceCn = this.this$0;
        ILifecycleObserver iLifecycleObserver = new ILifecycleObserver() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn$mClipboardManager$1$doRegisterClipboardContentChangeListener$observer$1
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_RESUME) {
                    final DeviceServiceCn$mClipboardManager$1 deviceServiceCn$mClipboardManager$1 = this.this$0;
                    if (deviceServiceCn$mClipboardManager$1.hasRegisteredChangeListener) {
                        final DeviceServiceCn deviceServiceCn2 = deviceServiceCn;
                        final long j = 200;
                        BdpPool.postLogic(200L, new Runnable() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn$mClipboardManager$1$doRegisterClipboardContentChangeListener$observer$1$stateChanged$getClipboardDataTask$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                Activity currentActivity = deviceServiceCn2.getAppContext().getCurrentActivity();
                                if (currentActivity != null && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_hasWindowFocus(currentActivity)) {
                                    BdpPool.postLogic(j, this);
                                    return;
                                }
                                final DeviceServiceCn$mClipboardManager$1 deviceServiceCn$mClipboardManager$12 = deviceServiceCn$mClipboardManager$1;
                                SimpleDataFetchListener<String> simpleDataFetchListener = new SimpleDataFetchListener<String>() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn$mClipboardManager$1$doRegisterClipboardContentChangeListener$observer$1$stateChanged$getClipboardDataTask$1$run$1
                                    @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                                    public void onCommonError(DataFetchResult<String> operateResult) {
                                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("getClipboardData error, errMgs=");
                                        sb.append(operateResult.getErrMsg());
                                        sb.append(", th=");
                                        sb.append(operateResult.getThrowable());
                                        BdpLogger.e("IClipboardManager", StringBuilderCache.release(sb));
                                    }

                                    @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                                    public void onSuccess(String str) {
                                        if (str != null && !TextUtils.equals(str, deviceServiceCn$mClipboardManager$12.lastSetClipboardData) && !TextUtils.equals(str, deviceServiceCn$mClipboardManager$12.lastGetClipboardData) && Patterns.WEB_URL.matcher(str).find()) {
                                            Iterator<T> it = deviceServiceCn$mClipboardManager$12.clipboardDataChangeListeners.iterator();
                                            while (it.hasNext()) {
                                                ((Function1) it.next()).invoke(str);
                                            }
                                            deviceServiceCn$mClipboardManager$12.lastGetClipboardData = str;
                                        }
                                    }
                                };
                                final DeviceServiceCn$mClipboardManager$1 deviceServiceCn$mClipboardManager$13 = deviceServiceCn$mClipboardManager$1;
                                deviceServiceCn$mClipboardManager$12.getClipboardData(simpleDataFetchListener, new Function1<ClipData, Boolean>() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn$mClipboardManager$1$doRegisterClipboardContentChangeListener$observer$1$stateChanged$getClipboardDataTask$1$run$2
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Boolean invoke(ClipData clipData) {
                                        boolean z;
                                        boolean z2;
                                        ClipData it = clipData;
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        boolean z3 = true;
                                        if (Build.VERSION.SDK_INT >= 31 && it.getDescription().getConfidenceScore("url") <= 0.0f) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (it.getDescription().getTimestamp() == deviceServiceCn$mClipboardManager$13.lastGetClipboardDataTimestamp) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (!z && !z2) {
                                            z3 = false;
                                        }
                                        return Boolean.valueOf(z3);
                                    }
                                });
                            }
                        });
                    }
                }
            }
        };
        this.$context.addLifeObserver(iLifecycleObserver);
        this.clipboardObserver = iLifecycleObserver;
    }

    public DeviceServiceCn$mClipboardManager$1(BdpAppContext bdpAppContext, DeviceServiceCn deviceServiceCn) {
        this.$context = bdpAppContext;
        this.this$0 = deviceServiceCn;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IClipboardManager
    public void registerClipboardContentChangeListener(Function1<? super String, Unit> clipboardDataChangeListener, boolean z) {
        Intrinsics.checkNotNullParameter(clipboardDataChangeListener, "clipboardDataChangeListener");
        if (z) {
            if (this.clipboardDataChangeListeners.isEmpty()) {
                doRegisterClipboardContentChangeListener();
                this.hasRegisteredChangeListener = true;
            }
            this.clipboardDataChangeListeners.add(clipboardDataChangeListener);
            return;
        }
        this.clipboardDataChangeListeners.remove(clipboardDataChangeListener);
        if (!this.clipboardDataChangeListeners.isEmpty()) {
            return;
        }
        LifecycleObserver lifecycleObserver = this.clipboardObserver;
        if (lifecycleObserver != null) {
            this.$context.removeLifeObserver(lifecycleObserver);
        }
        this.clipboardObserver = null;
        this.hasRegisteredChangeListener = false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IClipboardManager
    public void getClipboardData(SimpleDataFetchListener<String> clipboardDataFetchListener, Function1<? super ClipData, Boolean> function1) {
        ClipData primaryClip;
        Intrinsics.checkNotNullParameter(clipboardDataFetchListener, "clipboardDataFetchListener");
        try {
            Object systemService = this.$context.getApplicationContext().getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager clipboardManager = (ClipboardManager) systemService;
            if (this.this$0.getAppContext().getAppInfo().isInteractGame()) {
                BpeaExtendDataResult<ClipData> primaryClip2 = ((BdpBpeaClipboardService) BdpManager.getInst().getService(BdpBpeaClipboardService.class)).getPrimaryClip(clipboardManager, "bpea-miniapp_clipboard_data_getPrimaryClip");
                if (!primaryClip2.isSccuess()) {
                    clipboardDataFetchListener.onCompleted(DataFetchResult.Companion.createInternalError(primaryClip2.getErrMsg()));
                    return;
                }
                primaryClip = primaryClip2.getData();
            } else {
                primaryClip = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getClipboardDelegate().getPrimaryClip(clipboardManager, PrivacyTokenUtil.INSTANCE.getClipboardToken("cl.game.r"));
            }
            if (primaryClip != null && ((function1 == null || !function1.invoke(primaryClip).booleanValue()) && primaryClip.getItemCount() > 0)) {
                CharSequence text = primaryClip.getItemAt(0).getText();
                this.lastGetClipboardDataTimestamp = primaryClip.getDescription().getTimestamp();
                if (text != null) {
                    clipboardDataFetchListener.onCompleted(DataFetchResult.Companion.createOK(text.toString()));
                    return;
                }
            }
            clipboardDataFetchListener.onCompleted(DataFetchResult.Companion.createOK(""));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.app.se.pro12.dev.DeviceServiceCn$mClipboardManager$1", "getClipboardData", "java/lang/Throwable", ProfileManager.VERSION);
            clipboardDataFetchListener.onCompleted(DataFetchResult.Companion.createNativeException(th));
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.manager.IClipboardManager
    public void setClipboardData(String str, SimpleOperateListener setClipboardDataListener) {
        Intrinsics.checkNotNullParameter(setClipboardDataListener, "setClipboardDataListener");
        try {
            Object systemService = this.$context.getApplicationContext().getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager clipboardManager = (ClipboardManager) systemService;
            ClipData clip = ClipData.newPlainText(str, str);
            if (this.this$0.getAppContext().getAppInfo().isInteractGame()) {
                BdpBpeaClipboardService bdpBpeaClipboardService = (BdpBpeaClipboardService) BdpManager.getInst().getService(BdpBpeaClipboardService.class);
                Intrinsics.checkNotNullExpressionValue(clip, "clip");
                BpeaBaseOperateResult primaryClip = bdpBpeaClipboardService.setPrimaryClip(clipboardManager, clip, "bpea-miniapp_clipboard_data_setPrimaryClip");
                if (!primaryClip.isSccuess()) {
                    setClipboardDataListener.onCompleted(BaseOperateResult.Companion.createInternalError(primaryClip.getErrMsg()));
                    return;
                }
            } else {
                ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getClipboardDelegate().setPrimaryClip(clipboardManager, clip, PrivacyTokenUtil.INSTANCE.getClipboardToken("cl.game.w"));
            }
            this.lastSetClipboardData = str;
            setClipboardDataListener.onCompleted(BaseOperateResult.Companion.createOK());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.app.se.pro12.dev.DeviceServiceCn$mClipboardManager$1", "setClipboardData", "java/lang/Throwable", ProfileManager.VERSION);
            setClipboardDataListener.onCompleted(BaseOperateResult.Companion.createNativeException(th));
        }
    }
}
