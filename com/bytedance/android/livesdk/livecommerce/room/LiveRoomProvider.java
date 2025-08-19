package com.bytedance.android.livesdk.livecommerce.room;

import O.O;
import X.C1E81;
import X.C2280501E7x;
import X.C2346591Gmc;
import X.C2346601Gmd;
import X.C624520OUt;
import X.InterfaceC2280511E7y;
import X.InterfaceC2346611Gme;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class LiveRoomProvider {
    public static final LiveRoomProvider INSTANCE;
    public static final Map<String, String> KEY_MAP;
    public static final Lazy MAX_CACHE_SIZE$delegate;
    public static C624520OUt enterRoomInfo;
    public static final Map<String, Object> previewRoomControllerCache;
    public static final C2280501E7x roomControllerCache;
    public static final Map<String, Object> roomControllerCacheForActivity;
    public static Object startLiveController;

    public final void clearStartLiveControllerRef() {
        startLiveController = null;
    }

    public final void substituteClearLiveRoomController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    public final C624520OUt getEnterRoomInfo() {
        return enterRoomInfo;
    }

    public final Map<String, String> getKEY_MAP() {
        return KEY_MAP;
    }

    public final void clearRoomControllerCache() {
        roomControllerCache.evictAll();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ECProviderSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ECProviderSource[] $VALUES;
        public static final ECProviderSource DEFAULT;
        public static final ECProviderSource PREVIEW;

        public static EnumEntries<ECProviderSource> getEntries() {
            return $ENTRIES;
        }

        public static ECProviderSource[] values() {
            return (ECProviderSource[]) $VALUES.clone();
        }

        static {
            ECProviderSource eCProviderSource = new ECProviderSource("PREVIEW", 0);
            PREVIEW = eCProviderSource;
            ECProviderSource eCProviderSource2 = new ECProviderSource("DEFAULT", 1);
            DEFAULT = eCProviderSource2;
            ECProviderSource[] eCProviderSourceArr = {eCProviderSource, eCProviderSource2};
            $VALUES = eCProviderSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eCProviderSourceArr);
        }

        public static ECProviderSource valueOf(String str) {
            return (ECProviderSource) Enum.valueOf(ECProviderSource.class, str);
        }

        public ECProviderSource(String str, int i) {
        }
    }

    public final int getMAX_CACHE_SIZE() {
        return ((Number) MAX_CACHE_SIZE$delegate.getValue()).intValue();
    }

    public final void clearEnterRoomInfo() {
        C624520OUt c624520OUt = enterRoomInfo;
        c624520OUt.getClass();
        c624520OUt.LIZ = "UNKNOW";
        enterRoomInfo.LIZIZ.clear();
    }

    static {
        LiveRoomProvider liveRoomProvider = new LiveRoomProvider();
        INSTANCE = liveRoomProvider;
        MAX_CACHE_SIZE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(4));
        KEY_MAP = new LinkedHashMap();
        roomControllerCache = new C2280501E7x(liveRoomProvider.getMAX_CACHE_SIZE());
        previewRoomControllerCache = new LinkedHashMap();
        roomControllerCacheForActivity = new LinkedHashMap();
        enterRoomInfo = new C624520OUt(0);
    }

    public final String processSnapshot() {
        String strValueOf;
        String stackTraceString;
        String strProcessNameOf = null;
        try {
            strValueOf = String.valueOf(Process.myPid());
            try {
                stackTraceString = null;
                strProcessNameOf = processNameOf(ECAppInfoService.INSTANCE.getApplicationContext());
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.liv527", "prsn", "java/lang/Exception", ProfileManager.VERSION);
                stackTraceString = Log.getStackTraceString(e);
                return O.C("pid = ", strValueOf, ", process_name = ", strProcessNameOf, ", exception = ", stackTraceString);
            }
        } catch (Exception e2) {
            e = e2;
            strValueOf = null;
        }
        return O.C("pid = ", strValueOf, ", process_name = ", strProcessNameOf, ", exception = ", stackTraceString);
    }

    public final String providerSnapshot() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("provider = ");
        sb.append(hashCode());
        sb.append(", cache = ");
        C2280501E7x c2280501E7x = roomControllerCache;
        sb.append(c2280501E7x.hashCode());
        sb.append(", cache_size = ");
        sb.append(c2280501E7x.size());
        return StringBuilderCache.release(sb);
    }

    public final String cacheSnapshot() {
        StringBuilder sb = new StringBuilder();
        Map<String, Object> mapSnapshot = roomControllerCache.snapshot();
        Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
        for (Map.Entry<String, Object> entry : mapSnapshot.entrySet()) {
            sb.append(entry.getKey());
            sb.append("_");
            sb.append(entry.getValue().hashCode());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt__StringsKt.removeSuffix(string, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
    }

    private final String processNameOf(Context context) {
        return ProcessUtils.LIZIZ(context);
    }

    public final void setEnterRoomInfo(C624520OUt c624520OUt) {
        Intrinsics.checkNotNullParameter(c624520OUt, "<set-?>");
        enterRoomInfo = c624520OUt;
    }

    public final void clearCache(String str) {
        if (str != null) {
            LiveRoomProvider liveRoomProvider = INSTANCE;
            liveRoomProvider.clearRoomControllerCacheForActivity(str, "", true);
            C2280501E7x c2280501E7x = roomControllerCache;
            c2280501E7x.getClass();
            c2280501E7x.remove(liveRoomProvider.obtainRightKey(str, ""));
            liveRoomProvider.getKEY_MAP().remove(str);
        }
    }

    public final <T, V> V getStartLivePreviewController(InterfaceC2280511E7y<T, V> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        V vLIZ = (V) startLiveController;
        if (vLIZ == null) {
            vLIZ = factory.LIZ();
            startLiveController = vLIZ;
        }
        Intrinsics.checkNotNull(vLIZ, "null cannot be cast to non-null type V of com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider.getStartLivePreviewController");
        return vLIZ;
    }

    public final void clearController(Object obj) {
        ECLogService.INSTANCE.tag("LiveRoomProvider").i("clearController");
        if (obj instanceof IECLiveRoomController) {
            IECLiveRoomController iECLiveRoomController = (IECLiveRoomController) obj;
            iECLiveRoomController.onExitRoom();
            iECLiveRoomController.onDestroy();
        } else {
            if (!(obj instanceof ILiveRoomController)) {
                return;
            }
            ILiveRoomController iLiveRoomController = (ILiveRoomController) obj;
            iLiveRoomController.onExitRoom();
            iLiveRoomController.onDestroy();
        }
    }

    public final void clearPreviewSpecificController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        removeController(previewRoomControllerCache, roomId, uniqueKey);
    }

    public final String obtainRightKey(String str, String str2) {
        if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
            if (str2.length() == 0) {
                String str3 = KEY_MAP.get(str);
                if (str3 == null) {
                    return "";
                }
                return str3;
            }
            return str2;
        }
        return str;
    }

    public final void setEnterRoomInfo(String clickFrom, Bundle businessArg) {
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(businessArg, "businessArg");
        C624520OUt c624520OUt = enterRoomInfo;
        c624520OUt.getClass();
        c624520OUt.LIZ = clickFrom;
        C624520OUt c624520OUt2 = enterRoomInfo;
        c624520OUt2.getClass();
        c624520OUt2.LIZIZ = businessArg;
    }

    public final InterfaceC2346611Gme traceController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C2280501E7x c2280501E7x = roomControllerCache;
        c2280501E7x.getClass();
        Object obj = c2280501E7x.get(INSTANCE.obtainRightKey(roomId, uniqueKey));
        if (obj instanceof C2346601Gmd) {
            return ((C2346601Gmd) obj).LIZIZ;
        }
        if (obj instanceof C2346591Gmc) {
            return ((C2346591Gmc) obj).b;
        }
        return null;
    }

    private final Object getController(Map<String, Object> map, String str, String str2) {
        return map.get(obtainRightKey(str, str2));
    }

    private final void removeController(Map<String, Object> map, String str, String str2) {
        map.remove(obtainRightKey(str, str2));
        KEY_MAP.remove(str);
    }

    private final void saveRoomControllerCacheForActivityInner(String str, String str2, Object obj) {
        if (!StringsKt__StringsKt.isBlank(str)) {
            putController(roomControllerCacheForActivity, str, str2, obj);
        }
    }

    public final void saveRoomControllerCacheForActivity(String roomId, String uniqueKey, ILiveRoomController controller) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(controller, "controller");
        saveRoomControllerCacheForActivityInner(roomId, uniqueKey, controller);
    }

    public final void clearRoomControllerCacheForActivity(String str, String str2, boolean z) {
        if (str != null && str2 != null) {
            removeController(roomControllerCacheForActivity, str, str2);
            Unit unit = Unit.INSTANCE;
            if (z && unit != null) {
                INSTANCE.clearController(unit);
                return;
            }
            return;
        }
        Iterator<Map.Entry<String, Object>> it = roomControllerCacheForActivity.entrySet().iterator();
        while (it.hasNext()) {
            INSTANCE.clearController(it.next().getValue());
        }
        roomControllerCacheForActivity.clear();
    }

    public final void saveRoomControllerCacheForActivity(String roomId, String uniqueKey, IECLiveRoomController controller) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(controller, "controller");
        saveRoomControllerCacheForActivityInner(roomId, uniqueKey, controller);
    }

    private final <T, V> T getPreviewController(String str, String str2, InterfaceC2280511E7y<T, V> interfaceC2280511E7y) {
        Map<String, Object> map = previewRoomControllerCache;
        T t2 = (T) getController(map, str, str2);
        if (t2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("env = PREVIEW miss cache, generate new controller, roomId = ");
            sb.append(str);
            sb.append(", uniqueKey = ");
            sb.append(str2);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            T tLIZJ = interfaceC2280511E7y.LIZJ(str, str2, ECProviderSource.PREVIEW);
            if (!StringsKt__StringsKt.isBlank(str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("env = PREVIEW put into cache, roomId = ");
                sb2.append(str);
                sb2.append(", uniqueKey = ");
                sb2.append(str2);
                String msg2 = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(msg2, "msg");
                INSTANCE.putController(map, str, str2, tLIZJ);
            } else {
                INSTANCE.getClass();
                if (!ControllerCenter.LIZ()) {
                    C1E81 c1e81 = new C1E81();
                    c1e81.LJIIJ("env = PREVIEW get controller with a blank roomId");
                    c1e81.LIZLLL("env", "PREVIEW");
                    c1e81.LJII();
                    return tLIZJ;
                }
            }
            return tLIZJ;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("env = PREVIEW hit cache, roomId = ");
        sb3.append(str);
        sb3.append(", uniqueKey = ");
        sb3.append(str2);
        String msg3 = StringBuilderCache.release(sb3);
        Intrinsics.checkNotNullParameter(msg3, "msg");
        return t2;
    }

    private final void putController(Map<String, Object> map, String str, String str2, Object obj) {
        if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
            str = str2;
        }
        map.put(str, obj);
    }

    public final <T, V> T getController(String roomId, String uniqueKey, ECProviderSource env, InterfaceC2280511E7y<T, V> factory) {
        Object obj;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (env == ECProviderSource.PREVIEW) {
            return (T) getPreviewController(roomId, uniqueKey, factory);
        }
        C2280501E7x c2280501E7x = roomControllerCache;
        c2280501E7x.getClass();
        LiveRoomProvider liveRoomProvider = INSTANCE;
        Object obj2 = c2280501E7x.get(liveRoomProvider.obtainRightKey(roomId, uniqueKey));
        Object obj3 = obj2;
        if (obj2 == null) {
            Object obj4 = (T) getController(roomControllerCacheForActivity, roomId, uniqueKey);
            if (obj4 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("env = ");
                sb.append(env);
                sb.append(" put into cache, roomId = ");
                sb.append(roomId);
                sb.append(", uniqueKey = ");
                sb.append(uniqueKey);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                c2280501E7x.LIZ(obj4, roomId, uniqueKey);
                obj3 = obj4;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("hit cache, roomId = ");
                sb2.append(roomId);
                sb2.append(", uniqueKey = ");
                sb2.append(uniqueKey);
                String msg2 = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(msg2, "msg");
                obj = obj3;
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("env = ");
                sb3.append(env);
                sb3.append(" miss cache, generate new controller, roomId = ");
                sb3.append(roomId);
                sb3.append(", uniqueKey = ");
                sb3.append(uniqueKey);
                String msg3 = StringBuilderCache.release(sb3);
                Intrinsics.checkNotNullParameter(msg3, "msg");
                T tLIZJ = factory.LIZJ(roomId, uniqueKey, env);
                if (!StringsKt__StringsKt.isBlank(roomId)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("env = ");
                    sb4.append(env);
                    sb4.append(" put into cache, roomId = ");
                    sb4.append(roomId);
                    sb4.append(", uniqueKey = ");
                    sb4.append(uniqueKey);
                    String msg4 = StringBuilderCache.release(sb4);
                    Intrinsics.checkNotNullParameter(msg4, "msg");
                    c2280501E7x.LIZ(tLIZJ, roomId, uniqueKey);
                    return tLIZJ;
                }
                liveRoomProvider.getClass();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("env = ");
                sb5.append(env);
                sb5.append(" illegal roomId");
                String msg5 = StringBuilderCache.release(sb5);
                Intrinsics.checkNotNullParameter(msg5, "msg");
                obj = tLIZJ;
                if (!ControllerCenter.LIZ()) {
                    C1E81 c1e81 = new C1E81();
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("env = ");
                    sb6.append(env);
                    sb6.append(" get controller with a blank roomId");
                    c1e81.LJIIJ(StringBuilderCache.release(sb6));
                    String env2 = env.name();
                    Intrinsics.checkNotNullParameter(env2, "env");
                    c1e81.LIZLLL("env", env2);
                    c1e81.LJII();
                    return tLIZJ;
                }
            }
        } else {
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("hit cache, roomId = ");
            sb22.append(roomId);
            sb22.append(", uniqueKey = ");
            sb22.append(uniqueKey);
            String msg22 = StringBuilderCache.release(sb22);
            Intrinsics.checkNotNullParameter(msg22, "msg");
            obj = obj3;
        }
        return (T) obj;
    }
}
