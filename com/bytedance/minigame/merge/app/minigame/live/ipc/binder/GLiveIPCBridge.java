package com.bytedance.minigame.merge.app.minigame.live.ipc.binder;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveConst;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveEventUtil;
import com.tt.miniapp.event.origin.OriginHelper;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.ALambdaS1S1401000_11;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GLiveIPCBridge {
    public static final GLiveIPCBridge INSTANCE = new GLiveIPCBridge();

    public static final class PARAM {
        public static final PARAM INSTANCE = new PARAM();
    }

    private final BdpIPC getMainIpc() {
        return BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC();
    }

    private final MainGameIpcProvider getMainGameIpcProvider() {
        BdpIPC mainIpc = getMainIpc();
        if (mainIpc != null) {
            return (MainGameIpcProvider) mainIpc.create(MainGameIpcProvider.class);
        }
        return null;
    }

    public final void canStartLive(IpcBaseCallback<Integer> ipcCallback) {
        Intrinsics.checkNotNullParameter(ipcCallback, "ipcCallback");
        MainGameIpcProvider mainGameIpcProvider = getMainGameIpcProvider();
        if (mainGameIpcProvider == null) {
            ipcCallback.onResponse(103, "canStartLive ERROR: null ipc-provider", null);
            AppBrandLogger.e("GLive.client.ipc.binder.bridge", "canStartLive ERROR: null ipc-provider");
        } else {
            BdpPool.execute(new ALambdaS536S0200000_11(mainGameIpcProvider, (MainGameIpcProvider) ipcCallback, (IpcBaseCallback<Integer>) 62));
        }
    }

    public final void initHostEnv(IpcBaseCallback<Bundle> ipcCallback) {
        Intrinsics.checkNotNullParameter(ipcCallback, "ipcCallback");
        MainGameIpcProvider mainGameIpcProvider = getMainGameIpcProvider();
        if (mainGameIpcProvider == null) {
            ipcCallback.onResponse(103, "initHostEnv ERROR: null ipc-provider", null);
            AppBrandLogger.e("GLive.client.ipc.binder.bridge", "initHostEnv ERROR: null ipc-provider");
        } else {
            BdpPool.execute(new ALambdaS536S0200000_11(mainGameIpcProvider, (MainGameIpcProvider) ipcCallback, (IpcBaseCallback<Integer>) 63));
        }
    }

    public final void jumpToGame(final GameLiveServiceImpl service, IAppInfo entity) {
        String str;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str2;
        String startPage;
        boolean z;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(entity, "entity");
        MetaInfo metaInfo = service.getAppContext().getAppInfo().getMetaInfo();
        String customField = null;
        if (metaInfo != null) {
            str = metaInfo.appId;
        } else {
            str = null;
        }
        JSONObject originJson = ((OriginHelper) service.getAppContext().getService(OriginHelper.class)).getOriginJson();
        if (originJson != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(originJson);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        MetaInfo metaInfo2 = entity.getMetaInfo();
        if (metaInfo2 != null) {
            str2 = metaInfo2.appId;
        } else {
            str2 = null;
        }
        SchemaInfo schemeInfo = entity.getSchemeInfo();
        if (schemeInfo != null) {
            startPage = schemeInfo.getStartPage();
        } else {
            startPage = null;
        }
        SchemaInfo schemeInfo2 = entity.getSchemeInfo();
        if (schemeInfo2 != null) {
            customField = schemeInfo2.getCustomField("query");
        }
        String strName = entity.getVersionType().name();
        MetaInfo metaInfo3 = entity.getMetaInfo();
        if (metaInfo3 != null) {
            z = metaInfo3.isGame;
        } else {
            z = true;
        }
        MainGameIpcProvider mainGameIpcProvider = getMainGameIpcProvider();
        if (mainGameIpcProvider != null) {
            mainGameIpcProvider.jumpToGame(str, str2, startPage, customField, strName, z, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, new IpcBaseCallback<Bundle>() { // from class: com.bytedance.minigame.merge.app.minigame.live.ipc.binder.GLiveIPCBridge.jumpToGame.1
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public void onResponse(int i, String str3, Bundle bundle) {
                    boolean z2;
                    if (i == 100) {
                        if (bundle == null) {
                            AppBrandLogger.e("GLive.client.ipc.binder.bridge", "jumpToGame failed, host process died");
                            return;
                        }
                        if (bundle.getInt("live_action_code", -255) == 0) {
                            z2 = true;
                            GLiveEventUtil.INSTANCE.mpPopupClick(service.getAppContext(), "leave_game", "switch_game");
                        } else {
                            z2 = false;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("jumpToGame succeed?");
                        sb.append(z2);
                        AppBrandLogger.d("GLive.client.ipc.binder.bridge", StringBuilderCache.release(sb));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("jumpToGame ipc error, message=");
                    sb2.append(str3);
                    AppBrandLogger.e("GLive.client.ipc.binder.bridge", StringBuilderCache.release(sb2));
                }
            });
            if (str != null) {
                GLiveEventUtil.INSTANCE.mpClick(str, entity);
                return;
            }
            return;
        }
        AppBrandLogger.e("GLive.client.ipc.binder.bridge", "jumpToGame ERROR: null ipc-provider");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.minigame.merge.app.minigame.live.ipc.binder.GLiveIPCBridge$startLiving$ipcCallbackFilter$1] */
    public final void startLiving(final GameLiveServiceImpl service, final Bundle param, final IpcBaseCallback<Bundle> ipcCallback) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(ipcCallback, "ipcCallback");
        final MainGameIpcProvider mainGameIpcProvider = getMainGameIpcProvider();
        if (mainGameIpcProvider == null) {
            ipcCallback.onResponse(103, "startLiving ERROR: null ipc-provider", null);
            AppBrandLogger.e("GLive.client.ipc.binder.bridge", "startLiving ERROR: null ipc-provider");
        } else {
            ?? r2 = new IpcBaseCallback<Bundle>() { // from class: com.bytedance.minigame.merge.app.minigame.live.ipc.binder.GLiveIPCBridge$startLiving$ipcCallbackFilter$1
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public void onResponse(int i, String str, Bundle bundle) {
                    Integer numValueOf;
                    if (bundle != null && (numValueOf = Integer.valueOf(bundle.getInt("live_action_code", -255))) != null && i == 100 && IBdpLiveConst.INSTANCE.getCODE_LIVE_CR_FOR_AUTH().contains(numValueOf)) {
                        if (20054 == numValueOf.intValue()) {
                            service.getMVerifyHelper$minigame_ext_live_stream_release().showLiveAgreement(new ALambdaS1S1401000_11(param, (Bundle) ipcCallback, (IpcBaseCallback<Bundle>) i, (int) str, (String) bundle, (Bundle) mainGameIpcProvider, (MainGameIpcProvider) 0));
                            return;
                        } else {
                            service.getMVerifyHelper$minigame_ext_live_stream_release().openUserVerify(false, new ALambdaS1S1401000_11((IpcBaseCallback) ipcCallback, (IpcBaseCallback<Bundle>) i, (int) str, (String) bundle, (Bundle) mainGameIpcProvider, (MainGameIpcProvider) param, (Bundle) 1));
                            return;
                        }
                    }
                    ipcCallback.onResponse(i, str, bundle);
                }
            };
            BdpLogger.d("GLive.client.ipc.binder.bridge", "startLiving wrapper ipc callback");
            BdpPool.execute(new ALambdaS285S0300000_11(mainGameIpcProvider, param, (GLiveIPCBridge$startLiving$ipcCallbackFilter$1) r2, 12));
        }
    }
}
