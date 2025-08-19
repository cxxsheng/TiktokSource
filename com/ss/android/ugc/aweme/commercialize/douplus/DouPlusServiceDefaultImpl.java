package com.ss.android.ugc.aweme.commercialize.douplus;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes18.dex */
public final class DouPlusServiceDefaultImpl implements IDouPlusService {
    public static volatile DouPlusServiceDefaultImpl LIZ;

    public static DouPlusServiceDefaultImpl LIZJ() {
        if (LIZ == null) {
            synchronized (DouPlusServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new DouPlusServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.douplus.IDouPlusService
    public final void LIZ() {
    }

    public static IDouPlusService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDouPlusService.class, false);
        if (serviceFromMap != null) {
            return (IDouPlusService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.douplus.IDouPlusService
    public final boolean shouldShowDouPlusHelper(User user) {
        if (user != null && user.isWithDouplusEntry() && !ComplianceServiceProvider.teenModeService().isContentFilterOn()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.douplus.IDouPlusService
    public final boolean shouldShowDouShopEntry(User user) {
        if ((user == null || user.getWithEcpEntry() != 0) && !ComplianceServiceProvider.teenModeService().isContentFilterOn()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.douplus.IDouPlusService
    public final void openDouPlus(Context context) {
        Object obj;
        if (context == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        eventMapBuilderNewBuilder.appendParam("target_step", 2);
        eventMapBuilderNewBuilder.appendParam("dou_plus_medium", "more_setting_page");
        eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_type", 1);
        eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_level", 2);
        eventMapBuilderNewBuilder.appendParam("dou_plus_referer", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("dou_plus_order_type", "undefine");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_dou_plus", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.douplus.DouPlusServiceDefaultImpl", "com.ss.android.ugc.aweme.commercialize.douplus.DouPlusServiceDefaultImpl", "openDouPlus", "(Landroid/content/Context;)V", "0");
        Intent intent = new Intent();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Api.LIZIZ);
        sb.append("/falcon/douyin_falcon/dou_plus/order_list/?hide_status_bar=0&status_bar_style_type=0&hide_nav_bar=1&status_bar_color=ffffff&from=navigation_panel&loading_bgcolor=ffffff");
        String strRelease = StringBuilderCache.release(sb);
        Object obj2 = "";
        try {
            String stringValue = SettingsManager.getInstance().getStringValue("douplus_setting_entry_url", "");
            int length = stringValue.length();
            Object obj3 = stringValue;
            if (length == 0) {
                obj3 = "";
            }
            Result.m1866constructorimpl(obj3);
            obj = obj3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dou1.dou29", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (Result.m1869exceptionOrNullimpl(obj) == null) {
            obj2 = obj;
        }
        String str = (String) obj2;
        if (!str.isEmpty() && !AppContextManager.INSTANCE.isDouyinLite()) {
            strRelease = str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(EnterpriseServiceImpl.LJJJJLL().LJJJI(strRelease)).buildUpon();
        builderBuildUpon.appendQueryParameter("dou_plus_source", "douyin").appendQueryParameter("dou_plus_sub_source", "origin_entrance").appendQueryParameter("target_step", "2").appendQueryParameter("dou_plus_medium", "more_setting_page").appendQueryParameter("dou_plus_entrance_type", ProfileManager.VERSION).appendQueryParameter("dou_plus_entrance_level", "2").appendQueryParameter("dou_plus_referer", "personal_homepage").appendQueryParameter("dou_plus_order_type", "undefine");
        intent.setData(Uri.parse(builderBuildUpon.toString()));
        intent.putExtra("hide_nav_bar", true);
        intent.putExtra("hide_status_bar", false);
        intent.putExtra("status_bar_color", "FFFFFF");
        intent.putExtra("status_font_dark", true);
        intent.putExtra("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060005));
        AppBaseUtils.LIZJ(context, intent);
    }
}
