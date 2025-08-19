package com.ss.android.ugc.aweme.promotion.campaign.router;

import X.C0ISA;
import X.C1105550ela;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.ss.android.ugc.aweme.promotion.campaign.manager.SocialCampaignManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class SocialCampaignRouteInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "SocialCampaignRouteInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    private final void saveCampaignContainer() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return;
        }
        String name = topActivity.getClass().getName();
        if (StringsKt__StringsKt.isBlank(name)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveCampaignContainer: topActivityName=");
        sb.append(name);
        C1105550ela.LIZ(StringBuilderCache.release(sb));
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = C0ISA.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("campaign_venue_class_names", String[].class, strArr);
        if (strArr2 != null) {
            strArr = strArr2;
        }
        for (String str : strArr) {
            if (StringsKt__StringsJVMKt.endsWith$default(name, str, false, 2, null)) {
                if (str != null) {
                    SocialCampaignServiceObj.INSTANCE.LIZIZ().LIZIZ(topActivity);
                    return;
                }
                return;
            }
        }
    }

    private final boolean checkParam(Set<String> set) {
        if (set.contains("activity_id") && set.contains(MiPushMessage.KEY_TOPIC) && set.contains("task_token")) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        Uri uri;
        if (routeIntent == null || routeIntent.getUrl() == null || (uri = Uri.parse(routeIntent.getUrl())) == null) {
            return false;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNull(queryParameterNames);
        return checkParam(queryParameterNames);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Uri uri;
        if (routeIntent == null || (uri = Uri.parse(routeIntent.getUrl())) == null) {
            return false;
        }
        saveCampaignContainer();
        SocialCampaignManager socialCampaignManager = SocialCampaignManager.LIZ;
        String queryParameter = uri.getQueryParameter(MiPushMessage.KEY_TOPIC);
        if (queryParameter != null && !StringsKt__StringsKt.isBlank(queryParameter)) {
            Map<String, String> map = SocialCampaignManager.LIZLLL;
            map.put(queryParameter, uri.getQueryParameter("buriedInfo"));
            Map<String, String> map2 = SocialCampaignManager.LIZJ;
            map2.put(queryParameter, uri.getQueryParameter("enter_from"));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveMobParams: mBuriedInfo=");
            sb.append((String) ((LinkedHashMap) map).get(queryParameter));
            sb.append(", mEnterFrom=");
            sb.append((String) ((LinkedHashMap) map2).get(queryParameter));
            C1105550ela.LIZ(StringBuilderCache.release(sb));
        }
        return false;
    }
}
