package com.bytedance.interaction.game;

import X.C1158580g97;
import X.C1501000p3P;
import X.C1507410pDk;
import X.C1529350pn8;
import X.C1529520pnP;
import X.C1547860qGz;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.interaction.game.api.config.InteractiveConfig;
import com.bytedance.interaction.game.api.container.IInteractionAppService;
import com.bytedance.interaction.game.api.container.IMergeInteractionAppService;
import com.bytedance.interaction.game.api.preload.IGamePreloadService;
import com.bytedance.interaction.game.api.service.InteractionServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class InteractiveGameSDK implements IInteractionAppService, IMergeInteractionAppService {
    public static boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static InteractiveConfig LIZLLL;
    public static final InteractiveGameSDK LIZ = new InteractiveGameSDK();
    public static final CopyOnWriteArrayList<String> LJ = new CopyOnWriteArrayList<>();

    @Override // com.bytedance.interaction.game.api.container.IInteractionAppService, com.bytedance.interaction.game.api.container.IMergeInteractionAppService
    public final void setDebug(boolean z) {
        LIZIZ = z;
    }

    @Override // com.bytedance.interaction.game.api.container.IInteractionAppService, com.bytedance.interaction.game.api.container.IMergeInteractionAppService
    public final boolean isInteractionGame(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return LJ.contains(appId);
    }

    @Override // com.bytedance.interaction.game.api.container.IInteractionAppService, com.bytedance.interaction.game.api.container.IMergeInteractionAppService
    public final void registerGame(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = LJ;
        if (!copyOnWriteArrayList.contains(appId)) {
            copyOnWriteArrayList.add(appId);
        }
    }

    @Override // com.bytedance.interaction.game.api.container.IInteractionAppService, com.bytedance.interaction.game.api.container.IMergeInteractionAppService
    public final void removeInteractionGame(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = LJ;
        if (copyOnWriteArrayList.contains(appId)) {
            copyOnWriteArrayList.remove(appId);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0067 A[PHI: r10
      0x0067: PHI (r10v5 java.lang.String) = (r10v0 java.lang.String), (r10v6 java.lang.String) binds: [B:15:0x0065, B:13:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f A[PHI: r10
      0x006f: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String), (r10v5 java.lang.String) binds: [B:15:0x0065, B:17:0x0069, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073 A[PHI: r10 r11
      0x0073: PHI (r10v4 java.lang.String) = (r10v1 java.lang.String), (r10v5 java.lang.String) binds: [B:21:0x0071, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0073: PHI (r11v3 java.lang.String) = (r11v0 java.lang.String), (r11v4 java.lang.String) binds: [B:21:0x0071, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007b A[PHI: r10 r11
      0x007b: PHI (r10v2 java.lang.String) = (r10v1 java.lang.String), (r10v4 java.lang.String), (r10v4 java.lang.String) binds: [B:21:0x0071, B:23:0x0075, B:25:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String), (r11v3 java.lang.String) binds: [B:21:0x0071, B:23:0x0075, B:25:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.interaction.game.api.container.IInteractionAppService, com.bytedance.interaction.game.api.container.IMergeInteractionAppService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init(android.app.Application r26, com.bytedance.interaction.game.api.config.InteractiveConfig r27) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.interaction.game.InteractiveGameSDK.init(android.app.Application, com.bytedance.interaction.game.api.config.InteractiveConfig):void");
    }

    @Override // com.bytedance.interaction.game.api.container.IInteractionAppService, com.bytedance.interaction.game.api.container.IMergeInteractionAppService
    public final void open(final Context context, Bundle extra, String originSchema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        try {
            IGamePreloadService iGamePreloadService = (IGamePreloadService) InteractionServiceManager.INSTANCE.getService(IGamePreloadService.class);
            if (iGamePreloadService != null) {
                iGamePreloadService.preloadMeta(originSchema);
            }
            Uri originUri = Uri.parse(originSchema);
            Intrinsics.checkNotNullExpressionValue(originUri, "originUri");
            final Uri uriLIZ = C1507410pDk.LIZ(originUri);
            C1529350pn8.LIZJ(uriLIZ, "interactive_sdk");
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            C1547860qGz.j.put(string, new C1547860qGz(originSchema, string));
            final RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            Bundle bundle = new Bundle();
            bundle.putString("mini_game_origin_schema", originSchema);
            bundle.putBundle("mp_launch_extra", extra);
            bundle.putString("monitor_id", string);
            routerOpenConfig.setBundle(bundle);
            routerOpenConfig.setLynxPreloadJsFileProvider(new ALambdaS909S0100000_25(uriLIZ, 30));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String string2 = uriLIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "uri.toString()");
            JSONObject jSONObjectLIZ = C1158580g97.LIZ(string2);
            if (jSONObjectLIZ != null) {
                linkedHashMap.put("STATIC_SETTINGS_DATA", jSONObjectLIZ);
            }
            linkedHashMap.put("mini_game_schema", originSchema);
            routerOpenConfig.setGlobalProps(linkedHashMap);
            C1501000p3P.LJ("interactive_router", "interactive game open", MapsKt__MapsKt.mapOf(TuplesKt.to("originSchema", originSchema), TuplesKt.to("uri", uriLIZ.toString()), TuplesKt.to(MiPushMessage.KEY_EXTRA, extra.toString())));
            ExecutorService executorService = C1529520pnP.LIZ;
            C1529520pnP.LIZIZ.post(new Runnable() { // from class: X.0oke
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BulletSdk.INSTANCE.open(context, uriLIZ, routerOpenConfig, "interaction_game");
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.int1.gam.int18", "op", "java/lang/Exception", ProfileManager.VERSION);
            C1501000p3P.LIZIZ("interactive_router", "interactive game open error", MapsKt__MapsKt.mapOf(TuplesKt.to("originSchema", originSchema), TuplesKt.to("message", e.getMessage())));
        }
    }
}
