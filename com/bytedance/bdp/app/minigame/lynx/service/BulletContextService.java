package com.bytedance.bdp.app.minigame.lynx.service;

import X.C2226471ByM;
import X.C2226751Byo;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.lynx.BdpGameBulletService;
import com.tt.miniapp.lynx.model.ContainerType;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class BulletContextService extends ContextService<BdpAppContext> {
    public final String TAG;
    public final ConcurrentHashMap<String, C2226471ByM> containerIdMap;

    public final void doInit() {
    }

    public final ConcurrentHashMap<String, C2226471ByM> getAllBulletContext() {
        return this.containerIdMap;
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
        BdpPool.postIOQuickly(new ALambdaS878S0100000_47(this, 66));
    }

    public final C2226471ByM getMiniGameBulletContext(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        return this.containerIdMap.get(containerId);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletContextService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "GameBulletBulletContextService";
        this.containerIdMap = new ConcurrentHashMap<>();
    }

    public final void addMiniGameBulletContext(String containerId, C2226471ByM bulletContext) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
        this.containerIdMap.put(containerId, bulletContext);
    }

    public final C2226471ByM removeMiniGameBulletContext(String containerId, String from) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(from, "from");
        return this.containerIdMap.remove(containerId);
    }

    public final JSONArray publishContainersInfo(String str, boolean z, String from) throws JSONException {
        C2226751Byo c2226751Byo;
        C2226751Byo c2226751Byo2;
        Intrinsics.checkNotNullParameter(from, "from");
        JSONArray jSONArray = null;
        for (Map.Entry<String, C2226471ByM> entry : this.containerIdMap.entrySet()) {
            String key = entry.getKey();
            C2226471ByM value = entry.getValue();
            boolean zAreEqual = Intrinsics.areEqual(value.LIZLLL, ContainerType.LYNX_POPUP.getValue());
            if (zAreEqual || ((c2226751Byo2 = value.LJIIIIZZ) != null && c2226751Byo2.isAttachedToWindow())) {
                if (jSONArray == null) {
                    jSONArray = new JSONArray();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("from", from);
                jSONObject.put("tag", value.LIZJ);
                jSONObject.put("containerId", key);
                jSONObject.put("container_type", value.LIZLLL);
                if (!zAreEqual && (c2226751Byo = value.LJIIIIZZ) != null) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c2226751Byo, iArr);
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(NativeDimenUtil.convertPxToRx(iArr[0]));
                    jSONArray2.put(NativeDimenUtil.convertPxToRx(iArr[1]));
                    jSONArray2.put(NativeDimenUtil.convertPxToRx(iArr[0] + c2226751Byo.getWidth()));
                    jSONArray2.put(NativeDimenUtil.convertPxToRx(iArr[1] + c2226751Byo.getHeight()));
                    jSONObject.put("coordinate", jSONArray2);
                }
                jSONArray.put(jSONObject);
            }
        }
        if (!z) {
            if (jSONArray == null) {
                if (!this.containerIdMap.isEmpty()) {
                    return jSONArray;
                }
            } else {
                BdpGameBulletService bdpGameBulletService = (BdpGameBulletService) BdpManager.getInst().getService(BdpGameBulletService.class);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("timestamp", System.currentTimeMillis());
                jSONObject2.put("info", jSONArray);
                jSONObject2.put("mp_id", getAppContext().getAppInfo().getAppId());
                bdpGameBulletService.publishBulletEvent(false, "mg_containers_info_change", jSONObject2);
            }
        }
        return jSONArray;
    }
}
