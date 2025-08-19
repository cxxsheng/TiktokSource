package com.bytedance.android.ug.legacy.api.desktopguide.utils;

import X.C1110040esp;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.ALambdaS26S0000100_25;
import kotlin.jvm.internal.ALambdaS343S0300000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LoadResourceAbility {
    public static final ConcurrentHashMap<String, SceneStrategyData> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C1110040esp> LIZIZ = new ConcurrentHashMap<>();

    public static void LIZIZ(DesktopRequestData desktopRequestData, String str) {
        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
        if (desktopRequestData.LIZJ.length() == 0) {
            Lazy lazy = PitayaIntelligenceAbility.LIZ;
            PitayaIntelligenceAbility.LIZJ(desktopRequestData, "get_desktop_app_request_data", str, AFLambdaS438S0000000_25.get$arr$(0));
            return;
        }
        String str2 = desktopRequestData.LIZ;
        String enterFrom = desktopRequestData.getEnterFrom();
        String str3 = desktopRequestData.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append('_');
        sb.append(enterFrom);
        sb.append('_');
        sb.append(str3);
        String strRelease = StringBuilderCache.release(sb);
        LIZIZ.remove(strRelease);
        LIZ.remove(strRelease);
    }

    public static void LIZJ(DesktopRequestData requestData, Function2 function2, Long l) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        if (l == null) {
            LIZ(requestData, function2, AFLambdaS383S0000000_25.get$arr$(194), AFLambdaS438S0000000_25.get$arr$(1));
        } else {
            final long jLongValue = l.longValue();
            LIZ(requestData, function2, new ALambdaS26S0000100_25(jLongValue, 0), new Function2<String, SceneStrategyData, Unit>() { // from class: com.bytedance.android.ug.legacy.api.desktopguide.utils.LoadResourceAbility$loadDesktopGuideDataWithExpiredTime$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, SceneStrategyData sceneStrategyData) {
                    String preloadKey = str;
                    SceneStrategyData sceneStrategyData2 = sceneStrategyData;
                    Intrinsics.checkNotNullParameter(preloadKey, "preloadKey");
                    Intrinsics.checkNotNullParameter(sceneStrategyData2, "sceneStrategyData");
                    LoadResourceAbility.LIZIZ.put(preloadKey, new C1110040esp(System.currentTimeMillis(), jLongValue, sceneStrategyData2));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LIZLLL(DesktopRequestData desktopRequestData, Function2 function2, Long l) throws JSONException {
        String str;
        JSONObject jSONObject = desktopRequestData.LJI;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("isPreload", true);
        desktopRequestData.LJI = jSONObject;
        if (Intrinsics.areEqual(desktopRequestData.LIZ, "live_desktop_business") && Intrinsics.areEqual(desktopRequestData.getEnterFrom(), "leave_live_room")) {
            str = LiveAudienceAvatarConfig.DEFAULT;
        } else {
            str = "passAll";
        }
        String str2 = desktopRequestData.LIZ;
        String enterFrom = desktopRequestData.getEnterFrom();
        String str3 = desktopRequestData.LIZJ;
        String strRelease = desktopRequestData.LJFF;
        if (strRelease.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Preload_");
            String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
            if (strTryGetDeviceId == null) {
                strTryGetDeviceId = "empty";
            }
            sb.append(strTryGetDeviceId);
            sb.append('_');
            sb.append(System.currentTimeMillis());
            strRelease = StringBuilderCache.release(sb);
        }
        LIZJ(new DesktopRequestData(str2, enterFrom, str3, str, "0", strRelease, desktopRequestData.LJI), function2, l);
    }

    public static void LJ(DesktopRequestData desktopRequestData, Long l, String str, Function2 function2) throws JSONException {
        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
        if (desktopRequestData.LIZJ.length() == 0) {
            Lazy lazy = PitayaIntelligenceAbility.LIZ;
            PitayaIntelligenceAbility.LIZJ(desktopRequestData, "get_desktop_app_request_data", str, new ALambdaS343S0300000_25(desktopRequestData, (DesktopRequestData) function2, (Function2<? super Boolean, ? super SceneStrategyData, Unit>) l, (Long) 1));
        } else {
            LIZLLL(desktopRequestData, function2, l);
        }
    }

    public static void LIZ(DesktopRequestData desktopRequestData, Function2 function2, Function1 function1, Function2 function22) {
        String str = desktopRequestData.LIZ;
        String enterFrom = desktopRequestData.getEnterFrom();
        String str2 = desktopRequestData.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadDesktopGuideData() called with: sceneName = ");
        sb.append(str);
        sb.append(", enterFrom = ");
        sb.append(enterFrom);
        sb.append(", guideStyleType = ");
        sb.append(str2);
        sb.append(", callback = ");
        sb.append(function2);
        ALog.i("PreloadResourceAbility", StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new LoadResourceAbility$baseRequestLoadFunction$1(str, enterFrom, str2, function1, desktopRequestData, function2, function22, null), 3, null);
    }
}
