package com.bytedance.android.ug.expore.widget.desktopguide;

import X.AbstractC1113390eyE;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class DesktopIconPlayletCenterAction extends AbstractC1113390eyE {
    public static final DesktopIconPlayletCenterAction g = new DesktopIconPlayletCenterAction();
    public static final Function0<String> h = AFLambdaS297S0000000_1.get$arr$(36);
    public static final Function0<Integer> i = AFLambdaS297S0000000_1.get$arr$(37);

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER;
    }

    public final String LJJJ() throws JSONException {
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            String value = AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER.getValue();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("install_name", value);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            if (PlayletTabService.LJJIJIIJI().LJIJJLI()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://land_tab?tabid=homepage_playlet_stream&from=micro_end&extra_params=");
                sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aweme://playlet_center?previous_page=micro_end&install_name=");
            sb2.append(value);
            return StringBuilderCache.release(sb2);
        }
        return "aweme://feed";
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i2, Bundle bundle) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), i.invoke().intValue(), null);
        if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            DesktopIconPlayletCenterAction desktopIconPlayletCenterAction = g;
            String string = context.getString(R.string.__res_0x7f110018);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return AbstractC1113390eyE.LJJIL(desktopIconPlayletCenterAction, context, key, bitmap, string, i2, desktopIconPlayletCenterAction.LJJJ(), "", h.invoke(), null, null, CameraPositionConfigMaxFrameSize.DEFAULT);
        }
        PendingIntent pendingIntentLJIILLIIL = LJIILLIIL(i2, context, AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER, LJJJ(), "", "widget", h.invoke(), null);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0af6);
        remoteViews.setOnClickPendingIntent(R.id.root_view, pendingIntentLJIILLIIL);
        return remoteViews;
    }
}
