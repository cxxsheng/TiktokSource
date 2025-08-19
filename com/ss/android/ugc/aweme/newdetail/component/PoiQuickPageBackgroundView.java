package com.ss.android.ugc.aweme.newdetail.component;

import X.C08JZ;
import X.C0XNL;
import X.C1002310c54;
import X.C1299540joT;
import X.C14LP;
import X.C160M;
import X.C164J;
import X.C164Q;
import X.C164U;
import X.C164W;
import X.C165J;
import X.C1909170zfk;
import X.C1909420zg9;
import X.C1918340zuX;
import X.C2320308wI;
import X.C998530byy;
import X.InterfaceC1915360zpj;
import X.InterfaceC207541163c;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageBackgroundView;
import com.ss.android.ugc.aweme.newdetail.widget.PoiDetailBgView;
import com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView;
import com.ss.android.ugc.aweme.newdetail.widget.lynx.PoiSimpleLynxView;
import com.ss.android.ugc.aweme.newdetail.widget.trip.TripPoiHeadWidget;
import com.ss.android.ugc.aweme.poi.model.HeadVideoStrict;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.aweme.poi.ui.detail.component.HeaderImageMaskView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiQuickPageBackgroundView extends BaseDitoView<C1909170zfk> {
    public boolean A;
    public FrameLayout B;
    public TripPoiHeadWidget C;
    public PoiSimpleLynxView D;
    public FrameLayout E;
    public SmartImageView F;
    public HeaderImageMaskView G;
    public PoiDetailBgView H;
    public final AObjectS179S0100000_42 H0;
    public PoiContentPlayerView I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f11425J;
    public int K;
    public boolean L;
    public boolean L0;
    public boolean M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public int f11426O;
    public boolean P;
    public int P0;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public Function1<? super Integer, Unit> V;
    public boolean V0;
    public JSONObject W;
    public InterfaceC207541163c v;
    public PoiDetail w;
    public PoiBundle x;
    public boolean y;
    public boolean z;

    private final C164J getPoiContentPlayerCallback() {
        C164Q c164q = new C164Q() { // from class: X.164P
            @Override // X.C164J
            public final void LIZ() throws JSONException {
                JSONObject jSONObjectLJIIJ = LJIIJ();
                JSONObject jSONObjectLJJJLL = this.LJ.LJJJLL();
                PoiQuickPageBackgroundView poiQuickPageBackgroundView = this.LJ;
                Boolean bool = Boolean.TRUE;
                poiQuickPageBackgroundView.LJJJJZI(1, "slide", jSONObjectLJIIJ, 0, false, false, jSONObjectLJJJLL, null, Boolean.FALSE, Boolean.FALSE, UGCMonitor.TYPE_PHOTO, Boolean.FALSE, bool, null, Boolean.FALSE, Boolean.FALSE, bool);
            }

            @Override // X.C164J
            public final void LJII(C20646215jt tagItem) throws JSONException {
                Integer numValueOf;
                String str;
                String strLJ;
                boolean z;
                List<PoiPhoto> listLIZLLL;
                PoiPhoto poiPhoto;
                Intrinsics.checkNotNullParameter(tagItem, "tagItem");
                AnonymousClass1644 anonymousClass1644LIZIZ = tagItem.LIZIZ();
                String strLIZ = null;
                if (anonymousClass1644LIZIZ != null && (listLIZLLL = anonymousClass1644LIZIZ.LIZLLL()) != null && (poiPhoto = listLIZLLL.get(0)) != null) {
                    numValueOf = Integer.valueOf(poiPhoto.mediaType);
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    str = UGCMonitor.TYPE_VIDEO;
                } else {
                    str = "pic";
                }
                C164S.LIZIZ(this.LIZ, "click", LJIIJJI(), str, tagItem.LJ(), null, LJIIL());
                AnonymousClass1644 anonymousClass1644LIZIZ2 = tagItem.LIZIZ();
                if (anonymousClass1644LIZIZ2 != null) {
                    strLJ = anonymousClass1644LIZIZ2.LJ();
                } else {
                    strLJ = null;
                }
                AnonymousClass1644 anonymousClass1644LIZIZ3 = tagItem.LIZIZ();
                if (anonymousClass1644LIZIZ3 != null) {
                    strLIZ = anonymousClass1644LIZIZ3.LIZ();
                }
                JSONObject jSONObjectLJIIJ = LJIIJ();
                if (strLIZ != null) {
                    z = true;
                } else {
                    z = false;
                }
                JSONObject jSONObjectLJJJLL = this.LJ.LJJJLL();
                PoiQuickPageBackgroundView poiQuickPageBackgroundView = this.LJ;
                Boolean bool = Boolean.TRUE;
                poiQuickPageBackgroundView.LJJJJZI(1, "click_photo", jSONObjectLJIIJ, 0, false, z, jSONObjectLJJJLL, strLIZ, Boolean.FALSE, Boolean.FALSE, strLJ, Boolean.FALSE, bool, null, Boolean.FALSE, Boolean.FALSE, bool);
            }

            @Override // X.C164J
            public final void LJFF(int i, List<C20646215jt> tabList) throws JSONException {
                boolean z;
                Intrinsics.checkNotNullParameter(tabList, "tabList");
                String strLJ = null;
                C164S.LIZIZ(this.LIZ, "click", LJIIJJI(), "tab", null, "更多", LJIIL());
                AnonymousClass1644 anonymousClass1644LIZIZ = tabList.get(i).LIZIZ();
                String strLIZ = null;
                if (anonymousClass1644LIZIZ != null) {
                    strLJ = anonymousClass1644LIZIZ.LJ();
                }
                AnonymousClass1644 anonymousClass1644LIZIZ2 = tabList.get(i).LIZIZ();
                if (anonymousClass1644LIZIZ2 != null) {
                    strLIZ = anonymousClass1644LIZIZ2.LIZ();
                }
                JSONObject jSONObjectLJIIJ = LJIIJ();
                if (strLIZ != null) {
                    z = true;
                } else {
                    z = false;
                }
                JSONObject jSONObjectLJJJLL = this.LJ.LJJJLL();
                PoiQuickPageBackgroundView poiQuickPageBackgroundView = this.LJ;
                Boolean bool = Boolean.TRUE;
                poiQuickPageBackgroundView.LJJJJZI(1, "click_arrow", jSONObjectLJIIJ, 0, false, z, jSONObjectLJJJLL, strLIZ, Boolean.FALSE, Boolean.FALSE, strLJ, Boolean.FALSE, bool, null, Boolean.FALSE, Boolean.FALSE, bool);
            }
        };
        c164q.LIZJ = this.A;
        c164q.LIZ = this.x;
        c164q.LIZIZ = getDataCenter();
        return c164q;
    }

    public final boolean LJJJLZIJ() {
        String strLJIIIIZZ;
        C165J c165jLIZJ;
        C1909170zfk model = getModel();
        if (model != null && (c165jLIZJ = model.LIZJ()) != null) {
            strLJIIIIZZ = c165jLIZJ.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        return Intrinsics.areEqual(strLJIIIIZZ, ProfileManager.VERSION);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        PoiSimpleLynxView poiSimpleLynxView;
        super.onDestroy();
        if (this.y && (poiSimpleLynxView = this.D) != null) {
            poiSimpleLynxView.LJ();
        }
        EventBusWrapper.unregister(this);
    }

    public final JSONObject LJJJLL() throws JSONException {
        C165J c165jLIZJ;
        JsonObject jsonObjectLIZ;
        JSONObject jSONObject = this.W;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C1909170zfk model = getModel();
        if (model != null && (c165jLIZJ = model.LIZJ()) != null && (jsonObjectLIZ = c165jLIZJ.LIZ()) != null) {
            try {
                Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObjectLIZ.entrySet();
                Intrinsics.checkNotNull(setEntrySet);
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    jSONObject.put((String) entry.getKey(), FastJSONObject.LIZIZ((JsonElement) entry.getValue()));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.poi122", "getri3botbari", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    public final void LJJJZ() {
        String strLJFF;
        String string;
        String str;
        C165J c165jLIZJ;
        JsonObject jsonObjectLJ;
        C165J c165jLIZJ2;
        C1909170zfk model = getModel();
        PoiExtension poiExtension = null;
        InterfaceC1915360zpj interfaceC1915360zpjLIZ = null;
        if (model != null && (c165jLIZJ2 = model.LIZJ()) != null) {
            strLJFF = c165jLIZJ2.LJFF();
        } else {
            strLJFF = null;
        }
        if (!TextUtils.isEmpty(strLJFF)) {
            this.y = true;
            PoiSimpleLynxView poiSimpleLynxView = this.D;
            if (poiSimpleLynxView != null) {
                poiSimpleLynxView.setVisibility(0);
            }
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                frameLayout.setVisibility(4);
            }
            TripPoiHeadWidget tripPoiHeadWidget = this.C;
            if (tripPoiHeadWidget != null) {
                tripPoiHeadWidget.setVisibility(4);
            }
            PoiSimpleLynxView poiSimpleLynxView2 = this.D;
            if (poiSimpleLynxView2 != null) {
                poiSimpleLynxView2.LJIIIIZZ(true, this);
            }
            PoiSimpleLynxView poiSimpleLynxView3 = this.D;
            if (poiSimpleLynxView3 != null) {
                C1909170zfk model2 = getModel();
                String str2 = "";
                if (model2 == null || (c165jLIZJ = model2.LIZJ()) == null || (jsonObjectLJ = c165jLIZJ.LJ()) == null || (string = jsonObjectLJ.toString()) == null) {
                    string = "";
                }
                PoiBundle poiBundle = this.x;
                if (poiBundle != null) {
                    str = poiBundle.sessionId;
                } else {
                    str = null;
                }
                Pair[] pairArr = new Pair[2];
                String str3 = getDitoViewModel().y.get("dito_trace_session_id");
                if (str3 != null) {
                    str2 = str3;
                }
                pairArr[0] = TuplesKt.to("trace_session_id", str2);
                pairArr[1] = TuplesKt.to("font_scale", String.valueOf(LargeFontModeService.LIZ().getCurrentFontScale()));
                Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                InterfaceC207541163c interfaceC207541163c = this.v;
                if (interfaceC207541163c != null) {
                    interfaceC1915360zpjLIZ = interfaceC207541163c.LIZ();
                }
                poiSimpleLynxView3.LIZ(strLJFF, string, str, mapMapOf, interfaceC1915360zpjLIZ);
                return;
            }
            return;
        }
        PoiSimpleLynxView poiSimpleLynxView4 = this.D;
        if (poiSimpleLynxView4 != null) {
            poiSimpleLynxView4.setVisibility(4);
        }
        FrameLayout frameLayout2 = this.E;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        TripPoiHeadWidget tripPoiHeadWidget2 = this.C;
        if (tripPoiHeadWidget2 != null) {
            tripPoiHeadWidget2.setVisibility(4);
        }
        PoiDetail poiDetail = this.w;
        if (poiDetail != null) {
            poiExtension = poiDetail.poiExtension;
        }
        setHeadBgBanners(poiExtension);
        FrameLayout frameLayout3 = this.B;
        if (frameLayout3 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout3, new ACListenerS18S0200000_4(frameLayout3, this, 269));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        View viewLIZ;
        FrameLayout frameLayout;
        PoiSimpleLynxView poiSimpleLynxView;
        TripPoiHeadWidget tripPoiHeadWidget;
        FrameLayout frameLayout2;
        SmartImageView smartImageView;
        HeaderImageMaskView headerImageMaskView;
        PoiDetailBgView poiDetailBgView;
        PoiContentPlayerView poiContentPlayerView;
        PoiBundle poiBundle;
        C1299540joT c1299540joT;
        super.onCreate();
        C2320308wI.LIZIZ(this);
        Object obj = getDitoViewModel().z.get("inflater_manager");
        PoiDetail poiDetail = null;
        if ((obj instanceof C1299540joT) && (c1299540joT = (C1299540joT) obj) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewLIZ = c1299540joT.LIZ(context, R.layout.__res_0x7f0d28a9, this);
        } else {
            viewLIZ = null;
        }
        addView(viewLIZ);
        if (viewLIZ != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.tx0);
        } else {
            frameLayout = null;
        }
        this.B = frameLayout;
        if (viewLIZ != null) {
            poiSimpleLynxView = (PoiSimpleLynxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.tx8);
        } else {
            poiSimpleLynxView = null;
        }
        this.D = poiSimpleLynxView;
        if (viewLIZ != null) {
            tripPoiHeadWidget = (TripPoiHeadWidget) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.t8c);
        } else {
            tripPoiHeadWidget = null;
        }
        this.C = tripPoiHeadWidget;
        if (viewLIZ != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.tx__res_0x7f0a82e8);
        } else {
            frameLayout2 = null;
        }
        this.E = frameLayout2;
        if (viewLIZ != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.tx1);
        } else {
            smartImageView = null;
        }
        this.F = smartImageView;
        if (viewLIZ != null) {
            headerImageMaskView = (HeaderImageMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.tx3);
        } else {
            headerImageMaskView = null;
        }
        this.G = headerImageMaskView;
        if (viewLIZ != null) {
            poiDetailBgView = (PoiDetailBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.txu);
        } else {
            poiDetailBgView = null;
        }
        this.H = poiDetailBgView;
        if (viewLIZ != null) {
            poiContentPlayerView = (PoiContentPlayerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.txd);
        } else {
            poiContentPlayerView = null;
        }
        this.I = poiContentPlayerView;
        FrameLayout frameLayout3 = this.B;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(4);
        }
        Object obj2 = getDitoViewModel().z.get("poi_bundle");
        if (obj2 instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj2;
        } else {
            poiBundle = null;
        }
        this.x = poiBundle;
        Object obj3 = getDitoViewModel().z.get("poi_detail");
        if (obj3 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj3;
        }
        this.w = poiDetail;
        boolean z = getDitoViewModel().z.get("card_style") instanceof C1909420zg9;
        PoiDetailBgView poiDetailBgView2 = this.H;
        if (poiDetailBgView2 != null && !poiDetailBgView2.c) {
            poiDetailBgView2.c = true;
            poiDetailBgView2.e = (int) UIUtils.dip2Px(poiDetailBgView2.getContext(), 0);
            poiDetailBgView2.invalidate();
        }
        EventBusWrapper.register(this);
        getDataCenter().LJJJJZ(1, "click_header_image").observe(this, new C14LP(new ALambdaS888S0100000_4(this, 599)));
        getDataCenter().LJJJJZ(1, "click_placeholder_trans").observe(this, new C14LP(new ALambdaS888S0100000_4(this, 600)));
        getDataCenter().LJJJJZ(1, "poi_bottom_bar_service_button_info").observe(this, this.H0);
        getDataCenter().LJJLIIIJL().observe(this, new C14LP(new ALambdaS926S0100000_42(this, 324)));
        getDataCenter().LJJLIIIJJIZ().observe(this, new C14LP(new ALambdaS926S0100000_42(this, 325)));
        getDataCenter().LJIJJLI().observe(this, new C14LP(new ALambdaS926S0100000_42(this, 328)));
        getDataCenter().LJJJJ().observe(this, new C14LP(new ALambdaS926S0100000_42(this, 329)));
        getDataCenter().LJJJJZ(1, "event_change_configuration").observe(this, new C14LP(new ALambdaS926S0100000_42(this, 326)));
        this.V = new ALambdaS926S0100000_42(this, 327);
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0417 A[PHI: r10
      0x0417: PHI (r10v1 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiPhoto>) = 
      (r10v0 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiPhoto>)
      (r10v6 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiPhoto>)
     binds: [B:267:0x0413, B:148:0x0214] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x045e  */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI() {
        /*
            Method dump skipped, instructions count: 1211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageBackgroundView.LJJJJI():void");
    }

    public final void LJJLIIIJ(boolean z) throws JSONException {
        this.P = z;
        MutableLiveData mutableLiveDataLJJJJZ = getDataCenter().LJJJJZ(1, "poiHeadShowPics");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("show_pics", z);
        mutableLiveDataLJJJJZ.setValue(jSONObject);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C998530byy event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TripPoiHeadWidget tripPoiHeadWidget = this.C;
        if (tripPoiHeadWidget != null) {
            TimonTransmit.android_view_View_post(tripPoiHeadWidget, new Runnable() { // from class: X.163x
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TripPoiHeadWidget tripPoiHeadWidget2 = this.a.C;
                    if (tripPoiHeadWidget2 != null) {
                        tripPoiHeadWidget2.LJ();
                    }
                }
            });
        }
        PoiContentPlayerView poiContentPlayerView = this.I;
        if (poiContentPlayerView != null) {
            TimonTransmit.android_view_View_post(poiContentPlayerView, new Runnable() { // from class: X.163y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PoiContentPlayerView poiContentPlayerView2 = this.a.I;
                    if (poiContentPlayerView2 != null) {
                        poiContentPlayerView2.LIZLLL();
                    }
                }
            });
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C164W event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PoiBundle poiBundle = this.x;
        if (poiBundle != null && TextUtils.equals(event.LIZ, poiBundle.sessionId)) {
            LJJJJZI(this.f11426O, "click_top_pic", null, 0, false, false, null, null, event.LIZIZ, Boolean.FALSE, UGCMonitor.TYPE_PHOTO, Boolean.FALSE, Boolean.FALSE, event.LIZJ, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.poi122", "com_ss_android_ugc_aweme_newdetail_component_PoiQuickPageBackgroundView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJLIIIJILLIZJL(int i) throws JSONException {
        int iLIZ;
        int iIntValue;
        int i2;
        Integer value = getDataCenter().LJJJI().getValue();
        if (value != null) {
            iLIZ = value.intValue();
        } else {
            iLIZ = C1918340zuX.LIZ();
        }
        int i3 = i - this.T;
        this.T = i;
        Integer value2 = getDataCenter().LJJJ().getValue();
        if (value2 != null && (iIntValue = value2.intValue()) > 0) {
            if (i3 < 0 && i < iIntValue && !this.P && this.R == 4) {
                LJJLIIIJ(true);
                return;
            }
            if (i3 > 0) {
                if (i > iLIZ && this.P && ((i2 = this.S) == 2 || i2 == 3)) {
                    LJJLIIIJ(false);
                    return;
                }
            } else if (i3 < 0 && i < iIntValue && !this.P && this.S == 3) {
                LJJLIIIJ(true);
                return;
            }
            if (i >= iLIZ || this.P) {
                return;
            }
            LJJLIIIJ(true);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C164U event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PoiBundle poiBundle = this.x;
        if (poiBundle != null && TextUtils.equals(event.LIZIZ, poiBundle.sessionId)) {
            LJJJJZI(event.LIZJ, "click_top_pic", event.LIZLLL, event.LIZ, false, event.LJ, event.LJFF, event.LJIIJJI, event.LJI, event.LJII, event.LJIIIIZZ, event.LJIIIZ, event.LJIIJ, event.LJIIL, event.LJIILIIL, event.LJIILJJIL, event.LJIILL);
        }
    }

    public final void setBackgroundCornerAccordingState(Integer num) {
        C165J c165jLIZJ;
        int i;
        if (LJJJLZIJ()) {
            C1909170zfk model = getModel();
            int i2 = 0;
            if (model != null && (c165jLIZJ = model.LIZJ()) != null && Intrinsics.areEqual(c165jLIZJ.LJII(), Boolean.TRUE)) {
                if (num != null && (num.intValue() == 7 || num.intValue() == 6)) {
                    i = 0;
                } else {
                    i = 20;
                }
                if (!this.A) {
                    i2 = i;
                }
                if (this.P0 == i2) {
                    return;
                }
                this.P0 = i2;
                setOutlineProvider(new C08JZ(DuxUnitExtensionKt.dp2px(this.P0)));
                setClipToOutline(true);
                MutableLiveData mutableLiveDataLJJJJZ = getDitoViewModel().g.LJJJJZ(1, "poi_container_corner");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("corner_dp", i2);
                mutableLiveDataLJJJJZ.setValue(jSONObject);
                invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setHeadBgBanners(com.ss.android.ugc.aweme.poi.model.PoiExtension r7) {
        /*
            r6 = this;
            r4 = 0
            if (r7 == 0) goto L44
            java.util.List<com.ss.android.ugc.aweme.poi.model.PoiPhoto> r3 = r7.photos
        L5:
            r2 = 0
            if (r3 == 0) goto L46
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L46
            com.bytedance.lighten.core.converter.BaseImageUrlModel r1 = new com.bytedance.lighten.core.converter.BaseImageUrlModel
            java.lang.Object r0 = r3.get(r2)
            com.ss.android.ugc.aweme.poi.model.PoiPhoto r0 = (com.ss.android.ugc.aweme.poi.model.PoiPhoto) r0
            com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel r0 = r0.picMedium
            if (r0 == 0) goto L1e
            java.util.List r4 = r0.getUrlList()
        L1e:
            r1.<init>(r4)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r1)
            android.content.Context r0 = r6.getContext()
            r1.with(r0)
            java.lang.String r0 = "poi_head_image"
            r1.callerId(r0)
            com.bytedance.lighten.loader.SmartImageView r0 = r6.F
            r1.into(r0)
            r1.display()
            com.bytedance.lighten.loader.SmartImageView r1 = r6.F
            X.14LO r0 = new X.14LO
            r0.<init>()
            X.C0HHR.LJ(r1, r0)
            return
        L44:
            r3 = r4
            goto L5
        L46:
            java.lang.String r5 = "header_bg_recommend_enhance_light.png"
            X.0pre r4 = X.C1532150pre.LJ
            java.lang.String r0 = r4.LIZ()
            java.lang.String r3 = "poi_refactoring_detail_header"
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GeckoUtils.getChannelPath(r0, r3)
            if (r0 == 0) goto Laa
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r4.LIZ()
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GeckoUtils.getChannelPath(r0, r3)
            r1.append(r0)
            r0 = 47
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            java.net.URI r0 = r2.toURI()
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L82
        L80:
            java.lang.String r1 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/nulojubfbvs/native/header_bg_recommend_enhance_light.png"
        L82:
            boolean r0 = X.C041T.LIZ(r1)
            if (r0 == 0) goto La9
            com.bytedance.lighten.loader.SmartImageView r0 = r6.F
            com.ss.android.ugc.aweme.base.FrescoHelper.bindImage(r0, r1)
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r6.getModel()
            if (r0 == 0) goto La9
            java.lang.Object r0 = r0.LIZJ()
            X.165J r0 = (X.C165J) r0
            if (r0 == 0) goto La9
            int r0 = r0.LJIILLIIL()
            if (r0 != 0) goto La9
            com.ss.android.ugc.aweme.poi.ui.detail.component.HeaderImageMaskView r1 = r6.G
            if (r1 == 0) goto La9
            r0 = 4
            r1.setVisibility(r0)
        La9:
            return
        Laa:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            java.lang.String r0 = " is null"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PoiGeckoUtils"
            com.ss.android.agilelogger.ALog.w(r0, r1)
            goto L80
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageBackgroundView.setHeadBgBanners(com.ss.android.ugc.aweme.poi.model.PoiExtension):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiQuickPageBackgroundView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11425J = true;
        this.R = 5;
        this.S = 5;
        this.T = 3000;
        this.H0 = new AObjectS179S0100000_42(this, 98);
    }

    public final void LJJL(String str, String str2, String str3, PoiPhoto poiPhoto, int i, int i2, Map<String, String> map) {
        String str4;
        PoiBundle poiBundle = this.x;
        if (poiBundle != null && poiBundle.enterBy75Page) {
            str4 = "75";
        } else {
            str4 = "full";
        }
        LJJLIIIIJ(str, str4, str2, str3, poiPhoto, i, i2, map);
    }

    public final void LJJLIIIIJ(String str, String str2, String str3, String str4, PoiPhoto poiPhoto, int i, int i2, Map<String, String> map) {
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        float fFloatValue;
        String str13;
        String string;
        Object objValueOf;
        PoiImageUrlModel poiImageUrlModel;
        List<String> urlList;
        Set<Map.Entry<String, String>> setEntrySet;
        PoiExtension poiExtension;
        HeadVideoStrict headVideoStrict;
        String entryDesc;
        PoiExtension poiExtension2;
        HeadVideoStrict headVideoStrict2;
        Integer userCnt;
        Float f;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        PoiBundle poiBundle = this.x;
        String str14 = null;
        if (poiBundle != null) {
            str5 = poiBundle.backendType;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", str5);
        PoiBundle poiBundle2 = this.x;
        if (poiBundle2 != null) {
            str6 = poiBundle2.poiId;
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str6);
        PoiBundle poiBundle3 = this.x;
        if (poiBundle3 != null) {
            str7 = poiBundle3.cityCode;
        } else {
            str7 = null;
        }
        boolean zLIZJ = C160M.LIZJ(str7);
        String str15 = ProfileManager.VERSION;
        if (!zLIZJ) {
            str8 = "0";
        } else {
            str8 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str8);
        PoiBundle poiBundle4 = this.x;
        if (poiBundle4 != null) {
            str9 = poiBundle4.enterId;
        } else {
            str9 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str9);
        eventMapBuilderNewBuilder.appendParam("enter_method", str3);
        PoiBundle poiBundle5 = this.x;
        if (poiBundle5 != null) {
            str10 = poiBundle5.enterMethod;
        } else {
            str10 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_method", str10);
        eventMapBuilderNewBuilder.appendParam("section_type", str4);
        if (poiPhoto != null) {
            str11 = poiPhoto.tabName;
        } else {
            str11 = null;
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", str11);
        PoiBundle poiBundle6 = this.x;
        if (poiBundle6 != null) {
            str12 = poiBundle6.from;
        } else {
            str12 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", str12);
        eventMapBuilderNewBuilder.appendParam("poi_pic_mode", this.N);
        eventMapBuilderNewBuilder.appendParam("75_full_flag", str2);
        if (poiPhoto != null && (f = poiPhoto.picScore) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        eventMapBuilderNewBuilder.appendParam("pic_score", String.valueOf(fFloatValue));
        Object objValueOf2 = "";
        if (poiPhoto == null || (str13 = poiPhoto.picSource) == null) {
            str13 = "";
        }
        eventMapBuilderNewBuilder.appendParam("pic_source", str13);
        eventMapBuilderNewBuilder.appendParam("pic_cnt", String.valueOf(i));
        eventMapBuilderNewBuilder.appendParam("pic_location", String.valueOf(i2));
        PoiDetail poiDetail = this.w;
        if (poiDetail == null || (poiExtension2 = poiDetail.poiExtension) == null || (headVideoStrict2 = poiExtension2.headVideo) == null || (userCnt = headVideoStrict2.getUserCnt()) == null || (string = userCnt.toString()) == null) {
            string = "";
        }
        eventMapBuilderNewBuilder.appendParam("check_in_nums", string);
        PoiDetail poiDetail2 = this.w;
        if (poiDetail2 == null || (poiExtension = poiDetail2.poiExtension) == null || (headVideoStrict = poiExtension.headVideo) == null || (entryDesc = headVideoStrict.getEntryDesc()) == null || entryDesc.length() == 0) {
            str15 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_check_in_video", str15);
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        eventMapBuilderNewBuilder.appendParam("product_id", "");
        if (poiPhoto != null && (poiImageUrlModel = poiPhoto.picMedium) != null && (urlList = poiImageUrlModel.getUrlList()) != null) {
            str14 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        eventMapBuilderNewBuilder.appendParam("uri", str14);
        eventMapBuilderNewBuilder.appendParam("module_location", "top_collection");
        FrameLayout frameLayout = this.E;
        if (frameLayout == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(frameLayout.getHeight());
        }
        eventMapBuilderNewBuilder.appendParam("pic_length", objValueOf);
        FrameLayout frameLayout2 = this.E;
        if (frameLayout2 != null) {
            objValueOf2 = Integer.valueOf(frameLayout2.getWidth());
        }
        eventMapBuilderNewBuilder.appendParam("pic_width", objValueOf2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6 A[PHI: r6
      0x00a6: PHI (r6v4 java.lang.String) = (r6v0 java.lang.String), (r6v5 java.lang.String) binds: [B:34:0x00a4, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ae A[PHI: r6
      0x00ae: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String), (r6v4 java.lang.String) binds: [B:34:0x00a4, B:36:0x00a8, B:38:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2 A[PHI: r5 r6
      0x00b2: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:40:0x00b0, B:38:0x00ac] A[DONT_GENERATE, DONT_INLINE]
      0x00b2: PHI (r6v3 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String) binds: [B:40:0x00b0, B:38:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZI(int r45, java.lang.String r46, org.json.JSONObject r47, int r48, boolean r49, boolean r50, org.json.JSONObject r51, java.lang.String r52, java.lang.Boolean r53, java.lang.Boolean r54, java.lang.String r55, java.lang.Boolean r56, java.lang.Boolean r57, java.util.List<com.ss.android.ugc.aweme.poi.model.AlbumTabListModel> r58, java.lang.Boolean r59, java.lang.Boolean r60, java.lang.Boolean r61) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageBackgroundView.LJJJJZI(int, java.lang.String, org.json.JSONObject, int, boolean, boolean, org.json.JSONObject, java.lang.String, java.lang.Boolean, java.lang.Boolean, java.lang.String, java.lang.Boolean, java.lang.Boolean, java.util.List, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean):void");
    }
}
