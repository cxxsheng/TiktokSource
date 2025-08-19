package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation;

import X.C20584715Zy;
import X.C20585515a6;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.net.PhoneBody;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class OneReservationRoute extends BaseActionbarRoute {
    public static final C20585515a6 Companion = new Object() { // from class: X.15a6
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Activity activityLIZIZ;
        Integer numValueOf;
        boolean z;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OneReservationRoute, url = ");
        sb.append(url);
        IMLog.i(StringBuilderCache.release(sb));
        PhoneBody phoneBody = null;
        if (context != null) {
            activityLIZIZ = IMExtensionsKt.LIZIZ(context);
        } else {
            activityLIZIZ = null;
        }
        if (activityLIZIZ instanceof FragmentActivity) {
            String param = getParam("smsTitle");
            String param2 = getParam("sub_title");
            String param3 = getParam("number");
            String param4 = getParam("confirm_default");
            String param5 = getParam("confirm_ing");
            String param6 = getParam("peer_uid");
            String param7 = getParam("submit_key");
            boolean zAreEqual = Intrinsics.areEqual(getParam("not_default_phone"), ProfileManager.VERSION);
            boolean zAreEqual2 = Intrinsics.areEqual(getParam("show_panel"), ProfileManager.VERSION);
            String param8 = getParam("sms_source");
            if (param8 != null) {
                numValueOf = Integer.valueOf(Integer.parseInt(param8));
            } else {
                numValueOf = null;
            }
            boolean zAreEqual3 = Intrinsics.areEqual(getParam("auto_send"), ProfileManager.VERSION);
            String param9 = getParam("mobile_number");
            if (StringExtKt.isNotNullOrEmpty(param9)) {
                phoneBody = (PhoneBody) GsonUtil.fromJson(param9, PhoneBody.class);
            }
            if (param3 == null) {
                if (zAreEqual) {
                    param3 = "";
                } else {
                    param3 = PlatformAbility.LIZIZ.getAccount().getCurUser().getBindPhone();
                }
            }
            if (!zAreEqual2 && !TextUtils.isEmpty(param3)) {
                z = false;
            } else {
                z = true;
            }
            String param10 = getParam("card_need_res_params");
            C20584715Zy c20584715Zy = OneReservationDialog.Companion;
            ReservationUIState reservationUIState = new ReservationUIState(param, param2, param3, param4, param5);
            ReservationDataState reservationDataState = new ReservationDataState(param6, param7, numValueOf, zAreEqual3, phoneBody, param10);
            c20584715Zy.getClass();
            OneReservationDialog oneReservationDialogLIZ = C20584715Zy.LIZ(z, url, reservationUIState, reservationDataState);
            FragmentManager supportFragmentManager = ((FragmentActivity) activityLIZIZ).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            oneReservationDialogLIZ.show(supportFragmentManager, "OneReservationDialog");
        }
        return Boolean.TRUE;
    }
}
