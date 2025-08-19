package com.ss.android.ugc.aweme.teen.discovery.helper;

import X.C1295300jhd;
import X.C1305620jyH;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenDiscoveryUtilKt {
    public static final int LIZ = UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a95);
    public static final int LIZIZ = UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a98);
    public static final int LIZJ = UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a96);
    public static final int LIZLLL = UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a97);
    public static final int LJ = UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a99);
    public static final int LJFF = UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a9a);

    public static final void LIZIZ(Context context) {
        TeenSearchRequestParam teenSearchRequestParam = new TeenSearchRequestParam("", "", "", "", "", "");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//teen_mode_only/search");
        smartRouteBuildRoute.withParam("key_search_request_param", teenSearchRequestParam);
        smartRouteBuildRoute.withParam("mob_map", MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "explore")));
        smartRouteBuildRoute.open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "explore");
        eventMapBuilderNewBuilder.appendParam("group_id", "");
        eventMapBuilderNewBuilder.appendParam("author_id", "");
        eventMapBuilderNewBuilder.appendParam("is_teen_mode", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_search", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.discovery.helper.TeenDiscoveryUtilKt", "com.ss.android.ugc.aweme.teen.discovery.helper.TeenDiscoveryUtilKt", "jumpToSearch", "(Landroid/content/Context;)V", ProfileManager.VERSION);
    }

    public static final void LIZ(View leftGradientBg, View rightGradientBg) {
        Intrinsics.checkNotNullParameter(leftGradientBg, "leftGradientBg");
        Intrinsics.checkNotNullParameter(rightGradientBg, "rightGradientBg");
        if (C1295300jhd.LIZ()) {
            UiExtKt.LJ(leftGradientBg, AFLambdaS386S0000000_28.get$arr$(167));
            UiExtKt.LJ(rightGradientBg, AFLambdaS386S0000000_28.get$arr$(168));
        }
    }

    public static final void LIZJ(int i, Context context, DmtTextView dmtTextView, ImageView imageView) {
        int i2;
        int i3;
        if (dmtTextView != null) {
            dmtTextView.setText(C1305620jyH.LIZIZ.getAgeFormat(Integer.valueOf(R.string.__res_0x7f118837), null));
        }
        if (TeenModeServiceProxy.INSTANCE.isTerminalTeen()) {
            if (imageView != null) {
                imageView.setVisibility(4);
            }
        } else if (imageView != null) {
            if (i > 0) {
                i2 = R.drawable.__res_0x7f085d63;
            } else {
                i2 = R.drawable.__res_0x7f085d64;
            }
            imageView.setImageResource(i2);
        }
        if (context != null && dmtTextView != null) {
            if (i > 0) {
                i3 = R.color.TextSecondary;
            } else {
                i3 = R.color.__res_0x7f060180;
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i3));
        }
    }
}
