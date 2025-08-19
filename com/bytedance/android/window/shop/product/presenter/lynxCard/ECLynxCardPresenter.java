package com.bytedance.android.window.shop.product.presenter.lynxCard;

import X.C0NGP;
import X.C0NJQ;
import X.C0NJS;
import X.C0NJU;
import X.C0NJY;
import X.C337620D5h;
import X.C596350NKk;
import X.C597380NOj;
import X.C597630NPi;
import X.C606130NjE;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.lynx.LynxInjectData;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.bridge.LynxStatefulBridgeProxy;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.ECLynxSsrParam;
import com.bytedance.android.ec.hybrid.card.api.ECLynxUpdateParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxLoadType;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.card.util.UriUtilKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.window.base.product.lynxcard.ECLynxCardEvent;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBasePresenter;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.product.presenter.lynxCard.ECLynxCardPresenter;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECLynxCardPresenter extends ECWindowHolderBasePresenter implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final Function2<C0NJY, ECLynxCardEvent, Unit> c;
    public final WindowLayoutType d;
    public final Fragment e;
    public List<? extends Object> f;
    public final Lazy g;
    public Function2<? super Long, ? super Map<String, String>, Unit> h;
    public boolean i;
    public final Lazy j;
    public C0NJY k;
    public final C0NJQ l;

    /* renamed from: m, reason: collision with root package name */
    public final C596350NKk f7354m;
    public ViewGroup n;
    public final Lazy o;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    public final ECLynxCard W() {
        return getValue(this, p[0]);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.e.getLifecycle().removeObserver(this);
        super.onUnBind();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(ECLynxCardPresenter.class, "lynxCard", "getLynxCard()Lcom/bytedance/android/ec/hybrid/card/impl/ECLynxCard;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        p = new KProperty[]{mutablePropertyReference1Impl};
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPause() {
        ECLynxCard eCLynxCardW = W();
        if (eCLynxCardW != null) {
            ECLynxCard.LJII(eCLynxCardW, true, "", "", false, false, false, 0, false, ReportExperiment.MASK_REPORT);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        ECLynxCard eCLynxCardW = W();
        if (eCLynxCardW != null) {
            ECLynxCard.LJII(eCLynxCardW, true, "", "", false, false, false, 0, false, ReportExperiment.MASK_REPORT);
        }
    }

    public final void onShow() {
        boolean z;
        T().C.LIZIZ(U(), new AObjectS152S0100000_14(this, 348), false);
        ECLynxCard eCLynxCardW = W();
        if (eCLynxCardW != null) {
            C0NJY c0njy = this.k;
            if (c0njy != null) {
                z = c0njy.l;
            } else {
                z = false;
            }
            ECLynxCard.LJII(eCLynxCardW, true, "list", "", z, false, false, 0, false, ReportExperiment.MASK_REPORT);
        }
        C0NJY c0njy2 = this.k;
        if (c0njy2 != null) {
            c0njy2.l = false;
        }
    }

    public final void X(ECLynxCardErrorType eCLynxCardErrorType) {
        ECLynxCardEvent eCLynxCardEvent;
        ViewGroup viewGroup = this.n;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        setValue(this, p[0], null);
        C0NJY c0njy = this.k;
        if (c0njy != null) {
            int i = C0NGP.LIZ[eCLynxCardErrorType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    eCLynxCardEvent = ECLynxCardEvent.FAILED;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                eCLynxCardEvent = ECLynxCardEvent.TIMEOUT;
            }
            Function2<C0NJY, ECLynxCardEvent, Unit> function2 = this.c;
            if (function2 != null) {
                function2.invoke(c0njy, eCLynxCardEvent);
            }
        }
    }

    public final Map<String, Object> V(C0NJY c0njy) {
        int iIntValue;
        BaseWindowTabViewModel baseWindowTabViewModel = (BaseWindowTabViewModel) this.j.getValue();
        if (baseWindowTabViewModel == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tab_id", baseWindowTabViewModel.f);
        String str = baseWindowTabViewModel.e;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("classification_tab", str);
        Intrinsics.checkNotNullParameter(c0njy, "<this>");
        Integer num = (Integer) c0njy.g.LIZ(C597380NOj.LJ);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        linkedHashMap.put("rank", Integer.valueOf(iIntValue));
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C0NJY c0njy;
        String strLIZJ;
        this.e.getLifecycle().addObserver(this);
        byte[] bArrDecode = null;
        if ((qModel instanceof C0NJY) && (c0njy = (C0NJY) qModel) != null) {
            this.k = c0njy;
            C0NJS c0njs = c0njy.k;
            if (c0njs != null && (strLIZJ = c0njs.LIZJ()) != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
                List<? extends Object> listListOf = CollectionsKt__CollectionsKt.listOf(Integer.valueOf(c0njy.a), strLIZJ);
                String str = c0njy.j;
                if (W() != null && str != null && Intrinsics.areEqual(listListOf, this.f)) {
                    ECLynxUpdateParam eCLynxUpdateParamFromStringAndAppendMap = ECLynxUpdateParam.Companion.fromStringAndAppendMap(str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ec_lynx_props_extra", ECHybridGsonUtilKt.toJSONObject(V(c0njy)))));
                    ECLynxCard eCLynxCardW = W();
                    if (eCLynxCardW != null) {
                        IECLynxCard.DefaultImpls.updateData$default(eCLynxCardW, eCLynxUpdateParamFromStringAndAppendMap, false, 2, null);
                    }
                    onShow();
                    return;
                }
                this.f = listListOf;
                if (W() == null) {
                    setValue(this, p[0], new ECLynxCard());
                }
                ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.g5s).view();
                this.n = viewGroup;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                String strLIZ = C337620D5h.LIZ(c0njy.j, new ALambdaS898S0100000_14(this, 489));
                if (C597630NPi.LJI() == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZJ);
                    sb.append("&loader_name=forest");
                    strLIZJ = StringBuilderCache.release(sb);
                }
                Context context = getView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, strLIZJ, viewGroup);
                builder.timeoutThreshold(2000L);
                builder.pageLifecycle(this.e.getLifecycle());
                builder.initData(strLIZ);
                builder.appendInitData(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ec_lynx_props_extra", ECHybridGsonUtilKt.toJSONObject(V(c0njy)))));
                builder.lifecycle(this.l);
                builder.setLoadStrategy(ECLynxLoadType.PRE_CREATE_VIEW);
                builder.ecGlobalProps(C606130NjE.LIZIZ(T(), String.valueOf(c0njy.a & (-1073741825)), c0njy.c));
                builder.pageName("ec_window_lynx_card");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LynxInjectData lynxInjectDataCreateLynxInjectRawData = BstSDK.createLynxInjectRawData(viewGroup, c0njy);
                if (lynxInjectDataCreateLynxInjectRawData != null) {
                    linkedHashMap.put(lynxInjectDataCreateLynxInjectRawData.getKey(), lynxInjectDataCreateLynxInjectRawData.getData());
                }
                builder.rootGlobalProps(linkedHashMap);
                builder.ecBridgeMap(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ecom.window.click_product", new LynxStatefulBridgeProxy(new ALambdaS898S0100000_14(this, 490), "ecom.window.click_product")), TuplesKt.to("ecom.window.show_bubble", new LynxStatefulBridgeProxy(new ALambdaS898S0100000_14(this, 491), "ecom.window.show_bubble"))));
                C0NJU c0nju = c0njy.f1826m;
                if (c0nju != null) {
                    String strLIZJ2 = c0nju.LIZJ();
                    if (strLIZJ2 != null) {
                        bArrDecode = Base64.decode(strLIZJ2, 0);
                    }
                    builder.intECLynxSsrParam(new ECLynxSsrParam(bArrDecode, StringExtensionsKt.LJFF(C337620D5h.LJIIZILJ(c0nju.LIZ())), c0nju.LIZIZ()));
                }
                ECLynxCard eCLynxCardW2 = W();
                if (eCLynxCardW2 != null) {
                    eCLynxCardW2.load(builder.build());
                }
                onShow();
                return;
            }
            X(ECLynxCardErrorType.FAILED);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0NJQ] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0NKk] */
    public ECLynxCardPresenter(Function2<? super C0NJY, ? super ECLynxCardEvent, Unit> function2, WindowLayoutType windowLayoutType, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = function2;
        this.d = windowLayoutType;
        this.e = fragment;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 813));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 815));
        this.l = new IECLynxCardLifeCycle.Base() { // from class: X.0NJQ
            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onFirstScreen() {
                super.onFirstScreen();
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onRuntimeReady() throws JSONException {
                ECLynxCard eCLynxCardW = this.a.W();
                if (eCLynxCardW != null) {
                    eCLynxCardW.onShow();
                }
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onPreCreateView(boolean z) {
                Integer numValueOf;
                String str;
                ECLynxCardPresenter eCLynxCardPresenter = this.a;
                eCLynxCardPresenter.i = z;
                C0NJY c0njy = eCLynxCardPresenter.k;
                if (c0njy != null) {
                    numValueOf = Integer.valueOf(c0njy.a);
                } else {
                    numValueOf = null;
                }
                String strValueOf = String.valueOf(numValueOf);
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eCLynxCardPresenter.T().doEventAction("ec_window_hit_preload", TuplesKt.to("item_type", strValueOf), TuplesKt.to("use_preload", str));
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                long jLongValue;
                JSONObject resourceInfo;
                String str;
                Long drawEnd;
                Function2<? super Long, ? super Map<String, String>, Unit> function22 = this.a.h;
                int i = 0;
                if (function22 != null) {
                    if (eCLynxCardPerfSession != null && (drawEnd = eCLynxCardPerfSession.getDrawEnd()) != null) {
                        jLongValue = drawEnd.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Long lValueOf = Long.valueOf(jLongValue);
                    Pair[] pairArr = new Pair[3];
                    if (eCLynxCardPerfSession != null) {
                        resourceInfo = eCLynxCardPerfSession.getResourceInfo();
                    } else {
                        resourceInfo = null;
                    }
                    pairArr[0] = TuplesKt.to("resource_perf", ECHybridGsonUtilKt.toJSONString(resourceInfo));
                    if (!this.a.i) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    pairArr[1] = TuplesKt.to("is_preload", str);
                    pairArr[2] = TuplesKt.to("is_end_with_update", "0");
                    function22.invoke(lValueOf, MapsKt__MapsKt.mapOf(pairArr));
                }
                ECWindowViewModel eCWindowViewModelT = this.a.T();
                C0NJY c0njy = this.a.k;
                if (c0njy != null) {
                    i = c0njy.a;
                }
                C595220NGb.LIZ(eCWindowViewModelT, eCLynxCardPerfSession, String.valueOf(i & (-1073741825)), this.a.i);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                String strLIZJ;
                C0NJS c0njs;
                long jLongValue;
                JSONObject resourceInfo;
                String str;
                Long drawEnd;
                Function2<? super Long, ? super Map<String, String>, Unit> function22 = this.a.h;
                int i = 0;
                if (function22 != null) {
                    if (eCLynxCardPerfSession != null && (drawEnd = eCLynxCardPerfSession.getDrawEnd()) != null) {
                        jLongValue = drawEnd.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Long lValueOf = Long.valueOf(jLongValue);
                    Pair[] pairArr = new Pair[3];
                    if (eCLynxCardPerfSession != null) {
                        resourceInfo = eCLynxCardPerfSession.getResourceInfo();
                    } else {
                        resourceInfo = null;
                    }
                    pairArr[0] = TuplesKt.to("resource_perf", ECHybridGsonUtilKt.toJSONString(resourceInfo));
                    if (this.a.i) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    pairArr[1] = TuplesKt.to("is_preload", str);
                    pairArr[2] = TuplesKt.to("is_end_with_update", ProfileManager.VERSION);
                    function22.invoke(lValueOf, MapsKt__MapsKt.mapOf(pairArr));
                }
                ECWindowViewModel eCWindowViewModelT = this.a.T();
                C0NJY c0njy = this.a.k;
                if (c0njy == null || (c0njs = c0njy.k) == null || (strLIZJ = c0njs.LIZJ()) == null) {
                    strLIZJ = "";
                }
                Uri uri = Uri.parse(strLIZJ);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                String strSafeGetQuery = UriUtilKt.safeGetQuery(uri, "first_screen_flag");
                C0NJY c0njy2 = this.a.k;
                if (c0njy2 != null) {
                    i = c0njy2.a;
                }
                C595220NGb.LIZIZ(eCWindowViewModelT, eCLynxCardPerfSession, strSafeGetQuery, String.valueOf(i & (-1073741825)), this.a.i);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.a.X(type);
            }
        };
        this.f7354m = new ObservableProperty<ECLynxCard>() { // from class: X.0NKk
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, ECLynxCard eCLynxCard, ECLynxCard eCLynxCard2) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (eCLynxCard != null) {
                    C596380NKn c596380NKn = (C596380NKn) this.a.g.getValue();
                    c596380NKn.LIZIZ.remove(eCLynxCard);
                    c596380NKn.LIZ.invoke(eCLynxCard);
                }
                if (eCLynxCard2 != null) {
                    ((C596380NKn) this.a.g.getValue()).LIZIZ.add(eCLynxCard2);
                }
            }
        };
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 814));
    }
}
