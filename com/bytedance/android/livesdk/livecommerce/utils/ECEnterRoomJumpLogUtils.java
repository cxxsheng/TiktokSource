package com.bytedance.android.livesdk.livecommerce.utils;

import X.C2214451Bey;
import X.C2214461Bez;
import X.C2214481Bf1;
import X.C622230OLy;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.sdk.helper.ECLocalServiceKt;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.ShoppingCart;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECEnterRoomJumpLogUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ(C2214461Bez c2214461Bez) {
        ECLocalServiceKt.runLocal(new ALambdaS845S0100000_14(c2214461Bez, 217));
    }

    public static View LIZ(String str) {
        boolean z = EntryController.T1;
        ShoppingCart shoppingCartLJJLIIJ = ControllerCenter.LJ(str, null).LJJLIIJ();
        if (shoppingCartLJJLIIJ == null) {
            return null;
        }
        return shoppingCartLJJLIIJ.getViewSafe();
    }

    public static void LIZLLL(String str) {
        if (str.length() == 0) {
            return;
        }
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = "LiveRoom";
        c2214451Bey.LIZIZ = "get_jump_schema";
        c2214451Bey.LIZJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", str));
        C2214461Bez c2214461BezLIZ = c2214451Bey.LIZ();
        C2214481Bf1.LIZ.getClass();
        C2214481Bf1.LIZ("EnterJump").LJ(4, c2214461BezLIZ);
        LJ(c2214461BezLIZ);
    }

    public static void LIZIZ(String str, String destination) {
        String pageId;
        Intrinsics.checkNotNullParameter(destination, "destination");
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = "LiveRoom";
        c2214451Bey.LIZIZ = "enter_room_jump_success";
        c2214451Bey.LIZJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("destination", destination));
        C2214461Bez c2214461BezLIZ = c2214451Bey.LIZ();
        C2214481Bf1.LIZ.getClass();
        C2214481Bf1.LIZ("EnterJump").LJ(4, c2214461BezLIZ);
        LJ(c2214461BezLIZ);
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD()) {
            C622230OLy c622230OLy = new C622230OLy("livesdk_schema_jump_success", BaseParamsKt.orEmpty(ControllerCenter.LIZLLL(str, null).LJJJIL()));
            c622230OLy.LIZJ("host", destination);
            View viewLIZ = LIZ(str);
            if (viewLIZ == null || (pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(viewLIZ))) == null) {
                pageId = "";
            }
            c622230OLy.LJIIIIZZ("c9398.d8575", pageId);
        }
    }

    public static void LIZJ(String path, String str, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = "LiveRoom";
        c2214451Bey.LIZIZ = "jump_request_result";
        c2214451Bey.LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path), TuplesKt.to("is_success", Boolean.valueOf(z)), TuplesKt.to("message", str));
        C2214461Bez c2214461BezLIZ = c2214451Bey.LIZ();
        C2214481Bf1.LIZ.getClass();
        C2214481Bf1.LIZ("EnterJump").LJ(4, c2214461BezLIZ);
        LJ(c2214461BezLIZ);
    }

    public static void LJFF(String str, String host, String failReason) {
        String pageId;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD()) {
            C622230OLy c622230OLy = new C622230OLy("livesdk_schema_jump_fail", BaseParamsKt.orEmpty(ControllerCenter.LIZLLL(str, null).LJJJIL()));
            c622230OLy.LIZJ("host", host);
            c622230OLy.LIZJ("fail_reason", failReason);
            View viewLIZ = LIZ(str);
            if (viewLIZ == null || (pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(viewLIZ))) == null) {
                pageId = "";
            }
            c622230OLy.LJIIIIZZ("c9398.d8575", pageId);
        }
    }

    public static void LJI(String str, String jumpSchema, String host, Map ecomParams) {
        String pageId;
        Intrinsics.checkNotNullParameter(ecomParams, "ecomParams");
        Intrinsics.checkNotNullParameter(jumpSchema, "jumpSchema");
        Intrinsics.checkNotNullParameter(host, "host");
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD()) {
            C622230OLy c622230OLy = new C622230OLy("livesdk_schema_jump_start", BaseParamsKt.orEmpty(ControllerCenter.LIZLLL(str, null).LJJJIL()));
            c622230OLy.LIZJ("ecom_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(BtmExtKt.buildJSONObject(ecomParams)));
            c622230OLy.LIZJ("jump_schema", jumpSchema);
            c622230OLy.LIZJ("host", host);
            View viewLIZ = LIZ(str);
            if (viewLIZ == null || (pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(viewLIZ))) == null) {
                pageId = "";
            }
            c622230OLy.LJIIIIZZ("c9398.d8575", pageId);
        }
    }
}
