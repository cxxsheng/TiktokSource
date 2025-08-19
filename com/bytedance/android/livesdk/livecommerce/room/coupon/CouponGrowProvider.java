package com.bytedance.android.livesdk.livecommerce.room.coupon;

import O.O;
import X.C0OYD;
import X.C1902510zV0;
import X.C2345991Gle;
import X.CountDownTimerC2345941GlZ;
import X.InterfaceC1902420zUr;
import X.InterfaceC20722015w7;
import X.InterfaceC20722115w8;
import X.InterfaceC2346381GmH;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.CountDownTimer;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.dialog.ECEnterRoomCouponGrowDialog;
import com.bytedance.android.livesdk.livecommerce.dialog.ECExitRoomCouponGrowDialog;
import com.bytedance.android.livesdk.livecommerce.network.response.ECEnterRequestData;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.CoreRequests;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.room.coupon.CouponGrowProvider;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS25S1210000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class CouponGrowProvider {
    public static final CouponGrowProvider LJFF;
    public static final int LJI;
    public static final long LJII;
    public static final long LJIIIIZZ;
    public static final String LJIIIZ;
    public static final Map<String, Long> LJIIJ;
    public CountDownTimerC2345941GlZ LIZ;
    public final Map<String, InterfaceC2346381GmH> LIZIZ = new LinkedHashMap();
    public String LIZJ = "";
    public C2345991Gle LIZLLL;
    public JSONObject LJ;

    public final void LIZIZ() {
        CountDownTimerC2345941GlZ countDownTimerC2345941GlZ = this.LIZ;
        if (countDownTimerC2345941GlZ != null) {
            countDownTimerC2345941GlZ.cancel();
        }
        this.LIZ = null;
        this.LIZJ = "";
        this.LJ = null;
        LJI();
    }

    static {
        new Companion();
        LJFF = new CouponGrowProvider();
        LJI = 1;
        LJII = 604800000L;
        LJIIIIZZ = 1000L;
        LJIIIZ = "COUPON_";
        LJIIJ = new LinkedHashMap();
    }

    public final void LJI() {
        MutableLiveData<Boolean> appEnterBackgroundOb;
        try {
            C2345991Gle c2345991Gle = this.LIZLLL;
            if (c2345991Gle != null) {
                Companion.LIZ("rmob");
                IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                if (iAdapterService != null && (appEnterBackgroundOb = iAdapterService.getAppEnterBackgroundOb()) != null) {
                    appEnterBackgroundOb.removeObserver(c2345991Gle);
                }
                this.LIZLLL = null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.cou.cou12", "remappbaobs1", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
        }
    }

    public static final class Companion {
        public static void LIZ(String str) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("lqmt");
            if (str == null) {
                str = "";
            }
            eCLoggerTag.d(str);
        }

        public static long LIZIZ(String roomId) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Long l = (Long) ((LinkedHashMap) CouponGrowProvider.LJIIJ).get(roomId);
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue > CouponGrowProvider.LJII) {
                    jLongValue -= System.currentTimeMillis();
                }
                return jLongValue / CouponGrowProvider.LJIIIIZZ;
            }
            return 0L;
        }

        public static JSONObject LIZJ(JSONObject jSONObject) {
            JSONArray jSONArrayOptJSONArray;
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("incr_coupon")) != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject, "interaction_type") == 1) {
                        return jSONObjectOptJSONObject;
                    }
                }
            }
            return null;
        }

        public static boolean LIZLLL(String str) {
            if (str != null) {
                try {
                    if (str.length() > 0) {
                        ECSPService eCSPService = ECSPService.INSTANCE;
                        new StringBuilder();
                        return eCSPService.getBoolean(O.C(CouponGrowProvider.LJIIIZ, str), false);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.cou.cou4", "gcou1tok", "java/lang/Throwable", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(th);
                }
            }
            return false;
        }

        public static boolean LJ(JSONObject jSONObject) {
            if (jSONObject != null) {
                try {
                    int iOptInt = jSONObject.optInt("activity_type");
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("incr_coupon");
                    if (jSONArrayOptJSONArray == null || iOptInt != CouponGrowProvider.LJI) {
                        return false;
                    }
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (Intrinsics.areEqual(jSONObjectOptJSONObject.get("interaction_type"), (Object) 1) && jSONObjectOptJSONObject.optLong("task_time") > 0 && jSONObjectOptJSONObject.optLong("value") > 0) {
                            return true;
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.cou.cou4", "hagro3cou1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return false;
        }

        public static void LJIIJ(Context context, String roomId, PromotionListController listController) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(listController, "listController");
            try {
                if (Intrinsics.areEqual(ControllerCenter.LIZLLL(null, null).LJJJJJL(), roomId)) {
                    ControllerCenter.LJIIIIZZ(roomId, listController.LJJIIZI()).LLJLILLLLZIIL(context, "live_list_channel", new IOpenPromotionListParams() { // from class: X.1Gmx
                        @Override // com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams
                        public final String entryName() {
                            return "live_list_channel";
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams
                        public final String getCouponId() {
                            return null;
                        }
                    }, null, false, null, null, null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.cou.cou4", "spro11lifr", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }

        public static void LJFF(final Context context, final JSONObject ecomLiveParam, final String roomId, final boolean z, final PromotionListController listController) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(ecomLiveParam, "ecomLiveParam");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(listController, "listController");
            if (ControllerCenter.LIZLLL(null, null).LJJJZ()) {
                LJI(context, ecomLiveParam, roomId, true, new ALambdaS25S1210000_51(z, context, roomId, listController, 0));
            } else {
                if (!(context instanceof Activity)) {
                    return;
                }
                ECUserService.INSTANCE.showLogin((Activity) context, "live_detail", "livesdk_click_product", new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.coupon.CouponGrowProvider$Companion$processApplyCoupon$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        Context context2 = context;
                        JSONObject jSONObject = ecomLiveParam;
                        String str = roomId;
                        CouponGrowProvider.Companion.LJI(context2, jSONObject, str, true, new ALambdaS25S1210000_51(z, context2, str, listController, 1));
                        return Unit.INSTANCE;
                    }
                }, AFLambdaS349S0000000_51.get$arr$(34));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object, java.lang.String] */
        public static void LJI(Context context, JSONObject jSONObject, String roomId, boolean z, final Function0 function0) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            if (jSONObject != null) {
                try {
                    String strOptString = jSONObject.optString("host");
                    LinkedHashMap linkedHashMap = null;
                    if (!ECMegaUrlDataUtils.INSTANCE.isNotNullOrEmpty(strOptString) || strOptString == null) {
                        strOptString = C0OYD.LIZ;
                    }
                    String strOptString2 = jSONObject.optString("api");
                    if (strOptString2 == null) {
                        return;
                    }
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "";
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                    if (jSONObjectOptJSONObject != null) {
                        ?? OptString = jSONObjectOptJSONObject.optString("token");
                        Intrinsics.checkNotNullExpressionValue(OptString, "optString(...)");
                        objectRef.element = OptString;
                        linkedHashMap = new LinkedHashMap();
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            linkedHashMap.put(next, jSONObjectOptJSONObject.optString(next));
                        }
                        if (z) {
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(1);
                            linkedHashMap.put("completed_interaction_type", jSONArray.toString());
                        }
                    }
                    if (LIZLLL((String) objectRef.element)) {
                        LIZ("aplyed..");
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://");
                    sb.append(strOptString);
                    sb.append(strOptString2);
                    CoreRequests.LIZLLL(StringBuilderCache.release(sb), roomId, linkedHashMap, new InterfaceC1902420zUr<C1902510zV0>() { // from class: X.1GlS
                        @Override // X.InterfaceC1902420zUr
                        public final void onError(Throwable th) {
                            ECHostUIService.INSTANCE.showToast(ECAppInfoService.INSTANCE.getApplicationContext(), "网络异常，券领取失败", false, false);
                            CouponGrowProvider.Companion.LIZ("ac-fail");
                        }

                        @Override // X.InterfaceC1902420zUr
                        public final void onSuccess(C1902510zV0 c1902510zV0) {
                            ECEnterRequestData eCEnterRequestDataLIZ;
                            String toast;
                            C1902510zV0 c1902510zV02 = c1902510zV0;
                            if (c1902510zV02 != null && (eCEnterRequestDataLIZ = c1902510zV02.LIZ()) != null && (toast = eCEnterRequestDataLIZ.getToast()) != null && ECMegaUrlDataUtils.INSTANCE.isNotNullOrEmpty(toast)) {
                                ECHostUIService.INSTANCE.showToast(ECAppInfoService.INSTANCE.getApplicationContext(), toast, false, false);
                            }
                            String str = objectRef.element;
                            if (str != null) {
                                try {
                                    if (str.length() > 0) {
                                        ECSPService eCSPService = ECSPService.INSTANCE;
                                        new StringBuilder();
                                        eCSPService.setBoolean(O.C(CouponGrowProvider.LJIIIZ, str), true);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.cou.cou4", "sacou1tok", "java/lang/Throwable", ProfileManager.VERSION);
                                    ECExceptionMonitor.ensureNotReachHere(th);
                                }
                            }
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                            CouponGrowProvider.Companion.LIZ("ac-succ");
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.cou.cou4", "rea1app1cou1", "java/lang/Throwable", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(th);
                }
            }
        }

        public static ECEnterRoomCouponGrowDialog LJIIIIZZ(final Context context, boolean z, Map ecomParams, final String roomId, boolean z2, final PromotionListController listController) {
            JSONObject jSONObjectOptJSONObject;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(ecomParams, "ecomParams");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(listController, "listController");
            LIZ("enst");
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("en-");
                sb.append(z);
                LIZ(StringBuilderCache.release(sb));
                return null;
            }
            if (!z2) {
                LIZ("ennofir");
                return null;
            }
            if (!ControllerCenter.LIZLLL(null, null).LJJJZ()) {
                LIZ("enunaut");
                return null;
            }
            final JSONObject jSONObjectOrNull = ECMegaUrlDataUtils.INSTANCE.toJSONObjectOrNull((String) ecomParams.get("enter_request"));
            if (!LJ(jSONObjectOrNull)) {
                LIZ("ennogro");
                return null;
            }
            LIZ("enprepup..");
            if (jSONObjectOrNull == null || (jSONObjectOptJSONObject = jSONObjectOrNull.optJSONObject("params")) == null) {
                return null;
            }
            if (LIZLLL(jSONObjectOptJSONObject.optString("token"))) {
                LIZ("enaplyed");
                return null;
            }
            final ECEnterRoomCouponGrowDialog eCEnterRoomCouponGrowDialogCreateDialog = ECEnterRoomCouponGrowDialog.createDialog(context);
            if (eCEnterRoomCouponGrowDialogCreateDialog != null) {
                eCEnterRoomCouponGrowDialogCreateDialog.setCouponInfo(jSONObjectOrNull);
                eCEnterRoomCouponGrowDialogCreateDialog.setEcCouponGrowClickListener(new InterfaceC20722115w8() { // from class: X.1GlT
                    @Override // X.InterfaceC20722115w8
                    public final void LIZ() {
                        C0OJU c0oju = new C0OJU("livesdk_coupon_expansion_task_click");
                        HashMap map = new HashMap();
                        map.put("button_type", "reject");
                        c0oju.LJIIJ(map);
                        c0oju.LJII();
                        CouponGrowProvider.Companion.LJI(context, jSONObjectOrNull, roomId, false, null);
                        eCEnterRoomCouponGrowDialogCreateDialog.closeDialog();
                    }

                    @Override // X.InterfaceC20722115w8
                    public final void LIZIZ(long j) {
                        CouponGrowProvider.Companion.LIZ("entogro");
                        C0OJU c0oju = new C0OJU("livesdk_coupon_expansion_task_click");
                        HashMap map = new HashMap();
                        map.put("button_type", "accept");
                        c0oju.LJIIJ(map);
                        c0oju.LJII();
                        CouponGrowProvider couponGrowProvider = CouponGrowProvider.LJFF;
                        Context context2 = context;
                        JSONObject ecomLiveParam = jSONObjectOrNull;
                        String roomId2 = roomId;
                        PromotionListController listController2 = listController;
                        couponGrowProvider.getClass();
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(ecomLiveParam, "ecomLiveParam");
                        Intrinsics.checkNotNullParameter(roomId2, "roomId");
                        Intrinsics.checkNotNullParameter(listController2, "listController");
                        if (j > 0) {
                            couponGrowProvider.LIZJ = roomId2;
                            long j2 = j * CouponGrowProvider.LJIIIIZZ;
                            CouponGrowProvider.LJIIJ.put(roomId2, Long.valueOf(System.currentTimeMillis() + j2));
                            couponGrowProvider.LJ = ecomLiveParam;
                            couponGrowProvider.LIZJ(context2, ecomLiveParam, roomId2, j2, listController2);
                            couponGrowProvider.LIZ(context2, roomId2, ecomLiveParam, listController2);
                        }
                        ECHostUIService.INSTANCE.showToast(context, "已接受券膨胀任务，计时开始～", false, false);
                        eCEnterRoomCouponGrowDialogCreateDialog.closeDialog();
                    }
                });
                GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(eCEnterRoomCouponGrowDialogCreateDialog, new DialogInterface.OnCancelListener() { // from class: X.1Glc
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        C0OJU c0oju = new C0OJU("livesdk_coupon_expansion_task_click");
                        HashMap map = new HashMap();
                        map.put("button_type", "cancel");
                        c0oju.LJIIJ(map);
                        c0oju.LJII();
                    }
                });
                if (eCEnterRoomCouponGrowDialogCreateDialog != null) {
                    eCEnterRoomCouponGrowDialogCreateDialog.setCanceledOnTouchOutside(true);
                    eCEnterRoomCouponGrowDialogCreateDialog.setCancelable(true);
                }
            }
            UtilityKotlinExtentionsKt.LJI(1000L, new ALambdaS882S0100000_51(eCEnterRoomCouponGrowDialogCreateDialog, 131), 2);
            return eCEnterRoomCouponGrowDialogCreateDialog;
        }

        public static ECExitRoomCouponGrowDialog LJIIIZ(final Context context, boolean z, Map ecomParams, final String roomId, final PromotionListController listController, final Runnable runnable) {
            JSONObject jSONObjectOptJSONObject;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(ecomParams, "ecomParams");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(listController, "listController");
            LIZ("etst");
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("et-");
                sb.append(z);
                LIZ(StringBuilderCache.release(sb));
                return null;
            }
            if (LIZIZ(roomId) <= 0) {
                LIZ("et0");
                return null;
            }
            final JSONObject jSONObjectOrNull = ECMegaUrlDataUtils.INSTANCE.toJSONObjectOrNull((String) ecomParams.get("enter_request"));
            if (jSONObjectOrNull == null) {
                jSONObjectOrNull = CouponGrowProvider.LJFF.LIZLLL(roomId);
            }
            if (!LJ(jSONObjectOrNull)) {
                LIZ("etnogro");
                return null;
            }
            LIZ("etprepup");
            if (jSONObjectOrNull == null || (jSONObjectOptJSONObject = jSONObjectOrNull.optJSONObject("params")) == null) {
                return null;
            }
            if (LIZLLL(jSONObjectOptJSONObject.optString("token"))) {
                LIZ("etaplyed");
                return null;
            }
            final ECExitRoomCouponGrowDialog eCExitRoomCouponGrowDialogCreateDialog = ECExitRoomCouponGrowDialog.createDialog(context);
            if (eCExitRoomCouponGrowDialogCreateDialog != null) {
                eCExitRoomCouponGrowDialogCreateDialog.setCouponInfo(roomId, jSONObjectOrNull);
                eCExitRoomCouponGrowDialogCreateDialog.setEcCouponGrowClickListener(new InterfaceC20722015w7() { // from class: X.1GlU
                    @Override // X.InterfaceC20722015w7
                    public final void LIZ() {
                        C0OJU c0oju = new C0OJU("livesdk_chest_keep_popup_coupon_click");
                        HashMap map = new HashMap();
                        map.put("button_type", "keep");
                        c0oju.LJIIJ(map);
                        c0oju.LJII();
                        eCExitRoomCouponGrowDialogCreateDialog.closeDialog();
                    }

                    @Override // X.InterfaceC20722015w7
                    public final void LIZIZ() {
                        C0OJU c0oju = new C0OJU("livesdk_chest_keep_popup_coupon_click");
                        HashMap map = new HashMap();
                        map.put("button_type", "use");
                        c0oju.LJIIJ(map);
                        c0oju.LJII();
                        eCExitRoomCouponGrowDialogCreateDialog.closeDialog();
                        CouponGrowProvider.Companion.LJFF(context, jSONObjectOrNull, roomId, true, listController);
                    }

                    @Override // X.InterfaceC20722015w7
                    public final void onDismiss() {
                        try {
                            if (ControllerCenter.LIZLLL(null, null).LJJJZ()) {
                                CouponGrowProvider.Companion.LJI(context, jSONObjectOrNull, roomId, true, null);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.cou.CouponGrowProvider$Companion$showExitRoomCouponExpandDialog$1$1", "odis", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }

                    @Override // X.InterfaceC20722015w7
                    public final void onExitRoom() {
                        C0OJU c0oju = new C0OJU("livesdk_chest_keep_popup_coupon_click");
                        HashMap map = new HashMap();
                        map.put("button_type", "sign_out");
                        c0oju.LJIIJ(map);
                        c0oju.LJII();
                        eCExitRoomCouponGrowDialogCreateDialog.closeDialog();
                        Runnable runnable2 = runnable;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }
                });
                if (eCExitRoomCouponGrowDialogCreateDialog != null) {
                    eCExitRoomCouponGrowDialogCreateDialog.setCanceledOnTouchOutside(true);
                    eCExitRoomCouponGrowDialogCreateDialog.setCancelable(true);
                    GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(eCExitRoomCouponGrowDialogCreateDialog, new DialogInterface.OnCancelListener() { // from class: X.1Gld
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            C0OJU c0oju = new C0OJU("livesdk_chest_keep_popup_coupon_click");
                            HashMap map = new HashMap();
                            map.put("button_type", "cancel");
                            c0oju.LJIIJ(map);
                            c0oju.LJII();
                        }
                    });
                }
            }
            UtilityKotlinExtentionsKt.LJI(0L, new ALambdaS882S0100000_51(eCExitRoomCouponGrowDialogCreateDialog, 132), 3);
            return eCExitRoomCouponGrowDialogCreateDialog;
        }
    }

    public final JSONObject LIZLLL(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (this.LIZJ.length() > 0 && Intrinsics.areEqual(this.LIZJ, roomId)) {
            return this.LJ;
        }
        return null;
    }

    public final void LJFF(String roomId, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Map<String, Long> map = LJIIJ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Long l = (Long) linkedHashMap.get(roomId);
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue < LJII) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis > jLongValue) {
                map.remove(roomId);
            } else {
                map.put(roomId, Long.valueOf(jLongValue - jCurrentTimeMillis));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("et: ");
            sb.append(linkedHashMap.get(roomId));
            Companion.LIZ(StringBuilderCache.release(sb));
            if (this.LIZJ.length() > 0 && Intrinsics.areEqual(this.LIZJ, roomId)) {
                CountDownTimerC2345941GlZ countDownTimerC2345941GlZ = this.LIZ;
                if (countDownTimerC2345941GlZ != null) {
                    countDownTimerC2345941GlZ.cancel();
                }
                this.LIZ = null;
                if (z) {
                    LJI();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.1Gle] */
    public final void LIZ(final Context context, final String str, final JSONObject jSONObject, final PromotionListController promotionListController) {
        MutableLiveData<Boolean> appEnterBackgroundOb;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            appEnterBackgroundOb = iAdapterService.getAppEnterBackgroundOb();
        } else {
            appEnterBackgroundOb = null;
        }
        LJI();
        this.LIZLLL = new Observer() { // from class: X.1Gle
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    CouponGrowProvider couponGrowProvider = this.a;
                    String str2 = str;
                    Context context2 = context;
                    JSONObject jSONObject2 = jSONObject;
                    PromotionListController promotionListController2 = promotionListController;
                    if (bool.booleanValue()) {
                        CouponGrowProvider.Companion.LIZ("bgd");
                        couponGrowProvider.LJFF(str2, false);
                    } else {
                        CouponGrowProvider.Companion.LIZ("fgd");
                        couponGrowProvider.LJ(context2, jSONObject2, str2, false, promotionListController2);
                    }
                }
            }
        };
        Companion.LIZ("adob");
        if (appEnterBackgroundOb != null) {
            C2345991Gle c2345991Gle = this.LIZLLL;
            Intrinsics.checkNotNull(c2345991Gle, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<kotlin.Boolean>");
            appEnterBackgroundOb.observeForever(c2345991Gle);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1GlZ, android.os.CountDownTimer, java.lang.Object] */
    public final void LIZJ(final Context context, final JSONObject jSONObject, final String str, final long j, final PromotionListController promotionListController) {
        CountDownTimerC2345941GlZ countDownTimerC2345941GlZ = this.LIZ;
        if (countDownTimerC2345941GlZ != null) {
            countDownTimerC2345941GlZ.cancel();
        }
        final long j2 = LJIIIIZZ;
        ?? r0 = new CountDownTimer(j, j2) { // from class: X.1GlZ
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ() {
                CouponGrowProvider.Companion.LIZ("fin");
                if (!this.LIZIZ.containsKey(str)) {
                    CouponGrowProvider.Companion.LJFF(context, jSONObject, str, false, promotionListController);
                } else {
                    InterfaceC2346381GmH interfaceC2346381GmH = (InterfaceC2346381GmH) ((LinkedHashMap) this.LIZIZ).get(str);
                    if (interfaceC2346381GmH != null) {
                        interfaceC2346381GmH.onFinish();
                    }
                    this.LIZIZ.remove(str);
                }
                CouponGrowProvider.LJIIJ.remove(str);
                this.LIZIZ();
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j3) {
                long j4 = j3 / CouponGrowProvider.LJIIIIZZ;
                InterfaceC2346381GmH interfaceC2346381GmH = (InterfaceC2346381GmH) ((LinkedHashMap) this.LIZIZ).get(str);
                if (interfaceC2346381GmH != null) {
                    interfaceC2346381GmH.onTick(j4);
                }
            }
        };
        this.LIZ = r0;
        CallbackContextCarrier.captureAndSet(r0);
        r0.start();
    }

    public final void LJ(Context context, JSONObject jSONObject, String roomId, boolean z, PromotionListController listController) {
        JSONObject jSONObjectLIZLLL = jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(listController, "listController");
        Map<String, Long> map = LJIIJ;
        Long l = (Long) ((LinkedHashMap) map).get(roomId);
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue > LJII) {
                jLongValue -= System.currentTimeMillis();
            } else {
                map.put(roomId, Long.valueOf(System.currentTimeMillis() + jLongValue));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("en-");
            sb.append(jLongValue);
            Companion.LIZ(StringBuilderCache.release(sb));
            if (jSONObjectLIZLLL == null) {
                jSONObjectLIZLLL = LIZLLL(roomId);
            }
            if (this.LIZJ.length() > 0 && Intrinsics.areEqual(this.LIZJ, roomId) && jSONObjectLIZLLL != null && jLongValue > 0) {
                LIZJ(context, jSONObjectLIZLLL, roomId, jLongValue, listController);
                if (z) {
                    LIZ(context, roomId, jSONObjectLIZLLL, listController);
                }
            }
        }
    }
}
