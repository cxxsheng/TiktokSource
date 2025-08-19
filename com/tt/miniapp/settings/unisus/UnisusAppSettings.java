package com.tt.miniapp.settings.unisus;

import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.settings.BdpSettingsEventHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.settings.UnisusSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS17S0100200_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnisusAppSettings implements IMiniAppSettings {
    public final String TAG;
    public final Context context;
    public final String id;
    public final Object mLock;
    public final Lazy mainProvider$delegate;
    public final AtomicInteger optSettingsIndex;
    public final Lazy settings$delegate;
    public final Function2<String, String, Unit> updateListener;

    public final UnisusSettingsProvider getMainProvider() {
        return (UnisusSettingsProvider) this.mainProvider$delegate.getValue();
    }

    public final UnisusSettings getSettings() {
        return (UnisusSettings) this.settings$delegate.getValue();
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public long getSettingsTime() {
        return getSettings().getSettingTime();
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public void clearMockSettings() {
        BdpLogger.i(this.TAG, "clearMockSettings");
        getMainProvider().clearMockSettings(this.id);
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    /* renamed from: getSettings, reason: collision with other method in class */
    public JSONObject mo1068getSettings() {
        return getSettings().getSettings();
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public JSONObject getSettings(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObjectOptJson = getSettings().optJson(key);
        mpSettingsOptResult(jCurrentTimeMillis, key, jSONObjectOptJson);
        return jSONObjectOptJson;
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public JSONArray getSettingsArray(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONArray jSONArrayOptJsonArray = getSettings().optJsonArray(key);
        mpSettingsOptResult(jCurrentTimeMillis, key, jSONArrayOptJsonArray);
        BdpLogger.i(this.TAG, "getSettingsArray", key, jSONArrayOptJsonArray);
        return jSONArrayOptJsonArray;
    }

    public UnisusAppSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.id = "unisus";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnisusAppSettings ");
        sb.append("unisus");
        this.TAG = StringBuilderCache.release(sb);
        this.settings$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 653));
        this.updateListener = new ALambdaS948S0100000_11(this, 612);
        this.mainProvider$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(615));
        this.optSettingsIndex = new AtomicInteger(0);
        this.mLock = new Object();
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public Chain<Boolean> loadSettingInPeriod(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (jCurrentTimeMillis - getSettingsTime() < Math.max(0L, j)) {
            return Chain.Companion.simple(Boolean.TRUE);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        chainCreate.lock(this.mLock);
        Chain<Boolean> chainCertain = chainCreate.map(new ALambdaS17S0100200_11(this, jCurrentTimeMillis, j, 2)).certain(new ALambdaS998S0100000_11(this, 82));
        chainCertain.unlock(this.mLock);
        return chainCertain;
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public void setMockSettings(String key, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMockSettings ");
        sb.append(key);
        sb.append(", ");
        sb.append(jSONObject);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        getMainProvider().setMockSettings(this.id, key, jSONObject);
    }

    private final void mpSettingsOptResult(long j, String str, Object obj) {
        String str2;
        String string;
        int andIncrement = this.optSettingsIndex.getAndIncrement();
        if (andIncrement % 50 != 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        long settingsTime = getSettingsTime();
        long jCurrentTimeMillis2 = (System.currentTimeMillis() / 1000) - settingsTime;
        if (obj != null && (string = obj.toString()) != null && string.length() > 0) {
            str2 = "nonnull";
        } else {
            str2 = "null";
        }
        BdpSettingsEventHelper.INSTANCE.mpSettingsOptResult(this.id, andIncrement, jCurrentTimeMillis, str, str2, settingsTime, jCurrentTimeMillis2);
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public void updateSettings(final boolean z, final String from, final boolean z2, long j) {
        Intrinsics.checkNotNullParameter(from, "from");
        Runnable runnable = new Runnable() { // from class: com.tt.miniapp.settings.unisus.UnisusAppSettings$updateSettings$updateTask$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.getMainProvider().updateSettings(this.this$0.id, z, from, z2, null);
            }
        };
        if (j > 0) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onCPU();
            builder.delayedMillis(j);
            builder.runnable(runnable);
            builder.start();
            return;
        }
        BdpPool.executeQuickly(runnable);
    }
}
