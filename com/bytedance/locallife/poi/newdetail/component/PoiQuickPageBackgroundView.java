package com.bytedance.locallife.poi.newdetail.component;

import X.AnonymousClass0968;
import X.C08JW;
import X.C096Q;
import X.C096R;
import X.C0XNL;
import X.C1001440c3f;
import X.C1015280cPz;
import X.C1018920cVr;
import X.C164U;
import X.C164W;
import X.C165K;
import X.C1897320zMd;
import X.C1909000zfT;
import X.C1909230zfq;
import X.C1912220zkf;
import X.C1914320zo3;
import X.C1918330zuW;
import X.C207566164b;
import X.C207611165u;
import X.C677520Qb5;
import X.InterfaceC1492840oqF;
import X.InterfaceC1493690orc;
import X.InterfaceC1897310zMc;
import X.InterfaceC1915310zpe;
import X.InterfaceC1918360zuZ;
import X.InterfaceC207586164v;
import X.InterfaceC207658167p;
import X.InterfaceC20787516Fy;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS174S0100000_37;
import Y.AObserverS238S0100000_4;
import Y.AObserverS267S0100000_37;
import Y.AObserverS271S0100000_42;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.ability.model.AbilityEnum;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiExtension;
import com.bytedance.locallife.poi.dito.poi.ui.HeaderImageMaskView;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageBackgroundView;
import com.bytedance.locallife.poi.newdetail.widget.PoiDetailBgView;
import com.bytedance.locallife.poi.newdetail.widget.contentplayer.PoiContentPlayerView;
import com.bytedance.locallife.poi.newdetail.widget.lynx.PoiSimpleLynxView;
import com.bytedance.locallife.poi.newdetail.widget.trip.TripPoiHeadWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import com.ss.android.ugc.aweme.poi.model.HeadVideoStrict;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiQuickPageBackgroundView extends BaseDitoView<C1909000zfT> implements InterfaceC20787516Fy {
    public boolean A;
    public boolean B;
    public FrameLayout C;
    public TripPoiHeadWidget D;
    public PoiSimpleLynxView E;
    public FrameLayout F;
    public SmartImageView G;
    public HeaderImageMaskView H;
    public JSONObject H0;
    public PoiDetailBgView I;

    /* renamed from: J, reason: collision with root package name */
    public PoiContentPlayerView f8041J;
    public boolean K;
    public int L;
    public final AObjectS174S0100000_37 L0;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public int f8042O;
    public int P;
    public final AnonymousClass0968 P0;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public int V;
    public boolean V0;
    public Function1<? super Integer, Unit> W;
    public int b1;
    public boolean g1;
    public InterfaceC1918360zuZ v;
    public PoiDetail w;
    public PoiBundle x;
    public String y;
    public boolean z;

    @Override // X.InterfaceC20787516Fy
    public final void BJ() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void kd() {
    }

    private final InterfaceC207586164v getPoiContentPlayerCallback() {
        C207566164b c207566164b = new C207566164b() { // from class: X.164i
            @Override // X.InterfaceC207586164v
            public final void LIZ() throws JSONException {
                JSONObject jSONObjectLJIIJ = LJIIJ();
                JSONObject jSONObjectLJJJJJL = this.LJ.LJJJJJL();
                PoiQuickPageBackgroundView poiQuickPageBackgroundView = this.LJ;
                Boolean bool = Boolean.TRUE;
                poiQuickPageBackgroundView.LJJJJIZL(1, "slide", jSONObjectLJIIJ, 0, false, false, jSONObjectLJJJJJL, null, Boolean.FALSE, Boolean.FALSE, UGCMonitor.TYPE_PHOTO, Boolean.FALSE, bool, null, Boolean.FALSE, Boolean.FALSE, bool);
            }

            @Override // X.C207566164b, X.InterfaceC207586164v
            public final void LJII(C20646115js tagItem) throws JSONException {
                String strLJ;
                boolean z;
                Intrinsics.checkNotNullParameter(tagItem, "tagItem");
                super.LJII(tagItem);
                AnonymousClass1645 anonymousClass1645LIZIZ = tagItem.LIZIZ();
                String strLIZ = null;
                if (anonymousClass1645LIZIZ != null) {
                    strLJ = anonymousClass1645LIZIZ.LJ();
                } else {
                    strLJ = null;
                }
                AnonymousClass1645 anonymousClass1645LIZIZ2 = tagItem.LIZIZ();
                if (anonymousClass1645LIZIZ2 != null) {
                    strLIZ = anonymousClass1645LIZIZ2.LIZ();
                }
                JSONObject jSONObjectLJIIJ = LJIIJ();
                if (strLIZ != null) {
                    z = true;
                } else {
                    z = false;
                }
                JSONObject jSONObjectLJJJJJL = this.LJ.LJJJJJL();
                PoiQuickPageBackgroundView poiQuickPageBackgroundView = this.LJ;
                Boolean bool = Boolean.TRUE;
                poiQuickPageBackgroundView.LJJJJIZL(1, "click_photo", jSONObjectLJIIJ, 0, false, z, jSONObjectLJJJJJL, strLIZ, Boolean.FALSE, Boolean.FALSE, strLJ, Boolean.FALSE, bool, null, Boolean.FALSE, Boolean.FALSE, bool);
            }

            @Override // X.C207566164b, X.InterfaceC207586164v
            public final void LJFF(int i, List<C20646115js> tabList) throws JSONException {
                String strLJ;
                boolean z;
                Intrinsics.checkNotNullParameter(tabList, "tabList");
                super.LJFF(i, tabList);
                AnonymousClass1645 anonymousClass1645LIZIZ = tabList.get(i).LIZIZ();
                String strLIZ = null;
                if (anonymousClass1645LIZIZ != null) {
                    strLJ = anonymousClass1645LIZIZ.LJ();
                } else {
                    strLJ = null;
                }
                AnonymousClass1645 anonymousClass1645LIZIZ2 = tabList.get(i).LIZIZ();
                if (anonymousClass1645LIZIZ2 != null) {
                    strLIZ = anonymousClass1645LIZIZ2.LIZ();
                }
                JSONObject jSONObjectLJIIJ = LJIIJ();
                if (strLIZ != null) {
                    z = true;
                } else {
                    z = false;
                }
                JSONObject jSONObjectLJJJJJL = this.LJ.LJJJJJL();
                PoiQuickPageBackgroundView poiQuickPageBackgroundView = this.LJ;
                Boolean bool = Boolean.TRUE;
                poiQuickPageBackgroundView.LJJJJIZL(1, "click_arrow", jSONObjectLJIIJ, 0, false, z, jSONObjectLJJJJJL, strLIZ, Boolean.FALSE, Boolean.FALSE, strLJ, Boolean.FALSE, bool, null, Boolean.FALSE, Boolean.FALSE, bool);
            }
        };
        c207566164b.LIZJ = this.B;
        c207566164b.LIZ = this.x;
        c207566164b.LIZIZ = getDataCenter();
        return c207566164b;
    }

    @Override // X.InterfaceC20787516Fy
    public final void L8() {
        TripPoiHeadWidget tripPoiHeadWidget = this.D;
        if (tripPoiHeadWidget != null) {
            TimonTransmit.android_view_View_post(tripPoiHeadWidget, new Runnable() { // from class: X.1651
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TripPoiHeadWidget tripPoiHeadWidget2 = this.a.D;
                    if (tripPoiHeadWidget2 != null) {
                        tripPoiHeadWidget2.LJI();
                    }
                }
            });
        }
        PoiContentPlayerView poiContentPlayerView = this.f8041J;
        if (poiContentPlayerView != null) {
            TimonTransmit.android_view_View_post(poiContentPlayerView, new Runnable() { // from class: X.1652
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PoiContentPlayerView poiContentPlayerView2 = this.a.f8041J;
                    if (poiContentPlayerView2 != null) {
                        poiContentPlayerView2.LJI();
                    }
                }
            });
        }
    }

    public final boolean LJJJJL() {
        String strLJIIIIZZ;
        C165K c165kLIZJ;
        C1909000zfT model = getModel();
        if (model != null && (c165kLIZJ = model.LIZJ()) != null) {
            strLJIIIIZZ = c165kLIZJ.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        return Intrinsics.areEqual(strLJIIIIZZ, ProfileManager.VERSION);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        PoiSimpleLynxView poiSimpleLynxView;
        super.onDestroy();
        if (this.z && (poiSimpleLynxView = this.E) != null) {
            poiSimpleLynxView.LJFF();
        }
        C207611165u.LIZJ(this);
        this.P0.LIZ(this);
    }

    public final JSONObject LJJJJJL() throws JSONException {
        C165K c165kLIZJ;
        JsonObject jsonObjectLIZ;
        JSONObject jSONObject = this.H0;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C1909000zfT model = getModel();
        if (model != null && (c165kLIZJ = model.LIZJ()) != null && (jsonObjectLIZ = c165kLIZJ.LIZ()) != null) {
            try {
                Set<Map.Entry<String, JsonElement>> entrySet = jsonObjectLIZ.entrySet();
                Intrinsics.checkNotNullExpressionValue(entrySet, "entrySet");
                Iterator<T> it = entrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    jSONObject.put((String) entry.getKey(), FastJSONObject.LIZIZ((JsonElement) entry.getValue()));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.poi122", "getri3botbari", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    public final void LJJJJLI() {
        String strLJFF;
        String string;
        String str;
        C165K c165kLIZJ;
        JsonObject jsonObjectLJ;
        C165K c165kLIZJ2;
        C1909000zfT model = getModel();
        PoiExtension poiExtension = null;
        InterfaceC1915310zpe interfaceC1915310zpeLIZ = null;
        if (model != null && (c165kLIZJ2 = model.LIZJ()) != null) {
            strLJFF = c165kLIZJ2.LJFF();
        } else {
            strLJFF = null;
        }
        if (!TextUtils.isEmpty(strLJFF)) {
            this.z = true;
            PoiSimpleLynxView poiSimpleLynxView = this.E;
            if (poiSimpleLynxView != null) {
                poiSimpleLynxView.setVisibility(0);
            }
            FrameLayout frameLayout = this.F;
            if (frameLayout != null) {
                frameLayout.setVisibility(4);
            }
            TripPoiHeadWidget tripPoiHeadWidget = this.D;
            if (tripPoiHeadWidget != null) {
                tripPoiHeadWidget.setVisibility(4);
            }
            PoiSimpleLynxView poiSimpleLynxView2 = this.E;
            if (poiSimpleLynxView2 != null) {
                poiSimpleLynxView2.LJIIIZ(true, this);
            }
            PoiSimpleLynxView poiSimpleLynxView3 = this.E;
            if (poiSimpleLynxView3 != null) {
                C1909000zfT model2 = getModel();
                String str2 = "";
                if (model2 == null || (c165kLIZJ = model2.LIZJ()) == null || (jsonObjectLJ = c165kLIZJ.LJ()) == null || (string = jsonObjectLJ.toString()) == null) {
                    string = "";
                }
                PoiBundle poiBundle = this.x;
                if (poiBundle != null) {
                    str = poiBundle.sessionId;
                } else {
                    str = null;
                }
                Pair[] pairArr = new Pair[2];
                String str3 = getDitoViewModel().z.get("dito_trace_session_id");
                if (str3 != null) {
                    str2 = str3;
                }
                pairArr[0] = TuplesKt.to("trace_session_id", str2);
                pairArr[1] = TuplesKt.to("font_scale", String.valueOf(HostServiceUtilsKt.LJIL().getCurrentFontScale()));
                Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                InterfaceC1918360zuZ interfaceC1918360zuZ = this.v;
                if (interfaceC1918360zuZ != null) {
                    interfaceC1915310zpeLIZ = interfaceC1918360zuZ.LIZ();
                }
                poiSimpleLynxView3.LIZ(strLJFF, string, str, mapMapOf, interfaceC1915310zpeLIZ);
                return;
            }
            return;
        }
        PoiSimpleLynxView poiSimpleLynxView4 = this.E;
        if (poiSimpleLynxView4 != null) {
            poiSimpleLynxView4.setVisibility(4);
        }
        FrameLayout frameLayout2 = this.F;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        TripPoiHeadWidget tripPoiHeadWidget2 = this.D;
        if (tripPoiHeadWidget2 != null) {
            tripPoiHeadWidget2.setVisibility(4);
        }
        PoiDetail poiDetail = this.w;
        if (poiDetail != null) {
            poiExtension = poiDetail.poiExtension;
        }
        setHeadBgBanners(poiExtension);
        FrameLayout frameLayout3 = this.C;
        if (frameLayout3 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout3, new ACListenerS18S0200000_4(frameLayout3, this, 71));
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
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
        PoiDetail poiDetail;
        String str;
        int i;
        C1018920cVr c1018920cVr;
        super.onCreate();
        C096Q.LIZIZ(this);
        Object obj = getDitoViewModel().A.get("inflater_manager");
        C1914320zo3 c1914320zo3 = null;
        if ((obj instanceof C1018920cVr) && (c1018920cVr = (C1018920cVr) obj) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            viewLIZ = c1018920cVr.LIZ(context, R.layout.__res_0x7f0d2d13, this);
        } else {
            viewLIZ = null;
        }
        addView(viewLIZ);
        if (viewLIZ != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.tx0);
        } else {
            frameLayout = null;
        }
        this.C = frameLayout;
        if (viewLIZ != null) {
            poiSimpleLynxView = (PoiSimpleLynxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.tx8);
        } else {
            poiSimpleLynxView = null;
        }
        this.E = poiSimpleLynxView;
        if (viewLIZ != null) {
            tripPoiHeadWidget = (TripPoiHeadWidget) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.t8c);
        } else {
            tripPoiHeadWidget = null;
        }
        this.D = tripPoiHeadWidget;
        if (viewLIZ != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.tx__res_0x7f0a82e8);
        } else {
            frameLayout2 = null;
        }
        this.F = frameLayout2;
        if (viewLIZ != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.tx1);
        } else {
            smartImageView = null;
        }
        this.G = smartImageView;
        if (viewLIZ != null) {
            headerImageMaskView = (HeaderImageMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.tx3);
        } else {
            headerImageMaskView = null;
        }
        this.H = headerImageMaskView;
        if (viewLIZ != null) {
            poiDetailBgView = (PoiDetailBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.txu);
        } else {
            poiDetailBgView = null;
        }
        this.I = poiDetailBgView;
        if (viewLIZ != null) {
            poiContentPlayerView = (PoiContentPlayerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.txd);
        } else {
            poiContentPlayerView = null;
        }
        this.f8041J = poiContentPlayerView;
        FrameLayout frameLayout3 = this.C;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(4);
        }
        Object obj2 = getDitoViewModel().A.get("poi_bundle");
        if (obj2 instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj2;
        } else {
            poiBundle = null;
        }
        this.x = poiBundle;
        Object obj3 = getDitoViewModel().A.get("poi_detail");
        if (obj3 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj3;
        } else {
            poiDetail = null;
        }
        this.w = poiDetail;
        Object obj4 = getDitoViewModel().A.get("poi_detail_str");
        if (obj4 instanceof String) {
            str = (String) obj4;
        } else {
            str = null;
        }
        this.y = str;
        Object obj5 = getDitoViewModel().A.get("card_style");
        if (obj5 instanceof C1914320zo3) {
            c1914320zo3 = (C1914320zo3) obj5;
        }
        PoiDetailBgView poiDetailBgView2 = this.I;
        if (poiDetailBgView2 != null) {
            if (c1914320zo3 != null) {
                i = c1914320zo3.LIZJ;
            } else {
                i = 0;
            }
            if (!poiDetailBgView2.c) {
                poiDetailBgView2.c = true;
                if (i >= 0) {
                    poiDetailBgView2.e = (int) UIUtils.dip2Px(poiDetailBgView2.getContext(), i);
                }
                poiDetailBgView2.invalidate();
            }
        }
        C207611165u.LIZIZ(this);
        getDataCenter().LJJJJZI(1, "click_header_image").observe(this, new AObserverS238S0100000_4(this, 11));
        getDataCenter().LJJJJZI(1, "click_placeholder_trans").observe(this, new AObserverS238S0100000_4(this, 12));
        getDataCenter().LJJJJZI(1, "poi_bottom_bar_service_button_info").observe(this, this.L0);
        getDataCenter().LJJLIIIJLJLI().observe(this, new AObserverS271S0100000_42(this, 30));
        getDataCenter().LJJLIIIJL().observe(this, new AObserverS271S0100000_42(this, 31));
        getDataCenter().LJIJJLI().observe(this, new AObserverS271S0100000_42(this, 33));
        getDataCenter().LJJJJI().observe(this, new AObserverS271S0100000_42(this, 34));
        getDataCenter().LJJJJZI(1, "event_change_configuration").observe(this, new AObserverS267S0100000_37(this, 128));
        this.W = new ALambdaS921S0100000_37(this, 271);
        this.P0.LIZIZ(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0170 A[PHI: r13
      0x0170: PHI (r13v5 java.lang.String) = (r13v10 java.lang.String), (r13v7 java.lang.String) binds: [B:103:0x0168, B:105:0x016e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02e1 A[PHI: r2
      0x02e1: PHI (r2v3 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiPhoto>) = 
      (r2v2 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiPhoto>)
      (r2v5 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiPhoto>)
     binds: [B:207:0x02dd, B:153:0x021c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL() {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.newdetail.component.PoiQuickPageBackgroundView.LJJIL():void");
    }

    @Override // X.InterfaceC20787516Fy
    public void onImShareDialogEvent(boolean z) {
        C096R.onImShareDialogEvent(this, z);
    }

    @Override // X.InterfaceC20787516Fy
    public final void bK(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC20787516Fy
    public final void wn(C1001440c3f event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void LJJJLIIL(boolean z) throws JSONException {
        this.Q = z;
        MutableLiveData mutableLiveDataLJJJJZI = getDataCenter().LJJJJZI(1, "poiHeadShowPics");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("show_pics", z);
        mutableLiveDataLJJJJZI.setValue(jSONObject);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C164W event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PoiBundle poiBundle = this.x;
        if (poiBundle != null && TextUtils.equals(event.LIZ, poiBundle.sessionId)) {
            LJJJJIZL(this.P, "click_top_pic", null, 0, false, false, null, null, event.LIZIZ, Boolean.FALSE, UGCMonitor.TYPE_PHOTO, Boolean.FALSE, Boolean.FALSE, event.LIZJ, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.poi122", "com_bytedance_locallife_poi_newdetail_component_PoiQuickPageBackgroundView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setHeadBgBanners(PoiExtension poiExtension) {
        List<PoiPhoto> list;
        C165K c165kLIZJ;
        HeaderImageMaskView headerImageMaskView;
        if (poiExtension != null) {
            list = poiExtension.photos;
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list.get(0).picMedium.getUrlList()));
            lightenImageRequestBuilderLoad.with(getContext());
            lightenImageRequestBuilderLoad.callerId("poi_head_image");
            lightenImageRequestBuilderLoad.into(this.G);
            lightenImageRequestBuilderLoad.display();
            SmartImageView smartImageView = this.G;
            InterfaceC1897310zMc interfaceC1897310zMc = new InterfaceC1897310zMc() { // from class: X.0zMb
                @Override // X.InterfaceC1897310zMc
                public final void LIZ(AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    info.setClassName(Button.class.getName());
                    info.setContentDescription(this.LIZ.getContext().getResources().getString(R.string.__res_0x7f116910));
                }
            };
            if (smartImageView != null) {
                ViewCompat.setAccessibilityDelegate(smartImageView, new C1897320zMd(interfaceC1897310zMc));
                return;
            }
            return;
        }
        C677520Qb5.LIZIZ(this.G, "https://lf3-static.bytednsdoc.com/obj/eden-cn/nulojubfbvs/native/header_bg_recommend_enhance_light.png", -1, -1);
        C1909000zfT model = getModel();
        if (model != null && (c165kLIZJ = model.LIZJ()) != null && c165kLIZJ.LJIILLIIL() == 0 && (headerImageMaskView = this.H) != null) {
            headerImageMaskView.setVisibility(4);
        }
    }

    public final void LJJJLL(int i) throws JSONException {
        int i2;
        Integer value = getDataCenter().LJJJIL().getValue();
        if (value == null) {
            value = Integer.valueOf(C1918330zuW.LIZ());
        }
        int iIntValue = value.intValue();
        int i3 = i - this.U;
        this.U = i;
        Integer value2 = getDataCenter().LJJJI().getValue();
        if (value2 == null) {
            value2 = 0;
        }
        int iIntValue2 = value2.intValue();
        if (iIntValue2 > 0) {
            if (i3 < 0 && i < iIntValue2 && !this.Q && this.S == 4) {
                LJJJLIIL(true);
                return;
            }
            if (i3 > 0) {
                if (i > iIntValue && this.Q && ((i2 = this.T) == 2 || i2 == 3)) {
                    LJJJLIIL(false);
                    return;
                }
            } else if (i3 < 0 && i < iIntValue2 && !this.Q && this.T == 3) {
                LJJJLIIL(true);
                return;
            }
            if (i >= iIntValue || this.Q) {
                return;
            }
            LJJJLIIL(true);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C164U event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PoiBundle poiBundle = this.x;
        if (poiBundle != null && TextUtils.equals(event.LIZIZ, poiBundle.sessionId)) {
            LJJJJIZL(event.LIZJ, "click_top_pic", event.LIZLLL, event.LIZ, false, event.LJ, event.LJFF, event.LJIIJJI, event.LJI, event.LJII, event.LJIIIIZZ, event.LJIIIZ, event.LJIIJ, event.LJIIL, event.LJIILIIL, event.LJIILJJIL, event.LJIILL);
        }
    }

    public final void setBackgroundCornerAccordingState(Integer num) {
        C165K c165kLIZJ;
        int i;
        if (LJJJJL()) {
            C1909000zfT model = getModel();
            int i2 = 0;
            if (model != null && (c165kLIZJ = model.LIZJ()) != null && Intrinsics.areEqual(c165kLIZJ.LJII(), Boolean.TRUE)) {
                if (num != null && (num.intValue() == 7 || num.intValue() == 6)) {
                    i = 0;
                } else {
                    i = 20;
                }
                if (!this.B) {
                    i2 = i;
                }
                if (this.b1 == i2) {
                    return;
                }
                this.b1 = i2;
                setOutlineProvider(new C08JW(DuxUnitExtensionKt.dp2px(this.b1)));
                setClipToOutline(true);
                MutableLiveData mutableLiveDataLJJJJZI = getDitoViewModel().g.LJJJJZI(1, "poi_container_corner");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("corner_dp", i2);
                mutableLiveDataLJJJJZI.setValue(jSONObject);
                invalidate();
            }
        }
    }

    @Override // X.InterfaceC20787516Fy
    public void onJsEvent(String str, JSONObject jSONObject) {
        C096R.onJsEvent(this, str, jSONObject);
    }

    @Override // X.InterfaceC20787516Fy
    public void onPoiComboCollectEvent(String str, String str2) {
        C096R.onPoiComboCollectEvent(this, str, str2);
    }

    @Override // X.InterfaceC20787516Fy
    public void onAwemeVideoEvent(int i, String str, Object obj) {
        C096R.onAwemeVideoEvent(this, i, str, obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiQuickPageBackgroundView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.K = true;
        this.S = 5;
        this.T = 5;
        this.U = 3000;
        this.L0 = new AObjectS174S0100000_37(this, 36);
        this.P0 = HostServiceUtilsKt.LJIJI();
    }

    @Override // X.InterfaceC20787516Fy
    public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) {
        C096R.onCollectEvent(this, str, i, z, z2, str2, i2);
    }

    public final void LJJJJLL(String str, String str2, String str3, PoiPhoto poiPhoto, int i, int i2, Map<String, String> map) {
        String str4;
        PoiBundle poiBundle = this.x;
        if (poiBundle != null && poiBundle.enterBy75Page) {
            str4 = "75";
        } else {
            str4 = "full";
        }
        LJJJJZI(str, str4, str2, str3, poiPhoto, i, i2, map);
    }

    public final void LJJJJZI(String str, String str2, String str3, String str4, PoiPhoto poiPhoto, int i, int i2, Map<String, String> map) {
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        Float fValueOf;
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
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("enter_from", "poi_page");
        PoiBundle poiBundle = this.x;
        String str14 = null;
        if (poiBundle != null) {
            str5 = poiBundle.backendType;
        } else {
            str5 = null;
        }
        c1909230zfq.LJ("poi_backend_type", str5);
        PoiBundle poiBundle2 = this.x;
        if (poiBundle2 != null) {
            str6 = poiBundle2.poiId;
        } else {
            str6 = null;
        }
        c1909230zfq.LJ("poi_id", str6);
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        PoiBundle poiBundle3 = this.x;
        if (poiBundle3 != null) {
            str7 = poiBundle3.cityCode;
        } else {
            str7 = null;
        }
        boolean zLIZ = interfaceC207658167pLJIILL.LIZ(str7);
        String str15 = ProfileManager.VERSION;
        if (!zLIZ) {
            str8 = "0";
        } else {
            str8 = ProfileManager.VERSION;
        }
        c1909230zfq.LJ("poi_device_samecity", str8);
        PoiBundle poiBundle4 = this.x;
        if (poiBundle4 != null) {
            str9 = poiBundle4.enterId;
        } else {
            str9 = null;
        }
        c1909230zfq.LJ("poi_enter_id", str9);
        c1909230zfq.LJ("enter_method", str3);
        PoiBundle poiBundle5 = this.x;
        if (poiBundle5 != null) {
            str10 = poiBundle5.enterMethod;
        } else {
            str10 = null;
        }
        c1909230zfq.LJ("poi_enter_method", str10);
        c1909230zfq.LJ("section_type", str4);
        if (poiPhoto != null) {
            str11 = poiPhoto.tabName;
        } else {
            str11 = null;
        }
        c1909230zfq.LJ("tab_name", str11);
        PoiBundle poiBundle6 = this.x;
        if (poiBundle6 != null) {
            str12 = poiBundle6.from;
        } else {
            str12 = null;
        }
        c1909230zfq.LJ("poi_enter_page", str12);
        c1909230zfq.LIZ(this.f8042O, "poi_pic_mode");
        c1909230zfq.LJ("75_full_flag", str2);
        if (poiPhoto == null || (fValueOf = poiPhoto.picScore) == null) {
            fValueOf = Float.valueOf(0.0f);
        }
        c1909230zfq.LJ("pic_score", String.valueOf(fValueOf.floatValue()));
        Object objValueOf2 = "";
        if (poiPhoto == null || (str13 = poiPhoto.picSource) == null) {
            str13 = "";
        }
        c1909230zfq.LJ("pic_source", str13);
        c1909230zfq.LJ("pic_cnt", String.valueOf(i));
        c1909230zfq.LJ("pic_location", String.valueOf(i2));
        PoiDetail poiDetail = this.w;
        if (poiDetail == null || (poiExtension2 = poiDetail.poiExtension) == null || (headVideoStrict2 = poiExtension2.headVideo) == null || (userCnt = headVideoStrict2.getUserCnt()) == null || (string = userCnt.toString()) == null) {
            string = "";
        }
        c1909230zfq.LJ("check_in_nums", string);
        PoiDetail poiDetail2 = this.w;
        if (poiDetail2 == null || (poiExtension = poiDetail2.poiExtension) == null || (headVideoStrict = poiExtension.headVideo) == null || (entryDesc = headVideoStrict.getEntryDesc()) == null || entryDesc.length() == 0) {
            str15 = "0";
        }
        c1909230zfq.LJ("is_check_in_video", str15);
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                c1909230zfq.LIZLLL((String) entry.getKey(), (String) entry.getValue());
            }
        }
        c1909230zfq.LIZLLL("product_id", "");
        if (poiPhoto != null && (poiImageUrlModel = poiPhoto.picMedium) != null && (urlList = poiImageUrlModel.getUrlList()) != null) {
            str14 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        c1909230zfq.LIZLLL("uri", str14);
        c1909230zfq.LIZLLL("module_location", "top_collection");
        FrameLayout frameLayout = this.F;
        if (frameLayout == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(frameLayout.getHeight());
        }
        c1909230zfq.LIZJ(objValueOf, "pic_length");
        FrameLayout frameLayout2 = this.F;
        if (frameLayout2 != null) {
            objValueOf2 = Integer.valueOf(frameLayout2.getWidth());
        }
        c1909230zfq.LIZJ(objValueOf2, "pic_width");
        Map<String, String> map2 = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "newBuilder()\n           … }\n            .builder()");
        C1015280cPz.LIZJ(str, map2);
    }

    public final void LJJJJIZL(int i, String str, JSONObject jSONObject, int i2, boolean z, boolean z2, JSONObject jSONObject2, String str2, Boolean bool, Boolean bool2, String str3, Boolean bool3, Boolean bool4, List<AlbumTabListModel> list, Boolean bool5, Boolean bool6, Boolean bool7) {
        boolean z3;
        boolean z4;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        C165K c165kLIZJ;
        Boolean boolLJIILJJIL;
        C165K c165kLIZJ2;
        Boolean boolLJIILIIL;
        Iterator<String> itKeys;
        C165K c165kLIZJ3;
        List<AlbumTabListModel> listLJI = list;
        String str4 = str3;
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        if (!((InterfaceC1492840oqF) LifeServiceManager.LIZ(InterfaceC1492840oqF.class)).LIZ(AbilityEnum.ALBUM_SERVICE)) {
            return;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (listLJI == null) {
            C1909000zfT model = getModel();
            if (model != null && (c165kLIZJ3 = model.LIZJ()) != null) {
                listLJI = c165kLIZJ3.LJI();
            } else {
                listLJI = null;
            }
        }
        PoiBundle poiBundle = this.x;
        if (poiBundle == null) {
            return;
        }
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("75_full_flag", "75"), TuplesKt.to("enter_from", "poi_page"), TuplesKt.to("enter_method", str), TuplesKt.to("poi_pic_mode", String.valueOf(this.f8042O)));
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String it = itKeys.next();
                String value = jSONObject.optString(it);
                if (C1912220zkf.LJIIIZ(value)) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    mapHashMapOf.put(it, value);
                }
            }
        }
        InterfaceC1493690orc interfaceC1493690orcLJJJ = HostServiceUtilsKt.LJJJ();
        String str5 = this.y;
        if (jSONObject2 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        }
        C1909000zfT model2 = getModel();
        if ((model2 != null && (c165kLIZJ2 = model2.LIZJ()) != null && (boolLJIILIIL = c165kLIZJ2.LJIILIIL()) != null && boolLJIILIIL.booleanValue()) || (bool3 != null && bool3.booleanValue())) {
            z3 = true;
        } else {
            z3 = false;
        }
        C1909000zfT model3 = getModel();
        if ((model3 != null && (c165kLIZJ = model3.LIZJ()) != null && (boolLJIILJJIL = c165kLIZJ.LJIILJJIL()) != null && boolLJIILJJIL.booleanValue()) || (bool4 != null && bool4.booleanValue())) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (bool != null) {
            zBooleanValue2 = bool.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        if (str4 == null) {
            str4 = UGCMonitor.TYPE_PHOTO;
        }
        interfaceC1493690orcLJJJ.LJJIII(this, poiBundle, str5, i, i2, z, mapHashMapOf, z2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str2, z3, z4, zBooleanValue, zBooleanValue2, str4, listLJI, bool5, bool6, bool7);
    }
}
