package com.tt.miniapphost.ad.video.handler;

import android.os.Bundle;
import android.text.format.DateUtils;
import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.database.ProcessSpData;
import com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitHelper;
import com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitService;
import com.tt.miniapp.manager.UserInfoManagerFlavor;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapphost.process.HostProcessBridge;
import com.tt.miniapphost.util.JsonBuilder;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SidebarRevisitAdHandler extends AbsAdHandler {
    public static int guideFrequency = 2;
    public int executionTimes;
    public String mCurrentUser;

    static {
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_AD_CONFIG_NEW});
        if (settings != null) {
            guideFrequency = settings.optInt("guide_frequency", 2);
        }
    }

    private String getSpLastShareTimeKeyName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sidebar_revisit_last_time__");
        sb.append(this.mCurrentUser);
        return StringBuilderCache.release(sb);
    }

    public String getSpExecutionTimesKeyName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sidebar_revisit_execution_times__");
        sb.append(this.mCurrentUser);
        return StringBuilderCache.release(sb);
    }

    public void saveExecutionTimes() {
        ProcessSpData.saveInt("MiniAppSpData", getSpExecutionTimesKeyName(), this.executionTimes + 1);
        ProcessSpData.saveLong("MiniAppSpData", getSpLastShareTimeKeyName(), System.currentTimeMillis());
    }

    private boolean timeLimitEnable() {
        try {
            Bundle cacheUserInfo = HostProcessBridge.getCacheUserInfo(getAppContext().getAppInfo().getAppId());
            UserInfoManagerFlavor.UserInfo userInfo = UserInfoManagerFlavor.UserInfo.EMPTY;
            if (cacheUserInfo != null) {
                userInfo = new UserInfoManagerFlavor.UserInfo(cacheUserInfo);
            }
            if (!userInfo.isLogin) {
                this.mCurrentUser = CharacterUtils.md5Hex("AnonymousUser");
            } else {
                this.mCurrentUser = CharacterUtils.md5Hex(userInfo.userId);
            }
            this.executionTimes = ProcessSpData.getInt("MiniAppSpData", getSpExecutionTimesKeyName(), 0);
            boolean zIsToday = DateUtils.isToday(ProcessSpData.getLong("MiniAppSpData", getSpLastShareTimeKeyName(), 0L));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("timeLimitEnable, executionTimes:");
            sb.append(this.executionTimes);
            sb.append("isToday: ");
            sb.append(zIsToday);
            BdpLogger.i("SidebarRevisitAdHandler", StringBuilderCache.release(sb));
            if (!zIsToday) {
                this.executionTimes = 0;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.min1.ad.vi.ha.sid7", "tilimena", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("timeLimitEnable, error:");
            sb2.append(Log.getStackTraceString(th));
            BdpLogger.e("SidebarRevisitAdHandler", StringBuilderCache.release(sb2));
        }
        if (this.executionTimes < guideFrequency) {
            return true;
        }
        return false;
    }

    private void dispatchErrorToSidebarRevisit(final AdResultModel adResultModel) {
        ((RewardVideoAdSidebarRevisitService) getAppContext().getService(RewardVideoAdSidebarRevisitService.class)).showRewardedVideoAdSidebarRevisitView(getAppContext(), new RewardVideoAdSidebarRevisitService.CallBack() { // from class: com.tt.miniapphost.ad.video.handler.SidebarRevisitAdHandler.1
            @Override // com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitService.CallBack
            public void error() throws JSONException {
                BdpLogger.i("SidebarRevisitAdHandler", "showSidebarRevisitView: error");
                MiniAppAdModel showModel = SidebarRevisitAdHandler.this.getShowModel();
                AdResultModel adResultModel2 = adResultModel;
                showModel.onAdError(adResultModel2.code, adResultModel2.message, adResultModel2.errorCode, adResultModel2.errType);
            }

            @Override // com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitService.CallBack
            public void failed() {
                BdpLogger.i("SidebarRevisitAdHandler", "showSidebarRevisitView: failed");
                MiniAppAdModel showModel = SidebarRevisitAdHandler.this.getShowModel();
                JsonBuilder jsonBuilder = new JsonBuilder();
                jsonBuilder.put("count", 0);
                jsonBuilder.put("mode", "ad");
                showModel.onAdStateChanged("close", jsonBuilder.build());
                if (AbsAdHandler.Companion.getBdpAdShareConfigIsOpen()) {
                    SidebarRevisitAdHandler.this.saveExecutionTimes();
                }
            }

            @Override // com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitService.CallBack
            public void success() {
                BdpLogger.i("SidebarRevisitAdHandler", "showSidebarRevisitView: success");
                MiniAppAdModel showModel = SidebarRevisitAdHandler.this.getShowModel();
                JsonBuilder jsonBuilder = new JsonBuilder();
                jsonBuilder.put("count", 1);
                jsonBuilder.put("mode", "ad");
                showModel.onAdStateChanged("close", jsonBuilder.build());
                if (AbsAdHandler.Companion.getBdpAdShareConfigIsOpen()) {
                    SidebarRevisitAdHandler.this.saveExecutionTimes();
                }
            }
        });
        BdpLogger.i("SidebarRevisitAdHandler", "onVideoAdStateChange: error, show sidebar revisit view");
    }

    @Override // com.tt.miniapphost.ad.video.handler.AbsAdHandler
    public boolean canDeal(final AdResultModel adResultModel) {
        if (super.canDeal(adResultModel) && RewardVideoAdSidebarRevisitHelper.INSTANCE.configIsEnabled()) {
            boolean zTimeLimitEnable = true;
            if (!AbsAdHandler.Companion.getBdpAdShareConfigIsOpen() || (zTimeLimitEnable = timeLimitEnable())) {
                setAction(new Function2() { // from class: X.0JGo
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return this.a.lambda$canDeal$0(adResultModel, (MiniAppAdModel) obj, (AdCallback) obj2);
                    }
                });
            }
            return zTimeLimitEnable;
        }
        return false;
    }

    public SidebarRevisitAdHandler(BdpAppContext bdpAppContext, MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        super(bdpAppContext, miniAppAdModel, adCallback);
        this.mCurrentUser = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$canDeal$0(AdResultModel adResultModel, MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        dispatchErrorToSidebarRevisit(adResultModel);
        return Boolean.TRUE;
    }
}
