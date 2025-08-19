package com.bytedance.bdp.appbase.service.protocol.preference;

import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class PreferenceService extends ContextService<BdpAppContext> {
    public volatile CountDownLatch dataUpdateCountDownLatch;
    public final SharedPreferences permissionSp;

    public abstract JSONObject getAuthSetting();

    public abstract JSONObject getLifeServiceSetting();

    public abstract JSONObject getSubscriptionsSetting();

    public abstract void openSetting(boolean z, ResultCallback resultCallback);

    public void preload() {
    }

    public final CountDownLatch getDataUpdateCountDownLatch() {
        return this.dataUpdateCountDownLatch;
    }

    public SharedPreferences getPermissionSp() {
        return this.permissionSp;
    }

    public final void setDataUpdateCountDownLatch(CountDownLatch countDownLatch) {
        this.dataUpdateCountDownLatch = countDownLatch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferenceService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
