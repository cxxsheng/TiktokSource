package com.ss.android.ugc.aweme.poi.dcard;

import X.C083V;
import X.C1007450cDM;
import X.C1010520cIJ;
import X.C1011150cJK;
import X.C1011190cJO;
import X.C1011200cJP;
import X.C1011210cJQ;
import X.C1011330cJc;
import X.C1011340cJd;
import X.C1011360cJf;
import X.C1011460cJp;
import X.C1011470cJq;
import X.C1011500cJt;
import X.C1011510cJu;
import X.C1011530cJw;
import X.C1011540cJx;
import X.C1011550cJy;
import X.C1011720cKF;
import X.C1011780cKL;
import X.C1011900cKX;
import X.C14HE;
import X.C920003bv;
import X.InterfaceC1011620cK5;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakValueMap;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.poi.dcard.DCardFeedComponent;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer;
import com.ss.android.ugc.aweme.poi.service.DCardAsyncInsertIntent;
import com.ss.android.ugc.aweme.poi.service.DCardExposureState;
import com.ss.android.ugc.aweme.poi.service.DCardInsertState;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardFeedsInterceptor;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardLinkType;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FreqControlRulesStruct;
import com.ss.ugc.aweme.PoiDcardControlStruct;
import com.ss.ugc.aweme.PoiDcardStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS142S0400000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS599S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes17.dex */
public final class DCardFeedComponent extends AbsFeedComponent {
    public static int u;
    public static final WeakValueMap<String, DCardFeedComponent> v = new WeakValueMap<>();
    public static final Lazy<List<IPoiDCardFeedsInterceptor>> w = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(777));
    public static final Lazy<C1011720cKF> x = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(787));
    public final String j;
    public long k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<String, C1011510cJu> f11687m;
    public final ArrayList<String> n;
    public int o;
    public final HashMap<String, Runnable> p;
    public final HashMap<String, LifeServiceCardLinkType> q;
    public final Function2<Aweme, Integer, InsertResult> r;
    public final Function2<Aweme, Integer, ReplaceResult> s;

    /* renamed from: t, reason: collision with root package name */
    public final Function1<String, C083V> f11688t;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "DCardFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        ALog.d(this.j, "on destroy");
        v.remove(getEventType());
        this.f11687m.clear();
    }

    static {
        NearbyServiceImpl.LIZIZ().LJJIZ();
        C1011540cJx.LIZIZ = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void VL() {
        int height;
        HashMap<String, Integer> map = C1011540cJx.LIZ;
        String eventType = getEventType();
        VerticalViewPager verticalViewPagerLJFF = this.a.feedViewPagerContext().LJFF();
        if (verticalViewPagerLJFF != null) {
            String str = this.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateFeedContentHeight on adaptation finish, using method1, ");
            sb.append(verticalViewPagerLJFF.getHeight());
            sb.append(", ");
            sb.append(verticalViewPagerLJFF.getPaddingTop());
            sb.append(", ");
            sb.append(verticalViewPagerLJFF.getPaddingBottom());
            ALog.d(str, StringBuilderCache.release(sb));
            height = (verticalViewPagerLJFF.getHeight() - verticalViewPagerLJFF.getPaddingTop()) - verticalViewPagerLJFF.getPaddingBottom();
        } else {
            int i = C14HE.LJIIL;
            height = C920003bv.LIZ.LIZJ;
            String str2 = this.j;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateFeedContentHeight on adaptation finish, using method2, ");
            sb2.append(height);
            ALog.d(str2, StringBuilderCache.release(sb2));
        }
        map.put(eventType, Integer.valueOf(height));
    }

    public final Map LJJZ() {
        try {
            List<Aweme> listV3 = this.a.feedDataContext().v3();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listV3) {
                if (this.f11687m.containsKey(((Aweme) obj).getAid())) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                C1011510cJu c1011510cJu = this.f11687m.get(aweme.getAid());
                Intrinsics.checkNotNull(c1011510cJu);
                Pair pair = new Pair(aid, c1011510cJu);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return MapsKt__MapsKt.plus(linkedHashMap, MapsKt__MapsKt.emptyMap());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.dca3", "ginfee2dcarvhsta10", "java/lang/Throwable", ProfileManager.VERSION);
            String str = this.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error when getInFeedsDCardVHStats ");
            sb.append(th);
            ALog.e(str, StringBuilderCache.release(sb));
            return MapsKt__MapsKt.emptyMap();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        this.k++;
        this.l = i;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WeakValueMap<String, DCardFeedComponent> weakValueMap = v;
        if (weakValueMap.get(getEventType()) != null) {
            String str = this.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("instance map already contains for event type: ");
            sb.append(getEventType());
            ALog.w(str, StringBuilderCache.release(sb));
        }
        weakValueMap.put(getEventType(), this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DCardFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DCardFeedComponent(");
        int i = u;
        u = i + 1;
        sb.append(i);
        sb.append(", ");
        sb.append(getEventType());
        sb.append(')');
        this.j = StringBuilderCache.release(sb);
        this.f11687m = new HashMap<>();
        this.n = new ArrayList<>();
        this.p = new HashMap<>();
        this.q = new HashMap<>();
        this.r = new ALambdaS599S0200000_23(feedContext, this, 6);
        this.s = new ALambdaS599S0200000_23(this, feedContext, 7);
        this.f11688t = new ALambdaS496S0200000_23(feedContext, this, 59);
    }

    public final void LJLJI(C1011340cJd intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        ALog.i(this.j, "received dcard intent: " + intent);
        if (!Intrinsics.areEqual(intent.LIZ(), getEventType())) {
            ALog.d(this.j, "event type not match, ignore.");
            return;
        }
        try {
            if (intent instanceof C1011330cJc) {
                LJLIL((C1011330cJc) intent);
                return;
            }
            if (intent instanceof DCardAsyncInsertIntent) {
                LJL((DCardAsyncInsertIntent) intent);
                return;
            }
            ALog.e(this.j, "can't handle dcard intent: " + intent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.dca3", "odcarint2", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e(this.j, "got error when handle intent. " + th);
        }
    }

    public final void LJL(final DCardAsyncInsertIntent dCardAsyncInsertIntent) {
        Object next;
        Integer num;
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle async insert intent, expPos: ");
        sb.append(dCardAsyncInsertIntent.LIZJ);
        ALog.i(str, StringBuilderCache.release(sb));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final int iLJJLIL = LJJLIL();
        final int i = dCardAsyncInsertIntent.LIZJ;
        final C1011150cJK c1011150cJKLIZ = C1011210cJQ.LIZ(dCardAsyncInsertIntent.LIZIZ);
        if (c1011150cJKLIZ == null) {
            return;
        }
        Iterator<T> it = c1011150cJKLIZ.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C1011190cJO) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1011200cJP c1011200cJP = (C1011200cJP) next;
        if (c1011200cJP != null && (num = C1011540cJx.LIZ.get(getEventType())) != null) {
            ((C1011190cJO) c1011200cJP).LIZJ.LIZIZ.LIZJ = Integer.valueOf(num.intValue());
        }
        String aid = dCardAsyncInsertIntent.LIZIZ.getAid();
        if (aid != null) {
            this.q.put(aid, dCardAsyncInsertIntent.LJI);
        }
        C1011470cJq c1011470cJq = c1011150cJKLIZ.LIZ;
        LifeServiceCardLinkType lifeServiceCardLinkType = dCardAsyncInsertIntent.LJI;
        c1011470cJq.getClass();
        Intrinsics.checkNotNullParameter(lifeServiceCardLinkType, "<set-?>");
        c1011470cJq.LIZJ = lifeServiceCardLinkType;
        c1011150cJKLIZ.LIZ.LIZLLL = getEventType();
        LifeServiceCardStatus lifeServiceCardStatus = LifeServiceCardStatus.START_PROCESS;
        C1011470cJq c1011470cJq2 = c1011150cJKLIZ.LIZ;
        C1011780cKL.LIZ(lifeServiceCardStatus, c1011470cJq2.LIZIZ, c1011470cJq2.LIZLLL, c1011470cJq2.LIZJ, null);
        HashMap<String, C1011510cJu> map = this.f11687m;
        String aid2 = dCardAsyncInsertIntent.LIZIZ.getAid();
        String str2 = "";
        if (aid2 == null) {
            aid2 = "";
        }
        final C1011510cJu c1011510cJu = map.get(aid2);
        C1011510cJu c1011510cJu2 = new C1011510cJu(dCardAsyncInsertIntent.LIZIZ, new C1011530cJw(DCardInsertState.LOADING, i, null), new C1007450cDM(DCardExposureState.NOT_EXPOSED));
        HashMap<String, C1011510cJu> map2 = this.f11687m;
        String aid3 = dCardAsyncInsertIntent.LIZIZ.getAid();
        if (aid3 != null) {
            str2 = aid3;
        }
        map2.put(str2, c1011510cJu2);
        final Aweme aweme = dCardAsyncInsertIntent.LIZLLL;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (aweme != null) {
            DCardAsyncInsertIntent.FallbackPolicy fallbackPolicy = DCardAsyncInsertIntent.FallbackPolicy.INSERT_FALLBACK_IMMEDIATELY;
        }
        final int i2 = this.o;
        ThreadUtils.LIZIZ(new Runnable(jCurrentTimeMillis, i, iLJJLIL, c1011510cJu, dCardAsyncInsertIntent, c1011150cJKLIZ, i2, aweme, objectRef) { // from class: com.ss.android.ugc.aweme.poi.dcard.DCardFeedComponent$handleAsyncInsertIntent$4
            public CallbackRunnable _d_p;
            public final /* synthetic */ int b;
            public final /* synthetic */ C1011510cJu c;
            public final /* synthetic */ DCardAsyncInsertIntent d;
            public final /* synthetic */ C1011150cJK e;
            public final /* synthetic */ int f;
            public final /* synthetic */ Aweme g;
            public final /* synthetic */ Ref.ObjectRef<Integer> h;

            {
                this.b = i;
                this.c = c1011510cJu;
                this.d = dCardAsyncInsertIntent;
                this.e = c1011150cJKLIZ;
                this.f = i2;
                this.g = aweme;
                this.h = objectRef;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DCardExposureState dCardExposureState;
                final String aid4;
                C1011550cJy next2;
                String str3;
                PoiDcardControlStruct poiDcardControlStruct;
                List<FreqControlRulesStruct> list;
                C1007450cDM c1007450cDM;
                final C1010520cIJ c1010520cIJ = new C1010520cIJ(!Intrinsics.areEqual(this.a.getEventType(), this.a.getEventType()), this.b, this.a.LJJLIL());
                final ALambdaS142S0400000_23 aLambdaS142S0400000_23 = new ALambdaS142S0400000_23(this.a, c1010520cIJ, this.d, this.e, 13);
                final ALambdaS142S0400000_23 aLambdaS142S0400000_232 = new ALambdaS142S0400000_23(this.a, this.e, c1010520cIJ, this.d, 12);
                C1011510cJu c1011510cJu3 = this.c;
                if (c1011510cJu3 != null && (c1007450cDM = c1011510cJu3.LIZJ) != null) {
                    dCardExposureState = c1007450cDM.LIZ;
                } else {
                    dCardExposureState = null;
                }
                if (dCardExposureState != DCardExposureState.EXPOSED) {
                    PoiDcardStruct poiDcardStruct = this.d.LIZIZ.poiDcardStruct;
                    if (poiDcardStruct != null && (poiDcardControlStruct = poiDcardStruct.controlStruct) != null && (list = poiDcardControlStruct.freqControlRules) != null && (!list.isEmpty())) {
                        DCardFeedComponent dCardFeedComponent = this.a;
                        Keva keva = DCardFreqControlManager.LIZ;
                        DCardFreqControlManager.LIZJ(dCardFeedComponent.getEventType(), list);
                    }
                    C1011900cKX c1011900cKX = new C1011900cKX();
                    PoiDcardStruct poiDcardStruct2 = this.d.LIZIZ.poiDcardStruct;
                    if (poiDcardStruct2 == null || (str3 = poiDcardStruct2.scene) == null) {
                        str3 = "";
                    }
                    c1011900cKX.LIZ = str3;
                    Keva keva2 = DCardFreqControlManager.LIZ;
                    if (DCardFreqControlManager.LIZ(this.a.getEventType(), c1011900cKX, true, CollectionsKt__CollectionsKt.emptyList()).LIZ) {
                        c1010520cIJ.LJ = "client_control";
                        aLambdaS142S0400000_23.invoke();
                        return;
                    }
                } else {
                    ALog.i(this.a.j, "skip test freq control cause already exposed.");
                }
                C1011500cJt c1011500cJt = C1011500cJt.LIZ;
                final String eventType = this.a.a.getFeedParamP().getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                FragmentActivity activity = this.a.LJJLIIJ();
                final C1011150cJK config = this.e;
                final DCardFeedComponent dCardFeedComponent2 = this.a;
                final int i3 = this.b;
                final int i4 = this.f;
                final Aweme aweme2 = this.g;
                final DCardAsyncInsertIntent dCardAsyncInsertIntent2 = this.d;
                final Ref.ObjectRef<Integer> objectRef2 = this.h;
                final InterfaceC1011620cK5 interfaceC1011620cK5 = new InterfaceC1011620cK5() { // from class: X.0cJs
                    /* JADX WARN: Type inference failed for: r0v38, types: [T, java.lang.Integer] */
                    @Override // X.InterfaceC1011620cK5
                    public final void LIZ(String str4, boolean z) {
                        int i5;
                        int i6;
                        String aid5;
                        String str5;
                        String aid6;
                        String str6;
                        C1007450cDM c1007450cDM2;
                        int iLJJLIL2 = dCardFeedComponent2.LJJLIL();
                        DCardFeedComponent dCardFeedComponent3 = dCardFeedComponent2;
                        if (dCardFeedComponent3.l != 0) {
                            i5 = 1;
                        } else {
                            i5 = 0;
                        }
                        if (dCardFeedComponent3.a.feedViewPagerContext().LJIIJ()) {
                            i6 = i3;
                        } else {
                            i6 = iLJJLIL2 + 1 + i5;
                        }
                        int iMax = Math.max(i6, i3);
                        C1010520cIJ c1010520cIJ2 = c1010520cIJ;
                        c1010520cIJ2.LIZLLL = iLJJLIL2;
                        c1010520cIJ2.LIZJ = iMax;
                        if (!z) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("preload_failed, ");
                            sb2.append(str4);
                            String strRelease = StringBuilderCache.release(sb2);
                            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                            c1010520cIJ2.LJ = strRelease;
                            aLambdaS142S0400000_23.invoke();
                            return;
                        }
                        int i7 = i4;
                        DCardFeedComponent dCardFeedComponent4 = dCardFeedComponent2;
                        if (i7 != dCardFeedComponent4.o) {
                            c1010520cIJ2.LJ = "feeds_refreshed";
                            aLambdaS142S0400000_23.invoke();
                            return;
                        }
                        HashMap<String, C1011510cJu> map3 = dCardFeedComponent4.f11687m;
                        Aweme aweme3 = aweme2;
                        DCardExposureState dCardExposureState2 = null;
                        if (aweme3 != null) {
                            aid5 = aweme3.getAid();
                        } else {
                            aid5 = null;
                        }
                        String str7 = "";
                        if (aid5 == null) {
                            aid5 = "";
                        }
                        C1011510cJu c1011510cJu4 = map3.get(aid5);
                        if (c1011510cJu4 != null && (c1007450cDM2 = c1011510cJu4.LIZJ) != null) {
                            dCardExposureState2 = c1007450cDM2.LIZ;
                        }
                        if (dCardExposureState2 == DCardExposureState.EXPOSED) {
                            C1010520cIJ c1010520cIJ3 = c1010520cIJ;
                            c1010520cIJ3.getClass();
                            c1010520cIJ3.LJ = "fallback_aweme_shown";
                            aLambdaS142S0400000_23.invoke();
                            return;
                        }
                        if (!dCardAsyncInsertIntent2.LJ.invoke(c1010520cIJ).booleanValue()) {
                            aLambdaS142S0400000_23.invoke();
                            return;
                        }
                        Integer num2 = objectRef2.element;
                        if (num2 != null && num2.intValue() != -1) {
                            Ref.ObjectRef<Integer> objectRef3 = objectRef2;
                            IFeedDataContext iFeedDataContextFeedDataContext = dCardFeedComponent2.a.feedDataContext();
                            Aweme aweme4 = aweme2;
                            if (aweme4 == null || (aid6 = aweme4.getAid()) == null) {
                                aid6 = "";
                            }
                            objectRef3.element = Integer.valueOf(iFeedDataContextFeedDataContext.getAwemePosition(aid6));
                            Integer num3 = objectRef2.element;
                            if (num3 != null && num3.intValue() == iMax) {
                                String str8 = dCardFeedComponent2.j;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("replace fallback aweme with dcard aweme at ");
                                sb3.append(iMax);
                                ALog.i(str8, StringBuilderCache.release(sb3));
                                ReplaceResult replaceResultInvoke = dCardFeedComponent2.s.invoke(dCardAsyncInsertIntent2.LIZIZ, Integer.valueOf(iMax));
                                if (replaceResultInvoke != null && replaceResultInvoke.LIZ != 0) {
                                    C1010520cIJ c1010520cIJ4 = c1010520cIJ;
                                    if (replaceResultInvoke != null && (str6 = replaceResultInvoke.LIZIZ) != null) {
                                        str7 = str6;
                                    }
                                    c1010520cIJ4.getClass();
                                    c1010520cIJ4.LJ = str7;
                                    aLambdaS142S0400000_23.invoke();
                                    return;
                                }
                                aLambdaS142S0400000_232.invoke();
                                return;
                            }
                            String str9 = dCardFeedComponent2.j;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("fallback insert pos: ");
                            sb4.append(objectRef2.element);
                            sb4.append(", real insert pos ");
                            sb4.append(iMax);
                            ALog.e(str9, StringBuilderCache.release(sb4));
                            C1010520cIJ c1010520cIJ5 = c1010520cIJ;
                            c1010520cIJ5.getClass();
                            c1010520cIJ5.LJ = "fallback aweme pos not match dcard aweme pos";
                            aLambdaS142S0400000_23.invoke();
                            return;
                        }
                        InsertResult insertResultInvoke = dCardFeedComponent2.r.invoke(dCardAsyncInsertIntent2.LIZIZ, Integer.valueOf(iMax));
                        if (insertResultInvoke != null && insertResultInvoke.getStatusCode() != 0) {
                            C1010520cIJ c1010520cIJ6 = c1010520cIJ;
                            if (insertResultInvoke != null && (str5 = insertResultInvoke.LIZIZ) != null) {
                                str7 = str5;
                            }
                            c1010520cIJ6.getClass();
                            c1010520cIJ6.LJ = str7;
                            aLambdaS142S0400000_23.invoke();
                            return;
                        }
                        aLambdaS142S0400000_232.invoke();
                    }
                };
                synchronized (c1011500cJt) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(config, "config");
                    CopyOnWriteArrayList<C1011550cJy> copyOnWriteArrayList = C1011500cJt.LIZIZ.get(eventType);
                    if (copyOnWriteArrayList == null) {
                        return;
                    }
                    if (copyOnWriteArrayList.size() >= 3) {
                        ALog.w("DCardPreloadManager", "remove preload record, because over max preload items.");
                        ((C1011550cJy) CollectionsKt__MutableCollectionsKt.removeLast(copyOnWriteArrayList)).LIZIZ.LIZ();
                    }
                    Aweme aweme3 = config.LIZ.LIZIZ;
                    if (aweme3 != null) {
                        aid4 = aweme3.getAid();
                    } else {
                        aid4 = null;
                    }
                    if (aid4 != null && aid4.length() != 0) {
                        Iterator<C1011550cJy> it2 = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                if (Intrinsics.areEqual(next2.LIZ, aid4)) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        if (next2 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("found a record with same preload key: ");
                            sb2.append(aid4);
                            sb2.append(", return true");
                            ALog.w("DCardPreloadManager", StringBuilderCache.release(sb2));
                            interfaceC1011620cK5.LIZ(null, true);
                            return;
                        }
                        if (config.LIZIZ.size() != 1) {
                            interfaceC1011620cK5.LIZ(null, false);
                            return;
                        }
                        C1011200cJP c1011200cJP2 = (C1011200cJP) CollectionsKt___CollectionsKt.firstOrNull((List) config.LIZIZ);
                        if (!(c1011200cJP2 instanceof C1011190cJO)) {
                            interfaceC1011620cK5.LIZ(null, false);
                            return;
                        }
                        C1011190cJO c1011190cJO = (C1011190cJO) c1011200cJP2;
                        C1011460cJp c1011460cJp = new C1011460cJp();
                        c1011460cJp.LIZIZ = new Function3<DCardLynxLayer.LoadStatus, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.poi.dcard.DCardPreloadManager$preloadDCard$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
                            @Override // kotlin.jvm.functions.Function3
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer.LoadStatus r8, java.lang.String r9, java.lang.String r10) {
                                /*
                                    r7 = this;
                                    com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer$LoadStatus r8 = (com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer.LoadStatus) r8
                                    java.lang.String r9 = (java.lang.String) r9
                                    java.lang.String r10 = (java.lang.String) r10
                                    java.lang.String r0 = "loadStatus"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                                    boolean r0 = r8.isSucceed()
                                    java.lang.String r5 = "DCardPreloadManager"
                                    if (r0 == 0) goto L67
                                    com.ss.android.ugc.aweme.poi.service.LifeServiceCardStatus r3 = com.ss.android.ugc.aweme.poi.service.LifeServiceCardStatus.LOAD_SUCCESS
                                    X.0cJK r0 = r2
                                    X.0cJq r0 = r0.LIZ
                                    com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.LIZIZ
                                    java.lang.String r1 = r0.LIZLLL
                                    com.ss.android.ugc.aweme.poi.service.LifeServiceCardLinkType r0 = r0.LIZJ
                                    r6 = 0
                                    X.C1011780cKL.LIZ(r3, r2, r1, r0, r6)
                                    java.lang.String r0 = "preload result is succeed"
                                    com.ss.android.agilelogger.ALog.i(r5, r0)
                                    X.0cJt r0 = X.C1011500cJt.LIZ
                                    java.lang.String r1 = r3
                                    java.lang.String r4 = r4
                                    java.util.Map<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<X.0cJy>> r0 = X.C1011500cJt.LIZIZ
                                    java.lang.Object r3 = r0.get(r1)
                                    java.util.concurrent.CopyOnWriteArrayList r3 = (java.util.concurrent.CopyOnWriteArrayList) r3
                                    if (r3 == 0) goto L56
                                    java.util.HashMap<java.lang.String, com.ss.android.ugc.aweme.poi.dcard.DCard> r0 = X.C1011500cJt.LIZJ
                                    java.lang.Object r2 = r0.remove(r4)
                                    com.ss.android.ugc.aweme.poi.dcard.DCard r2 = (com.ss.android.ugc.aweme.poi.dcard.DCard) r2
                                    if (r2 == 0) goto L61
                                    com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer r0 = X.C1012160cKx.LIZ(r2)
                                    if (r0 == 0) goto L5f
                                    com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer$LoadStatus r1 = r0.LJI
                                L4a:
                                    com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer$LoadStatus r0 = com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer.LoadStatus.LOAD_SUCCEED
                                    if (r1 != r0) goto L61
                                    X.0cJy r0 = new X.0cJy
                                    r0.<init>(r4, r2)
                                    r3.add(r0)
                                L56:
                                    X.0cK5 r1 = r5
                                    r0 = 1
                                    r1.LIZ(r6, r0)
                                L5c:
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    return r0
                                L5f:
                                    r1 = r6
                                    goto L4a
                                L61:
                                    java.lang.String r0 = "expect dcard load succeed, but load status maybe wrong. Can't add preload record."
                                    com.ss.android.agilelogger.ALog.e(r5, r0)
                                    goto L56
                                L67:
                                    boolean r0 = r8.isFailed()
                                    if (r0 == 0) goto L5c
                                    java.lang.String r0 = "preload result is failed"
                                    com.ss.android.agilelogger.ALog.i(r5, r0)
                                    X.0cK5 r1 = r5
                                    r0 = 0
                                    r1.LIZ(r10, r0)
                                    goto L5c
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.dcard.DCardPreloadManager$preloadDCard$1$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                            }
                        };
                        c1011190cJO.getClass();
                        c1011190cJO.LIZLLL = c1011460cJp;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("start preload dcard, preloadKey: ");
                        sb3.append(aid4);
                        sb3.append('.');
                        ALog.i("DCardPreloadManager", StringBuilderCache.release(sb3));
                        C1011500cJt.LIZJ.put(aid4, DCardFactory.LIZ(activity, config));
                        return;
                    }
                    interfaceC1011620cK5.LIZ("invalid preload key", false);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            return;
        }
        C1011510cJu c1011510cJu = this.f11687m.get(currentAweme.getAid());
        if (c1011510cJu != null) {
            C1007450cDM c1007450cDM = c1011510cJu.LIZJ;
            DCardExposureState dCardExposureState = DCardExposureState.EXPOSED;
            c1007450cDM.getClass();
            Intrinsics.checkNotNullParameter(dCardExposureState, "<set-?>");
            c1007450cDM.LIZ = dCardExposureState;
            if (c1011510cJu.LIZIZ.LIZIZ) {
                String str = this.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on dcard fallback vh selected. ");
                sb.append(i);
                ALog.i(str, StringBuilderCache.release(sb));
                getContext();
                HashMap<String, Runnable> map = this.p;
                ThreadUtils.LIZ((Runnable) TypeIntrinsics.asMutableMap(map).remove(currentAweme.getAid()));
                return;
            }
            if (currentViewHolder instanceof DCardVH) {
                String str2 = this.j;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("on dcard vh selected. ");
                sb2.append(i);
                ALog.i(str2, StringBuilderCache.release(sb2));
                HashMap<String, Runnable> map2 = this.p;
                ThreadUtils.LIZ((Runnable) TypeIntrinsics.asMutableMap(map2).remove(currentAweme.getAid()));
                String str3 = null;
                C1011780cKL.LIZ(LifeServiceCardStatus.SHOW_CARD, currentAweme, getEventType(), this.q.get(currentAweme.getAid()), null);
                PoiDcardStruct poiDcardStruct = c1011510cJu.LIZ.poiDcardStruct;
                if (poiDcardStruct != null) {
                    str3 = poiDcardStruct.scene;
                }
                if (!Intrinsics.areEqual(str3, "poi_collect_card")) {
                    return;
                }
                EventBusWrapper.post(new Object() { // from class: X.0cK7
                });
                return;
            }
            String str4 = this.j;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("found a dcard stats but vh is not dcard vh! pos: ");
            sb3.append(i);
            sb3.append(", stats: ");
            sb3.append(c1011510cJu);
            ALog.e(str4, StringBuilderCache.release(sb3));
            return;
        }
        if (!(currentViewHolder instanceof DCardVH)) {
            return;
        }
        String str5 = this.j;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("found a dcard vh but no related stats! pos: ");
        sb4.append(i);
        ALog.e(str5, StringBuilderCache.release(sb4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0096, code lost:
    
        if (r5.showing == true) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c0, code lost:
    
        if (r1 == com.ss.android.ugc.aweme.poi.service.DCardExposureState.EXPOSED) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019a A[LOOP:4: B:88:0x0194->B:90:0x019a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIL(X.C1011330cJc r21) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.dcard.DCardFeedComponent.LJLIL(X.0cJc):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle load more, list size: ");
        sb.append(list.size());
        sb.append(", feeds size: ");
        sb.append(this.a.feedDataContext().getItemCount());
        ALog.i(str, StringBuilderCache.release(sb));
        LJLJJLL(2, list);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle refresh, list size: ");
        sb.append(list.size());
        sb.append(", feeds size: ");
        sb.append(this.a.feedDataContext().getItemCount());
        ALog.i(str, StringBuilderCache.release(sb));
        this.o++;
        this.f11687m.clear();
        Collection<Runnable> collectionValues = this.p.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ThreadUtils.LIZ((Runnable) it.next());
        }
        this.p.clear();
        this.n.clear();
        LJLJJLL(1, list);
    }

    public final void LJLJJLL(final int i, List<? extends Aweme> list) {
        int i2;
        boolean z;
        PoiDcardControlStruct poiDcardControlStruct;
        if (Intrinsics.areEqual(getEventType(), "homepage_follow") || Intrinsics.areEqual(getEventType(), "homepage_hot") || Intrinsics.areEqual(getEventType(), "homepage_fresh")) {
            Iterator<T> it = list.iterator();
            while (true) {
                String str = "";
                String str2 = null;
                i2 = 0;
                if (!it.hasNext()) {
                    break;
                }
                Aweme aweme = (Aweme) it.next();
                boolean z2 = !CollectionsKt___CollectionsKt.contains(this.n, aweme.getAid());
                if (aweme.getAwemeType() == 140) {
                    z = true;
                } else {
                    z = false;
                }
                if (z2 && z) {
                    C1011360cJf c1011360cJf = new C1011360cJf();
                    c1011360cJf.LIZ = "receive_aweme_type";
                    PoiDcardStruct poiDcardStruct = aweme.poiDcardStruct;
                    if (poiDcardStruct != null) {
                        str2 = poiDcardStruct.scene;
                    }
                    c1011360cJf.LIZJ = str2;
                    c1011360cJf.LIZIZ = Integer.valueOf(aweme.getAwemeType());
                    c1011360cJf.LIZLLL = Integer.valueOf(aweme.getAwemeType());
                    C1011780cKL.LIZIZ(c1011360cJf);
                    ArrayList<String> arrayList = this.n;
                    String aid = aweme.getAid();
                    if (aid != null) {
                        str = aid;
                    }
                    arrayList.add(str);
                }
                PoiDcardStruct poiDcardStruct2 = aweme.poiDcardStruct;
                if (poiDcardStruct2 != null && (poiDcardControlStruct = poiDcardStruct2.controlStruct) != null && Intrinsics.areEqual(poiDcardControlStruct.pageId, "homepage_nearby")) {
                    poiDcardControlStruct.pageId = "homepage_fresh";
                }
            }
            final HashMap map = new HashMap();
            final ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme2 = (Aweme) obj;
                if (aweme2.getAwemeType() == 140) {
                    C1011510cJu c1011510cJu = this.f11687m.get(aweme2.getAid());
                    if (c1011510cJu == null) {
                        map.put(aweme2, Integer.valueOf(i2));
                        HashMap<String, C1011510cJu> map2 = this.f11687m;
                        String aid2 = aweme2.getAid();
                        if (aid2 == null) {
                            aid2 = "";
                        }
                        map2.put(aid2, new C1011510cJu(aweme2, new C1011530cJw(DCardInsertState.NOT_LOAD, -1, null), new C1007450cDM(DCardExposureState.NOT_EXPOSED)));
                    } else if (c1011510cJu.LIZIZ.LIZ == DCardInsertState.REJECT) {
                        arrayList2.add(aweme2);
                    } else {
                        String str3 = this.j;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("no need process ");
                        sb.append(aweme2.getAid());
                        ALog.d(str3, StringBuilderCache.release(sb));
                    }
                }
                i2 = i3;
            }
            ThreadUtils.LIZIZ(new Runnable(arrayList2, map, this, i) { // from class: com.ss.android.ugc.aweme.poi.dcard.DCardFeedComponent$processDCardIfNeed$3
                public CallbackRunnable _d_p;
                public final /* synthetic */ ArrayList<Aweme> a;
                public final /* synthetic */ HashMap<Aweme, Integer> b;
                public final /* synthetic */ DCardFeedComponent c;

                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList<Aweme> arrayList3 = this.a;
                    DCardFeedComponent dCardFeedComponent = this.c;
                    Iterator<Aweme> it2 = arrayList3.iterator();
                    while (true) {
                        String str4 = "";
                        if (!it2.hasNext()) {
                            break;
                        }
                        Aweme next = it2.next();
                        Function1<String, C083V> function1 = dCardFeedComponent.f11688t;
                        String aid3 = next.getAid();
                        if (aid3 != null) {
                            str4 = aid3;
                        }
                        function1.invoke(str4);
                    }
                    this.a.clear();
                    Set<Map.Entry<Aweme, Integer>> setEntrySet = this.b.entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    DCardFeedComponent dCardFeedComponent2 = this.c;
                    Iterator<T> it3 = setEntrySet.iterator();
                    while (it3.hasNext()) {
                        Map.Entry entry = (Map.Entry) it3.next();
                        Object key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                        Aweme aweme3 = (Aweme) key;
                        Object value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                        int iIntValue = ((Number) value).intValue();
                        List<IPoiDCardFeedsInterceptor> value2 = DCardFeedComponent.w.getValue();
                        if (!(value2 instanceof Collection) || !value2.isEmpty()) {
                            for (IPoiDCardFeedsInterceptor iPoiDCardFeedsInterceptor : value2) {
                                boolean zLIZ = iPoiDCardFeedsInterceptor.LIZ(iIntValue, aweme3, dCardFeedComponent2.a, dCardFeedComponent2.getEventType());
                                String str5 = dCardFeedComponent2.j;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("feeds interceptor: ");
                                sb2.append(iPoiDCardFeedsInterceptor);
                                sb2.append(", result: ");
                                sb2.append(zLIZ);
                                ALog.i(str5, StringBuilderCache.release(sb2));
                                if (zLIZ) {
                                    ALog.i(dCardFeedComponent2.j, "feeds interceptor intercepted.");
                                    break;
                                }
                            }
                        }
                        PoiDcardStruct poiDcardStruct3 = aweme3.poiDcardStruct;
                        if (poiDcardStruct3 != null) {
                            if (poiDcardStruct3.controlStruct != null) {
                                Function1<String, C083V> function12 = dCardFeedComponent2.f11688t;
                                String aid4 = aweme3.getAid();
                                if (aid4 == null) {
                                    aid4 = "";
                                }
                                function12.invoke(aid4);
                                dCardFeedComponent2.LJLIL(new C1011330cJc(aweme3));
                            } else if (poiDcardStruct3 != null) {
                                Function1<String, C083V> function13 = dCardFeedComponent2.f11688t;
                                String aid5 = aweme3.getAid();
                                if (aid5 == null) {
                                    aid5 = "";
                                }
                                function13.invoke(aid5);
                                dCardFeedComponent2.LJL(new DCardAsyncInsertIntent(dCardFeedComponent2.getEventType(), aweme3, iIntValue, (Aweme) null, DCardAsyncInsertIntent.FallbackPolicy.INSERT_FALLBACK_IMMEDIATELY, AFLambdaS381S0000000_23.get$arr$(248)));
                            }
                        }
                        ALog.e(dCardFeedComponent2.j, "a dcard aweme should be process but no valid poi dcard struct, or no interceptor can handle.");
                    }
                }
            });
        }
    }
}
