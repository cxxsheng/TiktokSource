package com.bytedance.minigame.merge.app.miniapp.core.event;

import android.os.Bundle;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameEventBridge {
    public static final MiniGameEventBridge INSTANCE = new MiniGameEventBridge();
    public static final Lazy ipcInterface$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(266));

    private final MiniGameEventListenerIpc getIpcInterface() {
        return (MiniGameEventListenerIpc) ipcInterface$delegate.getValue();
    }

    public final void onGameExit(String str) {
        dispatchEvent(str, "on_mini_game_exit", null);
    }

    public final void onGameDoPause(String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("game_interrupt", true);
        dispatchEvent(str, "on_mini_game_interrupt", bundle);
    }

    public final void onGameDoResume(String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("game_interrupt", false);
        dispatchEventAsync(str, "on_mini_game_interrupt", bundle);
    }

    public final void dispatchEventAsync(final String str, final String event, final Bundle bundle) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (str == null) {
            return;
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge.dispatchEventAsync.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MiniGameEventBridge.INSTANCE.dispatchEvent(str, event, bundle);
            }
        });
        builder.start();
    }

    public final Bundle dispatchEvent(String str, String event, Bundle bundle) {
        Intrinsics.checkNotNullParameter(event, "event");
        Bundle bundleDispatchEvent = null;
        if (str == null) {
            return null;
        }
        try {
            MiniGameEventListenerIpc ipcInterface = getIpcInterface();
            if (ipcInterface != null) {
                bundleDispatchEvent = ipcInterface.dispatchEvent(str, event, bundle);
                return bundleDispatchEvent;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.co.ev.min116", "dis2e", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniGameEventBridge", e);
        }
        return bundleDispatchEvent;
    }
}
