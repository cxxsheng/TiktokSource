package com.ss.android.ugc.aweme.newdetail.component;

import X.C0XNL;
import X.C1373750lkA;
import X.C1909090zfc;
import X.C2226408h9;
import X.C895903Vi;
import Y.AConsumerS116S0100000_29;
import Y.AOSubscribeS774S0100000_29;
import android.content.Context;
import android.util.Base64;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.api.PoiFeedApi;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiUgcBottomBarResponse;
import com.ss.android.ugc.aweme.poi.ui.detail.component.PoiInDoorBottomBar;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.nio.charset.Charset;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiInDoorBottomDitoView extends BaseDitoView<C1909090zfc> {
    public PoiBundle v;
    public PoiDetail w;
    public C2226408h9 x;
    public PoiInDoorBottomBar y;

    public final void getLocationAndRequest() {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-poi_in_door_bottom_bar", "");
        try {
            LJJJJZI();
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final void LJJJJZI() {
        String str;
        LocationResult locationFromCacheAllowCheckPermissionFromCache = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCacheAllowCheckPermissionFromCache(TokenCert.Companion.with("bpea-poi_in_door_bottom_bar"));
        if (locationFromCacheAllowCheckPermissionFromCache == null) {
            return;
        }
        String strValueOf = String.valueOf(locationFromCacheAllowCheckPermissionFromCache.getLatitude());
        Charset charset = Charsets.UTF_8;
        byte[] bytes = strValueOf.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 0);
        byte[] bytes2 = String.valueOf(locationFromCacheAllowCheckPermissionFromCache.getLongitude()).getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        String strEncodeToString2 = Base64.encodeToString(bytes2, 0);
        PoiFeedApi poiFeedApi = PoiFeedApi.LIZ;
        if (strEncodeToString2 == null) {
            strEncodeToString2 = "";
        }
        if (strEncodeToString == null) {
            strEncodeToString = "";
        }
        PoiBundle poiBundle = this.v;
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        Single<PoiUgcBottomBarResponse> poiDetailBottom = poiFeedApi.getPoiDetailBottom(strEncodeToString2, strEncodeToString, str);
        Intrinsics.checkNotNullExpressionValue(poiDetailBottom, "getPoiDetailBottom(...)");
        SchedulerUtilKt.io2main(poiDetailBottom).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS921S0100000_37(this, 389), 99), new AConsumerS116S0100000_29((Function1) AFLambdaS383S0000000_25.get$arr$(456), 99));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        PoiDetail poiDetail;
        super.onCreate();
        Object obj = getDitoViewModel().z.get("poi_bundle");
        C2226408h9 c2226408h9 = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.v = poiBundle;
        Object obj2 = getDitoViewModel().z.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        } else {
            poiDetail = null;
        }
        this.w = poiDetail;
        Object obj3 = getDitoViewModel().z.get("skin_style");
        if (obj3 instanceof C2226408h9) {
            c2226408h9 = (C2226408h9) obj3;
        }
        this.x = c2226408h9;
        getDataCenter().LJJJJI().observe(this, new C1373750lkA(new ALambdaS913S0100000_29(this, 456)));
        Observable.create(new AOSubscribeS774S0100000_29(this, 4)).subscribeOn(Schedulers.computation()).subscribe();
        EventBusWrapper.register(this);
        getDataCenter().LJJJJZ(1, "poi_footer_card_refresh_event").observe(this, new C1373750lkA(new ALambdaS921S0100000_37(this, 390)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiInDoorBottomDitoView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        String strOptString;
        String strOptString2;
        PoiInDoorBottomBar poiInDoorBottomBar;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject;
        String str = null;
        if (c895903Vi != null && (jSONObject = c895903Vi.LIZIZ) != null) {
            strOptString = jSONObject.optString("eventName");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "poi_comment_page_back")) {
            JSONObject jSONObject2 = c895903Vi.LIZIZ;
            if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("data")) != null) {
                strOptString2 = jSONObjectOptJSONObject.optString("poiID");
            } else {
                strOptString2 = null;
            }
            PoiBundle poiBundle = this.v;
            if (poiBundle != null) {
                str = poiBundle.poiId;
            }
            if (Intrinsics.areEqual(strOptString2, str) && (poiInDoorBottomBar = this.y) != null) {
                poiInDoorBottomBar.g = true;
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.poi137", "com_ss_android_ugc_aweme_newdetail_component_PoiInDoorBottomDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
