package com.ss.android.ugc.aweme.commerce.sdk.push;

import X.C0O4A;
import X.C1027390cjW;
import X.C1149930fvA;
import X.C2246501CpZ;
import X.C961930b1w;
import Y.AConsumerS110S0100000_23;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.ab.BannerPlatformExp;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.QueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushDisplayQueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushIgnoreCheckSituations;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ShoppingInnerPushHandler extends IMCBaseInnerPushHandler {
    public static final C2246501CpZ Companion = new Object() { // from class: X.1CpZ
    };
    public final IInnerPushService innerPushService = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "shopping";
    }

    private final boolean isInEccsChatPage() {
        String localClassName;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            localClassName = currentActivity.getLocalClassName();
        } else {
            localClassName = null;
        }
        if (!TextUtils.isEmpty(localClassName)) {
            ILegouBizService.LIZ.getClass();
            ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
            Intrinsics.checkNotNullExpressionValue(iLegouBizServiceLJJIJLIJ, "getService(...)");
            iLegouBizServiceLJJIJLIJ.LJIIJ();
            return false;
        }
        return false;
    }

    private final CheckResult shouldShowInLegou() {
        if (isInEccsChatPage()) {
            return new CheckResult(false, "eccs_im_scene");
        }
        return this.innerPushService.shouldAddToAssembleList().and(this.innerPushService.checkShowNotification(InnerPushIgnoreCheckSituations.LIVING));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, com.ss.android.ugc.aweme.innerpush.api.model.CheckResult] */
    private final CheckResult shouldShowInnerPushInternal() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = this.innerPushService.shouldAddToAssembleList().and(this.innerPushService.checkShowNotification(InnerPushIgnoreCheckSituations.LIVING));
        }
        return (CheckResult) callScope.getCallResult().value;
    }

    public final QueryResult isEnableToAssembleNoticePush() {
        CheckResult checkResultCheckShowAssembleNotification = InnerPushService.createIInnerPushServicebyMonsterPlugin(false).checkShowAssembleNotification();
        if (checkResultCheckShowAssembleNotification.getPass()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultCheckShowAssembleNotification.getReason());
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, io.reactivex.disposables.Disposable] */
    private final void postDelayShow(InnerPushMessage innerPushMessage) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = AppMonitor.INSTANCE.getActivityResumedOb().subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS270S0300000_48(objectRef, (Ref.ObjectRef<Disposable>) this, (ShoppingInnerPushHandler) innerPushMessage, (InnerPushMessage) 1), 45));
    }

    public final QueryResult isEnableToDisplayNoticePush(InnerPushMessage innerPushMessage) {
        CheckResult checkResultShouldShowInnerPush = shouldShowInnerPush(innerPushMessage);
        if (checkResultShouldShowInnerPush.getPass()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultShouldShowInnerPush.getReason());
    }

    private final C961930b1w extractSpecialPramsFromExtraStr(InnerPushMessage innerPushMessage) {
        JSONObject jSONObjectLJ;
        if (innerPushMessage == null || (jSONObjectLJ = C1027390cjW.LJ(innerPushMessage.getExtraStr())) == null) {
            return null;
        }
        boolean zAreEqual = Intrinsics.areEqual(jSONObjectLJ.optString("delay_show"), ProfileManager.VERSION);
        String strOptString = jSONObjectLJ.optString("pay_type");
        Intrinsics.checkNotNull(strOptString);
        return new C961930b1w(zAreEqual, strOptString);
    }

    private final boolean maybeDelayShow(InnerPushMessage innerPushMessage) {
        boolean z;
        boolean z2;
        C961930b1w c961930b1wExtractSpecialPramsFromExtraStr = extractSpecialPramsFromExtraStr(innerPushMessage);
        if (AppMonitor.INSTANCE.getCurrentActivity() == null) {
            z = true;
        } else {
            z = false;
        }
        if (c961930b1wExtractSpecialPramsFromExtraStr != null && c961930b1wExtractSpecialPramsFromExtraStr.LIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean pass = shouldShowInnerPushInternal().getPass();
        if (!z || !z2 || !pass) {
            return false;
        }
        postDelayShow(innerPushMessage);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.ss.android.ugc.aweme.innerpush.api.model.CheckResult] */
    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = this.innerPushService.shouldAddToAssembleList().and(this.innerPushService.checkShowNotification(InnerPushIgnoreCheckSituations.LIVING));
        }
        return (CheckResult) callScope.getCallResult().value;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        CheckResult checkResultShouldShowInnerPushInternal = shouldShowInnerPushInternal();
        if (!checkResultShouldShowInnerPushInternal.getPass()) {
            reportPushHandlerEvent(checkResultShouldShowInnerPushInternal, message.getExtraStr());
            return checkResultShouldShowInnerPushInternal;
        }
        if (maybeDelayShow(message)) {
            CheckResult checkResult = new CheckResult(false, "pigeon_delay_show");
            reportPushHandlerEvent(checkResult, message.getExtraStr());
            return checkResult;
        }
        reportPushHandlerEvent(checkResultShouldShowInnerPushInternal, message.getExtraStr());
        return checkResultShouldShowInnerPushInternal;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        InnerPushMessage innerPushMessage = (InnerPushMessage) CollectionsKt___CollectionsKt.lastOrNull((List) messages);
        if (innerPushMessage != null) {
            InnerPushContent innerPushContent = new InnerPushContent(innerPushMessage.getTitle(), innerPushMessage.getText(), innerPushMessage.getImageUrl(), innerPushMessage.getOpenUrl(), innerPushMessage.getBusinessType(), true, innerPushMessage.getExtraStr(), null, null, innerPushMessage);
            String businessType = innerPushContent.getBusinessType();
            if (businessType == null) {
                businessType = businessType();
            }
            BannerWindowConfig bannerConfig = getBannerConfig(innerPushContent, innerPushMessage, businessType);
            String strAddInnerPushRequest = addInnerPushRequest(new InnerPushRequest(bannerConfig.getBannerType(), InnerPushPriority.PriorityMax, bannerConfig, KickInnerPushPolicy.None, innerPushContent.getMessage(), new ALambdaS879S0100000_48(this, 81)));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showNoticeAggregatedNotification addBannerRequest ");
            sb.append(strAddInnerPushRequest);
            ALog.i("ShoppingInnerPushHandler", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        InnerPushContent innerPushContent = new InnerPushContent(message.getTitle(), message.getText(), message.getImageUrl(), message.getOpenUrl(), message.getBusinessType(), false, message.getExtraStr(), message.getPushType(), null, message);
        String businessType = message.getBusinessType();
        if (businessType == null) {
            businessType = businessType();
        }
        String strAddInnerPushRequest = addInnerPushRequest(new InnerPushRequest(businessType, InnerPushPriority.PriorityMax, getBannerConfig(innerPushContent, message, businessType), KickInnerPushPolicy.None, message, new ALambdaS573S0200000_48(this, message, 9)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGetNoticeMessage addBannerRequest ");
        sb.append(strAddInnerPushRequest);
        ALog.i("ShoppingInnerPushHandler", StringBuilderCache.release(sb));
    }

    public final void reportPushHandlerEvent(CheckResult checkResult, String str) {
        Iterator<String> itKeys;
        JSONObject jSONObjectLJ = C1027390cjW.LJ(str);
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObjectLJ != null && (itKeys = jSONObjectLJ.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Set<String> set = C1149930fvA.LIZ;
                if (C1149930fvA.LIZ.contains(next)) {
                    linkedHashMap.put(next, jSONObjectLJ.optString(next));
                }
            }
        }
        linkedHashMap.put("pass", String.valueOf(checkResult.getPass()));
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, checkResult.getReason());
        new C0O4A() { // from class: X.0cjZ
            @Override // X.C0O4A
            public final void LJ() {
                LIZLLL(linkedHashMap);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("eccs_pigeon_inner_push_handle");
            }
        }.LJI();
    }

    private final BannerWindowConfig getBannerConfig(BannerInfo bannerInfo, InnerPushMessage innerPushMessage, String str) {
        BaseBannerView shoppingInnerPushWidget;
        if (BannerPlatformExp.INSTANCE.accessedPlatform(innerPushMessage)) {
            shoppingInnerPushWidget = new EcomCsInnerPushWidget(this);
        } else if (ABManager.getInstance().getIntValue(true, "pigeon_push_opt", 31744, 0) == 1) {
            shoppingInnerPushWidget = new NewShoppingInnerPushWidget();
        } else {
            shoppingInnerPushWidget = new ShoppingInnerPushWidget();
        }
        return new BannerWindowConfig(shoppingInnerPushWidget, bannerInfo, str);
    }
}
