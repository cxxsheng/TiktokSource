package com.bytedance.locallife.poi.view.mall.view;

import X.C0XNL;
import X.C1015280cPz;
import X.C1909040zfX;
import X.C1909230zfq;
import X.C1914200znr;
import X.C1914210zns;
import X.C20744915zo;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.common.number.NumberFormatUtilKt;
import com.bytedance.locallife.dito.baseview.RoundLinearLayout;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.poi.newdetail.widget.CircleImageView;
import com.bytedance.locallife.poi.view.mall.model.CommonSpuInfo;
import com.bytedance.locallife.poi.view.mall.model.MallPoiCell;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiMallCellDitoView extends BaseDitoView<C1909040zfX> {
    public static int V0 = -1;
    public static int b1 = -1;
    public static int g1 = -1;
    public TextView A;
    public DuxTextView B;
    public DuxTextView C;
    public DuxTextView D;
    public DuxTextView E;
    public DuxTextView F;
    public DuxTextView G;
    public DuxTextView H;
    public View H0;
    public DuxTextView I;

    /* renamed from: J, reason: collision with root package name */
    public SmartImageView f8062J;
    public CircleImageView K;
    public RoundLinearLayout L;
    public final C1914210zns L0;
    public RoundLinearLayout M;
    public RoundLinearLayout N;

    /* renamed from: O, reason: collision with root package name */
    public LinearLayout f8063O;
    public DuxTextView P;
    public final C1914210zns P0;
    public DuxTextView Q;
    public DuxTextView R;
    public DuxTextView S;
    public SmartImageView T;
    public TextView U;
    public LinearLayout V;
    public LinearLayout W;
    public long v;
    public long w;
    public PoiBundle x;
    public PoiBundle y;
    public Long z;

    /* JADX WARN: Removed duplicated region for block: B:182:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x05ed  */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2104
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.view.mall.view.PoiMallCellDitoView.LJJIL():void");
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onPause() {
        super.onPause();
        this.z = null;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.L0.LIZJ();
        this.P0.LIZJ();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        b1 = -1;
        g1 = -1;
        V0 = -1;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L0.LIZIZ();
        this.P0.LIZIZ();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJI() {
        super.LJJJI();
        C1914200znr c1914200znr = this.L0.LIZ;
        synchronized (c1914200znr) {
            c1914200znr.LJ = true;
            c1914200znr.LJI = false;
            c1914200znr.LJII = false;
            QmiHandler.removeMessages2(c1914200znr.LJIIIIZZ, 1);
        }
        this.P0.LIZ();
    }

    public final String getPoiDeviceSameCityM() {
        MallPoiCell mallPoiCellLIZJ;
        String distanceM;
        if (HostServiceUtilsKt.LJJIIZI().LIZLLL()) {
            C1909040zfX model = getModel();
            if (model == null || (mallPoiCellLIZJ = model.LIZJ()) == null || (distanceM = mallPoiCellLIZJ.getDistanceM()) == null) {
                return "";
            }
            return distanceM;
        }
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() throws JSONException {
        PoiBundle poiBundle;
        super.onCreate();
        this.z = Long.valueOf(SystemClock.elapsedRealtime());
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2d50, this);
        Object obj = getDitoViewModel().A.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.x = poiBundle;
        Object obj2 = getDitoViewModel().A.get("flag_mall_poi_cell_add_property_to_Fps");
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(obj2, bool)) {
            getDitoViewModel().A.put("flag_mall_poi_cell_add_property_to_Fps", bool);
            MutableLiveData mutableLiveDataLJJJJZI = getDataCenter().LJJJJZI(1, "dito_fps_update_property");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "hasMallPoiCell");
            jSONObject.put("value", true);
            mutableLiveDataLJJJJZI.setValue(jSONObject);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xjv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.seckill_time)");
        this.A = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xz9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.tv_poi_name)");
        this.B = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1q__res_0x7f0ab47a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.tv_backend_type)");
        this.C = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1qs_res_0x7f0ab465);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.tv_ave_price)");
        this.D = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1_q_res_0x7f0ab7ff);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.tv_floor)");
        this.E = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._228_res_0x7f0abca4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(R.id.tv_rank_text)");
        this.F = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._23__res_0x7f0abcd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(R.id.tv_recommend_percent)");
        this.G = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2yh_res_0x7f0abbe6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(R.id.tv_poi_label)");
        this.H = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2fa_res_0x7f0ab8df);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(R.id.tv_highlight_review)");
        this.I = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3aa_res_0x7f0abe66);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(R.id.tv_spu_desc)");
        this.P = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3ae_res_0x7f0abe6a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(R.id.tv_spu_price)");
        this.Q = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3ab_res_0x7f0abe67);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(R.id.tv_spu_discount)");
        this.R = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3ac_res_0x7f0abe68);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(R.id.tv_spu_origin_price)");
        this.S = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nke);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(R.id.iv_spu_icon)");
        this.T = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xjw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(R.id.seckill_words)");
        this.U = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.llp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(R.id.img_poi_cover)");
        this.f8062J = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ljq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(R.id.img_avatar)");
        this.K = (CircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xju);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(R.id.seckill_layout)");
        this.V = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c_i_res_0x7f0a194c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(R.id.cell_view)");
        this.W = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t6h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(R.id.poi_mall_cell_split_line)");
        this.H0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k3q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(R.id.identify_container)");
        this.L = (RoundLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vc8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(R.id.rank_container)");
        this.M = (RoundLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ee7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "findViewById(R.id.comments_container)");
        this.N = (RoundLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yvs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24, "findViewById(R.id.spu_container)");
        this.f8063O = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24;
    }

    public final String LJJJJJ(long j) {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 165);
        long j2 = 100;
        if (j % j2 == 0) {
            strLIZ = String.valueOf(j / j2);
        } else if (j % 10 == 0) {
            strLIZ = NumberFormatUtilKt.LIZ(j / 100, 1);
        } else {
            strLIZ = NumberFormatUtilKt.LIZ(j / 100, 2);
        }
        sb.append(strLIZ);
        return StringBuilderCache.release(sb);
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.v.ma.v.poi221", "com_bytedance_locallife_poi_view_mall_view_PoiMallCellDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final String LJJJJIZL(JSONObject jSONObject) {
        String strOptString;
        String str = null;
        if (jSONObject != null && (strOptString = jSONObject.optString("life_mall_filter_session_id")) != null && strOptString.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strOptString);
            sb.append(getPosition() + 1);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        PoiBundle poiBundle = this.x;
        if (poiBundle != null) {
            str = poiBundle.enterId;
        }
        sb2.append(str);
        sb2.append(getPosition() + 1);
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJIL(int i) {
        MallPoiCell mallPoiCellLIZJ;
        PoiBundle poiBundle;
        String str;
        String str2;
        String reqId;
        String sortId;
        String str3;
        String str4;
        String strOptString;
        String str5;
        String str6;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String strOptString5;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        MallPoiCell mallPoiCellLIZJ2;
        MallPoiCell mallPoiCellLIZJ3;
        String sortSessionId;
        MallPoiCell mallPoiCellLIZJ4;
        MallPoiCell mallPoiCellLIZJ5;
        MallPoiCell mallPoiCellLIZJ6;
        List<CommonSpuInfo> spuInfo;
        super.LJJJIL(i);
        C1909040zfX model = getModel();
        if (model != null && (mallPoiCellLIZJ = model.LIZJ()) != null && !mallPoiCellLIZJ.getHasMobShow() && getGlobalVisibleRect(new Rect()) && (poiBundle = this.x) != null && (str = poiBundle.sessionId) != null) {
            JSONObject jSONObjectLIZJ = HostServiceUtilsKt.LJJJJL().LIZJ(str);
            String strLJJJJIZL = LJJJJIZL(jSONObjectLIZJ);
            PoiBundle poiBundle2 = this.x;
            PoiBundle poiBundle3 = this.y;
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("rank", String.valueOf(getPosition() + 1));
            C1909040zfX model2 = getModel();
            if (model2 != null && (mallPoiCellLIZJ6 = model2.LIZJ()) != null && (spuInfo = mallPoiCellLIZJ6.getSpuInfo()) != null && spuInfo.isEmpty()) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            pairArr[1] = TuplesKt.to("has_service", str2);
            C1909040zfX model3 = getModel();
            String str19 = "";
            if (model3 == null || (mallPoiCellLIZJ5 = model3.LIZJ()) == null || (reqId = mallPoiCellLIZJ5.getReqId()) == null) {
                reqId = "";
            }
            pairArr[2] = TuplesKt.to("req_id", reqId);
            C1909040zfX model4 = getModel();
            if (model4 == null || (mallPoiCellLIZJ4 = model4.LIZJ()) == null || (sortId = mallPoiCellLIZJ4.getSortId()) == null) {
                sortId = "";
            }
            pairArr[3] = TuplesKt.to("sort_id", sortId);
            C1909040zfX model5 = getModel();
            if (model5 != null && (mallPoiCellLIZJ3 = model5.LIZJ()) != null && (sortSessionId = mallPoiCellLIZJ3.getSortSessionId()) != null) {
                str19 = sortSessionId;
            }
            pairArr[4] = TuplesKt.to("sort_session_id", str19);
            pairArr[5] = TuplesKt.to("poi_device_distance_m", getPoiDeviceSameCityM());
            pairArr[6] = TuplesKt.to("life_mall_poi_show_id", strLJJJJIZL);
            Map extraParams = MapsKt__MapsKt.mutableMapOf(pairArr);
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            C1909230zfq c1909230zfq = new C1909230zfq();
            c1909230zfq.LJ("enter_from", "life_mall_channel");
            if (poiBundle2 != null) {
                str3 = poiBundle2.cityCode;
            } else {
                str3 = null;
            }
            c1909230zfq.LJ("channel_city", str3);
            if (poiBundle2 != null) {
                str4 = poiBundle2.enterId;
            } else {
                str4 = null;
            }
            c1909230zfq.LJ("life_mall_session_id", str4);
            if (jSONObjectLIZJ != null) {
                strOptString = jSONObjectLIZJ.optString("life_mall_filter_session_id");
            } else {
                strOptString = null;
            }
            c1909230zfq.LJ("life_mall_filter_session_id", strOptString);
            if (poiBundle3 != null) {
                str5 = poiBundle3.poiId;
            } else {
                str5 = null;
            }
            c1909230zfq.LJ("poi_id", str5);
            if (poiBundle3 != null) {
                str6 = poiBundle3.backendType;
            } else {
                str6 = null;
            }
            c1909230zfq.LJ("poi_backend_type", str6);
            c1909230zfq.LJ("poi_device_samecity", C20744915zo.LIZ(poiBundle2));
            c1909230zfq.LJ("poi_device_distance_m", (String) extraParams.get("poi_device_distance_m"));
            c1909230zfq.LJ("has_service", (String) extraParams.get("has_service"));
            c1909230zfq.LJ("rank", (String) extraParams.get("rank"));
            if (jSONObjectLIZJ != null) {
                strOptString2 = jSONObjectLIZJ.optString("rank_type");
            } else {
                strOptString2 = null;
            }
            c1909230zfq.LJ("rank_type", strOptString2);
            if (jSONObjectLIZJ != null) {
                strOptString3 = jSONObjectLIZJ.optString("hot_type");
            } else {
                strOptString3 = null;
            }
            c1909230zfq.LJ("hot_type", strOptString3);
            if (jSONObjectLIZJ != null) {
                strOptString4 = jSONObjectLIZJ.optString("region_type");
            } else {
                strOptString4 = null;
            }
            c1909230zfq.LJ("region_type", strOptString4);
            c1909230zfq.LJ("life_mall_poi_show_id", (String) extraParams.get("life_mall_poi_show_id"));
            c1909230zfq.LJ("sort_id", (String) extraParams.get("sort_id"));
            c1909230zfq.LJ("req_id", (String) extraParams.get("req_id"));
            c1909230zfq.LJ("sort_session_id", (String) extraParams.get("sort_session_id"));
            c1909230zfq.LJ("previous_enter_from", "shangchang_poi_page");
            c1909230zfq.LJ("previous_enter_method", "bottom_list");
            c1909230zfq.LJ("frontend_typecode_l1", "000000");
            c1909230zfq.LJ("to_filter_text", "全部");
            if (poiBundle2 != null) {
                str7 = poiBundle2.enterId;
            } else {
                str7 = null;
            }
            c1909230zfq.LJ("previous_page_poi_enter_id", str7);
            if (poiBundle2 != null) {
                str8 = poiBundle2.poiId;
            } else {
                str8 = null;
            }
            c1909230zfq.LJ("previous_page_poi_id", str8);
            if (poiBundle2 != null) {
                str9 = poiBundle2.backendType;
            } else {
                str9 = null;
            }
            c1909230zfq.LJ("previous_page_poi_backend_type", str9);
            c1909230zfq.LJ("previous_page_poi_device_samecity", C20744915zo.LIZ(poiBundle2));
            if (poiBundle2 != null) {
                str10 = poiBundle2.awemeid;
            } else {
                str10 = null;
            }
            c1909230zfq.LJ("group_id", str10);
            if (poiBundle2 != null) {
                str11 = poiBundle2.authorId;
            } else {
                str11 = null;
            }
            c1909230zfq.LJ("author_id", str11);
            Map<String, String> map = c1909230zfq.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
            C1015280cPz.LIZJ("life_mall_channel_poi_show", map);
            C1909040zfX model6 = getModel();
            if (model6 != null && (mallPoiCellLIZJ2 = model6.LIZJ()) != null) {
                mallPoiCellLIZJ2.setHasMobShow(true);
            }
            if (getPosition() == 0) {
                Object obj = getDitoViewModel().A.get("enter_life_mall_channel");
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(obj, bool)) {
                    PoiBundle poiBundle4 = this.x;
                    C1909230zfq c1909230zfq2 = new C1909230zfq();
                    if (poiBundle4 != null) {
                        str12 = poiBundle4.cityCode;
                    } else {
                        str12 = null;
                    }
                    c1909230zfq2.LJ("channel_city", str12);
                    if (poiBundle4 != null) {
                        str13 = poiBundle4.enterId;
                    } else {
                        str13 = null;
                    }
                    c1909230zfq2.LJ("life_mall_session_id", str13);
                    if (jSONObjectLIZJ != null) {
                        strOptString5 = jSONObjectLIZJ.optString("life_mall_filter_session_id");
                    } else {
                        strOptString5 = null;
                    }
                    c1909230zfq2.LJ("life_mall_filter_session_id", strOptString5);
                    c1909230zfq2.LJ("enter_from", "shangchang_poi_page");
                    c1909230zfq2.LJ("enter_method", "bottom_list");
                    c1909230zfq2.LJ("frontend_typecode_l1", "000000");
                    c1909230zfq2.LJ("to_filter_text", "全部");
                    if (poiBundle4 != null) {
                        str14 = poiBundle4.enterId;
                    } else {
                        str14 = null;
                    }
                    c1909230zfq2.LJ("previous_page_poi_enter_id", str14);
                    if (poiBundle4 != null) {
                        str15 = poiBundle4.poiId;
                    } else {
                        str15 = null;
                    }
                    c1909230zfq2.LJ("previous_page_poi_id", str15);
                    if (poiBundle4 != null) {
                        str16 = poiBundle4.backendType;
                    } else {
                        str16 = null;
                    }
                    c1909230zfq2.LJ("previous_page_poi_backend_type", str16);
                    c1909230zfq2.LJ("previous_page_poi_device_samecity", C20744915zo.LIZ(poiBundle4));
                    if (poiBundle4 != null) {
                        str17 = poiBundle4.awemeid;
                    } else {
                        str17 = null;
                    }
                    c1909230zfq2.LJ("group_id", str17);
                    if (poiBundle4 != null) {
                        str18 = poiBundle4.authorId;
                    } else {
                        str18 = null;
                    }
                    c1909230zfq2.LJ("author_id", str18);
                    Map<String, String> map2 = c1909230zfq2.LIZ;
                    Intrinsics.checkNotNullExpressionValue(map2, "newBuilder()\n           …               .builder()");
                    C1015280cPz.LIZJ("enter_life_mall_channel", map2);
                    getDitoViewModel().A.put("enter_life_mall_channel", bool);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiMallCellDitoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.L0 = new C1914210zns(new ALambdaS873S0100000_42(this, 117));
        this.P0 = new C1914210zns(new ALambdaS873S0100000_42(this, 118));
    }
}
