package com.ss.android.ugc.aweme.feed.widget.mannor;

import X.AbstractC1520880pZT;
import X.AbstractC917010ZrU;
import X.AbstractC925730a5Y;
import X.AnonymousClass1922;
import X.AnonymousClass1938;
import X.AnonymousClass1939;
import X.C0CZJ;
import X.C0ZTJ;
import X.C146D;
import X.C1565490qjQ;
import X.C1565550qjW;
import X.C1565870qk2;
import X.C1568720qod;
import X.C1568730qoe;
import X.C1569060qpB;
import X.C1573030qva;
import X.C1574490qxw;
import X.C1673830tYA;
import X.C191S;
import X.C191X;
import X.C197Z;
import X.C21505118z8;
import X.C21505918zG;
import X.C21510218zx;
import X.C215117190m;
import X.C215119190o;
import X.C215122190r;
import X.C529201v5;
import X.C787810Uoa;
import X.C916980ZrR;
import X.C917000ZrT;
import X.C917020ZrV;
import X.C920120ZwV;
import X.C921850ZzI;
import X.C951690alQ;
import X.C951820ald;
import X.InterfaceC1519340pWz;
import X.InterfaceC1520890pZU;
import X.InterfaceC1567060qlx;
import X.InterfaceC1616790s4A;
import X.InterfaceC21386218fx;
import X.InterfaceC21491418wv;
import X.InterfaceC21493818xJ;
import X.InterfaceC21504618z3;
import X.InterfaceC21506818zP;
import X.InterfaceC21508118zc;
import X.InterfaceC21508218zd;
import X.InterfaceC21508618zh;
import X.InterfaceC215114190j;
import X.InterfaceC787820Uob;
import X.InterfaceC877700YOn;
import X.InterfaceC924720a3v;
import Y.AObjectS160S0100000_22;
import Y.AObjectS181S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.Gson;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.ComponentRelation;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.LiveAdPreviewNotShowAdWidgetAB;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.LiveSlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.depend.LokiDependImpl;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiDataServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.IMannorAdServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.mannor.IMannorAdService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.feed.widget.mannor.LivePreviewCommonMannorWidget;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.live_ad.ab.FeedPreviewLoadOptimizeAB;
import com.ss.android.ugc.aweme.loki.ILokiDataService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.l3;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS318S0300000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class LivePreviewCommonMannorWidget extends AbstractC925730a5Y {
    public static final /* synthetic */ int D = 0;
    public final Lazy A;
    public final Lazy B;
    public boolean C;
    public boolean o;
    public final TransmitHandler p;
    public Aweme q;
    public InterfaceC215114190j r;
    public C1568730qoe s;

    /* renamed from: t, reason: collision with root package name */
    public final C215117190m f10191t;
    public final AObjectS181S0100000_44 u;
    public final AObjectS160S0100000_22 v;
    public final AObjectS181S0100000_44 w;
    public final C529201v5 x;
    public final ConcurrentHashMap<Runnable, Long> y;
    public final ConcurrentHashMap<String, C1574490qxw> z;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewCommonMannorWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C787810Uoa.LJII(this.f10191t);
        l3 l3Var = C215119190o.LIZ;
        l3Var.LIZ = false;
        TransmitHandler transmitHandler = l3Var.LIZJ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, l3Var.LIZLLL);
        }
        l3Var.LIZJ = null;
        l3Var.LIZIZ = 0L;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        InterfaceC215114190j interfaceC215114190j = this.r;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.LJI();
        }
        this.z.clear();
        QmiHandler.removeCallbacksAndMessages2(this.p, null);
        vi();
        l3 l3Var = C215119190o.LIZ;
        l3Var.LIZ = false;
        TransmitHandler transmitHandler = l3Var.LIZJ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, l3Var.LIZLLL);
        }
        l3Var.LIZJ = null;
        l3Var.LIZIZ = 0L;
    }

    public final void vi() {
        C920120ZwV c920120ZwV;
        InterfaceC1616790s4A<C916980ZrR> interfaceC1616790s4ATl1;
        VHPreviewContext vHPreviewContextEh = Eh();
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (interfaceC1616790s4ATl1 = c920120ZwV.tl1()) != null) {
            interfaceC1616790s4ATl1.LIZ(new C916980ZrR(C917020ZrV.LIZJ, false, CollectionsKt__CollectionsKt.arrayListOf("bottom_container"), null));
        }
    }

    public final void xi() {
        for (Map.Entry<Runnable, Long> entry : this.y.entrySet()) {
            this.p.postDelayed(entry.getKey(), entry.getValue().longValue());
            this.y.remove(entry.getKey());
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.190m] */
    public LivePreviewCommonMannorWidget() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LivePreviewCommonMannorWidget_<init>_mainHandler");
        this.p = transmitHandler;
        this.f10191t = new InterfaceC787820Uob() { // from class: X.190m
            @Override // X.InterfaceC787820Uob
            public final void S1(int i, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                InterfaceC215114190j interfaceC215114190j = this.a.r;
                if (interfaceC215114190j != null) {
                    interfaceC215114190j.LJ("onContainerVisibilityChangeFromLive", new JSONObject().put("page", C191U.LIZ(type)));
                }
            }

            @Override // X.InterfaceC787820Uob
            public final void Gg(int i, long j, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                InterfaceC215114190j interfaceC215114190j = this.a.r;
                if (interfaceC215114190j != null) {
                    interfaceC215114190j.LJ("onLeaveConvertPage", new JSONObject().put("page", C191U.LIZ(type)));
                }
            }
        };
        this.u = new AObjectS181S0100000_44(this, 196);
        this.v = new AObjectS160S0100000_22(this, 231);
        this.w = new AObjectS181S0100000_44(this, 197);
        this.x = C529201v5.a;
        this.y = new ConcurrentHashMap<>();
        this.z = new ConcurrentHashMap<>();
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(564));
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(565));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        C1673830tYA<C1574490qxw> c1673830tYA;
        C1673830tYA<C921850ZzI> c1673830tYA2;
        C1673830tYA<C0CZJ> c1673830tYA3;
        C1673830tYA<C1568720qod> c1673830tYA4;
        vi();
        this.C = false;
        InterfaceC215114190j interfaceC215114190j = this.r;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.release();
        }
        this.r = null;
        this.y.clear();
        C1568730qoe c1568730qoe = this.s;
        if (c1568730qoe != null && (c1673830tYA4 = c1568730qoe.b) != null) {
            c1673830tYA4.removeObserver(this.v);
        }
        C1568730qoe c1568730qoe2 = this.s;
        if (c1568730qoe2 != null && (c1673830tYA3 = c1568730qoe2.d) != null) {
            c1673830tYA3.removeObserver(this.w);
        }
        C1568730qoe c1568730qoe3 = this.s;
        if (c1568730qoe3 != null && (c1673830tYA2 = c1568730qoe3.c) != null) {
            c1673830tYA2.removeObserver(this.x);
        }
        C1568730qoe c1568730qoe4 = this.s;
        if (c1568730qoe4 != null && (c1673830tYA = c1568730qoe4.a) != null) {
            c1673830tYA.removeObserver(this.u);
        }
        this.q = null;
        this.s = null;
        C787810Uoa.LJII(this.f10191t);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        ILiveService liveService;
        InterfaceC215114190j interfaceC215114190j;
        C0ZTJ strategyOuterService;
        ViewModelProvider viewModelProviderLIZ;
        C1573030qva c1573030qva;
        C1673830tYA<C146D> c1673830tYA;
        C146D value;
        AwemeRawAd awemeRawAdLIZIZ;
        super.gi();
        C215122190r.LIZ = SystemClock.elapsedRealtime();
        InterfaceC215114190j interfaceC215114190j2 = this.r;
        if (!this.C && interfaceC215114190j2 != null && (viewModelProviderLIZ = C951690alQ.LIZ(Kh().getLifecycleOwner(), null, true)) != null && (c1573030qva = (C1573030qva) viewModelProviderLIZ.get(C1573030qva.class)) != null && (c1673830tYA = c1573030qva.a) != null && (value = c1673830tYA.getValue()) != null) {
            Lazy lazy = LiveSlideBackExperiment.LIZ;
            if (C951820ald.LIZIZ(((Number) LiveSlideBackExperiment.LIZ.getValue()).intValue(), value, true) && AdComponentDirectShowExperiment.LIZ(value, true)) {
                Gson gson = C191S.LIZ;
                Aweme aweme = value.getAweme();
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                if (!C191S.LIZIZ(awemeRawAdLIZIZ)) {
                    C191X c191xLIZJ = C191S.LIZJ(value.getAweme());
                    int i = c191xLIZJ.LIZIZ - 1;
                    int i2 = c191xLIZJ.LJ;
                    if (i2 > 0 && i2 - i > 0) {
                        C191S.LJ(c191xLIZJ, i, interfaceC215114190j2);
                        this.C = true;
                    }
                }
            }
        }
        if (((C197Z) this.B.getValue()).LIZ(this.q) && !((Boolean) LiveAdPreviewNotShowAdWidgetAB.LIZ.getValue()).booleanValue() && (((liveService = TTLiveService.getLiveService()) == null || (strategyOuterService = liveService.getStrategyOuterService()) == null || !((Boolean) strategyOuterService.LJFF("live_ad_preview_not_show_ad_widget", Boolean.FALSE, true, true)).booleanValue()) && (interfaceC215114190j = this.r) != null)) {
            interfaceC215114190j.render();
        }
        InterfaceC215114190j interfaceC215114190j3 = this.r;
        if (interfaceC215114190j3 != null) {
            interfaceC215114190j3.LJ("viewAppeared", null);
        }
        xi();
        l3 l3Var = C215119190o.LIZ;
        if (!l3Var.LIZ) {
            l3Var.LIZ = true;
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LivePreviewTimer_startTimer_handler");
            TransmitHandler transmitHandler2 = transmitHandler;
            l3Var.LIZJ = transmitHandler2;
            l3Var.LIZIZ = 0L;
            if (transmitHandler2 != null) {
                transmitHandler2.postDelayed(l3Var.LIZLLL, 200L);
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        super.Th(i);
        l3 l3Var = C215119190o.LIZ;
        l3Var.LIZ = false;
        TransmitHandler transmitHandler = l3Var.LIZJ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, l3Var.LIZLLL);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        super.Vh(i);
        l3 l3Var = C215119190o.LIZ;
        if (!l3Var.LIZ) {
            l3Var.LIZ = true;
            TransmitHandler transmitHandler = l3Var.LIZJ;
            if (transmitHandler != null) {
                transmitHandler.postDelayed(l3Var.LIZLLL, 200L);
            }
        }
    }

    public final String wi(String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        ComponentData componentData;
        ComponentData.LayoutInformation layoutInformation;
        String slotName;
        Aweme aweme = this.q;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || str == null || (styleTemplate = awemeRawAdLIZIZ.styleTemplate) == null || (componentDataMap = styleTemplate.getComponentDataMap()) == null || (componentData = componentDataMap.get(str)) == null || (layoutInformation = componentData.getLayoutInformation()) == null || (slotName = layoutInformation.getSlotName()) == null) {
            return "default";
        }
        return slotName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        Aweme aweme;
        boolean z;
        C1673830tYA<C921850ZzI> c1673830tYA;
        C1673830tYA<C0CZJ> c1673830tYA2;
        C1673830tYA<C1568720qod> c1673830tYA3;
        ?? r4;
        final Context context;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Map<String, Class<? extends InterfaceC1519340pWz>> linkedHashMap;
        Map<String, ComponentData> componentDataMap;
        final ComponentRelation componentRelation;
        StyleTemplate styleTemplate;
        Map<String, ComponentRelation> componentRelationMap;
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        } else {
            aweme = null;
        }
        this.q = aweme;
        if (!this.o) {
            IMannorAdService iMannorAdServiceLIZJ = IMannorAdServiceImpl.LIZJ();
            if (iMannorAdServiceLIZJ != null) {
                iMannorAdServiceLIZJ.LIZIZ();
            }
            this.o = C1565870qk2.LIZ();
        }
        if (this.i != null && (context = this.context) != null && (aweme2 = this.q) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            View view = this.i;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p1z);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            View view2 = this.i;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.p1y);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                linkedHashMap2.put("default", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                linkedHashMap2.put("desc_interact_anchor", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            AwemeAdData awemeAdData = awemeRawAdLIZIZ.adData;
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            StyleTemplate styleTemplate2 = awemeRawAdLIZIZ.styleTemplate;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = "douyin_feed";
            }
            String str = (String) callScope.getCallResult().value;
            InterfaceC21508618zh interfaceC21508618zh = new InterfaceC21508618zh() { // from class: X.190k
                public final Map<String, Integer> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("guide_container", Integer.valueOf(R.id.o6h)), TuplesKt.to("tags_container", Integer.valueOf(R.id.o7b)), TuplesKt.to("title_container", Integer.valueOf(R.id._2lr_res_0x7f0ab9e6)), TuplesKt.to("description_container", Integer.valueOf(R.id.xow)), TuplesKt.to("bottom_container", Integer.valueOf(R.id.ug2)));
                public final Map<String, Integer> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("top_control_bar", Integer.valueOf(R.id.etj)));

                @Override // X.InterfaceC21508618zh
                public final View z1(String str2) {
                    View view3;
                    InterfaceC21506818zP interfaceC21506818zPLIZLLL;
                    InterfaceC877700YOn interfaceC877700YOnLJIIJ;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    if (str2 == null || (view3 = this.LIZJ.i) == null) {
                        return null;
                    }
                    Integer num = this.LIZ.get(str2);
                    if (num != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, num.intValue())) != null) {
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    }
                    Integer num2 = this.LIZIZ.get(str2);
                    if (num2 != null) {
                        int iIntValue = num2.intValue();
                        Context context2 = view3.getContext();
                        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                        View viewFindViewById = ((Activity) context2).findViewById(iIntValue);
                        if (viewFindViewById != null) {
                            return viewFindViewById;
                        }
                    }
                    InterfaceC215114190j interfaceC215114190j = this.LIZJ.r;
                    if (interfaceC215114190j == null || (interfaceC21506818zPLIZLLL = interfaceC215114190j.LIZLLL(str2)) == null || (interfaceC877700YOnLJIIJ = interfaceC21506818zPLIZLLL.LJIIJ()) == null) {
                        return null;
                    }
                    return interfaceC877700YOnLJIIJ.realView();
                }
            };
            ILokiDataService iLokiDataServiceLIZIZ = LokiDataServiceImpl.LIZIZ();
            if (iLokiDataServiceLIZIZ == null || (linkedHashMap = iLokiDataServiceLIZIZ.u1()) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            linkedHashMap.putAll(LokiDependImpl.LIZIZ().LIZ());
            final Aweme aweme3 = this.q;
            Context context2 = this.context;
            InterfaceC924720a3v vmManager = Kh();
            Intrinsics.checkNotNullParameter(vmManager, "vmManager");
            final C1569060qpB c1569060qpB = new C1569060qpB();
            c1569060qpB.LIZIZ = context2;
            c1569060qpB.LIZLLL = aweme3;
            c1569060qpB.LIZJ = vmManager.getLifecycleOwner();
            c1569060qpB.LIZJ(InterfaceC21493818xJ.class, new InterfaceC21493818xJ() { // from class: X.0qlG
                @Override // X.InterfaceC21493818xJ
                public final void LIZ(String str2, JSONObject params, InterfaceC1565110qio iReturn) {
                    long id;
                    C1673830tYA<C921850ZzI> c1673830tYA4;
                    Room roomLIZ;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    C1568730qoe c1568730qoe = null;
                    ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1569060qpB.LIZJ, null, true);
                    if (viewModelProviderLIZ != null) {
                        c1568730qoe = (C1568730qoe) viewModelProviderLIZ.get(C1568730qoe.class);
                    }
                    Aweme aweme4 = aweme3;
                    if (aweme4 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme4)) != null) {
                        id = roomLIZ.getId();
                    } else {
                        id = 0;
                    }
                    if (c1568730qoe != null && (c1673830tYA4 = c1568730qoe.c) != null) {
                        c1673830tYA4.setValue(new C921850ZzI(null, null, null, id, false, false, 62));
                    }
                }
            });
            c1569060qpB.LIZJ(InterfaceC21386218fx.class, new InterfaceC21386218fx() { // from class: X.190l
                @Override // X.InterfaceC21386218fx
                public final void LIZ(InterfaceC1565110qio iReturn) {
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    iReturn.onSuccess(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", Long.valueOf(C215119190o.LIZ.LIZIZ)))));
                }
            });
            c1569060qpB.LIZJ(InterfaceC21491418wv.class, new InterfaceC21491418wv() { // from class: X.190h
                @Override // X.InterfaceC21491418wv
                public final JSONObject LIZ(JSONObject params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return IMannorAdServiceImpl.LIZJ().LIZ(params);
                }
            });
            c1569060qpB.LIZJ(InterfaceC21508218zd.class, new InterfaceC21508218zd() { // from class: X.190a
                @Override // X.InterfaceC21508218zd
                public final void LIZ(String str2, JSONObject params) {
                    Map<String, ComponentData> componentDataMap2;
                    ComponentData componentData;
                    ComponentData.LayoutInformation layoutInformation;
                    String componentId;
                    AwemeRawAd awemeRawAdLIZIZ2;
                    StyleTemplate styleTemplate3;
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (str2 != null) {
                        Aweme aweme4 = aweme3;
                        C1569060qpB c1569060qpB2 = c1569060qpB;
                        if (aweme4 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && (styleTemplate3 = awemeRawAdLIZIZ2.styleTemplate) != null) {
                            componentDataMap2 = styleTemplate3.getComponentDataMap();
                        } else {
                            componentDataMap2 = null;
                        }
                        if (componentDataMap2 != null && (componentData = componentDataMap2.get(str2)) != null && (layoutInformation = componentData.getLayoutInformation()) != null && (componentId = layoutInformation.getComponentId()) != null && StringsKt__StringsKt.contains$default((CharSequence) componentId, (CharSequence) "loki_", false, 2, (Object) null)) {
                            return;
                        }
                        C190Z.LIZ(c1569060qpB2.LIZJ, str2, aweme4, true);
                    }
                }
            });
            c1569060qpB.LIZJ(InterfaceC21508118zc.class, new InterfaceC21508118zc() { // from class: X.190b
                @Override // X.InterfaceC21508118zc
                public final void LIZ(String str2, JSONObject params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (str2 != null) {
                        C190Z.LIZ(c1569060qpB.LIZJ, str2, aweme3, false);
                    }
                }

                @Override // X.InterfaceC21508118zc
                public final void LIZIZ(String str2, JSONObject params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (str2 != null) {
                        C190Z.LIZ(c1569060qpB.LIZJ, str2, aweme3, false);
                    }
                }
            });
            c1569060qpB.LIZJ(InterfaceC1567060qlx.class, new InterfaceC1567060qlx() { // from class: X.0qlz
                @Override // X.InterfaceC1567060qlx
                public final void LIZ(String trackLabel, List list, Long l, String str2, InterfaceC1565110qio iReturn) {
                    Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    ISendTrackService.LIZ.getClass();
                    C930390aD4.LIZ().track(trackLabel, list, l, str2);
                }

                @Override // X.InterfaceC1567060qlx
                public void onAdEvent(String tag, String label, String creativeId, String str2, String str3, String str4, String str5, JSONObject jSONObject) throws JSONException {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(creativeId, "creativeId");
                    C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ(tag, label, creativeId, str2, str3, str4);
                    if (!StringExtKt.isNotNullOrEmpty(str5)) {
                        str5 = null;
                    }
                    c19818112ZcLIZ.LIZLLL(str5, "refer");
                    c19818112ZcLIZ.LIZJ(Boolean.TRUE, "is_mannor");
                    c19818112ZcLIZ.LIZJ(1, "is_from_component");
                    c19818112ZcLIZ.LJIIJ(jSONObject);
                    c19818112ZcLIZ.LJIIIZ();
                }
            });
            final InterfaceC1520890pZU interfaceC1520890pZU = (InterfaceC1520890pZU) this.A.getValue();
            C21510218zx c21510218zx = new C21510218zx(linkedHashMap, c1569060qpB, new AbstractC1520880pZT(context, interfaceC1520890pZU) { // from class: X.0pZs
                @Override // X.InterfaceC1519330pWy
                public final Map<String, InterfaceC1519340pWz> LIZIZ() {
                    return MapsKt__MapsKt.emptyMap();
                }
            });
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("rit", Integer.valueOf(awemeRawAdLIZIZ.getRit())), TuplesKt.to("is_live_preview", Boolean.TRUE), TuplesKt.to("value", awemeRawAdLIZIZ.getCreativeIdStr()));
            C1565490qjQ c1565490qjQ = new C1565490qjQ(C1565550qjW.LIZ(), 2);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            StyleTemplate styleTemplate3 = awemeRawAdLIZIZ.styleTemplate;
            if (styleTemplate3 != null && (componentDataMap = styleTemplate3.getComponentDataMap()) != null) {
                for (final Map.Entry<String, ComponentData> entry : componentDataMap.entrySet()) {
                    String key = entry.getKey();
                    final ComponentData value = entry.getValue();
                    if (key != null && (styleTemplate = awemeRawAdLIZIZ.styleTemplate) != null && (componentRelationMap = styleTemplate.getComponentRelationMap()) != null) {
                        componentRelation = componentRelationMap.get(key);
                    } else {
                        componentRelation = null;
                    }
                    if (!TextUtils.isEmpty(key) && value != null) {
                        linkedHashMap3.put(key, new InterfaceC21504618z3() { // from class: X.190Y
                            @Override // X.InterfaceC21504618z3
                            public final void LIZ(InterfaceC21506818zP interfaceC21506818zP) {
                                C879220YUj.LIZJ(this, interfaceC21506818zP);
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LIZIZ(InterfaceC21506818zP interfaceC21506818zP) {
                                C879220YUj.LJIIJ(this, interfaceC21506818zP);
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LJII(InterfaceC21506818zP interfaceC21506818zP) {
                                C879220YUj.LJII(this, interfaceC21506818zP);
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LJIIIIZZ(InterfaceC21506818zP interfaceC21506818zP) {
                                C879220YUj.LJFF(this, interfaceC21506818zP);
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LJIIJ(InterfaceC21506818zP mannorComponent) {
                                String slotName;
                                String string;
                                List<String> nameList;
                                ComponentRelation.ContainerInfo hide2showContainers;
                                ComponentData.LayoutInformation layoutInformation;
                                Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                                ComponentData value2 = entry.getValue();
                                if (value2 == null || (layoutInformation = value2.getLayoutInformation()) == null || (slotName = layoutInformation.getSlotName()) == null) {
                                    slotName = "default";
                                }
                                ComponentData value3 = entry.getValue();
                                if (value3 == null || (string = Integer.valueOf(value3.getType()).toString()) == null) {
                                    string = "";
                                }
                                ComponentRelation componentRelation2 = componentRelation;
                                if (componentRelation2 != null && (hide2showContainers = componentRelation2.getHide2showContainers()) != null) {
                                    nameList = hide2showContainers.getNameList();
                                } else {
                                    nameList = null;
                                }
                                this.ui(string, slotName, nameList);
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LJFF(InterfaceC21506818zP interfaceC21506818zP, JSONObject jSONObject) {
                                C879220YUj.LJI(this, interfaceC21506818zP, jSONObject);
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LJI(InterfaceC21506818zP interfaceC21506818zP, JSONObject jSONObject) {
                                C879220YUj.LJIIIIZZ(this, interfaceC21506818zP, jSONObject);
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LJIIIZ(InterfaceC21506818zP interfaceC21506818zP, JSONObject jSONObject) {
                                C879220YUj.LJIIJJI(this, interfaceC21506818zP, jSONObject);
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LJ(final InterfaceC21506818zP mannorComponent, JSONObject extra) {
                                String componentId;
                                int renderDelayTime;
                                Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                                Intrinsics.checkNotNullParameter(extra, "extra");
                                C879220YUj.LJIIL(this, mannorComponent, extra);
                                LivePreviewCommonMannorWidget livePreviewCommonMannorWidget = this;
                                ComponentData.LayoutInformation layoutInformation = value.getLayoutInformation();
                                if (layoutInformation != null) {
                                    componentId = layoutInformation.getComponentId();
                                } else {
                                    componentId = null;
                                }
                                livePreviewCommonMannorWidget.getClass();
                                if (componentId != null && StringsKt__StringsKt.contains$default((CharSequence) componentId, (CharSequence) "loki_", false, 2, (Object) null)) {
                                    Pair[] pairArr = new Pair[1];
                                    String data = value.getData();
                                    if (data == null) {
                                        data = "empty data";
                                    }
                                    pairArr[0] = TuplesKt.to("page_data", data);
                                    mannorComponent.setGlobalProps(MapsKt__MapsKt.mutableMapOf(pairArr));
                                    ComponentData.LayoutInformation layoutInformation2 = value.getLayoutInformation();
                                    if (layoutInformation2 != null && layoutInformation2.getRenderDelayTime() != 0) {
                                        renderDelayTime = layoutInformation2.getRenderDelayTime();
                                    } else {
                                        renderDelayTime = 5;
                                    }
                                    final LivePreviewCommonMannorWidget livePreviewCommonMannorWidget2 = this;
                                    ConcurrentHashMap<Runnable, Long> concurrentHashMap = livePreviewCommonMannorWidget2.y;
                                    final ComponentData componentData = value;
                                    final ComponentRelation componentRelation2 = componentRelation;
                                    concurrentHashMap.put(new Runnable() { // from class: X.190c
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() throws JSONException {
                                            String componentId2;
                                            boolean z2;
                                            String str2;
                                            AbstractC917010ZrU abstractC917010ZrU;
                                            String str3;
                                            C920120ZwV c920120ZwV2;
                                            InterfaceC1616790s4A<C916980ZrR> interfaceC1616790s4ATl1;
                                            ComponentRelation.ContainerInfo show2hideContainers;
                                            AbstractC917010ZrU abstractC917010ZrU2;
                                            LivePreviewCommonMannorWidget livePreviewCommonMannorWidget3 = livePreviewCommonMannorWidget2;
                                            InterfaceC21506818zP interfaceC21506818zP = mannorComponent;
                                            ComponentData componentData2 = componentData;
                                            ComponentRelation componentRelation3 = componentRelation2;
                                            if (livePreviewCommonMannorWidget3.j && componentData2 != null) {
                                                ComponentData.LayoutInformation layoutInformation3 = componentData2.getLayoutInformation();
                                                String str4 = null;
                                                nameList = null;
                                                List<String> nameList = null;
                                                str4 = null;
                                                if (layoutInformation3 != null) {
                                                    componentId2 = layoutInformation3.getComponentId();
                                                } else {
                                                    componentId2 = null;
                                                }
                                                String strValueOf = String.valueOf(componentId2);
                                                C1574490qxw c1574490qxw = livePreviewCommonMannorWidget3.z.get(strValueOf);
                                                if (c1574490qxw != null && c1574490qxw.LIZ) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                if (z2) {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("checkComponentStatus: true, 通知展示, slot = ");
                                                    if (c1574490qxw != null && (abstractC917010ZrU2 = c1574490qxw.LIZJ) != null) {
                                                        str3 = abstractC917010ZrU2.LIZ;
                                                    } else {
                                                        str3 = null;
                                                    }
                                                    sb.append(str3);
                                                    sb.append(", id = ");
                                                    sb.append(strValueOf);
                                                    StringBuilderCache.release(sb);
                                                    if (componentRelation3 != null && (show2hideContainers = componentRelation3.getShow2hideContainers()) != null) {
                                                        nameList = show2hideContainers.getNameList();
                                                    }
                                                    VHPreviewContext vHPreviewContextEh2 = livePreviewCommonMannorWidget3.Eh();
                                                    if ((vHPreviewContextEh2 instanceof C920120ZwV) && (c920120ZwV2 = (C920120ZwV) vHPreviewContextEh2) != null && (interfaceC1616790s4ATl1 = c920120ZwV2.tl1()) != null) {
                                                        interfaceC1616790s4ATl1.LIZ(new C916980ZrR(c1574490qxw.LIZJ, true, nameList, new ALambdaS318S0300000_44(interfaceC21506818zP, livePreviewCommonMannorWidget3, componentData2, 14)));
                                                        return;
                                                    }
                                                    return;
                                                }
                                                if (c1574490qxw != null) {
                                                    str2 = c1574490qxw.LIZLLL;
                                                } else {
                                                    str2 = null;
                                                }
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("checkComponentStatus: cardStatus fail, ");
                                                sb2.append(str2);
                                                sb2.append(", slot = ");
                                                if (c1574490qxw != null && (abstractC917010ZrU = c1574490qxw.LIZJ) != null) {
                                                    str4 = abstractC917010ZrU.LIZ;
                                                }
                                                sb2.append(str4);
                                                sb2.append(", id = ");
                                                sb2.append(strValueOf);
                                                StringBuilderCache.release(sb2);
                                                C215122190r.LIZLLL(componentData2, str2, livePreviewCommonMannorWidget3.q, livePreviewCommonMannorWidget3.Kh().getLifecycleOwner());
                                            }
                                        }
                                    }, Long.valueOf(renderDelayTime * 1000));
                                    LivePreviewCommonMannorWidget livePreviewCommonMannorWidget3 = this;
                                    if (livePreviewCommonMannorWidget3.j) {
                                        livePreviewCommonMannorWidget3.xi();
                                    }
                                }
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LIZLLL(InterfaceC21506818zP interfaceC21506818zP, String str2, JSONObject jSONObject) {
                                C879220YUj.LIZ(this, interfaceC21506818zP, str2, jSONObject);
                            }

                            @Override // X.InterfaceC21504618z3
                            public final void LIZJ(InterfaceC21506818zP mannorComponent, int i, int i2, String str2, JSONObject extra) throws JSONException {
                                Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                                Intrinsics.checkNotNullParameter(extra, "extra");
                                C879220YUj.LIZLLL(this, mannorComponent, extra);
                                ComponentData value2 = entry.getValue();
                                LivePreviewCommonMannorWidget livePreviewCommonMannorWidget = this;
                                C215122190r.LIZLLL(value2, str2, livePreviewCommonMannorWidget.q, livePreviewCommonMannorWidget.Kh().getLifecycleOwner());
                            }
                        });
                    }
                }
            }
            this.r = C21505118z8.LIZ.LIZJ(new C21505918zG(context, awemeAdData, logExtra, styleTemplate2, str, linkedHashMap2, interfaceC21508618zh, c21510218zx, mapMutableMapOf, c1565490qjQ, null, null, linkedHashMap3, null, null, false, 2079744));
        }
        InterfaceC215114190j interfaceC215114190j = this.r;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.Xd();
        }
        if (this.s == null) {
            C1568730qoe c1568730qoe = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(Kh().getLifecycleOwner(), null, true);
            if (viewModelProviderLIZ != null) {
                c1568730qoe = (C1568730qoe) viewModelProviderLIZ.get(C1568730qoe.class);
            }
            this.s = c1568730qoe;
        }
        Fragment lifecycleOwner = Kh().getLifecycleOwner();
        if (lifecycleOwner == null) {
            r4 = 0;
        } else {
            C1568730qoe c1568730qoe2 = this.s;
            if (c1568730qoe2 != null && (c1673830tYA3 = c1568730qoe2.b) != null) {
                z = false;
                c1673830tYA3.observe(lifecycleOwner, this.v, false);
            } else {
                z = false;
            }
            C1568730qoe c1568730qoe3 = this.s;
            if (c1568730qoe3 != null && (c1673830tYA2 = c1568730qoe3.d) != null) {
                c1673830tYA2.observe(lifecycleOwner, this.w, z);
            }
            C1568730qoe c1568730qoe4 = this.s;
            if (c1568730qoe4 != null && (c1673830tYA = c1568730qoe4.c) != null) {
                c1673830tYA.observe(lifecycleOwner, this.x, z);
            }
            C1568730qoe c1568730qoe5 = this.s;
            r4 = z;
            if (c1568730qoe5 != null) {
                C1673830tYA<C1574490qxw> c1673830tYA4 = c1568730qoe5.a;
                r4 = z;
                if (c1673830tYA4 != null) {
                    c1673830tYA4.observe(lifecycleOwner, this.u, z);
                    r4 = z;
                }
            }
        }
        C215117190m c215117190m = this.f10191t;
        ConvertPageType[] convertPageTypeArr = new ConvertPageType[7];
        convertPageTypeArr[r4] = ConvertPageType.LIVE_PAGE;
        convertPageTypeArr[1] = ConvertPageType.AD_PROFILE_PAGE;
        convertPageTypeArr[2] = ConvertPageType.PERSONAL_PAGE;
        convertPageTypeArr[3] = ConvertPageType.LANDING_PAGE;
        convertPageTypeArr[4] = ConvertPageType.GOODS_DETAIL_PAGE;
        convertPageTypeArr[5] = ConvertPageType.POI_PAGE;
        convertPageTypeArr[6] = ConvertPageType.SKU_PAGE;
        C787810Uoa.LJFF(c215117190m, CollectionsKt__CollectionsKt.listOf((Object[]) convertPageTypeArr));
        ((C197Z) this.B.getValue()).LIZIZ(this.q);
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        C920120ZwV c920120ZwV;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        if (FeedPreviewLoadOptimizeAB.LIZ()) {
            if ((vHPreviewContext instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContext) != null && (aweme = c920120ZwV.x2) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.adData != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ2.styleTemplate != null) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void ui(String str, String str2, List list) {
        InterfaceC21506818zP interfaceC21506818zPLIZLLL;
        InterfaceC877700YOn interfaceC877700YOnLJIIJ;
        View viewRealView;
        C920120ZwV c920120ZwV;
        InterfaceC1616790s4A<C916980ZrR> interfaceC1616790s4ATl1;
        AbstractC917010ZrU abstractC917010ZrULIZ = C917000ZrT.LIZ(str2);
        int cardType = 0;
        if (abstractC917010ZrULIZ != null) {
            VHPreviewContext vHPreviewContextEh = Eh();
            if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (interfaceC1616790s4ATl1 = c920120ZwV.tl1()) != null) {
                interfaceC1616790s4ATl1.LIZ(new C916980ZrR(abstractC917010ZrULIZ, false, list, null));
            }
            InterfaceC215114190j interfaceC215114190j = this.r;
            if (interfaceC215114190j != null && (interfaceC21506818zPLIZLLL = interfaceC215114190j.LIZLLL(str)) != null && (interfaceC877700YOnLJIIJ = interfaceC21506818zPLIZLLL.LJIIJ()) != null && (viewRealView = interfaceC877700YOnLJIIJ.realView()) != null) {
                viewRealView.setVisibility(8);
            }
        }
        if (Intrinsics.areEqual("1281", str) || Intrinsics.areEqual("2878", str)) {
            Aweme aweme = this.q;
            AnonymousClass1939 anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ();
            if (anonymousClass1939LIZ != null && aweme != null) {
                String strLIZJ = anonymousClass1939LIZ.LIZJ(aweme);
                long jLJIILIIL = anonymousClass1939LIZ.LJIILIIL(aweme);
                HashMap map = new HashMap();
                if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                    CardStruct cardStructLIZIZ = AnonymousClass1938.LIZIZ(aweme);
                    if (cardStructLIZIZ != null) {
                        if (AnonymousClass1938.LJII(cardStructLIZIZ.getCardUrl())) {
                            map.put("sub_refer", "feed_lynx_card");
                        }
                        cardType = cardStructLIZIZ.getCardType();
                    }
                    map.put("card_type_int", Integer.valueOf(cardType));
                }
                AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
                anonymousClass1922.LIZIZ = "close";
                anonymousClass1922.LIZJ = "card";
                anonymousClass1922.LIZ = aweme;
                anonymousClass1922.LIZIZ(strLIZJ);
                anonymousClass1922.LJIIIIZZ = jLJIILIIL;
                anonymousClass1922.LJIIJ = map;
                anonymousClass1939LIZ.LIZLLL(this.context, anonymousClass1922.LIZLLL());
            }
        }
    }
}
