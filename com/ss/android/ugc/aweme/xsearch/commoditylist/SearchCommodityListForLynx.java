package com.ss.android.ugc.aweme.xsearch.commoditylist;

import X.C0XNL;
import X.C0Y11;
import X.C0YD0;
import X.C0YSS;
import X.C1220080hkJ;
import X.C2291071EfG;
import X.C617840O5b;
import X.C876030YIc;
import X.C881940Yc1;
import X.C881980Yc5;
import X.C885100Yh7;
import X.C885120Yh9;
import X.InterfaceC872300Y3t;
import X.InterfaceC873500Y8j;
import X.InterfaceC873680Y9b;
import X.InterfaceC889180Ynh;
import Y.AActionS93S0101000_21;
import Y.AConsumerS108S0100000_21;
import Y.AFunctionS454S0100000_21;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import defpackage.v2;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchCommodityListForLynx extends FrameLayout implements InterfaceC889180Ynh {
    public final Lazy a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final C885100Yh7 e;
    public ReadableMap f;

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        return this.e.q;
    }

    public final JSONObject getCustomInfo() {
        return C2291071EfG.LIZIZ("search-commodity-list", null);
    }

    private final C881980Yc5 getSubHolder() {
        InterfaceC873500Y8j interfaceC873500Y8jRQ = this.e.RQ();
        if (interfaceC873500Y8jRQ instanceof C881980Yc5) {
            return (C881980Yc5) interfaceC873500Y8jRQ;
        }
        return null;
    }

    public final List<Disposable> getDisposableList() {
        return (List) this.a.getValue();
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        return this.e.q.LIZ();
    }

    private final C881940Yc1 getHolderWrapper() {
        InterfaceC873500Y8j interfaceC873500Y8jRQ = this.e.RQ();
        if (!(interfaceC873500Y8jRQ instanceof C881980Yc5)) {
            return null;
        }
        SearchMultiVideoSubHolder searchMultiVideoSubHolderLJIJ = ((SearchMultiVideoAladdinCard) interfaceC873500Y8jRQ).LJIJ();
        if (!(searchMultiVideoSubHolderLJIJ instanceof C881940Yc1)) {
            return null;
        }
        return (C881940Yc1) searchMultiVideoSubHolderLJIJ;
    }

    public final void LIZIZ() {
        C885120Yh9 c885120Yh9;
        C881980Yc5 subHolder = getSubHolder();
        if (subHolder != null && (c885120Yh9 = subHolder.n) != null) {
            c885120Yh9.LIZLLL = 0;
        }
        this.e.v2();
        this.e.t2(CollectionsKt__CollectionsKt.emptyList());
    }

    public void setEventChangeListener(C617840O5b c617840O5b) {
        this.e.A2(c617840O5b);
    }

    public final void LIZJ(ReadableMap readableMap) {
        if (!(readableMap instanceof JavaOnlyMap)) {
            return;
        }
        this.d = true;
        C881980Yc5 subHolder = getSubHolder();
        if (subHolder != null) {
            LJFF((JavaOnlyMap) readableMap, ILynxSearchCommodityList$HorizontalStyle.class, new ALambdaS905S0100000_21(subHolder, 229));
        }
    }

    public final void LJ(ReadableMap readableMap) {
        C881940Yc1 holderWrapper = getHolderWrapper();
        if (holderWrapper != null && (readableMap instanceof JavaOnlyMap)) {
            LJFF((JavaOnlyMap) readableMap, ILynxSearchCommodityList$ScrollAnchorInfo.class, new ALambdaS905S0100000_21(holderWrapper, 230));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.commoditylist.SearchCommodityListForLynx", "com_ss_android_ugc_aweme_xsearch_commoditylist_SearchCommodityListForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setSessionIdFromLynx(int i) {
        this.e.w2(i);
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        if (c0yd0LIZIZ != null) {
            int i2 = c0yd0LIZIZ.LJIIL;
            C885100Yh7 c885100Yh7 = this.e;
            c885100Yh7.setRank(i2);
            c885100Yh7.LJJJIL().LJIIZILJ = i2;
            c885100Yh7.u2();
            this.c = true;
            c0yd0LIZIZ.LJ = new WeakReference<>(this);
        }
        ReadableMap readableMap = this.f;
        if (readableMap != null) {
            LIZ(readableMap);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCommodityListForLynx(Context context) {
        InterfaceC872300Y3t interfaceC872300Y3t;
        a0 a0Var;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C0Y11 c0y11 = null;
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1000));
        C0YSS c0yssLIZ = C1220080hkJ.LIZ(this);
        int i = C885100Yh7.f2626t;
        if (c0yssLIZ != null) {
            interfaceC872300Y3t = c0yssLIZ.LIZIZ;
            a0Var = c0yssLIZ.LIZ;
            c0y11 = c0yssLIZ.LIZJ;
        } else {
            interfaceC872300Y3t = null;
            a0Var = null;
        }
        C885100Yh7 c885100Yh7 = new C885100Yh7(context, SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3256, this), interfaceC872300Y3t, a0Var, c0y11);
        this.e = c885100Yh7;
        ItemMobParam.LJLIL.getClass();
        c885100Yh7.LJJII(new ItemMobParam());
        addView(c885100Yh7.itemView);
    }

    public final void LIZ(ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        this.f = readableMap;
        Disposable disposableLJJIJIIJI = Flowable.LJIL(readableMap).map(new AFunctionS454S0100000_21(new ALambdaS905S0100000_21(this, 227), 4)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).LJJIJIIJI(new AConsumerS108S0100000_21(new ALambdaS905S0100000_21(this, 228), 16), new AConsumerS108S0100000_21(AFLambdaS356S0000000_4.get$arr$(621), 16), new AActionS93S0101000_21(getDisposableList().size(), this, 0));
        List<Disposable> disposableList = getDisposableList();
        Intrinsics.checkNotNull(disposableLJJIJIIJI);
        disposableList.add(disposableLJJIJIIJI);
    }

    public final JavaOnlyMap LIZLLL(JavaOnlyMap javaOnlyMap) {
        for (Map.Entry<String, Object> entry : javaOnlyMap.entrySet()) {
            if (entry.getValue() instanceof JavaOnlyMap) {
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyMap");
                JavaOnlyMap javaOnlyMap2 = (JavaOnlyMap) value;
                if (javaOnlyMap2.containsKey("__lynx_val__")) {
                    javaOnlyMap.put(entry.getKey(), javaOnlyMap2.get("__lynx_val__"));
                } else {
                    String key = entry.getKey();
                    LIZLLL(javaOnlyMap2);
                    javaOnlyMap.put(key, javaOnlyMap2);
                }
            } else {
                javaOnlyMap.put(entry.getKey(), entry.getValue());
            }
        }
        return javaOnlyMap;
    }

    public final <T> void LJFF(JavaOnlyMap javaOnlyMap, Class<T> cls, Function1<? super T, Unit> function1) {
        Disposable disposableLJJIJIIJI = Flowable.LJIL(javaOnlyMap).map(new AFunctionS454S0100000_21(new ALambdaS494S0200000_21(this, (SearchCommodityListForLynx) cls, 68), 4)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).LJJIJIIJI(new AConsumerS108S0100000_21(new ALambdaS893S0100000_9((Function1) function1, 1030), 16), new AConsumerS108S0100000_21(AFLambdaS356S0000000_4.get$arr$(622), 16), new AActionS93S0101000_21(getDisposableList().size(), this, 1));
        List<Disposable> disposableList = getDisposableList();
        Intrinsics.checkNotNull(disposableLJJIJIIJI);
        disposableList.add(disposableLJJIJIIJI);
    }
}
