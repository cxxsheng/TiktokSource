package com.ss.android.ugc.aweme;

import X.AbstractC1373880lkN;
import X.C1356390lIA;
import X.C1373930lkS;
import X.C700880RUl;
import X.C701010RUy;
import X.InterfaceC1392020mDd;
import X.InterfaceC1392410mEG;
import androidx.lifecycle.Lifecycle;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class DefaultBeautyEffectDataImpl implements InterfaceC1392020mDd {
    public final MutableStateContainer<C701010RUy> LIZ = new MutableStateContainer<>(new C701010RUy(0));
    public final List<Function1<Function0<Unit>, Boolean>> LIZIZ = new ArrayList();
    public Function1<? super Map<String, Boolean>, Unit> LIZJ;
    public Function1<? super List<? extends AbstractC1373880lkN<C700880RUl>>, Unit> LIZLLL;

    @Override // X.InterfaceC701000RUx
    public final List<Function1<Function0<Unit>, Boolean>> LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC701000RUx
    public final MutableStateContainer LJIIJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1392020mDd
    public final void LJII() {
        this.LIZ.LIZLLL(AFLambdaS387S0000000_29.get$arr$(23));
    }

    @Override // X.InterfaceC701000RUx
    public final void LJ(Function1<? super List<? extends AbstractC1373880lkN<C700880RUl>>, Unit> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        CKBeautyLog.LIZ("PreFetchBeautyData# registerSetBeautyObserver");
        this.LIZLLL = observer;
    }

    @Override // X.InterfaceC1392020mDd
    public final void LIZ(List<C700880RUl> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ.LIZLLL(new ALambdaS913S0100000_29(items, (List<? extends Pair<? extends EffectCategoryResponse, ? extends List<? extends FilterBean>>>) 60));
    }

    @Override // X.InterfaceC1392020mDd
    public final void LIZJ(List<C700880RUl> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ.LIZLLL(new ALambdaS913S0100000_29(items, (List<? extends Pair<? extends EffectCategoryResponse, ? extends List<? extends FilterBean>>>) 65));
    }

    @Override // X.InterfaceC1392020mDd
    public final void LJI(List<C700880RUl> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ.LIZLLL(new ALambdaS913S0100000_29(items, (List<? extends Pair<? extends EffectCategoryResponse, ? extends List<? extends FilterBean>>>) 63));
    }

    @Override // X.InterfaceC1392020mDd
    public final void LJFF(List<C700880RUl> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreFetchBeautyData-Step setBeautyItems, itemSize=");
        sb.append(items.size());
        CKBeautyLog.LIZ(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1373930lkS(items));
        Function1<? super List<? extends AbstractC1373880lkN<C700880RUl>>, Unit> function1 = this.LIZLLL;
        if (function1 != null) {
            function1.invoke(arrayList);
        }
        this.LIZ.LIZLLL(new ALambdaS913S0100000_29(items, (List<? extends Pair<? extends EffectCategoryResponse, ? extends List<? extends FilterBean>>>) 64));
    }

    @Override // X.InterfaceC1392020mDd
    public final void LIZIZ(List<C700880RUl> items, Function1<? super Map<String, Boolean>, Unit> callBack) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZJ = callBack;
        this.LIZ.LIZLLL(new ALambdaS913S0100000_29(items, (List<? extends Pair<? extends EffectCategoryResponse, ? extends List<? extends FilterBean>>>) 61));
    }

    @Override // X.InterfaceC1392020mDd
    public final void LIZLLL(List<C700880RUl> items, Function1<? super Map<String, Boolean>, Unit> callBack) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZJ = callBack;
        this.LIZ.LIZLLL(new ALambdaS913S0100000_29(items, (List<? extends Pair<? extends EffectCategoryResponse, ? extends List<? extends FilterBean>>>) 62));
    }

    @Override // X.InterfaceC1392020mDd
    public final void LJIIIZ(List<C700880RUl> sourceList, List<C700880RUl> replaceList) {
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        Intrinsics.checkNotNullParameter(replaceList, "replaceList");
        this.LIZ.LIZLLL(new ALambdaS502S0200000_29(sourceList, replaceList, (List<C700880RUl>) 8));
    }

    public final void LJIIJJI(CKBeautyEffectManager effectManager, LogicComponent lifeCycleOwner) {
        Intrinsics.checkNotNullParameter(effectManager, "effectManager");
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        effectManager.LJ.get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.DefaultBeautyEffectDataImpl$registerExclusionObserve$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1356390lIA) obj).LIZ;
            }
        }).observe(lifeCycleOwner, Lifecycle.State.STARTED, new Function1<Map<String, ? extends Boolean>, Unit>() { // from class: com.ss.android.ugc.aweme.DefaultBeautyEffectDataImpl$registerExclusionObserve$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Boolean> map) {
                Map<String, ? extends Boolean> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!it.isEmpty() && this.this$0.LIZJ != null) {
                    InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DefaultBeautyEffectDataImpl checkComposerNodeExclusionSync callback result: ");
                    sb.append(it);
                    CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                    Function1<? super Map<String, Boolean>, Unit> function1 = this.this$0.LIZJ;
                    if (function1 != null) {
                        function1.invoke(it);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
