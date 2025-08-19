package com.bytedance.locallife.poi.newdetail.component.feed.coi;

import X.C0XNL;
import X.C1015280cPz;
import X.C160N;
import X.C166D;
import X.C1906950zcA;
import X.C1909230zfq;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.coi.ADInfoData;
import com.ss.android.ugc.aweme.poi.coi.RelationPoiCommonItem;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class AbsCoiFeedView extends BaseDitoView<C1906950zcA> {
    public RelationPoiCommonItem v;
    public PoiBundle w;
    public boolean x;
    public final Function1<String, Unit> y;

    public abstract void LJJJJIZL();

    public abstract String getCardClickEventName();

    public abstract String getCoiStyle();

    public abstract View getRoot();

    public abstract void setCardClickEventName(String str);

    public abstract void setCoiStyle(String str);

    public final RelationPoiCommonItem getData() {
        return this.v;
    }

    public final Function1<String, Unit> getEnterDetail() {
        return this.y;
    }

    public final PoiBundle getPoiBundle() {
        return this.w;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        RelationPoiCommonItem relationPoiCommonItemLIZJ;
        super.LJJIL();
        C1906950zcA model = getModel();
        if (model != null && (relationPoiCommonItemLIZJ = model.LIZJ()) != null) {
            this.v = relationPoiCommonItemLIZJ;
            LJJJJIZL();
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.x) {
            C1909230zfq c1909230zfqLIZ = C166D.LIZ(getPosition() + 1, this.v, this.w);
            String coiStyle = getCoiStyle();
            if (coiStyle != null) {
                c1909230zfqLIZ.LIZLLL("coi_style", coiStyle);
            }
            Map<String, String> map = c1909230zfqLIZ.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "CoiMobUtils.buildCoiCard…}\n            }.builder()");
            C1015280cPz.LIZJ("poi_coi_card_show", map);
            this.x = true;
        }
        LJJJJJL("show");
        LJJJJJL("poi_point_show");
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public void onCreate() {
        PoiBundle poiBundle;
        super.onCreate();
        Object obj = getDitoViewModel().A.get("poi_bundle");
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

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.f.coi2.AbsCoiFeedView", "com_bytedance_locallife_poi_newdetail_component_feed_coi_AbsCoiFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJJJJ(String str) {
        String creativeId;
        String logExtra;
        ADInfoData adInfo;
        String adExtra;
        ADInfoData adInfo2;
        ADInfoData adInfo3;
        C160N c160nLIZ = HostServiceUtilsKt.LJII().LIZ();
        if (c160nLIZ != null) {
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
            c160nLIZ.LIZIZ(str, "poi_name", creativeId, logExtra, "", str2);
        }
    }

    public final void LJJJJJL(String str) {
        String creativeId;
        String logExtra;
        ADInfoData adInfo;
        String adExtra;
        ADInfoData adInfo2;
        ADInfoData adInfo3;
        C160N c160nLIZ = HostServiceUtilsKt.LJII().LIZ();
        if (c160nLIZ != null) {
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
            c160nLIZ.LIZIZ(str, "poi_card", creativeId, logExtra, "", str2);
        }
    }

    public final void LJJJJL(String str, Function1 enterFun) {
        Intrinsics.checkNotNullParameter(enterFun, "enterFun");
        enterFun.invoke(str);
        String cardClickEventName = getCardClickEventName();
        C1909230zfq c1909230zfqLIZ = C166D.LIZ(getPosition() + 1, this.v, this.w);
        c1909230zfqLIZ.LJ("click_area", str);
        String coiStyle = getCoiStyle();
        if (coiStyle != null) {
            c1909230zfqLIZ.LIZLLL("coi_style", coiStyle);
        }
        Map<String, String> map = c1909230zfqLIZ.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "CoiMobUtils.buildCoiCard…               .builder()");
        C1015280cPz.LIZJ(cardClickEventName, map);
        LJJJJJ("realtime_click");
        LJJJJJ("poi_point_click");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsCoiFeedView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.y = new ALambdaS515S0200000_42(this, context, 31);
    }
}
