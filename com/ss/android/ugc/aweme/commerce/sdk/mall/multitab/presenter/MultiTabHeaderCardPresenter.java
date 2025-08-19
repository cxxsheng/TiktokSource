package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.presenter;

import X.AbstractC591140N0j;
import X.C0NFK;
import X.C0NIQ;
import X.C508850Jqi;
import X.C555301zI;
import X.C588370Mvg;
import X.C589050Mwm;
import X.C589520MxX;
import X.C589700Mxp;
import X.C590460Mz3;
import X.C591640N2h;
import X.C592320N4x;
import X.C592350N5a;
import X.C592400N5f;
import X.C592450N5k;
import X.C592460N5l;
import X.C592470N5m;
import X.C592480N5n;
import X.C592500N5p;
import X.C592530N5s;
import X.C594480NDf;
import X.InterfaceC592420N5h;
import X.InterfaceC593320N8t;
import Y.AConsumerS101S0100000_14;
import Y.AObjectS152S0100000_14;
import Y.AObserverS244S0100000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.android.ec.live.api.commerce.live.channel.ILiveChannelService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.mall.homepage.card.BigFontAdapter;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.event.ECEventActionImpl;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabItemData;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabListBffData;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.presenter.MultiTabHeaderCardPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMallMultiTabFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class MultiTabHeaderCardPresenter extends AbstractC591140N0j implements InterfaceC593320N8t, ViewPager.OnPageChangeListener {
    public FrameLayout d;
    public ECLynxCard e;
    public long f;
    public float g;
    public boolean h;
    public C589520MxX i;
    public final int j;
    public final C592320N4x k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f9108m;
    public Float n;
    public boolean o;
    public boolean p;
    public boolean q;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    @Override // X.InterfaceC593320N8t
    public final void rC() {
        LLJZ();
    }

    @Override // X.InterfaceC593320N8t
    public final int Ss() {
        int iIntValue;
        Integer value = LLJLIL().f1822t.getValue();
        if (value != null && (iIntValue = value.intValue()) > 0) {
            return iIntValue;
        }
        Context context = getFragment().getContext();
        if (context != null) {
            LLJLIL().b.getClass();
            int iLIZ = C592480N5n.LIZ(context);
            if (iLIZ > 0) {
                return iLIZ;
            }
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC593320N8t
    public final void cO() {
        TabItemData next;
        String tabId;
        Iterator<TabItemData> it = LLJLIL().k.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!Intrinsics.areEqual(next.getTabId(), "mall_tab_live"));
        TabItemData tabItemData = next;
        if (tabItemData != null && (tabId = tabItemData.getTabId()) != null && tabId.length() != 0) {
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0N5g
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ILiveChannelService iLiveChannelService = (ILiveChannelService) ECSdk.INSTANCE.getService(ILiveChannelService.class);
                    if (iLiveChannelService != null) {
                        iLiveChannelService.registerLiveChannelPrefetchHandler();
                    }
                }
            });
        }
    }

    @Override // X.AbstractC591140N0j, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        ECLynxCard eCLynxCard = this.e;
        if (eCLynxCard != null) {
            eCLynxCard.release();
        }
        C0NIQ c0niq = C0NIQ.LIZ;
        C2430571 c2430571 = new C2430571(this);
        c0niq.getClass();
        C0NIQ.LJ(c2430571);
        ILiveChannelService iLiveChannelService = (ILiveChannelService) ECSdk.INSTANCE.getService(ILiveChannelService.class);
        if (iLiveChannelService != null) {
            iLiveChannelService.unregisterLiveChannelPrefetchHandler();
        }
    }

    public final void LLJZ() {
        MutableLiveData<Boolean> first;
        if (!this.o) {
            return;
        }
        this.o = false;
        this.h = ECUserService.INSTANCE.isLogin();
        C592500N5p c592500N5p = (C592500N5p) getQContext().vmOfFragment(C592500N5p.class);
        Intrinsics.checkNotNullParameter(c592500N5p, "<set-?>");
        this.a = c592500N5p;
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
        if (interfaceC592420N5hLJ != null) {
            interfaceC592420N5hLJ.addOnPageChangeListener(this);
        }
        if (this.h) {
            LLJLLL();
        }
        Pair<? extends MutableLiveData<Boolean>, ? extends Object> pair = LLJLIL().d;
        if (pair != null && (first = pair.getFirst()) != null) {
            first.observe(getFragment(), new AObjectS152S0100000_14(this, 364));
        }
    }

    public final void LLJLLL() {
        String lynxSchema;
        int i;
        Object next;
        String tabId;
        boolean z;
        Fragment fragmentLJLLL;
        LLJLIL().b.getClass();
        String str = C592530N5s.LIZLLL;
        if (str == null) {
            return;
        }
        LLJLIL().b.getClass();
        TabListBffData tabListBffData = C592530N5s.LIZJ;
        Fragment fragmentL = null;
        if (tabListBffData != null && (lynxSchema = tabListBffData.getLynxSchema()) != null) {
            Float fLIZ = C555301zI.LIZ();
            if (fLIZ != null) {
                this.n = Float.valueOf(fLIZ.floatValue());
            }
            this.i = C589520MxX.LIZ(this.i, lynxSchema, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, 0, false, 8257534);
            FrameLayout frameLayout = (FrameLayout) getQuery().find(R.id.qgr).viewNullable();
            if (frameLayout != null) {
                LLJZIJLIL(frameLayout, str, lynxSchema);
            } else {
                frameLayout = null;
            }
            this.d = frameLayout;
            LLJLIL().n.observe(getFragment(), new C508850Jqi(new ALambdaS898S0100000_14(this, 559)));
            LLJLIL().w.observe(getFragment(), new C508850Jqi(new ALambdaS898S0100000_14(this, 560)));
            LLJLIL().r.observe(getFragment(), new AObserverS244S0100000_14(this, 6));
            this.c = LLJLIL().s.share().subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 561), 118));
            try {
                Iterator it = ((ArrayList) LLJLIL().k).iterator();
                while (true) {
                    i = 1;
                    if (it.hasNext()) {
                        next = it.next();
                        Integer tabContainerType = ((TabItemData) next).getTabContainerType();
                        if (tabContainerType != null && tabContainerType.intValue() == 2) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                TabItemData tabItemData = (TabItemData) next;
                if (tabItemData != null) {
                    tabId = tabItemData.getTabId();
                } else {
                    tabId = null;
                }
                EzMallMultiTab.INSTANCE.getClass();
                InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
                if (interfaceC592420N5hLJ == null || (fragmentLJLLL = interfaceC592420N5hLJ.LJLLL(tabId)) == null || !fragmentLJLLL.isAdded()) {
                    z = false;
                } else {
                    z = true;
                }
                if (tabId != null && tabId.length() != 0 && !z) {
                    ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.02YG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IAdapterService iAdapterService;
                            IExternalHybridServiceAdapter iExternaHybridService;
                            if (C3215016k.LIZIZ == null) {
                                C3215016k.LIZIZ = (ArrayList) SettingsManager.getInstance().getValueSafely("mall_multi_tab_preload_templates", ArrayList.class, C3215016k.LIZ);
                            }
                            ArrayList<String> arrayList = C3215016k.LIZIZ;
                            if (arrayList == null) {
                                arrayList = C3215016k.LIZ;
                            }
                            Iterator<String> it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                String next2 = it2.next();
                                if (next2.length() > 0 && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (iExternaHybridService = iAdapterService.getIExternaHybridService()) != null) {
                                    iExternaHybridService.preloadResourceForLynx(next2, true);
                                }
                            }
                        }
                    });
                }
                ECEventActionImpl eCEventActionImpl = LLJLIL().a.LIZ;
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
                if (tabId == null) {
                    tabId = "";
                }
                pairArr[1] = TuplesKt.to("tab_id", tabId);
                if (z) {
                    i = 2;
                }
                pairArr[2] = TuplesKt.to("hit_preload", Integer.valueOf(i));
                Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                InterfaceC592420N5h interfaceC592420N5hLJ2 = EzMallMultiTab.LJ();
                if (interfaceC592420N5hLJ2 != null) {
                    fragmentL = interfaceC592420N5hLJ2.L();
                }
                eCEventActionImpl.LIZJ("mall_multi_tab_preload_templates_monitor", "c0.d0", PageFinder.via(fragmentL), mapMapOf);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.pre.mul132", "pre1lohypagres2", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MultiTabHeaderCardPresenter:doPreLoadTask, msg: ");
                sb.append(e.getMessage());
                EnsureManager.ensureNotReachHere(e, StringBuilderCache.release(sb));
            }
        }
    }

    public final void LLLFF() throws JSONException {
        SuperMallFragment superMallFragment;
        String strOV;
        C589520MxX c589520MxX = this.i;
        if (c589520MxX.LJIL) {
            return;
        }
        this.i = C589520MxX.LIZ(c589520MxX, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, true, 4194303);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "LYNX_RENDER_LOG");
        MixedMallPreloadUtil.LIZ.getClass();
        jSONObject.put("res_version", String.valueOf(MixedMallPreloadUtil.LJIIJJI));
        Fragment fragment = getFragment();
        if ((fragment instanceof ECMallMultiTabFragment) && (superMallFragment = (SuperMallFragment) fragment) != null && (strOV = superMallFragment.OV()) != null) {
            C0NFK.LIZ.getClass();
            C0NFK.LJ(strOV, jSONObject);
        }
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject.put("lynx_schema", this.i.LJFF());
        jSONObject.put("error_msg", this.i.LIZIZ());
        jSONObject.put("perf_dict", this.i.LJ());
        jSONObject.put("pre_decode", this.i.LIZLLL());
        jSONObject.putOpt("use_cache_type", this.f9108m);
        jSONObject.putOpt("page_name", LLJL());
        jSONObject.putOpt("enter_from", ((LinkedHashMap) LLJLIL().i).get("enter_from"));
        JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C589520MxX.LIZ(this.i, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, 8387054));
        Map<String, Object> mapLJI = this.i.LJI();
        if (mapLJI != null) {
            Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
            for (String str : mapLJI.keySet()) {
                Object obj = mapLJI.get(str);
                if (obj != null) {
                    jSONObjectAnyToJSONObject.putOpt(str, obj);
                }
            }
        }
        jSONObject.put("detail", jSONObjectAnyToJSONObject);
        C589050Mwm.LIZIZ(C589050Mwm.LIZ, jSONObject, this.k.LJIILLIIL(), false, 12);
    }

    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.presenter.MultiTabHeaderCardPresenter$onBind$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, MultiTabHeaderCardPresenter.class, "onThemeChange", "onThemeChange(Z)V", 0);
        }

        public final void invoke(boolean z) {
            ((MultiTabHeaderCardPresenter) this.receiver).LLL(z);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.presenter.MultiTabHeaderCardPresenter$onUnBind$1, reason: invalid class name and case insensitive filesystem */
    public /* synthetic */ class C2430571 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public C2430571(Object obj) {
            super(1, obj, MultiTabHeaderCardPresenter.class, "onThemeChange", "onThemeChange(Z)V", 0);
        }

        public final void invoke(boolean z) {
            ((MultiTabHeaderCardPresenter) this.receiver).LLL(z);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    public final void LLL(boolean z) {
        if (z != this.p) {
            this.p = z;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C0NIQ c0niq = C0NIQ.LIZ;
            boolean zLIZLLL = C594480NDf.LIZLLL();
            c0niq.getClass();
            linkedHashMap.put("appTheme", C0NIQ.LJFF(zLIZLLL));
            ECLynxCard eCLynxCard = this.e;
            if (eCLynxCard != null) {
                eCLynxCard.updateGlobalPropsByIncrement(linkedHashMap);
            }
        }
    }

    public final void LLLFZ(ViewGroup viewGroup) {
        LynxView lynxView;
        View viewFindViewByName;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof LynxView) && (lynxView = (LynxView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null && (viewFindViewByName = lynxView.findViewByName("tab_header")) != null) {
            int height = viewFindViewByName.getHeight();
            Integer value = LLJLIL().f1822t.getValue();
            if ((value == null || height != value.intValue()) && height > 0) {
                LLJLIL().f1822t.setValue(Integer.valueOf(height));
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (i != 0) {
            if (i == 1) {
                Vg("ec.event.tabContainerStartScroll", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("offset", Float.valueOf(this.g))), true);
                return;
            }
            return;
        }
        Vg("ec.event.tabContainerEndScroll", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("offset", Float.valueOf(this.g))), true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTabHeaderCardPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = new C589520MxX(null, null, null, null, null, null, null, null, "tab_header", null, null, null, null, null, null, null, null, null, null, null, null, -1, false);
        this.j = UIUtils.px2dip(fragment.getContext(), ScreenUtils.getScreenWidth(fragment.getContext()));
        C592460N5l.LIZ.getClass();
        this.k = C592460N5l.LIZ();
        this.o = true;
        this.p = C594480NDf.LIZLLL();
    }

    @Override // X.InterfaceC593320N8t
    public final void jH(String sceneId) {
        String lynxSchema;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        if (Intrinsics.areEqual(sceneId, LLJLIL().e)) {
            return;
        }
        C592500N5p c592500N5pLLJLIL = LLJLIL();
        c592500N5pLLJLIL.getClass();
        c592500N5pLLJLIL.e = sceneId;
        LLJLIL().b.getClass();
        String str = C592530N5s.LIZLLL;
        if (str == null) {
            return;
        }
        LLJLIL().b.getClass();
        TabListBffData tabListBffData = C592530N5s.LIZJ;
        if (tabListBffData == null || (lynxSchema = tabListBffData.getLynxSchema()) == null || (frameLayout = this.d) == null) {
            return;
        }
        LLJZIJLIL(frameLayout, str, lynxSchema);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C592500N5p c592500N5p = (C592500N5p) getQContext().vmOfFragment(C592500N5p.class);
        Intrinsics.checkNotNullParameter(c592500N5p, "<set-?>");
        this.a = c592500N5p;
        EzMallMultiTab.INSTANCE.getClass();
        EzMallMultiTab.LIZ(InterfaceC593320N8t.class, this);
        C0NIQ c0niq = C0NIQ.LIZ;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        c0niq.getClass();
        C0NIQ.LIZ(anonymousClass1);
        if (Intrinsics.areEqual(LLJLIL().l, "mall_tab_shopping") && SettingsManager.getInstance().getIntValue("mall_multi_tab_opt_tab_header", 1) == 1) {
            return;
        }
        LLJZ();
    }

    @Override // X.InterfaceC593320N8t
    public final void Vg(String eventName, Map<String, ? extends Object> map, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (C592450N5k.LIZ == null) {
            C592450N5k.LIZ = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("mall_multi_tab_header_js_event_opt", true));
        }
        if (Intrinsics.areEqual(C592450N5k.LIZ, Boolean.TRUE)) {
            ECLynxCard eCLynxCard = this.e;
            if (eCLynxCard != null) {
                eCLynxCard.sendEventByMap(eventName, map);
                return;
            }
            return;
        }
        C592400N5f.LIZIZ(eventName, LLJLIL().e, map, z);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        boolean zLIZ;
        this.g = (i + f) * this.j;
        Float f2 = this.n;
        if (f2 != null) {
            zLIZ = C592400N5f.LIZ(f2.floatValue(), this.f);
        } else {
            zLIZ = true;
        }
        if (f == 0.0f || zLIZ) {
            this.f = System.currentTimeMillis();
            Vg("ec.event.tabContainerDidScroll", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("offset", Float.valueOf(this.g))), true);
        }
    }

    public final void LLJZIJLIL(final ViewGroup viewGroup, String str, String cardSchema) {
        List<? extends Object> listEmptyList;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        ECLynxCard eCLynxCard = this.e;
        if (eCLynxCard != null) {
            eCLynxCard.release();
        }
        this.f9108m = null;
        this.l = false;
        ECLynxCard eCLynxCard2 = new ECLynxCard();
        this.e = eCLynxCard2;
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, getFragment().getLifecycle(), viewGroup, cardSchema);
        builder.initData(str);
        builder.pageName(LLJL());
        builder.timeoutThreshold(this.b);
        Context context2 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LLJLIL().i);
        linkedHashMap.putAll(LLJLIL().j);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(linkedHashMap);
        linkedHashMap2.put("real_open_time", Long.valueOf(LLJLIL().f));
        linkedHashMap2.put("statusBarHeight", Integer.valueOf(UIUtils.getStatusBarHeight(context2)));
        NativeMallGeckoHelper.LIZ.getClass();
        linkedHashMap2.put("gecko_env_online", Integer.valueOf(NativeMallGeckoHelper.LJFF() ? 1 : 0));
        C592470N5m.LIZ.getClass();
        Map mapLIZ = C592470N5m.LIZ();
        if (mapLIZ != null) {
            linkedHashMap2.put("mall_lynx_config", mapLIZ);
        }
        Lazy lazy = BigFontAdapter.LIZ;
        if (BigFontAdapter.LIZIZ(LLJL())) {
            linkedHashMap2.put("big_font_enabled", 1);
            BigFontAdapter.FontType.Companion.getClass();
            linkedHashMap2.put("font_size_pref", Integer.valueOf(C591640N2h.LIZ()));
        }
        builder.ecGlobalProps(linkedHashMap2);
        Intrinsics.checkNotNullParameter(cardSchema, "cardSchema");
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL == null || (listEmptyList = iECNativeHomeServiceLJIILJJIL.LJIILIIL(LLJL(), cardSchema)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        builder.addConsumerBehavior(listEmptyList);
        C0NIQ c0niq = C0NIQ.LIZ;
        boolean zLIZLLL = C594480NDf.LIZLLL();
        c0niq.getClass();
        builder.rootGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("appTheme", C0NIQ.LJFF(zLIZLLL))));
        builder.LJIJI = C589700Mxp.LJII();
        builder.LIZ(LLJLILLLLZIIL());
        builder.ecLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        builder.setLoadStrategy(C588370Mvg.LIZ(C588370Mvg.LIZ, LLJLIL().e, 51034, 4));
        builder.ecBridgeMap(LLJJL(eCLynxCard2));
        final ECLynxCard eCLynxCard3 = this.e;
        builder.lifecycle(new C590460Mz3(eCLynxCard3) { // from class: X.0N5e
            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onFirstScreen() {
                super.onFirstScreen();
                this.d.LLLFZ(viewGroup);
            }

            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadSuccess() {
                super.onLoadSuccess();
                FrameLayout frameLayout = this.d.d;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
            }

            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void useCache(String cache) {
                Intrinsics.checkNotNullParameter(cache, "cache");
                MultiTabHeaderCardPresenter multiTabHeaderCardPresenter = this.d;
                multiTabHeaderCardPresenter.f9108m = cache;
                multiTabHeaderCardPresenter.l = true;
            }

            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onCreateKitViewEnd(long j) {
                MultiTabHeaderCardPresenter multiTabHeaderCardPresenter = this.d;
                multiTabHeaderCardPresenter.i = C589520MxX.LIZ(multiTabHeaderCardPresenter.i, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, 0, false, 8384511);
            }

            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTimingSetup(Map<String, ? extends Object> map) throws JSONException {
                Object obj;
                Map map2;
                Long l;
                Long l2;
                int i;
                super.onTimingSetup(map);
                this.d.LLLFZ(viewGroup);
                this.d.LLLFFI("app", "", true, true);
                if (map != null) {
                    obj = map.get("setup_timing");
                } else {
                    obj = null;
                }
                if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
                    MultiTabHeaderCardPresenter multiTabHeaderCardPresenter = this.d;
                    C589520MxX c589520MxX = multiTabHeaderCardPresenter.i;
                    Object obj2 = map2.get("draw_end");
                    if (obj2 instanceof Long) {
                        l = (Long) obj2;
                    } else {
                        l = null;
                    }
                    Object obj3 = map2.get("load_template_start");
                    if (obj3 instanceof Long) {
                        l2 = (Long) obj3;
                    } else {
                        l2 = null;
                    }
                    if (this.d.l) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    multiTabHeaderCardPresenter.i = C589520MxX.LIZ(c589520MxX, null, null, 1, null, null, l2, l, Integer.valueOf(i), map, map2, null, null, null, null, null, null, null, null, null, null, 0, false, 8386843);
                    this.d.LLLFF();
                }
            }

            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTransDataTime(long j, long j2) {
                MultiTabHeaderCardPresenter multiTabHeaderCardPresenter = this.d;
                multiTabHeaderCardPresenter.i = C589520MxX.LIZ(multiTabHeaderCardPresenter.i, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), Long.valueOf(j2), null, null, null, null, null, null, 0, false, 8364031);
            }

            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str2) throws JSONException {
                Object obj;
                Intrinsics.checkNotNullParameter(type, "type");
                super.onLoadFailed(type, num, str2);
                FrameLayout frameLayout = this.d.d;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                C592500N5p c592500N5pLLJLIL = this.d.LLJLIL();
                ((ArrayList) c592500N5pLLJLIL.k).clear();
                List<TabItemData> list = c592500N5pLLJLIL.k;
                c592500N5pLLJLIL.b.getClass();
                int i = 1;
                C592530N5s.LJ = true;
                Iterator it = ((ArrayList) C592530N5s.LIZIZ).iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((TabItemData) next).getTabId(), "mall_tab_shopping")) {
                        if (next != null) {
                            obj = next;
                        }
                    }
                }
                List<TabItemData> list2 = C592530N5s.LIZIZ;
                ArrayList arrayList = (ArrayList) list2;
                arrayList.clear();
                if (obj != null) {
                    arrayList.add(obj);
                }
                ((ArrayList) list).addAll(list2);
                c592500N5pLLJLIL.x.postValue(new C592510N5q<>(Unit.INSTANCE));
                MultiTabHeaderCardPresenter multiTabHeaderCardPresenter = this.d;
                C589520MxX c589520MxX = multiTabHeaderCardPresenter.i;
                if (!this.d.l) {
                    i = 2;
                }
                multiTabHeaderCardPresenter.i = C589520MxX.LIZ(c589520MxX, null, null, 0, num, str2, null, null, Integer.valueOf(i), null, null, null, null, null, null, null, null, null, null, null, null, 0, false, 8388451);
                this.d.LLLFF();
            }
        });
        builder.sceneID(LLJLIL().e);
        ECLynxBuildUtilKt.LIZ(builder, new C592350N5a(LLJL(), LLJLIL().e));
        ECLynxCard eCLynxCard4 = this.e;
        if (eCLynxCard4 != null) {
            eCLynxCard4.load(builder.build());
        }
    }

    public final void LLLFFI(String str, String str2, boolean z, boolean z2) {
        ECLynxCard eCLynxCard = this.e;
        if (eCLynxCard != null) {
            ECLynxCard.LJII(eCLynxCard, z, str, str2, z2, false, false, 0, false, ReportExperiment.MASK_REPORT);
        }
    }
}
