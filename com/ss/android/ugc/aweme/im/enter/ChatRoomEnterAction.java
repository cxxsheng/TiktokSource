package com.ss.android.ugc.aweme.im.enter;

import X.C0LKR;
import X.C1727680ux1;
import X.C1835810xlQ;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class ChatRoomEnterAction implements IRouteAction {
    public static final C1727680ux1 Companion = new C1727680ux1();
    public static final String TYPE = "type";
    public static final String VERSION = "version";

    @JvmStatic
    public static final void officiallyRealStartChatV2(Context context, EnterChatParamsV2 enterChatParamsV2, Function1<? super C1835810xlQ, Unit> function1) {
        Companion.getClass();
        C1727680ux1.LIZJ(context, enterChatParamsV2, function1);
    }

    @JvmStatic
    public static final void routerOpenChat(Context context, Bundle bundle, long j) {
        Companion.getClass();
        C1727680ux1.LIZLLL(context, bundle, j);
    }

    @JvmStatic
    public static final EnterChatParamsV2 convertV2(Uri uri) {
        Integer intOrNull;
        int iIntValue;
        Integer intOrNull2;
        Companion.getClass();
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("type");
        if (queryParameter != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null) {
            int iIntValue2 = intOrNull.intValue();
            String queryParameter2 = uri.getQueryParameter("uid");
            String queryParameter3 = uri.getQueryParameter("secuid");
            String queryParameter4 = uri.getQueryParameter("cid");
            String queryParameter5 = uri.getQueryParameter("enter_from");
            String queryParameter6 = uri.getQueryParameter(MiPushMessage.KEY_EXTRA);
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            boolean zAreEqual = Intrinsics.areEqual(uri.getQueryParameter("need_float_mode"), ProfileManager.VERSION);
            String queryParameter7 = uri.getQueryParameter("float_page_height");
            if (queryParameter7 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter7)) != null) {
                iIntValue = intOrNull2.intValue();
            } else {
                iIntValue = -1;
            }
            C1727680ux1.LIZIZ(businessExtra, zAreEqual, iIntValue, Intrinsics.areEqual(uri.getQueryParameter("auto_full_mode_on_input"), ProfileManager.VERSION), Intrinsics.areEqual(uri.getQueryParameter("need_show_ad_report_btn"), ProfileManager.VERSION), -1, queryParameter6, null);
            C1727680ux1.LIZ(businessExtra, queryParameter6);
            C0LKR c0lkr = new C0LKR(iIntValue2);
            c0lkr.LIZIZ = queryParameter2;
            c0lkr.LIZJ = queryParameter3;
            c0lkr.LIZLLL = queryParameter4;
            c0lkr.LJI = queryParameter5;
            c0lkr.LJIIIIZZ = businessExtra;
            return c0lkr.LIZ();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010f  */
    @Override // com.bytedance.router.route.IRouteAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object open(android.content.Context r28, java.lang.String r29, android.os.Bundle r30) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.enter.ChatRoomEnterAction.open(android.content.Context, java.lang.String, android.os.Bundle):java.lang.Object");
    }
}
