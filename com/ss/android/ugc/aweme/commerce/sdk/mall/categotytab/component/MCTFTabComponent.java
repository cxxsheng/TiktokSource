package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component;

import O.O;
import X.C01YT;
import X.C039G;
import X.C0N6T;
import X.C0N7X;
import X.C0N7Y;
import X.C0N7Z;
import X.C0N8R;
import X.C0NPS;
import X.C0O4K;
import X.C508810Jqe;
import X.C585360Mqp;
import X.C592890N7c;
import X.C592920N7f;
import X.C592950N7i;
import X.C592960N7j;
import X.C592990N7m;
import X.C593000N7n;
import X.C593020N7p;
import X.C593080N7v;
import X.C863303Iu;
import X.InterfaceC582760Mmd;
import Y.ACListenerS27S0200000_14;
import Y.ACListenerS51S0100000_14;
import android.content.Context;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTabBubble;
import com.bytedance.android.shopping.api.mall.model.TabUIConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFTabComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLogicComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.viewpager.RecycleLazyViewPager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class MCTFTabComponent extends MallBaseViewComponent<C592960N7j, MCTFMiddleware> implements InterfaceC582760Mmd, ViewPager.OnPageChangeListener {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ Collection f9098m;
    public ViewGroup d;
    public View e;
    public RecycleLazyViewPager f;
    public MallCategoryTabLogicComponent g;
    public C0N7Y h;
    public final Map<String, Boolean> i = new LinkedHashMap();
    public final C592950N7i j = new C0NPS() { // from class: X.0N7i
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[EDGE_INSN: B:36:0x003f->B:17:0x003f BREAK  A[LOOP:0: B:10:0x0023->B:14:0x0039], PHI: r9
          0x003f: PHI (r9v3 int) = (r9v0 int), (r9v5 int) binds: [B:16:0x003d, B:36:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x004d A[PHI: r9
          0x004d: PHI (r9v1 int) = (r9v0 int), (r9v3 int), (r9v3 int) binds: [B:16:0x003d, B:18:0x0045, B:20:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // X.C0NPS
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(int r17, java.lang.String r18, boolean r19) {
            /*
                Method dump skipped, instructions count: 284
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C592950N7i.LIZ(int, java.lang.String, boolean):void");
        }
    };
    public final C0N7Z k = new DataSetObserver() { // from class: X.0N7Z
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.database.DataSetObserver
        public final void onChanged() {
            Object next;
            MallCategoryTabBubble guide;
            String bubbleKey;
            List<MallCategoryTab> list = ((MCTFMiddleware) this.LIZ.LIZLLL()).LJII.LIZ;
            if (list != null) {
                MCTFTabComponent mCTFTabComponent = this.LIZ;
                MallCategoryTabLogicComponent mallCategoryTabLogicComponent = mCTFTabComponent.g;
                if (mallCategoryTabLogicComponent != null) {
                    TabUIConfig tabUIConfig = ((MCTFMiddleware) mCTFTabComponent.LIZLLL()).LJII.LIZIZ;
                    Intrinsics.checkNotNullParameter(tabUIConfig, "tabUIConfig");
                    mallCategoryTabLogicComponent.k.LJI(tabUIConfig);
                }
                ArrayList arrayList = new ArrayList();
                for (MallCategoryTab mallCategoryTab : list) {
                    if (mallCategoryTab.getTabId() != null) {
                        arrayList.add(mallCategoryTab);
                    }
                }
                if (arrayList.size() < 5) {
                    ViewGroup viewGroup = this.LIZ.d;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                } else {
                    ViewGroup viewGroup2 = this.LIZ.d;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                    MallCategoryTabLogicComponent mallCategoryTabLogicComponent2 = this.LIZ.g;
                    if (mallCategoryTabLogicComponent2 != null) {
                        C0N7W c0n7wLIZLLL = mallCategoryTabLogicComponent2.LIZLLL();
                        c0n7wLIZLLL.getClass();
                        c0n7wLIZLLL.a.setValue(arrayList);
                    }
                }
                final MCTFTabComponent mCTFTabComponent2 = this.LIZ;
                ViewGroup viewGroup3 = mCTFTabComponent2.d;
                if (viewGroup3 != null) {
                    TimonTransmit.android_view_View_post(viewGroup3, new Runnable() { // from class: X.0N7S
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0N7R c0n7r = ((MCTFMiddleware) mCTFTabComponent2.LIZLLL()).LIZIZ;
                            if (c0n7r.LJFF == null) {
                                c0n7r.LJFF = (InterfaceC583500Mnp) C615020NxZ.LIZIZ(InterfaceC583500Mnp.class, c0n7r.LIZ);
                            }
                            InterfaceC583500Mnp interfaceC583500Mnp = c0n7r.LJFF;
                            if (interfaceC583500Mnp != null) {
                                interfaceC583500Mnp.D6();
                            }
                        }
                    });
                }
                String text = null;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            MallCategoryTab mallCategoryTab2 = (MallCategoryTab) next;
                            if (!mallCategoryTab2.isCacheData() && (guide = mallCategoryTab2.getGuide()) != null && (bubbleKey = guide.getBubbleKey()) != null && bubbleKey.length() != 0) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    MallCategoryTab mallCategoryTab3 = (MallCategoryTab) next;
                    if (mallCategoryTab3 != null) {
                        String tabId = mallCategoryTab3.getTabId();
                        MallCategoryTabBubble guide2 = mallCategoryTab3.getGuide();
                        if (guide2 != null) {
                            text = guide2.getText();
                        }
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("action_type", "show");
                        pairArr[1] = TuplesKt.to("scene_type", "request");
                        if (tabId == null) {
                            tabId = "";
                        }
                        pairArr[2] = TuplesKt.to("tab_id", tabId);
                        pairArr[3] = TuplesKt.to(MiPushMessage.KEY_CONTENT, text);
                        this.LIZ.LJFF(MapsKt__MapsKt.mapOf(pairArr));
                    }
                }
            }
        }
    };
    public final C592920N7f l = new C592920N7f(this);

    static {
        ArrayList arrayList = new ArrayList(5);
        f9098m = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 0, MallPageState.ON_FIRST_SCREEN, false, "onHomeFirstScreen"));
        arrayList.add(new C0O4K(204, 0, MallPageState.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(205, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return f9098m;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MCTFTabComponent";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC582760Mmd
    public final ViewGroup su() {
        return this.d;
    }

    @Override // X.InterfaceC582760Mmd
    public final void bQ(boolean z) {
        MallCategoryTabLogicComponent mallCategoryTabLogicComponent = this.g;
        if (mallCategoryTabLogicComponent != null) {
            mallCategoryTabLogicComponent.k.LIZLLL(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(Map<String, ? extends Object> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String value = ((MCTFMiddleware) LIZLLL()).LJFF.getValue();
        if (value == null) {
            value = "";
        }
        ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "ec.multiMallTabChannelBubble", value, map, false, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.c8l);
        this.f = (RecycleLazyViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.c8n);
        if (this.d != null) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Fragment fragmentLIZJ = LIZJ();
            ViewGroup viewGroup = this.d;
            if (viewGroup != null) {
                this.g = new MallCategoryTabLogicComponent(context, fragmentLIZJ, viewGroup, (MCTFMiddleware) LIZLLL(), ((C592960N7j) getViewModel()).h, ((C592960N7j) getViewModel()).d, new MCTFTabComponent$createComponentView$1$1(this), this.i, this.j);
                if (C592890N7c.LIZ()) {
                    this.h = new C0N7Y();
                }
            } else {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        }
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.qf1);
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC582760Mmd
    public final View LLZZ(String str) {
        boolean z;
        List<MallCategoryTab> list;
        List list2;
        MallCategoryTabLogicComponent mallCategoryTabLogicComponent;
        int i = 0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (list = ((MCTFMiddleware) LIZLLL()).LJII.LIZ) != null && (list2 = CollectionsKt___CollectionsKt.toList(list)) != null) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "mall_category_tab_", false, 2, null)) {
                String strSubstring = str.substring(18);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (strSubstring.length() > 0) {
                    Iterator it = list2.iterator();
                    int i2 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(((MallCategoryTab) it.next()).getTabId(), strSubstring)) {
                            if (i2 >= 0) {
                                MallCategoryTabLogicComponent mallCategoryTabLogicComponent2 = this.g;
                                if (mallCategoryTabLogicComponent2 == null) {
                                    return null;
                                }
                                return mallCategoryTabLogicComponent2.LIZIZ(i2);
                            }
                        } else {
                            i2++;
                        }
                    }
                }
            }
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
            if (intOrNull != null) {
                Iterator it2 = list2.iterator();
                int i3 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(((MallCategoryTab) it2.next()).getTabContainerType(), intOrNull)) {
                        if (i3 >= 0) {
                            MallCategoryTabLogicComponent mallCategoryTabLogicComponent3 = this.g;
                            if (mallCategoryTabLogicComponent3 == null) {
                                return null;
                            }
                            return mallCategoryTabLogicComponent3.LIZIZ(i3);
                        }
                    } else {
                        i3++;
                    }
                }
            }
            Iterator it3 = list2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(((MallCategoryTab) it3.next()).getDockedId(), str)) {
                    if (i >= 0 && (mallCategoryTabLogicComponent = this.g) != null) {
                        return mallCategoryTabLogicComponent.LIZIZ(i);
                    }
                } else {
                    i++;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        MallCategoryTab mallCategoryTab;
        String tabId;
        List<MallCategoryTab> list = ((MCTFMiddleware) LIZLLL()).LJII.LIZ;
        if (list != null && (mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (tabId = mallCategoryTab.getTabId()) != null && tabId.length() != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            ConcurrentHashMap<String, Long> concurrentHashMap = C01YT.LIZ;
            if (concurrentHashMap.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C01YT.LIZIZ(linkedHashMap);
                concurrentHashMap.putAll(linkedHashMap);
            }
            concurrentHashMap.put(tabId, Long.valueOf(jCurrentTimeMillis));
            final Map mutableMap = MapsKt__MapsKt.toMutableMap(concurrentHashMap);
            Single.fromCallable(new Callable() { // from class: X.01YO
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    try {
                        Keva keva = C01YR.LIZ;
                        String value = FormatExtensionKtKt.toJSONString(mutableMap);
                        Intrinsics.checkNotNullParameter(value, "value");
                        Keva keva2 = C01YR.LIZ;
                        if (keva2 != null) {
                            keva2.storeString("mall_category_tab_enter_time", value);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategoryEnterTabKeva$setMapToStorage$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                        ALog.e("CategoryEnterTabKeva", O.C("setMapToStorage error: ", e.getMessage()));
                    }
                    return Unit.INSTANCE;
                }
            }).subscribeOn(Schedulers.io()).subscribe();
            ((C592960N7j) getViewModel()).d.clear();
            Iterator it = ((ArrayList) C01YT.LIZ()).iterator();
            while (it.hasNext()) {
                ((C592960N7j) getViewModel()).d.add(it.next());
            }
            this.i.put(tabId, Boolean.FALSE);
            MallCategoryTabLogicComponent mallCategoryTabLogicComponent = this.g;
            if (mallCategoryTabLogicComponent != null) {
                mallCategoryTabLogicComponent.LJFF(null, tabId, false);
            }
            if (Intrinsics.areEqual(tabId, this.l.LIZ)) {
                LJFF(MapsKt__MapsKt.mapOf(TuplesKt.to("action_type", "hide"), TuplesKt.to("scene_type", "request"), TuplesKt.to("tab_id", tabId)));
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        MallCategoryTabLogicComponent mallCategoryTabLogicComponent = this.g;
        if (mallCategoryTabLogicComponent != null) {
            mallCategoryTabLogicComponent.k.LJ(f, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        MallCategoryTabLogicComponent mallCategoryTabLogicComponent;
        MutableLiveData mutableLiveData;
        if (i == 201) {
            C585360Mqp.LIZ(InterfaceC582760Mmd.class, this);
            C593080N7v c593080N7v = ((MCTFMiddleware) LIZLLL()).LJII;
            C0N7Z observer = this.k;
            c593080N7v.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            c593080N7v.LIZJ.registerObserver(observer);
            ((MCTFMiddleware) LIZLLL()).LJFF.observe(LIZJ(), new C508810Jqe(new ALambdaS898S0100000_14(this, 548)));
            return;
        }
        Boolean boolValueOf = null;
        if (i == 202) {
            if (this.f != null) {
                MallCategoryTabLogicComponent mallCategoryTabLogicComponent2 = this.g;
                if (mallCategoryTabLogicComponent2 != null && (mutableLiveData = mallCategoryTabLogicComponent2.LIZLLL().d) != null) {
                    C863303Iu.LIZ(LIZJ(), mutableLiveData, new ALambdaS898S0100000_14(this, 547));
                }
                RecycleLazyViewPager recycleLazyViewPager = this.f;
                if (recycleLazyViewPager != null) {
                    recycleLazyViewPager.LIZJ(this);
                }
                RecycleLazyViewPager recycleLazyViewPager2 = this.f;
                if (recycleLazyViewPager2 != null) {
                    recycleLazyViewPager2.setPagerTouchEventListener(new C0N8R() { // from class: X.0N7l
                        public float LIZ = -1.0f;
                        public float LIZIZ = -1.0f;
                        public final int LIZJ;

                        @Override // X.C0N8R
                        public void onTouchEvent(MotionEvent event) {
                            Intrinsics.checkNotNullParameter(event, "event");
                        }

                        {
                            int iRoundToInt;
                            Context context = this.LIZLLL.LIZJ().getContext();
                            if (context != null) {
                                iRoundToInt = ViewConfiguration.get(context).getScaledTouchSlop();
                            } else {
                                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                            this.LIZJ = iRoundToInt;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.C0N8R
                        public void onInterceptTouchEvent(MotionEvent event) {
                            MallCategoryTabLogicComponent mallCategoryTabLogicComponent3;
                            Intrinsics.checkNotNullParameter(event, "event");
                            if (Intrinsics.areEqual(((MCTFMiddleware) this.LIZLLL.LIZLLL()).LJIIL.getValue(), Boolean.TRUE)) {
                                return;
                            }
                            int action = event.getAction();
                            if (action != 0) {
                                if (action == 2) {
                                    float rawX = event.getRawX() - this.LIZ;
                                    float rawY = event.getRawY() - this.LIZIZ;
                                    if (rawX < 0.0f && Math.abs(rawX) > this.LIZJ * 7 && Math.abs(rawX) > 2 * Math.abs(rawY) && (mallCategoryTabLogicComponent3 = this.LIZLLL.g) != null) {
                                        mallCategoryTabLogicComponent3.LIZ("mall_scroll_view_pager");
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            this.LIZ = event.getRawX();
                            this.LIZIZ = event.getRawY();
                        }
                    });
                }
                if (C592890N7c.LIZ() && (mallCategoryTabLogicComponent = this.g) != null) {
                    mallCategoryTabLogicComponent.k.setRightEntranceClickListener(new ACListenerS27S0200000_14(mallCategoryTabLogicComponent, new ACListenerS51S0100000_14(this, 39), 18));
                }
                C0N6T c0n6tLIZIZ = ((MCTFMiddleware) LIZLLL()).LIZIZ.LIZIZ();
                if (c0n6tLIZIZ != null) {
                    boolValueOf = Boolean.valueOf(c0n6tLIZIZ.xI(null));
                }
                MallCategoryTabLogicComponent mallCategoryTabLogicComponent3 = this.g;
                if (mallCategoryTabLogicComponent3 != null) {
                    mallCategoryTabLogicComponent3.k.LIZLLL(Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
                    return;
                }
                return;
            }
            return;
        }
        if (i == 203) {
            MallCategoryTabLogicComponent mallCategoryTabLogicComponent4 = this.g;
            if (mallCategoryTabLogicComponent4 != null && !mallCategoryTabLogicComponent4.n) {
                mallCategoryTabLogicComponent4.n = true;
                mallCategoryTabLogicComponent4.LJ();
            }
            C593020N7p c593020N7p = ((MCTFMiddleware) LIZLLL()).LJIIIZ;
            c593020N7p.LIZIZ = true;
            Iterator it = ((ArrayList) c593020N7p.LIZ).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            ((ArrayList) c593020N7p.LIZ).clear();
            return;
        }
        if (i != 204 && i == 205) {
            C593080N7v c593080N7v2 = ((MCTFMiddleware) LIZLLL()).LJII;
            C0N7Z observer2 = this.k;
            c593080N7v2.getClass();
            Intrinsics.checkNotNullParameter(observer2, "observer");
            c593080N7v2.LIZJ.unregisterObserver(observer2);
            MallCategoryTabLogicComponent mallCategoryTabLogicComponent5 = this.g;
            if (mallCategoryTabLogicComponent5 != null) {
                mallCategoryTabLogicComponent5.g.clear();
                C593000N7n c593000N7n = mallCategoryTabLogicComponent5.h;
                if (c593000N7n != null) {
                    EventCenter.unregisterJsEventSubscriber("ec.mallSelectCategoryTab", c593000N7n);
                }
                mallCategoryTabLogicComponent5.h = null;
                C592990N7m c592990N7m = mallCategoryTabLogicComponent5.i;
                ECEventCenter.unregisterJsEventSubscriber(c592990N7m.LIZIZ, c592990N7m.LJ);
            }
            C0N7Y c0n7y = this.h;
            if (c0n7y != null) {
                C0N7X c0n7x = c0n7y.LIZIZ;
                if (c0n7x != null) {
                    EventCenter.unregisterJsEventSubscriber("ec.mallSelectCategoryTab", c0n7x);
                }
                c0n7y.LIZIZ = null;
            }
            ECEventCenter.unregisterJsEventSubscriber("ec.multiMallTabChannelBubble", this.l);
        }
    }
}
