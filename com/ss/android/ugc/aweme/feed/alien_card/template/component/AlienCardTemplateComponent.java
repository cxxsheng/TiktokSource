package com.ss.android.ugc.aweme.feed.alien_card.template.component;

import X.AbstractC1676830td0;
import X.AbstractC21647719h2;
import X.C1226190huA;
import X.C1328480kZ9;
import X.C14HE;
import X.C1674180tYj;
import X.C1674200tYl;
import X.C1674280tYt;
import X.C1675280taV;
import X.C1675320taZ;
import X.C1675600tb1;
import X.C1676870td4;
import X.C1680020ti9;
import X.C1690660tzJ;
import X.C202392141b;
import X.C704402iF;
import X.C787770UoW;
import X.C8250034b;
import X.C853603Fb;
import X.C860903Hw;
import X.C895903Vi;
import X.C920003bv;
import X.C967000bA7;
import X.InterfaceC1025030cfi;
import X.InterfaceC1653600t1X;
import X.InterfaceC1659530tB6;
import X.InterfaceC1674260tYr;
import X.InterfaceC1676930tdA;
import X.InterfaceC1978907iK;
import X.InterfaceC20106713f4;
import X.InterfaceC2209291BSa;
import Y.AConsumerS120S0100000_33;
import Y.AObjectS141S0100000_1;
import Y.AObjectS160S0100000_22;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.aliencard.AlienCardViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.aliencard.AlienCardViewHolder2;
import com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateLongConnector;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateViewModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardComponentLoadOptimize;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardLeakOpt;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTemplateByteLinkExp;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTemplateDownGradeSetting;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.AlienCardTemplateComponent;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AlienCardTemplateViewHolder;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AlienCardTemplateViewHolder2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.ugc.aweme.FeedEventCardInfo;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class AlienCardTemplateComponent extends AbsFeedComponent {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f9788J;
    public final Lazy A;
    public final Lazy B;
    public final C860903Hw C;
    public InterfaceC1676930tdA D;
    public AbstractC21647719h2 E;
    public final C704402iF F;
    public final AObjectS160S0100000_22 G;
    public final AObjectS141S0100000_1 H;
    public final AObjectS141S0100000_1 I;
    public C1226190huA j;
    public final Map<String, AbstractC1676830td0> k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public final AConsumerS120S0100000_33 f9789m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public InterfaceC1025030cfi r;
    public final long s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9790t;
    public int u;
    public boolean v;
    public List<? extends IAlienCardComponentFactory> w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AlienCardTemplateComponent";
    }

    public final AlienCardTemplateLongConnector LJL() {
        return (AlienCardTemplateLongConnector) this.z.getValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AlienCardTemplateComponent.class, "adaptFinishListener", "getAdaptFinishListener()Lcom/ss/android/ugc/aweme/adaptation/AdaptationManager$OnAdapterFinishListener;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        f9788J = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final AbstractC21647719h2 LJLIL() {
        if (this.E == null) {
            this.E = this.a.getScrollSwitchStateManagerP(getNullableActivity());
        }
        return this.E;
    }

    public final void LJLJJLL() {
        int iZk1;
        AbstractC21647719h2 abstractC21647719h2LJLIL = LJLIL();
        if (abstractC21647719h2LJLIL != null) {
            iZk1 = abstractC21647719h2LJLIL.Zk1();
        } else {
            iZk1 = this.n;
        }
        this.n = iZk1;
        AbstractC21647719h2 abstractC21647719h2LJLIL2 = LJLIL();
        if (abstractC21647719h2LJLIL2 != null) {
            abstractC21647719h2LJLIL2.ul1(LJJLIIJ(), this.G);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        AlienCardTemplateLongConnector alienCardTemplateLongConnectorLJL = LJL();
        if (alienCardTemplateLongConnectorLJL != null) {
            alienCardTemplateLongConnectorLJL.LJ();
        }
        LJLLJ(null, "onDestroyView", new Object[0]);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onDestroyView();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDetach() {
        LJLLJ(null, "onDetach", new Object[0]);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onDetach();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        super.onPause();
        LJLLJ(null, "onPause", new Object[0]);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        LJLLJ(null, "onResume", new Object[0]);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStart() {
        LJLLJ(null, "onStart", new Object[0]);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onStart();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
        LJLLJ(null, "onStop", new Object[0]);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onStop();
        }
    }

    public final void LJLJL() {
        MutableLiveData<Boolean> mutableLiveData;
        C202392141b c202392141b = (C202392141b) ViewModelProviders.of(LJJLIIJ()).get(C202392141b.class);
        String eventType = getEventType();
        int iHashCode = eventType.hashCode();
        if (iHashCode != -1842036323) {
            if (iHashCode != -1825587757) {
                if (iHashCode != -682048938 || !eventType.equals("homepage_trending")) {
                    return;
                }
            } else if (!eventType.equals("homepage_xlive")) {
                return;
            }
            mutableLiveData = c202392141b.h;
        } else if (!eventType.equals("homepage_fresh")) {
            return;
        } else {
            mutableLiveData = c202392141b.g;
        }
        if (mutableLiveData != null) {
            mutableLiveData.observe(LJJLIIJ(), this.I);
        }
    }

    public final void LJLLLL() {
        float f;
        MutableLiveData<Boolean> mutableLiveData;
        Set<String> set = C1675600tb1.LIZ;
        if (C1675600tb1.LIZLLL(getCurrentAweme())) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        InterfaceC1025030cfi interfaceC1025030cfi = this.r;
        if (interfaceC1025030cfi != null) {
            if (interfaceC1025030cfi.pr() != f) {
                interfaceC1025030cfi.e21(f);
            }
        } else {
            if (Intrinsics.areEqual(getEventType(), "homepage_fresh") && (mutableLiveData = ((C202392141b) ViewModelProviders.of(LJJLIIJ()).get(C202392141b.class)).g) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                return;
            }
            if (this.D == null) {
                this.D = (InterfaceC1676930tdA) C787770UoW.LIZ(LJJLIIJ(), InterfaceC1676930tdA.class);
            }
            InterfaceC1676930tdA interfaceC1676930tdA = this.D;
            if (interfaceC1676930tdA != null && interfaceC1676930tdA.YO() != f) {
                interfaceC1676930tdA.zP0(f, "AlienCardTemplateComponent_updateTitleShadowAlpha");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        String str;
        FeedEventCardInfo feedEventCardInfo;
        if (!this.o && !this.p) {
            return;
        }
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        Set<String> set = C1675600tb1.LIZ;
        if (C1675600tb1.LIZLLL(currentItem)) {
            C1675320taZ c1675320taZ = new C1675320taZ();
            c1675320taZ.LIZIZ = currentItem;
            if (currentItem != null && (feedEventCardInfo = currentItem.feedEventCardInfo) != null) {
                str = feedEventCardInfo.businessId;
            } else {
                str = null;
            }
            c1675320taZ.LIZ = str;
            if (str != null) {
                LJLLJ(str, "onCardShow", c1675320taZ);
                AbstractC1676830td0 abstractC1676830td0 = this.k.get(str);
                if (abstractC1676830td0 != null) {
                    abstractC1676830td0.onCardShow(c1675320taZ);
                }
            }
        }
        AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
        FeedParam feedParamP = this.a.getFeedParamP();
        alienCardTemplateManager.getClass();
        if (AlienCardTemplateManager.LJIL(feedParamP)) {
            AlienCardTemplateManager.LJ++;
        }
        LJLLLL();
        LJLLJ(null, "onCurrentPageDataChange", new Object[0]);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onCurrentPageDataChange();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        if (!this.o && !this.p) {
            return;
        }
        if (!AlienCardLeakOpt.LIZ()) {
            EventBusWrapper.unregister(this);
            Fragment fragment = getFragment();
            if (fragment != null) {
                C1328480kZ9.LIZ(fragment).LIZLLL(InterfaceC20106713f4.class, this.C);
            }
            Disposable disposable = this.l;
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
            this.l = null;
        }
        AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
        String eventType = getEventType();
        alienCardTemplateManager.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LJLLJ(null, "onDestroy", new Object[0]);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onDestroy();
        }
        this.k.clear();
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        Object objLIZ = this.F.LIZ(f9788J[0]);
        if (objLIZ != null) {
            Set<InterfaceC1978907iK> set = c14he.LJII;
            if (set != null && !((HashSet) set).isEmpty()) {
                ((HashSet) c14he.LJII).remove(objLIZ);
                return;
            }
            return;
        }
        c14he.getClass();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJLILLLLZI(int i) {
        LJLLJ(null, "onPageStartToSettle", Integer.valueOf(i));
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onPageStartToSettle(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onActivityCreated(Bundle bundle) {
        LJLLJ(null, "onActivityCreated", bundle);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onActivityCreated(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LJLLJ(null, "onCreate", bundle);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onCreate(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        LJLLJ(null, "onPageScrollStateChanged", Integer.valueOf(i));
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onPageScrollStateChanged(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        LJLLJ(null, "onPageSelected", Integer.valueOf(i));
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onPageSelected(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LJLLJ(null, "onRefreshResult", list);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onRefreshResult(list);
        }
    }

    public final void LJLL(String str) {
        C1680020ti9 c1680020ti9;
        MutableLiveData<String> mutableLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("首刷回调 by ");
        sb.append(str);
        sb.append(", duration:");
        sb.append(System.currentTimeMillis() - this.s);
        String strRelease = StringBuilderCache.release(sb);
        LJLJI(getCurrentAweme(), strRelease);
        C1226190huA c1226190huA = this.j;
        if (c1226190huA != null && (mutableLiveData = c1226190huA.c) != null) {
            mutableLiveData.setValue(strRelease);
        }
        LJLLJ(null, "onRenderFirstFrame", new Object[0]);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onRenderFirstFrame();
        }
        QPlayVM qPlayVM = (QPlayVM) this.y.getValue();
        if (qPlayVM != null && (c1680020ti9 = qPlayVM.c) != null) {
            c1680020ti9.removeObserver((Observer) this.A.getValue());
        }
        LegoExecutor.INSTANCE.workExecutor(false).submit(new Runnable() { // from class: X.0tcz
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                final AlienCardTemplateComponent alienCardTemplateComponent = this.a;
                alienCardTemplateComponent.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List<? extends IAlienCardComponentFactory> list = alienCardTemplateComponent.w;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = ((ArrayList) list).iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        IAlienCardComponentFactory iAlienCardComponentFactory = (IAlienCardComponentFactory) next;
                        C1676870td4 c1676870td4 = AlienCardComponentLoadOptimize.LIZ;
                        if (AlienCardComponentLoadOptimize.LIZIZ(alienCardTemplateComponent.getEventType(), iAlienCardComponentFactory.getBusinessId().getBusinessId()) && iAlienCardComponentFactory.createType() == ComponentCreateType.BOOT_FINISH) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            arrayList.add(next);
                        }
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        IAlienCardComponentFactory iAlienCardComponentFactory2 = (IAlienCardComponentFactory) it3.next();
                        linkedHashMap.put(iAlienCardComponentFactory2.getBusinessId().getBusinessId(), iAlienCardComponentFactory2.LIZIZ(alienCardTemplateComponent.a));
                    }
                }
                alienCardTemplateComponent.w = null;
                alienCardTemplateComponent.u = linkedHashMap.size();
                C087W c087w = new C087W();
                c087w.LJ = ((C1676870td4) AlienCardComponentLoadOptimize.LIZIZ.getValue()).LIZJ();
                for (final Map.Entry entry : linkedHashMap.entrySet()) {
                    alienCardTemplateComponent.k.put(entry.getKey(), entry.getValue());
                    ((AbstractC1676830td0) entry.getValue()).setCreateType(ComponentCreateType.BOOT_FINISH);
                    Intrinsics.checkNotNullExpressionValue(entry.getClass().getSimpleName(), "getSimpleName(...)");
                    ((LinkedList) c087w.LIZ).offer(new Runnable() { // from class: X.0td3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                List list2 = (List) alienCardTemplateComponent.x.getValue();
                                Map.Entry<String, AbstractC1676830td0> entry2 = entry;
                                AlienCardTemplateComponent alienCardTemplateComponent2 = alienCardTemplateComponent;
                                synchronized (list2) {
                                    C1676810tcy.LIZ(entry2.getKey(), entry2.getValue(), (List) alienCardTemplateComponent2.x.getValue());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.com3.AlienCardTemplateComponent$initBootFinishBusinessComponent$3$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                CrashlyticsWrapper.logException(e);
                            }
                            AlienCardTemplateComponent alienCardTemplateComponent3 = alienCardTemplateComponent;
                            alienCardTemplateComponent3.u--;
                        }
                    });
                }
                C087X action = c087w.LIZIZ;
                Intrinsics.checkNotNullParameter(action, "action");
                ThreadUtils.runOnUiThread(action);
                ThreadUtils.LIZJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new Runnable() { // from class: X.0td5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        alienCardTemplateComponent.v = true;
                    }
                });
                C1226190huA c1226190huA2 = alienCardTemplateComponent.j;
                if (c1226190huA2 != null) {
                    MutableLiveData<String> mutableLiveData2 = c1226190huA2.c;
                    StringBuilder sb2 = new StringBuilder("首刷后创建 component: ");
                    ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
                    Iterator it4 = linkedHashMap.entrySet().iterator();
                    while (it4.hasNext()) {
                        arrayList2.add(((Map.Entry) it4.next()).getKey());
                    }
                    sb2.append(arrayList2);
                    mutableLiveData2.postValue(sb2.toString());
                }
            }
        });
    }

    public final void LJLLI(boolean z) {
        AlienCardTemplateViewHolder alienCardTemplateViewHolder;
        C1675280taV c1675280taV;
        Set<Function1<Boolean, Unit>> set;
        AlienCardViewHolder alienCardViewHolder;
        C1674280tYt c1674280tYt;
        InterfaceC1674260tYr interfaceC1674260tYr;
        Set<String> set2 = C1675600tb1.LIZ;
        if (C1675600tb1.LJFF(getCurrentAweme())) {
            IFeedViewHolder currentViewHolder = getCurrentViewHolder();
            if ((currentViewHolder instanceof AlienCardViewHolder) && (alienCardViewHolder = (AlienCardViewHolder) currentViewHolder) != null && (c1674280tYt = alienCardViewHolder.s4) != null) {
                InterfaceC1653600t1X serviceCallback = c1674280tYt.getServiceCallback();
                if ((serviceCallback instanceof InterfaceC1674260tYr) && (interfaceC1674260tYr = (InterfaceC1674260tYr) serviceCallback) != null) {
                    interfaceC1674260tYr.LJI(z);
                }
            }
            IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
            if ((currentViewHolder2 instanceof AlienCardViewHolder2) && currentViewHolder2 != null) {
                currentViewHolder2.getClass();
            }
        }
        if (C1675600tb1.LJI(getCurrentAweme())) {
            IFeedViewHolder currentViewHolder3 = getCurrentViewHolder();
            if ((currentViewHolder3 instanceof AlienCardTemplateViewHolder) && (alienCardTemplateViewHolder = (AlienCardTemplateViewHolder) currentViewHolder3) != null && (c1675280taV = alienCardTemplateViewHolder.r4) != null && (set = c1675280taV.LJ) != null) {
                Iterator<Function1<Boolean, Unit>> it = set.iterator();
                while (it.hasNext()) {
                    it.next().invoke(Boolean.valueOf(z));
                }
            }
            boolean z2 = getCurrentViewHolder() instanceof AlienCardTemplateViewHolder2;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        LJLLJ(null, "handlePauseP", params);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).handlePauseP(params);
        }
        Set<String> set = C1675600tb1.LIZ;
        if (C1675600tb1.LIZLLL(getCurrentAweme())) {
            ConcurrentHashMap<String, C1674200tYl> concurrentHashMap = C1674180tYj.LIZ;
            getCurrentAweme();
            FpsMonitorFactory.Companion.getClass();
            FpsMonitor fpsMonitorRemove = FpsMonitorFactory.LIZ.remove("feed_card_template");
            if (fpsMonitorRemove != null) {
                fpsMonitorRemove.stop();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        if (!this.o && !this.p) {
            return;
        }
        LJLLLL();
        LJLLJ(null, "handleResumeP", params);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).handleResumeP(params);
        }
        Set<String> set = C1675600tb1.LIZ;
        if (C1675600tb1.LIZLLL(getCurrentAweme())) {
            ConcurrentHashMap<String, C1674200tYl> concurrentHashMap = C1674180tYj.LIZ;
            Aweme currentAweme = getCurrentAweme();
            FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("feed_card_template");
            if ((currentAweme instanceof Aweme) && currentAweme != null) {
                FeedEventCardInfo feedEventCardInfo = currentAweme.feedEventCardInfo;
                if (feedEventCardInfo == null || (str = feedEventCardInfo.businessId) == null) {
                    str = "";
                }
                fpsMonitorCreate.putExtra("alien_card_business_id", str);
            }
            fpsMonitorCreate.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.03Hw] */
    public AlienCardTemplateComponent(InterfaceC1659530tB6 feedContext) {
        Map<String, AbstractC1676830td0> linkedHashMap;
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        C1676870td4 c1676870td4 = AlienCardComponentLoadOptimize.LIZ;
        if (AlienCardComponentLoadOptimize.LIZ(getEventType())) {
            linkedHashMap = new ConcurrentHashMap<>();
        } else {
            linkedHashMap = new LinkedHashMap<>();
        }
        this.k = linkedHashMap;
        this.f9789m = new AConsumerS120S0100000_33(this, 36);
        this.o = true;
        this.p = true;
        this.q = true;
        this.u = -1;
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(520));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 188));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 279));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 280));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 278));
        this.C = new InterfaceC20106713f4() { // from class: X.03Hw
            @Override // X.InterfaceC20106713f4
            public final float LIZLLL(Aweme aweme) {
                return -1.0f;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIIIIZZ(Aweme aweme, String str) {
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final String LJIILL(Aweme aweme, String str) {
                return null;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIIZI(String str) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJ(Aweme aweme) {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJJJJ(MediaError mediaError, Aweme aweme) {
                return true;
            }

            @Override // X.InterfaceC20106713f4
            public final void LJJJJJL() {
            }

            @Override // X.InterfaceC20106713f4
            public final String m7() {
                return "AlienCardTemplate";
            }

            @Override // X.InterfaceC20106713f4
            public final boolean t6() {
                return false;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIILIIL() {
                Set<String> set = C1675600tb1.LIZ;
                return !C1675600tb1.LIZLLL(this.LIZ.getCurrentAweme());
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJIJ() {
                Set<String> set = C1675600tb1.LIZ;
                return !C1675600tb1.LIZLLL(this.LIZ.getCurrentAweme());
            }

            @Override // X.InterfaceC20106713f4
            public final int LJJIJIIJI(Aweme aweme, String str, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return -1;
            }

            @Override // X.InterfaceC20106713f4
            public final boolean LJJIZ(IFeedViewHolder iFeedViewHolder, Aweme aweme, String enterMethod) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return false;
            }
        };
        this.F = new C704402iF(AFLambdaS331S0000000_33.get$arr$(238));
        this.s = System.currentTimeMillis();
        this.G = new AObjectS160S0100000_22(this, 219);
        this.H = new AObjectS141S0100000_1(this, 27);
        this.I = new AObjectS141S0100000_1(this, 26);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ce(com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            java.util.Set<java.lang.String> r0 = X.C1675600tb1.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            boolean r0 = X.C1675600tb1.LIZLLL(r0)
            if (r0 == 0) goto Ldf
            boolean r0 = com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardLeakOpt.LIZ()
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.utils.EventBusWrapper.unregister(r5)
            X.19h2 r1 = r5.LJLIL()
            if (r1 == 0) goto L23
            Y.AObjectS160S0100000_22 r0 = r5.G
            r1.Fl1(r0)
        L23:
            androidx.fragment.app.Fragment r0 = r5.getFragment()
            if (r0 == 0) goto L34
            X.0tQi r2 = X.C1328480kZ9.LIZ(r0)
            java.lang.Class<X.13f4> r1 = X.InterfaceC20106713f4.class
            X.03Hw r0 = r5.C
            r2.LIZLLL(r1, r0)
        L34:
            boolean r0 = com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardLeakOpt.LIZ()
            r2 = 0
            if (r0 == 0) goto L56
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTemplateByteLinkExp.LIZ
            java.lang.String r0 = r5.getEventType()
            boolean r0 = com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTemplateByteLinkExp.LIZ(r0)
            if (r0 != 0) goto L56
            io.reactivex.disposables.Disposable r1 = r5.l
            if (r1 == 0) goto L54
            boolean r0 = r1.isDisposed()
            if (r0 != 0) goto L54
            r1.dispose()
        L54:
            r5.l = r2
        L56:
            boolean r0 = r5.q
            if (r0 == 0) goto La3
            boolean r0 = com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardLeakOpt.LIZ()
            if (r0 == 0) goto La3
            X.19h2 r1 = r5.LJLIL()
            if (r1 == 0) goto L6b
            Y.AObjectS141S0100000_1 r0 = r5.H
            r1.Fl1(r0)
        L6b:
            androidx.fragment.app.FragmentActivity r0 = r5.LJJLIIJ()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)
            java.lang.Class<X.141b> r0 = X.C202392141b.class
            androidx.lifecycle.ViewModel r4 = r1.get(r0)
            X.141b r4 = (X.C202392141b) r4
            java.lang.String r3 = r5.getEventType()
            int r1 = r3.hashCode()
            r0 = -1842036323(0xffffffff9234c19d, float:-5.703663E-28)
            if (r1 == r0) goto Le9
            r0 = -1825587757(0xffffffff932fbdd3, float:-2.2181696E-27)
            if (r1 == r0) goto Le0
            r0 = -682048938(0xffffffffd758c256, float:-2.38329178E14)
            if (r1 != r0) goto La3
            java.lang.String r0 = "homepage_trending"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La3
        L9a:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r4.h
        L9c:
            if (r1 == 0) goto La3
            Y.AObjectS141S0100000_1 r0 = r5.I
            r1.removeObserver(r0)
        La3:
            X.0taZ r3 = new X.0taZ
            r3.<init>()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            r3.LIZIZ = r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            if (r0 == 0) goto Lba
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r0.feedEventCardInfo
            if (r0 == 0) goto Lba
            java.lang.String r2 = r0.businessId
        Lba:
            r3.LIZ = r2
            if (r2 == 0) goto Ld6
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 0
            r1[r0] = r3
            java.lang.String r0 = "onCardHide"
            r5.LJLLJ(r2, r0, r1)
            java.util.Map<java.lang.String, X.0td0> r0 = r5.k
            java.lang.Object r0 = r0.get(r2)
            X.0td0 r0 = (X.AbstractC1676830td0) r0
            if (r0 == 0) goto Ld6
            r0.onCardHide(r3)
        Ld6:
            java.lang.String r1 = "onAlienCardViewHolderUnSelect"
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            r5.LJLJI(r0, r1)
        Ldf:
            return
        Le0:
            java.lang.String r0 = "homepage_xlive"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L9a
            goto La3
        Le9:
            java.lang.String r0 = "homepage_fresh"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La3
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r4.g
            goto L9c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.alien_card.template.component.AlienCardTemplateComponent.ce(com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        MutableLiveData<String> mutableLiveData;
        if (c895903Vi == null) {
            return;
        }
        JSONObject jSONObject = c895903Vi.LIZIZ;
        String strOptString = jSONObject.optString("eventName");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        Intrinsics.checkNotNull(strOptString);
        if (jSONObjectOptJSONObject.optInt("from_pre_create") == 1) {
            String strOptString2 = jSONObjectOptJSONObject.optString("enter_from");
            Intrinsics.checkNotNull(strOptString2);
            if (strOptString2.length() > 0 && !Intrinsics.areEqual(strOptString2, this.a.getFeedParamP().getEventType())) {
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("business_id");
            String strOptString4 = jSONObjectOptJSONObject.optString("group_id");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preCreate lynx event, ");
            sb.append("hunter");
            sb.append(", eventName: ");
            sb.append(strOptString);
            sb.append(", card:[aid: ");
            sb.append(strOptString4);
            sb.append(", businessId: ");
            sb.append(strOptString3);
            sb.append(']');
            LJLJI(getCurrentAweme(), StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(strOptString, "loadDataSuccess") && !Intrinsics.areEqual(strOptString, "loadDataFail")) {
                return;
            }
            LJLLJ(strOptString3, "onPreCreateJsBroadCastEvent", strOptString, jSONObjectOptJSONObject);
            AbstractC1676830td0 abstractC1676830td0 = this.k.get(strOptString3);
            if (abstractC1676830td0 != null) {
                abstractC1676830td0.onPreCreateJsBroadCastEvent(strOptString, jSONObjectOptJSONObject);
            }
            C1226190huA c1226190huA = this.j;
            if (c1226190huA == null || (mutableLiveData = c1226190huA.a) == null) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PRE_CREATE: 预创建 lynx event ");
            sb2.append("hunter");
            sb2.append(", ");
            sb2.append(strOptString);
            sb2.append(", aid:");
            sb2.append(strOptString4);
            sb2.append(", businessId:");
            sb2.append(strOptString3);
            mutableLiveData.setValue(StringBuilderCache.release(sb2));
        }
    }

    public final void LJLJI(Aweme aweme, String str) {
        Set<String> set = C1675600tb1.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AlienCardTemplateComponent]");
        sb.append(str);
        C1675600tb1.LJIILJJIL(aweme, StringBuilderCache.release(sb), getEventType());
    }

    public final boolean LJJZ(Aweme aweme, Integer num) {
        FeedEventCardInfo feedEventCardInfo;
        String str;
        AbstractC1676830td0 abstractC1676830td0;
        if (aweme == null || (feedEventCardInfo = aweme.feedEventCardInfo) == null || (str = feedEventCardInfo.businessId) == null || (abstractC1676830td0 = this.k.get(str)) == null) {
            return false;
        }
        Boolean boolFilterCardOnRecommendRefreshWithIndex = abstractC1676830td0.filterCardOnRecommendRefreshWithIndex(aweme, num);
        if (boolFilterCardOnRecommendRefreshWithIndex != null) {
            return boolFilterCardOnRecommendRefreshWithIndex.booleanValue();
        }
        return abstractC1676830td0.filterCardOnRecommendRefresh(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        AlienCardTemplateLongConnector alienCardTemplateLongConnectorLJL = LJL();
        if (alienCardTemplateLongConnectorLJL != null) {
            alienCardTemplateLongConnectorLJL.LIZLLL(true);
        }
        if (!this.o && !this.p) {
            return;
        }
        LJLLJ(null, "handleRefreshResult", list, Boolean.valueOf(z));
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).handleRefreshResult(list, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        AlienCardTemplateLongConnector alienCardTemplateLongConnectorLJL = LJL();
        if (alienCardTemplateLongConnectorLJL != null) {
            alienCardTemplateLongConnectorLJL.LIZLLL(false);
        }
        if (!this.o && !this.p) {
            return;
        }
        LJLLJ(null, "handleLoadMore", list, Boolean.valueOf(z));
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).handleLoadMore(list, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void Hq(IFeedViewHolder feedViewHolder, int i) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        Set<String> set = C1675600tb1.LIZ;
        if (C1675600tb1.LIZJ(feedViewHolder.getAweme())) {
            if (AlienCardLeakOpt.LIZ()) {
                EventBusWrapper.register(this);
                LJLJJLL();
                Fragment fragment = getFragment();
                if (fragment != null) {
                    C1328480kZ9.LIZ(fragment).LIZIZ(InterfaceC20106713f4.class, this.C);
                }
            }
            if (AlienCardLeakOpt.LIZ()) {
                Lazy lazy = AlienCardTemplateByteLinkExp.LIZ;
                if (!AlienCardTemplateByteLinkExp.LIZ(getEventType()) && ((disposable = this.l) == null || disposable.isDisposed())) {
                    this.l = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(this.f9789m);
                }
            }
            if (this.q && AlienCardLeakOpt.LIZ()) {
                AbstractC21647719h2 abstractC21647719h2LJLIL = LJLIL();
                if (abstractC21647719h2LJLIL != null) {
                    abstractC21647719h2LJLIL.Cl1(LJJLIIJ(), this.H);
                }
                LJLJL();
            }
            LJLJI(feedViewHolder.getAweme(), "onAlienCardViewHolderSelect");
        }
        LJLLJ(null, "invokeViewHolderSelected", feedViewHolder, Integer.valueOf(i));
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).invokeViewHolderSelected(feedViewHolder, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onAttach(Activity activity, Fragment fragment) {
        boolean z;
        InterfaceC1025030cfi interfaceC1025030cfi;
        this.o = activity instanceof IMainActivity;
        Set<String> set = C1675600tb1.LIZ;
        String eventType = getEventType();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.p = C1675600tb1.LIZ.contains(eventType);
        Fragment parentFragment = fragment;
        while (true) {
            if (parentFragment != null) {
                if (parentFragment instanceof InterfaceC2209291BSa) {
                    z = true;
                    break;
                }
                parentFragment = parentFragment.getParentFragment();
            } else {
                z = false;
                break;
            }
        }
        this.q = z;
        if (fragment instanceof InterfaceC1025030cfi) {
            interfaceC1025030cfi = (InterfaceC1025030cfi) fragment;
        } else {
            interfaceC1025030cfi = null;
        }
        this.r = interfaceC1025030cfi;
        if (!this.o && !this.p) {
            this.k.clear();
            return;
        }
        ALambdaS917S0100000_33 aLambdaS917S0100000_33 = new ALambdaS917S0100000_33(this, 252);
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_alien_card_template_component_IAlienCardComponentFactory = MonsterSingleTon.com_ss_android_ugc_aweme_feed_alien_card_template_component_IAlienCardComponentFactory(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_alien_card_template_component_IAlienCardComponentFactory, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setCom_ss_android_ugc_aweme_feed_alien_card_template_component_IAlienCardComponentFactory) {
            IAlienCardComponentFactory iAlienCardComponentFactory = (IAlienCardComponentFactory) obj;
            C8250034b c8250034b = AlienCardTemplateDownGradeSetting.LIZ;
            if (!AlienCardTemplateDownGradeSetting.LIZIZ(iAlienCardComponentFactory.getBusinessId().getBusinessId())) {
                Intrinsics.checkNotNull(iAlienCardComponentFactory);
                if (((Boolean) aLambdaS917S0100000_33.invoke(iAlienCardComponentFactory)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        C1676870td4 c1676870td4 = AlienCardComponentLoadOptimize.LIZ;
        if (AlienCardComponentLoadOptimize.LIZ(getEventType())) {
            this.w = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            IAlienCardComponentFactory iAlienCardComponentFactory2 = (IAlienCardComponentFactory) next;
            ALambdaS558S0200000_33 aLambdaS558S0200000_33 = new ALambdaS558S0200000_33(iAlienCardComponentFactory2, this, 16);
            C1676870td4 c1676870td42 = AlienCardComponentLoadOptimize.LIZ;
            if (AlienCardComponentLoadOptimize.LIZIZ(getEventType(), iAlienCardComponentFactory2.getBusinessId().getBusinessId())) {
                if (iAlienCardComponentFactory2.createType() == ComponentCreateType.BOOT_START && ((Boolean) aLambdaS558S0200000_33.invoke()).booleanValue()) {
                    arrayList2.add(next);
                }
            } else if (((Boolean) aLambdaS558S0200000_33.invoke()).booleanValue()) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            IAlienCardComponentFactory iAlienCardComponentFactory3 = (IAlienCardComponentFactory) it2.next();
            this.k.put(iAlienCardComponentFactory3.getBusinessId().getBusinessId(), iAlienCardComponentFactory3.LIZIZ(this.a));
        }
        LJLLJ(null, "onAttach", activity, fragment);
        Iterator<T> it3 = this.k.values().iterator();
        while (it3.hasNext()) {
            ((AbstractC1676830td0) it3.next()).onAttach(activity, fragment);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C1680020ti9 c1680020ti9;
        if (!this.o && !this.p) {
            return;
        }
        if (!AlienCardLeakOpt.LIZ()) {
            EventBusWrapper.register(this);
            LJLJJLL();
            this.l = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(this.f9789m);
            Fragment fragment = getFragment();
            if (fragment != null) {
                C1328480kZ9.LIZ(fragment).LIZIZ(InterfaceC20106713f4.class, this.C);
            }
        }
        Lazy lazy = AlienCardTemplateByteLinkExp.LIZ;
        if (AlienCardTemplateByteLinkExp.LIZ(getEventType()) && this.l == null) {
            this.l = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(this.f9789m);
        }
        if (this.q && !AlienCardLeakOpt.LIZ()) {
            AbstractC21647719h2 abstractC21647719h2LJLIL = LJLIL();
            if (abstractC21647719h2LJLIL != null) {
                abstractC21647719h2LJLIL.Cl1(LJJLIIJ(), this.H);
            }
            LJLJL();
        }
        Fragment fragment2 = getFragment();
        if (fragment2 != null) {
            LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
            if (localTestApi != null && localTestApi.isOpenAlienCardInsertTestTool()) {
                this.j = (C1226190huA) ViewModelProviders.of(fragment2).get(C1226190huA.class);
            }
            AlienCardTemplateViewModel alienCardTemplateViewModel = (AlienCardTemplateViewModel) ViewModelProviders.of(fragment2).get(AlienCardTemplateViewModel.class);
            ((LiveData) alienCardTemplateViewModel.a.getValue()).observe(fragment2, new C853603Fb(new ALambdaS917S0100000_33(this, 253)));
            ((LiveData) alienCardTemplateViewModel.b.getValue()).observe(fragment2, new C853603Fb(new ALambdaS917S0100000_33(this, 254)));
            ((LiveData) alienCardTemplateViewModel.c.getValue()).observe(fragment2, new C853603Fb(new ALambdaS917S0100000_33(this, 255)));
            ((LiveData) alienCardTemplateViewModel.d.getValue()).observe(fragment2, new C853603Fb(new ALambdaS917S0100000_33(this, 256)));
            ((LiveData) alienCardTemplateViewModel.e.getValue()).observe(fragment2, new C853603Fb(new ALambdaS917S0100000_33(this, 257)));
            ((LiveData) alienCardTemplateViewModel.f.getValue()).observe(fragment2, new C853603Fb(new ALambdaS917S0100000_33(this, 258)));
        }
        LJL();
        C1676870td4 c1676870td4 = AlienCardComponentLoadOptimize.LIZ;
        if (AlienCardComponentLoadOptimize.LIZ(getEventType())) {
            ThreadUtils.LIZJ(((C1676870td4) AlienCardComponentLoadOptimize.LIZIZ.getValue()).LIZLLL(), (Runnable) this.B.getValue());
            QPlayVM qPlayVM = (QPlayVM) this.y.getValue();
            if (qPlayVM != null && (c1680020ti9 = qPlayVM.c) != null) {
                Fragment fragment3 = getFragment();
                if (fragment3 == null) {
                    return;
                } else {
                    c1680020ti9.observe(fragment3, (Observer) this.A.getValue());
                }
            }
        }
        AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
        FeedParam feedParam = this.a.getFeedParamP();
        alienCardTemplateManager.getClass();
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (AlienCardTemplateManager.LJIL(feedParam)) {
            if (AlienCardLeakOpt.LIZ()) {
                AlienCardTemplateManager.LIZJ.put("homepage_hot", new WeakReference<>(this));
            } else {
                AlienCardTemplateManager.LIZIZ.put("homepage_hot", this);
            }
        } else if (Intrinsics.areEqual(feedParam.getEventType(), "homepage_familiar")) {
            if (AlienCardLeakOpt.LIZ()) {
                AlienCardTemplateManager.LIZJ.put("homepage_familiar", new WeakReference<>(this));
            } else {
                AlienCardTemplateManager.LIZIZ.put("homepage_familiar", this);
            }
        }
        LJLLJ(null, "onViewCreated", view, bundle);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onViewCreated(view, bundle);
        }
    }

    public final void LJLLJ(String str, String str2, Object... objArr) {
        C1676870td4 c1676870td4 = AlienCardComponentLoadOptimize.LIZ;
        if (AlienCardComponentLoadOptimize.LIZ(getEventType()) && this.u != 0 && !this.v) {
            synchronized (this.x.getValue()) {
                ((List) this.x.getValue()).add(new C967000bA7(str2, str, objArr));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LJLLJ(null, "onCreateView", layoutInflater, viewGroup, bundle);
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onCreateView(layoutInflater, viewGroup, bundle);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
        AlienCardTemplateLongConnector alienCardTemplateLongConnectorLJL = LJL();
        if (alienCardTemplateLongConnectorLJL != null) {
            alienCardTemplateLongConnectorLJL.LIZLLL = null;
        }
        LJLLJ(null, "onPageScrolled", Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2));
        Iterator<T> it = this.k.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1676830td0) it.next()).onPageScrolled(i, f, i2);
        }
    }
}
