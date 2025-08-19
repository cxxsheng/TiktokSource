package com.minigame.merge.miniapp.ad.context;

import X.C1CDW;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.game.AbsMinigameContextService;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.ad.model.AdModel;
import com.minigame.merge.miniapp.ad.model.AdType;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;
import com.minigame.merge.miniapp.game.DiversionTool;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AdContextService extends ContextService<BdpAppContext> {
    public JSONArray a;
    public List<AdModel> b;
    public long c;
    public final AtomicInteger d;
    public final AtomicInteger e;
    public final AtomicInteger f;
    public final AtomicInteger g;
    public final ConcurrentLinkedQueue<Long> h;
    public final ConcurrentLinkedQueue<Long> i;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public int getShowVideoAdCount() {
        return this.f.get();
    }

    public int getVideoAdPlayCount() {
        return this.d.get();
    }

    public int getVideoAdPlayFinishCount() {
        return this.e.get();
    }

    public void increaseVideoAdPlayCount() {
        this.d.incrementAndGet();
    }

    public void resetStartTime() {
        this.c = SystemClock.elapsedRealtime();
    }

    public String getAid() {
        return HostAppInfoUtil.getHostInfo().getAppId();
    }

    public String getGroupId() {
        return ((DiversionTool) getAppContext().getService(DiversionTool.class)).getGroupId();
    }

    public void increaseShowVideoAdCount() {
        this.f.incrementAndGet();
        if (this.h.size() <= 10) {
            this.h.offer(Long.valueOf(SystemClock.elapsedRealtime() - this.c));
        }
    }

    public void initAdCount() {
        this.d.set(0);
        this.e.set(0);
        this.f.set(0);
        this.g.set(0);
        this.h.clear();
        this.i.clear();
    }

    public void onInterstitialAdShow() {
        this.g.incrementAndGet();
        if (this.i.size() <= 10) {
            this.i.offer(Long.valueOf(SystemClock.elapsedRealtime() - this.c));
        }
    }

    public JSONObject getAdFeature() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.h.isEmpty()) {
                JSONObject jSONObject2 = new JSONObject();
                ConcurrentLinkedQueue<Long> concurrentLinkedQueue = this.h;
                JSONArray jSONArray = new JSONArray();
                while (!concurrentLinkedQueue.isEmpty()) {
                    jSONArray.put(concurrentLinkedQueue.poll());
                }
                jSONObject.put("ad_video", jSONObject2.put("ad_start_time", jSONArray));
            }
            if (!this.i.isEmpty()) {
                JSONObject jSONObjectPut = new JSONObject().put("ad_cnt", this.g.get());
                ConcurrentLinkedQueue<Long> concurrentLinkedQueue2 = this.i;
                JSONArray jSONArray2 = new JSONArray();
                while (!concurrentLinkedQueue2.isEmpty()) {
                    jSONArray2.put(concurrentLinkedQueue2.poll());
                }
                jSONObject.put("ad_int", jSONObjectPut.put("ad_start_time", jSONArray2));
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ad.con5.adc10", "getAdFeature", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public List<AdModel> getAdList() {
        JSONArray adArray;
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null && (adArray = metaInfo.getAdArray()) != this.a) {
            ArrayList arrayList = new ArrayList();
            try {
                int length = adArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(AdModel.LIZ(JSONArrayProtectorUtils.getJSONObject(adArray, i)));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ad.con5.adc10", "gadli", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("AdContextService", "parse ad config fail", e);
            }
            this.b = arrayList;
            this.a = adArray;
        }
        return this.b;
    }

    public void increaseVideoAdPlayFinishCount(int i) {
        this.e.addAndGet(i);
    }

    public AdContextService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.b = new ArrayList();
        this.c = 0L;
        this.d = new AtomicInteger(0);
        this.e = new AtomicInteger(0);
        this.f = new AtomicInteger(0);
        this.g = new AtomicInteger(0);
        this.h = new ConcurrentLinkedQueue<>();
        this.i = new ConcurrentLinkedQueue<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.Object> getMpParamsDataMap(java.lang.String r7) {
        /*
            r6 = this;
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r6.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r3 = r0.getAppInfo()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r2 = 0
            if (r7 != 0) goto L11
            r7 = r2
        L11:
            java.lang.String r0 = "ad_unit_id"
            r4.put(r0, r7)
            java.lang.String r1 = r6.getAid()
            if (r1 != 0) goto L1d
            r1 = r2
        L1d:
            java.lang.String r0 = "aid"
            r4.put(r0, r1)
            java.lang.String r1 = r3.getLaunchFrom()
            if (r1 != 0) goto L29
            r1 = r2
        L29:
            java.lang.String r0 = "launch_from"
            r4.put(r0, r1)
            java.lang.String r1 = r3.getScene()
            if (r1 != 0) goto L35
            r1 = r2
        L35:
            java.lang.String r0 = "micro_scene"
            r4.put(r0, r1)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.getAppContext()
            java.lang.Class<com.bytedance.minigame.merge.appbase.service.protocol.game.AbsMinigameContextService> r0 = com.bytedance.minigame.merge.appbase.service.protocol.game.AbsMinigameContextService.class
            com.bytedance.bdp.appbase.context.service.ContextService r1 = r1.getService(r0)
            com.bytedance.minigame.merge.appbase.service.protocol.game.AbsMinigameContextService r1 = (com.bytedance.minigame.merge.appbase.service.protocol.game.AbsMinigameContextService) r1
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r3.getSchemeInfo()
            java.lang.String r1 = r1.getLocationFromSchema(r0)
            if (r1 != 0) goto L51
            r1 = r2
        L51:
            java.lang.String r0 = "micro_location"
            r4.put(r0, r1)
            boolean r0 = r3.isLocalTest()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "applet_is_preview"
            r4.put(r0, r1)
            java.lang.String r1 = r3.getAppId()
            if (r1 != 0) goto L6a
            r1 = r2
        L6a:
            java.lang.String r0 = "mp_id"
            r4.put(r0, r1)
            java.lang.String r1 = "mp_type"
            java.lang.String r0 = "2"
            r4.put(r1, r0)
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r3.getSchemeInfo()
            if (r0 == 0) goto Ld3
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r5 = r3.getSchemeInfo()
            java.lang.String r1 = r5.toSchema()
            java.lang.String r0 = "schema"
            r4.put(r0, r1)
            boolean r0 = r5.isGame()
            if (r0 == 0) goto Ld3
            java.lang.String r1 = "room_id"
            java.lang.String r3 = r5.getCustomField(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto La9
            org.json.JSONObject r0 = r5.getBdpLog()
            if (r0 == 0) goto La9
            org.json.JSONObject r0 = r5.getBdpLog()
            java.lang.String r3 = r0.optString(r1)
        La9:
            java.lang.String r2 = r5.getAuthorId()
            java.lang.String r1 = r5.getAnchorId()
        Lb1:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto Lbc
            java.lang.String r0 = "game_room_id"
            r4.put(r0, r3)
        Lbc:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto Lc7
            java.lang.String r0 = "author_id"
            r4.put(r0, r2)
        Lc7:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Ld2
            java.lang.String r0 = "anchor_id"
            r4.put(r0, r1)
        Ld2:
            return r4
        Ld3:
            java.lang.String r3 = ""
            r2 = r3
            r1 = r3
            goto Lb1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.ad.context.AdContextService.getMpParamsDataMap(java.lang.String):java.util.Map");
    }

    public void sendEvent(String str, JSONObject jSONObject) {
        ((AbsMinigameContextService) getAppContext().getService(AbsMinigameContextService.class)).sendEvent(str, jSONObject);
    }

    public C1CDW checkAdUnitId(String str, AdType adType) {
        if (!((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).isSupportAd(getAppContext(), adType)) {
            return new C1CDW(1006, 87, "D", "The scene does not support advertising");
        }
        String strType = adType.getStrType();
        if (TextUtils.isEmpty(str)) {
            return new C1CDW(1001, 99, "D", "The adUnitId is empty");
        }
        List<AdModel> adList = getAdList();
        if (adList != null && !adList.isEmpty()) {
            int size = adList.size();
            for (int i = 0; i < size; i++) {
                AdModel adModel = adList.get(i);
                if (adModel != null && TextUtils.equals(str, adModel.a) && TextUtils.equals(strType, adModel.b)) {
                    int i2 = adModel.c;
                    if (i2 == 0) {
                        return new C1CDW(1008, 4, "D", "The adUnitId is closed");
                    }
                    if (i2 == 1) {
                        return new C1CDW(true, 0, 0, "", "", adModel);
                    }
                    if (i2 == -1) {
                        return new C1CDW(1007, 5, "D", "The adUnitId is prohibit");
                    }
                }
            }
            return new C1CDW(1002, 6, "D", "The adUnitId is invalid");
        }
        return new C1CDW(1003, 3, "D", "Please apply for an adUnitId");
    }
}
