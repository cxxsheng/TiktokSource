package com.ss.android.ugc.aweme.live.widget;

import X.C015V;
import X.C1117860f5R;
import X.C464450I3c;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.UriUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LiveAppWidgetJumpHelper {
    public static final Function0<String> LIZ = AFLambdaS314S0000000_16.get$arr$(236);

    public static String LJIIJJI(boolean z) {
        return z ? "live_widget_small" : "live_widget_medium";
    }

    public static Intent LJI() {
        Uri uriBuild = Uri.parse("sslocal://land_tab").buildUpon().appendQueryParameter("tabid", "homepage_tablive").appendQueryParameter("is_from_widget", "true").appendQueryParameter("widget_type", LJIIJJI(true)).appendQueryParameter("enter_from", "live_widget").build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        String string = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return LIZ(string);
    }

    public static Uri LJIIIIZZ(boolean z) {
        Uri uriBuild = Uri.parse("sslocal://feed").buildUpon().appendQueryParameter("is_from_widget", "true").appendQueryParameter("click_target", "webcast_feed").appendQueryParameter("widget_type", LJIIJJI(z)).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static Intent LIZ(String str) {
        String strReplace$default = str;
        String strLJIIJJI = LJIIJJI(true);
        if (!StringUtils.isEmpty(strReplace$default)) {
            try {
                String scheme = Uri.parse(strReplace$default).getScheme();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("snssdk");
                sb.append(AppContextManager.INSTANCE.getAppId());
                String strRelease = StringBuilderCache.release(sb);
                if (Intrinsics.areEqual("sslocal", scheme)) {
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, scheme, strRelease, false, 4, (Object) null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.w.liv650", "trcon1sch", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(strReplace$default).buildUpon().appendQueryParameter("enter_from_merge", "live_widget").appendQueryParameter("enter_method", "live_cover").appendQueryParameter("launch_mode", "desktop_widget");
        C464450I3c c464450I3c = C464450I3c.LIZ;
        String strInvoke = LIZ.invoke();
        AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(strLJIIJJI);
        c464450I3c.getClass();
        Uri uriBuild = builderAppendQueryParameter.appendQueryParameter("gd_label", C464450I3c.LJ(appWidgetKeyLIZIZ, "", strInvoke)).build();
        Intent intent = new Intent();
        intent.setData(uriBuild);
        return intent;
    }

    public static Uri LJIIJ(String str, boolean z) {
        Uri uriBuild = Uri.parse("sslocal://user/profile/").buildUpon().appendQueryParameter("is_from_widget", "true").appendQueryParameter("click_target", "user_profile").appendQueryParameter("widget_type", LJIIJJI(z)).appendQueryParameter("sec_user_id", str).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static Uri LJFF(FeedItem data, boolean z) {
        String string;
        User owner;
        String idString;
        Uri.Builder builderBuildUpon = Uri.parse("sslocal://webcast_room").buildUpon();
        Intrinsics.checkNotNullParameter(data, "data");
        Room room = data.getRoom();
        String str = "";
        if (room == null || (string = Long.valueOf(room.getId()).toString()) == null) {
            string = "";
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("room_id", string);
        Room room2 = data.getRoom();
        if (room2 != null && (owner = room2.getOwner()) != null && (idString = owner.getIdString()) != null) {
            str = idString;
        }
        Uri uriBuild = builderAppendQueryParameter.appendQueryParameter("anchor_id", str).appendQueryParameter("is_from_widget", "true").appendQueryParameter("click_target", "webcast_room").appendQueryParameter("widget_type", LJIIJJI(z)).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static PendingIntent LJII(int i, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJIIJJI = LJIIJJI(z);
        String string = LJIIIIZZ(z).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return LIZIZ(context, i, string, strLJIIJJI);
    }

    public static PendingIntent LIZLLL(int i, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJIIJJI = LJIIJJI(z);
        Uri uriBuild = Uri.parse("sslocal://webcast_room_draw").buildUpon().appendQueryParameter("is_from_widget", "true").appendQueryParameter("click_target", "webcast_feed").appendQueryParameter("widget_type", LJIIJJI(z)).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        String string = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return LIZIZ(context, i, string, strLJIIJJI);
    }

    public static PendingIntent LJIIIZ(Context context, int i, boolean z, String secUserId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        String strLJIIJJI = LJIIJJI(z);
        String string = LJIIJ(secUserId, z).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return LIZIZ(context, i, string, strLJIIJJI);
    }

    public static PendingIntent LIZIZ(Context context, int i, String schema, String widgetType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setComponent(new ComponentName(context.getPackageName(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class().getName()));
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        builderBuildUpon.appendQueryParameter("enter_from_merge", "live_widget");
        builderBuildUpon.appendQueryParameter("enter_method", "live_cover");
        C464450I3c c464450I3c = C464450I3c.LIZ;
        String strInvoke = LIZ.invoke();
        AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(widgetType);
        c464450I3c.getClass();
        builderBuildUpon.appendQueryParameter("gd_label", C464450I3c.LJ(appWidgetKeyLIZIZ, schema, strInvoke));
        builderBuildUpon.appendQueryParameter("launch_mode", "desktop_widget");
        builderBuildUpon.appendQueryParameter("is_from_widget", "true");
        intent.setData(builderBuildUpon.build());
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, i, intent, 335544320);
        Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity, "getActivity(...)");
        return pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity;
    }

    public static PendingIntent LJ(Context context, int i, FeedItem data, boolean z, boolean z2, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        String strLJIIJJI = LJIIJJI(z);
        Uri.Builder builderBuildUpon = LJFF(data, z).buildUpon();
        if (C015V.LIZ()) {
            if (z2) {
                str2 = "live_take";
            } else {
                str2 = "live_detail";
            }
            builderBuildUpon.appendQueryParameter("widget_enter_type", str2);
        }
        if (ABManager.getInstance().getBooleanValue(true, "live_enable_dynamic_label", 31744, false)) {
            if (str == null) {
                str = "";
            }
            builderBuildUpon.appendQueryParameter("enter_component", str);
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return LIZIZ(context, i, string, strLJIIJJI);
    }

    public static PendingIntent LIZJ(Context context, int i, String schema, String buttonType, String guideTextTag, FeedItem data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(guideTextTag, "guideTextTag");
        Intrinsics.checkNotNullParameter(data, "data");
        String widgetType = LJIIJJI(false);
        Uri uriBuild = Uri.parse(schema).buildUpon().appendQueryParameter("anchor_id", AccountProxyService.userService().getCurUserId()).build();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(uriBuild.getQueryParameter("source_params")).put("widget_guide_text_tag", guideTextTag));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        Intrinsics.checkNotNull(uriBuild);
        String schema2 = String.valueOf(UriUtilKt.LIZ(uriBuild, "source_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        Intrinsics.checkNotNullParameter(schema2, "schema");
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setComponent(new ComponentName(context.getPackageName(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class().getName()));
        Uri.Builder builderBuildUpon = Uri.parse(schema2).buildUpon();
        builderBuildUpon.appendQueryParameter("enter_from_merge", "live_widget");
        builderBuildUpon.appendQueryParameter("enter_method", "live_cover");
        builderBuildUpon.appendQueryParameter("widget_type", widgetType);
        builderBuildUpon.appendQueryParameter("enter_from", widgetType);
        C464450I3c c464450I3c = C464450I3c.LIZ;
        String strInvoke = LIZ.invoke();
        AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(widgetType);
        c464450I3c.getClass();
        builderBuildUpon.appendQueryParameter("gd_label", C464450I3c.LJ(appWidgetKeyLIZIZ, schema2, strInvoke));
        builderBuildUpon.appendQueryParameter("launch_mode", "desktop_widget");
        builderBuildUpon.appendQueryParameter("is_from_widget", "true");
        builderBuildUpon.appendQueryParameter("need_live_track", "true");
        builderBuildUpon.appendQueryParameter("install_name", "live_widget_medium");
        builderBuildUpon.appendQueryParameter("button_type", buttonType);
        builderBuildUpon.appendQueryParameter("guide_text_tag", guideTextTag);
        intent.setData(builderBuildUpon.build());
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, i, intent, 67108864);
        Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity, "getActivity(...)");
        return pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity;
    }
}
