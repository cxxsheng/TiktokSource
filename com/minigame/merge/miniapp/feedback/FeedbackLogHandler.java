package com.minigame.merge.miniapp.feedback;

import X.C0JEL;
import X.C0JEQ;
import X.C0JG8;
import X.C0JRY;
import X.C1803860wvt;
import X.C484670Iso;
import X.C493130JFk;
import X.C493180JFp;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.util.ServiceUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.minigame.merge.miniapp.feedback.FeedbackLogHandler;
import com.minigame.merge.miniapphost.feedback.FeedbackRecordService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.StorageUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class FeedbackLogHandler extends ContextService<C484670Iso> {
    public List<C0JG8> mLoggers;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void upload() {
        ((FeedbackUploadHandler) getAppContext().getService(FeedbackUploadHandler.class)).showUploadingConfirmDialog();
    }

    public void log() {
        C1803860wvt c1803860wvt = new C1803860wvt(new Runnable() { // from class: X.0wgf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final FeedbackLogHandler feedbackLogHandler = this.a;
                C1794400wgd c1794400wgd = C1794440wgh.LIZ;
                AbstractBinderC1794340wgX abstractBinderC1794340wgX = new AbstractBinderC1794340wgX() { // from class: X.0JIL
                    @Override // X.InterfaceC1794370wga
                    public final void onSuccess(String str) {
                        feedbackLogHandler.startLog();
                    }

                    @Override // X.InterfaceC1794370wga
                    public final void onFail(String str) {
                        feedbackLogHandler.setFeedbackSwitchOn(HostAppInfoUtil.getHostApplication(), false);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("screen record can not start");
                        sb.append(str);
                        AppBrandLogger.e("tmg_FeedbackLogHandler", StringBuilderCache.release(sb));
                    }
                };
                if (c1794400wgd.LIZ == null) {
                    Application hostApplication = HostAppInfoUtil.getHostApplication();
                    ServiceUtil.safeStartService(hostApplication, new Intent(hostApplication, (Class<?>) FeedbackRecordService.class), c1794400wgd.LIZJ);
                    c1794400wgd.LIZIZ = abstractBinderC1794340wgX;
                    return;
                }
                c1794400wgd.LIZ();
            }
        });
        c1803860wvt.LIZ = ThreadPools.longIO();
        c1803860wvt.LIZ(null);
    }

    public void startLog() {
        C1803860wvt c1803860wvt = new C1803860wvt(new Runnable() { // from class: X.0JG7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<C0JG8> it = this.a.mLoggers.iterator();
                while (it.hasNext()) {
                    it.next().log();
                }
            }
        });
        c1803860wvt.LIZ = ThreadPools.longIO();
        c1803860wvt.LIZ(null);
    }

    public boolean getSwitch() {
        if (!getAppContext().e.isLocalTest() || !C0JRY.LIZIZ(HostAppInfoUtil.getHostApplication(), "feedback_config").getBoolean("is_open", false)) {
            return false;
        }
        return true;
    }

    public void stop() {
        C1803860wvt c1803860wvt = new C1803860wvt(new Runnable() { // from class: X.0JG6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<C0JG8> it = this.a.mLoggers.iterator();
                while (it.hasNext()) {
                    it.next().stop();
                }
                this.a.mLoggers.clear();
                this.a.upload();
            }
        });
        c1803860wvt.LIZ = ThreadPools.longIO();
        c1803860wvt.LIZ(null);
        C1803860wvt c1803860wvt2 = new C1803860wvt(new Runnable() { // from class: X.0wgg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1794400wgd c1794400wgd = C1794440wgh.LIZ;
                new AbstractBinderC1794340wgX() { // from class: X.0wgi
                    @Override // X.InterfaceC1794370wga
                    public final void onFail(String str) {
                    }

                    @Override // X.InterfaceC1794370wga
                    public final void onSuccess(String str) {
                    }
                };
                if (c1794400wgd.LIZ == null) {
                    Application hostApplication = HostAppInfoUtil.getHostApplication();
                    ServiceUtil.safeStartService(hostApplication, new Intent(hostApplication, (Class<?>) FeedbackRecordService.class), c1794400wgd.LIZJ);
                    c1794400wgd.LIZIZ = null;
                    return;
                }
                c1794400wgd.LIZIZ();
            }
        });
        c1803860wvt2.LIZ = ThreadPools.longIO();
        c1803860wvt2.LIZ(null);
    }

    public final void LIZ() {
        this.mLoggers.add(new C0JEQ(getAppContext()));
        this.mLoggers.add(new C493130JFk(getAppContext()));
        this.mLoggers.add(new C493180JFp(getAppContext()));
        this.mLoggers.add(new C0JEL(getAppContext()));
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0JFx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                File file = new File(StorageUtil.getExternalCacheDir(HostAppInfoUtil.getHostApplication()), "bdp/feedback/tmg");
                if (!file.exists()) {
                    file.mkdirs();
                }
                Iterator<C0JG8> it = this.a.mLoggers.iterator();
                while (it.hasNext()) {
                    it.next().init();
                }
            }
        });
    }

    public FeedbackLogHandler(C484670Iso c484670Iso) {
        super(c484670Iso);
        this.mLoggers = new ArrayList();
        LIZ();
    }

    public void setSwitchOn(boolean z) {
        if (!z) {
            stop();
            return;
        }
        setFeedbackSwitchOn(HostAppInfoUtil.getHostApplication(), true);
        if (this.mLoggers.size() <= 0) {
            LIZ();
        }
        log();
    }

    public void setFeedbackSwitchOn(Context context, boolean z) {
        C0JRY.LIZIZ(context, "feedback_config").edit().putBoolean("is_open", z).apply();
    }
}
