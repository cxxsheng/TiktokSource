package com.bytedance.ug.sdk.luckycat.lynx.service;

import X.C1156270g5O;
import X.C1156280g5P;
import X.C1158560g95;
import X.C1160410gC4;
import X.C1529780pnp;
import X.C1529800pnr;
import X.InterfaceC1525420pgn;
import X.InterfaceC1527450pk4;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.LoadTask;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.kit.resourceloader.loader.AssetsLoader;
import com.bytedance.ies.bullet.kit.resourceloader.loader.GeckoLoader;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LuckyCatResourceLoaderService extends ResourceLoaderService {
    @Override // com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService
    public final void deleteResource(ResourceInfo resourceInfo) throws JSONException {
        C1160410gC4.LIZJ("LuckyCatResourceLoader", "delete resource:" + resourceInfo);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", resourceInfo.getType());
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, resourceInfo.getSrcUri().getPath());
        jSONObject.put("channel", resourceInfo.getChannel());
        jSONObject.put("version", resourceInfo.getVersion());
        C1158560g95.onMonitorEvent("ug_sdk_luckycat_resource_deleted", 0, null, jSONObject, null, null);
        if (resourceInfo.getFrom() != ResourceFrom.GECKO) {
            super.deleteResource(resourceInfo);
            return;
        }
        try {
            C1160410gC4.LIZJ("LuckyCatResourceLoader", "deleteResource gecko");
            C1529780pnp.LJ.getClass();
            C1529800pnr.LIZ().LIZ(resourceInfo);
            ILoaderDepender loaderDepender = getResourceConfig().getGeckoConfig(resourceInfo.getAccessKey()).getLoaderDepender();
            if (loaderDepender instanceof InterfaceC1527450pk4) {
                TaskConfig taskConfig = new TaskConfig(resourceInfo.getAccessKey());
                taskConfig.setChannel(resourceInfo.getChannel());
                loaderDepender.deleteChannel(taskConfig);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ly.se.LuckyCatResourceLoaderService", "delres2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static boolean LIZ(String str, TaskConfig taskConfig) {
        InterfaceC1525420pgn interfaceC1525420pgn;
        C1156270g5O defaultGeckoConfigInfo = C1156280g5P.b.getDefaultGeckoConfigInfo();
        if (defaultGeckoConfigInfo != null && !defaultGeckoConfigInfo.LJFF()) {
            C1160410gC4.LIZ("LuckyCatResourceLoader", "settings disable gecko");
            return false;
        }
        TaskContext taskContext = taskConfig.getTaskContext();
        if (taskContext != null) {
            interfaceC1525420pgn = (InterfaceC1525420pgn) taskContext.LIZ(InterfaceC1525420pgn.class);
        } else {
            interfaceC1525420pgn = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("luckycat view ");
        sb.append(interfaceC1525420pgn);
        StringBuilderCache.release(sb);
        if (interfaceC1525420pgn == null) {
            return true;
        }
        return interfaceC1525420pgn.LIZIZ(str);
    }

    @Override // com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService
    public final ResourceInfo loadSync(String str, TaskConfig taskConfig) {
        ArrayList arrayList = new ArrayList();
        if (!LIZ(str, taskConfig)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadSync disable gecko, uri ");
            sb.append(str);
            C1160410gC4.LIZJ("LuckyCatResourceLoader", StringBuilderCache.release(sb));
            arrayList.add(GeckoLoader.class);
        }
        C1156270g5O defaultGeckoConfigInfo = C1156280g5P.b.getDefaultGeckoConfigInfo();
        if (defaultGeckoConfigInfo != null && !defaultGeckoConfigInfo.LJ()) {
            C1160410gC4.LIZ("LuckyCatResourceLoader", "settings disable gecko");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadSync disable buildin, uri ");
            sb2.append(str);
            C1160410gC4.LIZJ("LuckyCatResourceLoader", StringBuilderCache.release(sb2));
            arrayList.add(GeckoLoader.class);
        }
        if (!arrayList.isEmpty()) {
            taskConfig.getLoaderConfig().setRemovedLoader(arrayList);
        }
        return super.loadSync(str, taskConfig);
    }

    @Override // com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService
    public final LoadTask loadAsync(String str, TaskConfig taskConfig, Function1<? super ResourceInfo, Unit> function1, Function1<? super Throwable, Unit> function12) {
        ArrayList arrayList = new ArrayList();
        if (!LIZ(str, taskConfig)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadAsync disable gecko, uri ");
            sb.append(str);
            C1160410gC4.LIZJ("LuckyCatResourceLoader", StringBuilderCache.release(sb));
            arrayList.add(GeckoLoader.class);
        }
        C1156270g5O defaultGeckoConfigInfo = C1156280g5P.b.getDefaultGeckoConfigInfo();
        if (defaultGeckoConfigInfo != null && !defaultGeckoConfigInfo.LJ()) {
            C1160410gC4.LIZ("LuckyCatResourceLoader", "settings disable gecko");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadAsync disable buildin, uri ");
            sb2.append(str);
            C1160410gC4.LIZJ("LuckyCatResourceLoader", StringBuilderCache.release(sb2));
            arrayList.add(AssetsLoader.class);
        }
        if (!arrayList.isEmpty()) {
            taskConfig.getLoaderConfig().setRemovedLoader(arrayList);
        }
        return super.loadAsync(str, taskConfig, new ALambdaS254S0300000_31(this, taskConfig, function1, 24), function12);
    }
}
