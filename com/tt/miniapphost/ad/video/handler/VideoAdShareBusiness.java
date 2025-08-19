package com.tt.miniapphost.ad.video.handler;

import X.AbstractC493420JGn;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.Log;
import com.bytedance.bdp.app.miniapp.business.appstatus.PageCustomModel;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.apt.api.miniappBasic.builder.OnShareAppMessageApiInvokeParamBuilder;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.database.ProcessSpData;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.share.MiniAppShareContextService;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class VideoAdShareBusiness extends AbsAdHandler {
    public static final Companion Companion = new Companion();
    public int executionTimes;
    public final Lazy innerExtra$delegate;

    public static final class Companion {
    }

    public interface ShareCallback {
        void onCancel();

        void onError(int i, String str, int i2, String str2);

        void onSuccess();
    }

    private final String getInnerExtra() {
        return (String) this.innerExtra$delegate.getValue();
    }

    private final boolean abtestEnable() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_ad_share_ab_config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("abtestEnable, json: ");
        sb.append(settingJson);
        BdpLogger.i("VideoAdShareBusiness", StringBuilderCache.release(sb));
        if (settingJson != null && settingJson.optInt("enable") == 1) {
            return true;
        }
        return false;
    }

    private final String getSpExecutionTimesKeyName(BdpAppContext bdpAppContext) {
        String appId = bdpAppContext.getAppInfo().getAppId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reward_ad_share_execution_times_");
        sb.append(appId);
        return StringBuilderCache.release(sb);
    }

    private final String getSpLastShareTimeKeyName(BdpAppContext bdpAppContext) {
        String appId = bdpAppContext.getAppInfo().getAppId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reward_ad_share_last_share_time_");
        sb.append(appId);
        return StringBuilderCache.release(sb);
    }

    private final void saveExecutionTimes(BdpAppContext bdpAppContext) {
        ProcessSpData.saveInt("MiniAppSpData", getSpExecutionTimesKeyName(bdpAppContext), this.executionTimes + 1);
        ProcessSpData.saveLong("MiniAppSpData", getSpLastShareTimeKeyName(bdpAppContext), System.currentTimeMillis());
    }

    private final void showHintToast(BdpAppContext bdpAppContext) {
        BdpPool.postMain(new ALambdaS841S0100000_10(bdpAppContext, 139));
        Event.builder("mp_no_ad_share_toast_show", bdpAppContext, null, null).flush();
    }

    @Override // com.tt.miniapphost.ad.video.handler.AbsAdHandler
    public boolean canDeal(AdResultModel adResultModel) {
        if (AbsAdHandler.Companion.getBdpAdShareConfigIsOpen()) {
            return super.canDeal(adResultModel);
        }
        if (super.canDeal(adResultModel) && settingsEnable(getAppContext()) && abtestEnable()) {
            return true;
        }
        return false;
    }

    public final boolean share(ShareCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        showHintToast(getAppContext());
        addShareObserver(getAppContext(), callback);
        performShare(getAppContext());
        saveExecutionTimes(getAppContext());
        return true;
    }

    private final void performShare(BdpAppContext bdpAppContext) {
        boolean z;
        ((CpApiService) bdpAppContext.getService(CpApiService.class)).getApiRuntime();
        MiniAppStatusService miniAppStatusService = (MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class);
        String currentWebViewUrl = miniAppStatusService.getCurrentWebViewUrl();
        if (TextUtils.isEmpty(currentWebViewUrl)) {
            currentWebViewUrl = "";
        }
        PageCustomModel pageModal = miniAppStatusService.getPageModal(miniAppStatusService.getCurPage());
        if (pageModal != null) {
            z = pageModal.LIZIZ;
        } else {
            z = true;
        }
        MiniAppShareContextService miniAppShareContextService = (MiniAppShareContextService) bdpAppContext.getService(MiniAppShareContextService.class);
        OnShareAppMessageApiInvokeParamBuilder onShareAppMessageApiInvokeParamBuilderCreate = OnShareAppMessageApiInvokeParamBuilder.create();
        onShareAppMessageApiInvokeParamBuilderCreate.channel("");
        onShareAppMessageApiInvokeParamBuilderCreate.from("rewardVideo");
        onShareAppMessageApiInvokeParamBuilderCreate.webViewUrl(currentWebViewUrl);
        onShareAppMessageApiInvokeParamBuilderCreate.LIZ.put("isDefaultShare", Boolean.valueOf(z));
        onShareAppMessageApiInvokeParamBuilderCreate.LIZ.put("innerExtra", getInnerExtra());
        miniAppShareContextService.sendOnAppShareMessageEvent(onShareAppMessageApiInvokeParamBuilderCreate);
    }

    private final synchronized boolean settingsEnable(BdpAppContext bdpAppContext) {
        String appId;
        try {
            appId = bdpAppContext.getAppInfo().getAppId();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.min1.ad.vi.ha.vid221", "set1ena", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableShare, error: ");
            sb.append(Log.getStackTraceString(th));
            BdpLogger.e("VideoAdShareBusiness", StringBuilderCache.release(sb));
        }
        if (appId == null) {
            return false;
        }
        JSONObject jSONObject = SettingsDAO.getJSONObject(bdpAppContext.getApplicationContext(), Settings.BDP_REWARD_VIDEO_SHARE_CONFIG);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enableShare, json: ");
        sb2.append(jSONObject);
        sb2.append(", current appId: ");
        sb2.append(appId);
        BdpLogger.i("VideoAdShareBusiness", StringBuilderCache.release(sb2));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("allowList");
        if (jSONArrayOptJSONArray == null) {
            return false;
        }
        int iOptInt = jSONObject.optInt("shareCount");
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i), appId)) {
                this.executionTimes = ProcessSpData.getInt("MiniAppSpData", getSpExecutionTimesKeyName(bdpAppContext), 0);
                boolean zIsToday = DateUtils.isToday(ProcessSpData.getLong("MiniAppSpData", getSpLastShareTimeKeyName(bdpAppContext), 0L));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("enableShare, executionTimes: ");
                sb3.append(this.executionTimes);
                sb3.append(", isToday: ");
                sb3.append(zIsToday);
                BdpLogger.i("VideoAdShareBusiness", StringBuilderCache.release(sb3));
                if (!zIsToday) {
                    this.executionTimes = 0;
                }
                if (this.executionTimes < iOptInt) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    private final void addShareObserver(final BdpAppContext bdpAppContext, final ShareCallback shareCallback) {
        ((ShareService) bdpAppContext.getService(ShareService.class)).addGlobalShareListener(new AbstractC493420JGn() { // from class: com.tt.miniapphost.ad.video.handler.VideoAdShareBusiness.addShareObserver.1
            @Override // X.AbstractC493420JGn
            public void onSuccess(String innerExtra, SandboxJsonObject data) {
                Intrinsics.checkNotNullParameter(innerExtra, "innerExtra");
                Intrinsics.checkNotNullParameter(data, "data");
                BdpLogger.i("VideoAdShareBusiness", "addShareObserver onSuccess", innerExtra, data, Log.getStackTraceString(new Throwable()));
                shareCallback.onSuccess();
                ((ShareService) bdpAppContext.getService(ShareService.class)).removeGlobalShareListener(this);
            }

            @Override // X.AbstractC493420JGn
            public void onCommonError(String innerExtra, ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError> operateResult) {
                Intrinsics.checkNotNullParameter(innerExtra, "innerExtra");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                BdpLogger.i("VideoAdShareBusiness", "addShareObserver onCommonError", innerExtra, operateResult, Log.getStackTraceString(new Throwable()));
                if (!operateResult.isUserCancelError() && operateResult.getResultType() != ResultType.ERROR_USER_CANCEL) {
                    ShareCallback shareCallback2 = shareCallback;
                    String str = String.format("share error (share errorMsg=%s)", Arrays.copyOf(new Object[]{operateResult.getErrMsg()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    shareCallback2.onError(1010, str, 6, "F");
                } else {
                    shareCallback.onCancel();
                }
                ((ShareService) bdpAppContext.getService(ShareService.class)).removeGlobalShareListener(this);
            }

            @Override // X.AbstractC493420JGn
            public void onBusinessError(String innerExtra, ShareAppMsgError failType, ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError> operateResult) {
                Intrinsics.checkNotNullParameter(innerExtra, "innerExtra");
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                BdpLogger.i("VideoAdShareBusiness", "addShareObserver onBusinessError", innerExtra, failType, operateResult, Log.getStackTraceString(new Throwable()));
                if (!operateResult.isUserCancelError() && operateResult.getResultType() != ResultType.ERROR_USER_CANCEL) {
                    ShareCallback shareCallback2 = shareCallback;
                    String str = String.format("share error (share errorMsg=%s)", Arrays.copyOf(new Object[]{operateResult.getErrMsg()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    shareCallback2.onError(1010, str, 6, "F");
                } else {
                    shareCallback.onCancel();
                }
                ((ShareService) bdpAppContext.getService(ShareService.class)).removeGlobalShareListener(this);
            }
        });
    }

    public final void reportMpNoAdShareResult(String str, String str2) {
        Event.Builder builder = Event.builder("mp_no_ad_share_result", getAppContext(), null, null);
        builder.kv("result_type", str);
        builder.kv("error_msg", str2);
        builder.flush();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoAdShareBusiness(BdpAppContext appContext, MiniAppAdModel showModel, AdCallback showCallback) {
        super(appContext, showModel, showCallback);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(showModel, "showModel");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        setAction(new ALambdaS587S0200000_11(this, showModel, 272));
        this.innerExtra$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(960));
    }
}
