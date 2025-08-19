package com.ss.android.ugc.aweme.share.improve.action;

import X.C01Z8;
import X.C0M60;
import X.C21629519e6;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.feed.doushop.ILocalPromoteService;
import com.ss.android.ugc.aweme.ad.feed.localpromote.LocalPromoteImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LocalPromotionAction implements SheetAction {
    public static final String g = ChannelKey.localPromotion.getValue();
    public static final String h = "https://localads.chengzijianzhan.cn";
    public static final String i = "/lamp/aweme/midway";
    public final Activity a;
    public final Aweme b;
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        return R.drawable.__res_0x7f0859da;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f11543a;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f0859da;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return g;
    }

    public final void LIZ() {
        String secUid;
        User curUser = AccountProxyService.userService().getCurUser();
        String str = "";
        if (curUser == null || (secUid = curUser.getSecUid()) == null) {
            secUid = "";
        }
        String adLandingPageLocalPromotionPrefix = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAdLandingPageLocalPromotionPrefix();
        if (TextUtils.isEmpty(adLandingPageLocalPromotionPrefix)) {
            adLandingPageLocalPromotionPrefix = h;
        }
        if (LocalTest.get().enableBoe()) {
            adLandingPageLocalPromotionPrefix = "https://local-ads.bytedance.net";
        } else if (LocalTest.get().enablePpe()) {
            adLandingPageLocalPromotionPrefix = "https://localads.chengzijianzhan.cn";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(adLandingPageLocalPromotionPrefix);
        sb.append(i);
        sb.append("?disable_bounces=1&should_full_screen=1&hide_nav_bar=1&is_entry=1");
        Uri.Builder builderBuildUpon = Uri.parse(StringBuilderCache.release(sb)).buildUpon();
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("type", UGCMonitor.TYPE_VIDEO);
        String aid = this.b.getAid();
        if (aid == null) {
            aid = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("itemid", aid);
        String secAuthorUid = this.b.getSecAuthorUid();
        if (secAuthorUid != null) {
            str = secAuthorUid;
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("createuserid", str).appendQueryParameter("userid", secUid).appendQueryParameter("from", UGCMonitor.TYPE_VIDEO).appendQueryParameter("utm_source", "benditui-origin-entrance").appendQueryParameter("utm_medium", "douyin").appendQueryParameter("utm_campaign", "benditui-video-share");
        if (this.f) {
            builderAppendQueryParameter3.appendQueryParameter("utm_term", "pop-breathe");
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Intent intent = new Intent();
        intent.setData(Uri.parse(string));
        intent.putExtra("hide_nav_bar", true);
        intent.putExtra("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f060005));
        if (TextUtils.equals("MX4 Pro", Build.MODEL)) {
            String BRAND = Build.BRAND;
            Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
            String lowerCase = BRAND.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (TextUtils.equals("meizu", lowerCase)) {
                intent.putExtra("is_adjust_pan", true);
                intent.putExtra("bundle_fix_webview", false);
            }
        }
        intent.putExtra("dou_plus_fail_monitor_url", string);
        intent.putExtra("status_font_dark", true);
        intent.putExtra("loading_bgcolor", "FFFFFF");
        AppBaseUtils.LIZJ(this.a, intent);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        ILocalPromoteService iLocalPromoteServiceLIZJ;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(this.a, this.c, "");
        } else {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocalPromoteService.class, false);
            if (serviceFromMap != null) {
                iLocalPromoteServiceLIZJ = (ILocalPromoteService) serviceFromMap;
            } else {
                iLocalPromoteServiceLIZJ = LocalPromoteImpl.LIZJ();
            }
            if (iLocalPromoteServiceLIZJ != null && iLocalPromoteServiceLIZJ.LIZ()) {
                iLocalPromoteServiceLIZJ.LIZIZ(this.b.getSecAuthorUid(), UGCMonitor.TYPE_VIDEO, this.b.getAid(), null, new ALambdaS908S0100000_24(this, 630));
            } else {
                LIZ();
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("local_ads_referer", this.c);
        eventMapBuilderNewBuilder.appendParam("local_ads_exposure_position", 1);
        eventMapBuilderNewBuilder.appendParam("local_ads_entrance_level", 2);
        eventMapBuilderNewBuilder.appendParam("local_ads_entrance_type", 1);
        eventMapBuilderNewBuilder.appendParam("local_ads_order_type", 2);
        eventMapBuilderNewBuilder.appendParam("local_ads_anchor_type", this.d);
        eventMapBuilderNewBuilder.appendParam("local_identity", this.e);
        eventMapBuilderNewBuilder.appendParam("basic_information", this.b.getAuthorUid() + '_' + this.b.getAid());
        if (this.f) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_breathing", str);
        eventMapBuilderNewBuilder.appendParam("share_position", sharePackage.getExtras().getInt("share_position", 0));
        eventMapBuilderNewBuilder.appendParam("original_position", sharePackage.getExtras().getInt("original_position", 0));
        eventMapBuilderNewBuilder.appendParam("is_move", Boolean.valueOf(sharePackage.getExtras().getBoolean("is_move", false)));
        eventMapBuilderNewBuilder.appendParam("entrance_type", "benditui-video-share");
        if (C21629519e6.LJJJJLL(this.b)) {
            str2 = "true";
        } else {
            str2 = "false";
        }
        eventMapBuilderNewBuilder.appendParam("is_own", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("local_ads_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.LocalPromotionAction", "com.ss.android.ugc.aweme.share.improve.action.LocalPromotionAction", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
    }

    public LocalPromotionAction(Activity activity, Aweme aweme, String enterFrom, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = activity;
        this.b = aweme;
        this.c = enterFrom;
        this.d = i2;
        this.e = i3;
        this.f = z;
    }
}
