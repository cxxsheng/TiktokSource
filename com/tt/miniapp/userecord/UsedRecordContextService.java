package com.tt.miniapp.userecord;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.settings.util.SettingsUtil;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UsedRecordContextService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public boolean hasUpdateRecentlyUsedRecord;
    public int updateRecentlyUsedRecordTaskId;

    public static final class Companion {
    }

    public final boolean getHasUpdateRecentlyUsedRecord() {
        return this.hasUpdateRecentlyUsedRecord;
    }

    private final int getRecentlyUsedRecordTime() {
        JSONObject hostJson = SettingsUtil.getHostJson("micro_app_sidebar_filter_config");
        if (hostJson == null) {
            return -1;
        }
        return hostJson.optInt("launch_duration", -1);
    }

    private final void onColdLaunchFinish() {
        BdpLogger.d("UsedRecordContextService", "onColdLaunchFinish");
        if (getRecentlyUsedRecordTime() == -1) {
            updateRecentlyUsedRecordInner();
        }
    }

    private final void onHotLaunch() {
        BdpLogger.d("UsedRecordContextService", "onHotLaunch");
        updateRecentlyUsedRecordInner();
    }

    public final void updateRecentlyUsedRecordInner() {
        BdpLogger.d("UsedRecordContextService", "updateRecentlyUsedRecordInner");
        BdpPool.executeQuickly(new ALambdaS187S1100000_11("https://aweme.snssdk.com/aweme/v1/microapp/record/update/", this, 40));
    }

    public final void onColdLaunchStart() {
        BdpLogger.d("UsedRecordContextService", "onColdLaunchStart");
        Integer numValueOf = Integer.valueOf(getRecentlyUsedRecordTime());
        if (numValueOf.intValue() >= 0) {
            int iIntValue = numValueOf.intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recently used record time: ");
            sb.append(iIntValue);
            BdpLogger.d("UsedRecordContextService", StringBuilderCache.release(sb));
            if (iIntValue == 0) {
                updateRecentlyUsedRecordInner();
                return;
            }
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.delayed(iIntValue, TimeUnit.SECONDS);
            builder.onCPU();
            builder.runnable(new ALambdaS842S0100000_11(this, 670));
            this.updateRecentlyUsedRecordTaskId = builder.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UsedRecordContextService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.updateRecentlyUsedRecordTaskId = -1;
    }

    public final void onLaunchFinish(boolean z) {
        if (z) {
            onColdLaunchFinish();
        } else {
            onHotLaunch();
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_STOP) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStop, updateRecentlyUsedRecordTaskId: ");
            sb.append(this.updateRecentlyUsedRecordTaskId);
            BdpLogger.d("UsedRecordContextService", StringBuilderCache.release(sb));
            int i = this.updateRecentlyUsedRecordTaskId;
            if (i != -1) {
                BdpPool.cancelTask(i);
                this.updateRecentlyUsedRecordTaskId = -1;
                this.hasUpdateRecentlyUsedRecord = false;
            }
        }
    }
}
