package com.ss.android.ugc.aweme.scheduler;

import X.C0TTS;
import X.C2201671AzS;
import X.C519560KJb;
import X.C545560LLb;
import X.C765500Tth;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.publish.PublishFailOpt;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ForegroundPublishCallback implements PublishCallback {
    public final ActivityStack.OnAppBackGroundListener appBackgroundcallback;
    public boolean isClearedLast;
    public volatile boolean isMobForegroundStart;
    public boolean isShowed;
    public C0TTS record;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "publishService_foreground_publish";
    }

    public final ActivityStack.OnAppBackGroundListener getAppBackgroundcallback() {
        return this.appBackgroundcallback;
    }

    public final C0TTS getRecord() {
        return this.record;
    }

    public final boolean isClearedLast() {
        return this.isClearedLast;
    }

    public final boolean isShowed() {
        return this.isShowed;
    }

    private final void mobForegroundStart() {
        if (!this.isMobForegroundStart) {
            this.isMobForegroundStart = true;
            CreativeMonitorExperiment.LJII("parallel_publish_result", new ALambdaS902S0100000_18(this, 84));
        }
    }

    public final void showForeground() {
        if (SettingsManager.getInstance().getBooleanValue("enable_foreground_publish", true)) {
            mobForegroundStart();
            String publishId = this.record.LIZLLL;
            Intrinsics.checkNotNullParameter(publishId, "publishId");
            Context contextLIZIZ = C765500Tth.LIZIZ();
            if (!NotificationManagerCompat.from(contextLIZIZ).areNotificationsEnabled()) {
                C2201671AzS.LIZLLL("notification is disabled");
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show publishId:");
                sb.append(publishId);
                C2201671AzS.LIZLLL(StringBuilderCache.release(sb));
                Intent intent = new Intent(contextLIZIZ, (Class<?>) PublishService.class);
                intent.putExtra("PUBLISH_ID", publishId);
                intent.putExtra("TASK_PROGRESS", PublishService.d);
                int i = Build.VERSION.SDK_INT;
                if (i >= 26) {
                    if (i < 31 || !ActivityStack.isAppBackGround() || PublishFailOpt.LIZ().getPublishBackgroundNotificationOpt()) {
                        contextLIZIZ.startForegroundService(intent);
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(contextLIZIZ, intent);
                }
            }
            setForeground(true, true);
        }
    }

    public final void setClearedLast(boolean z) {
        this.isClearedLast = z;
    }

    public final void setShowed(boolean z) {
        this.isShowed = z;
    }

    public final void setRecord(C0TTS c0tts) {
        Intrinsics.checkNotNullParameter(c0tts, "<set-?>");
        this.record = c0tts;
    }

    public ForegroundPublishCallback(C0TTS record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.record = record;
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.0TZj
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                C1G59.LJIILIIL(C0GHI.LIZIZ, "fore onAppForeground");
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                C1G59.LJIILIIL(C0GHI.LIZIZ, "back onAppBackground");
                if (this.a.getRecord().LIZIZ.getPrePublishType() != 0) {
                    return;
                }
                this.a.showForeground();
                this.a.setForeground(false, true);
            }
        };
        this.appBackgroundcallback = onAppBackGroundListener;
        ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        if (!(result instanceof C519560KJb)) {
            ActivityStack.removeAppBackGroundListener(this.appBackgroundcallback);
            C545560LLb.LIZJ.LJIIJ("ForegroundPublishCallback  onSuccess or  onFailed");
        } else {
            C545560LLb.LIZJ.LJIIJ("ForegroundPublishCallback  onCancel");
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.record.LIZIZ.getPrePublishType() != 0) {
            return;
        }
        if (!this.isClearedLast) {
            C2201671AzS.LIZ();
            this.isClearedLast = true;
        }
        if (!this.isShowed && ActivityStack.isAppBackGround()) {
            if (SettingsManager.getInstance().getBooleanValue("enable_foreground_publish", true)) {
                showForeground();
            } else {
                setForeground(false, true);
            }
            this.isShowed = true;
        }
    }

    public final void setForeground(boolean z, boolean z2) {
        BaseShortVideoContext editModel = this.record.LIZIZ.getEditModel();
        if (editModel instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) editModel;
            videoPublishEditModel.isOpenForegroundPublish = z;
            videoPublishEditModel.isBackgroundPublish = z2;
        } else {
            if (!(editModel instanceof CreationData)) {
                return;
            }
            CreationData creationData = (CreationData) editModel;
            creationData.getPublishMobData().setOpenForegroundPublish(z);
            creationData.getPublishMobData().setBackgroundPublish(z2);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
