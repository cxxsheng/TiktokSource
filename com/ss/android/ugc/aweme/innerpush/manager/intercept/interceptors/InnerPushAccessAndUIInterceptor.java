package com.ss.android.ugc.aweme.innerpush.manager.intercept.interceptors;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushEnableHandlerSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushEnableWidgetSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushLegacyHandlerSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushLegacyWidgetSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushLegalHandlerSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushLegalWidgetSettings;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewMarketing;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.banner.widget.GeneralInnerPushWidget;
import com.ss.android.ugc.aweme.innerpush.handler.GeneralInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.handler.MarketingMockPushHandler;
import com.ss.android.ugc.aweme.innerpush.manager.intercept.model.AbsCommonInterceptor;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushAccessAndUIInterceptor extends AbsCommonInterceptor {
    @Override // com.ss.android.ugc.aweme.innerpush.manager.intercept.model.AbsCommonInterceptor
    public CheckResult check(InnerPushRequest innerPushRequest, IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (needInterceptRequest(innerPushRequest, handler)) {
            return new CheckResult(false, "permission_check");
        }
        return new CheckResult(true, "");
    }

    private final boolean needInterceptRequest(InnerPushRequest innerPushRequest, IInnerPushHandler iInnerPushHandler) {
        boolean zIsValid;
        InnerPushMessage innerPushMessage;
        String strImcBusinessKey;
        boolean zIsValid2;
        InnerPushMessage innerPushMessage2;
        String strImcBusinessKey2;
        if (iInnerPushHandler instanceof MarketingMockPushHandler) {
            return false;
        }
        if (InnerPushEnableHandlerSettings.INSTANCE.getEnable() && !(iInnerPushHandler instanceof GeneralInnerPushHandler)) {
            if (iInnerPushHandler instanceof LocalBaseInnerPushHandler) {
                zIsValid2 = InnerPushLegalHandlerSettings.isValidIMCKey(((LocalBaseInnerPushHandler) iInnerPushHandler).imcBusinessKey());
            } else if ((iInnerPushHandler instanceof IMCBaseInnerPushHandler) && (innerPushMessage2 = innerPushRequest.getInnerPushMessage()) != null && innerPushMessage2.imcBusinessKey() != null) {
                InnerPushMessage innerPushMessage3 = innerPushRequest.getInnerPushMessage();
                if (innerPushMessage3 != null) {
                    strImcBusinessKey2 = innerPushMessage3.imcBusinessKey();
                } else {
                    strImcBusinessKey2 = null;
                }
                Intrinsics.checkNotNull(strImcBusinessKey2);
                zIsValid2 = InnerPushLegalHandlerSettings.isValidIMCKey(strImcBusinessKey2);
            } else {
                String simpleName = iInnerPushHandler.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                zIsValid2 = InnerPushLegacyHandlerSettings.isValid(simpleName);
            }
            if (!zIsValid2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handler not in exempt list, can not show push.");
                sb.append(iInnerPushHandler.getClass().getSimpleName());
                InnerPushLog2.discard(StringBuilderCache.release(sb), InnerPushLog2.INSTANCE.getPushSimpleInfo(null, innerPushRequest));
                return true;
            }
        }
        if (InnerPushEnableWidgetSettings.INSTANCE.getEnable() && !(innerPushRequest.getInnerPushWindowConfig().getBannerView() instanceof BaseBannerViewNormative) && !(innerPushRequest.getInnerPushWindowConfig().getBannerView() instanceof BaseBannerViewMarketing) && !(innerPushRequest.getInnerPushWindowConfig().getBannerView() instanceof GeneralInnerPushWidget) && !(iInnerPushHandler instanceof GeneralInnerPushHandler) && !TextUtils.equals(innerPushRequest.getBannerType(), "gold_task")) {
            if (iInnerPushHandler instanceof LocalBaseInnerPushHandler) {
                zIsValid = InnerPushLegalWidgetSettings.isValidIMCKey(((LocalBaseInnerPushHandler) iInnerPushHandler).imcBusinessKey());
            } else if ((iInnerPushHandler instanceof IMCBaseInnerPushHandler) && (innerPushMessage = innerPushRequest.getInnerPushMessage()) != null && innerPushMessage.imcBusinessKey() != null) {
                InnerPushMessage innerPushMessage4 = innerPushRequest.getInnerPushMessage();
                if (innerPushMessage4 != null) {
                    strImcBusinessKey = innerPushMessage4.imcBusinessKey();
                } else {
                    strImcBusinessKey = null;
                }
                Intrinsics.checkNotNull(strImcBusinessKey);
                zIsValid = InnerPushLegalWidgetSettings.isValidIMCKey(strImcBusinessKey);
            } else {
                String bannerType = innerPushRequest.getBannerType();
                String simpleName2 = innerPushRequest.getInnerPushWindowConfig().getBannerView().getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                zIsValid = InnerPushLegacyWidgetSettings.isValid(bannerType, simpleName2);
            }
            if (!zIsValid) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("widget not in exempt list, can not show push.");
                sb2.append(innerPushRequest.getInnerPushWindowConfig().getBannerView().getClass().getSimpleName());
                InnerPushLog2.discard(StringBuilderCache.release(sb2), InnerPushLog2.INSTANCE.getPushSimpleInfo(null, innerPushRequest));
                return true;
            }
        }
        return false;
    }
}
