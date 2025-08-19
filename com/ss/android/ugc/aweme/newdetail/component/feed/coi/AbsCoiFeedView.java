package com.ss.android.ugc.aweme.newdetail.component.feed.coi;

import X.C0XNL;
import X.C1002310c54;
import X.C166C;
import X.C167J;
import X.C1909100zfd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.coi.model.ADInfoData;
import com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class AbsCoiFeedView extends BaseDitoView<C1909100zfd> {
    public RelationPoiCommonItem v;
    public PoiBundle w;
    public final Function0<Unit> x;

    public abstract void LJJJJZI();

    public abstract String getCardClickEventName();

    public abstract String getCoiStyle();

    public abstract View getRoot();

    public abstract void setCardClickEventName(String str);

    public abstract void setCoiStyle(String str);

    public final RelationPoiCommonItem getData() {
        return this.v;
    }

    public final Function0<Unit> getEnterPoiDetail() {
        return this.x;
    }

    public final PoiBundle getPoiBundle() {
        return this.w;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        RelationPoiCommonItem relationPoiCommonItemLIZJ;
        super.LJJJJI();
        C1909100zfd model = getModel();
        if (model != null && (relationPoiCommonItemLIZJ = model.LIZJ()) != null) {
            this.v = relationPoiCommonItemLIZJ;
            LJJJJZI();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventMapBuilder eventMapBuilderLIZ = C166C.LIZ(getPosition() + 1, this.v, this.w);
        String coiStyle = getCoiStyle();
        if (coiStyle != null) {
            eventMapBuilderLIZ.appendParam("coi_style", coiStyle);
        }
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("poi_coi_card_show", mapBuilder);
        LJJJLL("show");
        LJJJLL("poi_point_show");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void onCreate() {
        PoiBundle poiBundle;
        super.onCreate();
        Object obj = getDitoViewModel().z.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.w = poiBundle;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        addView(getRoot());
    }

    public final void setData(RelationPoiCommonItem relationPoiCommonItem) {
        this.v = relationPoiCommonItem;
    }

    public final void setPoiBundle(PoiBundle poiBundle) {
        this.w = poiBundle;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.coi2.AbsCoiFeedView", "com_ss_android_ugc_aweme_newdetail_component_feed_coi_AbsCoiFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJJLIIL(String str) {
        String creativeId;
        String logExtra;
        ADInfoData adInfo;
        String adExtra;
        ADInfoData adInfo2;
        ADInfoData adInfo3;
        C167J c167j = C167J.LIZ;
        RelationPoiCommonItem relationPoiCommonItem = this.v;
        String str2 = "";
        if (relationPoiCommonItem == null || (adInfo3 = relationPoiCommonItem.getAdInfo()) == null || (creativeId = adInfo3.getCreativeId()) == null) {
            creativeId = "";
        }
        RelationPoiCommonItem relationPoiCommonItem2 = this.v;
        if (relationPoiCommonItem2 == null || (adInfo2 = relationPoiCommonItem2.getAdInfo()) == null || (logExtra = adInfo2.getLogExtra()) == null) {
            logExtra = "";
        }
        RelationPoiCommonItem relationPoiCommonItem3 = this.v;
        if (relationPoiCommonItem3 != null && (adInfo = relationPoiCommonItem3.getAdInfo()) != null && (adExtra = adInfo.getAdExtra()) != null) {
            str2 = adExtra;
        }
        c167j.getClass();
        C167J.LIZJ("poi_ad", str, "poi_name", creativeId, logExtra, "", str2);
    }

    public final void LJJJLL(String str) {
        String creativeId;
        String logExtra;
        ADInfoData adInfo;
        String adExtra;
        ADInfoData adInfo2;
        ADInfoData adInfo3;
        C167J c167j = C167J.LIZ;
        RelationPoiCommonItem relationPoiCommonItem = this.v;
        String str2 = "";
        if (relationPoiCommonItem == null || (adInfo3 = relationPoiCommonItem.getAdInfo()) == null || (creativeId = adInfo3.getCreativeId()) == null) {
            creativeId = "";
        }
        RelationPoiCommonItem relationPoiCommonItem2 = this.v;
        if (relationPoiCommonItem2 == null || (adInfo2 = relationPoiCommonItem2.getAdInfo()) == null || (logExtra = adInfo2.getLogExtra()) == null) {
            logExtra = "";
        }
        RelationPoiCommonItem relationPoiCommonItem3 = this.v;
        if (relationPoiCommonItem3 != null && (adInfo = relationPoiCommonItem3.getAdInfo()) != null && (adExtra = adInfo.getAdExtra()) != null) {
            str2 = adExtra;
        }
        c167j.getClass();
        C167J.LIZJ("poi_ad", str, "poi_card", creativeId, logExtra, "", str2);
    }

    public final void LJJJLZIJ(String enterMethod, String actionType) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderLIZIZ = C166C.LIZIZ(this.v, this.w, enterMethod);
        eventMapBuilderLIZIZ.appendParam("action_type", actionType);
        Map<String, String> mapBuilder = eventMapBuilderLIZIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("coi_dislike_panel_click", mapBuilder);
    }

    public final void LJJJZ(String str, Function0 enterFun) {
        Intrinsics.checkNotNullParameter(enterFun, "enterFun");
        enterFun.invoke();
        String cardClickEventName = getCardClickEventName();
        EventMapBuilder eventMapBuilderLIZ = C166C.LIZ(getPosition() + 1, this.v, this.w);
        eventMapBuilderLIZ.appendParam("click_area", str);
        String coiStyle = getCoiStyle();
        if (coiStyle != null) {
            eventMapBuilderLIZ.appendParam("coi_style", coiStyle);
        }
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(cardClickEventName, mapBuilder);
        LJJJLIIL("realtime_click");
        LJJJLIIL("poi_point_click");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsCoiFeedView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = new ALambdaS567S0200000_42(context, this, 34);
    }
}
