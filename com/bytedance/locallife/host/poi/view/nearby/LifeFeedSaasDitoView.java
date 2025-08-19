package com.bytedance.locallife.host.poi.view.nearby;

import X.C021S;
import X.C03H0;
import X.C0XNL;
import X.C1007100cCn;
import X.C1007110cCo;
import X.C16WO;
import X.C16WQ;
import X.C977030bQI;
import X.C991020bmr;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikePageInitData;
import com.bytedance.locallife.aweme.groupon.guesslike.exp.LifeGuessLikeSkeletonExp;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.view.ListEdge;
import com.bytedance.locallife.dito.view.NestedJudgmentEdge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class LifeFeedSaasDitoView extends BaseDitoView<LifeFeedSaasDitoModel> implements C16WQ {
    public final Lazy A;
    public GuessLikeContainer v;
    public GuessLikeRecyclerView w;
    public C1007110cCo x;
    public final long y;
    public final String z;

    @Override // X.C16WQ
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.C16WQ
    public final boolean LJFF() {
        return false;
    }

    @Override // X.C16WQ
    public final boolean LJI() {
        return true;
    }

    @Override // X.C16WQ
    public final boolean LJIIJ() {
        return true;
    }

    @Override // X.C16WQ
    public final boolean LJIILIIL() {
        return false;
    }

    @Override // X.C16WQ
    public final List<C16WO> LJIIZILJ() {
        return null;
    }

    @Override // X.C16WQ
    public final void LJIJ() {
    }

    @Override // X.C16WQ
    public final NestedJudgmentEdge LJIILJJIL() {
        return NestedJudgmentEdge.Both;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        super.LJJIL();
    }

    @Override // X.C16WQ
    public View getNestedScrollTarget() {
        return this.w;
    }

    @Override // X.C16WQ
    public View getNestedContainerView() {
        return (View) this.A.getValue();
    }

    @Override // X.C16WQ
    public String getNodeTagWhenNestedScroll() {
        LifeFeedSaasDitoModel model = getModel();
        if (model != null) {
            return model.LIZIZ.LIZIZ;
        }
        return null;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onPause() {
        super.onPause();
        GuessLikeContainer guessLikeContainer = this.v;
        if (guessLikeContainer != null) {
            guessLikeContainer.LJIJJLI();
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onResume() {
        super.onResume();
        GuessLikeContainer guessLikeContainer = this.v;
        if (guessLikeContainer != null) {
            guessLikeContainer.LJIJJ();
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() throws JSONException {
        GuessLikeRecyclerView recyclerView;
        String strLIZJ;
        String strLIZ;
        String strOptString;
        C977030bQI c977030bQILIZJ;
        Map<String, Object> mapLIZLLL;
        DitoViewModel ditoViewModel;
        DitoFragment ditoFragment;
        GuessLikeContainer guessLikeContainer;
        boolean z;
        super.onCreate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d14f8, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, ScreenUtils.getFullScreenHeight(getContext())));
        this.v = (GuessLikeContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root);
        LifeFeedSaasDitoModel model = getModel();
        if (model != null && (ditoViewModel = model.LIZ) != null && (ditoFragment = ditoViewModel.a) != null && (guessLikeContainer = this.v) != null) {
            if (((Number) LifeGuessLikeSkeletonExp.LIZ.getValue()).intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            guessLikeContainer.LJJ(ditoFragment, ditoFragment, new C991020bmr(true, z, 248));
        }
        GuessLikeContainer guessLikeContainer2 = this.v;
        JSONObject jSONObject = null;
        if (guessLikeContainer2 != null) {
            recyclerView = guessLikeContainer2.getRecyclerView();
        } else {
            recyclerView = null;
        }
        this.w = recyclerView;
        if (recyclerView != null) {
            C1007110cCo c1007110cCo = new C1007110cCo(recyclerView);
            this.x = c1007110cCo;
            recyclerView.setScrollStrategy(c1007110cCo);
        }
        String str = getDitoViewModel().z.get("dito_trace_session_id");
        if (str != null) {
            jSONObject = PoiServiceImpl.LLJJJJLIIL().LIZJ(str);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LifeFeedSaasDitoModel model2 = getModel();
        if (model2 != null && (c977030bQILIZJ = model2.LIZJ()) != null && (mapLIZLLL = c977030bQILIZJ.LIZLLL()) != null) {
            linkedHashMap.putAll(mapLIZLLL);
        }
        if (jSONObject != null && (strOptString = jSONObject.optString("life_extra_info")) != null && strOptString.length() != 0) {
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                if (jSONObject2.has(this.z)) {
                    Object obj = jSONObject2.get(this.z);
                    if (!(obj instanceof String)) {
                        linkedHashMap.put(this.z, C021S.LJIIIIZZ(obj));
                    } else {
                        linkedHashMap.put(this.z, obj);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.nea.LifeFeedSaasDitoView", "oc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        linkedHashMap2.put("sessionObject", jSONObject);
        LifeFeedSaasDitoModel model3 = getModel();
        if (model3 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(model3.LIZIZ.LIZIZ);
            sb.append("_view_create");
            model3.LIZ.A.put(StringBuilderCache.release(sb), Boolean.TRUE);
            Map<String, Object> mapLJIIJJI = model3.LJIIJJI(model3.LIZ);
            C977030bQI c977030bQILIZJ2 = model3.LIZJ();
            String str2 = "";
            if (c977030bQILIZJ2 == null || (strLIZJ = c977030bQILIZJ2.LIZJ()) == null) {
                strLIZJ = "";
            }
            C977030bQI c977030bQILIZJ3 = model3.LIZJ();
            if (c977030bQILIZJ3 != null && (strLIZ = c977030bQILIZJ3.LIZ()) != null) {
                str2 = strLIZ;
            }
            GuessLikePageInitData guessLikePageInitData = new GuessLikePageInitData(strLIZJ, str2, model3.LJIIJ, mapLJIIJJI, linkedHashMap, str, linkedHashMap2);
            GuessLikeContainer guessLikeContainer3 = this.v;
            if (guessLikeContainer3 != null) {
                guessLikeContainer3.setInitData(guessLikePageInitData);
            }
        }
        getDataCenter().LJJIII().observeForever(new C03H0(new ALambdaS907S0100000_23(this, 179)));
        getDataCenter().LJJJJLL().observe(this, new C03H0(new ALambdaS907S0100000_23(this, 180)));
        getDataCenter().LJJJJZ().observe(this, new C03H0(new ALambdaS907S0100000_23(this, 181)));
    }

    @Override // X.C16WQ
    public final RecyclerView LJIILL(View view) {
        return C1007100cCn.LIZ(this, view);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.nea.LifeFeedSaasDitoView", "com_bytedance_locallife_host_poi_view_nearby_LifeFeedSaasDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static long LJJJJIZL(LifeFeedSaasDitoView lifeFeedSaasDitoView, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        lifeFeedSaasDitoView.getClass();
        return jCurrentTimeMillis - (jElapsedRealtime - j);
    }

    @Override // X.C16WQ
    public final void LJJI(RecyclerView rv, ListEdge listEdge, int i) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(listEdge, "listEdge");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeFeedSaasDitoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.y = System.currentTimeMillis();
        this.z = "homepagelife_enter_info";
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 170));
    }
}
