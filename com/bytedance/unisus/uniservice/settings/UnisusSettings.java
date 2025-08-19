package com.bytedance.unisus.uniservice.settings;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.IUnisusService;
import com.bytedance.unisus.uniservice.UnisusServiceManager;
import com.bytedance.unisus.uniservice.abtest.UnisusAbTestService;
import com.bytedance.unisus.uniservice.logger.UnisusLogger;
import com.bytedance.unisus.uniservice.task.UnisusPool;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS11S0110100_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnisusSettings {
    public static final Companion Companion = new Companion();
    public final String TAG;
    public volatile UnisusSettingsModel cache;
    public final Context context;
    public final String id;
    public final CopyOnWriteArrayList<Function2<String, String, Unit>> listeners;
    public final AtomicInteger parseIndex;
    public long ptr;
    public final AtomicBoolean updateScheduled;

    public static final class Companion {
    }

    private final native void cleanSettingsNative(long j);

    private final native void clearMockSettingsNative(long j);

    private final native long initSettingsNative(String str);

    private final native void registerSettingsParamsNative(long j, String str, String str2);

    private final native void requestSettingsNative(long j, boolean z, String str, boolean z2);

    private final native void setMockSettingsNative(long j, String str, String str2);

    public final native String getLastSettingsNative(long j, long j2);

    public final native String getSettingsNative(long j, long j2);

    public final void updateCacheSync() {
        loadNativeModel(new AnonymousClass1(this));
    }

    public final void clearMockSettings() {
        long j = this.ptr;
        if (j == 0) {
            UnisusLogger.e(this.TAG, "init before");
        } else {
            clearMockSettingsNative(j);
        }
    }

    public final long getSettingTime() {
        if (this.ptr == 0) {
            UnisusLogger.e(this.TAG, "init before");
            return 0L;
        }
        UnisusSettingsModel unisusSettingsModel = this.cache;
        if (unisusSettingsModel == null) {
            return 0L;
        }
        return unisusSettingsModel.getSettingsTime();
    }

    public final JSONObject getSettings() {
        if (this.ptr == 0) {
            return new JSONObject();
        }
        return loadModel().getSettings();
    }

    private final UnisusSettingsModel loadModel() {
        UnisusSettingsModel unisusSettingsModelLoadNativeModel;
        UnisusSettingsModel unisusSettingsModel = this.cache;
        if (unisusSettingsModel != null) {
            if (!this.updateScheduled.getAndSet(true)) {
                UnisusPool.postLogic(new ALambdaS842S0100000_11(this, 354), PageSessionHandleDelay.DEFAULT);
            }
            return unisusSettingsModel;
        }
        synchronized (this) {
            unisusSettingsModelLoadNativeModel = this.cache;
            if (unisusSettingsModelLoadNativeModel == null && (unisusSettingsModelLoadNativeModel = loadNativeModel(new UnisusSettings$loadModel$2$1(this))) == null) {
                unisusSettingsModelLoadNativeModel = UnisusSettingsModel.Companion.getEMPTY();
            }
        }
        return unisusSettingsModelLoadNativeModel;
    }

    public final void clean() {
        if (this.ptr == 0) {
            UnisusLogger.e(this.TAG, "init before");
        } else {
            UnisusLogger.i(this.TAG, "clean");
            cleanSettingsNative(this.ptr);
        }
    }

    public final JSONObject getVidInfo() {
        JSONObject vidInfo;
        if (this.ptr == 0) {
            UnisusLogger.e(this.TAG, "init before");
            return new JSONObject();
        }
        UnisusSettingsModel unisusSettingsModel = this.cache;
        if (unisusSettingsModel != null && (vidInfo = unisusSettingsModel.getVidInfo()) != null) {
            return vidInfo;
        }
        return new JSONObject();
    }

    public final void registerListener(Function2<? super String, ? super String, Unit> function2) {
        this.listeners.add(function2);
    }

    public final void unregisterListener(Function2<? super String, ? super String, Unit> function2) {
        this.listeners.remove(function2);
    }

    public final Object opt(String str) {
        if (this.ptr == 0) {
            UnisusLogger.e(this.TAG, "init before");
            return null;
        }
        UnisusSettingsModel unisusSettingsModelLoadModel = loadModel();
        markExposeIfNeed(unisusSettingsModelLoadModel.getVidInfo(), str);
        return unisusSettingsModelLoadModel.getSettings().opt(str);
    }

    public final JSONObject optJson(String str) {
        if (this.ptr == 0) {
            UnisusLogger.e(this.TAG, "init before");
            return null;
        }
        UnisusSettingsModel unisusSettingsModelLoadModel = loadModel();
        markExposeIfNeed(unisusSettingsModelLoadModel.getVidInfo(), str);
        return unisusSettingsModelLoadModel.getSettings().optJSONObject(str);
    }

    public final JSONArray optJsonArray(String str) {
        if (this.ptr == 0) {
            UnisusLogger.e(this.TAG, "init before");
            return null;
        }
        UnisusSettingsModel unisusSettingsModelLoadModel = loadModel();
        markExposeIfNeed(unisusSettingsModelLoadModel.getVidInfo(), str);
        return unisusSettingsModelLoadModel.getSettings().optJSONArray(str);
    }

    public final String optString(String str) {
        if (this.ptr == 0) {
            UnisusLogger.e(this.TAG, "init before");
            return null;
        }
        UnisusSettingsModel unisusSettingsModelLoadModel = loadModel();
        markExposeIfNeed(unisusSettingsModelLoadModel.getVidInfo(), str);
        return unisusSettingsModelLoadModel.getSettings().optString(str);
    }

    public final UnisusSettingsModel loadNativeModel(Function2<? super Long, ? super Long, String> function2) {
        long settingsTime;
        UnisusSettingsModel unisusSettingsModel = this.cache;
        if (unisusSettingsModel != null) {
            settingsTime = unisusSettingsModel.getSettingsTime();
        } else {
            settingsTime = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strInvoke = function2.invoke(Long.valueOf(this.ptr), Long.valueOf(settingsTime));
        UnisusSettingsModel unisusSettingsModel2 = null;
        if (strInvoke != null) {
            boolean z = true;
            if (strInvoke.length() > 0) {
                unisusSettingsModel2 = UnisusSettingsModel.Companion.parse(strInvoke);
                if (unisusSettingsModel2.getSettingsTime() <= 0) {
                    z = false;
                }
                mpParseModelResult(z, System.currentTimeMillis() - jCurrentTimeMillis);
                this.cache = unisusSettingsModel2;
            }
        }
        return unisusSettingsModel2;
    }

    /* renamed from: com.bytedance.unisus.uniservice.settings.UnisusSettings$updateCacheSync$1, reason: invalid class name */
    /* loaded from: classes13.dex */
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReference implements Function2<Long, Long, String> {
        public AnonymousClass1(UnisusSettings unisusSettings) {
            super(2, unisusSettings);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "getLastSettingsNative";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(UnisusSettings.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getLastSettingsNative(JJ)Ljava/lang/String;";
        }

        public final String invoke(long j, long j2) {
            return ((UnisusSettings) this.receiver).getLastSettingsNative(j, j2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ String invoke(Long l, Long l2) {
            return invoke(l.longValue(), l2.longValue());
        }
    }

    private final void mpParseModelResult(boolean z, long j) {
        UnisusPool.execute(new ALambdaS11S0110100_11(this, z, j, 1));
    }

    public UnisusSettings(Context context, String str) {
        this.context = context;
        this.id = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnisusSettings ");
        sb.append(str);
        this.TAG = StringBuilderCache.release(sb);
        this.listeners = new CopyOnWriteArrayList<>();
        this.ptr = initSettingsNative(str);
        this.updateScheduled = new AtomicBoolean(false);
        this.parseIndex = new AtomicInteger(0);
    }

    private final void markExposeIfNeed(JSONObject jSONObject, String str) {
        long jOptLong = jSONObject.optLong(str);
        if (jOptLong == 0) {
            return;
        }
        IUnisusService iUnisusService = UnisusServiceManager.serviceInstanceMap.get(UnisusAbTestService.class);
        if (iUnisusService != null) {
            ((UnisusAbTestService) iUnisusService).exposedVid(this.id, jOptLong);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UnisusAbTestService.class.getName());
        sb.append(" must register service before");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public final void nativeNotifySettingsUpdated(String str, String str2) {
        String str3 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nativeNotifySettingsUpdated from:");
        sb.append(str);
        sb.append(" errMsg:");
        sb.append(str2);
        UnisusLogger.i(str3, StringBuilderCache.release(sb));
        updateCacheSync();
        Iterator<Function2<String, String, Unit>> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().invoke(str, str2);
        }
    }

    public final boolean optBoolean(String str, boolean z) {
        if (this.ptr == 0) {
            UnisusLogger.e(this.TAG, "init before");
            return z;
        }
        UnisusSettingsModel unisusSettingsModelLoadModel = loadModel();
        markExposeIfNeed(unisusSettingsModelLoadModel.getVidInfo(), str);
        return unisusSettingsModelLoadModel.getSettings().optBoolean(str, z);
    }

    public final double optDouble(String str, double d) {
        if (this.ptr == 0) {
            UnisusLogger.e(this.TAG, "init before");
            return d;
        }
        UnisusSettingsModel unisusSettingsModelLoadModel = loadModel();
        markExposeIfNeed(unisusSettingsModelLoadModel.getVidInfo(), str);
        return unisusSettingsModelLoadModel.getSettings().optDouble(str, d);
    }

    public final int optInt(String str, int i) {
        if (this.ptr == 0) {
            UnisusLogger.e(this.TAG, "init before");
            return i;
        }
        UnisusSettingsModel unisusSettingsModelLoadModel = loadModel();
        markExposeIfNeed(unisusSettingsModelLoadModel.getVidInfo(), str);
        return unisusSettingsModelLoadModel.getSettings().optInt(str, i);
    }

    public final long optLong(String str, long j) {
        if (this.ptr == 0) {
            UnisusLogger.e(this.TAG, "init before");
            return j;
        }
        UnisusSettingsModel unisusSettingsModelLoadModel = loadModel();
        markExposeIfNeed(unisusSettingsModelLoadModel.getVidInfo(), str);
        return unisusSettingsModelLoadModel.getSettings().optLong(str, j);
    }

    public final void setMockSettings(String str, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        long j = this.ptr;
        if (j == 0) {
            UnisusLogger.e(this.TAG, "init before");
            return;
        }
        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
        }
        setMockSettingsNative(j, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final void setParams(String str, String str2) {
        if (this.ptr == 0) {
            UnisusLogger.e(this.TAG, "init before");
            return;
        }
        String str3 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setParams: ");
        sb.append(str);
        sb.append(": ");
        sb.append(str2);
        UnisusLogger.i(str3, StringBuilderCache.release(sb));
        registerSettingsParamsNative(this.ptr, str, str2);
    }

    public final String optString(String str, String str2) {
        if (this.ptr == 0) {
            UnisusLogger.e(this.TAG, "init before");
            return str2;
        }
        UnisusSettingsModel unisusSettingsModelLoadModel = loadModel();
        markExposeIfNeed(unisusSettingsModelLoadModel.getVidInfo(), str);
        String strOptString = unisusSettingsModelLoadModel.getSettings().optString(str, str2);
        Intrinsics.checkExpressionValueIsNotNull(strOptString, "model.settings.optString(key, fallback)");
        return strOptString;
    }

    public final void request(String str, boolean z, boolean z2) {
        if (this.ptr == 0) {
            UnisusLogger.e(this.TAG, "init before");
            return;
        }
        String str2 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request from: ");
        sb.append(str);
        sb.append(", froce: ");
        sb.append(z);
        sb.append(", dyeTagType: ");
        sb.append(z2);
        UnisusLogger.i(str2, StringBuilderCache.release(sb));
        requestSettingsNative(this.ptr, z, str, z2);
    }
}
