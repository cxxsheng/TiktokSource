package com.bytedance.xbridge.cn.gen;

import X.AbstractC1120690fA0;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public class xbridge2_Creator_campaign_backToCoinCampaignVenue {
    public static IDLXBridgeMethod create() {
        return new AbstractC1120690fA0() { // from class: X.0f9z
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1120700fA1 params = (InterfaceC1120700fA1) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Activity activityLIZ = SocialCampaignServiceObj.INSTANCE.LIZIZ().LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BackToCoinCampaignVenueMethod.handle: campaignContainer=");
                sb.append(activityLIZ);
                ALog.i("SocialCampaignLog", StringBuilderCache.release(sb));
                if (activityLIZ != null) {
                    Activity[] activityStack = ActivityStack.getActivityStack();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BackToCoinCampaignVenueMethod.handle: activityStack=");
                    sb2.append(activityStack);
                    ALog.i("SocialCampaignLog", StringBuilderCache.release(sb2));
                    Intrinsics.checkNotNull(activityStack);
                    if (ArraysKt___ArraysKt.contains(activityStack, activityLIZ)) {
                        for (Activity activity : ArraysKt___ArraysKt.reversed(activityStack)) {
                            if (Intrinsics.areEqual(activity, activityLIZ) || activity.isFinishing()) {
                                break;
                            } else {
                                activity.finish();
                            }
                        }
                    } else {
                        String url = params.getUrl();
                        if (!StringsKt__StringsKt.isBlank(url)) {
                            SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), url).open();
                        }
                    }
                } else {
                    String url2 = params.getUrl();
                    if (!StringsKt__StringsKt.isBlank(url2)) {
                        SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), url2).open();
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1120710fA2.class), null, 2, null);
            }
        };
    }
}
