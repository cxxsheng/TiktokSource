package com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice;

import X.C0JDC;
import X.C472780IZd;
import X.C482310Ip0;
import X.InterfaceC473960IbX;
import Y.ARunnableS36S0101000_11;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.exit.AppBrandExitManager;
import com.minigame.merge.miniapp.exit.popup.ExitPopupCtxService;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ApiPermissionManager extends ContextService<BdpAppContext> {
    public String mBlackCode;
    public JSONArray mBlackListJsonArray;
    public JSONArray mHostMethodWhiteArray;
    public JSONObject mJoEncryptExtra;
    public String mSafeCode;
    public List<String> mWhiteApiList;
    public JSONArray mWhiteListJsonArray;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public JSONArray getBlackListJsonArray() {
        updateApiBlackList();
        return this.mBlackListJsonArray;
    }

    public JSONArray getHostMethodWhiteList() {
        updateHostMethodWhiteList();
        return this.mHostMethodWhiteArray;
    }

    public JSONArray getWhiteListJsonArray() {
        updateApiWhiteList();
        return this.mWhiteListJsonArray;
    }

    public List<String> getApiWhiteList() {
        updateApiWhiteList();
        if (this.mWhiteApiList == null) {
            this.mWhiteApiList = new ArrayList();
        }
        return this.mWhiteApiList;
    }

    private void updateHostMethodWhiteList() {
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null && this.mJoEncryptExtra != metaInfo.joEncryptExtra()) {
            try {
                JSONObject jSONObjectJoEncryptExtra = metaInfo.joEncryptExtra();
                this.mJoEncryptExtra = jSONObjectJoEncryptExtra;
                this.mHostMethodWhiteArray = jSONObjectJoEncryptExtra.optJSONArray("host_method_whitelist");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.bu.api10.con8.api11", "uhosmetwhili", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (this.mHostMethodWhiteArray == null) {
            this.mHostMethodWhiteArray = new JSONArray();
        }
    }

    private void updateApiBlackList() {
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null && !TextUtils.equals(this.mBlackCode, metaInfo.ttBlackCode())) {
            try {
                String strTtBlackCode = metaInfo.ttBlackCode();
                this.mBlackCode = strTtBlackCode;
                if (strTtBlackCode != null) {
                    this.mBlackListJsonArray = new JSONArray(metaInfo.ttBlackCode());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.bu.api10.con8.api11", "uapiblali", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (this.mBlackListJsonArray == null) {
            this.mBlackListJsonArray = new JSONArray();
        }
    }

    private void updateApiWhiteList() {
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null && !TextUtils.equals(this.mSafeCode, metaInfo.ttSafeCode())) {
            try {
                this.mWhiteListJsonArray = new JSONArray(metaInfo.ttSafeCode());
                this.mSafeCode = metaInfo.ttSafeCode();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.bu.api10.con8.api11", "uapiwhili", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (this.mWhiteListJsonArray == null) {
            this.mWhiteListJsonArray = new JSONArray();
        }
        try {
            this.mWhiteApiList = jsonArray2List(this.mWhiteListJsonArray);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mi.me.ap.m.bu.api10.con8.api11", "uapiwhili", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public ApiPermissionManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public boolean canUseHostMethod(String str) {
        return jsonArrayContains(getHostMethodWhiteList(), str);
    }

    private List<String> jsonArray2List(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
        }
        return arrayList;
    }

    private String mapToWhiteEvent(String str) {
        if (!TextUtils.isEmpty(str) && "createDxppTask".equals(str)) {
            return revertDxpp(str, true);
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBackPressed$0(int i) {
        if (((ExitPopupCtxService) getAppContext().getService(ExitPopupCtxService.class)).onBackPressed(i) || ((MoreGameManager) getAppContext().getService(MoreGameManager.class)).onBackPressed(i)) {
            return;
        }
        ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).tryFinishApp(i, ExitReason.BEFORE_EXIT, "");
    }

    public boolean hasWhiteListApiPermission(String str) {
        if (jsonArrayContains(getWhiteListJsonArray(), mapToWhiteEvent(str))) {
            return true;
        }
        BdpAppContext appContext = getAppContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("intercept event:");
        sb.append(str);
        C482310Ip0.LJJJJIZL(appContext, StringBuilderCache.release(sb));
        return false;
    }

    public boolean isApiInBlockList(String str) {
        if (jsonArrayContains(getBlackListJsonArray(), str)) {
            BdpAppContext appContext = getAppContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intercept event:");
            sb.append(str);
            C482310Ip0.LJJJJIZL(appContext, StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    private boolean processSubscribeFeedDialog(final int i) {
        if (!((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
            return false;
        }
        Boolean userSubscribeStatus = ((SubscribeFeedService) getAppContext().getService(SubscribeFeedService.class)).getUserSubscribeStatus();
        if (Boolean.FALSE.equals(userSubscribeStatus)) {
            ((SubscribeFeedService) getAppContext().getService(SubscribeFeedService.class)).showExitSubscribeDialog(new C0JDC() { // from class: com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager.1
                @Override // X.C0JDC
                public void onDialogShowResult(int i2, String str) {
                    ApiPermissionManager.this.exitAfterSnapshot(i, "SubscribeFeedDialog unsubscribe");
                }
            });
        } else if (Boolean.TRUE.equals(userSubscribeStatus)) {
            exitAfterSnapshot(i, "SubscribeFeedDialog hasSubscribed");
        }
        if (userSubscribeStatus == null) {
            return false;
        }
        return true;
    }

    public boolean onBackPressed(int i) {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL("mg_exit_popup");
        if ((jSONObjectLIZLLL == null || !jSONObjectLIZLLL.optBoolean("isExitPopupAndroidSupport", false)) && !((SwitchManager) getAppContext().getService(SwitchManager.class)).isInAutoRecordWhiteList() && !hasWhiteListApiPermission("onBeforeCloseReturnSync")) {
            return false;
        }
        if (processSubscribeFeedDialog(i)) {
            return true;
        }
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing() || currentActivity.isDestroyed()) {
            return false;
        }
        ((AppBrandExitManager) getAppContext().getService(AppBrandExitManager.class)).onBeforeExit(i, new ARunnableS36S0101000_11(this, i, 0));
        return true;
    }

    public void exitAfterSnapshot(final int i, final String str) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                MiniGameActivityProxyHelper miniGameActivityProxy = ((MiniGameViewService) ApiPermissionManager.this.getAppContext().getService(MiniGameViewService.class)).getMiniGameActivityProxy();
                if (miniGameActivityProxy instanceof InterfaceC473960IbX) {
                    ((FeedDirectPlayCardService) ApiPermissionManager.this.getAppContext().getService(FeedDirectPlayCardService.class)).recordExitReason(ExitReason.FEED_GAME);
                    ((FeedDirectPlayCardService) ApiPermissionManager.this.getAppContext().getService(FeedDirectPlayCardService.class)).notifyUpdateGradientColor(miniGameActivityProxy.getSnapshot(false));
                }
                ((LaunchScheduler) ApiPermissionManager.this.getAppContext().getService(LaunchScheduler.class)).tryFinishApp(i, ExitReason.FEED_GAME, str);
            }
        });
    }

    public static boolean jsonArrayContains(JSONArray jSONArray, String str) {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            if (TextUtils.equals(jSONArray.optString(i), str)) {
                return true;
            }
        }
        return false;
    }

    private String revertDxpp(String str, boolean z) {
        String str2;
        if (z) {
            str2 = "Dxpp";
        } else {
            str2 = "dxpp";
        }
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf < 0) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str.substring(0, iIndexOf + 1));
        sb.append("ownloadA");
        sb.append(str.substring(iIndexOf + 2));
        return StringBuilderCache.release(sb);
    }
}
