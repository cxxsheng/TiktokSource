package com.bytedance.bdp.live.livecontainer.sonicgame;

import X.C1678660tfx;
import X.C2350371Gsi;
import android.content.Context;
import android.view.Surface;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginInstanceLauncher;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginStatusListener;
import com.bytedance.bdp.live.livecontainer.base.LiveContainerParams;
import com.bytedance.bdp.live.livecontainer.base.ability.BdpLogger;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo;
import com.bytedance.bdp.live.livecontainer.sonicgame.ISonicGameStatusListener;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpInteractHostMethodService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class SonicPluginLauncher implements ILivePluginInstanceLauncher<SonicPluginStartParams, ISonicGameStatusListener> {
    public IBdpAppInstance LIZ;
    public final String LIZIZ;

    public final void tryCleanAppInstance() {
        IBdpAppInstance iBdpAppInstance = this.LIZ;
        if (iBdpAppInstance != null) {
            iBdpAppInstance.finish();
            BdpAppContainer appContainer = iBdpAppInstance.getAppContainer();
            if (appContainer != null) {
                appContainer.destroy();
            }
            this.LIZ = null;
        }
    }

    public SonicPluginLauncher(String str) {
        this.LIZIZ = str;
    }

    @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginInstanceLauncher
    public final void setSurface(String str, Surface surface) {
        SonicMethodManager.INSTANCE.getClass();
        BdpInteractHostMethodService bdpInteractHostMethodService = SonicMethodManager.LIZ;
        if (bdpInteractHostMethodService != null) {
            bdpInteractHostMethodService.setSurface(str, surface);
        }
    }

    @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginInstanceLauncher
    public final void download(LiveSchemaInfo liveSchemaInfo, LiveContainerParams liveContainerParams, ILivePluginStatusListener iLivePluginStatusListener) {
        Map<String, String> linkedHashMap;
        final ISonicGameStatusListener iSonicGameStatusListener = (ISonicGameStatusListener) iLivePluginStatusListener;
        String string = liveSchemaInfo.q.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "uri.toString()");
        BdpAppPreloadEntity bdpAppPreloadEntity = new BdpAppPreloadEntity(string, 2);
        BdpAppPreloadListener bdpAppPreloadListener = new BdpAppPreloadListener() { // from class: X.1Gsj
            @Override // com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener
            public final void onPreloadPause(String str) {
            }

            @Override // com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener
            public final void onPreloadResume() {
            }

            @Override // com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener
            public final void onPreloadStart() {
            }

            @Override // com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener
            public final void onPreloadProgress(int i) {
                ISonicGameStatusListener iSonicGameStatusListener2 = iSonicGameStatusListener;
                if (iSonicGameStatusListener2 != null) {
                    iSonicGameStatusListener2.onDownloadingProgress(this.LIZ.LIZIZ, i);
                }
            }

            @Override // com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener
            public final void onPreloadFinish(int i, String str, JSONObject jSONObject) {
                ISonicGameStatusListener iSonicGameStatusListener2;
                if (jSONObject != null && (iSonicGameStatusListener2 = iSonicGameStatusListener) != null) {
                    iSonicGameStatusListener2.onGameConfigLoad(jSONObject);
                }
                if (i == 0) {
                    ISonicGameStatusListener iSonicGameStatusListener3 = iSonicGameStatusListener;
                    if (iSonicGameStatusListener3 != null) {
                        iSonicGameStatusListener3.onDownLoadSuccess(this.LIZ.LIZIZ);
                        return;
                    }
                    return;
                }
                ISonicGameStatusListener iSonicGameStatusListener4 = iSonicGameStatusListener;
                if (iSonicGameStatusListener4 == null) {
                    return;
                }
                String str2 = this.LIZ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download fail ");
                sb.append(i);
                sb.append(' ');
                sb.append(str);
                iSonicGameStatusListener4.onFail(str2, StringBuilderCache.release(sb));
            }
        };
        BdpPlatformService bdpPlatformService = C1678660tfx.LIZ;
        if (liveContainerParams == null || (linkedHashMap = liveContainerParams.getExtraMap()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.put("plugin_name", "com.ss.android.ugc.aweme.miniapp");
        BdpPlatformService bdpPlatformService2 = C1678660tfx.LIZ;
        if (bdpPlatformService2 != null) {
            bdpPlatformService2.preload(bdpAppPreloadEntity, linkedHashMap, bdpAppPreloadListener);
        }
    }

    @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginInstanceLauncher
    public final void open(LiveSchemaInfo liveSchemaInfo, LiveContainerParams liveContainerParams, ILivePluginStatusListener iLivePluginStatusListener) {
        BdpAppContainer appContainer;
        SonicPluginStartParams sonicPluginStartParams = (SonicPluginStartParams) liveContainerParams;
        ISonicGameStatusListener iSonicGameStatusListener = (ISonicGameStatusListener) iLivePluginStatusListener;
        if ((sonicPluginStartParams.LIZJ instanceof FragmentActivity) && sonicPluginStartParams.LIZLLL != null) {
            BdpStartUpParam bdpStartUpParam = new BdpStartUpParam();
            bdpStartUpParam.setStartMode("host");
            ViewGroup viewGroup = sonicPluginStartParams.LJIIIIZZ;
            Context context = null;
            if (viewGroup != null) {
                ViewGroup viewGroup2 = sonicPluginStartParams.LIZLLL;
                Context context2 = sonicPluginStartParams.LIZJ;
                if (context2 instanceof FragmentActivity) {
                    context = context2;
                }
                bdpStartUpParam.setAppContainer(new BdpAppContainer(viewGroup2, viewGroup, (FragmentActivity) context));
            } else {
                ViewGroup viewGroup3 = sonicPluginStartParams.LIZLLL;
                Context context3 = sonicPluginStartParams.LIZJ;
                if (context3 instanceof FragmentActivity) {
                    context = context3;
                }
                bdpStartUpParam.setAppContainer(new BdpAppContainer(viewGroup3, (FragmentActivity) context));
            }
            BdpAppContainer appContainer2 = bdpStartUpParam.getAppContainer();
            if (appContainer2 != null) {
                appContainer2.setUseFixSizeRootView(sonicPluginStartParams.LJIIIZ);
            }
            BdpAppContainer appContainer3 = bdpStartUpParam.getAppContainer();
            if (appContainer3 != null) {
                appContainer3.setRootViewWidth(sonicPluginStartParams.LJIIJ);
            }
            BdpAppContainer appContainer4 = bdpStartUpParam.getAppContainer();
            if (appContainer4 != null) {
                appContainer4.setRootViewHeight(sonicPluginStartParams.LJIIJJI);
            }
            BdpAppContainer appContainer5 = bdpStartUpParam.getAppContainer();
            if (appContainer5 != null) {
                appContainer5.setUseFixSizeFloatView(sonicPluginStartParams.LJIIL);
            }
            BdpAppContainer appContainer6 = bdpStartUpParam.getAppContainer();
            if (appContainer6 != null) {
                appContainer6.setFloatViewWidth(sonicPluginStartParams.LJIILIIL);
            }
            BdpAppContainer appContainer7 = bdpStartUpParam.getAppContainer();
            if (appContainer7 != null) {
                appContainer7.setFloatViewHeight(sonicPluginStartParams.LJIILJJIL);
            }
            BdpAppContainer appContainer8 = bdpStartUpParam.getAppContainer();
            if (appContainer8 != null) {
                appContainer8.setWindow(sonicPluginStartParams.LJ);
            }
            if (sonicPluginStartParams.LJFF && (appContainer = bdpStartUpParam.getAppContainer()) != null) {
                appContainer.setKeyboardStyle(1);
            }
            bdpStartUpParam.put("key_ext_config_json", sonicPluginStartParams.getMap().get("key_ext_config_json"));
            bdpStartUpParam.put("debug", Boolean.valueOf(sonicPluginStartParams.LJI));
            bdpStartUpParam.put("force_open_v_console", Boolean.valueOf(sonicPluginStartParams.getForceOpenVConsole()));
            C2350371Gsi c2350371Gsi = new C2350371Gsi(this, iSonicGameStatusListener);
            BdpPlatformService bdpPlatformService = C1678660tfx.LIZ;
            String string = liveSchemaInfo.q.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "uri.toString()");
            BdpLogger bdpLogger = BdpLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload sonic game: ");
            sb.append(string);
            bdpLogger.i("SonicGameService", StringBuilderCache.release(sb));
            bdpStartUpParam.setPluginName("com.ss.android.ugc.aweme.miniapp");
            BdpPlatformService bdpPlatformService2 = C1678660tfx.LIZ;
            if (bdpPlatformService2 != null) {
                bdpPlatformService2.open(string, bdpStartUpParam, c2350371Gsi);
                return;
            }
            return;
        }
        if (iSonicGameStatusListener == null) {
            return;
        }
        iSonicGameStatusListener.onFail(this.LIZIZ, "context must be FragmentActivity");
    }
}
