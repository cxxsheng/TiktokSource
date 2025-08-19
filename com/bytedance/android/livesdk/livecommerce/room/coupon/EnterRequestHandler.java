package com.bytedance.android.livesdk.livecommerce.room.coupon;

import X.C1GSU;
import X.C20615115es;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.response.CartCustomConfig;
import com.bytedance.android.ec.model.response.ECLiveEnterRoomResponse;
import com.bytedance.android.ec.model.response.IconItem;
import com.bytedance.android.ec.model.response.LocalIconState;
import com.bytedance.android.ec.model.response.TimeLimitScope;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.room.coupon.EnterRequestHandler;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS465S0000000_51;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS626S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class EnterRequestHandler {
    public static volatile LocalEnterRoomInfoState LIZIZ;
    public static volatile ECLiveEnterRoomResponse LIZJ;
    public static IconItem LIZLLL;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(35));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(36));

    static {
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.event.cart.cancel_anim", new IECJsEventSubscriber() { // from class: X.1Glm
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                CartCustomConfig cartCustomConfig;
                List<IconItem> icons;
                Intrinsics.checkNotNullParameter(params, "params");
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("EnterRequestHandler");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive event, params = ");
                sb.append(params);
                eCLoggerTag.i(StringBuilderCache.release(sb));
                Lazy lazy = EnterRequestHandler.LIZ;
                String strOptString = params.optString("limit_key");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                boolean zOptBoolean = params.optBoolean("is_single_room");
                long jOptLong = params.optLong("expired_timestamp");
                ECLiveEnterRoomResponse eCLiveEnterRoomResponse = EnterRequestHandler.LIZJ;
                if (eCLiveEnterRoomResponse != null && (cartCustomConfig = eCLiveEnterRoomResponse.getCartCustomConfig()) != null && (icons = cartCustomConfig.getIcons()) != null) {
                    Iterator<T> it = icons.iterator();
                    while (it.hasNext()) {
                        LocalIconState localIconState = ((IconItem) it.next()).getLocalIconState();
                        if (localIconState != null && Intrinsics.areEqual(localIconState.getLimitKey(), strOptString)) {
                            if (zOptBoolean) {
                                localIconState.setCurRoomSkipTimestamp(jOptLong);
                            } else {
                                localIconState.setSkipTimestamp(jOptLong);
                            }
                        }
                    }
                }
                EnterRequestHandler.LJFF(EnterRequestHandler.LIZIZ);
            }
        });
    }

    public static void LIZ() {
        CartCustomConfig cartCustomConfig;
        List<IconItem> icons;
        ECLiveEnterRoomResponse eCLiveEnterRoomResponse = LIZJ;
        if (eCLiveEnterRoomResponse != null && (cartCustomConfig = eCLiveEnterRoomResponse.getCartCustomConfig()) != null && (icons = cartCustomConfig.getIcons()) != null) {
            for (IconItem iconItem : icons) {
                UtilityKotlinExtentionsKt.LIZLLL(iconItem.getLocalIconState(), iconItem.getShowStrategy(), AFLambdaS465S0000000_51.get$arr$(0));
            }
        }
        LJFF(LIZIZ);
    }

    public static LocalEnterRoomInfoState LIZJ() {
        try {
            return (LocalEnterRoomInfoState) GsonUtil.fromJson(ECSPService.INSTANCE.getString((String) LIZ.getValue(), ""), LocalEnterRoomInfoState.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.cou.ent63", "glocsta1sy", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZIZ() {
        CartCustomConfig cartCustomConfig;
        List<IconItem> icons;
        IconItem iconItem = LIZLLL;
        if (iconItem != null && StringUtilKt.isNotNullOrEmpty(iconItem.getAnimatedIcon())) {
            LIZLLL = null;
            LJI(iconItem);
            return iconItem.getAnimatedIcon();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ECLiveEnterRoomResponse eCLiveEnterRoomResponse = LIZJ;
        if (eCLiveEnterRoomResponse != null && (cartCustomConfig = eCLiveEnterRoomResponse.getCartCustomConfig()) != null && (icons = cartCustomConfig.getIcons()) != null) {
            for (IconItem iconItem2 : icons) {
                UtilityKotlinExtentionsKt.LIZLLL(iconItem2.getLocalIconState(), iconItem2.getShowStrategy(), new ALambdaS626S0200000_51(objectRef, (Ref.ObjectRef<String>) iconItem2, (IconItem) 3));
                if (StringUtilKt.isNotNullOrEmpty((String) objectRef.element)) {
                    break;
                }
            }
        }
        LJFF(LIZIZ);
        return (String) objectRef.element;
    }

    public static void LJFF(LocalEnterRoomInfoState localEnterRoomInfoState) {
        UtilityKotlinExtentionsKt.LJFF(new ALambdaS882S0100000_51(localEnterRoomInfoState, 133));
    }

    public static long LJ(TimeLimitScope timeLimitScope) {
        Long period;
        long jLongValue;
        if (timeLimitScope != null && (period = timeLimitScope.getPeriod()) != null) {
            period.longValue();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (timeLimitScope.isNaturalTime()) {
                ((Calendar) LJ.getValue()).setTimeInMillis(jCurrentTimeMillis);
                jCurrentTimeMillis -= (((((Calendar) r6.getValue()).get(11) * 60) + ((Calendar) r6.getValue()).get(12)) * 60) + ((Calendar) r6.getValue()).get(13);
                jLongValue = period.longValue();
            } else {
                jLongValue = period.longValue();
            }
            return jCurrentTimeMillis + jLongValue;
        }
        return 0L;
    }

    public static void LJI(IconItem iconItem) {
        String str;
        String str2;
        String str3;
        String str4;
        C20615115es c20615115es = new C20615115es("livesdk_coupon_effect_show");
        String businessKey = iconItem.getBusinessKey();
        String str5 = "";
        if (businessKey == null) {
            businessKey = "";
        }
        c20615115es.LIZLLL("business_key", businessKey);
        String iconKey = iconItem.getIconKey();
        if (iconKey == null) {
            iconKey = "";
        }
        c20615115es.LIZLLL("icon_key", iconKey);
        c20615115es.LJII();
        C1GSU c1gsu = new C1GSU("live_coupon_effect_show");
        c1gsu.LJIIJJI();
        Pair[] pairArr = new Pair[3];
        Map<String, String> reportParams = iconItem.getReportParams();
        if (reportParams == null || (str = reportParams.get("anchor_id")) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("anchor_id", str);
        Map<String, String> reportParams2 = iconItem.getReportParams();
        if (reportParams2 == null || (str2 = reportParams2.get("room_id")) == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("room_id", str2);
        String animatedIcon = iconItem.getAnimatedIcon();
        if (animatedIcon == null) {
            animatedIcon = "";
        }
        pairArr[2] = TuplesKt.to("image_url", animatedIcon);
        c1gsu.LJIIJ(MapsKt__MapsKt.mapOf(pairArr));
        Map<String, String> reportParams3 = iconItem.getReportParams();
        if (reportParams3 == null || (str3 = reportParams3.get("creative_id")) == null) {
            str3 = "";
        }
        c1gsu.LIZLLL("value", str3);
        Map<String, String> reportParams4 = iconItem.getReportParams();
        if (reportParams4 != null && (str4 = reportParams4.get("log_extra")) != null) {
            str5 = str4;
        }
        c1gsu.LIZLLL("log_extra", str5);
        c1gsu.LJII();
    }

    public static void LIZLLL(ECLiveEnterRoomResponse response, ECRoomState roomState) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(roomState, "roomState");
        LIZJ = null;
        if (response.getAutoApplyCoupon() == null && response.getCartCustomConfig() == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJFF(new ALambdaS576S0200000_51(response, roomState, 25));
    }
}
