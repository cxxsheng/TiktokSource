package com.ss.android.ugc.aweme.poi.ugc.component;

import X.C0XNL;
import X.C1279410jI0;
import X.C167H;
import X.C1910320zhb;
import X.C1914800zop;
import X.C1918060zu5;
import X.C600502Fs;
import X.C929403dR;
import Y.AObjectS174S0100000_37;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEvent;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.poi.ugc.vh.NpsLogParams;
import com.ss.android.ugc.aweme.poidetail.container.component.PoiBaseLynxView;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS33S2000000_37;
import kotlin.jvm.internal.ALambdaS50S0001000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes32.dex */
public final class NewPoiRateLynxView extends PoiBaseLynxView {
    public int p2;
    public String u2;
    public Boolean v2;
    public RateCard x2;
    public final AObjectS174S0100000_37 y2;

    @Override // com.ss.android.ugc.aweme.poidetail.container.component.PoiBaseLynxView
    public final void LJLJJLL() {
        try {
            this.x2 = getCardType();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.com3.new22", "becubini2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.aweme.poidetail.container.component.PoiBaseLynxView
    public final void LJLLILLLL() {
        getDataCenter().LJJJJZ(1, "ugc_nps_open").observe(this, this.y2);
    }

    @Override // com.ss.android.ugc.aweme.poidetail.container.component.PoiBaseLynxView, com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        getDataCenter().LJJJJZ(1, "ugc_nps_open").removeObserver(this.y2);
    }

    private final RateCard getCardType() {
        boolean z;
        String bundleName;
        String channelName = getChannelName();
        if (channelName != null && channelName.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (bundleName = getBundleName()) != null && bundleName.length() != 0) {
            for (RateCard rateCard : RateCard.values()) {
                if (Intrinsics.areEqual(rateCard.getBundle(), getBundleName()) && Intrinsics.areEqual(rateCard.getChannel(), getChannelName())) {
                    return rateCard;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poidetail.container.component.PoiBaseLynxView
    public final CubeConfig LJLLJ() {
        Object objCreateFailure;
        String str;
        DitoNode ditoNode;
        C1279410jI0 data;
        JsonObject jsonObject;
        JsonPrimitive asJsonPrimitive;
        try {
            C929403dR c929403dR = (C929403dR) getModel();
            if (c929403dR != null && (ditoNode = c929403dR.LIZIZ.LIZ) != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && (asJsonPrimitive = jsonObject.getAsJsonPrimitive("configured_thread_strategy")) != null) {
                objCreateFailure = Integer.valueOf(asJsonPrimitive.getAsInt());
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.com3.new22", "pro12cubcon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        int iId = ThreadStrategyForRendering.MULTI_THREADS.id();
        if (num != null && num.intValue() == 0) {
            iId = ThreadStrategyForRendering.ALL_ON_UI.id();
            str = "cube_poi_ugc_core";
        } else {
            str = "cube_poi_ugc";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("poi rate lynx view scene = ");
        sb.append(str);
        PoiBaseLynxView.LJLJLLL(this, StringBuilderCache.release(sb));
        Activity activityLJL = LJL();
        if (activityLJL == null) {
            return null;
        }
        CubeConfig cubeConfig = new CubeConfig(activityLJL, str, new CubeInitConfig(null, null), new LynxInitConfig(null, null, false, false, null, false, false, null, false, false, ScreenUtil.INSTANCE.getScreenWidth(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
        C1918060zu5.LIZ(cubeConfig, new ALambdaS33S2000000_37("poi_rate", null, 8));
        C1918060zu5.LIZIZ(cubeConfig, new ALambdaS50S0001000_37(iId, 2));
        C1918060zu5.LIZJ(cubeConfig, AFLambdaS410S0000000_50.get$arr$(78));
        return cubeConfig;
    }

    @Override // com.ss.android.ugc.aweme.poidetail.container.component.PoiBaseLynxView
    public final Map<String, Object> LJLLL() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        int i;
        String str;
        String str2;
        String str3;
        Object objCreateFailure;
        int iIntValue;
        String str4;
        HashMap<String, String> map;
        String str5;
        Integer intOrNull;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        String str6;
        int iIntValue2;
        HashMap<String, String> map4;
        HashMap<String, String> map5;
        HashMap<String, String> map6;
        HashMap<String, String> map7;
        HashMap<String, String> map8;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PoiBundle poiBundle = getPoiBundle();
        if (poiBundle == null || (map8 = poiBundle.ugcMobParams) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C600502Fs.LIZLLL(map8))) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
        }
        linkedHashMap.put("ugc_mob_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        RateCard rateCard = this.x2;
        if (rateCard == null) {
            i = -1;
        } else {
            i = C1914800zop.LIZ[rateCard.ordinal()];
        }
        if (i != 1 && i != 2) {
            if (i == 3) {
                linkedHashMap.put("creation_id", C167H.LIZJ());
            }
            return linkedHashMap;
        }
        PoiBundle poiBundle2 = getPoiBundle();
        Object obj = null;
        if (poiBundle2 != null && (map7 = poiBundle2.ugcMobParams) != null) {
            str = map7.get("comment_mode");
        } else {
            str = null;
        }
        PoiBundle poiBundle3 = getPoiBundle();
        if (poiBundle3 != null && (map6 = poiBundle3.ugcMobParams) != null) {
            str2 = map6.get("module_after_comment");
        } else {
            str2 = null;
        }
        PoiBundle poiBundle4 = getPoiBundle();
        if (poiBundle4 != null && (map5 = poiBundle4.ugcMobParams) != null) {
            str3 = map5.get("page_name");
        } else {
            str3 = null;
        }
        int iIntValue3 = 0;
        try {
            PoiBundle poiBundle5 = getPoiBundle();
            if (poiBundle5 != null && (map4 = poiBundle5.ugcMobParams) != null) {
                str6 = map4.get("comment_cnt");
            } else {
                str6 = null;
            }
            Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(String.valueOf(str6));
            if (intOrNull2 != null) {
                iIntValue2 = intOrNull2.intValue();
            } else {
                iIntValue2 = 0;
            }
            objCreateFailure = Integer.valueOf(iIntValue2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.com3.new22", "hnpslp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleNpsLogParams ugcMobParams is ");
            PoiBundle poiBundle6 = getPoiBundle();
            if (poiBundle6 != null) {
                map3 = poiBundle6.ugcMobParams;
            } else {
                map3 = null;
            }
            sb.append(map3);
            sb.append(", error,");
            ALog.e("NewPoiRateLynxView", StringBuilderCache.release(sb), thM1869exceptionOrNullimpl);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        PoiBundle poiBundle7 = getPoiBundle();
        if (poiBundle7 == null || (map2 = poiBundle7.ugcMobParams) == null || (str4 = map2.get("poi_evaluate_score")) == null) {
            str4 = "";
        }
        PoiBundle poiBundle8 = getPoiBundle();
        if (poiBundle8 != null && (map = poiBundle8.ugcMobParams) != null && (str5 = map.get("valid_comment_cnt")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str5)) != null) {
            iIntValue3 = intOrNull.intValue();
        }
        NpsLogParams npsLogParams = new NpsLogParams(str, str3, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue3), str4, str2);
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.disableHtmlEscaping();
        String json = GsonProtectorUtils.toJson(gsonBuilder.create(), npsLogParams);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        linkedHashMap.put("nps_log_params", json);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.poidetail.container.component.PoiBaseLynxView, com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.com3.new22", "com_ss_android_ugc_aweme_poi_ugc_component_NewPoiRateLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishEvent(PublishEvent event) {
        String asString;
        DitoNode ditoNode;
        C1279410jI0 data;
        JsonObject jsonObject;
        JsonObject asJsonObject;
        JsonPrimitive asJsonPrimitive;
        Double d;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.name(), "poi_rate_lepus_ready")) {
            Map<String, Object> mapParams = event.params();
            if (mapParams != null) {
                Object obj = mapParams.get("score_pure_bg");
                if (obj != null && (string = obj.toString()) != null) {
                    this.u2 = string;
                }
                Object obj2 = mapParams.get("score_offset_y");
                if ((obj2 instanceof Double) && (d = (Double) obj2) != null) {
                    this.p2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, MathKt__MathJVMKt.roundToInt(d.doubleValue()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            if (this.x2 == RateCard.SCORE) {
                try {
                    C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) getDitoViewModel().q).get("comment_center_toolbar");
                    if (c1910320zhb == null || (ditoNode = c1910320zhb.LIZ) == null || (data = ditoNode.getData()) == null || (jsonObject = data.LIZ) == null || (asJsonObject = jsonObject.getAsJsonObject("bizParams")) == null || (asJsonPrimitive = asJsonObject.getAsJsonPrimitive("pure_bg")) == null || (asString = asJsonPrimitive.getAsString()) == null) {
                        asString = this.u2;
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(asString);
                    PoiBundle poiBundle = getPoiBundle();
                    if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.POI_UGC_LIST.getValue()) {
                        DitoFragment ditoFragment = getDitoViewModel().a;
                        Intrinsics.checkNotNullParameter(ditoFragment, "<this>");
                        ditoFragment.WV().setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    }
                    setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.com3.new22", "inbafosco", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ba A[Catch: all -> 0x0138, TryCatch #0 {all -> 0x0138, blocks: (B:23:0x0053, B:25:0x0065, B:27:0x0069, B:29:0x0070, B:31:0x0074, B:32:0x007a, B:38:0x008a, B:40:0x0092, B:50:0x00ad, B:51:0x00b2, B:53:0x00ba, B:54:0x00be, B:56:0x00c4, B:58:0x00d0, B:60:0x00d8, B:61:0x00dc, B:63:0x00e4, B:65:0x00ec, B:68:0x00f8, B:72:0x0109, B:70:0x0101, B:74:0x0111, B:42:0x0099, B:44:0x00a1, B:75:0x0120), top: B:80:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00be A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.poidetail.container.component.PoiBaseLynxView, com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJL(int r10) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ugc.component.NewPoiRateLynxView.LJJJJL(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewPoiRateLynxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.p2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.u2 = "#F5F7F8";
        this.y2 = new AObjectS174S0100000_37(this, 73);
        setTag("PoiRateLynxView");
    }
}
