package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter;

import X.AbstractC986600bfj;
import X.AbstractC995680buN;
import X.C021S;
import X.C028I;
import X.C0WTV;
import X.C1000490c28;
import X.C1000630c2M;
import X.C1000700c2T;
import X.C1007020cCf;
import X.C1007040cCh;
import X.C1501905na;
import X.C1B2O;
import X.C353301Iq;
import X.C506990Jni;
import X.C547560LSt;
import X.C840900Ws1;
import X.C847503Cs;
import X.C972830bJW;
import X.C973550bKg;
import X.C975750bOE;
import X.C976240bP1;
import X.C979750bUg;
import X.C980750bWI;
import X.C981140bWv;
import X.C981910bYA;
import X.C982030bYM;
import X.C983400baZ;
import X.C984020bbZ;
import X.C985180bdR;
import X.C986730bfw;
import X.C987720bhX;
import X.C987740bhZ;
import X.C987770bhc;
import X.C987780bhd;
import X.C987790bhe;
import X.C987820bhh;
import X.C988060bi5;
import X.C988560bit;
import X.C988940bjV;
import X.C988970bjY;
import X.C989900bl3;
import X.C990340bll;
import X.C993790brK;
import X.C993850brQ;
import X.C994350bsE;
import X.C994360bsF;
import X.C994410bsK;
import X.C997300bwz;
import X.C997880bxv;
import X.C998170byO;
import X.C999050bzo;
import X.InterfaceC1000770c2a;
import X.InterfaceC1036180cxh;
import X.InterfaceC973680bKt;
import X.InterfaceC978770bT6;
import X.InterfaceC985860beX;
import X.InterfaceC987320bgt;
import X.InterfaceC987890bho;
import X.InterfaceC995530bu8;
import X.InterfaceC995690buO;
import X.ViewTreeObserverOnGlobalLayoutListenerC987760bhb;
import Y.AObjectS161S0100000_23;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.basic.session.SessionParamsType;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.DiamondPositionComponent;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter.GrouponDiamondCardPresenter;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.AnchorViewProps;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DialogProps;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheData;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.im.infra.utils.IMExtKt;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfFmpOptV2;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfOptSetting;
import com.ss.android.ugc.aweme.basic.experiment.RefactorConfig;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class GrouponDiamondCardPresenter extends AbstractC986600bfj implements InterfaceC985860beX {
    public static final List<Integer> w = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{6, 9, 7});
    public ViewGroup j;
    public AbstractC995680buN k;
    public C983400baZ l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7925m;
    public NearbyDiamondVM n;
    public NearbyC2HomepageRequestViewModel o;
    public C988560bit p;
    public boolean q;
    public boolean r;
    public final C987720bhX s;

    /* renamed from: t, reason: collision with root package name */
    public ViewTreeObserverOnGlobalLayoutListenerC987760bhb f7926t;
    public final AObjectS161S0100000_23 u;
    public final AObjectS161S0100000_23 v;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @Override // X.AbstractC986600bfj
    public final void LJIIJ() {
        if (this.f7925m) {
            this.f7925m = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0bhf, X.0buN] */
    @Override // X.InterfaceC985860beX
    public final View LLLLZ() {
        ?? r0 = this.k;
        if (r0 != 0) {
            return r0.getContainerView();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0bhf, X.0buN] */
    @Override // X.InterfaceC985860beX
    public final View d0() {
        ?? r0 = this.k;
        if (r0 != 0) {
            return r0.getContainerView();
        }
        return null;
    }

    @Override // X.InterfaceC985860beX
    public final int getCardType() {
        NearbyC2DynamicCard nearbyC2DynamicCard;
        C983400baZ c983400baZ = this.f;
        if (c983400baZ != null && (nearbyC2DynamicCard = c983400baZ.LIZ) != null) {
            return nearbyC2DynamicCard.getCardType();
        }
        return -1;
    }

    @Override // X.InterfaceC985860beX
    public final String getLynxSchema() {
        NearbyC2DynamicCard nearbyC2DynamicCard;
        C983400baZ c983400baZ = this.f;
        if (c983400baZ != null && (nearbyC2DynamicCard = c983400baZ.LIZ) != null) {
            return nearbyC2DynamicCard.getSchema();
        }
        return null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
        C983400baZ c983400baZ = this.f;
        if (c983400baZ != null) {
            nearbyC2DynamicCard = c983400baZ.LIZ;
        } else {
            nearbyC2DynamicCard = null;
        }
        NearbyC2LynxCardPreloadManager.LJJ(nearbyC2DynamicCard);
    }

    public final JSONObject LJIJI() {
        NearbyC2DynamicCard nearbyC2DynamicCard;
        JSONObject jSONObject = new JSONObject();
        try {
            LJIILIIL(jSONObject);
            C983400baZ c983400baZ = this.f;
            if (c983400baZ != null && (nearbyC2DynamicCard = c983400baZ.LIZ) != null) {
                nearbyC2DynamicCard.getCardType();
            }
            LJIIJJI(jSONObject);
            LJIILJJIL(jSONObject);
            LJIILL(jSONObject);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.dia.pre.GrouponDiamondCardPresenter", "gnatp", "java/lang/Throwable", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public final boolean LJJ() {
        C999050bzo c999050bzo;
        Boolean boolValueOf;
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.c.LIZ.getPageType());
        if ((c993790brKLJIIL == null || (c999050bzo = c993790brKLJIIL.LJIJJ) == null) && (c999050bzo = ((C980750bWI) ViewModelProviders.of(this.c.LIZ.getFragment()).get(C980750bWI.class)).c) == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(c999050bzo.LIZIZ());
        }
        return C547560LSt.LIZLLL(boolValueOf, false);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0bhf, X.0buN] */
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        MutableLiveData<Pair<Integer, InterfaceC978770bT6>> mutableLiveData;
        MutableLiveData<InterfaceC978770bT6> mutableLiveData2;
        ?? r0 = this.k;
        if (r0 != 0) {
            r0.release();
        }
        ViewTreeObserverOnGlobalLayoutListenerC987760bhb viewTreeObserverOnGlobalLayoutListenerC987760bhb = this.f7926t;
        if (viewTreeObserverOnGlobalLayoutListenerC987760bhb != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC987760bhb.b.getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC987760bhb);
            viewTreeObserverOnGlobalLayoutListenerC987760bhb.a = null;
        }
        NearbyDiamondVM nearbyDiamondVM = this.n;
        if (nearbyDiamondVM != null && (mutableLiveData2 = nearbyDiamondVM.G) != null) {
            mutableLiveData2.removeObserver(this.u);
        }
        NearbyDiamondVM nearbyDiamondVM2 = this.n;
        if (nearbyDiamondVM2 != null && (mutableLiveData = nearbyDiamondVM2.H) != null) {
            mutableLiveData.removeObserver(this.v);
        }
    }

    public final boolean LJIIZILJ() {
        Integer numValueOf;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        C983400baZ c983400baZ;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        RefactorConfig refactorConfig = C990340bll.LIZ;
        if (C990340bll.LIZJ(this.c.LIZ.getPageType()) && (c983400baZ = this.f) != null && (nearbyC2DynamicCard2 = c983400baZ.LIZ) != null && nearbyC2DynamicCard2.getCardType() == 26) {
            return true;
        }
        if (C1000490c28.LIZ()) {
            List<Integer> list = w;
            C983400baZ c983400baZ2 = this.f;
            if (c983400baZ2 != null && (nearbyC2DynamicCard = c983400baZ2.LIZ) != null) {
                numValueOf = Integer.valueOf(nearbyC2DynamicCard.getCardType());
            } else {
                numValueOf = null;
            }
            if (CollectionsKt___CollectionsKt.contains(list, numValueOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0bhf, X.0buN] */
    public final void LJJI() {
        View containerView;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        this.r = true;
        this.c.LIZ.getPageType();
        ?? r0 = this.k;
        View viewFindViewByName = null;
        if (r0 != 0) {
            containerView = r0.getContainerView();
        } else {
            containerView = null;
        }
        if (LJIIZILJ()) {
            if (containerView != null) {
                IMExtKt.setHeight(containerView, -2);
                return;
            }
            return;
        }
        C983400baZ c983400baZ = this.f;
        if (c983400baZ == null || (nearbyC2DynamicCard = c983400baZ.LIZ) == null || nearbyC2DynamicCard.getCardType() != 6) {
            return;
        }
        Intrinsics.checkNotNull(containerView, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.INearbyLynxContainer<*>");
        LynxView lynxView = ((InterfaceC995530bu8) containerView).getLynxView();
        if (lynxView != null) {
            viewFindViewByName = lynxView.findViewByName("page-style-container");
        }
        if (this.f7926t != null) {
            return;
        }
        this.f7926t = new ViewTreeObserverOnGlobalLayoutListenerC987760bhb(viewFindViewByName, containerView, C988970bjY.LIZIZ.LIZ(this.c.LIZ), this.c.LIZ.getPageType());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0bhX] */
    public GrouponDiamondCardPresenter(final C986730bfw vhContext) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.s = new InterfaceC995690buO() { // from class: X.0bhX
            @Override // X.InterfaceC995690buO
            public final boolean LIZ(int i) {
                return i == 0 || i == 1;
            }

            @Override // X.InterfaceC995700buP
            public final Map<String, ? extends Object> LIZIZ(int i, String str) {
                Long lValueOf;
                String str2;
                Boolean boolValueOf;
                boolean z;
                int i2;
                NearbyHalfDialogManager nearbyHalfDialogManagerFj;
                NearbyC2DynamicCard nearbyC2DynamicCard;
                NearbyCities.CityBean cityBean;
                C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(vhContext.LIZ.getPageType());
                String strLJ = null;
                if (nearbyC2FmpManagerLIZIZ != null) {
                    lValueOf = Long.valueOf(nearbyC2FmpManagerLIZIZ.LJIJ);
                } else {
                    lValueOf = null;
                }
                long jLIZJ = C547560LSt.LIZJ(0L, lValueOf);
                HashMap map = new HashMap();
                GrouponDiamondCardPresenter grouponDiamondCardPresenter = this;
                C986730bfw c986730bfw = vhContext;
                NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel = grouponDiamondCardPresenter.o;
                String str3 = "";
                if (nearbyC2HomepageRequestViewModel == null || (cityBean = nearbyC2HomepageRequestViewModel.b) == null || (str2 = cityBean.grouponCityName) == null) {
                    str2 = "";
                }
                map.put("current_location_city", str2);
                InterfaceC987450bh6 interfaceC987450bh6LJ = c986730bfw.LIZ.LJ();
                if (interfaceC987450bh6LJ != null) {
                    boolValueOf = Boolean.valueOf(interfaceC987450bh6LJ.LJFF());
                } else {
                    boolValueOf = null;
                }
                int cardType = 0;
                map.put("is_dark_mode", Boolean.valueOf(C547560LSt.LIZLLL(boolValueOf, false)));
                map.put("nearby_request_mode", Integer.valueOf(NearbyFeedStyle.DUAL.ordinal()));
                map.put("page_type", Integer.valueOf(C979750bUg.LJI(c986730bfw.LIZ.getPageType())));
                C983400baZ c983400baZ = grouponDiamondCardPresenter.f;
                if (c983400baZ != null) {
                    z = c983400baZ.LIZIZ;
                } else {
                    z = false;
                }
                map.put("is_cache", Boolean.valueOf(z));
                map.put("is_preload_template", Boolean.FALSE);
                if (i == 1) {
                    map.put("update_time", Long.valueOf(System.currentTimeMillis()));
                }
                NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel2 = grouponDiamondCardPresenter.o;
                if (nearbyC2HomepageRequestViewModel2 != null) {
                    i2 = nearbyC2HomepageRequestViewModel2.q;
                } else {
                    i2 = 0;
                }
                map.put("page_style", Integer.valueOf(i2));
                C983400baZ c983400baZ2 = grouponDiamondCardPresenter.f;
                if (c983400baZ2 != null && (nearbyC2DynamicCard = c983400baZ2.LIZ) != null) {
                    cardType = nearbyC2DynamicCard.getCardType();
                }
                map.put("card_type", Integer.valueOf(cardType));
                InterfaceC987890bho interfaceC987890bhoLIZ = C847503Cs.LIZIZ.LIZ(c986730bfw.LIZ.getLifecycleOwner());
                if (interfaceC987890bhoLIZ != null && (nearbyHalfDialogManagerFj = interfaceC987890bhoLIZ.fj()) != null) {
                    strLJ = nearbyHalfDialogManagerFj.LJ();
                }
                if (strLJ == null) {
                    strLJ = "";
                }
                map.put("focus_item_id", strLJ);
                map.put("groupon_pad_fold_adapt", C1000490c28.LIZIZ());
                map.put("groupon_enter_time", Long.valueOf(jLIZJ));
                String strLIZJ = PoiServiceImpl.LLJJJJLIIL().LJLJLLL().LIZJ();
                if (strLIZJ != null) {
                    str3 = strLIZJ;
                }
                map.put("loc_mall_channel_bid", str3);
                return map;
            }
        };
        this.u = new AObjectS161S0100000_23(this, 5);
        this.v = new AObjectS161S0100000_23(this, 4);
    }

    @Override // X.AbstractC986600bfj
    public final void LJIIIIZZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r4d);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0bhf, X.0buN] */
    public final void LJJII(boolean z) {
        C987820bhh c987820bhh = new C987820bhh(z);
        ?? r2 = this.k;
        if (r2 != 0) {
            r2.sendEvent("onSkylightShowChanged", c987820bhh.LIZ);
        }
    }

    public final void LJIILIIL(JSONObject jSONObject) {
        String strLJFF = C989900bl3.LJFF(this.c.LIZ.getPageType());
        if (!TextUtils.isEmpty(strLJFF)) {
            try {
                Result.m1866constructorimpl(jSONObject.put("guide_inject_params", new JSONObject(strLJFF)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.dia.pre.GrouponDiamondCardPresenter", "bugup", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Deprecated(message = "老气泡相关参数，替换后删掉")
    public final void LJIILJJIL(JSONObject jSONObject) throws JSONException {
        if (C989900bl3.LJIILJJIL(this.c.LIZ.getPageType())) {
            Iterator<C993850brQ> it = C989900bl3.LIZJ(this.c.LIZ.getPageType()).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C993850brQ next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C993850brQ c993850brQ = next;
                jSONObject.put(c993850brQ.LIZ, c993850brQ.LIZIZ);
            }
            Iterator it2 = C989900bl3.LIZIZ(this.c.LIZ.getPageType()).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                C993850brQ c993850brQ2 = (C993850brQ) next2;
                jSONObject.put(c993850brQ2.LIZ, c993850brQ2.LIZIZ);
            }
        }
    }

    public final DiamondPropsCacheData LJIJ(C987780bhd c987780bhd) {
        C994360bsF c994360bsF = c987780bhd.LIZ;
        int i = c987780bhd.LIZIZ;
        int i2 = c987780bhd.LIZJ;
        int i3 = c987780bhd.LIZLLL;
        String str = c987780bhd.LJ;
        String str2 = c987780bhd.LJFF;
        Integer numLJI = this.c.LIZ.LJI();
        if (numLJI == null) {
            return null;
        }
        String str3 = c994360bsF.LIZ;
        String str4 = "";
        if (str3 != null) {
            str4 = str3;
        }
        DiamondPropsCacheData diamondPropsCacheData = new DiamondPropsCacheData(str4, str, str2, new AnchorViewProps(c994360bsF.LIZLLL, c994360bsF.LJ, c994360bsF.LJFF, c994360bsF.LJI), new DialogProps(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
        diamondPropsCacheData.setSearchHeight(numLJI);
        return diamondPropsCacheData;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0bhf, X.0buN] */
    @Override // X.AbstractC986600bfj, X.InterfaceC986500bfZ
    public final void u0(DiamondCardContextState contextState) {
        MutableLiveData<Pair<Integer, Integer>> mutableLiveData;
        Integer numValueOf;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onCardInvisible contextState: ");
        sb.append(contextState.LIZ);
        sb.append(" cardVisible: ");
        sb.append(this.f7925m);
        CrashlyticsWrapper.log("GrouponDiamondCardPresenter", StringBuilderCache.release(sb));
        if (this.f7925m) {
            this.f7925m = false;
            ?? r0 = this.k;
            if (r0 != 0) {
                r0.onHide();
            }
            LJJII(false);
            NearbyDiamondVM nearbyDiamondVM = this.n;
            if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.N) != null) {
                C983400baZ c983400baZ = this.f;
                if (c983400baZ != null && (nearbyC2DynamicCard = c983400baZ.LIZ) != null) {
                    numValueOf = Integer.valueOf(nearbyC2DynamicCard.getCardType());
                } else {
                    numValueOf = null;
                }
                mutableLiveData.setValue(TuplesKt.to(numValueOf, 2));
            }
        }
    }

    public final void LJIIJJI(JSONObject jSONObject) throws JSONException {
        Object objZk1;
        NearbyBottomDialogStruct nearbyBottomDialogStructG40;
        Integer numValueOf;
        Integer style;
        String str;
        String str2;
        JSONObject jSONObject2 = new JSONObject();
        C988560bit c988560bit = this.p;
        String id = null;
        if (c988560bit != null) {
            objZk1 = c988560bit.Zk1(C979750bUg.LJIIJ(this.c.LIZ.getPageType()), "is_cold_launch");
        } else {
            objZk1 = null;
        }
        jSONObject2.put("is_cold_launch", objZk1);
        jSONObject2.put("life_homepage_fresh_type", C997300bwz.LIZIZ(this.c.LIZ.getPageType()));
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.c.LIZ.getPageType());
        if (nearbyEnterStatusHelperLIZ != null) {
            C988060bi5 c988060bi5LIZ = nearbyEnterStatusHelperLIZ.LIZ();
            if (StringUtilsKt.isNonNullOrEmpty(c988060bi5LIZ.LIZJ)) {
                str = c988060bi5LIZ.LIZJ;
            } else {
                str = c988060bi5LIZ.LIZ;
            }
            jSONObject2.put("previous_enter_from", str);
            if (StringUtilsKt.isNonNullOrEmpty(c988060bi5LIZ.LIZLLL)) {
                str2 = c988060bi5LIZ.LIZLLL;
            } else {
                str2 = c988060bi5LIZ.LIZIZ;
            }
            jSONObject2.put("previous_enter_method", str2);
        }
        jSONObject2.put("life_fresh_action_type", "fresh_dual_outer");
        C998170byO.LIZ(jSONObject2, "nearby_enter_id");
        C998170byO.LIZ(jSONObject2, "nearby_homepage_track_param");
        InterfaceC987890bho interfaceC987890bhoLIZ = C847503Cs.LIZIZ.LIZ(this.c.LIZ.getLifecycleOwner());
        if (interfaceC987890bhoLIZ != null && (nearbyBottomDialogStructG40 = interfaceC987890bhoLIZ.g40()) != null) {
            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.c.LIZ.getPageType());
            if (c993790brKLJIIL != null) {
                numValueOf = Integer.valueOf(C547560LSt.LIZIZ(0, Integer.valueOf(c993790brKLJIIL.LJJIJ)));
            } else {
                numValueOf = null;
            }
            jSONObject2.put("half_scene_type", numValueOf);
            NearbyHalfScreenStruct halfScreen = nearbyBottomDialogStructG40.getHalfScreen();
            if (halfScreen != null) {
                style = halfScreen.getStyle();
            } else {
                style = null;
            }
            jSONObject2.put("half_style", C547560LSt.LIZIZ(0, style));
            NearbyHalfScreenStruct halfScreen2 = nearbyBottomDialogStructG40.getHalfScreen();
            if (halfScreen2 != null) {
                id = halfScreen2.getId();
            }
            jSONObject2.put("half_view_id", id);
        }
        jSONObject.put("common_params", jSONObject2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0bhf, X.0buN] */
    @Override // X.AbstractC986600bfj, X.InterfaceC986500bfZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJIJIL(com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState r5) {
        /*
            r4 = this;
            java.lang.String r0 = "contextState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " onCardVisible contextState: "
            r1.append(r0)
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState$TriggerReason r0 = r5.LIZ
            r1.append(r0)
            java.lang.String r0 = " cardVisible: "
            r1.append(r0)
            boolean r0 = r4.f7925m
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "GrouponDiamondCardPresenter"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r1)
            boolean r0 = r4.f7925m
            r2 = 1
            if (r0 != 0) goto L82
            r4.f7925m = r2
            X.0buN r0 = r4.k
            if (r0 == 0) goto L34
            r0.onShow()
        L34:
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState$TriggerReason r1 = r5.LIZ
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState$TriggerReason r0 = com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState.TriggerReason.INIT
            r3 = 0
            if (r1 == r0) goto L57
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState$TriggerReason r0 = com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState.TriggerReason.DATA_CHANGE
            if (r1 == r0) goto L57
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState$TriggerReason r0 = com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState.TriggerReason.LIFECYCLE
            if (r1 != r0) goto L4d
            X.0bX3 r0 = r5.LIZIZ
            if (r0 == 0) goto L80
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType r1 = r0.LIZ
        L49:
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType r0 = com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType.TOP_TAB
            if (r1 == r0) goto L57
        L4d:
            X.0bX3 r0 = r5.LIZIZ
            if (r0 == 0) goto L7e
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType r1 = r0.LIZ
        L53:
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType r0 = com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType.BOTTOM_TAB
            if (r1 != r0) goto L5a
        L57:
            r4.LJJII(r2)
        L5a:
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM r0 = r4.n
            if (r0 == 0) goto L7d
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r1 = r0.N
            if (r1 == 0) goto L7d
            X.0baZ r0 = r4.f
            if (r0 == 0) goto L72
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard r0 = r0.LIZ
            if (r0 == 0) goto L72
            int r0 = r0.getCardType()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L72:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            r1.setValue(r0)
        L7d:
            return
        L7e:
            r1 = r3
            goto L53
        L80:
            r1 = r3
            goto L49
        L82:
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState$TriggerReason r1 = r5.LIZ
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState$TriggerReason r0 = com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState.TriggerReason.DATA_CHANGE
            if (r1 != r0) goto L7d
            r4.LJJII(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter.GrouponDiamondCardPresenter.LLJJIJIL(com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState):void");
    }

    public final void LJIILL(JSONObject jSONObject) {
        JSONObject jSONObjectPut;
        HashMap<String, Object> mapBl1;
        Object value;
        HashMap<String, Object> mapCl1;
        Object value2;
        HashMap<String, Object> mapDl1;
        Object value3;
        HashMap<String, Object> mapAl1;
        Object value4;
        String str;
        String str2;
        HashMap<String, Object> map = new HashMap<>();
        map.put("enter_from", C979750bUg.LJIIJ(this.c.LIZ.getPageType()));
        map.put("enter_method", "default");
        map.put("life_fresh_action_type", "fresh_dual_outer");
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.c.LIZ.getPageType());
        if (nearbyEnterStatusHelperLIZ != null) {
            C988060bi5 c988060bi5LIZ = nearbyEnterStatusHelperLIZ.LIZ();
            if (StringUtilsKt.isNonNullOrEmpty(c988060bi5LIZ.LIZJ)) {
                str = c988060bi5LIZ.LIZJ;
            } else {
                str = c988060bi5LIZ.LIZ;
            }
            map.put("previous_enter_from", str);
            if (StringUtilsKt.isNonNullOrEmpty(c988060bi5LIZ.LIZLLL)) {
                str2 = c988060bi5LIZ.LIZLLL;
            } else {
                str2 = c988060bi5LIZ.LIZIZ;
            }
            map.put("previous_enter_method", str2);
        }
        map.put("guide_inject_params", C989900bl3.LJFF(this.c.LIZ.getPageType()));
        C988560bit c988560bit = this.p;
        if (c988560bit != null) {
            c988560bit.gl1("diamond", map, SessionParamsType.TRACK_PARAMS);
        }
        try {
            C988560bit c988560bit2 = this.p;
            if (c988560bit2 != null && (mapAl1 = c988560bit2.al1("diamond")) != null) {
                Map<String, Object> mapLIZ = C353301Iq.LIZ(mapAl1);
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ.size()));
                for (Object obj : ((LinkedHashMap) mapLIZ).entrySet()) {
                    Object key = ((Map.Entry) obj).getKey();
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getValue() instanceof XBaseModel) {
                        Object value5 = entry.getValue();
                        Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                        value4 = ((XBaseModel) value5).convert();
                        if (value4 == null) {
                            value4 = MapsKt__MapsKt.emptyMap();
                        }
                    } else {
                        value4 = entry.getValue();
                    }
                    linkedHashMap.put(key, value4);
                }
                jSONObject.put("common_param", new JSONObject(linkedHashMap));
            }
            C988560bit c988560bit3 = this.p;
            if (c988560bit3 != null && (mapDl1 = c988560bit3.dl1("diamond")) != null) {
                Map<String, Object> mapLIZ2 = C353301Iq.LIZ(mapDl1);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ2.size()));
                for (Object obj2 : ((LinkedHashMap) mapLIZ2).entrySet()) {
                    Object key2 = ((Map.Entry) obj2).getKey();
                    Map.Entry entry2 = (Map.Entry) obj2;
                    if (entry2.getValue() instanceof XBaseModel) {
                        Object value6 = entry2.getValue();
                        Intrinsics.checkNotNull(value6, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                        value3 = ((XBaseModel) value6).convert();
                        if (value3 == null) {
                            value3 = MapsKt__MapsKt.emptyMap();
                        }
                    } else {
                        value3 = entry2.getValue();
                    }
                    linkedHashMap2.put(key2, value3);
                }
                jSONObject.put("track_param", new JSONObject(linkedHashMap2));
            }
            C988560bit c988560bit4 = this.p;
            if (c988560bit4 != null && (mapCl1 = c988560bit4.cl1("diamond")) != null) {
                Map<String, Object> mapLIZ3 = C353301Iq.LIZ(mapCl1);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ3.size()));
                for (Object obj3 : ((LinkedHashMap) mapLIZ3).entrySet()) {
                    Object key3 = ((Map.Entry) obj3).getKey();
                    Map.Entry entry3 = (Map.Entry) obj3;
                    if (entry3.getValue() instanceof XBaseModel) {
                        Object value7 = entry3.getValue();
                        Intrinsics.checkNotNull(value7, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                        value2 = ((XBaseModel) value7).convert();
                        if (value2 == null) {
                            value2 = MapsKt__MapsKt.emptyMap();
                        }
                    } else {
                        value2 = entry3.getValue();
                    }
                    linkedHashMap3.put(key3, value2);
                }
                jSONObject.put("schema_param", new JSONObject(linkedHashMap3));
            }
            C988560bit c988560bit5 = this.p;
            if (c988560bit5 != null && (mapBl1 = c988560bit5.bl1("diamond")) != null) {
                Map<String, Object> mapLIZ4 = C353301Iq.LIZ(mapBl1);
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ4.size()));
                for (Object obj4 : ((LinkedHashMap) mapLIZ4).entrySet()) {
                    Object key4 = ((Map.Entry) obj4).getKey();
                    Map.Entry entry4 = (Map.Entry) obj4;
                    if (entry4.getValue() instanceof XBaseModel) {
                        Object value8 = entry4.getValue();
                        Intrinsics.checkNotNull(value8, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                        value = ((XBaseModel) value8).convert();
                        if (value == null) {
                            value = MapsKt__MapsKt.emptyMap();
                        }
                    } else {
                        value = entry4.getValue();
                    }
                    linkedHashMap4.put(key4, value);
                }
                jSONObjectPut = jSONObject.put("extra_param", C021S.LJIIIIZZ(linkedHashMap4));
            } else {
                jSONObjectPut = null;
            }
            Result.m1866constructorimpl(jSONObjectPut);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.dia.pre.GrouponDiamondCardPresenter", "busesp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0160  */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0bhf, X.0buN] */
    /* JADX WARN: Type inference failed for: r1v156, types: [X.0bhf, X.0buN] */
    /* JADX WARN: Type inference failed for: r1v23, types: [X.0bhf, X.0buN] */
    /* JADX WARN: Type inference failed for: r1v24, types: [X.0bhf, X.0buN] */
    /* JADX WARN: Type inference failed for: r1v42, types: [X.0bhf, X.0buN] */
    /* JADX WARN: Type inference failed for: r1v89, types: [X.0bhf, X.0buN] */
    @Override // X.AbstractC986600bfj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.C986590bfi r18) {
        /*
            Method dump skipped, instructions count: 1066
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter.GrouponDiamondCardPresenter.LJII(X.0bfi):void");
    }

    public static final <T extends Number> T LJIILLIIL(T t2, GrouponDiamondCardPresenter grouponDiamondCardPresenter) {
        return Integer.valueOf(UIUtils.px2dip(grouponDiamondCardPresenter.d, t2.floatValue()));
    }

    @Override // X.AbstractC986600bfj
    public final void LJIIIZ(Fragment fragment, LifecycleOwner lifecycleOwner) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<C984020bbZ> mutableLiveData2;
        MutableLiveData<JSONObject> mutableLiveData3;
        MutableLiveData<Pair<JSONObject, Integer>> mutableLiveData4;
        MutableLiveData<List<Pair<JSONObject, Integer>>> mutableLiveData5;
        MutableLiveData<Pair<JSONObject, Integer>> mutableLiveData6;
        MutableLiveData<Triple<NearbyBottomDialogStruct, JSONObject, String>> mutableLiveData7;
        MutableLiveData<C988940bjV> mutableLiveData8;
        MutableLiveData<Pair<Integer, InterfaceC978770bT6>> mutableLiveData9;
        MutableLiveData<InterfaceC978770bT6> mutableLiveData10;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        super.LJIIIZ(fragment, lifecycleOwner);
        this.n = C976240bP1.LIZ(fragment);
        this.o = C981910bYA.LIZ(fragment, this.c.LIZ.getPageType());
        this.p = C987790bhe.LIZ(fragment);
        NearbyDiamondVM nearbyDiamondVM = this.n;
        if (nearbyDiamondVM != null && (mutableLiveData10 = nearbyDiamondVM.G) != null) {
            mutableLiveData10.observeForever(this.u);
        }
        NearbyDiamondVM nearbyDiamondVM2 = this.n;
        if (nearbyDiamondVM2 != null && (mutableLiveData9 = nearbyDiamondVM2.H) != null) {
            mutableLiveData9.observeForever(this.v);
        }
        NearbyDiamondVM nearbyDiamondVM3 = this.n;
        if (nearbyDiamondVM3 != null && (mutableLiveData8 = nearbyDiamondVM3.I) != null) {
            mutableLiveData8.observe(fragment, new C506990Jni(new ALambdaS907S0100000_23(this, 32)));
        }
        NearbyDiamondVM nearbyDiamondVM4 = this.n;
        if (nearbyDiamondVM4 != null && (mutableLiveData7 = nearbyDiamondVM4.F) != null) {
            mutableLiveData7.observe(fragment, new C506990Jni(new ALambdaS907S0100000_23(this, 33)));
        }
        NearbyDiamondVM nearbyDiamondVM5 = this.n;
        if (nearbyDiamondVM5 != null && (mutableLiveData6 = nearbyDiamondVM5.f7927J) != null) {
            mutableLiveData6.observe(fragment, new C506990Jni(new ALambdaS907S0100000_23(this, 34)));
        }
        NearbyDiamondVM nearbyDiamondVM6 = this.n;
        if (nearbyDiamondVM6 != null && (mutableLiveData5 = nearbyDiamondVM6.K) != null) {
            mutableLiveData5.observe(fragment, new C506990Jni(new ALambdaS907S0100000_23(this, 36)));
        }
        NearbyDiamondVM nearbyDiamondVM7 = this.n;
        if (nearbyDiamondVM7 != null && (mutableLiveData4 = nearbyDiamondVM7.L) != null) {
            mutableLiveData4.observe(fragment, new C506990Jni(new ALambdaS907S0100000_23(this, 37)));
        }
        NearbyDiamondVM nearbyDiamondVM8 = this.n;
        if (nearbyDiamondVM8 != null && (mutableLiveData3 = nearbyDiamondVM8.M) != null) {
            mutableLiveData3.observe(fragment, new C506990Jni(new ALambdaS907S0100000_23(this, 38)));
        }
        NearbyDiamondVM nearbyDiamondVM9 = this.n;
        if (nearbyDiamondVM9 != null && (mutableLiveData2 = nearbyDiamondVM9.f7929m) != null) {
            mutableLiveData2.observe(fragment, new C506990Jni(new ALambdaS907S0100000_23(this, 39)));
        }
        NearbyDiamondVM nearbyDiamondVM10 = this.n;
        if (nearbyDiamondVM10 != null && (mutableLiveData = nearbyDiamondVM10.n) != null) {
            mutableLiveData.observe(fragment, new C506990Jni(new ALambdaS907S0100000_23(this, 40)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIII(final C984020bbZ c984020bbZ, boolean z) {
        Integer numValueOf;
        final C987740bhZ c987740bhZ;
        Integer numValueOf2;
        final C1B2O fragment;
        String str;
        final View viewD0;
        NearbyDiamondVM nearbyDiamondVM;
        MutableLiveData<C984020bbZ> mutableLiveData;
        String str2;
        InterfaceC995530bu8 interfaceC995530bu8;
        LynxView lynxView;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        if (c984020bbZ == null) {
            c987740bhZ = 0;
            numValueOf = null;
        } else {
            InterfaceC1000770c2a interfaceC1000770c2a = new InterfaceC1000770c2a() { // from class: X.0bhZ
                @Override // X.InterfaceC1000770c2a
                public final void onClick() {
                }

                @Override // X.InterfaceC1000770c2a
                public final void onDismiss() {
                    C979490bUG.LIZ(new C978570bSm("bubble", "order_bubble", false), this.LIZ.c.LIZ.getPageType());
                }

                @Override // X.InterfaceC1000770c2a
                public final void onFail() {
                    C979490bUG.LIZ(new C978570bSm("bubble", "order_bubble", false), this.LIZ.c.LIZ.getPageType());
                }

                @Override // X.InterfaceC1000770c2a
                public final void onShow() {
                    C979490bUG.LIZ(new C978570bSm("bubble", "order_bubble", true), this.LIZ.c.LIZ.getPageType());
                }
            };
            numValueOf = Integer.valueOf(c984020bbZ.LIZ);
            c987740bhZ = interfaceC1000770c2a;
        }
        C983400baZ c983400baZ = this.f;
        if (c983400baZ != null && (nearbyC2DynamicCard = c983400baZ.LIZ) != null) {
            numValueOf2 = Integer.valueOf(nearbyC2DynamicCard.getCardType());
        } else {
            numValueOf2 = null;
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            if (c987740bhZ != 0) {
                c987740bhZ.onFail();
                return;
            }
            return;
        }
        InterfaceC973680bKt interfaceC973680bKt = this.c.LIZ;
        if (interfaceC973680bKt != null && (fragment = interfaceC973680bKt.getFragment()) != null && c984020bbZ != null) {
            C994410bsK c994410bsK = c984020bbZ.LIZJ;
            if (c994410bsK != null) {
                str = c994410bsK.LJII;
            } else {
                str = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(str)) {
                C994410bsK c994410bsK2 = c984020bbZ.LIZJ;
                if (c994410bsK2 != null) {
                    str2 = c994410bsK2.LJII;
                } else {
                    str2 = null;
                }
                KeyEvent.Callback callbackD0 = d0();
                if ((callbackD0 instanceof InterfaceC995530bu8) && (interfaceC995530bu8 = (InterfaceC995530bu8) callbackD0) != null && (lynxView = interfaceC995530bu8.getLynxView()) != null) {
                    viewD0 = lynxView.findViewByName(str2);
                }
                nearbyDiamondVM = this.n;
                if (nearbyDiamondVM == null && (mutableLiveData = nearbyDiamondVM.f7929m) != null) {
                    mutableLiveData.setValue(null);
                    return;
                }
                return;
            }
            viewD0 = d0();
            if (viewD0 != null) {
                TimonTransmit.android_view_View_post(viewD0, new Runnable() { // from class: com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter.GrouponDiamondCardPresenter$showPopView$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FragmentActivity activity;
                        String str3;
                        final String str4;
                        C1007020cCf c1007020cCfMO;
                        Integer num;
                        Integer num2;
                        Integer num3;
                        Integer num4;
                        String str5;
                        String str6;
                        String str7;
                        String str8;
                        C1B2O c1b2o = fragment;
                        if (c1b2o != null && (activity = c1b2o.getActivity()) != null) {
                            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                            final C984020bbZ c984020bbZ2 = c984020bbZ;
                            View view = viewD0;
                            final GrouponDiamondCardPresenter grouponDiamondCardPresenter = this;
                            final InterfaceC1000770c2a interfaceC1000770c2a2 = c987740bhZ;
                            C994410bsK c994410bsK3 = c984020bbZ2.LIZJ;
                            if (c994410bsK3 != null && (str8 = c994410bsK3.LJ) != null) {
                                builder.LJ = C997880bxv.LIZJ(str8);
                            }
                            C994410bsK c994410bsK4 = c984020bbZ2.LIZJ;
                            InterfaceC973680bKt interfaceC973680bKt2 = null;
                            if (c994410bsK4 != null && (str5 = c994410bsK4.LJI) != null && str5.length() != 0) {
                                View viewInflate = View.inflate(view.getContext(), R.layout.__res_0x7f0d26aa, null);
                                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f48);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f4__res_0x7f0a2b9b);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                C994410bsK c994410bsK5 = c984020bbZ2.LIZJ;
                                if (c994410bsK5 != null && (str7 = c994410bsK5.LJI) != null) {
                                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str7);
                                    lightenImageRequestBuilderLoad.into(smartImageView);
                                    lightenImageRequestBuilderLoad.display();
                                }
                                C994410bsK c994410bsK6 = c984020bbZ2.LIZJ;
                                if (c994410bsK6 != null && (str6 = c994410bsK6.LIZ) != null) {
                                    textView.setText(str6);
                                }
                                builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                                builder.setUseDefaultView(false);
                                builder.setView(viewInflate);
                            } else {
                                C994410bsK c994410bsK7 = c984020bbZ2.LIZJ;
                                if (c994410bsK7 != null && (str3 = c994410bsK7.LIZ) != null) {
                                    builder.LJIILJJIL = str3;
                                }
                            }
                            C994410bsK c994410bsK8 = c984020bbZ2.LIZJ;
                            if (c994410bsK8 != null && (num4 = c994410bsK8.LIZIZ) != null) {
                                builder.LJII = C1501905na.LIZIZ(num4.intValue()) - DuxPopoverLayout.C;
                            }
                            C994410bsK c994410bsK9 = c984020bbZ2.LIZJ;
                            if (c994410bsK9 != null && (num3 = c994410bsK9.LIZJ) != null) {
                                builder.LJIIIIZZ = C1501905na.LIZIZ(num3.intValue());
                            }
                            C994410bsK c994410bsK10 = c984020bbZ2.LIZJ;
                            if (c994410bsK10 != null && (num2 = c994410bsK10.LIZLLL) != null) {
                                builder.LIZLLL = C1501905na.LIZIZ(num2.intValue()) - C1501905na.LIZIZ(5);
                            }
                            C994410bsK c994410bsK11 = c984020bbZ2.LIZJ;
                            if (c994410bsK11 != null && (num = c994410bsK11.LJFF) != null) {
                                builder.LJIIIZ = num.intValue();
                            }
                            builder.LJIJJLI = new InterfaceC1036180cxh() { // from class: X.0c2Q
                                @Override // X.InterfaceC1036180cxh
                                public final void bubbleShow() {
                                    MutableLiveData<C984020bbZ> mutableLiveData2;
                                    NearbyDiamondVM nearbyDiamondVM2 = grouponDiamondCardPresenter.n;
                                    if (nearbyDiamondVM2 != null && (mutableLiveData2 = nearbyDiamondVM2.o) != null) {
                                        mutableLiveData2.setValue(c984020bbZ2);
                                    }
                                    InterfaceC1000770c2a interfaceC1000770c2a3 = interfaceC1000770c2a2;
                                    if (interfaceC1000770c2a3 != null) {
                                        interfaceC1000770c2a3.onShow();
                                    }
                                }
                            };
                            builder.LJIJJ = new DuxPopover.OnBubbleDismissListener() { // from class: X.0c2X
                                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                                public final void bubbleDismiss() {
                                    InterfaceC1000770c2a interfaceC1000770c2a3 = interfaceC1000770c2a2;
                                    if (interfaceC1000770c2a3 != null) {
                                        interfaceC1000770c2a3.onDismiss();
                                    }
                                }
                            };
                            C994410bsK c994410bsK12 = c984020bbZ2.LIZJ;
                            if (c994410bsK12 != null) {
                                str4 = c994410bsK12.LJIIIZ;
                            } else {
                                str4 = null;
                            }
                            builder.LJIJI = new DuxPopover.OnBubbleClickListener() { // from class: X.0c2N
                                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                                public final void clickBubble() {
                                    MutableLiveData<Pair<Integer, InterfaceC978770bT6>> mutableLiveData2;
                                    NearbyDiamondVM nearbyDiamondVM2 = grouponDiamondCardPresenter.n;
                                    if (nearbyDiamondVM2 != null && (mutableLiveData2 = nearbyDiamondVM2.H) != null) {
                                        mutableLiveData2.setValue(TuplesKt.to(Integer.valueOf(c984020bbZ2.LIZ), new InterfaceC978770bT6(str4) { // from class: X.01eV
                                            public final JSONObject LIZ;

                                            @Override // X.InterfaceC978770bT6
                                            public final String getName() {
                                                return "onClickPopView";
                                            }

                                            @Override // X.InterfaceC978770bT6
                                            public final Object getParams() {
                                                return this.LIZ;
                                            }

                                            {
                                                JSONObject jSONObject;
                                                try {
                                                    jSONObject = new JSONObject(str == null ? "{}" : str);
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.dia.pre.GrouponDiamondCardPresenter$showPopView$1$1$11$1$clickBubble$1", "<i", "java/lang/Exception", ProfileManager.VERSION);
                                                    jSONObject = new JSONObject();
                                                }
                                                this.LIZ = jSONObject;
                                            }
                                        }));
                                    }
                                    InterfaceC1000770c2a interfaceC1000770c2a3 = interfaceC1000770c2a2;
                                    if (interfaceC1000770c2a3 != null) {
                                        interfaceC1000770c2a3.onClick();
                                    }
                                }
                            };
                            DuxPopover duxPopover = new DuxPopover(builder);
                            GrouponDiamondCardPresenter grouponDiamondCardPresenter2 = this;
                            View view2 = viewD0;
                            InterfaceC973680bKt interfaceC973680bKt3 = grouponDiamondCardPresenter2.c.LIZ;
                            if (interfaceC973680bKt3 instanceof C981140bWv) {
                                interfaceC973680bKt2 = interfaceC973680bKt3;
                            }
                            C981140bWv c981140bWv = (C981140bWv) interfaceC973680bKt2;
                            if (c981140bWv != null && (c1007020cCfMO = c981140bWv.mO()) != null) {
                                c1007020cCfMO.LIZJ(new C1000630c2M(duxPopover, new C1007040cCh("lynx_pop_view", 100, 1000, true, false, 112), new C1000700c2T(view2, null, null, null, new ALambdaS854S0100000_23(grouponDiamondCardPresenter2, 39), 56)), null);
                            }
                        }
                    }
                });
            }
            nearbyDiamondVM = this.n;
            if (nearbyDiamondVM == null) {
                return;
            } else {
                return;
            }
        }
        if (c987740bhZ != 0) {
            c987740bhZ.onFail();
        }
    }

    public final void LJJIFFI(String str, String str2, boolean z) {
        NearbyC2DynamicCard nearbyC2DynamicCard;
        Integer numValueOf;
        NearbyPageType pageType = this.c.LIZ.getPageType();
        C983400baZ c983400baZ = this.f;
        if (c983400baZ != null && (nearbyC2DynamicCard = c983400baZ.LIZ) != null && (numValueOf = Integer.valueOf(nearbyC2DynamicCard.getCardType())) != null) {
            if (numValueOf.intValue() == 6 || numValueOf.intValue() == 26) {
                C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(pageType);
                if (nearbyC2FmpManagerLIZIZ != null) {
                    nearbyC2FmpManagerLIZIZ.LJJIJL(str, C028I.LIZ(str2), z);
                }
            }
        }
    }

    public final C994360bsF LJIJJ(NearbyHalfScreenStruct nearbyHalfScreenStruct, JSONObject jSONObject, boolean z, int i, Function1<? super C987780bhd, Unit> function1) {
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
        C983400baZ c983400baZ;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        String id;
        InterfaceC995530bu8 interfaceC995530bu8;
        LynxView lynxView;
        View viewFindViewByName;
        MutableLiveData<Boolean> mutableLiveDataIsAppbarLayoutNotCollapsed;
        Integer numId1;
        NearbyBottomDialogStruct nearbyBottomDialogStructG40;
        NearbyHalfScreenStruct halfScreen;
        MutableLiveData<DiamondPositionComponent> mutableLiveData;
        DiamondPositionComponent value;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("anchor_view_name");
            int iLIZ = C985180bdR.LIZ(jSONObject.optInt("card_type"), this.c.LIZ.getPageType());
            String strOptString2 = jSONObject.optString("view_id");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dialog_props");
            if (jSONObjectOptJSONObject != null) {
                iOptInt = jSONObjectOptJSONObject.optInt("y_offset");
            } else {
                iOptInt = 0;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("dialog_props");
            if (jSONObjectOptJSONObject2 != null) {
                iOptInt2 = jSONObjectOptJSONObject2.optInt("x_radius");
            } else {
                iOptInt2 = 0;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("dialog_props");
            if (jSONObjectOptJSONObject3 != null) {
                iOptInt3 = jSONObjectOptJSONObject3.optInt("y_radius");
            } else {
                iOptInt3 = 0;
            }
            String strOptString3 = jSONObject.optString("icon_name");
            if (this.b && (c983400baZ = this.f) != null && (nearbyC2DynamicCard = c983400baZ.LIZ) != null && iLIZ == nearbyC2DynamicCard.getCardType()) {
                NearbyDiamondVM nearbyDiamondVM = this.n;
                if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.P) != null && (value = mutableLiveData.getValue()) != null) {
                    String strLJFF = C547560LSt.LJFF(strOptString2);
                    Intrinsics.checkNotNull(strOptString);
                    Intrinsics.checkNotNull(strOptString3);
                    value.LIZJ(new C987770bhc(iLIZ, iOptInt, iOptInt2, iOptInt3, strLJFF, strOptString, strOptString3));
                }
                InterfaceC987890bho interfaceC987890bhoLIZ = C847503Cs.LIZIZ.LIZ(this.c.LIZ.getLifecycleOwner());
                if (interfaceC987890bhoLIZ != null && (nearbyBottomDialogStructG40 = interfaceC987890bhoLIZ.g40()) != null && (halfScreen = nearbyBottomDialogStructG40.getHalfScreen()) != null) {
                    id = halfScreen.getId();
                } else {
                    id = null;
                }
                if (!TextUtils.isEmpty(id) && !TextUtils.equals(id, strOptString2)) {
                    return null;
                }
                NearbyContainerViewModel nearbyContainerViewModelLJII = this.c.LIZ.LJII();
                if (nearbyContainerViewModelLJII != null && (mutableLiveDataIsAppbarLayoutNotCollapsed = nearbyContainerViewModelLJII.isAppbarLayoutNotCollapsed()) != null && Intrinsics.areEqual(mutableLiveDataIsAppbarLayoutNotCollapsed.getValue(), Boolean.FALSE)) {
                    NearbyPageType pageType = this.c.LIZ.getPageType();
                    Context context = this.c.LIZ.getFragment().getContext();
                    String group = NearbyHalfOptSetting.LIZ().getGroup(strOptString2, this.c.LIZ.getPageType());
                    InterfaceC987320bgt interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(this.c.LIZ.getLifecycleOwner());
                    if (interfaceC987320bgtLIZ != null) {
                        numId1 = interfaceC987320bgtLIZ.id1();
                    } else {
                        numId1 = null;
                    }
                    return C994350bsE.LIZJ(nearbyHalfScreenStruct, pageType, context, group, null, numId1);
                }
                KeyEvent.Callback callbackD0 = d0();
                if (!(callbackD0 instanceof InterfaceC995530bu8) || (interfaceC995530bu8 = (InterfaceC995530bu8) callbackD0) == null || (lynxView = interfaceC995530bu8.getLynxView()) == null || (viewFindViewByName = lynxView.findViewByName(strOptString)) == null) {
                    return null;
                }
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewByName, iArr);
                if (i <= 0) {
                    i = C0WTV.LIZ(this.d);
                }
                C994360bsF c994360bsF = new C994360bsF(strOptString2, Integer.valueOf((((C840900Ws1.LIZIZ() - i) - iArr[1]) - viewFindViewByName.getHeight()) - DuxUnitExtensionKt.dp2px(iOptInt)), Integer.valueOf(iArr[0] + (viewFindViewByName.getWidth() / 2)), Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]), Integer.valueOf(iArr[0] + viewFindViewByName.getWidth()), Integer.valueOf(iArr[1] + viewFindViewByName.getHeight()), Integer.valueOf(DuxUnitExtensionKt.dp2px(iOptInt2)), Integer.valueOf(DuxUnitExtensionKt.dp2px(iOptInt3)));
                if (NearbyHalfFmpOptV2.LIZ() && z) {
                    Intrinsics.checkNotNull(strOptString);
                    String strOptString4 = jSONObject.optString("group_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    c994360bsF = c994360bsF;
                    C987780bhd c987780bhd = new C987780bhd(c994360bsF, iOptInt, iOptInt2, iOptInt3, strOptString, strOptString4);
                    if (function1 != null) {
                        function1.invoke(c987780bhd);
                    } else {
                        DiamondPropsCacheData diamondPropsCacheDataLJIJ = LJIJ(c987780bhd);
                        if (diamondPropsCacheDataLJIJ != null) {
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GrouponDiamondCardPresenter$cacheDiamondInfo$1(this, diamondPropsCacheDataLJIJ, null), 2, null);
                            return c994360bsF;
                        }
                    }
                }
                return c994360bsF;
            }
            return null;
        }
        return null;
    }
}
