package com.tt.miniapp.ad.context;

import X.C0JAG;
import X.C0JAJ;
import X.C0JAK;
import X.C477000IgR;
import X.C477010IgS;
import X.C477030IgU;
import X.C477040IgV;
import X.C477060IgX;
import X.C477080IgZ;
import X.C477090Iga;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsCanJumpAd;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsCanJumpAdV2;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsJumpAd;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsJumpAdV2;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.paas.BdpPaasService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.ad.callback.JumpAdCallback;
import com.tt.miniapp.ad.model.AdModel;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADSkipAd;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AdContextService extends ContextService<BdpAppContext> {
    public static boolean enableHost = false;
    public static long requestTimeout = 1000;
    public Set<AdType> disableAdType;
    public volatile int isPreload;
    public int responseCode;
    public String responseMessage;

    public List<AdModel> getAdList() {
        return null;
    }

    public int getAdTag() {
        return 0;
    }

    public abstract int getAndResetIsPreload();

    public String getFirstValidAdUnitId(AdType adType) {
        return null;
    }

    public String getGroupId() {
        return null;
    }

    public Map<String, Object> getMpParamsDataMap(String str) {
        return null;
    }

    public abstract Object getPreloadDrawAdInfo(boolean z);

    public int getVideoAdPlayCount() {
        return 0;
    }

    public int getVideoAdPlayFinishCount() {
        return 0;
    }

    public void increaseVideoAdPlayCount() {
    }

    public void increaseVideoAdPlayFinishCount(int i) {
    }

    public void initAdCount() {
    }

    public abstract void preloadDrawAd(BdpAppContext bdpAppContext, AdCallback adCallback);

    public void recordAdShowForRevisitGuide() {
    }

    public JSONObject getRitRelationMap() {
        return new JSONObject();
    }

    static {
        boolean z = true;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_NO_AD_CONFIG});
        if (settings != null) {
            int iOptInt = settings.optInt("enable_host", -1);
            if (iOptInt == -1) {
                if (HostAppInfoUtil.getInstance().isDyBasedApp()) {
                    enableHost = ((BdpPaasService) BdpManager.getInst().getService(BdpPaasService.class)).adEnableHost();
                } else {
                    enableHost = false;
                }
            } else {
                if (iOptInt != 1) {
                    z = false;
                }
                enableHost = z;
            }
            requestTimeout = settings.optInt("request_timeout", 1000);
            return;
        }
        if (HostAppInfoUtil.getInstance().isDyBasedApp()) {
            enableHost = ((BdpPaasService) BdpManager.getInst().getService(BdpPaasService.class)).adEnableHost();
        } else {
            enableHost = false;
        }
        requestTimeout = 1000L;
    }

    public boolean jumpAd() {
        final boolean[] zArr = {false};
        String appId = getAppContext().getAppInfo().getAppId();
        String str = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(appId).userId;
        if (TextUtils.isEmpty(str)) {
            return zArr[0];
        }
        C477040IgV c477040IgV = new C477040IgV(str);
        c477040IgV.LIZIZ = appId;
        c477040IgV.LIZJ = ProfileManager.VERSION;
        Chain<NetResult<C477030IgU>> chainLIZ = new AbsJumpAd().LIZ(c477040IgV);
        chainLIZ.runOnIO();
        chainLIZ.map((ICnCall<NetResult<C477030IgU>, N>) new ICnCall<NetResult<C477030IgU>, Object>() { // from class: com.tt.miniapp.ad.context.AdContextService.2
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(NetResult<C477030IgU> netResult, Flow flow) {
                zArr[0] = true;
                return null;
            }
        }).start();
        return zArr[0];
    }

    public boolean canJumpAd() throws InterruptedException {
        final boolean[] zArr = {false};
        if (!enableHost) {
            return false;
        }
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            JSONObject bdpLog = schemeInfo.getBdpLog();
            if (bdpLog != null) {
                if (bdpLog.optString("entrance_form", "").equals("solid_entrance") && bdpLog.optString("enter_from_merge", "").equals("homepage")) {
                    String appId = getAppContext().getAppInfo().getAppId();
                    String str = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(appId).userId;
                    if (TextUtils.isEmpty(str)) {
                        return zArr[0];
                    }
                    C477060IgX c477060IgX = new C477060IgX(str);
                    c477060IgX.LIZIZ = appId;
                    c477060IgX.LIZJ = ProfileManager.VERSION;
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    Chain<NetResult<C477080IgZ>> chainLIZ = new AbsCanJumpAd().LIZ(c477060IgX);
                    chainLIZ.runOnIO();
                    chainLIZ.map((ICnCall<NetResult<C477080IgZ>, N>) new ICnCall<NetResult<C477080IgZ>, Object>() { // from class: com.tt.miniapp.ad.context.AdContextService.1
                        @Override // com.bytedance.bdp.appbase.chain.ICnCall
                        public Object call(NetResult<C477080IgZ> netResult, Flow flow) {
                            C477080IgZ c477080IgZ;
                            List<C477090Iga> list;
                            boolean z;
                            if (netResult != null && (c477080IgZ = netResult.data) != null && (list = c477080IgZ.LIZ) != null) {
                                ArrayList arrayList = (ArrayList) list;
                                if (arrayList.size() > 0) {
                                    Long lValueOf = Long.valueOf(((C477090Iga) arrayList.get(0)).LIZ);
                                    boolean[] zArr2 = zArr;
                                    if (lValueOf != null && lValueOf.longValue() == 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    zArr2[0] = z;
                                }
                            }
                            countDownLatch.countDown();
                            return null;
                        }
                    }).start();
                    try {
                        countDownLatch.await(requestTimeout, TimeUnit.MILLISECONDS);
                        return zArr[0];
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.ad.con5.adc10", "canjuad", "java/lang/InterruptedException", ProfileManager.VERSION);
                        return zArr[0];
                    }
                }
                return zArr[0];
            }
            return zArr[0];
        }
        return zArr[0];
    }

    public AdContextService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.responseMessage = "";
    }

    public boolean inDisableAdType(AdType adType) {
        Set<AdType> set;
        if (adType != null && (set = this.disableAdType) != null) {
            return set.contains(adType);
        }
        return false;
    }

    public boolean jumpAdV2(String str) {
        String pageUrl;
        String strOptString;
        String strOptString2;
        JSONObject bdpLog;
        final boolean[] zArr = {false};
        String appId = getAppContext().getAppInfo().getAppId();
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        String str2 = null;
        if (topNormalViewWindow != null && topNormalViewWindow.getCurrentPage() != null) {
            pageUrl = topNormalViewWindow.getCurrentPage().getPageUrl();
        } else {
            pageUrl = null;
        }
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (bdpLog = schemeInfo.getBdpLog()) != null) {
            String strOptString3 = bdpLog.optString("entrance_form", null);
            strOptString2 = bdpLog.optString("enter_from_merge", null);
            strOptString = bdpLog.optString("promotion_params", null);
            str2 = strOptString3;
        } else {
            strOptString = null;
            strOptString2 = null;
        }
        C0JAG c0jag = new C0JAG();
        c0jag.LIZ = appId;
        c0jag.LIZIZ = 5L;
        c0jag.LIZJ = pageUrl;
        c0jag.LIZLLL = str2;
        c0jag.LJ = strOptString2;
        c0jag.LJFF = strOptString;
        c0jag.LJI = str;
        Chain<NetResult<C477000IgR>> chainLIZ = new AbsJumpAdV2().LIZ(new C477010IgS(c0jag));
        chainLIZ.runOnIO();
        chainLIZ.map((ICnCall<NetResult<C477000IgR>, N>) new ICnCall<NetResult<C477000IgR>, Object>() { // from class: com.tt.miniapp.ad.context.AdContextService.4
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(NetResult<C477000IgR> netResult, Flow flow) {
                zArr[0] = true;
                return null;
            }
        }).start();
        return zArr[0];
    }

    public AdResultModel checkAdUnitId(String str, AdType adType) {
        return new AdResultModel(1002, "The adUnitId is invalid", 2, "D");
    }

    public final void setAdTypeAvailable(AdType adType, boolean z) {
        if (this.disableAdType == null) {
            this.disableAdType = new HashSet();
        }
        if (adType == null) {
            if (z) {
                this.disableAdType.clear();
                return;
            } else {
                Collections.addAll(this.disableAdType, AdType.values());
                return;
            }
        }
        if (z) {
            this.disableAdType.remove(adType);
        } else {
            this.disableAdType.add(adType);
        }
    }

    private void reportJumpAdDuration(String str, long j) {
        if (j > 0) {
            Event.Builder builder = Event.builder("mp_skip_ad_request", getAppContext(), null, null);
            builder.kv("duration", Long.valueOf(SystemClock.elapsedRealtime() - j));
            builder.flush();
        }
        ((PageTimeline) getAppContext().getService(PageTimeline.class)).collectCompInfo(new TERewardVideoADSkipAd(((PageTimeline) getAppContext().getService(PageTimeline.class)).getCurRouteId(), str), false);
    }

    public void canJumpAdV2(String str, JumpAdCallback jumpAdCallback) throws InterruptedException {
        String pageUrl;
        String strOptString;
        String strOptString2;
        JSONObject bdpLog;
        final boolean[] zArr = {false};
        if (!enableHost) {
            jumpAdCallback.canJump(false);
            return;
        }
        String appId = getAppContext().getAppInfo().getAppId();
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        String str2 = null;
        if (topNormalViewWindow != null && topNormalViewWindow.getCurrentPage() != null) {
            pageUrl = topNormalViewWindow.getCurrentPage().getPageUrl();
        } else {
            pageUrl = null;
        }
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (bdpLog = schemeInfo.getBdpLog()) != null) {
            String strOptString3 = bdpLog.optString("entrance_form", null);
            strOptString2 = bdpLog.optString("enter_from_merge", null);
            strOptString = bdpLog.optString("promotion_params", null);
            str2 = strOptString3;
        } else {
            strOptString = null;
            strOptString2 = null;
        }
        C0JAK c0jak = new C0JAK();
        c0jak.LIZ = appId;
        c0jak.LIZIZ = "5";
        c0jak.LIZJ = pageUrl;
        c0jak.LIZLLL = str2;
        c0jak.LJ = strOptString2;
        c0jak.LJFF = strOptString;
        c0jak.LJI = str;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Chain<NetResult<C0JAJ>> chainLIZ = new AbsCanJumpAdV2().LIZ(c0jak);
        chainLIZ.runOnIO();
        chainLIZ.map((ICnCall<NetResult<C0JAJ>, N>) new ICnCall<NetResult<C0JAJ>, Object>() { // from class: com.tt.miniapp.ad.context.AdContextService.3
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(NetResult<C0JAJ> netResult, Flow flow) {
                C0JAJ c0jaj;
                boolean z;
                if (netResult != null && (c0jaj = netResult.data) != null) {
                    boolean[] zArr2 = zArr;
                    if (c0jaj.LIZ.LIZ != null && c0jaj.LIZ.LIZ.longValue() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zArr2[0] = z;
                }
                countDownLatch.countDown();
                return null;
            }
        }).start();
        try {
            countDownLatch.await(requestTimeout, TimeUnit.MILLISECONDS);
            reportJumpAdDuration(str, jElapsedRealtime);
            jumpAdCallback.canJump(zArr[0]);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ad.con5.adc10", "canjuadv2", "java/lang/InterruptedException", ProfileManager.VERSION);
            reportJumpAdDuration(str, jElapsedRealtime);
            jumpAdCallback.canJump(zArr[0]);
        }
    }
}
