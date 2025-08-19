package com.bytedance.timon.douyin;

import X.C1243460iM1;
import X.C1243510iM6;
import X.C833450Wg0;
import android.app.Application;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.config.UITrackerConfig;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.util.List;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS552S0200000_27;

/* loaded from: classes21.dex */
public final class UIActionLifecycleService implements ITMLifecycleService {
    public static volatile UIActionLifecycleService LIZ;

    public static UIActionLifecycleService LIZIZ() {
        if (LIZ == null) {
            synchronized (UIActionLifecycleService.class) {
                if (LIZ == null) {
                    LIZ = new UIActionLifecycleService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "douyin";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.BACKGROUND;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.MIDDLE;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        return C833450Wg0.LIZ(this);
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
        boolean asBoolean;
        boolean asBoolean2;
        boolean asBoolean3;
        boolean asBoolean4;
        boolean asBoolean5;
        boolean asBoolean6;
        boolean asBoolean7;
        boolean asBoolean8;
        boolean asBoolean9;
        boolean asBoolean10;
        boolean asBoolean11;
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        JsonElement jsonElement;
        JsonObject asJsonObject3;
        JsonObject asJsonObject4;
        JsonElement jsonElement2;
        JsonObject asJsonObject5;
        JsonObject asJsonObject6;
        JsonElement jsonElement3;
        JsonObject asJsonObject7;
        JsonObject asJsonObject8;
        JsonElement jsonElement4;
        JsonObject asJsonObject9;
        JsonObject asJsonObject10;
        JsonElement jsonElement5;
        JsonObject asJsonObject11;
        JsonObject asJsonObject12;
        JsonElement jsonElement6;
        JsonElement jsonElement7;
        JsonElement jsonElement8;
        JsonElement jsonElement9;
        JsonElement jsonElement10;
        JsonElement jsonElement11;
        JsonElement jsonElement12;
        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("offline_screenshot");
        JsonObject jsonObjectLIZ2 = C1243460iM1.LIZ("ui_tracker");
        if (jsonObjectLIZ != null && jsonObjectLIZ.getAsJsonArray("allow_offline_screenshot_lists") != null) {
            try {
                List<String> list = (List) GsonProtectorUtils.fromJson(TMInjection.LIZ(), jsonObjectLIZ.getAsJsonArray("allow_offline_screenshot_lists").toString(), List.class);
                boolean z = UITrackerConfig.LIZ;
                if (list != null) {
                    UITrackerConfig.LJII = list;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                }
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.tim.dou.UIActionLifecycleService", "setLarkAllowList", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            } catch (TypeCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.tim.dou.UIActionLifecycleService", "setLarkAllowList", "kotlin/TypeCastException", ProfileManager.VERSION);
            }
        }
        int asInt = 0;
        if (jsonObjectLIZ2 != null && (jsonElement12 = jsonObjectLIZ2.get("enable")) != null) {
            asBoolean = jsonElement12.getAsBoolean();
        } else {
            asBoolean = false;
        }
        UITrackerConfig.LIZ = asBoolean;
        if (jsonObjectLIZ2 != null && (jsonElement11 = jsonObjectLIZ2.get("enable_record")) != null) {
            asBoolean2 = jsonElement11.getAsBoolean();
        } else {
            asBoolean2 = false;
        }
        UITrackerConfig.LJIIIIZZ = asBoolean2;
        if (jsonObjectLIZ2 != null && (jsonElement10 = jsonObjectLIZ2.get("enable_report")) != null) {
            asBoolean3 = jsonElement10.getAsBoolean();
        } else {
            asBoolean3 = false;
        }
        UITrackerConfig.LJIIIZ = asBoolean3;
        if (jsonObjectLIZ2 != null && (jsonElement9 = jsonObjectLIZ2.get("enable_click_hook")) != null) {
            asBoolean4 = jsonElement9.getAsBoolean();
        } else {
            asBoolean4 = false;
        }
        UITrackerConfig.LJIIJ = asBoolean4;
        if (jsonObjectLIZ2 != null && (jsonElement8 = jsonObjectLIZ2.get("enable_jsb_hook")) != null) {
            asBoolean5 = jsonElement8.getAsBoolean();
        } else {
            asBoolean5 = true;
        }
        UITrackerConfig.LJIIJJI = asBoolean5;
        if (jsonObjectLIZ2 != null && (jsonElement7 = jsonObjectLIZ2.get("enable_localtest_check")) != null) {
            asBoolean6 = jsonElement7.getAsBoolean();
        } else {
            asBoolean6 = false;
        }
        UITrackerConfig.LJIIL = asBoolean6;
        if (jsonObjectLIZ2 != null && (asJsonObject11 = jsonObjectLIZ2.getAsJsonObject("modules")) != null && (asJsonObject12 = asJsonObject11.getAsJsonObject("data_collection")) != null && (jsonElement6 = asJsonObject12.get("UIControl")) != null) {
            asBoolean7 = jsonElement6.getAsBoolean();
        } else {
            asBoolean7 = false;
        }
        UITrackerConfig.LIZIZ = asBoolean7;
        if (jsonObjectLIZ2 != null && (asJsonObject9 = jsonObjectLIZ2.getAsJsonObject("modules")) != null && (asJsonObject10 = asJsonObject9.getAsJsonObject("data_collection")) != null && (jsonElement5 = asJsonObject10.get("UIControlTitle")) != null) {
            asBoolean8 = jsonElement5.getAsBoolean();
        } else {
            asBoolean8 = false;
        }
        UITrackerConfig.LIZJ = asBoolean8;
        if (jsonObjectLIZ2 != null && (asJsonObject7 = jsonObjectLIZ2.getAsJsonObject("modules")) != null && (asJsonObject8 = asJsonObject7.getAsJsonObject("data_collection")) != null && (jsonElement4 = asJsonObject8.get("UIControlDynamic")) != null) {
            asBoolean9 = jsonElement4.getAsBoolean();
        } else {
            asBoolean9 = false;
        }
        UITrackerConfig.LIZLLL = asBoolean9;
        if (jsonObjectLIZ2 != null && (asJsonObject5 = jsonObjectLIZ2.getAsJsonObject("modules")) != null && (asJsonObject6 = asJsonObject5.getAsJsonObject("data_collection")) != null && (jsonElement3 = asJsonObject6.get("UIViewController")) != null) {
            asBoolean10 = jsonElement3.getAsBoolean();
        } else {
            asBoolean10 = false;
        }
        UITrackerConfig.LJFF = asBoolean10;
        if (jsonObjectLIZ2 != null && (asJsonObject3 = jsonObjectLIZ2.getAsJsonObject("modules")) != null && (asJsonObject4 = asJsonObject3.getAsJsonObject("data_collection")) != null && (jsonElement2 = asJsonObject4.get("LifeCycle")) != null) {
            asBoolean11 = jsonElement2.getAsBoolean();
        } else {
            asBoolean11 = false;
        }
        UITrackerConfig.LJ = asBoolean11;
        if (jsonObjectLIZ2 != null && (asJsonObject = jsonObjectLIZ2.getAsJsonObject("modules")) != null && (asJsonObject2 = asJsonObject.getAsJsonObject("data_collection")) != null && (jsonElement = asJsonObject2.get("recent_ui_action")) != null) {
            asInt = jsonElement.getAsInt();
        }
        UITrackerConfig.LJI = asInt;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) {
        onConfigUpdate();
        ProcessLifecycleOwner.get();
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZLLL(new ALambdaS552S0200000_27(this, application, 15));
    }
}
