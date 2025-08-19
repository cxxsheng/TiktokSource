package com.bytedance.android.ug.expore.widget.minigame;

import X.C529310Kic;
import X.C537910KwU;
import Y.AConsumerS99S0100000_12;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS27S0001000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes5.dex */
public final class MiniGameWidgetUpdateManager {
    public static final ConcurrentLinkedQueue<Integer> LIZ = new ConcurrentLinkedQueue<>();

    /* JADX WARN: Multi-variable type inference failed */
    public static C537910KwU LIZJ(int i) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        boolean z = true;
        BuildersKt__BuildersKt.runBlocking$default(null, new MiniGameWidgetUpdateManager$getRemoteInstalledWidgetData$1(objectRef, i, null), 1, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRemoteInstalledWidgetData ");
        if (objectRef.element == 0) {
            z = false;
        }
        sb.append(z);
        ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
        return (C537910KwU) objectRef.element;
    }

    public static void LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteRemoteInstalledWidgetData widgetId:");
        sb.append(i);
        ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        String strValueOf = String.valueOf(AppContextManager.INSTANCE.getAppId());
        if (strTryGetDeviceId != null && strTryGetDeviceId.length() != 0 && strValueOf.length() != 0 && i != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strTryGetDeviceId);
            sb2.append('_');
            sb2.append(strValueOf);
            sb2.append('_');
            sb2.append(i);
            String strRelease = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("deleteRemoteInstalledWidgetData key:");
            sb3.append(strRelease);
            ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb3));
            ((MiniGameWidgetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://minigame.zijieapi.com").build().create(MiniGameWidgetApi.class)).remoteKVStorage(new C529310Kic("android_bubble", "DEL", strRelease, "")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(66), 7));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("deleteRemoteInstalledWidgetData failed deviceId:");
        sb4.append(strTryGetDeviceId);
        sb4.append(", appId:");
        sb4.append(strValueOf);
        sb4.append(", widgetId:");
        sb4.append(i);
        ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb4));
    }

    public static void LIZ(int i, C537910KwU c537910KwU) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRemoteInstalledWidgetData widgetId:");
        sb.append(i);
        ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
        if (c537910KwU == null) {
            ALog.i("DesktopIconMiniGameAction", "updateRemoteInstalledWidgetData data is null");
            return;
        }
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        String strValueOf = String.valueOf(AppContextManager.INSTANCE.getAppId());
        if (strTryGetDeviceId != null && strTryGetDeviceId.length() != 0 && strValueOf.length() != 0 && i != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strTryGetDeviceId);
            sb2.append('_');
            sb2.append(strValueOf);
            sb2.append('_');
            sb2.append(i);
            String strRelease = StringBuilderCache.release(sb2);
            String json = GsonProtectorUtils.toJson(new Gson(), c537910KwU);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateRemoteInstalledWidgetData key:");
            sb3.append(strRelease);
            ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb3));
            MiniGameWidgetApi miniGameWidgetApi = (MiniGameWidgetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://minigame.zijieapi.com").build().create(MiniGameWidgetApi.class);
            Intrinsics.checkNotNull(json);
            miniGameWidgetApi.remoteKVStorage(new C529310Kic("android_bubble", "SET", strRelease, json)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS27S0001000_12(i, 0), 7));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("updateRemoteInstalledWidgetData failed deviceId:");
        sb4.append(strTryGetDeviceId);
        sb4.append(", appId:");
        sb4.append(strValueOf);
        sb4.append(", widgetId:");
        sb4.append(i);
        ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb4));
    }
}
