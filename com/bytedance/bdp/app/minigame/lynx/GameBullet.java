package com.bytedance.bdp.app.minigame.lynx;

import X.C2226371ByC;
import X.C2226441ByJ;
import X.C2226451ByK;
import X.C2226471ByM;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.app.minigame.lynx.service.BulletContextService;
import com.bytedance.bdp.app.minigame.lynx.view.MiniGameBulletCard;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.lynx.BdpGameBulletService;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.MiniGameBulletStartUpParam;
import com.tt.miniapp.lynx.model.ContainerType;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class GameBullet {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(28));

    public static String LIZ(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        C2226471ByM c2226471ByMLIZ = C2226371ByC.LIZ(containerId);
        if (c2226471ByMLIZ == null) {
            return "something is null";
        }
        if (Intrinsics.areEqual(c2226471ByMLIZ.LIZLLL, ContainerType.LYNX_CARD.getValue())) {
            LIZ.getValue().getClass();
            return MiniGameBulletCard.LIZ(containerId);
        }
        return "not support type";
    }

    public static void LIZIZ(BdpAppContext context, MiniGameBulletStartUpParam startUpParam, final IBulletLifecycleListener iBulletLifecycleListener) {
        String containerType;
        Map<String, Object> mapJsonToMap;
        MiniGameBulletCard miniGameBulletCard;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        if (TextUtils.isEmpty(startUpParam.getContainerType())) {
            containerType = ContainerType.LYNX_POPUP.getValue();
        } else {
            containerType = startUpParam.getContainerType();
        }
        if (containerType == null) {
            containerType = ContainerType.LYNX_POPUP.getValue();
        }
        String appId = context.getAppInfo().getAppId();
        String tag = startUpParam.getTag();
        String schema = startUpParam.getSchema();
        startUpParam.getInMainProcess();
        JSONObject initialData = startUpParam.getInitialData();
        Map<String, Object> mapJsonToMap2 = null;
        if (initialData != null) {
            mapJsonToMap = JsonUtils.Companion.jsonToMap(initialData);
        } else {
            mapJsonToMap = null;
        }
        JSONObject globalProps = startUpParam.getGlobalProps();
        if (globalProps != null) {
            mapJsonToMap2 = JsonUtils.Companion.jsonToMap(globalProps);
        }
        C2226471ByM c2226471ByM = new C2226471ByM(string, appId, tag, containerType, schema, mapJsonToMap, mapJsonToMap2);
        Application application = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        BdpGameBulletService bdpGameBulletService = (BdpGameBulletService) BdpManager.getInst().getService(BdpGameBulletService.class);
        Intrinsics.checkNotNullExpressionValue(application, "application");
        bdpGameBulletService.ensureEnvInit(application);
        IBulletLifecycleListener iBulletLifecycleListener2 = new IBulletLifecycleListener() { // from class: X.1ByN
            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onOpen() {
                BdpLogger.i("GameBullet", "onOpen");
                IBulletLifecycleListener iBulletLifecycleListener3 = iBulletLifecycleListener;
                if (iBulletLifecycleListener3 != null) {
                    iBulletLifecycleListener3.onOpen();
                }
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onLoadFailed(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                BdpLogger.e("GameBullet", "onLoadFailed", msg);
                IBulletLifecycleListener iBulletLifecycleListener3 = iBulletLifecycleListener;
                if (iBulletLifecycleListener3 != null) {
                    iBulletLifecycleListener3.onLoadFailed(msg);
                }
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onClose(String containerId) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onClose containerId=");
                sb.append(containerId);
                BdpLogger.i("GameBullet", StringBuilderCache.release(sb));
                IBulletLifecycleListener iBulletLifecycleListener3 = iBulletLifecycleListener;
                if (iBulletLifecycleListener3 != null) {
                    iBulletLifecycleListener3.onClose(containerId);
                }
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onLoadFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                BdpLogger.e("GameBullet", "onLoadFailed", throwable);
                IBulletLifecycleListener iBulletLifecycleListener3 = iBulletLifecycleListener;
                if (iBulletLifecycleListener3 != null) {
                    iBulletLifecycleListener3.onLoadFailed(throwable);
                }
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onLoadSuccess(String containerId) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadSuccess containerId=");
                sb.append(containerId);
                BdpLogger.i("GameBullet", StringBuilderCache.release(sb));
                IBulletLifecycleListener iBulletLifecycleListener3 = iBulletLifecycleListener;
                if (iBulletLifecycleListener3 != null) {
                    iBulletLifecycleListener3.onLoadSuccess(containerId);
                }
            }
        };
        if (TextUtils.isEmpty(c2226471ByM.LJ)) {
            iBulletLifecycleListener2.onLoadFailed("schema is empty");
        } else {
            String str = c2226471ByM.LIZLLL;
            ContainerType containerType2 = ContainerType.LYNX_CARD;
            String str2 = "";
            if (!Intrinsics.areEqual(str, containerType2.getValue()) && !Intrinsics.areEqual(c2226471ByM.LIZLLL, ContainerType.LYNX_POPUP.getValue()) && !Intrinsics.areEqual(c2226471ByM.LIZLLL, ContainerType.LYNX_PAGE.getValue())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unsupport containerType:");
                String str3 = c2226471ByM.LIZLLL;
                if (str3 != null) {
                    str2 = str3;
                }
                sb.append(str2);
                iBulletLifecycleListener2.onLoadFailed(StringBuilderCache.release(sb));
            } else {
                ConcurrentHashMap<String, String> concurrentHashMap = C2226371ByC.LIZ;
                String str4 = c2226471ByM.LIZ;
                String str5 = c2226471ByM.LIZIZ;
                if (str5 != null) {
                    str2 = str5;
                }
                concurrentHashMap.put(str4, str2);
                ((BulletContextService) context.getService(BulletContextService.class)).addMiniGameBulletContext(c2226471ByM.LIZ, c2226471ByM);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("open: ");
                sb2.append(c2226471ByM.LJ);
                BdpLogger.i("GameBullet", StringBuilderCache.release(sb2));
                if (Intrinsics.areEqual(c2226471ByM.LIZLLL, containerType2.getValue()) && (miniGameBulletCard = (MiniGameBulletCard) LIZ.getValue()) != null) {
                    C2226441ByJ c2226441ByJ = new C2226441ByJ(context, c2226471ByM);
                    c2226441ByJ.LIZJ = iBulletLifecycleListener2;
                    C2226451ByK c2226451ByK = new C2226451ByK(c2226441ByJ.LIZ, c2226441ByJ.LIZIZ);
                    c2226451ByK.LIZJ = iBulletLifecycleListener2;
                    ((GameTimeline) context.getService(GameTimeline.class)).bulletContainerShow();
                    miniGameBulletCard.LIZJ(c2226451ByK);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("unsupport container_type:");
                    sb3.append(c2226471ByM.LIZLLL);
                    iBulletLifecycleListener2.onLoadFailed(StringBuilderCache.release(sb3));
                }
            }
        }
        ((BulletContextService) context.getService(BulletContextService.class)).doInit();
    }
}
