package com.ss.android.ugc.aweme.xsearch.horizontallist;

import X.C0XNL;
import X.C0Y11;
import X.C0Y9X;
import X.C0YD0;
import X.C0YSS;
import X.C1220080hkJ;
import X.C168200dx;
import X.C2291071EfG;
import X.C617840O5b;
import X.C876030YIc;
import X.C882290Yca;
import X.C885090Yh6;
import X.C885120Yh9;
import X.C885200YhH;
import X.C885310YhS;
import X.InterfaceC872300Y3t;
import X.InterfaceC873500Y8j;
import X.InterfaceC873680Y9b;
import X.InterfaceC889180Ynh;
import Y.AActionS93S0101000_21;
import Y.AConsumerS108S0100000_21;
import Y.AFunctionS454S0100000_21;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.xsearch.abtest.HorizontalSyncBindDataAB;
import com.ss.android.ugc.aweme.xsearch.horizontallist.ILynxSearchHorizontal;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchHorizontalForLynx extends FrameLayout implements ILynxSearchHorizontal, InterfaceC889180Ynh {
    public final Lazy a;
    public boolean b;
    public boolean c;
    public boolean d;
    public ArrayList<C885200YhH> e;
    public final C885090Yh6 f;
    public ReadableMap g;
    public final Lazy h;

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        return this.f.q;
    }

    public final JSONObject getCustomInfo() {
        return C2291071EfG.LIZIZ("search-horizontal", null);
    }

    private final SearchHorizontalScrollMonitor getScrollMonitor() {
        return (SearchHorizontalScrollMonitor) this.h.getValue();
    }

    private final SearchHorizontalSubHolder getSubHolder() {
        InterfaceC873500Y8j interfaceC873500Y8jRQ = this.f.RQ();
        if (interfaceC873500Y8jRQ instanceof SearchHorizontalSubHolder) {
            return (SearchHorizontalSubHolder) interfaceC873500Y8jRQ;
        }
        return null;
    }

    public final List<Disposable> getDisposableList() {
        return (List) this.a.getValue();
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        return this.f.q.LIZ();
    }

    private final C885310YhS getHolderWrapper() {
        InterfaceC873500Y8j interfaceC873500Y8jRQ = this.f.RQ();
        if (!(interfaceC873500Y8jRQ instanceof SearchHorizontalSubHolder)) {
            return null;
        }
        SearchMultiVideoSubHolder searchMultiVideoSubHolderLJIJ = ((SearchMultiVideoAladdinCard) interfaceC873500Y8jRQ).LJIJ();
        if (!(searchMultiVideoSubHolderLJIJ instanceof C885310YhS)) {
            return null;
        }
        return (C885310YhS) searchMultiVideoSubHolderLJIJ;
    }

    public final void LJIIJJI() {
        ArrayList<C885200YhH> arrayList;
        if (!this.b || !this.d || !this.c || (arrayList = this.e) == null) {
            return;
        }
        this.e = null;
        this.f.t2(arrayList);
    }

    public final void LJ() {
        C885120Yh9 c885120Yh9;
        SearchHorizontalSubHolder subHolder = getSubHolder();
        if (subHolder != null && (c885120Yh9 = subHolder.n) != null) {
            c885120Yh9.LIZLLL = 0;
        }
        SearchHorizontalSubHolder subHolder2 = getSubHolder();
        if (subHolder2 != null) {
            subHolder2.j = 0;
        }
        this.f.v2();
        boolean z = C168200dx.LIZ;
        Runnable runnable = new Runnable() { // from class: X.0Yhh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.f.t2(CollectionsKt__CollectionsKt.emptyList());
            }
        };
        if (C168200dx.LIZ) {
            SearchTool.LJIILJJIL(runnable);
        } else {
            runnable.run();
        }
    }

    public void setEventChangeListener(C617840O5b c617840O5b) {
        this.f.A2(c617840O5b);
    }

    public final void LIZJ(String str) {
        C885310YhS holderWrapper = getHolderWrapper();
        if (holderWrapper != null) {
            holderWrapper.LJ(str);
        }
    }

    public final void LIZLLL(boolean z) {
        SearchHorizontalSubHolder subHolder = getSubHolder();
        if (subHolder != null) {
            subHolder.LJIJJ(z);
        }
    }

    public final void setBounceView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        SearchHorizontalSubHolder subHolder = getSubHolder();
        if (subHolder != null) {
            subHolder.LJJ(view);
        }
    }

    public final void LIZ(ReadableMap readableMap) {
        C885310YhS holderWrapper;
        if ((readableMap instanceof JavaOnlyMap) && (holderWrapper = getHolderWrapper()) != null) {
            LJIIIZ((JavaOnlyMap) readableMap, ILynxSearchHorizontal.ActiveArea.class, new ALambdaS905S0100000_21(holderWrapper, 235));
        }
    }

    public final void LIZIZ(String str) throws NumberFormatException {
        int i;
        C885310YhS holderWrapper = getHolderWrapper();
        if (holderWrapper != null) {
            if (str != null) {
                i = Integer.parseInt(str);
            } else {
                i = 0;
            }
            holderWrapper.LIZLLL(Integer.valueOf(i));
        }
    }

    public final void LJI(ReadableMap readableMap) {
        C885310YhS holderWrapper;
        if ((readableMap instanceof JavaOnlyMap) && (holderWrapper = getHolderWrapper()) != null) {
            LJIIIZ((JavaOnlyMap) readableMap, ILynxSearchHorizontal.HorizontalStyle.class, new ALambdaS905S0100000_21(holderWrapper, 238));
        }
    }

    public final void LJIIIIZZ(ReadableMap readableMap) {
        C885310YhS holderWrapper = getHolderWrapper();
        if (holderWrapper != null && (readableMap instanceof JavaOnlyMap)) {
            LJIIIZ((JavaOnlyMap) readableMap, ILynxSearchHorizontal.ScrollAnchorInfo.class, new ALambdaS905S0100000_21(holderWrapper, 239));
        }
    }

    public void setInitialScrollIndex(Integer num) {
        int iIntValue;
        SearchHorizontalSubHolder subHolder = getSubHolder();
        if (subHolder != null) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            subHolder.s = iIntValue;
        }
    }

    public void setNotScrollToInitialAfterAttach(Boolean bool) {
        if (bool != null) {
            bool.booleanValue();
            SearchHorizontalSubHolder subHolder = getSubHolder();
            if (subHolder != null) {
                subHolder.k = bool.booleanValue();
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.horizontallist.SearchHorizontalForLynx", "com_ss_android_ugc_aweme_xsearch_horizontallist_SearchHorizontalForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHorizontalForLynx(Context context) {
        InterfaceC872300Y3t interfaceC872300Y3t;
        a0 a0Var;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C0Y11 c0y11 = null;
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1001));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(context, 1064));
        C0YSS c0yssLIZ = C1220080hkJ.LIZ(this);
        int i = C885090Yh6.s;
        if (c0yssLIZ != null) {
            interfaceC872300Y3t = c0yssLIZ.LIZIZ;
            a0Var = c0yssLIZ.LIZ;
            c0y11 = c0yssLIZ.LIZJ;
        } else {
            interfaceC872300Y3t = null;
            a0Var = null;
        }
        C885090Yh6 c885090Yh6 = new C885090Yh6(context, SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3256, this), interfaceC872300Y3t, a0Var, c0y11);
        this.f = c885090Yh6;
        addView(c885090Yh6.itemView);
    }

    public final ArrayList<C885200YhH> LJFF(ReadableMap readableMap) {
        ArrayList<C885200YhH> arrayList = new ArrayList<>();
        ReadableMap map = readableMap.getMap("common_data");
        if (readableMap.hasKey("card_list")) {
            Iterator<Object> it = readableMap.getArray("card_list").toArrayList().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof JavaOnlyMap) {
                    JavaOnlyMap javaOnlyMap = (JavaOnlyMap) next;
                    LJII(javaOnlyMap);
                    C885200YhH c885200YhH = new C885200YhH((LynxSearchHorizontalCardData) GsonUtil.fromJson(GsonUtil.toJson(javaOnlyMap), LynxSearchHorizontalCardData.class));
                    c885200YhH.LIZIZ = map;
                    arrayList.add(c885200YhH);
                }
            }
        }
        this.d = true;
        this.e = arrayList;
        return arrayList;
    }

    public final JavaOnlyMap LJII(JavaOnlyMap javaOnlyMap) {
        for (Map.Entry<String, Object> entry : javaOnlyMap.entrySet()) {
            if (entry.getValue() instanceof JavaOnlyMap) {
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyMap");
                JavaOnlyMap javaOnlyMap2 = (JavaOnlyMap) value;
                if (javaOnlyMap2.containsKey("__lynx_val__")) {
                    javaOnlyMap.put(entry.getKey(), javaOnlyMap2.get("__lynx_val__"));
                } else {
                    String key = entry.getKey();
                    LJII(javaOnlyMap2);
                    javaOnlyMap.put(key, javaOnlyMap2);
                }
            } else {
                javaOnlyMap.put(entry.getKey(), entry.getValue());
            }
        }
        return javaOnlyMap;
    }

    public void setScrollMonitorTag(String str) {
        String str2;
        C0YD0 c0yd0;
        SearchHorizontalSubHolder subHolder = getSubHolder();
        if (subHolder != null) {
            SearchHorizontalScrollMonitor scrollMonitor = getScrollMonitor();
            RecyclerView recyclerView = subHolder.LJIIZILJ();
            C885120Yh9 c885120Yh9 = subHolder.n;
            Function0<Unit> function0Cl1 = null;
            if (c885120Yh9 != null && (c0yd0 = c885120Yh9.LIZ) != null) {
                str2 = c0yd0.LJIILL;
            } else {
                str2 = null;
            }
            scrollMonitor.getClass();
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            if (str != null && str.length() != 0) {
                Function0<Unit> function0 = scrollMonitor.LIZLLL;
                if (function0 != null) {
                    function0.invoke();
                }
                scrollMonitor.LIZLLL = null;
                SearchFluencyMonitor searchFluencyMonitor = (SearchFluencyMonitor) scrollMonitor.LIZJ.getValue();
                if (searchFluencyMonitor != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append('_');
                    sb.append(str2);
                    function0Cl1 = searchFluencyMonitor.cl1(recyclerView, StringBuilderCache.release(sb));
                }
                scrollMonitor.LIZLLL = function0Cl1;
                return;
            }
            Function0<Unit> function02 = scrollMonitor.LIZLLL;
            if (function02 != null) {
                function02.invoke();
            }
            scrollMonitor.LIZLLL = null;
        }
    }

    public void setSessionIdFromLynx(int i) {
        C0Y9X c0y9x;
        C885120Yh9 c885120Yh9;
        this.f.w2(i);
        SearchHorizontalSubHolder subHolder = getSubHolder();
        if (subHolder != null && (c885120Yh9 = subHolder.n) != null) {
            c885120Yh9.LIZLLL = 0;
        }
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        if (c0yd0LIZIZ != null) {
            int i2 = c0yd0LIZIZ.LJIIL;
            C885090Yh6 c885090Yh6 = this.f;
            c885090Yh6.setRank(i2);
            c885090Yh6.LJJJIL().LJIIZILJ = i2;
            c885090Yh6.u2();
            this.c = true;
            if (HorizontalSyncBindDataAB.LIZ()) {
                LJIIJJI();
            }
            c0yd0LIZIZ.LJ = new WeakReference<>(this);
            C885090Yh6 c885090Yh62 = this.f;
            ItemMobParam itemMobParam = c0yd0LIZIZ.LIZLLL;
            if (itemMobParam == null) {
                ItemMobParam.LJLIL.getClass();
                itemMobParam = new ItemMobParam();
            }
            c885090Yh62.LJJII(itemMobParam);
            ScrollStateObserver scrollStateObserverN2 = n2();
            if ((scrollStateObserverN2 instanceof SearchMultiVideoScrollObserver) && (c0y9x = (C0Y9X) scrollStateObserverN2) != null) {
                c0y9x.j = !C882290Yca.LIZJ(c0yd0LIZIZ);
            }
        }
    }

    public final void LJIIL(int i, int i2) {
        SearchHorizontalSubHolder subHolder = getSubHolder();
        if (subHolder != null) {
            subHolder.LJJIFFI(i, i2);
        }
    }

    public final <T> void LJIIIZ(JavaOnlyMap javaOnlyMap, Class<T> cls, Function1<? super T, Unit> function1) {
        Disposable disposableLJJIJIIJI = Flowable.LJIL(javaOnlyMap).map(new AFunctionS454S0100000_21(new ALambdaS494S0200000_21(this, (SearchHorizontalForLynx) cls, 69), 6)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).LJJIJIIJI(new AConsumerS108S0100000_21(new ALambdaS893S0100000_9((Function1) function1, 1031), 18), new AConsumerS108S0100000_21(AFLambdaS356S0000000_4.get$arr$(625), 18), new AActionS93S0101000_21(getDisposableList().size(), this, 2));
        List<Disposable> disposableList = getDisposableList();
        Intrinsics.checkNotNull(disposableLJJIJIIJI);
        disposableList.add(disposableLJJIJIIJI);
    }
}
