package com.ss.android.ugc.aweme.miniluna.vip;

import X.C102S;
import X.C1AVK;
import X.C21288818Ct;
import X.C21289318Cy;
import X.C2191661AjJ;
import X.C2191671AjK;
import X.C2194031An8;
import X.C2194041An9;
import X.C2322521Fot;
import Y.AConsumerS133S0100000_46;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.abtest.bean.DisableMiniDiversion;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.miniluna.vip.ILunaVipPopupTrigger;
import com.ss.android.ugc.aweme.miniluna.vip.jsb.AppPurchaseOfferMethod$handle$observer$1;
import com.ss.android.ugc.aweme.miniluna.vip.network.LunaPayRepo;
import com.ss.android.ugc.aweme.miniluna.vip.network.bean.OrderInfoResponse;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS1S0600100_46;
import kotlin.jvm.internal.ALambdaS4S0500100_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class LunaPayService implements ILunaPayService {
    public static final String LIZ;
    public static volatile LunaPayService LIZIZ;

    public static LunaPayService LJII() {
        if (LIZIZ == null) {
            synchronized (LunaPayService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LunaPayService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.ILunaPayService
    public final boolean LJ() {
        return LunaCommercializationAB.LIZ();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagPay.");
        sb.append("LunaPayService");
        LIZ = StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.ILunaPayService
    public final void LIZ(ILunaVipPopupTrigger trigger, Map map) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (C2322521Fot.b == null) {
            Lazy<VipRefresher> lazy = VipRefresher.f;
            if (!C2191661AjJ.LIZ().LJIIIIZZ()) {
                trigger.ho(ILunaVipPopupTrigger.Type.SNACK_BAR, null, "audio_start", map);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.ILunaPayService
    public final void LIZLLL(Context context, Map eventContext) {
        String strLJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        C21288818Ct.LIZ.getClass();
        C21289318Cy c21289318CyLIZIZ = C21288818Ct.LIZIZ().LIZIZ();
        if (c21289318CyLIZIZ == null || (strLJ = c21289318CyLIZIZ.LJ()) == null) {
            strLJ = "aweme://lynxview?url=https%3A%2F%2Flf-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fluna_mini_qishui%2Fvip%2Ftemplate.js&hide_nav_bar=1&hide_status_bar=1&loading_bg_color=161823&container_bg_color=161823&should_full_screen=1&hide_loading=1&view_cache_key=vip&view_cache_time=10000";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Lazy<VipRefresher> lazy = VipRefresher.f;
        linkedHashMap.put("subscription", C2191661AjJ.LIZ().LJ());
        Lazy lazy2 = JSONUtil.LIZ;
        Lazy<UpsellInfoReresher> lazy3 = UpsellInfoReresher.c;
        linkedHashMap.put("upsells", JSONUtil.LIZJ(C2191671AjK.LIZ().b, ""));
        linkedHashMap.put("commerce_info", C2191661AjJ.LIZ().LIZLLL());
        linkedHashMap.put("eventParams", eventContext);
        linkedHashMap.put("disableMiniDiversion", Long.valueOf(DisableMiniDiversion.LIZ()));
        C1AVK c1avk = C1AVK.LIZ;
        Uri uri = Uri.parse(strLJ);
        HunterDynamicData hunterDynamicData = new HunterDynamicData(null, null, null, null, null, null, linkedHashMap, null, 959);
        c1avk.getClass();
        C1AVK.LIZ(uri, hunterDynamicData, null);
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.ILunaPayService
    public final void LIZIZ(ILunaVipPopupTrigger trigger, Map map) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (C2322521Fot.b == null) {
            Lazy<VipRefresher> lazy = VipRefresher.f;
            if (!C2191661AjJ.LIZ().LJIIIIZZ()) {
                long jLIZ = C102S.LIZ();
                long jLongValue = C2322521Fot.c;
                if (jLongValue == -1) {
                    Lazy lazy2 = MusicKVUtils.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("KEY_LAST_VIP_POPUP_TIME_");
                    sb.append(AccountProxyService.get().userService().getCurSecUserId());
                    jLongValue = ((Number) MusicKVUtils.LIZLLL(StringBuilderCache.release(sb), 0L)).longValue();
                    C2322521Fot.c = jLongValue;
                }
                if (jLIZ - jLongValue <= MiniLunaCommerceConfig.LIZ().LIZIZ().LIZIZ() * 60 * 1000) {
                    trigger.ho(ILunaVipPopupTrigger.Type.SNACK_BAR, null, "audio_start", map);
                    return;
                }
                if (MiniLunaCommerceConfig.LIZ().LIZIZ().LIZ() - C2322521Fot.LIZ() < 0) {
                    trigger.ho(ILunaVipPopupTrigger.Type.SNACK_BAR, null, "audio_start", map);
                    return;
                }
                final long jLIZ2 = C102S.LIZ();
                C2322521Fot.c = jLIZ2;
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.02Yg
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<Boolean> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Lazy lazy3 = MusicKVUtils.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("KEY_LAST_VIP_POPUP_TIME_");
                        sb2.append(AccountProxyService.get().userService().getCurSecUserId());
                        MusicKVUtils.LJI(Long.valueOf(jLIZ2), StringBuilderCache.release(sb2));
                        it.onNext(Boolean.TRUE);
                        it.onComplete();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                RxJavaExtensionKt.LJ(observableCreate).subscribe(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(205), 97), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(445), 97));
                final int iLIZ = C2322521Fot.LIZ() + 1;
                C2322521Fot.d = iLIZ;
                Observable observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: X.02Yh
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<Boolean> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        int i = iLIZ;
                        Lazy lazy3 = MusicKVUtils.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("KEY_POP_UP_SHOW_COUNT_");
                        sb2.append(AccountProxyService.get().userService().getCurSecUserId());
                        String strRelease = StringBuilderCache.release(sb2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(System.currentTimeMillis() / 86400000);
                        sb3.append("-!-");
                        sb3.append(i);
                        MusicKVUtils.LJI(StringBuilderCache.release(sb3), strRelease);
                        it.onNext(Boolean.TRUE);
                        it.onComplete();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
                RxJavaExtensionKt.LJ(observableCreate2).subscribe(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(204), 97), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(444), 97));
                trigger.ho(ILunaVipPopupTrigger.Type.POP_UP, null, "audio_start", map);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.ILunaPayService
    public final void LIZJ(Context context, C2194041An9 orderRequest, AppPurchaseOfferMethod$handle$observer$1 observer, Map eventContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderRequest, "orderRequest");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        if (Intrinsics.areEqual(orderRequest.LIZ, Boolean.TRUE)) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            String offerId = orderRequest.LIZJ;
            String scene = orderRequest.LJI;
            if (offerId != null && offerId.length() != 0 && scene != null && scene.length() != 0) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                Lazy lazy = LunaPayRepo.LIZ;
                Intrinsics.checkNotNullParameter(offerId, "offerId");
                Intrinsics.checkNotNullParameter(scene, "scene");
                RxExtKt.io2main(LunaPayRepo.LIZ().createOrderV2(offerId, scene, null)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS1S0600100_46(objectRef, this, orderRequest, jUptimeMillis, eventContext, observer, context, 1), 95), new AConsumerS133S0100000_46((Function1) new ALambdaS4S0500100_46(this, orderRequest, jUptimeMillis, eventContext, objectRef, observer, 1), 95));
                return;
            }
            EnsureManager.ensureNotReachHere("createOrder -> offerId and itemId are both empty!!!");
            return;
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        String str = orderRequest.LIZJ;
        if (str != null && str.length() != 0) {
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = "";
            RxExtKt.io2main(LunaPayRepo.LIZ().createOrder(str, 0, null, null, null)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS1S0600100_46(objectRef2, this, orderRequest, jUptimeMillis2, eventContext, observer, context, 0), 95), new AConsumerS133S0100000_46((Function1) new ALambdaS4S0500100_46(this, orderRequest, jUptimeMillis2, eventContext, objectRef2, observer, 0), 95));
            return;
        }
        EnsureManager.ensureNotReachHere("createOrder -> offerId and itemId are both empty!!!");
    }

    public static Map LJFF(C2194041An9 c2194041An9, OrderInfoResponse orderInfoResponse, Throwable th, long j, Map map, String str) {
        String str2;
        String message;
        Integer numLJJLIIIJLLLLLLLZ;
        long jUptimeMillis = SystemClock.uptimeMillis() - j;
        Map mapLIZ = C2194031An8.LIZ(c2194041An9, map);
        mapLIZ.put("request_time", Long.valueOf(jUptimeMillis));
        if (orderInfoResponse != null && (numLJJLIIIJLLLLLLLZ = orderInfoResponse.LJJLIIIJLLLLLLLZ()) != null && numLJJLIIIJLLLLLLLZ.intValue() == 1) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        mapLIZ.put("status", str2);
        if (orderInfoResponse != null) {
            String orderId = orderInfoResponse.getOrderId();
            if (orderId != null) {
                mapLIZ.put("order_id", orderId);
            }
            Integer numLJJLIIIJLLLLLLLZ2 = orderInfoResponse.LJJLIIIJLLLLLLLZ();
            if (numLJJLIIIJLLLLLLLZ2 != null) {
                int iIntValue = numLJJLIIIJLLLLLLLZ2.intValue();
                mapLIZ.put("order_create_status_code", Integer.valueOf(iIntValue));
                mapLIZ.put("code", Integer.valueOf(iIntValue));
            }
            String strLJJLJ = orderInfoResponse.LJJLJ();
            if (strLJJLJ != null) {
                mapLIZ.put("pay_type", strLJJLJ);
            }
        }
        if (th != null && (message = th.getMessage()) != null) {
            mapLIZ.put("error_info", message);
        }
        mapLIZ.put("create_order_log_id", str);
        return mapLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJI(X.C2194041An9 r5, com.ss.android.ugc.aweme.miniluna.vip.network.bean.OrderInfoResponseV2 r6, java.lang.Throwable r7, long r8, java.util.Map r10, java.lang.String r11) throws org.json.JSONException {
        /*
            long r3 = android.os.SystemClock.uptimeMillis()
            long r3 = r3 - r8
            java.util.Map r2 = X.C2194031An8.LIZ(r5, r10)
            java.lang.String r1 = "request_time"
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r2.put(r1, r0)
            if (r6 == 0) goto Ld5
            int r0 = r6.status_code
            if (r0 != 0) goto Ld5
            java.lang.String r1 = "success"
        L1a:
            java.lang.String r0 = "status"
            r2.put(r0, r1)
            if (r6 == 0) goto L63
            java.lang.String r1 = r6.getOrderId()
            if (r1 != 0) goto L29
            java.lang.String r1 = "no order id"
        L29:
            java.lang.String r0 = "order_id"
            r2.put(r0, r1)
            X.19ra r4 = X.C21713119ra.LIZIZ
            java.lang.String r3 = com.ss.android.ugc.aweme.miniluna.vip.LunaPayService.LIZ
            kotlin.jvm.internal.ALambdaS877S0100000_46 r1 = new kotlin.jvm.internal.ALambdaS877S0100000_46
            r0 = 855(0x357, float:1.198E-42)
            r1.<init>(r6, r0)
            r4.LJ(r3, r1)
            int r3 = r6.status_code
            java.lang.String r1 = "order_create_status_code"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.put(r1, r0)
            java.lang.String r1 = "code"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.put(r1, r0)
            com.ss.android.ugc.aweme.miniluna.vip.network.bean.AndroidPay r0 = r6.getAndroidPay()
            if (r0 == 0) goto L5c
            java.lang.String r1 = r0.getPayType()
            if (r1 != 0) goto L5e
        L5c:
            java.lang.String r1 = "no pay type"
        L5e:
            java.lang.String r0 = "pay_type"
            r2.put(r0, r1)
        L63:
            if (r7 == 0) goto L8e
            boolean r3 = r7 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r3 == 0) goto Lc2
            r0 = r7
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r0
            int r0 = r0.getErrorCode()
        L70:
            java.lang.String r1 = "error_code"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.put(r1, r0)
            if (r3 == 0) goto L94
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r7 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r7
            java.lang.String r1 = r7.getErrorMsg()
            if (r1 == 0) goto Lbf
            int r0 = r1.length()
            if (r0 <= 0) goto Lbf
        L89:
            java.lang.String r0 = "error_info"
            r2.put(r0, r1)
        L8e:
            java.lang.String r0 = "create_order_log_id"
            r2.put(r0, r11)
            return r2
        L94:
            java.lang.Throwable r1 = r7.getCause()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto Lbf
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r1
            if (r1 == 0) goto Lbf
            java.lang.Object r1 = r1.getRawResponse()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse
            if (r0 == 0) goto Lbf
            com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse r1 = (com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse) r1
            if (r1 == 0) goto Lbf
            com.ss.android.ugc.aweme.miniluna.idl.base.StatusInfo r0 = r1.getStatusInfo()
            if (r0 == 0) goto Lbf
            java.lang.String r1 = r0.getStatusMsg()
            if (r1 == 0) goto Lbf
            int r0 = r1.length()
            if (r0 <= 0) goto Lbf
            goto L89
        Lbf:
            java.lang.String r1 = "create order failed"
            goto L89
        Lc2:
            java.lang.Throwable r1 = r7.getCause()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r1
            if (r1 == 0) goto Ld3
            int r0 = r1.getErrorCode()
            goto L70
        Ld3:
            r0 = 0
            goto L70
        Ld5:
            java.lang.String r1 = "fail"
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.vip.LunaPayService.LJI(X.1An9, com.ss.android.ugc.aweme.miniluna.vip.network.bean.OrderInfoResponseV2, java.lang.Throwable, long, java.util.Map, java.lang.String):java.util.Map");
    }
}
