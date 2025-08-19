package com.bytedance.bdp.app.miniapp.se.feedback;

import X.C0JEH;
import X.C0JEJ;
import X.C492990JEw;
import X.C493100JFh;
import X.InterfaceC493170JFo;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.se.feedback.FeedbackLogHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.thread.sync.Observable;
import com.tt.miniapphost.util.StorageUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class FeedbackLogHandler extends ContextService<MiniAppContext> {
    public List<InterfaceC493170JFo> mLoggers;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void upload() {
        ((FeedbackUploadHandler) getAppContext().getService(FeedbackUploadHandler.class)).showUploadingConfirmDialog();
    }

    public void log() {
        Observable observableCreate = Observable.create(new Runnable() { // from class: X.0JIN
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0, types: [X.0JIM] */
            @Override // java.lang.Runnable
            public final void run() {
                final FeedbackLogHandler feedbackLogHandler = this.a;
                C0JIQ.LIZ.LIZ(new AbstractBinderC1794210wgK() { // from class: X.0JIM
                    @Override // X.InterfaceC1794240wgN
                    public final void onSuccess(String str) {
                        feedbackLogHandler.startLog();
                    }

                    @Override // X.InterfaceC1794240wgN
                    public final void onFail(String str) {
                        feedbackLogHandler.setFeedbackSwitchOn(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), false);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("screen record can not start");
                        sb.append(str);
                        BdpLogger.e("tma_FeedbackLogHandler", StringBuilderCache.release(sb));
                    }
                });
            }
        });
        observableCreate.schudleOn(ThreadPools.longIO());
        observableCreate.subscribeSimple();
    }

    public void startLog() {
        Observable observableCreate = Observable.create(new Runnable() { // from class: X.0JFn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<InterfaceC493170JFo> it = this.a.mLoggers.iterator();
                while (it.hasNext()) {
                    it.next().log();
                }
            }
        });
        observableCreate.schudleOn(ThreadPools.longIO());
        observableCreate.subscribeSimple();
    }

    public boolean getSwitch() {
        if (!getAppContext().getAppInfo().isLocalTest() || !KVUtil.getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "feedback_config").getBoolean("is_open", false)) {
            return false;
        }
        return true;
    }

    public void stop() {
        Observable observableCreate = Observable.create(new Runnable() { // from class: X.0JFm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<InterfaceC493170JFo> it = this.a.mLoggers.iterator();
                while (it.hasNext()) {
                    it.next().stop();
                }
                this.a.mLoggers.clear();
                this.a.upload();
            }
        });
        observableCreate.schudleOn(ThreadPools.longIO());
        observableCreate.subscribeSimple();
        Observable observableCreate2 = Observable.create(new Runnable() { // from class: X.0JIO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1794270wgQ c1794270wgQ = C0JIQ.LIZ;
                new AbstractBinderC1794210wgK() { // from class: X.0JIP
                    @Override // X.InterfaceC1794240wgN
                    public final void onFail(String str) {
                    }

                    @Override // X.InterfaceC1794240wgN
                    public final void onSuccess(String str) {
                    }
                };
                if (c1794270wgQ.LIZ == null) {
                    c1794270wgQ.LIZ(null);
                } else {
                    c1794270wgQ.LIZIZ();
                }
            }
        });
        observableCreate2.schudleOn(ThreadPools.longIO());
        observableCreate2.subscribeSimple();
    }

    public final void LIZ() {
        this.mLoggers.add(new C0JEH(getAppContext()));
        this.mLoggers.add(new C493100JFh(getAppContext()));
        this.mLoggers.add(new C492990JEw(getAppContext()));
        this.mLoggers.add(new C0JEJ(getAppContext()));
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0JFl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                File file = new File(StorageUtil.getExternalCacheDir(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()), "TT/feedback");
                if (!file.exists()) {
                    file.mkdirs();
                }
                Iterator<InterfaceC493170JFo> it = this.a.mLoggers.iterator();
                while (it.hasNext()) {
                    it.next().init();
                }
            }
        });
    }

    public FeedbackLogHandler(MiniAppContext miniAppContext) {
        super(miniAppContext);
        this.mLoggers = new ArrayList();
        LIZ();
    }

    public void setSwitchOn(boolean z) {
        if (!z) {
            stop();
            return;
        }
        setFeedbackSwitchOn(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), true);
        if (this.mLoggers.size() <= 0) {
            LIZ();
        }
        log();
    }

    public void setFeedbackSwitchOn(Context context, boolean z) {
        KVUtil.getSharedPreferences(context, "feedback_config").edit().putBoolean("is_open", z).apply();
    }
}
