package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import O.O;
import X.C028P;
import X.C1009520cGh;
import X.C987290bgq;
import X.C997300bwz;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class BaseNearbyBottomDialogKt {
    public static final Uri LIZ(Uri uri, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("page_type", "fresh_view");
        C028P.LIZ(uri, "life_homepage_fresh_type", new ALambdaS548S0200000_23(builderBuildUpon, pageType, 5));
        Uri uriBuild = builderBuildUpon.build();
        if (pageType == NearbyPageType.TAB_GROUP_BUY) {
            Intrinsics.checkNotNull(uriBuild);
            return C028P.LIZIZ(uriBuild, C987290bgq.LIZ(pageType));
        }
        Intrinsics.checkNotNull(uriBuild);
        return uriBuild;
    }

    public static final String LIZJ(NearbyPageType pageType, String str) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (C1009520cGh.LIZ(str)) {
            try {
                Uri uri = Uri.parse(str);
                if (uri != null) {
                    return LIZIZ(uri, pageType).toString();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.bas48", "apcomtrapar", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("BaseNearbyBottomDialog", O.C("appendCommonTrackParam string param fail ", e.getMessage()));
            }
        }
        return str;
    }

    public static final Uri LIZIZ(Uri uri, NearbyPageType pageType) {
        String queryParameter;
        boolean z;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        try {
            queryParameter = uri.getQueryParameter("common_track_params");
            if (queryParameter == null || queryParameter.length() == 0) {
                z = true;
            } else {
                z = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.bas48", "apcomtrapar", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("BaseNearbyBottomDialog", O.C("appendCommonTrackParam fail for ", e.getMessage()));
        }
        if (z) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("life_homepage_fresh_type", C997300bwz.LIZIZ(pageType));
            Uri uriBuild = uri.buildUpon().appendQueryParameter("common_track_params", jsonObject.toString()).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            return uriBuild;
        }
        JsonElement jsonElement = new JsonParser().parse(queryParameter);
        if (jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (!asJsonObject.has("life_homepage_fresh_type")) {
                asJsonObject.addProperty("life_homepage_fresh_type", C997300bwz.LIZIZ(pageType));
            }
            Uri uriBuild2 = SchemaUtilsKt.removeQueryParameterSafely(uri, "common_track_params").buildUpon().appendQueryParameter("common_track_params", asJsonObject.toString()).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild2, "build(...)");
            return uriBuild2;
        }
        return uri;
    }

    public static final void LJ(Context context, String colorStr, ImageView imageView) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colorStr, "colorStr");
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084a12);
        if (drawable != null) {
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(colorStr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.bas48", "fil1vcol", "java/lang/Exception", ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, mode));
            imageView.setImageDrawable(drawable);
            return;
        }
        imageView.setImageResource(R.drawable.__res_0x7f084a12);
    }

    public static final Uri LIZLLL(Uri uri, Map<String, String> map, NearbyPageType pageType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Uri uriLIZ = LIZ(uri, pageType);
        Uri.Builder builderBuildUpon = uriLIZ.buildUpon();
        builderBuildUpon.appendQueryParameter("hide_back_button", ProfileManager.VERSION);
        builderBuildUpon.appendQueryParameter("service_icon_style", ProfileManager.VERSION);
        builderBuildUpon.appendQueryParameter("remove_safe_area", ProfileManager.VERSION);
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        C028P.LIZ(uriLIZ, "hide_loading", new ALambdaS854S0100000_23(builderBuildUpon, 65));
        if (z2) {
            builderBuildUpon.appendQueryParameter("life_mall_full_half_window_config", ProfileManager.VERSION);
        }
        Uri uriBuild = builderBuildUpon.build();
        if (z) {
            Intrinsics.checkNotNull(uriBuild);
            return LIZIZ(uriBuild, pageType);
        }
        Intrinsics.checkNotNull(uriBuild);
        return uriBuild;
    }
}
