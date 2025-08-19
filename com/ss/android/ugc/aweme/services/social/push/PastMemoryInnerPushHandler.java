package com.ss.android.ugc.aweme.services.social.push;

import X.C418110GKw;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.QueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushDisplayQueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PastMemoryInnerPushHandler extends IMCBaseInnerPushHandler {
    public static final Companion Companion = new Companion();
    public final Lazy innerPushService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(577));

    public static final class Companion {
    }

    private final boolean needCheckVerification(int i) {
        return i == 1;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "past_memory";
    }

    public static final class MemoryInfoModel implements Serializable {

        @SerializedName("type")
        public Integer type;

        @SerializedName("version")
        public Long version;

        public final Integer getType() {
            return this.type;
        }

        public final Long getVersion() {
            return this.version;
        }

        public final void setType(Integer num) {
            this.type = num;
        }

        public final void setVersion(Long l) {
            this.version = l;
        }
    }

    private final IInnerPushService getInnerPushService() {
        return (IInnerPushService) this.innerPushService$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        InnerPushMessage innerPushMessage = (InnerPushMessage) CollectionsKt___CollectionsKt.firstOrNull((List) messages);
        if (innerPushMessage == null) {
            return;
        }
        showInnerPush(innerPushMessage);
    }

    private final Integer getGid(String str) {
        String queryParameter;
        try {
            Uri uri = Uri.parse(str);
            if (uri == null || (queryParameter = uri.getQueryParameter("gid")) == null) {
                return null;
            }
            return Integer.valueOf(Integer.parseInt(queryParameter));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.so.pus.pas7", "ggid", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final MemoryInfoModel getMemoryInfo(String str) {
        String queryParameter;
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("memories_info");
            } else {
                queryParameter = null;
            }
            return (MemoryInfoModel) GsonUtil.fromJson(queryParameter, MemoryInfoModel.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.so.pus.pas7", "gmem2i", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        CheckResult checkResultCheckShouldAdd = checkShouldAdd(message.getOpenUrl());
        if (!checkResultCheckShouldAdd.getPass()) {
            C418110GKw c418110GKw = C418110GKw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pastMemoryPush check should abandon: gid: ");
            sb.append(message.getGroupId());
            sb.append(", local permission not granted");
            ToolsLogUtil.i(c418110GKw, "Memolog", StringBuilderCache.release(sb));
            return checkResultCheckShouldAdd;
        }
        return super.shouldShowInnerPush(message);
    }

    private final void showDefaultInnerPush(InnerPushMessage innerPushMessage) {
        String imageUrl;
        String imageUrl2 = innerPushMessage.getImageUrl();
        if (imageUrl2 != null && imageUrl2.length() != 0) {
            imageUrl = innerPushMessage.getImageUrl();
        } else {
            imageUrl = "https://p3.douyinpic.com/obj/im-resource/1659427136672-ts-6d656d6f726965732e706e67";
        }
        InnerPushContent innerPushContent = new InnerPushContent(innerPushMessage.getTitle(), innerPushMessage.getText(), imageUrl, innerPushMessage.getOpenUrl(), innerPushMessage.getBusinessType(), false, innerPushMessage.getExtraStr(), innerPushMessage.getPushType(), null, innerPushMessage);
        BaseBannerViewNormative generalInnerPushWidgetNB = getInnerPushService().getGeneralInnerPushWidgetNB(this);
        if (generalInnerPushWidgetNB == null) {
            return;
        }
        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(generalInnerPushWidgetNB, innerPushContent, "past_memory");
        String strAddInnerPushRequest = addInnerPushRequest(new InnerPushRequest(bannerWindowConfig.getBannerType(), InnerPushPriority.Priority20, bannerWindowConfig, KickInnerPushPolicy.None, innerPushMessage, new ALambdaS573S0200000_48(this, innerPushMessage, 84)));
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Add past memory inner push request:");
        sb.append(strAddInnerPushRequest);
        ToolsLogUtil.i(c418110GKw, "MemoLog", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Integer gid = getGid(message.getOpenUrl());
        if (gid != null && (!needCheckVerification(gid.intValue()) || ILocalMemoryHelper.DefaultImpls.checkLocalMemoryPermission$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper(), null, 1, null))) {
            showDefaultInnerPush(message);
            return;
        }
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pastMemoryPush not show: gid: ");
        sb.append(message.getGroupId());
        sb.append(", local permission not granted");
        ToolsLogUtil.i(c418110GKw, "Memolog", StringBuilderCache.release(sb));
    }

    private final CheckResult checkShouldAdd(String str) {
        IABTestService iABTestServiceAbTestService;
        IExternalService orNull;
        IMemoriesService iMemoriesServiceMemoriesService;
        ILocalMemoryHelper iLocalMemoryHelperLocalMemoryHelper;
        IMemoriesService iMemoriesServiceMemoriesService2;
        ILocalMemoryHelper iLocalMemoryHelperLocalMemoryHelper2;
        Integer gid = getGid(str);
        if (gid != null) {
            int iIntValue = gid.intValue();
            IExternalService.Companion companion = IExternalService.Companion;
            IExternalService orNull2 = companion.getOrNull();
            if (orNull2 != null && (iABTestServiceAbTestService = orNull2.abTestService()) != null && iABTestServiceAbTestService.supportMemories()) {
                IExternalService orNull3 = companion.getOrNull();
                if (orNull3 != null && (iMemoriesServiceMemoriesService2 = orNull3.memoriesService()) != null && (iLocalMemoryHelperLocalMemoryHelper2 = iMemoriesServiceMemoriesService2.localMemoryHelper()) != null && !iLocalMemoryHelperLocalMemoryHelper2.isMemoriesEntranceOpen()) {
                    return new CheckResult(false, "past_memory_close");
                }
                if (needCheckVerification(iIntValue) && (orNull = companion.getOrNull()) != null && (iMemoriesServiceMemoriesService = orNull.memoriesService()) != null && (iLocalMemoryHelperLocalMemoryHelper = iMemoriesServiceMemoriesService.localMemoryHelper()) != null && !ILocalMemoryHelper.DefaultImpls.checkLocalMemoryPermission$default(iLocalMemoryHelperLocalMemoryHelper, null, 1, null)) {
                    return new CheckResult(false, "local_memory");
                }
                return new CheckResult(true, "");
            }
            ToolsLogUtil.i(C418110GKw.LIZIZ, "Memolog", "not support main switch!");
            return new CheckResult(false, "past_memory_exp");
        }
        return new CheckResult(false, "non_gid");
    }

    public final QueryResult getPushDisplayQueryResult(InnerPushMessage innerPushMessage) {
        IExternalService.Companion companion = IExternalService.Companion;
        IMemoriesService iMemoriesServiceMemoriesService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).memoriesService();
        if (iMemoriesServiceMemoriesService.launchService().getPastMemoryLaunchTime(IMemoriesService.DefaultImpls.getMemoryVersion$default(iMemoriesServiceMemoriesService, null, 1, null)) >= 1) {
            ToolsLogUtil.i(C418110GKw.LIZIZ, "Memolog", "pastMemoryPush not show: past memory today player has launched before");
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "local_memory");
        }
        Integer gid = getGid(innerPushMessage.getOpenUrl());
        if (gid == null) {
            ToolsLogUtil.e(C418110GKw.LIZIZ, "MemoLog", "pastMemoryPush not show: gid is null");
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "non_gid");
        }
        if (needCheckVerification(gid.intValue()) && !ILocalMemoryHelper.DefaultImpls.checkLocalMemoryPermission$default(iMemoriesServiceMemoriesService.localMemoryHelper(), null, 1, null)) {
            C418110GKw c418110GKw = C418110GKw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pastMemoryPush not show: gid: ");
            sb.append(innerPushMessage.getGroupId());
            sb.append(", local permission not granted");
            ToolsLogUtil.i(c418110GKw, "Memolog", StringBuilderCache.release(sb));
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "past_memory_permission");
        }
        CheckResult checkResultCheckShowNotification = getInnerPushService().checkShowNotification();
        if (checkResultCheckShowNotification.getPass()) {
            if (innerPushMessage.getOpenUrl() != null) {
                companion.asyncSpi(null).execute(new ALambdaS913S0100000_29(innerPushMessage, 493));
            }
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultCheckShowNotification.getReason());
    }
}
