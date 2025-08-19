package com.bytedance.bdp.app.miniapp.lynx.service;

import X.C2226331By8;
import X.C2226501ByP;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BulletContextService extends ContextService<BdpAppContext> {
    public final String TAG;
    public C2226331By8 a;
    public final ConcurrentHashMap<String, C2226501ByP> containerIdMap;

    public final void doInit() {
    }

    public final ConcurrentHashMap<String, C2226501ByP> getAllBulletContext() {
        return this.containerIdMap;
    }

    public final C2226331By8 getLiveWindowData() {
        return this.a;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        if (this.containerIdMap.isEmpty()) {
            return;
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release mp_id=");
        sb.append(getAppContext().getAppInfo().getAppId());
        BdpLogger.i(str, StringBuilderCache.release(sb));
        BdpPool.postIOQuickly(new ALambdaS878S0100000_47(this, 34));
    }

    public final void setLiveWindowData(C2226331By8 c2226331By8) {
        this.a = c2226331By8;
    }

    public final C2226501ByP getBdpBulletContext(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        return this.containerIdMap.get(containerId);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletContextService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "OneBulletBulletContextService";
        this.containerIdMap = new ConcurrentHashMap<>();
    }

    public final void addBdpBulletContext(String containerId, C2226501ByP bdpBulletContext) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(bdpBulletContext, "bdpBulletContext");
        this.containerIdMap.put(containerId, bdpBulletContext);
    }

    public final C2226501ByP removeBdpBulletContext(String containerId, String from) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(from, "from");
        return this.containerIdMap.remove(containerId);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONArray publishContainersInfo(java.lang.String r16, boolean r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.lynx.service.BulletContextService.publishContainersInfo(java.lang.String, boolean, java.lang.String):org.json.JSONArray");
    }
}
