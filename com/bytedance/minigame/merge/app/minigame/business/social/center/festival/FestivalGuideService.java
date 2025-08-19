package com.bytedance.minigame.merge.app.minigame.business.social.center.festival;

import X.C0JRY;
import X.C472780IZd;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapp.settings.data.MiniGameSettings;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class FestivalGuideService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public String centerLink;
    public String centerType;
    public final BdpAppContext context;
    public String iconUrl;
    public boolean isMpConfig;
    public FloatBallCloseLayout mCloseArea;
    public BdpFloatBallConfig mConfig;
    public BdpFloatBallConfig mDefaultConfig;
    public FestivalGuideHelper mHelper;

    public static final class Companion {
    }

    public final BdpAppContext getContext() {
        return this.context;
    }

    public final FloatBallCloseLayout getMCloseArea() {
        return this.mCloseArea;
    }

    public final FestivalGuideHelper getMHelper() {
        return this.mHelper;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
    }

    public final void enterCloseArea() {
        FloatBallCloseLayout floatBallCloseLayout = this.mCloseArea;
        if (floatBallCloseLayout != null) {
            floatBallCloseLayout.enterCloseArea();
        }
    }

    public final void hideCloseArea() {
        FloatBallCloseLayout floatBallCloseLayout = this.mCloseArea;
        if (floatBallCloseLayout != null) {
            floatBallCloseLayout.hide();
        }
    }

    public final void outCloseArea() {
        FloatBallCloseLayout floatBallCloseLayout = this.mCloseArea;
        if (floatBallCloseLayout != null) {
            floatBallCloseLayout.outCloseArea();
        }
    }

    public final void show() {
        FestivalGuideHelper festivalGuideHelper = this.mHelper;
        if (festivalGuideHelper != null) {
            festivalGuideHelper.show();
        }
    }

    public final void showCloseArea() {
        FloatBallCloseLayout floatBallCloseLayout = this.mCloseArea;
        if (floatBallCloseLayout != null) {
            floatBallCloseLayout.show();
        }
    }

    private final BdpFloatBallConfig getConfig() {
        JSONObject jSONObjectOptJSONObject;
        BdpFloatBallConfig bdpFloatBallConfigFromJson;
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_FLOAT_BALL_CONFIG.toString());
        if (jSONObjectLIZIZ != null && (jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject(this.context.getAppInfo().getAppId())) != null && (bdpFloatBallConfigFromJson = fromJson(jSONObjectOptJSONObject)) != null) {
            this.isMpConfig = true;
            return bdpFloatBallConfigFromJson;
        }
        this.isMpConfig = false;
        return this.mDefaultConfig;
    }

    public final void updateLastCloseTime() {
        String appId = this.context.getAppInfo().getAppId();
        long time = new Date().getTime() / 1000;
        C0JRY.LIZIZ(this.context.getApplicationContext(), "sp_float_ball_last_close_time").edit().putLong(appId, time).putLong("global_close_time", time).apply();
    }

    private final boolean isRestrictedByCloseConfig() {
        long j;
        BdpFloatBallConfig bdpFloatBallConfig = this.mConfig;
        if (bdpFloatBallConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
            bdpFloatBallConfig = null;
        }
        int redisplayConfig = bdpFloatBallConfig.getRedisplayConfig();
        if (redisplayConfig == -1) {
            return false;
        }
        SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(this.context.getApplicationContext(), "sp_float_ball_last_close_time");
        if (!this.isMpConfig) {
            j = sharedPreferencesLIZIZ.getLong("global_close_time", 0L);
        } else {
            j = sharedPreferencesLIZIZ.getLong(this.context.getAppInfo().getAppId(), 0L);
        }
        if (j == 0) {
            return false;
        }
        long j2 = 1000;
        long time = new Date().getTime() / j2;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j * j2);
        calendar.add(5, redisplayConfig);
        calendar.set(11, 24);
        calendar.set(12, 0);
        calendar.set(13, 0);
        if (calendar.getTime().getTime() / j2 <= time) {
            return false;
        }
        return true;
    }

    private final boolean isDisplayable() {
        boolean z;
        boolean z2;
        long settingsTime = MiniGameSettings.INSTANCE.getSettingsTime();
        BdpFloatBallConfig bdpFloatBallConfig = this.mConfig;
        BdpFloatBallConfig bdpFloatBallConfig2 = null;
        if (bdpFloatBallConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
            bdpFloatBallConfig = null;
        }
        long startTime = bdpFloatBallConfig.getStartTime();
        BdpFloatBallConfig bdpFloatBallConfig3 = this.mConfig;
        if (bdpFloatBallConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
            bdpFloatBallConfig3 = null;
        }
        long endTime = bdpFloatBallConfig3.getEndTime();
        BdpFloatBallConfig bdpFloatBallConfig4 = this.mConfig;
        if (bdpFloatBallConfig4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
            bdpFloatBallConfig4 = null;
        }
        int i = bdpFloatBallConfig4.getSwitch();
        BdpFloatBallConfig bdpFloatBallConfig5 = this.mConfig;
        if (bdpFloatBallConfig5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
            bdpFloatBallConfig5 = null;
        }
        this.centerLink = bdpFloatBallConfig5.getCenterLink();
        BdpFloatBallConfig bdpFloatBallConfig6 = this.mConfig;
        if (bdpFloatBallConfig6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
            bdpFloatBallConfig6 = null;
        }
        this.centerType = bdpFloatBallConfig6.getCenterType();
        BdpFloatBallConfig bdpFloatBallConfig7 = this.mConfig;
        if (bdpFloatBallConfig7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
        } else {
            bdpFloatBallConfig2 = bdpFloatBallConfig7;
        }
        this.iconUrl = bdpFloatBallConfig2.getIconUrl();
        if (settingsTime >= startTime && settingsTime <= endTime) {
            z = false;
        } else {
            z = true;
        }
        if (!TextUtils.isEmpty(this.centerLink) && !TextUtils.isEmpty(this.centerType) && !TextUtils.isEmpty(this.iconUrl)) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean zEnableTeenMode = ((PermissionService) this.context.getService(PermissionService.class)).enableTeenMode();
        if (z || i == 0 || z2 || isRestrictedByCloseConfig() || zEnableTeenMode) {
            return false;
        }
        return true;
    }

    public final void setMCloseArea(FloatBallCloseLayout floatBallCloseLayout) {
        this.mCloseArea = floatBallCloseLayout;
    }

    public final void setMHelper(FestivalGuideHelper festivalGuideHelper) {
        this.mHelper = festivalGuideHelper;
    }

    public final void init(FrameLayout frameLayout) {
        if (frameLayout == null) {
            return;
        }
        this.mConfig = getConfig();
        if (!isDisplayable()) {
            return;
        }
        BdpPool.runOnMain(new ALambdaS572S0200000_47(this, frameLayout, 21));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FestivalGuideService(BdpAppContext context) {
        JSONObject jSONObjectOptJSONObject;
        BdpFloatBallConfig bdpFloatBallConfigFromJson;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_FLOAT_BALL_CONFIG.toString());
        this.mDefaultConfig = (jSONObjectLIZIZ == null || (jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject("default")) == null || (bdpFloatBallConfigFromJson = fromJson(jSONObjectOptJSONObject)) == null) ? new BdpFloatBallConfig(0L, 0L, 0, "", "", "", "", 0) : bdpFloatBallConfigFromJson;
    }

    public final BdpFloatBallConfig fromJson(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        try {
            Object objFromJson = new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), BdpFloatBallConfig.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "{\n            Gson().fro…ig::class.java)\n        }");
            return (BdpFloatBallConfig) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.cen.fes.fes4", "fj", "java/lang/Exception", ProfileManager.VERSION);
            return new BdpFloatBallConfig(0L, 0L, 0, "", "", "", "", 0);
        }
    }
}
