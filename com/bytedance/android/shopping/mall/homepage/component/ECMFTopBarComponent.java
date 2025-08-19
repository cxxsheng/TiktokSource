package com.bytedance.android.shopping.mall.homepage.component;

import X.C0NBR;
import X.C0NFR;
import X.C583180MnJ;
import X.C583520Mnr;
import X.C584150Mos;
import X.C587150Mti;
import X.C588370Mvg;
import X.C588570Mw0;
import X.C588590Mw2;
import X.C589520MxX;
import X.C589700Mxp;
import X.C590460Mz3;
import X.C591980N3p;
import X.C592350N5a;
import X.C615020NxZ;
import X.InterfaceC583500Mnp;
import X.InterfaceC583540Mnt;
import X.InterfaceC583580Mnx;
import X.InterfaceC586110Ms2;
import X.InterfaceC588170MvM;
import X.ViewOnLayoutChangeListenerC583480Mnn;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.ECLynxUpdateParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.IDataResolver;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.list.view.ECVirtualLayoutManager;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.android.shopping.api.mall.IECNativeHomeArgument;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.api.mall.model.SearchSuggestWord;
import com.bytedance.android.shopping.api.mall.model.SearchSuggestWordExtra;
import com.bytedance.android.shopping.api.mall.model.SearchSuggestWordItem;
import com.bytedance.android.shopping.api.mall.model.SearchSuggestWordParams;
import com.bytedance.android.shopping.api.mall.model.SingleCardData;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.MallUtil;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.component.ECMFTopBarComponent;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineMap;
import com.bytedance.android.shopping.mall.utils.ECMallGeckoResourceHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.commerce.sdk.mall.legou.impl.LegouMallServiceDefaultImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S0000200_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECMFTopBarComponent extends C583180MnJ implements InterfaceC583580Mnx {
    public ECLynxCard b;
    public Boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public int h;

    /* renamed from: m, reason: collision with root package name */
    public long f7188m;
    public long n;
    public ViewOnLayoutChangeListenerC583480Mnn p;
    public Function2<? super Integer, ? super Integer, Unit> q;
    public final boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7189t;
    public boolean f = true;
    public final List<InterfaceC583540Mnt> i = new ArrayList();
    public int j = 2;
    public int k = 1;
    public C589520MxX l = new C589520MxX(null, 51004, null, null, null, null, null, null, "topbar", null, null, null, null, null, null, null, null, null, null, null, null, -1, false);
    public final C587150Mti o = new C587150Mti(0);

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void onFirstScreen() {
        this.d = true;
        LJIJI(true, false);
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void onStop() {
        LJIILL(false);
    }

    public final C584150Mos LJIILLIIL() {
        return (C584150Mos) this.f7189t.getValue();
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void onDestroy() {
        InterfaceC583500Mnp interfaceC583500MnpLJFF;
        if (LJIILIIL().LIZJ() && (interfaceC583500MnpLJFF = LJIILIIL().LJFF()) != null) {
            interfaceC583500MnpLJFF.CH((C583520Mnr) this.s.getValue());
        }
    }

    public ECMFTopBarComponent() {
        LegouMallServiceDefaultImpl.LIZ().LIZJ();
        this.r = false;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 326));
        this.f7189t = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 329));
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void onDestroyView() {
        VirtualLayoutManager layoutManager;
        ECVirtualLayoutManager eCVirtualLayoutManager;
        ECHybridRecyclerView recyclerView;
        final View viewKitRealView;
        final ViewGroup viewGroup = LJIILIIL().LJIJJLI;
        if (viewGroup != null) {
            ECLynxCard eCLynxCard = this.b;
            if (eCLynxCard != null && (viewKitRealView = eCLynxCard.kitRealView()) != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.07lF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewKitRealView);
                    }
                });
            }
            ViewOnLayoutChangeListenerC583480Mnn viewOnLayoutChangeListenerC583480Mnn = this.p;
            if (viewOnLayoutChangeListenerC583480Mnn != null) {
                viewGroup.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC583480Mnn);
                this.p = null;
            }
        }
        ECHybridListEngine eCHybridListEngine = LJIILIIL().LJ;
        if (eCHybridListEngine != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if ((layoutManager instanceof ECVirtualLayoutManager) && (eCVirtualLayoutManager = (ECVirtualLayoutManager) layoutManager) != null) {
            C584150Mos listener = LJIILLIIL();
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (((ArrayList) eCVirtualLayoutManager.I).contains(listener)) {
                ((ArrayList) eCVirtualLayoutManager.I).remove(listener);
            }
        }
        C584150Mos c584150MosLJIILLIIL = LJIILLIIL();
        c584150MosLJIILLIIL.LIZ = true;
        c584150MosLJIILLIIL.LIZIZ = null;
        c584150MosLJIILLIIL.LIZJ = -1;
        c584150MosLJIILLIIL.LIZLLL = 0;
        c584150MosLJIILLIIL.LJ = 0;
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void C3(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ECLynxCard eCLynxCard = this.b;
        if (eCLynxCard != null) {
            eCLynxCard.updateGlobalPropsByIncrement(data);
        }
    }

    public final void LJIL(String str) {
        ECLynxCard eCLynxCard;
        if (str != null && str.length() != 0 && (eCLynxCard = this.b) != null) {
            IECLynxCard.DefaultImpls.updateData$default(eCLynxCard, ECLynxUpdateParam.Companion.fromString(str), false, 2, null);
        }
    }

    public final void LJIILL(boolean z) {
        String str;
        Map<String, String> landingInfo;
        final ViewGroup viewGroupLJIILL = LJIILIIL().LJIILL();
        if (viewGroupLJIILL == null) {
            return;
        }
        IECNativeHomeArgument iECNativeHomeArgumentLJIILJJIL = LJIILJJIL();
        if (iECNativeHomeArgumentLJIILJJIL != null && (landingInfo = iECNativeHomeArgumentLJIILJJIL.getLandingInfo()) != null) {
            str = landingInfo.get("schema");
        } else {
            str = null;
        }
        ViewGroup.LayoutParams layoutParams = viewGroupLJIILL.getLayoutParams();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        boolean z2 = false;
        if (iHybridHostServiceObtainECHostService != null && iHybridHostServiceObtainECHostService.isSearchNewAbSchema(str)) {
            z2 = true;
        }
        int iDip2Px = -2;
        if (z2) {
            if (layoutParams != null) {
                if (z) {
                    iDip2Px = (int) UIUtils.dip2Px(viewGroupLJIILL.getContext(), 48.0f);
                }
                layoutParams.height = iDip2Px;
            }
        } else if (layoutParams != null) {
            layoutParams.height = -2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLJIILL, layoutParams);
        TimonTransmit.android_view_View_post(viewGroupLJIILL, new Runnable() { // from class: X.0Mnm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC583500Mnp interfaceC583500MnpLJFF = this.LJIILIIL().LJFF();
                if (interfaceC583500MnpLJFF != null) {
                    interfaceC583500MnpLJFF.D6();
                }
                this.LJIILIIL().LJIIJJI.setValue(Integer.valueOf(viewGroupLJIILL.getHeight()));
            }
        });
    }

    public final void LJIJJLI(String str) {
        JSONObject jSONObject;
        try {
            ECLynxCard eCLynxCard = this.b;
            if (eCLynxCard != null) {
                ECLynxUpdateParam.Companion companion = ECLynxUpdateParam.Companion;
                if (str != null && str.length() != 0) {
                    jSONObject = new JSONObject(str);
                } else {
                    jSONObject = new JSONObject();
                }
                IECLynxCard.DefaultImpls.updateData$default(eCLynxCard, companion.fromMap(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("skin", jSONObject))), false, 2, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.com3.ecm14", "uskid", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZIZ(C588590Mw2.LIZIZ, " handleDouyinSkinForLynx topbar update error ");
        }
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void onCreate(Bundle bundle) {
        InterfaceC583500Mnp interfaceC583500MnpLJFF;
        Boolean boolAq;
        C615020NxZ.LIZ(InterfaceC583580Mnx.class, this, LJIIL());
        IECNativeHomeHost iECNativeHomeHost = LJIILIIL().LIZJ;
        Boolean boolValueOf = null;
        if (iECNativeHomeHost != null) {
            boolValueOf = Boolean.valueOf(iECNativeHomeHost.isDarkMode());
        }
        this.c = boolValueOf;
        if (LJIILIIL().LIZJ() && (interfaceC583500MnpLJFF = LJIILIIL().LJFF()) != null && (boolAq = interfaceC583500MnpLJFF.Aq((C583520Mnr) this.s.getValue())) != null) {
            this.g = boolAq.booleanValue();
        }
    }

    public final void LJIIZILJ(final String result) {
        List<SearchSuggestWordItem> data;
        SearchSuggestWordItem searchSuggestWordItem;
        SearchSuggestWordParams params;
        SearchSuggestWordExtra extra;
        Integer intOrNull;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.length() == 0) {
            return;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C588570Mw0.LIZIZ, "handle search world success");
        Object objFromJson = null;
        try {
            objFromJson = new Gson().fromJson(result, SearchSuggestWord.class);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.com3.ecm14", "hseawo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        SearchSuggestWord searchSuggestWord = (SearchSuggestWord) objFromJson;
        if (searchSuggestWord != null && (data = searchSuggestWord.getData()) != null && (searchSuggestWordItem = (SearchSuggestWordItem) CollectionsKt___CollectionsKt.getOrNull(data, 0)) != null && (params = searchSuggestWordItem.getParams()) != null && (extra = params.getExtra()) != null) {
            String loadMore = extra.getLoadMore();
            if (loadMore != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(loadMore)) != null) {
                this.j = intOrNull2.intValue();
            }
            String refresh = extra.getRefresh();
            if (refresh != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(refresh)) != null) {
                this.k = intOrNull.intValue();
            }
        }
        LJIILIIL().LJIIJ.postDelayed(new Runnable() { // from class: X.0Mnq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ECLynxCard eCLynxCard = this.a.b;
                if (eCLynxCard != null) {
                    IECLynxCard.DefaultImpls.updateData$default(eCLynxCard, ECLynxUpdateParam.Companion.fromString(result), false, 2, null);
                }
            }
        }, 500L);
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void LIZIZ(int i, List apiKeyList) {
        Intrinsics.checkNotNullParameter(apiKeyList, "apiKeyList");
        if (Intrinsics.areEqual("load_more", "load_more")) {
            IECNativeHomeArgument iECNativeHomeArgumentLJIILJJIL = LJIILJJIL();
            if ((iECNativeHomeArgumentLJIILJJIL != null && iECNativeHomeArgumentLJIILJJIL.getMallUpdateSuggestWorldByLynxCard()) || i % this.j != 0) {
                return;
            }
            ((ArrayList) apiKeyList).add("suggest_words");
        }
    }

    @Override // X.InterfaceC583580Mnx
    public final void Lk(boolean z, boolean z2) {
        String str;
        if (Intrinsics.areEqual(this.c, Boolean.valueOf(z))) {
            return;
        }
        this.c = Boolean.valueOf(z);
        if (z2) {
            if (z) {
                str = "dark";
            } else {
                str = "light";
            }
            ECLynxCard eCLynxCard = this.b;
            if (eCLynxCard != null) {
                eCLynxCard.updateGlobalPropsByIncrement(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("appTheme", str)));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d9  */
    @Override // X.C583140MnF, X.InterfaceC583130MnE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.bytedance.android.shopping.api.mall.model.HomePageDTO r12, com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO r13) {
        /*
            r11 = this;
            java.lang.String r0 = "homePage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            androidx.fragment.app.Fragment r0 = r11.LJIIL()
            boolean r0 = r0.isAdded()
            if (r0 != 0) goto L10
            return
        L10:
            com.bytedance.android.shopping.api.mall.model.HomePageBffDTO r0 = r12.getBff()
            r4 = 0
            if (r0 == 0) goto Le6
            com.bytedance.android.shopping.api.mall.model.SingleCardData r0 = r0.getTopBar()
            if (r0 == 0) goto Le6
            java.lang.String r3 = r0.getLynxSchema()
        L21:
            com.bytedance.android.shopping.api.mall.model.HomePageBffDTO r0 = r12.getBff()
            if (r0 == 0) goto Le3
            com.bytedance.android.shopping.api.mall.model.SingleCardData r0 = r0.getTopBar()
            if (r0 == 0) goto Le3
            java.lang.String r5 = r0.getLynxData()
        L31:
            androidx.fragment.app.Fragment r0 = r11.LJIIL()
            android.content.Context r2 = r0.getContext()
            X.0Mmt r0 = r11.LJIILIIL()
            com.bytedance.android.shopping.mall.homepage.component.ECFMiddleware r0 = (com.bytedance.android.shopping.mall.homepage.component.ECFMiddleware) r0
            java.lang.String r7 = r0.LJIIJ()
            r1 = 0
            r8 = 1
            if (r3 == 0) goto Le0
            int r0 = r3.length()
            if (r0 == 0) goto Le0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
            com.bytedance.android.ec.hybrid.ECHybrid r0 = com.bytedance.android.ec.hybrid.ECHybrid.INSTANCE
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostService r0 = r0.obtainECHostService()
            java.lang.String r10 = "mall_search_straight_out_sync"
            if (r0 == 0) goto L68
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService r0 = r0.getHostAB()
            if (r0 == 0) goto L68
            java.lang.Object r0 = r0.getValue(r10, r9)
            if (r0 == 0) goto L68
            r9 = r0
        L68:
            kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            X.0NBR r6 = X.C0NBR.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Key : "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ", Value: "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r6, r0)
            java.lang.Number r9 = (java.lang.Number) r9
            int r0 = r9.intValue()
            if (r0 != r8) goto Ld9
            if (r2 == 0) goto Ld9
            X.0Mmt r0 = r11.LJIILIIL()
            com.bytedance.android.shopping.mall.homepage.component.ECFMiddleware r0 = (com.bytedance.android.shopping.mall.homepage.component.ECFMiddleware) r0
            kotlin.Lazy r0 = r0.LJII
            java.lang.Object r6 = r0.getValue()
            X.0Moe r6 = (X.InterfaceC584010Moe) r6
            if (r6 == 0) goto Lb5
            java.lang.String r0 = "page_name"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r7)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            java.lang.String r0 = "load_search_cache"
            java.lang.Object r0 = r6.LIZLLL(r0, r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto Le1
        Lb5:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            java.lang.String r0 = "_lynx_search_cache"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "ec_mall_lynx_cache"
            android.content.SharedPreferences r0 = X.C583750MoE.LIZLLL(r2, r0)
            java.lang.String r0 = X.C583750MoE.LJIIIIZZ(r2, r0, r1, r1)
            if (r0 != 0) goto Le1
            r0 = r5
            if (r0 != 0) goto Le1
        Ld9:
            if (r5 != 0) goto Ldd
            java.lang.String r5 = ""
        Ldd:
            r11.LJIJ(r3, r5, r4)
        Le0:
            return
        Le1:
            r5 = r0
            goto Ldd
        Le3:
            r5 = r4
            goto L31
        Le6:
            r3 = r4
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.component.ECMFTopBarComponent.LJIIIIZZ(com.bytedance.android.shopping.api.mall.model.HomePageDTO, com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO):void");
    }

    public final void LJIJI(boolean z, boolean z2) {
        boolean z3;
        int iW9;
        InterfaceC586110Ms2 interfaceC586110Ms2;
        InterfaceC588170MvM interfaceC588170MvMRh;
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("topBarVisibility: renderFinished=");
        sb.append(this.e);
        sb.append(", visible=");
        sb.append(this.g);
        sb.append(" ,firstScreened=");
        sb.append(this.d);
        sb.append(", topBarFirstShow=");
        sb.append(this.f);
        sb.append(' ');
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
        ECHybridListEngine eCHybridListEngine = LJIILIIL().LJ;
        if (this.e && this.d && eCHybridListEngine != null) {
            if (!this.g) {
                z3 = false;
            } else {
                z3 = this.f;
            }
            IDataResolver iDataResolver = (IDataResolver) eCHybridListEngine.getAbility(IDataResolver.class);
            if (iDataResolver != null) {
                iW9 = iDataResolver.W9();
            } else {
                iW9 = 0;
            }
            IDataResolver iDataResolver2 = (IDataResolver) eCHybridListEngine.getAbility(IDataResolver.class);
            String strXt = null;
            if (iDataResolver2 != null) {
                strXt = iDataResolver2.Xt();
            }
            boolean zAreEqual = Intrinsics.areEqual(strXt, "cache");
            ECLynxCard eCLynxCard = this.b;
            if (eCLynxCard != null) {
                ECLynxCard.LJII(eCLynxCard, this.g, "page", ECLynxCard.Companion.getPageSource("page", z, z2), z3, false, zAreEqual, iW9, false, 144);
            }
            ActivityResultCaller activityResultCallerLJIIL = LJIIL();
            if ((activityResultCallerLJIIL instanceof InterfaceC586110Ms2) && (interfaceC586110Ms2 = (InterfaceC586110Ms2) activityResultCallerLJIIL) != null && (interfaceC588170MvMRh = interfaceC586110Ms2.rh()) != null) {
                interfaceC588170MvMRh.LIZ(this.g, z3);
            }
            if (z3) {
                this.f = false;
            }
        }
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void LJIIJ(Configuration newConfig, int i, int i2) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        ECLynxCard eCLynxCard = this.b;
        if (eCLynxCard != null) {
            eCLynxCard.LIZIZ(i, i2);
        }
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void LJI(boolean z, boolean z2, boolean z3) {
        if (LJIILIIL().LIZJ()) {
            return;
        }
        this.g = z;
        LJIJI(z2, z3);
    }

    public final void LJIJ(String str, final String str2, final Map<String, ? extends Object> map) {
        ViewGroup viewGroupLJIILL;
        Integer numValueOf;
        String str3;
        String queryParameter;
        ECMallFragment eCMallFragment;
        Map<String, String> landingInfo;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0 || (viewGroupLJIILL = LJIILIIL().LJIILL()) == null) {
            return;
        }
        IECNativeHomeArgument iECNativeHomeArgumentLJIILJJIL = LJIILJJIL();
        if (iECNativeHomeArgumentLJIILJJIL != null && !iECNativeHomeArgumentLJIILJJIL.getEnableTopBar()) {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C0NFR.LIZIZ, "disable init top bar");
            return;
        }
        IECNativeHomeArgument iECNativeHomeArgumentLJIILJJIL2 = LJIILJJIL();
        if (iECNativeHomeArgumentLJIILJJIL2 != null) {
            numValueOf = Integer.valueOf(iECNativeHomeArgumentLJIILJJIL2.getRenderThreadStrategy());
        } else {
            numValueOf = null;
        }
        String strLJIIL = ToolsKt.LJIIL(numValueOf, str);
        C589700Mxp.LJIILJJIL(viewGroupLJIILL);
        IECNativeHomeArgument iECNativeHomeArgumentLJIILJJIL3 = LJIILJJIL();
        if (iECNativeHomeArgumentLJIILJJIL3 != null && (landingInfo = iECNativeHomeArgumentLJIILJJIL3.getLandingInfo()) != null) {
            str3 = landingInfo.get("schema");
        } else {
            str3 = null;
        }
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && iHybridHostServiceObtainECHostService.isSearchNewAbSchema(str3)) {
            Fragment fragmentLJIIL = LJIIL();
            if ((fragmentLJIIL instanceof ECMallFragment) && (eCMallFragment = (ECMallFragment) fragmentLJIIL) != null) {
                eCMallFragment.cW();
            }
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C0NFR c0nfr = C0NFR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start init top_bar, state is ");
        sb.append(this.h);
        ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb));
        if (this.b != null) {
            String queryParameter2 = "";
            if (strLJIIL == null) {
                queryParameter = "";
            } else {
                queryParameter = Uri.parse(strLJIIL).getQueryParameter("surl");
                if (queryParameter == null) {
                    queryParameter = strLJIIL;
                }
            }
            ECLynxCard eCLynxCard = this.b;
            if (eCLynxCard != null) {
                String str4 = eCLynxCard.a.LJIILIIL;
                if (str4 == null) {
                    str4 = "";
                }
                queryParameter2 = Uri.parse(str4).getQueryParameter("surl");
                if (queryParameter2 == null) {
                    queryParameter2 = str4;
                }
            }
            if (Intrinsics.areEqual(queryParameter, queryParameter2)) {
                ECLynxCard eCLynxCard2 = this.b;
                if (eCLynxCard2 != null && this.h == 2) {
                    IECLynxCard.DefaultImpls.updateData$default(eCLynxCard2, ECLynxUpdateParam.Companion.fromStringAndAppendMap(str2, map), false, 2, null);
                    return;
                }
                int i = this.h;
                if (i != 3 && i != 0) {
                    if (i == 1) {
                        ((ArrayList) this.i).add(new InterfaceC583540Mnt() { // from class: X.0Mno
                            @Override // X.InterfaceC583540Mnt
                            public final void onSuccess() {
                                ECMFTopBarComponent eCMFTopBarComponent = this.LIZ;
                                String str5 = str2;
                                Map<String, ? extends Object> map2 = map;
                                ECLynxCard eCLynxCard3 = eCMFTopBarComponent.b;
                                if (eCLynxCard3 != null) {
                                    IECLynxCard.DefaultImpls.updateData$default(eCLynxCard3, ECLynxUpdateParam.Companion.fromStringAndAppendMap(str5, map2), false, 2, null);
                                }
                            }
                        });
                    }
                    final long jCurrentTimeMillis2 = System.currentTimeMillis();
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.bytedance.android.shopping.mall.homepage.component.ECMFTopBarComponent$recordMallTopBarInitDuration$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DataEngineMap.LIZ.getClass();
                            DataEngineMap.LIZ("bottom_xtab").LJIIZILJ(new ALambdaS0S0000200_14(jCurrentTimeMillis, jCurrentTimeMillis2, 1));
                        }
                    });
                    return;
                }
                LJIJJ(viewGroupLJIILL, strLJIIL, str2, map);
                return;
            }
        }
        LJIJJ(viewGroupLJIILL, strLJIIL, str2, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJJ(final ViewGroup viewGroup, String str, String str2, Map<String, ? extends Object> map) {
        Integer numValueOf;
        Object value;
        Object value2;
        ECVirtualLayoutManager eCVirtualLayoutManager;
        ECHybridRecyclerView recyclerView;
        IHybridHostABService hostAB;
        Object value3;
        IHybridHostABService hostAB2;
        IHybridHostABService hostAB3;
        IECNativeHomeArgument iECNativeHomeArgumentLJIILJJIL = LJIILJJIL();
        VirtualLayoutManager layoutManager = null;
        if (iECNativeHomeArgumentLJIILJJIL != null) {
            numValueOf = Integer.valueOf(iECNativeHomeArgumentLJIILJJIL.getRenderThreadStrategy());
        } else {
            numValueOf = null;
        }
        String strLJIIL = ToolsKt.LJIIL(numValueOf, str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLJIIJ = LJIILIIL().LJIIJ();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NFR c0nfr = C0NFR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start preload topbar : schema: ");
        sb.append(str);
        ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        ECLynxCard eCLynxCard = new ECLynxCard();
        this.b = eCLynxCard;
        this.l = C589520MxX.LIZ(this.l, strLJIIL, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, 8388606);
        String strLJIILLIIL = LJIILIIL().LJIILLIIL();
        Pair[] pairArr = new Pair[3];
        Boolean bool = Boolean.FALSE;
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        IHybridHostService iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService == null || (hostAB3 = iHybridHostServiceObtainECHostService.getHostAB()) == null || (value = hostAB3.getValue("ec_mall_search_box_enhance_legou", bool)) == null) {
            value = bool;
        }
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Key : ");
        sb2.append("ec_mall_search_box_enhance_legou");
        sb2.append(", Value: ");
        sb2.append(value);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb2));
        pairArr[0] = TuplesKt.to("ecMallSearchBoxEnhancdAB", value);
        IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService2 == null || (hostAB2 = iHybridHostServiceObtainECHostService2.getHostAB()) == null || (value2 = hostAB2.getValue("ec_mall_search_box_animate_legou", bool)) == null) {
            value2 = bool;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Key : ");
        sb3.append("ec_mall_search_box_animate_legou");
        sb3.append(", Value: ");
        sb3.append(value2);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb3));
        pairArr[1] = TuplesKt.to("ecMallSearchBoxAnimateAB", value2);
        IHybridHostService iHybridHostServiceObtainECHostService3 = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService3 != null && (hostAB = iHybridHostServiceObtainECHostService3.getHostAB()) != null && (value3 = hostAB.getValue("ec_mall_first_screen_render_optimize", bool)) != 0) {
            bool = value3;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Key : ");
        sb4.append("ec_mall_first_screen_render_optimize");
        sb4.append(", Value: ");
        sb4.append(bool);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb4));
        pairArr[2] = TuplesKt.to("ecFirstScreenRenderOptimizeAB", bool);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(MallUtil.LIZ(eCLynxCard, null));
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Lifecycle lifecycle = LJIIL().getLifecycle();
        ECMallGeckoResourceHelper eCMallGeckoResourceHelper = ECMallGeckoResourceHelper.a;
        ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, lifecycle, viewGroup, ECMallGeckoResourceHelper.LIZ(strLJIIL));
        builder.initData(str2);
        builder.appendInitData(mapMutableMapOf);
        builder.pageName(strLJIIJ);
        builder.timeoutThreshold(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        builder.ecGlobalProps(LJIILIIL().LJIILIIL());
        builder.addConsumerBehavior(CommonUtilKt.behaviorBySchema(strLJIIL));
        builder.rootGlobalProps(LJIILIIL().LJIIIZ());
        builder.LJIJI = C589700Mxp.LJII();
        builder.LIZ(LJIILIIL().LJIJJLI());
        builder.ecLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        final ECLynxCard eCLynxCard2 = this.b;
        C590460Mz3 c590460Mz3 = new C590460Mz3(eCLynxCard2) { // from class: com.bytedance.android.shopping.mall.homepage.component.ECMFTopBarComponent$preloadTopBar$builder$1
            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadSuccess() {
                super.onLoadSuccess();
                ECHybridExtensionsKt.LIZIZ(new ALambdaS845S0100000_14(this.d, 328));
            }

            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onFirstScreen() {
                LynxView lynxView;
                View viewFindViewByName;
                View childAt = viewGroup.getChildAt(0);
                if ((childAt instanceof LynxView) && (lynxView = (LynxView) childAt) != null && (viewFindViewByName = lynxView.findViewByName("search_card")) != null) {
                    Integer numValueOf2 = Integer.valueOf(viewFindViewByName.getHeight());
                    if (numValueOf2.intValue() > 0) {
                        ECMFTopBarComponent eCMFTopBarComponent = this.d;
                        int iIntValue = numValueOf2.intValue();
                        IECNativeHomeHost iECNativeHomeHost = eCMFTopBarComponent.LJIILIIL().LIZJ;
                        if (iECNativeHomeHost != null) {
                            iECNativeHomeHost.notifySearchCardHeight(iIntValue);
                        }
                    }
                }
            }

            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void createViewDuration(long j) {
                this.d.f7188m = j;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0103  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x0144  */
            /* JADX WARN: Type inference failed for: r1v15, types: [X.0Mnn, android.view.View$OnLayoutChangeListener] */
            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onTimingSetup(java.util.Map<java.lang.String, ? extends java.lang.Object> r53) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 341
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.component.ECMFTopBarComponent$preloadTopBar$builder$1.onTimingSetup(java.util.Map):void");
            }

            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str3) throws JSONException {
                Intrinsics.checkNotNullParameter(type, "type");
                super.onLoadFailed(type, num, str3);
                ECHybridExtensionsKt.LIZIZ(new ALambdaS845S0100000_14(this.d, 327));
                ECMFTopBarComponent eCMFTopBarComponent = this.d;
                eCMFTopBarComponent.l = C589520MxX.LIZ(eCMFTopBarComponent.l, null, null, 0, num, str3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, 8388579);
                this.d.LJIILIIL().LJJ(this.d.l);
                ECMFTopBarComponent eCMFTopBarComponent2 = this.d;
                eCMFTopBarComponent2.l = C589520MxX.LIZ(eCMFTopBarComponent2.l, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, true, 4194303);
            }
        };
        C587150Mti record = this.o;
        Intrinsics.checkNotNullParameter(record, "record");
        c590460Mz3.c = record;
        builder.lifecycle(c590460Mz3);
        builder.LJJIIJZLJL = LJIILIIL().LJIIIZ;
        builder.setLoadStrategy(C588370Mvg.LIZ(C588370Mvg.LIZ, strLJIILLIIL, 51004, 4));
        builder.ecBridgeMap(linkedHashMap);
        builder.sceneID(strLJIILLIIL);
        builder.LJJI = 51004;
        ECLynxBuildUtilKt.LIZ(builder, new C592350N5a(strLJIIJ, strLJIILLIIL));
        this.h = 1;
        ECLynxCard eCLynxCard3 = this.b;
        if (eCLynxCard3 != null) {
            eCLynxCard3.load(builder.build());
        }
        this.n = System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.r) {
            this.q = new ALambdaS951S0100000_14(this, 39);
            ECHybridListEngine eCHybridListEngine = LJIILIIL().LJ;
            if (eCHybridListEngine != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
                layoutManager = recyclerView.getLayoutManager();
            }
            if ((layoutManager instanceof ECVirtualLayoutManager) && (eCVirtualLayoutManager = (ECVirtualLayoutManager) layoutManager) != null) {
                C584150Mos listener = LJIILLIIL();
                Intrinsics.checkNotNullParameter(listener, "listener");
                if (!((ArrayList) eCVirtualLayoutManager.I).contains(listener)) {
                    ((ArrayList) eCVirtualLayoutManager.I).add(listener);
                }
            }
        }
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void LJFF(String apiKey, ECHybridNetworkVO eCHybridNetworkVO, String result, boolean z, HomePageDTO homePageDTO) {
        String lynxSchema;
        String lynxData;
        JSONObject jSONObject;
        SingleCardData topBar;
        SingleCardData topBar2;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        if (LJIIL().isAdded()) {
            HomePageBffDTO bff = homePageDTO.getBff();
            Map<String, ? extends Object> mapMapOf = null;
            if (bff != null && (topBar2 = bff.getTopBar()) != null) {
                lynxSchema = topBar2.getLynxSchema();
            } else {
                lynxSchema = null;
            }
            HomePageBffDTO bff2 = homePageDTO.getBff();
            if (bff2 == null || (topBar = bff2.getTopBar()) == null || (lynxData = topBar.getLynxData()) == null) {
                lynxData = "";
            }
            View view = LJIIL().getView();
            if (lynxSchema != null && lynxSchema.length() != 0 && view != null) {
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C588570Mw0.LIZIZ, "initOrRefreshSucc, start handle topBar");
                String str = LJIILIIL().LJJII.LIZJ;
                HybridAppInfoService.INSTANCE.getClass();
                if (HybridAppInfoService.LJII()) {
                    if (str != null && str.length() != 0) {
                        jSONObject = new JSONObject(str);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("skin", jSONObject));
                }
                LJIJ(lynxSchema, lynxData, mapMapOf);
            }
        }
    }
}
