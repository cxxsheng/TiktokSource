package com.ss.android.ugc.aweme.poi.anchor.v2.poi;

import X.AnonymousClass1662;
import X.AnonymousClass1689;
import X.C1025120cfr;
import X.C1029710cnG;
import X.C167J;
import X.C16B0;
import X.C193I;
import X.C207688168t;
import X.C207715169u;
import Y.AObjectS179S0100000_42;
import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedServiceImpl;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.AppLogOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class PoiAnchorV2<VC extends AnonymousClass1689<C207715169u>, VM extends PoiViewModelV2> extends BaseAnchorV2<VC, VM, C1029710cnG> {
    public final Activity A;
    public final Lazy B;
    public AObjectS179S0100000_42 C;
    public volatile PoiBundle D;

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public void LJJIIZI() {
    }

    public final PoiBundle LJJJIL() {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-poi_anchor_v_one_calcudistance_build_bundle_from_cache", "");
        try {
            return LJJJJ();
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    public abstract boolean LJJJJI();

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public void onDestroyView() {
        super.onDestroyView();
        ThreadUtils.runOnUiThread(new Runnable(this) { // from class: X.167y
            public CallbackRunnable _d_p;
            public final /* synthetic */ PoiAnchorV2<VC, VM> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PoiAnchorV2<VC, VM> poiAnchorV2 = this.a;
                AObjectS179S0100000_42 aObjectS179S0100000_42 = poiAnchorV2.C;
                if (aObjectS179S0100000_42 != null) {
                    ((PoiViewModelV2) poiAnchorV2.LJJI()).j.removeObserver(aObjectS179S0100000_42);
                }
                this.a.C = null;
            }
        });
        LJJ().reset();
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public void LIZLLL() {
        super.LIZLLL();
        PoiViewModelV2 poiViewModelV2 = LJIJI().LJI;
        String str = poiViewModelV2.e;
        Aweme aweme = poiViewModelV2.d;
        if (aweme != null && CommonAdDataBaseUtils.LJJJJJL(str) && CommonAdDataBaseUtils.LJJJJL(aweme)) {
            AnonymousClass1662.LIZIZ().LJI(AwemeRawAdExtensions.LIZIZ(aweme));
        }
        this.D = null;
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable(this) { // from class: X.1680
            public CallbackRunnable _d_p;
            public final /* synthetic */ PoiAnchorV2<VC, VM> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PoiAnchorV2<VC, VM> poiAnchorV2 = this.a;
                poiAnchorV2.D = poiAnchorV2.LJJJIL();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public void LJ() {
        super.LJ();
        AppLogOptAB.LIZJ.getClass();
        if (!AppLogOptAB.LJI()) {
            C207688168t c207688168t = new C207688168t("feed_poi_anchor_slide");
            c207688168t.LJI(LJJI(), "poi_view_model");
            c207688168t.LJI(LJIJI(), "poi_event_helper");
            c207688168t.LIZJ();
        }
    }

    public final boolean LJJJJIZL() {
        VM vmLJJI = LJJI();
        vmLJJI.getClass();
        boolean zLIZIZ = C16B0.LIZIZ(vmLJJI.b);
        VM vmLJJI2 = LJJI();
        vmLJJI2.getClass();
        boolean zLIZLLL = C16B0.LIZLLL(vmLJJI2.b);
        if (!zLIZIZ && !zLIZLLL && !LJJIIJ() && !LJJI().i) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:305:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.poi.model.PoiBundle LJJJJ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2.LJJJJ():com.ss.android.ugc.aweme.poi.model.PoiBundle");
    }

    public final String LJJJ(String str) throws JSONException {
        boolean z;
        JSONObject jSONObject;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.v2.p.poi10", "apunuordpar", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        if (jSONObject.has("unused_order_ids")) {
            jSONObject.put("has_unused_order_label", ProfileManager.VERSION);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public void LJJIIJZLJL(Integer num) {
        AwemeRawAd awemeRawAdLIZIZ;
        boolean z;
        String str;
        String strLJJLIIIJLJLI;
        AwemeRawAd awemeRawAdLIZIZ2;
        C1029710cnG c1029710cnGLJIJI = LJIJI();
        PoiViewModelV2 poiViewModelV2 = c1029710cnGLJIJI.LJI;
        JSONObject jSONObject = poiViewModelV2.b;
        String str2 = poiViewModelV2.e;
        Aweme aweme = poiViewModelV2.d;
        if (jSONObject != null) {
            jSONObject.optString("request_id");
        }
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (iPoiServiceLLJJJJLIIL != null) {
            if (Intrinsics.areEqual(str2, "homepage_hot") || Intrinsics.areEqual(str2, "homepage_fresh") || Intrinsics.areEqual(str2, "homepage_life") || Intrinsics.areEqual(str2, "homepage_follow") || C193I.LJIIJJI(str2) || Intrinsics.areEqual(str2, "sign_coin_video_page") || AdDetailFeedServiceImpl.LIZLLL().LIZJ(str2)) {
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getOriginalSystemOrigin() == 72) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getExternalAction() == 63) {
                    if (C193I.LJIIJ(aweme, str2)) {
                        c1029710cnGLJIJI.LIZJ(aweme, "click", str2);
                    } else {
                        C167J.LIZ.LJ(aweme, "draw_ad", "click", iPoiServiceLLJJJJLIIL.LJJLIIIJLJLI(null, c1029710cnGLJIJI.LJI.Yk1()));
                    }
                } else if (iPoiServiceLLJJJJLIIL.LJJLIIIJL(c1029710cnGLJIJI.LJI.Yk1())) {
                    if (C193I.LJIIIZ(aweme, str2)) {
                        c1029710cnGLJIJI.LIZJ(aweme, "click", str2);
                    } else {
                        C167J c167j = C167J.LIZ;
                        PoiViewModelV2 poiViewModelV22 = c1029710cnGLJIJI.LJI;
                        if (poiViewModelV22.a != QUIModuleBusinessScene.FEED_LAYER_MASK) {
                            str = "draw_ad";
                        } else {
                            str = "anchor";
                        }
                        c167j.LJ(aweme, str, "click", iPoiServiceLLJJJJLIIL.LJJLIIIJLJLI(c1029710cnGLJIJI.LJI.a, poiViewModelV22.Yk1()));
                    }
                } else {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Boolean.valueOf(!c1029710cnGLJIJI.LJI.il1());
                    }
                    if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                        C167J.LIZ.LJI(aweme, "draw_ad");
                    }
                }
            }
            if (c1029710cnGLJIJI.LJI.il1()) {
                if (aweme != null) {
                    awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ2 = null;
                }
                AnonymousClass1662.LIZIZ().LJIIIIZZ(awemeRawAdLIZIZ2);
            }
            IPoiService iPoiServiceLLJJJJLIIL2 = PoiServiceImpl.LLJJJJLIIL();
            if (iPoiServiceLLJJJJLIIL2 != null) {
                String strYk1 = c1029710cnGLJIJI.LJI.Yk1();
                if (iPoiServiceLLJJJJLIIL2.LJJLIIIJL(strYk1)) {
                    strLJJLIIIJLJLI = iPoiServiceLLJJJJLIIL2.LJJLIIIJLJLI(null, strYk1);
                } else {
                    strLJJLIIIJLJLI = "poi_point";
                }
                C167J.LIZ.LJ(aweme, "draw_ad", "poi_point_click", strLJJLIIIJLJLI);
                if (C193I.LJIIJ(aweme, str2)) {
                    c1029710cnGLJIJI.LIZJ(aweme, "anchor_ad_entrance_click", str2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject LJJJI(com.ss.android.ugc.aweme.feed.model.Aweme r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2.LJJJI(com.ss.android.ugc.aweme.feed.model.Aweme):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01db A[Catch: all -> 0x01f2, TryCatch #1 {all -> 0x01f2, blocks: (B:86:0x016d, B:88:0x0177, B:91:0x017c, B:95:0x018c, B:97:0x0193, B:99:0x0199, B:101:0x019f, B:103:0x01a5, B:104:0x01ab, B:106:0x01af, B:109:0x01b6, B:111:0x01be, B:113:0x01c4, B:115:0x01ca, B:117:0x01db, B:118:0x01e1, B:119:0x01e4), top: B:244:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018a  */
    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r26) {
        /*
            Method dump skipped, instructions count: 1114
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2.onClick(android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiAnchorV2(ViewGroup parent, Activity activity, String eventType) {
        super(parent, eventType);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.A = activity;
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(246));
    }

    public final String LJJIZ(int i, int i2, String str) throws JSONException {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put("life_label_type", i);
            jSONObject.put("life_subtype", i2);
            str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            return str;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.v2.p.poi10", "apliftagpar", "org/json/JSONException", ProfileManager.VERSION);
            ALog.e("PoiAnchor", "appendLifeTagParam error", e);
            return str;
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public void LJIIJ(Aweme aweme, JSONObject jSONObject, C1025120cfr c1025120cfr) {
        super.LJIIJ(aweme, jSONObject, c1025120cfr);
        LJJ().reset();
        if (this.C == null) {
            if (this.A instanceof LifecycleOwner) {
                AObjectS179S0100000_42 aObjectS179S0100000_42 = new AObjectS179S0100000_42(this, 131);
                LJJI().j.observe((LifecycleOwner) this.A, aObjectS179S0100000_42);
                this.C = aObjectS179S0100000_42;
            } else {
                PoiMobUtilsV2.LJIIL(this.b, 2110, this.k, "PoiAnchor.prepare");
                throw new IllegalStateException("host activity must be a lifecycle");
            }
        }
        LJJI().al1(aweme, this.b, jSONObject);
        if (this.d == QUIModuleBusinessScene.COMMENT) {
            LJIJ();
        }
    }
}
