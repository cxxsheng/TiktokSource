package com.ss.android.ecom.pigeon.conv;

import X.C1100710edm;
import X.C1100830edy;
import X.InterfaceC1100100ecn;
import X.InterfaceC1100410edI;
import X.InterfaceC1100930ee8;
import X.InterfaceC376380EiX;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.http.BizResponse;
import com.ss.android.ecom.pigeon.base.init.IMChannelModel;
import com.ss.android.ecom.pigeon.base.init.impl.AbsPigeonBridge;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import com.ss.android.ecom.pigeon.base.utils.GsonUtils;
import com.ss.android.ecom.pigeon.base.utils.TimeSyncHelper;
import com.ss.android.ecom.pigeon.conv.dto.CommentConversationReqParams;
import com.ss.android.ecom.pigeon.conv.dto.GetIconsRequest;
import com.ss.android.ecom.pigeon.conv.dto.GetIconsResponse;
import com.ss.android.ecom.pigeon.conv.dto.LinkInfo;
import com.ss.android.ecom.pigeon.conv.init.IMProxyBridgeImpl;
import com.ss.android.ecom.pigeon.conv.requestmodel.UserEnterChatRequest;
import com.ss.android.ecom.pigeon.depend.frontier.FrontierMessage;
import com.ss.android.ecom.pigeon.depend.frontier.IFrontierCallBack;
import com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend;
import com.ss.android.ecom.pigeon.depend.log.ILogDepend;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyInitV2SlowdownConfig;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMonitor;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptimizeConvListPullConfig;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyRecentLinkConfig;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyRequestTimeListener;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyRequestTimestampModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxySdkOptionsRetryConfig;
import com.ss.android.ecom.pigeon.user.dto.SelectUserEntryParams;
import com.ss.android.ecom.pigeon.user.repo.SwitchConversationToHumanReq;
import com.ss.android.ecom.pigeon.user.repo.UserEnterChatResp;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class ConvDomainService implements InterfaceC1100410edI, IFrontierCallBack, InterfaceC1100930ee8 {
    public final IMProxyClient LIZ;
    public final InterfaceC1100100ecn LIZIZ;
    public final PigeonOptions LIZJ;
    public final Function0<PigeonSessionInfo> LIZLLL;
    public final Function1<LinkInfo, Unit> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC1100410edI
    public final C1100710edm LIZIZ() {
        return LJ();
    }

    public final C1100710edm LJ() {
        return (C1100710edm) this.LJI.getValue();
    }

    public void clearUnreadCountInfoData(final IOperationCallback<? super Boolean> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.getConversationListModel().clearUnreadCountInfoData(new IMProxyCallback<Boolean>() { // from class: X.0ecR
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onSuccess(Boolean bool) {
                callback.onSuccess(Boolean.valueOf(bool.booleanValue()));
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onFailure(IMProxyError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(new PigeonError(701));
            }
        });
    }

    @Override // com.ss.android.ecom.pigeon.depend.frontier.IFrontierCallBack
    public final void onReceiveFrontierMessage(FrontierMessage frontierMessage) {
        if (frontierMessage != null && frontierMessage.getService() == this.LIZJ.LIZ) {
            this.LIZ.onGetWsMsg(frontierMessage.getPayloadEncoding(), frontierMessage.getPayload());
        }
    }

    public final void LJII(LinkInfo linkInfo) {
        if (!this.LIZIZ.isForCMode()) {
            this.LIZIZ.dZ0().onFrontierHeaderChanged(MapsKt__MapsKt.mapOf(TuplesKt.to("pigeon_sign", linkInfo.getPigeonSign()), TuplesKt.to("token", linkInfo.LIZ)));
        }
    }

    public final void LJI(PigeonSessionInfo pigeonSessionInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("for user ");
        sb.append(pigeonSessionInfo.getUserInfo().getPigeonId());
        sb.append(" with token ");
        sb.append(pigeonSessionInfo.getLinkInfo().LIZ);
        sb.append(", withParams: ");
        sb.append(pigeonSessionInfo);
        PigeonLogger.ii("ConvDomainService#loginFrontier", StringBuilderCache.release(sb));
        IPigeonFrontierDepend iPigeonFrontierDependDZ0 = this.LIZIZ.dZ0();
        iPigeonFrontierDependDZ0.registerListener(this);
        Context appContext = this.LIZIZ.getAppContext();
        PigeonOptions pigeonOptions = this.LIZJ;
        int i = pigeonOptions.LJIILL;
        String str = pigeonOptions.LJIIIIZZ;
        int i2 = pigeonOptions.LJIIJ;
        int i3 = pigeonOptions.LJIIJJI;
        String str2 = pigeonOptions.LJIIIZ;
        String str3 = pigeonOptions.LJIIL;
        String strValueOf = String.valueOf(pigeonOptions.LJIILJJIL);
        PigeonOptions pigeonOptions2 = this.LIZJ;
        int i4 = pigeonOptions2.LJIILIIL;
        String str4 = pigeonOptions2.LJIJ;
        boolean z = pigeonOptions2.LJIJI;
        String str5 = pigeonSessionInfo.getLinkInfo().LIZ;
        if (str5 == null) {
            str5 = "";
        }
        iPigeonFrontierDependDZ0.initFrontierConfig(new IPigeonFrontierDepend.FrontierConfig(appContext, i, str, i2, i3, str2, str3, strValueOf, i4, str4, z, str5, this.LIZJ.getCustomHeader()));
        iPigeonFrontierDependDZ0.tryConnect(this.LIZIZ.getAppContext());
    }

    public final void LJFF(AbsPigeonBridge pigeonBridge) {
        Intrinsics.checkNotNullParameter(pigeonBridge, "pigeonBridge");
        if (this.LIZ.isLogin()) {
            PigeonLogger.ee("ConvDomainService#init", "already login when init!");
            this.LIZ.logout();
        }
        Context context = this.LIZIZ.getAppContext();
        PigeonOptions options = this.LIZJ;
        InterfaceC376380EiX trimHandler = (InterfaceC376380EiX) this.LJII.getValue();
        IPigeonFrontierDepend frontierDepend = this.LIZIZ.dZ0();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(trimHandler, "trimHandler");
        Intrinsics.checkNotNullParameter(frontierDepend, "frontierDepend");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        C1100830edy.c = applicationContext;
        C1100830edy.d = trimHandler;
        C1100830edy.e = frontierDepend;
        C1100830edy.f = options;
        this.LIZ.setAbsBridge(new IMProxyBridgeImpl(this.LIZ, this.LIZIZ, this.LIZJ, pigeonBridge, this, new ALambdaS856S0100000_25(this, 103)));
        this.LIZ.setRequestTimestampListener(new IMProxyRequestTimeListener() { // from class: X.0eeB
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyRequestTimeListener
            public final void onUpdate(IMProxyRequestTimestampModel requestTimestampModel) {
                Intrinsics.checkNotNullParameter(requestTimestampModel, "requestTimestampModel");
                TimeSyncHelper.INSTANCE.fillData(requestTimestampModel.getClientStartTime(), requestTimestampModel.getServerArrivedTime(), requestTimestampModel.getServerExecutionEndTime(), requestTimestampModel.getClientEndTime());
            }
        });
        IMProxyClient iMProxyClient = this.LIZ;
        Context appContext = this.LIZIZ.getAppContext();
        IMProxyOptions iMProxyOptionsCreateDefaultOption = this.LIZ.createDefaultOption();
        iMProxyOptionsCreateDefaultOption.setHttpHost(this.LIZJ.LJFF);
        iMProxyOptionsCreateDefaultOption.setPassWord(this.LIZJ.LJ);
        iMProxyOptionsCreateDefaultOption.setLogMode(0);
        Set<IMChannelModel> set = this.LIZJ.LIZLLL;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((IMChannelModel) it.next()).getInboxType()));
        }
        iMProxyOptionsCreateDefaultOption.setSupportInboxType(CollectionsKt___CollectionsKt.toIntArray(arrayList));
        iMProxyOptionsCreateDefaultOption.setPullConversationMode(1);
        iMProxyOptionsCreateDefaultOption.setMsgOrderIndexMode(0);
        iMProxyOptionsCreateDefaultOption.setIsOpenReadInfoQuery(true);
        iMProxyOptionsCreateDefaultOption.setAutoReportUnreadCount(true, this.LIZJ.LJJIIJZLJL);
        iMProxyOptionsCreateDefaultOption.setNeedMsgCallbackWhenConvMiss(true);
        iMProxyOptionsCreateDefaultOption.setIsSwitchToForegroundPullMsg(true);
        iMProxyOptionsCreateDefaultOption.setIsNetChangePullMsg(true);
        iMProxyOptionsCreateDefaultOption.setNoWsPullMsg(true);
        iMProxyOptionsCreateDefaultOption.setLogOpen(this.LIZJ.LJIJJ);
        iMProxyOptionsCreateDefaultOption.setEnableDBFlowLog(this.LIZJ.LJIJJ);
        iMProxyOptionsCreateDefaultOption.setAuthType(2);
        IMProxyOptimizeConvListPullConfig iMProxyOptimizeConvListPullConfig = new IMProxyOptimizeConvListPullConfig();
        iMProxyOptimizeConvListPullConfig.setFullInfoOptimizeEnable(1);
        iMProxyOptimizeConvListPullConfig.setBatchQueryEnableAndQueryLimit(100);
        iMProxyOptionsCreateDefaultOption.setOptimizePullConfig(iMProxyOptimizeConvListPullConfig);
        iMProxyOptionsCreateDefaultOption.setSnapshotMode(false);
        iMProxyOptionsCreateDefaultOption.setVersionCode(this.LIZJ.LJIILIIL);
        iMProxyOptionsCreateDefaultOption.setReportUnreadCountByInbox(true);
        iMProxyOptionsCreateDefaultOption.setOpenMultiAppId(true);
        iMProxyOptionsCreateDefaultOption.setNotCallbackWhenSnapshotIsEmpty(true);
        iMProxyOptionsCreateDefaultOption.setLoadFullMemberInfoIntoConversation(true);
        iMProxyOptionsCreateDefaultOption.setEnableWal(true);
        iMProxyOptionsCreateDefaultOption.setReportTaskInfoConfig(1, 1);
        this.LIZJ.getClass();
        iMProxyOptionsCreateDefaultOption.setUseNewUnreadCount(this.LIZJ.LJJIIJZLJL);
        if (this.LIZJ.LJJIIJZLJL) {
            IMProxyRecentLinkConfig iMProxyRecentLinkConfig = new IMProxyRecentLinkConfig();
            iMProxyRecentLinkConfig.enable = IMProxyRecentLinkConfig.recent;
            this.LIZJ.getClass();
            iMProxyRecentLinkConfig.fallbackStrategy = 0;
            iMProxyRecentLinkConfig.migrateAtLeastOneInbox = true;
            iMProxyRecentLinkConfig.pullFromNetIfNoIndexV2 = true;
            this.LIZJ.getClass();
            iMProxyRecentLinkConfig.loadNewerOnFetchConversationInfo = false;
            PigeonOptions pigeonOptions = this.LIZJ;
            iMProxyRecentLinkConfig.pullMoreMsgWhenInit = pigeonOptions.LJJIJIL;
            iMProxyRecentLinkConfig.maxPullToOldWhenRepair = pigeonOptions.LJJIJL;
            iMProxyRecentLinkConfig.showOriginalMsgOnScreen = pigeonOptions.LJJIJIIJIL;
            iMProxyOptionsCreateDefaultOption.setRecentLinkConfig(iMProxyRecentLinkConfig);
        } else {
            IMProxyRecentLinkConfig iMProxyRecentLinkConfig2 = new IMProxyRecentLinkConfig();
            iMProxyRecentLinkConfig2.enable = 0;
            iMProxyOptionsCreateDefaultOption.setRecentLinkConfig(iMProxyRecentLinkConfig2);
        }
        iMProxyOptionsCreateDefaultOption.setMessageModelReadIndexQueryInterval(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        iMProxyOptionsCreateDefaultOption.setIgnoreLocalIndexReadStatus(true);
        iMProxyOptionsCreateDefaultOption.setDelConversationJudgeIndex(true);
        this.LIZJ.getClass();
        iMProxyOptionsCreateDefaultOption.setEnableTrimSubConversation(false);
        iMProxyOptionsCreateDefaultOption.setDisableAck(this.LIZJ.LJJIJ);
        iMProxyOptionsCreateDefaultOption.setDisableReportMetrics(this.LIZJ.LJJIJIIJI);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (IMChannelModel iMChannelModel : this.LIZJ.LIZLLL) {
            String[] strArr = iMChannelModel.LJ;
            if (strArr != null) {
                linkedHashMap.put(Integer.valueOf(iMChannelModel.getInboxType()), strArr);
            }
        }
        iMProxyOptionsCreateDefaultOption.setBizRoleWhenFetchConvReadInfo(linkedHashMap);
        iMProxyOptionsCreateDefaultOption.setGetConvFromDatabaseBeforeCreate(this.LIZJ.LJJIJLIJ);
        iMProxyOptionsCreateDefaultOption.setPaginationLoad(this.LIZJ.LJJIL);
        iMProxyOptionsCreateDefaultOption.setPreloadConversationLimit(this.LIZJ.LJJIZ);
        IMProxyInitV2SlowdownConfig iMProxyInitV2SlowdownConfig = new IMProxyInitV2SlowdownConfig();
        this.LIZJ.getClass();
        PigeonOptions pigeonOptions2 = this.LIZJ;
        iMProxyInitV2SlowdownConfig.LIZ = pigeonOptions2.LJJJ;
        iMProxyInitV2SlowdownConfig.LIZIZ = pigeonOptions2.LJJJI;
        iMProxyInitV2SlowdownConfig.LIZLLL = pigeonOptions2.LJJJIL;
        iMProxyInitV2SlowdownConfig.LIZJ = pigeonOptions2.LJJJJ;
        iMProxyOptionsCreateDefaultOption.setIMInitV2SlowdownConfig(iMProxyInitV2SlowdownConfig);
        IMProxySdkOptionsRetryConfig iMProxySdkOptionsRetryConfig = new IMProxySdkOptionsRetryConfig();
        this.LIZJ.getClass();
        PigeonOptions pigeonOptions3 = this.LIZJ;
        iMProxySdkOptionsRetryConfig.LIZ = pigeonOptions3.LJJJJI;
        iMProxySdkOptionsRetryConfig.LIZIZ = pigeonOptions3.LJJJJIZL;
        iMProxyOptionsCreateDefaultOption.setImSdkOptionsRetryConfig(iMProxySdkOptionsRetryConfig);
        iMProxyOptionsCreateDefaultOption.setUseThreadHandlerOpt(this.LIZJ.LIZ());
        iMProxyOptionsCreateDefaultOption.LIZJ(this.LIZJ.LJJJJL);
        iMProxyClient.init(appContext, iMProxyOptionsCreateDefaultOption, new IMProxyMonitor() { // from class: X.0ee3
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMonitor
            public final void monitorTeaEvent(String event, JSONObject data) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(data, "data");
                ILogDepend logDepend = this.LIZ.LIZIZ.getLogDepend();
                if (logDepend != null) {
                    logDepend.onMonitorTeaEvent(event, data);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMonitor
            public final void alogd(String tag, String msg, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (th != null) {
                    ILogDepend logDepend = this.LIZ.LIZIZ.getLogDepend();
                    if (logDepend != null) {
                        logDepend.e(tag, "alogd", th);
                        return;
                    }
                    return;
                }
                ILogDepend logDepend2 = this.LIZ.LIZIZ.getLogDepend();
                if (logDepend2 == null) {
                    return;
                }
                logDepend2.d(tag, "alogd", msg);
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMonitor
            public final void alogi(String tag, String msg, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (th != null) {
                    ILogDepend logDepend = this.LIZ.LIZIZ.getLogDepend();
                    if (logDepend != null) {
                        logDepend.e(tag, "alogd", th);
                        return;
                    }
                    return;
                }
                ILogDepend logDepend2 = this.LIZ.LIZIZ.getLogDepend();
                if (logDepend2 == null) {
                    return;
                }
                logDepend2.i(tag, "alogd", msg);
            }
        });
    }

    public void deleteDB(String aid, String uid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ.deleteDB(aid, uid);
    }

    @Override // com.ss.android.ecom.pigeon.depend.frontier.IFrontierCallBack
    public void onFrontierEvent(int i, JSONObject jSONObject) {
        if (i == 16) {
            this.LIZ.onWsConnSucc();
        } else {
            if (i == 2) {
                return;
            }
            this.LIZ.onWsConnFailed();
        }
    }

    public final String LIZJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("token_cache_time_");
        sb.append(str);
        sb.append('_');
        sb.append(this.LIZJ.LJIIJ);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public final String LIZLLL(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("token_cache_");
        sb.append(str);
        sb.append('_');
        sb.append(this.LIZJ.LJIIJ);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public void switchConversationToHumanV2(SwitchConversationToHumanReq request, IOperationCallback<? super Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("PIGEON_BIZ_TYPE", request.LIZ);
        linkedHashMap.put("platform", "android");
        linkedHashMap.putAll(request.LIZLLL);
        C1100710edm c1100710edmLJ = LJ();
        String str = request.LIZ;
        String str2 = request.LIZIZ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = request.LIZJ;
        if (str4 != null) {
            str3 = str4;
        }
        c1100710edmLJ.LJIIIZ(str, str2, str3, linkedHashMap, null, callback);
    }

    public void selectUserEntry(SelectUserEntryParams requestParams, final IOperationCallback<? super Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1100710edm c1100710edmLJ = LJ();
        c1100710edmLJ.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msgExtParams", requestParams.LIZLLL);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("selected", requestParams.LJ);
        jSONObject2.put("category", requestParams.LJFF);
        jSONObject2.put(MiPushMessage.KEY_MESSAGE_ID, requestParams.LJI);
        jSONObject.put("selectDetail", jSONObject2);
        jSONObject.put("bizConversationId", requestParams.LIZIZ);
        jSONObject.put(MiPushMessage.KEY_CONTENT, requestParams.LIZJ);
        c1100710edmLJ.LJFF(c1100710edmLJ.LIZLLL.LJI(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", requestParams.LIZ)), jSONObject, new IOperationCallback<BizResponse>() { // from class: X.0ebB
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
                callback.onSuccess(Unit.INSTANCE);
            }
        });
    }

    public void commentConversation(CommentConversationReqParams reqParams, final IOperationCallback<? super Boolean> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(reqParams, "reqParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1100710edm c1100710edmLJ = LJ();
        c1100710edmLJ.getClass();
        String strLIZJ = c1100710edmLJ.LIZLLL.LIZJ();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("PIGEON_BIZ_TYPE", reqParams.getPigeonBizType()));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bizConversationId", reqParams.getBizConversationId());
        jSONObject.put("stars", reqParams.getStar());
        jSONObject.put("talkId", reqParams.getTalkId());
        jSONObject.put("pigeonCid", reqParams.getPigeonCid());
        jSONObject.put("commentTag", reqParams.getCommentTag());
        jSONObject.put("message_id", reqParams.getServerMessageId());
        jSONObject.put("remark", reqParams.getRemark());
        jSONObject.put("bizCommentExt", reqParams.getBizCommentExt());
        Iterator<T> it = reqParams.LJIIIZ.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            jSONObject.put((String) pair.getFirst(), pair.getSecond());
        }
        c1100710edmLJ.LJFF(strLIZJ, mapMutableMapOf, jSONObject, new IOperationCallback<BizResponse>() { // from class: X.0eb8
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
                callback.onSuccess(Boolean.TRUE);
            }
        });
    }

    public void sendUserEnter4Announcement(UserEnterChatRequest requestParams, final IOperationCallback<? super UserEnterChatResp> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1100710edm c1100710edmLJ = LJ();
        c1100710edmLJ.getClass();
        String strLIZLLL = c1100710edmLJ.LIZLLL.LIZLLL();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("PIGEON_BIZ_TYPE", requestParams.LIZ));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pigeonShopId", requestParams.LIZIZ);
        jSONObject.put("conGroupId", requestParams.LIZJ);
        jSONObject.put("card_url_context_params", requestParams.LIZLLL);
        JSONObject jSONObject2 = new JSONObject();
        Map<String, String> map = requestParams.LJ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
        }
        jSONObject.put("msgExtParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        JSONObject jSONObject3 = new JSONObject();
        Map<String, String> map2 = requestParams.LJFF;
        if (map2 != null) {
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                jSONObject3.put(entry2.getKey(), entry2.getValue());
            }
        }
        jSONObject.put("extension", jSONObject3);
        c1100710edmLJ.LJFF(strLIZLLL, mapMutableMapOf, jSONObject, new IOperationCallback<BizResponse>() { // from class: X.0edv
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                JSONObject jSONObjectLIZ = data.LIZ();
                if (jSONObjectLIZ != null) {
                    IOperationCallback<UserEnterChatResp> iOperationCallback = callback;
                    UserEnterChatResp.Companion.getClass();
                    iOperationCallback.onSuccess(C2384571IGe.LIZ(jSONObjectLIZ));
                } else {
                    IOperationCallback<UserEnterChatResp> iOperationCallback2 = callback;
                    PigeonError.Companion.getClass();
                    iOperationCallback2.onFail(PigeonError.Companion.LIZ(data, "empty data"));
                }
            }
        });
    }

    public void switchConversationToHumanV3(SwitchConversationToHumanReq request, JSONObject jSONObject, IOperationCallback<? super Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("PIGEON_BIZ_TYPE", request.LIZ);
        linkedHashMap.put("platform", "android");
        linkedHashMap.putAll(request.LIZLLL);
        C1100710edm c1100710edmLJ = LJ();
        String str = request.LIZ;
        String str2 = request.LIZIZ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = request.LIZJ;
        if (str4 != null) {
            str3 = str4;
        }
        c1100710edmLJ.LJIIIZ(str, str2, str3, linkedHashMap, jSONObject, callback);
    }

    public final void LJIIIIZZ(String str, String str2, LinkInfo linkInfo) {
        Object objCreateFailure;
        if (str != null && str.length() != 0) {
            String strLIZLLL = LIZLLL(str, str2);
            String strLIZJ = LIZJ(str, str2);
            try {
                String strLIZ = linkInfo.LIZ();
                long j = 60;
                this.LIZIZ.r41().putLong("pigeon_bridge", strLIZJ, System.currentTimeMillis() + (this.LIZJ.LJJJJJL * 1000 * j * j * 24));
                this.LIZIZ.r41().putString("pigeon_bridge", strLIZLLL, strLIZ);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.conv.ConvDomainService", "setTokenToKV", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                this.LIZIZ.r41().putLong("pigeon_bridge", strLIZJ, 0L);
                this.LIZIZ.r41().putString("pigeon_bridge", strLIZLLL, "");
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        }
    }

    public void getIcons(String pigeonBizType, GetIconsRequest getIconsRequest, final IOperationCallback<? super GetIconsResponse> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(getIconsRequest, "getIconsRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1100710edm c1100710edmLJ = LJ();
        c1100710edmLJ.getClass();
        final Gson gson = new Gson();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        GsonUtils.LIZ("PIGEON_BIZ_TYPE", pigeonBizType, linkedHashMap);
        GsonUtils.LIZ(Scene.SCENE_SERVICE, getIconsRequest.LIZLLL(), linkedHashMap);
        GsonUtils.LIZ("bizConversationId", getIconsRequest.LIZ(), linkedHashMap);
        GsonUtils.LIZ("sourcePage", getIconsRequest.LJ(), linkedHashMap);
        GsonUtils.LIZ("extend", getIconsRequest.LIZJ(), linkedHashMap);
        GsonUtils.LIZ("entranceLocation", getIconsRequest.LIZIZ(), linkedHashMap);
        c1100710edmLJ.LIZIZ(c1100710edmLJ.LIZLLL.LJII(), linkedHashMap, new IOperationCallback<BizResponse>() { // from class: X.0ecB
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) throws JSONException {
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LIZIZ() != null) {
                    try {
                        JSONArray jSONArrayLIZIZ = data.LIZIZ();
                        ArrayList arrayList = new ArrayList();
                        if (jSONArrayLIZIZ != null && jSONArrayLIZIZ.length() != 0) {
                            int length = jSONArrayLIZIZ.length();
                            for (int i = 0; i < length; i++) {
                                Object objFromJson = gson.fromJson(jSONArrayLIZIZ.get(i).toString(), GetIconsResponse.Icon.class);
                                Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson(\n         …                        )");
                                arrayList.add(objFromJson);
                            }
                            IOperationCallback<GetIconsResponse> iOperationCallback = callback;
                            GetIconsResponse getIconsResponse = new GetIconsResponse();
                            getIconsResponse.LIZ(arrayList);
                            iOperationCallback.onSuccess(getIconsResponse);
                            return;
                        }
                        callback.onSuccess(new GetIconsResponse());
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.ht.ConvApiCenter$getIcons$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                        IOperationCallback<GetIconsResponse> iOperationCallback2 = callback;
                        PigeonError.Companion.getClass();
                        iOperationCallback2.onFail(PigeonError.Companion.LIZ(data, ""));
                        PigeonLogger.ee("onFail to parse", e);
                        return;
                    }
                }
                IOperationCallback<GetIconsResponse> iOperationCallback3 = callback;
                PigeonError.Companion.getClass();
                iOperationCallback3.onFail(PigeonError.Companion.LIZ(data, ""));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0062 A[Catch: Exception -> 0x007a, TRY_LEAVE, TryCatch #0 {Exception -> 0x007a, blocks: (B:5:0x0012, B:7:0x0018, B:9:0x0034, B:10:0x004c, B:11:0x0062), top: B:25:0x0012 }] */
    @Override // X.InterfaceC1100930ee8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r9, final java.lang.String r10, final java.lang.String r11, final com.ss.android.ecom.pigeon.base.api.IOperationCallback<? super com.ss.android.ecom.pigeon.conv.dto.LinkInfo> r12) {
        /*
            r8 = this;
            java.lang.String r0 = "pigeonBizType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r3 = "pigeon_bridge"
            java.lang.String r5 = "ConvDomainService#getCachedToken"
            if (r9 == 0) goto L62
            if (r10 == 0) goto L62
            int r0 = r10.length()     // Catch: java.lang.Exception -> L7a
            if (r0 == 0) goto L62
            java.lang.String r4 = r8.LIZLLL(r10, r11)     // Catch: java.lang.Exception -> L7a
            java.lang.String r6 = r8.LIZJ(r10, r11)     // Catch: java.lang.Exception -> L7a
            X.0ecn r0 = r8.LIZIZ     // Catch: java.lang.Exception -> L7a
            com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend r2 = r0.r41()     // Catch: java.lang.Exception -> L7a
            r0 = 0
            long r6 = r2.getLong(r3, r6, r0)     // Catch: java.lang.Exception -> L7a
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L7a
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 > 0) goto L4c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L7a
            java.lang.String r0 = "fail to useToken , "
            r1.append(r0)     // Catch: java.lang.Exception -> L7a
            com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions r0 = r8.LIZJ     // Catch: java.lang.Exception -> L7a
            int r0 = r0.LJJJJJL     // Catch: java.lang.Exception -> L7a
            r1.append(r0)     // Catch: java.lang.Exception -> L7a
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L7a
            com.ss.android.ecom.pigeon.base.PigeonLogger.ii(r5, r0)     // Catch: java.lang.Exception -> L7a
            goto L89
        L4c:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L7a
            X.0ecn r0 = r8.LIZIZ     // Catch: java.lang.Exception -> L7a
            com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend r1 = r0.r41()     // Catch: java.lang.Exception -> L7a
            java.lang.String r0 = ""
            java.lang.String r0 = r1.getString(r3, r4, r0)     // Catch: java.lang.Exception -> L7a
            r2.<init>(r0)     // Catch: java.lang.Exception -> L7a
            com.ss.android.ecom.pigeon.conv.dto.LinkInfo r3 = X.C1100860ee1.LIZ(r2)     // Catch: java.lang.Exception -> L7a
            goto L8a
        L62:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L7a
            java.lang.String r0 = "uid is null, days:"
            r1.append(r0)     // Catch: java.lang.Exception -> L7a
            com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions r0 = r8.LIZJ     // Catch: java.lang.Exception -> L7a
            int r0 = r0.LJJJJJL     // Catch: java.lang.Exception -> L7a
            r1.append(r0)     // Catch: java.lang.Exception -> L7a
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L7a
            com.ss.android.ecom.pigeon.base.PigeonLogger.ee(r5, r0)     // Catch: java.lang.Exception -> L7a
            goto L89
        L7a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.eco.pig.conv.ConvDomainService"
            java.lang.String r0 = "getTokenFromKV"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.ss.android.ecom.pigeon.base.PigeonLogger.ee(r5, r4)
        L89:
            r3 = 0
        L8a:
            java.lang.String r2 = "getLinkInfoWithCache"
            if (r3 == 0) goto Lcb
            java.lang.String r0 = r3.LIZ
            int r0 = r0.length()
            if (r0 == 0) goto Lcb
            java.lang.String r0 = r3.getPigeonSign()
            int r0 = r0.length()
            if (r0 == 0) goto Lcb
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "got linkInfo from cache, "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ecom.pigeon.base.PigeonLogger.ii(r2, r0)
            kotlin.jvm.functions.Function1<com.ss.android.ecom.pigeon.conv.dto.LinkInfo, kotlin.Unit> r0 = r8.LJ
            r0.invoke(r3)
            r12.onSuccess(r3)
            r8.LJII(r3)
            X.0edm r1 = r8.LJ()
            X.0ee6 r0 = new X.0ee6
            r0.<init>()
            r1.LJI(r11, r0)
            return
        Lcb:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "no linkInfo from cache, "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ecom.pigeon.base.PigeonLogger.ii(r2, r0)
            X.0edm r1 = r8.LJ()
            X.0edu r0 = new X.0edu
            r0.<init>()
            r1.LJI(r11, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.conv.ConvDomainService.LIZ(boolean, java.lang.String, java.lang.String, com.ss.android.ecom.pigeon.base.api.IOperationCallback):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConvDomainService(IMProxyClient proxyClient, InterfaceC1100100ecn depContext, PigeonOptions pigeonOptions, Function0<PigeonSessionInfo> sessionInfoGetter, Function1<? super LinkInfo, Unit> tokenInfoSetter) {
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(depContext, "depContext");
        Intrinsics.checkNotNullParameter(pigeonOptions, "pigeonOptions");
        Intrinsics.checkNotNullParameter(sessionInfoGetter, "sessionInfoGetter");
        Intrinsics.checkNotNullParameter(tokenInfoSetter, "tokenInfoSetter");
        this.LIZ = proxyClient;
        this.LIZIZ = depContext;
        this.LIZJ = pigeonOptions;
        this.LIZLLL = sessionInfoGetter;
        this.LJ = tokenInfoSetter;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 65));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 101));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 102));
    }

    public void sendUserEnterForAnnouncement(String pigeonBizType, String pigeonShopId, String conGroupId, String cardUrlContextParam, Map<String, String> ext, final IOperationCallback<? super UserEnterChatResp> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(pigeonShopId, "pigeonShopId");
        Intrinsics.checkNotNullParameter(conGroupId, "conGroupId");
        Intrinsics.checkNotNullParameter(cardUrlContextParam, "cardUrlContextParam");
        Intrinsics.checkNotNullParameter(ext, "ext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1100710edm c1100710edmLJ = LJ();
        c1100710edmLJ.getClass();
        String strLIZLLL = c1100710edmLJ.LIZLLL.LIZLLL();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pigeonShopId", pigeonShopId);
        jSONObject.put("conGroupId", conGroupId);
        jSONObject.put("card_url_context_params", cardUrlContextParam);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, String> entry : ext.entrySet()) {
            jSONObject2.put(entry.getKey(), entry.getValue());
        }
        jSONObject.put("msgExtParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        c1100710edmLJ.LJFF(strLIZLLL, mapMutableMapOf, jSONObject, new IOperationCallback<BizResponse>() { // from class: X.0edw
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                JSONObject jSONObjectLIZ = data.LIZ();
                if (jSONObjectLIZ != null) {
                    IOperationCallback<UserEnterChatResp> iOperationCallback = callback;
                    UserEnterChatResp.Companion.getClass();
                    iOperationCallback.onSuccess(C2384571IGe.LIZ(jSONObjectLIZ));
                } else {
                    IOperationCallback<UserEnterChatResp> iOperationCallback2 = callback;
                    PigeonError.Companion.getClass();
                    iOperationCallback2.onFail(PigeonError.Companion.LIZ(data, "empty data"));
                }
            }
        });
    }

    public void sendUserEnterForAnnouncementV2(String pigeonBizType, String pigeonServiceEntityId, String bizServiceEntityId, String conGroupId, String cardUrlContextParam, Map<String, String> msgExt, Map<String, String> extension, final IOperationCallback<? super UserEnterChatResp> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(pigeonServiceEntityId, "pigeonServiceEntityId");
        Intrinsics.checkNotNullParameter(bizServiceEntityId, "bizServiceEntityId");
        Intrinsics.checkNotNullParameter(conGroupId, "conGroupId");
        Intrinsics.checkNotNullParameter(cardUrlContextParam, "cardUrlContextParam");
        Intrinsics.checkNotNullParameter(msgExt, "msgExt");
        Intrinsics.checkNotNullParameter(extension, "extension");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1100710edm c1100710edmLJ = LJ();
        c1100710edmLJ.getClass();
        String strLIZLLL = c1100710edmLJ.LIZLLL.LIZLLL();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bizServiceEntityId", bizServiceEntityId);
        jSONObject.put("pigeonServiceEntityId", pigeonServiceEntityId);
        jSONObject.put("conGroupId", conGroupId);
        jSONObject.put("card_url_context_params", cardUrlContextParam);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, String> entry : msgExt.entrySet()) {
            jSONObject2.put(entry.getKey(), entry.getValue());
        }
        jSONObject.put("msgExtParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        JSONObject jSONObject3 = new JSONObject();
        for (Map.Entry<String, String> entry2 : extension.entrySet()) {
            jSONObject3.put(entry2.getKey(), entry2.getValue());
        }
        jSONObject.put("extension", jSONObject3);
        c1100710edmLJ.LJFF(strLIZLLL, mapMutableMapOf, jSONObject, new IOperationCallback<BizResponse>() { // from class: X.0edx
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                JSONObject jSONObjectLIZ = data.LIZ();
                if (jSONObjectLIZ != null) {
                    IOperationCallback<UserEnterChatResp> iOperationCallback = callback;
                    UserEnterChatResp.Companion.getClass();
                    iOperationCallback.onSuccess(C2384571IGe.LIZ(jSONObjectLIZ));
                } else {
                    IOperationCallback<UserEnterChatResp> iOperationCallback2 = callback;
                    PigeonError.Companion.getClass();
                    iOperationCallback2.onFail(PigeonError.Companion.LIZ(data, "empty data"));
                }
            }
        });
    }
}
