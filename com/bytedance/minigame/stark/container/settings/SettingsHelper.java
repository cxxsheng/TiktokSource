package com.bytedance.minigame.stark.container.settings;

import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.settings.BdpAppSettingsService;
import com.bytedance.bdp.appbase.settings.SettingsRequest;
import com.bytedance.bdp.appbase.settings.SettingsResponse;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SettingsHelper {
    public final String callerName;
    public final String packageName;

    public SettingsHelper(final Context context, String appid, String versionType, String hostId, final Function1<? super JSONObject, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appid, "appid");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(hostId, "hostId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.packageName = "com.bytedance.stark.container";
        this.callerName = "starkcontainer";
        HashMap map = new HashMap();
        map.put("version_type", versionType);
        map.put("hostid", hostId);
        SettingsRequest.Builder builder = new SettingsRequest.Builder();
        builder.setCallerName("starkcontainer");
        builder.setAppId(appid);
        builder.setQueryParams(map);
        final SettingsRequest settingsRequestBuild = builder.build();
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.bytedance.minigame.stark.container.settings.SettingsHelper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SettingsResponse settingsResponseRequestBdpSettings = ((BdpAppSettingsService) BdpManager.getInst().getService(BdpAppSettingsService.class)).requestBdpSettings(context, settingsRequestBuild);
                Intrinsics.checkNotNullExpressionValue(settingsResponseRequestBdpSettings, "getInst().getService(Bdp…context, settingsRequest)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("code-->");
                sb.append(settingsResponseRequestBdpSettings.code);
                sb.append(",message-->");
                sb.append(settingsResponseRequestBdpSettings.message);
                sb.append(",settings-->");
                sb.append(settingsResponseRequestBdpSettings.settings);
                BdpLogger.e("SettingsHelper", StringBuilderCache.release(sb));
                JSONObject jSONObject = settingsResponseRequestBdpSettings.settings;
                if (jSONObject != null) {
                    callback.invoke(jSONObject);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                callback.invoke(new JSONObject());
            }
        });
    }
}
