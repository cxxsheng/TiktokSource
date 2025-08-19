package com.ss.android.ugc.aweme.newdetail.component;

import X.C095L;
import X.C0XNL;
import X.C1299540joT;
import X.C1909420zg9;
import X.C20743815zd;
import X.C20744015zf;
import X.C943503fi;
import Y.AConsumerS92S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.api.PoiCollectRecommendApi;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes45.dex */
public final class PoiRecommendDitoView extends BaseDitoView<C943503fi> {
    public PoiBundle A;
    public PoiDetail B;
    public C1909420zg9 C;
    public final Set<String> D;
    public boolean E;
    public Map<Integer, View> v;
    public final Map<String, C20743815zd> w;
    public int x;
    public int y;
    public List<? extends SimplePoiInfoStruct> z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        super.LJJJJI();
        if (this.E) {
            this.E = false;
            LJJJLIIL();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    public final void LJJJLIIL() {
        PoiBundle poiBundle = this.A;
        if (poiBundle == null) {
            return;
        }
        PoiCollectRecommendApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(PoiCollectRecommendApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((PoiCollectRecommendApi) objCreate).requestCollectRecommendList(poiBundle.poiId, 0, 3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(this, 602), 30));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        PoiDetail poiDetail;
        C1909420zg9 c1909420zg9;
        C1299540joT c1299540joT;
        EventBus.getDefault().register(this);
        super.onCreate();
        Object obj = getDitoViewModel().z.get("poi_bundle");
        View viewLIZ = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.A = poiBundle;
        Object obj2 = getDitoViewModel().z.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        } else {
            poiDetail = null;
        }
        this.B = poiDetail;
        Object obj3 = getDitoViewModel().z.get("card_style");
        if (obj3 instanceof C1909420zg9) {
            c1909420zg9 = (C1909420zg9) obj3;
        } else {
            c1909420zg9 = null;
        }
        this.C = c1909420zg9;
        Object obj4 = getDitoViewModel().z.get("inflater_manager");
        if ((obj4 instanceof C1299540joT) && (c1299540joT = (C1299540joT) obj4) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewLIZ = c1299540joT.LIZ(context, R.layout.__res_0x7f0d2890, this);
        }
        int[] iArrLIZ = C095L.LIZ(this.C);
        int[] iArrLIZIZ = C095L.LIZIZ(this.C);
        int iLIZJ = C095L.LIZJ(this.C);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        addView(viewLIZ, layoutParams);
        LJJJJZI(R.id.t56).setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        ((TextView) LJJJJZI(R.id._2d__res_0x7f0ab8b5)).setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        LJJJJZI(R.id.tvz).setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[3] - 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        ((RoundedLinearLayout) LJJJJZI(R.id.tw5)).setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiRecommendDitoView", "com_ss_android_ugc_aweme_newdetail_component_PoiRecommendDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C20744015zf event) {
        boolean z;
        View viewLJJJJZI;
        String str;
        C20743815zd c20743815zd;
        boolean z2;
        Intrinsics.checkNotNullParameter(event, "event");
        PoiBundle poiBundle = this.A;
        if (poiBundle == null) {
            return;
        }
        View viewLJJJJZI2 = LJJJJZI(R.id.tw5);
        if (viewLJJJJZI2 != null && viewLJJJJZI2.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str2 = null;
        if (z) {
            PoiStruct poiStruct = event.LIZIZ;
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            int i = event.LIZ;
            if (str != null && (c20743815zd = (C20743815zd) ((LinkedHashMap) this.w).get(str)) != null) {
                if (i != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c20743815zd.d = z2;
                c20743815zd.LIZIZ();
            }
        }
        if (!event.LJ || event.LIZ == 0) {
            return;
        }
        PoiStruct poiStruct2 = event.LIZIZ;
        if (poiStruct2 != null) {
            str2 = poiStruct2.poiId;
        }
        if (Intrinsics.areEqual(str2, poiBundle.poiId) && (viewLJJJJZI = LJJJJZI(R.id.tw5)) != null && viewLJJJJZI.getVisibility() == 8) {
            this.x = event.LIZLLL;
            LJJJLIIL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiRecommendDitoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
        this.w = new LinkedHashMap();
        this.D = new LinkedHashSet();
        this.E = true;
    }
}
