package com.ss.android.ugc.aweme.xsearch.stacklist;

import X.C0XNL;
import X.C0Y11;
import X.C0YD0;
import X.C0YSS;
import X.C1220080hkJ;
import X.C2291071EfG;
import X.C617840O5b;
import X.C876030YIc;
import X.C885140YhB;
import X.C885260YhN;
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
import com.ss.android.ugc.aweme.xsearch.stacklist.ILynxSearchStack;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchStackForLynx extends FrameLayout implements ILynxSearchStack, InterfaceC889180Ynh {
    public final Lazy a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final C885140YhB e;
    public ReadableMap f;

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        return this.e.q;
    }

    public final JSONObject getCustomInfo() {
        return C2291071EfG.LIZIZ("search-stack", null);
    }

    private final SearchStackSubHolder getSubHolder() {
        InterfaceC873500Y8j interfaceC873500Y8jRQ = this.e.RQ();
        if (interfaceC873500Y8jRQ instanceof SearchStackSubHolder) {
            return (SearchStackSubHolder) interfaceC873500Y8jRQ;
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

    private final C885260YhN getHolderWrapper() {
        InterfaceC873500Y8j interfaceC873500Y8jRQ = this.e.RQ();
        if (!(interfaceC873500Y8jRQ instanceof SearchStackSubHolder)) {
            return null;
        }
        SearchMultiVideoSubHolder searchMultiVideoSubHolderLJIJ = ((SearchMultiVideoAladdinCard) interfaceC873500Y8jRQ).LJIJ();
        if (!(searchMultiVideoSubHolderLJIJ instanceof C885260YhN)) {
            return null;
        }
        return (C885260YhN) searchMultiVideoSubHolderLJIJ;
    }

    public void setEventChangeListener(C617840O5b c617840O5b) {
        this.e.A2(c617840O5b);
    }

    public final void LIZIZ(boolean z) {
        SearchStackSubHolder subHolder = getSubHolder();
        if (subHolder != null) {
            subHolder.LJIJJ(z);
        }
    }

    public final void LIZLLL(boolean z) {
        SearchStackSubHolder subHolder = getSubHolder();
        if (subHolder != null) {
            subHolder.z = z;
        }
    }

    public final void setBounceView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        SearchStackSubHolder subHolder = getSubHolder();
        if (subHolder != null) {
            subHolder.LJJ(view);
        }
    }

    public final void LIZJ(ReadableMap readableMap) {
        if (!(readableMap instanceof JavaOnlyMap)) {
            return;
        }
        this.d = true;
        SearchStackSubHolder subHolder = getSubHolder();
        if (subHolder != null) {
            LJI((JavaOnlyMap) readableMap, ILynxSearchStack.HorizontalStyle.class, new ALambdaS905S0100000_21(subHolder, 256));
        }
    }

    public final void LJFF(ReadableMap readableMap) {
        C885260YhN holderWrapper = getHolderWrapper();
        if (holderWrapper != null && (readableMap instanceof JavaOnlyMap)) {
            LJI((JavaOnlyMap) readableMap, ILynxSearchStack.ScrollAnchorInfo.class, new ALambdaS905S0100000_21(holderWrapper, 257));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.stacklist.SearchStackForLynx", "com_ss_android_ugc_aweme_xsearch_stacklist_SearchStackForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
            C885140YhB c885140YhB = this.e;
            c885140YhB.setRank(i2);
            c885140YhB.LJJJIL().LJIIZILJ = i2;
            c885140YhB.u2();
            this.c = true;
            c0yd0LIZIZ.LJ = new WeakReference<>(this);
        }
        ReadableMap readableMap = this.f;
        if (readableMap != null) {
            LIZ(readableMap);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchStackForLynx(Context context) {
        InterfaceC872300Y3t interfaceC872300Y3t;
        a0 a0Var;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C0Y11 c0y11 = null;
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1002));
        C0YSS c0yssLIZ = C1220080hkJ.LIZ(this);
        int i = C885140YhB.f2627t;
        if (c0yssLIZ != null) {
            interfaceC872300Y3t = c0yssLIZ.LIZIZ;
            a0Var = c0yssLIZ.LIZ;
            c0y11 = c0yssLIZ.LIZJ;
        } else {
            interfaceC872300Y3t = null;
            a0Var = null;
        }
        C885140YhB c885140YhB = new C885140YhB(context, SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3256, this), interfaceC872300Y3t, a0Var, c0y11);
        this.e = c885140YhB;
        ItemMobParam.LJLIL.getClass();
        c885140YhB.LJJII(new ItemMobParam());
        addView(c885140YhB.itemView);
    }

    public final void LIZ(ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        this.f = readableMap;
        Disposable disposableLJJIJIIJI = Flowable.LJIL(readableMap).map(new AFunctionS454S0100000_21(new ALambdaS905S0100000_21(this, 254), 7)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).LJJIJIIJI(new AConsumerS108S0100000_21(new ALambdaS905S0100000_21(this, 255), 19), new AConsumerS108S0100000_21(AFLambdaS356S0000000_4.get$arr$(628), 19), new AActionS93S0101000_21(getDisposableList().size(), this, 4));
        List<Disposable> disposableList = getDisposableList();
        Intrinsics.checkNotNull(disposableLJJIJIIJI);
        disposableList.add(disposableLJJIJIIJI);
    }

    public final JavaOnlyMap LJ(JavaOnlyMap javaOnlyMap) {
        for (Map.Entry<String, Object> entry : javaOnlyMap.entrySet()) {
            if (entry.getValue() instanceof JavaOnlyMap) {
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyMap");
                JavaOnlyMap javaOnlyMap2 = (JavaOnlyMap) value;
                if (javaOnlyMap2.containsKey("__lynx_val__")) {
                    javaOnlyMap.put(entry.getKey(), javaOnlyMap2.get("__lynx_val__"));
                } else {
                    String key = entry.getKey();
                    LJ(javaOnlyMap2);
                    javaOnlyMap.put(key, javaOnlyMap2);
                }
            } else {
                javaOnlyMap.put(entry.getKey(), entry.getValue());
            }
        }
        return javaOnlyMap;
    }

    public final void LJII(int i, int i2) {
        SearchStackSubHolder subHolder = getSubHolder();
        if (subHolder != null) {
            subHolder.LJJIFFI(i, i2);
        }
    }

    public final <T> void LJI(JavaOnlyMap javaOnlyMap, Class<T> cls, Function1<? super T, Unit> function1) {
        Disposable disposableLJJIJIIJI = Flowable.LJIL(javaOnlyMap).map(new AFunctionS454S0100000_21(new ALambdaS494S0200000_21(this, (SearchStackForLynx) cls, 70), 7)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).LJJIJIIJI(new AConsumerS108S0100000_21(new ALambdaS893S0100000_9((Function1) function1, 1033), 19), new AConsumerS108S0100000_21(AFLambdaS356S0000000_4.get$arr$(629), 19), new AActionS93S0101000_21(getDisposableList().size(), this, 5));
        List<Disposable> disposableList = getDisposableList();
        Intrinsics.checkNotNull(disposableLJJIJIIJI);
        disposableList.add(disposableLJJIJIIJI);
    }
}
