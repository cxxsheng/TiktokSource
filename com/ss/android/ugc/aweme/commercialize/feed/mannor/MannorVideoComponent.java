package com.ss.android.ugc.aweme.commercialize.feed.mannor;

import X.AbstractC21404118iq;
import X.AnonymousClass1910;
import X.AnonymousClass1911;
import X.AnonymousClass1916;
import X.AnonymousClass1917;
import X.AnonymousClass1918;
import X.C04BW;
import X.C0YXU;
import X.C13HO;
import X.C146D;
import X.C14AT;
import X.C1567830qnC;
import X.C1569790qqM;
import X.C1572910qvO;
import X.C1573050qvc;
import X.C1573440qwF;
import X.C1673100tWz;
import X.C1673830tYA;
import X.C1674810tZk;
import X.C18UZ;
import X.C191B;
import X.C191H;
import X.C191K;
import X.C191N;
import X.C191S;
import X.C191X;
import X.C191Y;
import X.C192F;
import X.C192P;
import X.C195J;
import X.C196H;
import X.C20034613Kj;
import X.C20268514Ci;
import X.C21401518iQ;
import X.C215127190w;
import X.C215155191y;
import X.C501040Je7;
import X.C778540UZd;
import X.C787810Uoa;
import X.C951690alQ;
import X.C980950bWc;
import X.C995430bty;
import X.InterfaceC21422818lr;
import X.InterfaceC21506818zP;
import X.InterfaceC21509518zq;
import X.InterfaceC215114190j;
import X.InterfaceC215217194i;
import X.InterfaceC787820Uob;
import X.InterfaceC877700YOn;
import X.InterfaceC891803Tt;
import X.InterfaceC944310aZW;
import X.InterfaceC951730alU;
import Y.AObjectS181S0100000_44;
import Y.AObjectS95S0200000_44;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.event.SkuPanelOnCreateEvent;
import com.bytedance.android.ec.model.event.SkuPanelOnDestroyEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.MannorSlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.FollowModelHelper;
import com.ss.android.ugc.aweme.feed.experiment.MannorComponentsEnterClearHandleAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.poi.event.GoodsDialogState;
import com.ss.android.ugc.aweme.poi.event.PoiState;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS595S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MannorVideoComponent extends BaseAdFeedComponent implements InterfaceC215217194i {
    public static boolean P0;
    public static int V0;
    public final C191N A;
    public InterfaceC215114190j B;
    public C196H C;
    public C1572910qvO D;
    public AnonymousClass1918 E;
    public C195J F;
    public C13HO G;
    public C1567830qnC H;
    public final C215127190w H0;
    public C191Y I;

    /* renamed from: J, reason: collision with root package name */
    public AnonymousClass1911 f9175J;
    public C0YXU K;
    public C1573050qvc L;
    public Map<String, ? extends Runnable> L0;
    public final AObjectS181S0100000_44 M;
    public final AObjectS181S0100000_44 N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS181S0100000_44 f9176O;
    public final C191H P;
    public boolean Q;
    public AnonymousClass1910 R;
    public final C191B S;
    public final Lazy T;
    public Pair<String, ? extends JSONObject> U;
    public final AObjectS95S0200000_44 V;
    public final AObjectS181S0100000_44 W;

    /* renamed from: X, reason: collision with root package name */
    public final AObjectS95S0200000_44 f9177X;

    /* renamed from: Y, reason: collision with root package name */
    public final AObjectS181S0100000_44 f9178Y;
    public final AObjectS181S0100000_44 Z;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.MannorVideoComponent;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final Set<InterfaceC21422818lr> LJJ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new AbstractC21404118iq() { // from class: X.18iu
            public C20268514Ci LJ;
            public final AObjectS181S0100000_44 LJFF = new AObjectS181S0100000_44(this, 158);

            @Override // X.AbstractC21404118iq, X.InterfaceC21422818lr
            public final void release() {
                C1673830tYA<Function2<Boolean, String, Unit>> c1673830tYA;
                super.release();
                C20268514Ci c20268514Ci = this.LJ;
                if (c20268514Ci != null && (c1673830tYA = c20268514Ci.a) != null) {
                    c1673830tYA.removeObserver(this.LJFF);
                }
                this.LJ = null;
            }

            @Override // X.AbstractC21404118iq
            public final void LIZIZ(C146D provider) {
                C1673830tYA<Function2<Boolean, String, Unit>> c1673830tYA;
                Intrinsics.checkNotNullParameter(provider, "provider");
                Fragment fragment = provider.getFragment();
                if (fragment == null) {
                    return;
                }
                C20268514Ci c20268514Ci = null;
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
                if (viewModelProviderLIZ != null) {
                    c20268514Ci = (C20268514Ci) viewModelProviderLIZ.get(C20268514Ci.class);
                }
                this.LJ = c20268514Ci;
                if (c20268514Ci != null && (c1673830tYA = c20268514Ci.a) != null) {
                    c1673830tYA.observe(fragment, this.LJFF, false);
                }
            }
        });
        return linkedHashSet;
    }

    @Override // X.InterfaceC215217194i
    public final boolean LJJI() {
        C196H c196h = this.C;
        if (c196h != null) {
            return c196h.LJJI();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJLI() {
        List<View> listEmptyList;
        List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        C196H c196h = this.C;
        if (c196h == null || (listEmptyList = c196h.LJJLI()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt___CollectionsKt.plus((Collection) listEmptyList2, (Iterable) listEmptyList);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        InterfaceC215114190j interfaceC215114190j = this.B;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.onUnBind();
        }
        this.B = null;
        this.R = null;
        LJJLIIIJL(false);
        C196H c196h = this.C;
        if (c196h != null) {
            c196h.LJJJJL();
        }
        this.P.LIZIZ = -1;
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJJZ() {
        List<InterfaceC21506818zP> components;
        View viewRealView;
        InterfaceC215114190j interfaceC215114190j = this.B;
        if (interfaceC215114190j != null && (components = interfaceC215114190j.getComponents()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(components, 10));
            Iterator<T> it = components.iterator();
            while (it.hasNext()) {
                InterfaceC877700YOn interfaceC877700YOnLJIIJ = ((InterfaceC21506818zP) it.next()).LJIIJ();
                if (interfaceC877700YOnLJIIJ != null) {
                    viewRealView = interfaceC877700YOnLJIIJ.realView();
                } else {
                    viewRealView = null;
                }
                arrayList.add(viewRealView);
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public final Map<String, ViewGroup> LJJLIIIJJIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.p1t);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            linkedHashMap.put("default", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.p1x);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            linkedHashMap.put("under_anchor", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.p1u);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            linkedHashMap.put("bottom_anchor", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.p1v);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            linkedHashMap.put("desc_interact_anchor", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C20034613Kj c20034613Kj;
        InterfaceC215114190j interfaceC215114190j;
        int i;
        super.LJJJJJL();
        EventBusWrapper.register(this);
        C191B c191b = this.S;
        InterfaceC215114190j interfaceC215114190j2 = this.B;
        c191b.getClass();
        C191Y c191yLIZ = C1569790qqM.LIZ(c191b.LIZ.getFragment());
        if (c191yLIZ != null && !c191yLIZ.f) {
            C191X c191x = c191yLIZ.e;
            int i2 = c191yLIZ.c;
            if (c191yLIZ.Yk1() && C191S.LJ(c191x, i2, interfaceC215114190j2)) {
                c191yLIZ.f = true;
            }
        }
        C191H c191h = this.P;
        InterfaceC215114190j interfaceC215114190j3 = this.B;
        int iLIZLLL = -1;
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (c191h.LIZIZ == -1 && AnonymousClass1916.LIZ(c191h.LIZ, true, true) != -1 && interfaceC215114190j3 != null && interfaceC215114190j3.LIZLLL("3457") != null) {
            interfaceC215114190j3.Wd();
        }
        if (MannorSlideBackExperiment.LIZ(c191h.LIZ)) {
            iLIZLLL = 1;
        } else if (AdComponentDirectShowExperiment.LIZ(c191h.LIZ, true) && (c20034613Kj = (C20034613Kj) AdComponentDirectShowExperiment.LIZIZ.getValue()) != null) {
            iLIZLLL = c20034613Kj.LIZLLL();
        }
        if (c191h.LIZIZ != iLIZLLL) {
            Gson gson = C191S.LIZ;
            Aweme aweme = c191h.LIZ.getAweme();
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            }
            if (!C191S.LIZIZ(awemeRawAdLIZIZ)) {
                C191X c191xLIZJ = C191S.LIZJ(c191h.LIZ.getAweme());
                int i3 = c191xLIZJ.LIZIZ;
                int i4 = c191h.LIZIZ;
                if (i4 > 1) {
                    i = i4 - iLIZLLL;
                } else {
                    i = i3 - iLIZLLL;
                }
                int i5 = c191xLIZJ.LJ;
                if (i5 > 0 && i5 - i > 0) {
                    C191S.LJ(c191xLIZJ, i, interfaceC215114190j3);
                    c191h.LIZIZ = iLIZLLL;
                }
            }
        }
        if (LJFF() && (interfaceC215114190j = this.B) != null) {
            interfaceC215114190j.LIZ();
        }
        C196H c196h = this.C;
        if (c196h != null) {
            c196h.LJJJJJL();
        }
        C787810Uoa.LJFF(this.H0, CollectionsKt__CollectionsKt.listOf((Object[]) new ConvertPageType[]{ConvertPageType.LIVE_PAGE, ConvertPageType.AD_PROFILE_PAGE, ConvertPageType.PERSONAL_PAGE, ConvertPageType.LANDING_PAGE, ConvertPageType.GOODS_DETAIL_PAGE, ConvertPageType.POI_PAGE, ConvertPageType.SKU_PAGE}));
        InterfaceC215114190j interfaceC215114190j4 = this.B;
        if (interfaceC215114190j4 != null) {
            interfaceC215114190j4.onVisible();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.ikx);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            this.Q = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI() {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent.LJJJJLI():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0584 A[PHI: r0 r13
      0x0584: PHI (r0v75 java.lang.String) = (r0v74 java.lang.String), (r0v127 java.lang.String) binds: [B:186:0x0580, B:132:0x0433] A[DONT_GENERATE, DONT_INLINE]
      0x0584: PHI (r13v3 java.lang.String) = (r13v2 java.lang.String), (r13v6 java.lang.String) binds: [B:186:0x0580, B:132:0x0433] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0170 A[Catch: all -> 0x017e, TryCatch #5 {all -> 0x017e, blocks: (B:66:0x0160, B:68:0x0170, B:69:0x0178), top: B:289:0x0160 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f6  */
    /* JADX WARN: Type inference failed for: r0v139, types: [T, java.util.Map] */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 1991
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent.LJJIJLIJ():void");
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        InterfaceC215114190j interfaceC215114190j = this.B;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.be();
        }
        AnonymousClass1910 anonymousClass1910 = this.R;
        if (anonymousClass1910 != null) {
            anonymousClass1910.LIZJ = false;
        }
    }

    public final void onPageChangeEvent(C1673100tWz c1673100tWz) {
        InterfaceC215114190j interfaceC215114190j = this.B;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.LJ("onPageChangeEvent", c1673100tWz.LIZIZ());
        }
    }

    @Subscribe
    public final void skuPanelOnCreate(SkuPanelOnCreateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C787810Uoa.LIZJ(hashCode(), ConvertPageType.SKU_PAGE);
    }

    @Subscribe
    public final void skuPanelOnDestroy(SkuPanelOnDestroyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C787810Uoa.LJ(hashCode(), ConvertPageType.SKU_PAGE);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        InterfaceC215114190j interfaceC215114190j = this.B;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.onVisible();
        }
        AnonymousClass1910 anonymousClass1910 = this.R;
        if (anonymousClass1910 != null) {
            anonymousClass1910.LIZJ = false;
            anonymousClass1910.LIZ();
        }
    }

    @Subscribe
    public final void onBroadCastToMannor(C14AT event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.U = TuplesKt.to(event.LIZ, event.LIZIZ);
        InterfaceC215114190j interfaceC215114190j = this.B;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.LJ(event.LIZ, event.LIZIZ);
        }
    }

    @Subscribe
    public final void onGoodsDetailHalfContainerStateChanged(C980950bWc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == GoodsDialogState.CLOSE) {
            C787810Uoa.LJ(hashCode(), ConvertPageType.GOODS_DETAIL_PAGE);
        } else {
            C787810Uoa.LIZJ(hashCode(), ConvertPageType.GOODS_DETAIL_PAGE);
        }
    }

    @Subscribe
    public final void onPoiHalfContainerStateChanged(C995430bty event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == PoiState.CLOSE) {
            C787810Uoa.LJ(hashCode(), ConvertPageType.POI_PAGE);
        } else {
            C787810Uoa.LIZJ(hashCode(), ConvertPageType.POI_PAGE);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJIL(String str) {
        String aid;
        InterfaceC215114190j interfaceC215114190j;
        InterfaceC21506818zP interfaceC21506818zPLIZLLL;
        InterfaceC877700YOn interfaceC877700YOnLJIIJ;
        super.LJJJIL(str);
        if (str != null) {
            Aweme aweme = this.a.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, str) && (interfaceC215114190j = this.B) != null && (interfaceC21506818zPLIZLLL = interfaceC215114190j.LIZLLL("6691")) != null && (interfaceC877700YOnLJIIJ = interfaceC21506818zPLIZLLL.LJIIJ()) != null) {
                interfaceC877700YOnLJIIJ.sendEvent("onPlayCompleteFirstTime", null);
            }
        }
    }

    @Subscribe
    public final void onAppendAdLabel(C191K event) {
        InterfaceC21506818zP interfaceC21506818zPLIZLLL;
        InterfaceC21509518zq interfaceC21509518zq;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC215114190j interfaceC215114190j = this.B;
        C04BW c04bwLJIIJJI = null;
        if (interfaceC215114190j != null) {
            interfaceC21506818zPLIZLLL = interfaceC215114190j.LIZLLL("1269");
        } else {
            interfaceC21506818zPLIZLLL = null;
        }
        if ((interfaceC21506818zPLIZLLL instanceof InterfaceC21509518zq) && (interfaceC21509518zq = (InterfaceC21509518zq) interfaceC21506818zPLIZLLL) != null) {
            c04bwLJIIJJI = interfaceC21509518zq.LJIIJJI();
        }
        event.LIZ = c04bwLJIIJJI;
    }

    @Subscribe
    public final void onFollowStatusChange(FollowStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Lazy lazy = FollowModelHelper.LIZ;
        String secUserId = status.getSecUserId();
        Intrinsics.checkNotNullExpressionValue(secUserId, "getSecUserId(...)");
        FollowModelHelper.LIZIZ(status.getFollowStatus(), secUserId);
        InterfaceC215114190j interfaceC215114190j = this.B;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.LJ("mannor.onVideoFollowStatusUpdate", new JSONObject().put("follow_status", status.getFollowStatus()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.190w] */
    public MannorVideoComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = new C191N(provider);
        this.M = new AObjectS181S0100000_44(this, 120);
        this.N = new AObjectS181S0100000_44(this, 118);
        this.f9176O = new AObjectS181S0100000_44(this, 117);
        this.P = new C191H(provider);
        this.S = new C191B(provider);
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS569S0200000_44(this, provider, 24));
        this.V = new AObjectS95S0200000_44(this, provider, 12);
        this.W = new AObjectS181S0100000_44(this, 116);
        this.f9177X = new AObjectS95S0200000_44(this, provider, 11);
        this.f9178Y = new AObjectS181S0100000_44(this, 115);
        this.Z = new AObjectS181S0100000_44(this, 119);
        this.H0 = new InterfaceC787820Uob() { // from class: X.190w
            @Override // X.InterfaceC787820Uob
            public final void S1(int i, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                InterfaceC215114190j interfaceC215114190j = this.a.B;
                if (interfaceC215114190j != null) {
                    interfaceC215114190j.LJ("onEnterConvertPage", null);
                }
            }

            @Override // X.InterfaceC787820Uob
            public final void Gg(int i, long j, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                String strLIZ = C191V.LIZ(type);
                InterfaceC215114190j interfaceC215114190j = this.a.B;
                if (interfaceC215114190j != null) {
                    interfaceC215114190j.LJ("onLeaveConvertPage", new JSONObject().put("page", strLIZ));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) {
        InterfaceC215114190j interfaceC215114190j;
        C20268514Ci c20268514Ci;
        C1673830tYA<Function2<Boolean, String, Unit>> c1673830tYA;
        Function2<Boolean, String, Unit> value;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
        if (viewModelProviderLIZ != null && (c20268514Ci = (C20268514Ci) viewModelProviderLIZ.get(C20268514Ci.class)) != null && (c1673830tYA = c20268514Ci.a) != null && (value = c1673830tYA.getValue()) != null) {
            value.invoke(Boolean.TRUE, "success");
        }
        C1573440qwF c1573440qwF = (C1573440qwF) this.T.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZIZ();
        }
        Pair<String, ? extends JSONObject> pair = this.U;
        if (pair != null && (interfaceC215114190j = this.B) != null) {
            interfaceC215114190j.LJ(pair.getFirst(), pair.getSecond());
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        float f;
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        boolean z = command.LIZ;
        InterfaceC215114190j interfaceC215114190j = this.B;
        if (interfaceC215114190j != null) {
            interfaceC215114190j.LJ("mannor.onEnterClear", new JSONObject().put("value", z));
        }
        boolean z2 = !command.LIZ;
        if (((Boolean) MannorComponentsEnterClearHandleAB.LIZ.getValue()).booleanValue()) {
            for (Map.Entry entry : ((LinkedHashMap) LJJLIIIJJIZ()).entrySet()) {
                View view = (View) entry.getValue();
                if (view != null) {
                    if (z2) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    view.setAlpha(f);
                }
                View view2 = (View) entry.getValue();
                if (view2 != null) {
                    view2.setEnabled(z2);
                }
            }
        }
        C196H c196h = this.C;
        if (c196h != null) {
            c196h.LJJIL(command);
        }
        C1573440qwF c1573440qwF = (C1573440qwF) this.T.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZ(command);
        }
    }

    public final void onQuickSlideModelPredictEvent(C192P c192p) {
        PTYTaskData pTYTaskData;
        JSONObject params;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        int iIntValue;
        List<InterfaceC21506818zP> components;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeAdData awemeAdData2;
        Integer adLabelShowType;
        if (c192p != null && c192p.LIZ && (pTYTaskData = c192p.LIZIZ) != null && (params = pTYTaskData.getParams()) != null && params.optInt("slow_slide", -1) == 0 && (aweme = this.a.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null && Intrinsics.areEqual(awemeAdData.getEnableComponentShowAdvance(), Boolean.TRUE)) {
            Aweme aweme2 = this.a.getAweme();
            if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (awemeAdData2 = awemeRawAdLIZIZ2.adData) != null && (adLabelShowType = awemeAdData2.getAdLabelShowType()) != null) {
                iIntValue = adLabelShowType.intValue();
            } else {
                iIntValue = 0;
            }
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ad_label_show_type", Integer.valueOf(iIntValue)));
            InterfaceC215114190j interfaceC215114190j = this.B;
            if (interfaceC215114190j != null && (components = interfaceC215114190j.getComponents()) != null) {
                Iterator<T> it = components.iterator();
                while (it.hasNext()) {
                    ((InterfaceC21506818zP) it.next()).setGlobalProps(mapMutableMapOf);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        Object objCreateFailure;
        Object obj;
        Object objCreateFailure2;
        Object obj2;
        int showButtonSeconds;
        int i;
        Long lValueOf;
        C18UZ c18uz;
        C778540UZd c778540UZdB1;
        C1674810tZk c1674810tZkZk1;
        super.LJJJJI(str);
        if (!AwemeRawAdExtensions.LJIIJ(this.a.getAweme()) && (aweme = this.a.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (styleTemplate = awemeRawAdLIZIZ.styleTemplate) != null && (componentDataMap = styleTemplate.getComponentDataMap()) != null) {
            for (Map.Entry<String, ComponentData> entry : componentDataMap.entrySet()) {
                Map<String, ? extends Runnable> map = this.L0;
                if (map != null && map.get(entry.getKey()) != null && entry.getValue().getMannorEnable()) {
                    ComponentData value = entry.getValue();
                    Long lValueOf2 = null;
                    if (value.getDataModel() != null) {
                        Object dataModel = value.getDataModel();
                        if (!(dataModel instanceof TemplateData)) {
                            dataModel = null;
                        }
                        obj = (TemplateData) dataModel;
                    } else {
                        try {
                            objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(value.getData(), new TypeToken<TemplateData>() { // from class: X.191E
                            }.getType());
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.man1.man4", "regdow2", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        obj = (InterfaceC891803Tt) objCreateFailure;
                        value.setDataModel(obj);
                    }
                    TemplateData templateData = (TemplateData) obj;
                    if (templateData == null || (showButtonSeconds = templateData.getShowSeconds()) <= 0) {
                        ComponentData value2 = entry.getValue();
                        if (value2.getDataModel() != null) {
                            Object dataModel2 = value2.getDataModel();
                            if (!(dataModel2 instanceof TemplateData)) {
                                dataModel2 = null;
                            }
                            obj2 = (TemplateData) dataModel2;
                        } else {
                            try {
                                objCreateFailure2 = (InterfaceC891803Tt) new Gson().fromJson(value2.getData(), new TypeToken<TemplateData>() { // from class: X.191F
                                }.getType());
                                Result.m1866constructorimpl(objCreateFailure2);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.f.man1.man4", "regdow2", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure2 = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure2);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                objCreateFailure2 = null;
                            }
                            obj2 = (InterfaceC891803Tt) objCreateFailure2;
                            value2.setDataModel(obj2);
                        }
                        TemplateData templateData2 = (TemplateData) obj2;
                        if (templateData2 == null || (showButtonSeconds = templateData2.getShowButtonSeconds()) <= 0) {
                            showButtonSeconds = 5;
                        }
                    }
                    C191Y c191y = this.I;
                    if (c191y != null) {
                        i = c191y.c;
                    } else {
                        i = 0;
                    }
                    if (c191y != null && c191y.Yk1()) {
                        showButtonSeconds -= i;
                    }
                    long jLongValue = (showButtonSeconds + 1) * 1000;
                    if (CommonAdDataBaseUtils.LJJJJJL(this.a.getEventType())) {
                        AdFeedPlayerVM adFeedPlayerVM = this.d;
                        if (adFeedPlayerVM != null && (c1674810tZkZk1 = adFeedPlayerVM.Zk1(str)) != null) {
                            lValueOf = Long.valueOf(c1674810tZkZk1.LIZJ);
                        } else {
                            lValueOf = null;
                        }
                        AdFeedPlayerVM adFeedPlayerVM2 = this.d;
                        if (adFeedPlayerVM2 != null && (c18uz = adFeedPlayerVM2.C) != null && (c778540UZdB1 = c18uz.b1(str)) != null) {
                            lValueOf2 = Long.valueOf(c778540UZdB1.LIZIZ);
                        }
                        if (lValueOf != null && lValueOf2 != null) {
                            jLongValue = lValueOf.longValue() + jLongValue >= lValueOf2.longValue() ? lValueOf2.longValue() : jLongValue + lValueOf.longValue();
                        }
                    }
                    V0++;
                    AdFeedPlayerVM adFeedPlayerVM3 = this.d;
                    if (adFeedPlayerVM3 != null) {
                        adFeedPlayerVM3.Yk1(new C501040Je7(str, jLongValue, 0, new ALambdaS595S0200000_19(this, (MannorVideoComponent) entry, (Map.Entry<String, ComponentData>) 11), null, 20), true);
                    }
                }
            }
        }
        C196H c196h = this.C;
        if (c196h != null) {
            c196h.LJJJJI(str);
        }
    }

    public final void LJJLIIIJL(boolean z) {
        MutableLiveData<C215155191y> mutableLiveData;
        C1673830tYA<Pair<String, String>> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        QArchLiveData<Unit> qArchLiveData;
        C1673830tYA<C192P> c1673830tYA4;
        QArchLiveData<C1673100tWz> qArchLiveData2;
        C1673830tYA<C192F> c1673830tYA5;
        FragmentActivity fragmentActivity;
        C195J c195j;
        C1572910qvO c1572910qvO;
        C13HO c13ho;
        C1567830qnC c1567830qnC;
        AnonymousClass1911 anonymousClass1911;
        C1573050qvc c1573050qvc;
        MutableLiveData<C215155191y> mutableLiveData2;
        C1673830tYA<Pair<String, String>> c1673830tYA6;
        C1673830tYA<Boolean> c1673830tYA7;
        C1673830tYA<Boolean> c1673830tYA8;
        C1673830tYA<C192P> c1673830tYA9;
        QArchLiveData<Unit> qArchLiveData3;
        QArchLiveData<C1673100tWz> qArchLiveData4;
        C1673830tYA<C192F> c1673830tYA10;
        C0YXU c0yxu = null;
        if (z) {
            Fragment fragment = this.a.getFragment();
            if (fragment == null) {
                return;
            }
            Context context = this.a.getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c195j = (C195J) viewModelProviderLIZ.get(C195J.class);
            } else {
                c195j = null;
            }
            this.F = c195j;
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ2 != null) {
                c1572910qvO = (C1572910qvO) viewModelProviderLIZ2.get(C1572910qvO.class);
            } else {
                c1572910qvO = null;
            }
            this.D = c1572910qvO;
            ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ3 != null) {
                viewModelProviderLIZ3.get(AdFeedPlayerVM.class);
            }
            C195J c195j2 = this.F;
            if (c195j2 != null && (c1673830tYA10 = c195j2.a) != null) {
                c1673830tYA10.observe(fragment, this.f9178Y, false);
            }
            C1572910qvO c1572910qvO2 = this.D;
            if (c1572910qvO2 != null && (qArchLiveData4 = c1572910qvO2.x) != null) {
                qArchLiveData4.observe(fragment, this.N);
            }
            ViewModelProvider viewModelProviderLIZ4 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ4 != null) {
                c13ho = (C13HO) viewModelProviderLIZ4.get(C13HO.class);
            } else {
                c13ho = null;
            }
            this.G = c13ho;
            if (c13ho != null && (qArchLiveData3 = c13ho.b) != null) {
                qArchLiveData3.observe(fragment, this.Z);
            }
            ViewModelProvider viewModelProviderLIZ5 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ5 != null) {
                c1567830qnC = (C1567830qnC) viewModelProviderLIZ5.get(C1567830qnC.class);
            } else {
                c1567830qnC = null;
            }
            this.H = c1567830qnC;
            C191Y c191yLIZ = C1569790qqM.LIZ(fragment);
            this.I = c191yLIZ;
            if (c191yLIZ != null && (c1673830tYA9 = c191yLIZ.a) != null) {
                c1673830tYA9.observe(fragment, this.M, false);
            }
            C1567830qnC c1567830qnC2 = this.H;
            if (c1567830qnC2 != null && (c1673830tYA8 = c1567830qnC2.c) != null) {
                c1673830tYA8.observe(fragment, this.V, false);
            }
            C1567830qnC c1567830qnC3 = this.H;
            if (c1567830qnC3 != null && (c1673830tYA7 = c1567830qnC3.d) != null) {
                c1673830tYA7.observe(fragment, this.W, false);
            }
            ViewModelProvider viewModelProviderLIZ6 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ6 != null) {
                anonymousClass1911 = (AnonymousClass1911) viewModelProviderLIZ6.get(AnonymousClass1911.class);
            } else {
                anonymousClass1911 = null;
            }
            this.f9175J = anonymousClass1911;
            ViewModelProvider viewModelProviderLIZ7 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ7 != null) {
                c1573050qvc = (C1573050qvc) viewModelProviderLIZ7.get(C1573050qvc.class);
            } else {
                c1573050qvc = null;
            }
            this.L = c1573050qvc;
            ViewModelProvider viewModelProviderLIZ8 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ8 != null) {
                c0yxu = (C0YXU) viewModelProviderLIZ8.get(C0YXU.class);
            }
            this.K = c0yxu;
            if (c0yxu != null && (c1673830tYA6 = c0yxu.b) != null) {
                c1673830tYA6.observe(fragment, this.f9176O, false);
            }
            if (fragmentActivity != null) {
                AnonymousClass1918 anonymousClass1918LIZ = AnonymousClass1917.LIZ(fragmentActivity);
                this.E = anonymousClass1918LIZ;
                if (anonymousClass1918LIZ != null && (mutableLiveData2 = anonymousClass1918LIZ.a) != null) {
                    mutableLiveData2.observe(fragmentActivity, this.f9177X);
                    return;
                }
                return;
            }
            return;
        }
        C195J c195j3 = this.F;
        if (c195j3 != null && (c1673830tYA5 = c195j3.a) != null) {
            c1673830tYA5.removeObserver(this.f9178Y);
        }
        C1572910qvO c1572910qvO3 = this.D;
        if (c1572910qvO3 != null && (qArchLiveData2 = c1572910qvO3.x) != null) {
            qArchLiveData2.removeObserver(this.N);
        }
        C191Y c191y = this.I;
        if (c191y != null && (c1673830tYA4 = c191y.a) != null) {
            c1673830tYA4.removeObserver(this.M);
        }
        C13HO c13ho2 = this.G;
        if (c13ho2 != null && (qArchLiveData = c13ho2.b) != null) {
            qArchLiveData.removeObserver(this.Z);
        }
        C1567830qnC c1567830qnC4 = this.H;
        if (c1567830qnC4 != null && (c1673830tYA3 = c1567830qnC4.c) != null) {
            c1673830tYA3.removeObserver(this.V);
        }
        C1567830qnC c1567830qnC5 = this.H;
        if (c1567830qnC5 != null && (c1673830tYA2 = c1567830qnC5.d) != null) {
            c1673830tYA2.removeObserver(this.W);
        }
        C0YXU c0yxu2 = this.K;
        if (c0yxu2 != null && (c1673830tYA = c0yxu2.b) != null) {
            c1673830tYA.removeObserver(this.f9176O);
        }
        AnonymousClass1918 anonymousClass1918 = this.E;
        if (anonymousClass1918 != null && (mutableLiveData = anonymousClass1918.a) != null) {
            mutableLiveData.removeObserver(this.f9177X);
        }
        this.E = null;
    }
}
