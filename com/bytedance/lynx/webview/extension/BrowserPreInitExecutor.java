package com.bytedance.lynx.webview.extension;

import X.C21709919r4;
import X.InterfaceC1281310jL4;
import com.bytedance.lynx.webview.extension.BrowserPreInitExecutor;
import com.bytedance.lynx.webview.glue.TTWebProviderWrapper;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes21.dex */
public final class BrowserPreInitExecutor {
    public static volatile BrowserPreInitExecutor LIZIZ;
    public InterfaceC1281310jL4 LIZ;

    /* loaded from: classes41.dex */
    public enum PreInitAction {
        UN_PRE_INIT,
        START,
        ENSURE_FACTORY_PROVIDER_CREATE,
        CREATE_BROWSER_UI_EXECUTOR,
        INIT_BROWSER_DEPENDENCIES,
        PRE_INIT_BROWSER_PROCESS,
        FAILED_FINISH,
        SUCCESS_FINISH
    }

    public enum TaskThreadType {
        UIThread,
        AnyThread,
        PreInitFinish
    }

    public final void LIZJ() {
        LIZIZ(PreInitAction.START);
    }

    public static BrowserPreInitExecutor LIZ() {
        if (LIZIZ == null) {
            synchronized (BrowserPreInitExecutor.class) {
                if (LIZIZ == null) {
                    LIZIZ = new BrowserPreInitExecutor();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZIZ(PreInitAction preInitAction) {
        switch (C21709919r4.LIZ[preInitAction.ordinal()]) {
            case 1:
                this.LIZ.LIZ(new Runnable() { // from class: X.19qz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C21710019r5.LIZ().getClass();
                        if (!Setting.LIZLLL().LIZJ("sdk_start_web_engine_async", false)) {
                            C21704019q7.LIZLLL("[PreInit] PreInit Switch Off!");
                            BrowserPreInitExecutor.LIZ().LIZIZ(BrowserPreInitExecutor.PreInitAction.FAILED_FINISH);
                        } else if (C439990H7a.LIZLLL(TTWebContext.getInstance().LIZ)) {
                            C21704019q7.LIZLLL("[PreInit] Current Process is RendererProcess!");
                            BrowserPreInitExecutor.LIZ().LIZIZ(BrowserPreInitExecutor.PreInitAction.FAILED_FINISH);
                        } else {
                            BrowserPreInitExecutor.LIZ().LIZIZ(BrowserPreInitExecutor.PreInitAction.ENSURE_FACTORY_PROVIDER_CREATE);
                        }
                    }
                }, TaskThreadType.AnyThread);
                break;
            case 2:
                this.LIZ.LIZ(new Runnable() { // from class: X.19r0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C21710019r5 c21710019r5LIZ = C21710019r5.LIZ();
                        c21710019r5LIZ.getClass();
                        C21704019q7.LIZLLL("[interface] call ensureFactoryProviderCreateAnyThread ");
                        TTWebProviderWrapper tTWebProviderWrapperLJIIIZ = TTWebContext.getInstance().LIZIZ.LJIIIZ();
                        if (tTWebProviderWrapperLJIIIZ != null) {
                            tTWebProviderWrapperLJIIIZ.ensureFactoryProviderCreated();
                        } else {
                            C21704019q7.LIZIZ("[BrowserPreInit] TTWebProviderWrapper is null. Maybe we should call initTTWebView firstly.");
                        }
                        C21701719pk c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI;
                        c21710019r5LIZ.LIZ = c21701719pk;
                        if (c21701719pk != null) {
                            c21701719pk.ensureFactoryProviderCreated();
                        } else {
                            C21704019q7.LIZIZ("[BrowserPreInit] sdkToGlue is null. Maybe TTWebView init failed.");
                        }
                        c21710019r5LIZ.LIZIZ[BrowserPreInitExecutor.PreInitAction.ENSURE_FACTORY_PROVIDER_CREATE.ordinal()] = true;
                        BrowserPreInitExecutor.LIZ().LIZIZ(BrowserPreInitExecutor.PreInitAction.INIT_BROWSER_DEPENDENCIES);
                        BrowserPreInitExecutor.LIZ().LIZIZ(BrowserPreInitExecutor.PreInitAction.CREATE_BROWSER_UI_EXECUTOR);
                    }
                }, TaskThreadType.AnyThread);
                break;
            case 3:
                this.LIZ.LIZ(new Runnable() { // from class: X.19r2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C21710019r5 c21710019r5LIZ = C21710019r5.LIZ();
                        c21710019r5LIZ.getClass();
                        C21704019q7.LIZLLL("[interface] call CreateBrowserUITaskExecutor ");
                        C21701719pk c21701719pk = c21710019r5LIZ.LIZ;
                        if (c21701719pk != null) {
                            c21701719pk.CreateBrowserUITaskExecutor();
                            BrowserPreInitExecutor.LIZ().LIZIZ(BrowserPreInitExecutor.PreInitAction.PRE_INIT_BROWSER_PROCESS);
                            c21710019r5LIZ.LIZIZ[BrowserPreInitExecutor.PreInitAction.CREATE_BROWSER_UI_EXECUTOR.ordinal()] = true;
                        } else {
                            C21704019q7.LIZLLL("[PreInit] Failed! sdkToGlue is null");
                            BrowserPreInitExecutor.LIZ().LIZIZ(BrowserPreInitExecutor.PreInitAction.FAILED_FINISH);
                        }
                    }
                }, TaskThreadType.UIThread);
                break;
            case 4:
                this.LIZ.LIZ(new Runnable() { // from class: X.19r3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C21710019r5 c21710019r5LIZ = C21710019r5.LIZ();
                        c21710019r5LIZ.getClass();
                        C21704019q7.LIZLLL("[interface] call initAwBrowserDependencies ");
                        C21701719pk c21701719pk = c21710019r5LIZ.LIZ;
                        if (c21701719pk != null) {
                            c21701719pk.initAwBrowserDependencies();
                            BrowserPreInitExecutor.LIZ().LIZIZ(BrowserPreInitExecutor.PreInitAction.PRE_INIT_BROWSER_PROCESS);
                            c21710019r5LIZ.LIZIZ[BrowserPreInitExecutor.PreInitAction.INIT_BROWSER_DEPENDENCIES.ordinal()] = true;
                            return;
                        }
                        BrowserPreInitExecutor.LIZ().LIZIZ(BrowserPreInitExecutor.PreInitAction.FAILED_FINISH);
                    }
                }, TaskThreadType.AnyThread);
                break;
            case 5:
                this.LIZ.LIZ(new Runnable() { // from class: X.19r1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C21710019r5 c21710019r5LIZ = C21710019r5.LIZ();
                        c21710019r5LIZ.getClass();
                        C21704019q7.LIZLLL("[interface] call preInitAwBrowserAsync ");
                        if (c21710019r5LIZ.LIZ != null) {
                            if (c21710019r5LIZ.LIZIZ[BrowserPreInitExecutor.PreInitAction.CREATE_BROWSER_UI_EXECUTOR.ordinal()] && c21710019r5LIZ.LIZIZ[BrowserPreInitExecutor.PreInitAction.INIT_BROWSER_DEPENDENCIES.ordinal()]) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                c21710019r5LIZ.LIZ.preInitAwBrowserAsync();
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[PreInit] PreInit Success. Duration:");
                                sb.append(jCurrentTimeMillis2);
                                C21704019q7.LIZLLL(StringBuilderCache.release(sb));
                                BrowserPreInitExecutor.LIZ().LIZIZ(BrowserPreInitExecutor.PreInitAction.SUCCESS_FINISH);
                                return;
                            }
                            return;
                        }
                        BrowserPreInitExecutor.LIZ().LIZIZ(BrowserPreInitExecutor.PreInitAction.FAILED_FINISH);
                    }
                }, TaskThreadType.AnyThread);
                break;
            case 6:
            case 7:
                this.LIZ.LIZ(null, TaskThreadType.PreInitFinish);
                break;
        }
    }
}
