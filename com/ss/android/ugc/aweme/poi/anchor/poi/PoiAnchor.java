package com.ss.android.ugc.aweme.poi.anchor.poi;

import X.AnonymousClass1662;
import X.AnonymousClass1689;
import X.C1029690cnE;
import X.C167J;
import X.C16B0;
import X.C193I;
import X.C207688168t;
import X.C207715169u;
import X.C777240UUd;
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
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.AppLogOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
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
public abstract class PoiAnchor<VC extends AnonymousClass1689<C207715169u>, VM extends PoiViewModel> extends PoiBaseAnchor<VC, VM, C1029690cnE> {
    public static final /* synthetic */ int H = 0;
    public final Activity D;
    public final Lazy E;
    public AObjectS179S0100000_42 F;
    public volatile PoiBundle G;

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public void LJJIJ() {
    }

    public final PoiBundle LJJJJI() {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-poi_anchor_v_one_calcudistance_build_bundle_from_cache", "");
        try {
            return LJJJJIZL();
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    public abstract C777240UUd LJJJJJ();

    public abstract boolean LJJJJJL();

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public void onDestroyView() {
        super.onDestroyView();
        AObjectS179S0100000_42 aObjectS179S0100000_42 = this.F;
        if (aObjectS179S0100000_42 != null) {
            LJJIFFI().j.removeObserver(aObjectS179S0100000_42);
        }
        LJJI().reset();
        this.F = null;
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public void LIZLLL() {
        super.LIZLLL();
        PoiViewModel poiViewModel = LJIJJ().LJI;
        String str = poiViewModel.e;
        Aweme aweme = poiViewModel.d;
        if (aweme != null && CommonAdDataBaseUtils.LJJJJJL(str) && CommonAdDataBaseUtils.LJJJJL(aweme)) {
            AnonymousClass1662.LIZIZ().LJI(AwemeRawAdExtensions.LIZIZ(aweme));
        }
        this.G = null;
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable(this) { // from class: X.167z
            public CallbackRunnable _d_p;
            public final /* synthetic */ PoiAnchor<VC, VM> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PoiAnchor<VC, VM> poiAnchor = this.a;
                poiAnchor.G = poiAnchor.LJJJJI();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public void LJ() {
        super.LJ();
        AppLogOptAB.LIZJ.getClass();
        if (!AppLogOptAB.LJI()) {
            C207688168t c207688168t = new C207688168t("feed_poi_anchor_slide");
            c207688168t.LJI(LJJIFFI(), "poi_view_model");
            c207688168t.LJI(LJIJJ(), "poi_event_helper");
            c207688168t.LIZJ();
        }
    }

    public boolean LJJJJL() {
        VM vmLJJIFFI = LJJIFFI();
        vmLJJIFFI.getClass();
        boolean zLIZIZ = C16B0.LIZIZ(vmLJJIFFI.b);
        VM vmLJJIFFI2 = LJJIFFI();
        vmLJJIFFI2.getClass();
        boolean zLIZLLL = C16B0.LIZLLL(vmLJJIFFI2.b);
        if (!zLIZIZ && !zLIZLLL && !LJJIIJZLJL() && !LJJIFFI().i) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public void LJJIIZ() {
        AwemeRawAd awemeRawAdLIZIZ;
        boolean z;
        String str;
        AwemeRawAd awemeRawAdLIZIZ2;
        C1029690cnE c1029690cnELJIJJ = LJIJJ();
        PoiViewModel poiViewModel = c1029690cnELJIJJ.LJI;
        JSONObject jSONObject = poiViewModel.b;
        String str2 = poiViewModel.e;
        Aweme aweme = poiViewModel.d;
        if (jSONObject != null) {
            jSONObject.optString("request_id");
        }
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (iPoiServiceLLJJJJLIIL != null) {
            String strLJJLIIIJLJLI = "poi_point";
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
                        c1029690cnELJIJJ.LIZJ(aweme, "click", str2);
                    } else {
                        C167J.LIZ.LIZLLL(aweme, "draw_ad", "click", iPoiServiceLLJJJJLIIL.LJJLIIIJLJLI(null, c1029690cnELJIJJ.LJI.Yk1()));
                    }
                } else if (iPoiServiceLLJJJJLIIL.LJJLIIIJL(c1029690cnELJIJJ.LJI.Yk1())) {
                    if (C193I.LJIIIZ(aweme, str2)) {
                        c1029690cnELJIJJ.LIZJ(aweme, "click", str2);
                    } else {
                        C167J c167j = C167J.LIZ;
                        PoiViewModel poiViewModel2 = c1029690cnELJIJJ.LJI;
                        if (poiViewModel2.a != QUIModuleBusinessScene.FEED_LAYER_MASK) {
                            str = "draw_ad";
                        } else {
                            str = "anchor";
                        }
                        c167j.LIZLLL(aweme, str, "click", iPoiServiceLLJJJJLIIL.LJJLIIIJLJLI(c1029690cnELJIJJ.LJI.a, poiViewModel2.Yk1()));
                    }
                } else {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Boolean.valueOf(!c1029690cnELJIJJ.LJI.il1());
                    }
                    if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                        C167J.LIZ.LJFF(aweme, "draw_ad", "poi_point");
                    }
                }
            }
            if (c1029690cnELJIJJ.LJI.il1()) {
                if (aweme != null) {
                    awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ2 = null;
                }
                AnonymousClass1662.LIZIZ().LJIIIIZZ(awemeRawAdLIZIZ2);
            }
            IPoiService iPoiServiceLLJJJJLIIL2 = PoiServiceImpl.LLJJJJLIIL();
            if (iPoiServiceLLJJJJLIIL2 != null) {
                String strYk1 = c1029690cnELJIJJ.LJI.Yk1();
                if (iPoiServiceLLJJJJLIIL2.LJJLIIIJL(strYk1)) {
                    strLJJLIIIJLJLI = iPoiServiceLLJJJJLIIL2.LJJLIIIJLJLI(null, strYk1);
                }
                C167J.LIZ.LIZLLL(aweme, "draw_ad", "poi_point_click", strLJJLIIIJLJLI);
                if (C193I.LJIIJ(aweme, str2)) {
                    c1029690cnELJIJJ.LIZJ(aweme, "anchor_ad_entrance_click", str2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:320:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.poi.model.PoiBundle LJJJJIZL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor.LJJJJIZL():com.ss.android.ugc.aweme.poi.model.PoiBundle");
    }

    public final String LJJJIL(String str) throws JSONException {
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.poi11", "apunuordpar", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        if (jSONObject.has("unused_order_ids")) {
            jSONObject.put("has_unused_order_label", ProfileManager.VERSION);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject LJJJJ(com.ss.android.ugc.aweme.feed.model.Aweme r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor.LJJJJ(com.ss.android.ugc.aweme.feed.model.Aweme):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018b A[Catch: all -> 0x01a2, TryCatch #1 {all -> 0x01a2, blocks: (B:62:0x011d, B:64:0x0127, B:67:0x012c, B:71:0x013c, B:73:0x0143, B:75:0x0149, B:77:0x014f, B:79:0x0155, B:80:0x015b, B:82:0x015f, B:85:0x0166, B:87:0x016e, B:89:0x0174, B:91:0x017a, B:93:0x018b, B:94:0x0191, B:95:0x0194), top: B:219:0x011d }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a0  */
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r26) {
        /*
            Method dump skipped, instructions count: 1031
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor.onClick(android.view.View):void");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public void LJIILLIIL(JSONObject jSONObject, Aweme aweme) {
        super.LJIILLIIL(jSONObject, aweme);
        LJJI().reset();
        if (this.F == null) {
            if (this.D instanceof LifecycleOwner) {
                AObjectS179S0100000_42 aObjectS179S0100000_42 = new AObjectS179S0100000_42(this, 109);
                LJJIFFI().j.observe((LifecycleOwner) this.D, aObjectS179S0100000_42);
                this.F = aObjectS179S0100000_42;
            } else {
                PoiMobUtils.LJJIIZI(this.b, 2110, this.n, "PoiAnchor.prepare");
                throw new IllegalStateException("host activity must be a lifecycle");
            }
        }
        LJJIFFI().bl1(aweme, this.b, jSONObject);
        if (this.e == QUIModuleBusinessScene.COMMENT) {
            LJIJI();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiAnchor(ViewGroup parent, Activity activity, String eventType) {
        super(parent, eventType);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.D = activity;
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(ReportExperiment.MASK_REPORT));
    }

    public final String LJJJI(int i, int i2, String str) throws JSONException {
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.poi11", "apliftagpar", "org/json/JSONException", ProfileManager.VERSION);
            ALog.e("PoiAnchor", "appendLifeTagParam error", e);
            return str;
        }
    }
}
