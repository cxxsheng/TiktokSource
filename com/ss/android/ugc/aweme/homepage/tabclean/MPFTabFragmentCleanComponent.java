package com.ss.android.ugc.aweme.homepage.tabclean;

import X.C039G;
import X.C0O4K;
import X.C1268490j0O;
import X.C1BN0;
import X.C788130Up6;
import X.C806920VeJ;
import X.C966240b8t;
import X.C966260b8v;
import X.C972940bJh;
import X.C972950bJi;
import X.C972960bJj;
import X.C972970bJk;
import X.HandlerC972930bJg;
import X.InterfaceC1234520i7b;
import X.InterfaceC2208901BQn;
import X.InterfaceC972990bJm;
import Y.AConsumerS110S0100000_23;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.BottomTabFragmentCleanExp;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.TopTabFragmentCleanDelayTimeOptExp;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.TopTabFragmentCleanExp;
import com.ss.android.ugc.aweme.homepage.tabclean.MPFTabFragmentCleanComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MPFTabFragmentCleanComponent extends BaseComponent<ViewModel> implements InterfaceC972990bJm {
    public static final /* synthetic */ Collection h;
    public boolean a;
    public final CompositeDisposable b = new CompositeDisposable();
    public final HandlerC972930bJg c;
    public final TabVisitHistory d;
    public final TabVisitHistory e;
    public final C972970bJk f;
    public final C972960bJj g;

    static {
        ArrayList arrayList = new ArrayList(3);
        h = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFTabFragmentCleanComponent";
    }

    public static final class TabVisitHistory extends LinkedHashMap<String, C972940bJh> {
        public TabVisitHistory() {
            super(16);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<String, C972940bJh>> entrySet() {
            return getEntries();
        }

        public /* bridge */ Set<Map.Entry<String, C972940bJh>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<String> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<C972940bJh> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<String> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<C972940bJh> values() {
            return getValues();
        }

        public final String getCurrentTabId() {
            Set<String> setKeySet = keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            return (String) CollectionsKt___CollectionsKt.lastOrNull(setKeySet);
        }

        public final C972940bJh getCurrentTabInfo() {
            Collection<C972940bJh> collectionValues = values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            return (C972940bJh) CollectionsKt___CollectionsKt.lastOrNull(collectionValues);
        }

        public /* bridge */ boolean containsKey(String str) {
            return super.containsKey((Object) str);
        }

        public /* bridge */ boolean containsValue(C972940bJh c972940bJh) {
            return super.containsValue((Object) c972940bJh);
        }

        public /* bridge */ C972940bJh get(String str) {
            return (C972940bJh) super.get((Object) str);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (!(obj instanceof String)) {
                return false;
            }
            return containsKey((String) obj);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (!(obj instanceof C972940bJh)) {
                return false;
            }
            return containsValue((C972940bJh) obj);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ C972940bJh get(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return get((String) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ C972940bJh remove(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return remove((String) obj);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return get((String) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return remove((String) obj);
        }

        public /* bridge */ C972940bJh remove(String str) {
            return (C972940bJh) super.remove((Object) str);
        }

        public /* bridge */ C972940bJh getOrDefault(String str, C972940bJh c972940bJh) {
            return (C972940bJh) super.getOrDefault((Object) str, (String) c972940bJh);
        }

        public /* bridge */ boolean remove(String str, C972940bJh c972940bJh) {
            return super.remove((Object) str, (Object) c972940bJh);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            if (!(obj instanceof String)) {
                return obj2;
            }
            return getOrDefault((String) obj, (C972940bJh) obj2);
        }

        public final /* bridge */ C972940bJh getOrDefault(Object obj, C972940bJh c972940bJh) {
            if (!(obj instanceof String)) {
                return c972940bJh;
            }
            return getOrDefault((String) obj, c972940bJh);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (!(obj instanceof String) || !(obj2 instanceof C972940bJh)) {
                return false;
            }
            return remove((String) obj, (C972940bJh) obj2);
        }

        public final void visitNewTab(String tabId, C972940bJh tabInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
            if (containsKey((Object) tabId)) {
                remove((Object) tabId);
            }
            put(tabId, tabInfo);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0bJk] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0bJj] */
    public MPFTabFragmentCleanComponent() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0bJg
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                boolean zIsTabScrolling;
                C966240b8t c966240b8tLIZJ;
                C966240b8t c966240b8tLIZLLL;
                C966240b8t c966240b8tLIZIZ;
                MPFTabFragmentCleanComponent.TabVisitHistory tabVisitHistory;
                Integer numLIZLLL;
                Intrinsics.checkNotNullParameter(msg, "msg");
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    zIsTabScrolling = topTabAbility.isTabScrolling();
                } else {
                    zIsTabScrolling = false;
                }
                if (msg.what == 0) {
                    Object obj = msg.obj;
                    if (obj instanceof C972940bJh) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.tabclean.MPFTabFragmentCleanComponent.TabStatueInfo");
                        C972940bJh c972940bJh = (C972940bJh) obj;
                        MPFTabFragmentCleanComponent mPFTabFragmentCleanComponent = this.r;
                        mPFTabFragmentCleanComponent.getClass();
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        if (Intrinsics.areEqual(c972940bJh.LIZIZ, "homepage_home")) {
                            tabVisitHistory = mPFTabFragmentCleanComponent.d;
                        } else {
                            tabVisitHistory = mPFTabFragmentCleanComponent.e;
                        }
                        C972940bJh currentTabInfo = tabVisitHistory.getCurrentTabInfo();
                        if (currentTabInfo != null) {
                            currentTabInfo.LIZJ = jUptimeMillis;
                        }
                        tabVisitHistory.visitNewTab(c972940bJh.LIZ, c972940bJh);
                        if (((Number) TopTabFragmentCleanDelayTimeOptExp.LIZ.getValue()).intValue() > 0) {
                            String str = c972940bJh.LIZIZ;
                            if (mPFTabFragmentCleanComponent.a && TopTabFragmentCleanExp.LIZ().LJ() != null) {
                                HandlerC972930bJg handlerC972930bJg = mPFTabFragmentCleanComponent.c;
                                Message messageObtain = Message.obtain();
                                messageObtain.what = 1;
                                messageObtain.obj = str;
                                handlerC972930bJg.sendMessage(messageObtain);
                            }
                        } else {
                            mPFTabFragmentCleanComponent.LLII(c972940bJh.LIZIZ);
                        }
                        String str2 = c972940bJh.LIZIZ;
                        if (mPFTabFragmentCleanComponent.a) {
                            if (Intrinsics.areEqual(str2, "homepage_home")) {
                                C966240b8t c966240b8tLJFF = TopTabFragmentCleanExp.LIZ().LJFF();
                                if (c966240b8tLJFF != null && (numLIZLLL = c966240b8tLJFF.LIZLLL()) != null && numLIZLLL.intValue() >= 0) {
                                    HandlerC972930bJg handlerC972930bJg2 = mPFTabFragmentCleanComponent.c;
                                    Message messageObtain2 = Message.obtain();
                                    messageObtain2.what = 4;
                                    messageObtain2.obj = str2;
                                    handlerC972930bJg2.sendMessageDelayed(messageObtain2, numLIZLLL.intValue() * 1000);
                                    return;
                                }
                                return;
                            }
                            List<C966240b8t> listLJFF = BottomTabFragmentCleanExp.LIZ().LJFF();
                            if (listLJFF == null || listLJFF.isEmpty()) {
                                return;
                            }
                            for (C966240b8t c966240b8t : listLJFF) {
                                if (c966240b8t.LIZLLL() != null && c966240b8t.LIZLLL().intValue() >= 0) {
                                    HandlerC972930bJg handlerC972930bJg3 = mPFTabFragmentCleanComponent.c;
                                    Message messageObtain3 = Message.obtain();
                                    messageObtain3.what = 4;
                                    messageObtain3.obj = str2;
                                    handlerC972930bJg3.sendMessageDelayed(messageObtain3, c966240b8t.LIZLLL().intValue() * 1000);
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                int iIntValue = ((Number) TopTabFragmentCleanDelayTimeOptExp.LIZ.getValue()).intValue();
                if (zIsTabScrolling && iIntValue > 0) {
                    Message messageObtain4 = Message.obtain();
                    messageObtain4.what = msg.what;
                    messageObtain4.obj = msg.obj;
                    sendMessageDelayed(messageObtain4, iIntValue * 1000);
                    C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleMessage isTabScrolling ");
                    sb.append(zIsTabScrolling);
                    sb.append(", sendMessageDelayed msg: ");
                    sb.append(msg);
                    sb.append(", busyDelayTime ");
                    sb.append(iIntValue);
                    c806920VeJ.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb));
                    return;
                }
                int i = msg.what;
                if (i == 1) {
                    Object obj2 = msg.obj;
                    if (!(obj2 instanceof String)) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    this.r.LLII((String) obj2);
                    return;
                }
                if (i == 2) {
                    Object obj3 = msg.obj;
                    if (!(obj3 instanceof Integer)) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue2 = ((Integer) obj3).intValue();
                    MPFTabFragmentCleanComponent mPFTabFragmentCleanComponent2 = this.r;
                    mPFTabFragmentCleanComponent2.getClass();
                    C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("processAnrCheck anrLevel ");
                    sb2.append(iIntValue2);
                    c806920VeJ2.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb2));
                    if (iIntValue2 < 1) {
                        return;
                    }
                    if (TopTabFragmentCleanExp.LIZ().LJIIIIZZ()) {
                        C966240b8t c966240b8tLIZIZ2 = TopTabFragmentCleanExp.LIZ().LIZIZ(iIntValue2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("processLowMemoryCheck anrLevel ");
                        sb3.append(iIntValue2);
                        sb3.append(", anrRule ");
                        sb3.append(c966240b8tLIZIZ2);
                        c806920VeJ2.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb3));
                        if (c966240b8tLIZIZ2 != null) {
                            mPFTabFragmentCleanComponent2.LLI(c966240b8tLIZIZ2, "Anr", String.valueOf(iIntValue2));
                        }
                    }
                    if (!BottomTabFragmentCleanExp.LIZ().LJII() || (c966240b8tLIZIZ = BottomTabFragmentCleanExp.LIZ().LIZIZ(iIntValue2)) == null) {
                        return;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("processLowMemoryCheck anrLevel ");
                    sb4.append(iIntValue2);
                    sb4.append(", bottomAnrRule ");
                    sb4.append(c966240b8tLIZIZ);
                    c806920VeJ2.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb4));
                    mPFTabFragmentCleanComponent2.LLFZ("Anr", String.valueOf(iIntValue2), CollectionsKt__CollectionsJVMKt.listOf(c966240b8tLIZIZ));
                    return;
                }
                if (i == 3) {
                    Object obj4 = msg.obj;
                    if (!(obj4 instanceof C972950bJi)) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.tabclean.MPFTabFragmentCleanComponent.LowMemoryEvent");
                    C972950bJi c972950bJi = (C972950bJi) obj4;
                    MPFTabFragmentCleanComponent mPFTabFragmentCleanComponent3 = this.r;
                    mPFTabFragmentCleanComponent3.getClass();
                    if (TopTabFragmentCleanExp.LIZ().LJIIJ()) {
                        C966240b8t c966240b8tLIZLLL2 = TopTabFragmentCleanExp.LIZ().LIZLLL(c972950bJi.LIZ, c972950bJi.LIZIZ);
                        C806920VeJ c806920VeJ3 = C806920VeJ.LIZIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("processLowMemoryCheck lowMemoryEvent ");
                        sb5.append(c972950bJi);
                        sb5.append(", lowMemoryRule ");
                        sb5.append(c966240b8tLIZLLL2);
                        c806920VeJ3.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb5));
                        if (c966240b8tLIZLLL2 != null) {
                            mPFTabFragmentCleanComponent3.LLI(c966240b8tLIZLLL2, "LowMemory", c972950bJi.toString());
                        }
                    }
                    if (!BottomTabFragmentCleanExp.LIZ().LJIIIZ() || (c966240b8tLIZLLL = BottomTabFragmentCleanExp.LIZ().LIZLLL(c972950bJi.LIZ, c972950bJi.LIZIZ)) == null) {
                        return;
                    }
                    C806920VeJ c806920VeJ4 = C806920VeJ.LIZIZ;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("processLowMemoryCheck lowMemoryEvent ");
                    sb6.append(c972950bJi);
                    sb6.append(", bottomLowMemoryRule ");
                    sb6.append(c966240b8tLIZLLL);
                    c806920VeJ4.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb6));
                    mPFTabFragmentCleanComponent3.LLFZ("LowMemory", c972950bJi.toString(), CollectionsKt__CollectionsJVMKt.listOf(c966240b8tLIZLLL));
                    return;
                }
                if (i == 4) {
                    Object obj5 = msg.obj;
                    if (!(obj5 instanceof String)) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                    MPFTabFragmentCleanComponent mPFTabFragmentCleanComponent4 = this.r;
                    mPFTabFragmentCleanComponent4.getClass();
                    if (Intrinsics.areEqual(obj5, "homepage_home")) {
                        C966240b8t c966240b8tLJFF2 = TopTabFragmentCleanExp.LIZ().LJFF();
                        C806920VeJ c806920VeJ5 = C806920VeJ.LIZIZ;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("processTabLeaveTimeCheck timeLimitRule ");
                        sb7.append(c966240b8tLJFF2);
                        c806920VeJ5.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb7));
                        if (c966240b8tLJFF2 == null) {
                            return;
                        }
                        mPFTabFragmentCleanComponent4.LLI(c966240b8tLJFF2, "TabLeaveTime", null);
                        return;
                    }
                    List<C966240b8t> listLJFF2 = BottomTabFragmentCleanExp.LIZ().LJFF();
                    C806920VeJ c806920VeJ6 = C806920VeJ.LIZIZ;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("processTabLeaveTimeCheck bottomTimeLimitRuleList ");
                    sb8.append(listLJFF2);
                    c806920VeJ6.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb8));
                    if (listLJFF2 == null || listLJFF2.isEmpty()) {
                        return;
                    }
                    mPFTabFragmentCleanComponent4.LLFZ("TabLeaveTime", null, listLJFF2);
                    return;
                }
                if (i != 5) {
                    return;
                }
                MPFTabFragmentCleanComponent mPFTabFragmentCleanComponent5 = this.r;
                mPFTabFragmentCleanComponent5.getClass();
                if (TopTabFragmentCleanExp.LIZ().LJIIIZ()) {
                    C966240b8t c966240b8tLIZJ2 = TopTabFragmentCleanExp.LIZ().LIZJ();
                    C806920VeJ c806920VeJ7 = C806920VeJ.LIZIZ;
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("processLowInteractiveCheck, topLowInteractiveRule ");
                    sb9.append(c966240b8tLIZJ2);
                    c806920VeJ7.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb9));
                    if (c966240b8tLIZJ2 != null) {
                        mPFTabFragmentCleanComponent5.LLI(c966240b8tLIZJ2, "LowInteractive", null);
                    }
                }
                if (!BottomTabFragmentCleanExp.LIZ().LJIIIIZZ() || (c966240b8tLIZJ = BottomTabFragmentCleanExp.LIZ().LIZJ()) == null) {
                    return;
                }
                C806920VeJ c806920VeJ8 = C806920VeJ.LIZIZ;
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("processLowInteractiveCheck, bottomLowInteractiveRule ");
                sb10.append(c966240b8tLIZJ);
                c806920VeJ8.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb10));
                mPFTabFragmentCleanComponent5.LLFZ("LowInteractive", null, CollectionsKt__CollectionsJVMKt.listOf(c966240b8tLIZJ));
            }
        };
        QmiHandler.setName2(transmitHandler, "MPFTabFragmentCleanComponent_<init>_mainHandler");
        this.c = (HandlerC972930bJg) transmitHandler;
        this.d = new TabVisitHistory();
        this.e = new TabVisitHistory();
        this.f = new InterfaceC1234520i7b() { // from class: X.0bJk
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                String strCurrentShowTab;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                C972940bJh c972940bJh = new C972940bJh(tabId, otherTabChangeInfo.LIZLLL);
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab = topTabAbility.currentShowTab(true);
                } else {
                    strCurrentShowTab = null;
                }
                C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onChange tabId ");
                sb.append(tabId);
                sb.append(", currentShowTopTabId ");
                sb.append(strCurrentShowTab);
                sb.append(", otherTabChangeInfo ");
                sb.append(otherTabChangeInfo);
                c806920VeJ.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb));
                HandlerC972930bJg handlerC972930bJg = this.a.c;
                Message messageObtain = Message.obtain();
                messageObtain.what = 0;
                messageObtain.obj = c972940bJh;
                handlerC972930bJg.sendMessage(messageObtain);
            }
        };
        this.g = new AnrListener() { // from class: X.0bJj
            @Override // com.bytedance.sysoptimizer.anr.AnrListener
            public final void onAnrChange(boolean z, int i, AnrManager.AnrReason anrReason) {
                Intrinsics.checkNotNullParameter(anrReason, "anrReason");
                MPFTabFragmentCleanComponent mPFTabFragmentCleanComponent = this.a;
                if (mPFTabFragmentCleanComponent.a) {
                    C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAnrChange isAnr ");
                    sb.append(z);
                    sb.append(", anrLevel ");
                    sb.append(i);
                    c806920VeJ.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb));
                    if (z && mPFTabFragmentCleanComponent.a) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sendAnrMessage anrLevel ");
                        sb2.append(i);
                        c806920VeJ.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb2));
                        HandlerC972930bJg handlerC972930bJg = mPFTabFragmentCleanComponent.c;
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 2;
                        messageObtain.obj = Integer.valueOf(i);
                        handlerC972930bJg.sendMessage(messageObtain);
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC972990bJm
    public void onLowInteractiveEvent() {
        if (!this.a) {
            return;
        }
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        c806920VeJ.LIZLLL("MFTabFragmentCleanComponent", "onLowInteractiveEvent");
        if (this.a) {
            c806920VeJ.LIZLLL("MFTabFragmentCleanComponent", "sendLowInteractiveMessage");
            HandlerC972930bJg handlerC972930bJg = this.c;
            Message messageObtain = Message.obtain();
            messageObtain.what = 5;
            handlerC972930bJg.sendMessage(messageObtain);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, ");
        sb.append(this);
        c806920VeJ.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb));
        getActivity();
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC972990bJm.class, this, activity);
    }

    public final void LLII(String str) {
        if (Intrinsics.areEqual(str, "homepage_home")) {
            C966240b8t c966240b8tLJ = TopTabFragmentCleanExp.LIZ().LJ();
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processTabChangeCheck tabChangeRule ");
            sb.append(c966240b8tLJ);
            c806920VeJ.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb));
            if (c966240b8tLJ == null) {
                return;
            }
            LLI(c966240b8tLJ, "TabChange", null);
            return;
        }
        List<C966240b8t> listLJ = BottomTabFragmentCleanExp.LIZ().LJ();
        C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("processTabChangeCheck bottomTabChangeRule ");
        sb2.append(listLJ);
        c806920VeJ2.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb2));
        if (listLJ != null && !listLJ.isEmpty()) {
            LLFZ("TabChange", null, listLJ);
        }
    }

    @Override // X.InterfaceC972990bJm
    public final void LJLJLLL(long j, long j2) {
        if (!this.a) {
            return;
        }
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGcCallback freeMemory ");
        sb.append(j);
        sb.append(", gcNum ");
        sb.append(j2);
        c806920VeJ.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb));
        if (this.a) {
            C966240b8t c966240b8tLIZLLL = TopTabFragmentCleanExp.LIZ().LIZLLL(j, j2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendLowMemoryMessage freeMemory ");
            sb2.append(j);
            sb2.append(", gcNum ");
            sb2.append(j2);
            sb2.append(", lowMemoryRule ");
            sb2.append(c966240b8tLIZLLL);
            c806920VeJ.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb2));
            if (c966240b8tLIZLLL != null) {
                HandlerC972930bJg handlerC972930bJg = this.c;
                Message messageObtain = Message.obtain();
                messageObtain.what = 3;
                messageObtain.obj = new C972950bJi(j, j2);
                handlerC972930bJg.sendMessage(messageObtain);
            }
        }
    }

    public final void LLFZ(String cleanReason, String str, List list) {
        String currentTabId;
        Integer numValueOf;
        List<String> listLIZ;
        String str2;
        if (this.e.isEmpty() || (currentTabId = this.e.getCurrentTabId()) == null) {
            return;
        }
        int size = this.e.size();
        long jUptimeMillis = SystemClock.uptimeMillis();
        Iterator<Map.Entry<String, C972940bJh>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            C972940bJh value = it.next().getValue();
            String cleanTabId = value.LIZ;
            long j = value.LIZJ;
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null && (numValueOf = Integer.valueOf(bottomTabAbility.getTabPosition(cleanTabId))) != null && numValueOf.intValue() >= 0) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    C966240b8t c966240b8t = (C966240b8t) it2.next();
                    Integer numLIZIZ = c966240b8t.LIZIZ();
                    Intrinsics.checkNotNull(numLIZIZ);
                    if (size > numLIZIZ.intValue()) {
                        long jAbs = Math.abs(jUptimeMillis - j);
                        Intrinsics.checkNotNull(c966240b8t.LIZLLL());
                        if (jAbs > r0.intValue() * 1000 && ((listLIZ = BottomTabFragmentCleanExp.LIZ().LIZ()) == null || !listLIZ.contains(cleanTabId))) {
                            List<String> listLIZ2 = c966240b8t.LIZ();
                            if (listLIZ2 == null || !listLIZ2.contains(cleanTabId)) {
                                C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("destroyBottomTabFragmentByTabId tabId ");
                                sb.append(cleanTabId);
                                sb.append(", reason ");
                                sb.append(cleanReason);
                                c806920VeJ.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb));
                                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                                if (bottomTabAbility2 != null) {
                                    bottomTabAbility2.hg0(cleanTabId);
                                }
                                it.remove();
                                Intrinsics.checkNotNullParameter(cleanTabId, "cleanTabId");
                                Intrinsics.checkNotNullParameter(cleanReason, "cleanReason");
                                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                                eventMapBuilder.appendParam("clean_tab", cleanTabId);
                                eventMapBuilder.appendParam("current_tab", currentTabId);
                                eventMapBuilder.appendParam("clean_reason", cleanReason);
                                eventMapBuilder.appendParam("clean_rule", c966240b8t.toString());
                                if (str == null) {
                                    str2 = "";
                                } else {
                                    str2 = str;
                                }
                                eventMapBuilder.appendParam("detail_reason", str2);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_bottom_tab_fragment_clean", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tabclean.mob.TabFragmentCleanMobHelper", "com.ss.android.ugc.aweme.homepage.tabclean.mob.TabFragmentCleanMobHelper", "mobBottomTabFragmentClean", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/homepage/tabclean/TabSelectRule;Ljava/lang/String;)V", ProfileManager.VERSION);
                            }
                        }
                    }
                }
            } else {
                it.remove();
            }
            size--;
        }
    }

    public final void LLI(C966240b8t c966240b8t, String cleanReason, String str) {
        String currentTabId;
        Integer numValueOf;
        Integer numValueOf2;
        List<String> listLIZ;
        List<String> listLIZ2;
        Pair<Boolean, Boolean> pairJE;
        Boolean first;
        Boolean second;
        String str2;
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cleanTabFragmentByRule rule ");
        sb.append(c966240b8t);
        sb.append(", reason ");
        sb.append(cleanReason);
        c806920VeJ.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb));
        if (!c966240b8t.LJ() || this.d.isEmpty() || (currentTabId = this.d.getCurrentTabId()) == null) {
            return;
        }
        int size = this.d.size();
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            numValueOf = Integer.valueOf(topTabAbility.getTabPosition(currentTabId));
            if (numValueOf != null && numValueOf.intValue() >= 0) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                Iterator<Map.Entry<String, C972940bJh>> it = this.d.entrySet().iterator();
                while (it.hasNext()) {
                    C972940bJh value = it.next().getValue();
                    String cleanTabId = value.LIZ;
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null) {
                        numValueOf2 = Integer.valueOf(topTabAbility2.getTabPosition(cleanTabId));
                    } else {
                        numValueOf2 = null;
                    }
                    long j = value.LIZJ;
                    if (numValueOf2 != null && numValueOf2.intValue() >= 0) {
                        Integer numLIZIZ = c966240b8t.LIZIZ();
                        Intrinsics.checkNotNull(numLIZIZ);
                        if (size > numLIZIZ.intValue()) {
                            int iAbs = Math.abs(numValueOf.intValue() - numValueOf2.intValue());
                            Integer numLIZJ = c966240b8t.LIZJ();
                            Intrinsics.checkNotNull(numLIZJ);
                            if (iAbs > numLIZJ.intValue()) {
                                long jAbs = Math.abs(jUptimeMillis - j);
                                Intrinsics.checkNotNull(c966240b8t.LIZLLL());
                                if (jAbs > r0.intValue() * 1000 && (((listLIZ = TopTabFragmentCleanExp.LIZ().LIZ()) == null || !listLIZ.contains(cleanTabId)) && ((listLIZ2 = c966240b8t.LIZ()) == null || !listLIZ2.contains(cleanTabId)))) {
                                    C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("destroyFragmentByTabId tabId ");
                                    sb2.append(cleanTabId);
                                    sb2.append(", reason ");
                                    sb2.append(cleanReason);
                                    c806920VeJ2.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb2));
                                    C788130Up6 c788130Up6 = C788130Up6.LIZ;
                                    FragmentActivity activity = getActivity();
                                    c788130Up6.getClass();
                                    InterfaceC2208901BQn interfaceC2208901BQn = (InterfaceC2208901BQn) C788130Up6.LJFF(InterfaceC2208901BQn.class, activity);
                                    if (interfaceC2208901BQn != null) {
                                        pairJE = interfaceC2208901BQn.jE(cleanTabId);
                                    } else {
                                        pairJE = null;
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("destroyFragmentByTabId tabId ");
                                    sb3.append(cleanTabId);
                                    sb3.append(", reason ");
                                    sb3.append(cleanReason);
                                    sb3.append(", isTabLegal ");
                                    if (pairJE != null) {
                                        first = pairJE.getFirst();
                                    } else {
                                        first = null;
                                    }
                                    sb3.append(first);
                                    sb3.append(" res ");
                                    if (pairJE != null) {
                                        second = pairJE.getSecond();
                                    } else {
                                        second = null;
                                    }
                                    sb3.append(second);
                                    c806920VeJ2.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb3));
                                    if (pairJE != null) {
                                        if (!pairJE.getFirst().booleanValue()) {
                                            it.remove();
                                        } else if (pairJE.getSecond().booleanValue()) {
                                            it.remove();
                                            int iIntValue = numValueOf2.intValue();
                                            int iIntValue2 = numValueOf.intValue();
                                            Intrinsics.checkNotNullParameter(cleanTabId, "cleanTabId");
                                            Intrinsics.checkNotNullParameter(cleanReason, "cleanReason");
                                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                                            eventMapBuilder.appendParam("clean_tab", cleanTabId);
                                            eventMapBuilder.appendParam("clean_tab_position", iIntValue);
                                            eventMapBuilder.appendParam("current_tab", currentTabId);
                                            eventMapBuilder.appendParam("current_tab_position", iIntValue2);
                                            eventMapBuilder.appendParam("clean_reason", cleanReason);
                                            eventMapBuilder.appendParam("clean_rule", c966240b8t.toString());
                                            if (str == null) {
                                                str2 = "";
                                            } else {
                                                str2 = str;
                                            }
                                            eventMapBuilder.appendParam("detail_reason", str2);
                                            TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_top_tab_fragment_clean", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tabclean.mob.TabFragmentCleanMobHelper", "com.ss.android.ugc.aweme.homepage.tabclean.mob.TabFragmentCleanMobHelper", "mobTopTabFragmentClean", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Lcom/ss/android/ugc/aweme/homepage/tabclean/TabSelectRule;Ljava/lang/String;)V", ProfileManager.VERSION);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        it.remove();
                    }
                    size--;
                }
                return;
            }
        } else {
            numValueOf = null;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("cleanTabFragmentByRule currentTab ");
        sb4.append(currentTabId);
        sb4.append(", currentPosition ");
        sb4.append(numValueOf);
        sb4.append(", return!");
        c806920VeJ.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb4));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        C1BN0 mPFTabChangeAbility;
        C1BN0 mPFTabChangeAbility2;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewCreated tabCleanStrategy ");
            sb.append(TopTabFragmentCleanExp.LIZ());
            sb.append(", bottomTabCleanStrategy ");
            sb.append(BottomTabFragmentCleanExp.LIZ());
            c806920VeJ.LIZLLL("MFTabFragmentCleanComponent", StringBuilderCache.release(sb));
            if (TopTabFragmentCleanExp.LIZ().LJII() && (mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null)) != null) {
                mPFTabChangeAbility2.yV(this.f, "homepage_home");
            }
            C966260b8v c966260b8vLIZ = BottomTabFragmentCleanExp.LIZ();
            if ((c966260b8vLIZ.LJII() || c966260b8vLIZ.LJIIIZ() || c966260b8vLIZ.LJIIJ() || c966260b8vLIZ.LJIIJJI() || c966260b8vLIZ.LJIIIIZZ()) && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
                mPFTabChangeAbility.yV(this.f, "root");
            }
            if (TopTabFragmentCleanExp.LIZ().LJIIIIZZ() || BottomTabFragmentCleanExp.LIZ().LJII()) {
                AnrManager.getInstance().registerListener(this.g);
            }
            if (TopTabFragmentCleanExp.LIZ().LJIIIZ() || BottomTabFragmentCleanExp.LIZ().LJIIIIZZ()) {
                CompositeDisposable compositeDisposable = this.b;
                C1268490j0O.LIZ.getClass();
                compositeDisposable.add(C1268490j0O.LIZIZ.LJI(CollectionsKt__CollectionsJVMKt.listOf("on_low_interactive_on")).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 402), 58)));
            }
            this.a = true;
            return;
        }
        if (i == 102) {
            this.a = false;
            C806920VeJ.LIZIZ.LIZLLL("MFTabFragmentCleanComponent", "onDestroyView");
            C1BN0 mPFTabChangeAbility3 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility3 != null) {
                mPFTabChangeAbility3.zM0(this.f, "homepage_home");
            }
            C1BN0 mPFTabChangeAbility4 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility4 != null) {
                mPFTabChangeAbility4.zM0(this.f, "root");
            }
            AnrManager.getInstance().unRegisterListener(this.g);
            QmiHandler.removeCallbacksAndMessages2(this.c, null);
            this.b.clear();
            return;
        }
        if (i == 103) {
            C806920VeJ.LIZIZ.LIZLLL("MFTabFragmentCleanComponent", "onDestroy");
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC972990bJm.class, this);
        }
    }
}
