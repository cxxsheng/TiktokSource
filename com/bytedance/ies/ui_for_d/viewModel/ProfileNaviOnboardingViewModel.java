package com.bytedance.ies.ui_for_d.viewModel;

import X.C2186741AbN;
import X.C2187001Abn;
import X.C2317381Fgb;
import Y.AFunctionS474S0100000_42;
import Y.AOSubscribeS780S0100000_42;
import android.content.Context;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS143S0101000_46;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS57S0001000_46;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviOnboardingViewModel extends BaseJediViewModel<ProfileNaviOnboardingState> {
    public List<C2187001Abn> a;
    public int b = 1;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ProfileNaviOnboardingState(CollectionsKt__CollectionsKt.emptyList(), null, false, 0, -1);
    }

    public final void el1() {
        C2186741AbN c2186741AbN = C2186741AbN.LIZ;
        synchronized (c2186741AbN) {
            c2186741AbN.LIZ();
            C2186741AbN.LJ = null;
            C2186741AbN.LJFF = null;
        }
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(67));
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(68));
    }

    public final void fl1(int i) {
        setState(new ALambdaS57S0001000_46(i, 0));
    }

    public final void cl1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = C2317381Fgb.LIZ;
        C2317381Fgb.LJ(context);
        Observable observableCreate = Observable.create(new AOSubscribeS780S0100000_42(this, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableSwitchIfEmpty = observableCreate.switchIfEmpty(Observable.create(new ObservableOnSubscribe() { // from class: X.1Abe
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<List<Effect>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C2187421AcT c2187421AcT = C2187341AcL.LIZIZ;
                C2187341AcL.LIZIZ(C2317381Fgb.LIZIZ, "creation", new IFetchCategoryEffectListener() { // from class: X.0G2m
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        String string;
                        ObservableEmitter<List<Effect>> observableEmitter = it;
                        if (exceptionResult == null || (string = exceptionResult.toString()) == null) {
                            string = "";
                        }
                        observableEmitter.onError(new Exception(string));
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(CategoryPageModel categoryPageModel) {
                        CategoryEffectModel categoryEffects;
                        CategoryPageModel categoryPageModel2 = categoryPageModel;
                        if (categoryPageModel2 != null && (categoryEffects = categoryPageModel2.getCategoryEffects()) != null) {
                            it.onNext(categoryEffects.getEffects());
                        }
                        it.onComplete();
                    }
                });
            }
        }).flatMap(new AFunctionS474S0100000_42(new ALambdaS515S0200000_42(this, context, 16), 7)));
        Intrinsics.checkNotNullExpressionValue(observableSwitchIfEmpty, "switchIfEmpty(...)");
        execute(observableSwitchIfEmpty, new ALambdaS982S0100000_46(this, 53));
    }

    public final List<C2187001Abn> dl1(List<C2187001Abn> list) {
        int i;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C2187001Abn c2187001Abn = (C2187001Abn) next;
            if (Intrinsics.areEqual(c2187001Abn.LJFF(), Boolean.TRUE) && c2187001Abn.LIZJ() == this.b) {
                if (next != null) {
                    arrayList.add(next);
                    i = 3;
                }
            }
        }
        i = 4;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            C2187001Abn c2187001Abn2 = (C2187001Abn) obj;
            if (c2187001Abn2.LIZJ() == this.b && !Intrinsics.areEqual(c2187001Abn2.LJFF(), Boolean.TRUE)) {
                arrayList2.add(obj);
            }
        }
        int iMin = Math.min(arrayList2.size(), 2);
        Collections.shuffle(arrayList2);
        arrayList.addAll(arrayList2.subList(0, iMin));
        int i2 = i - iMin;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            C2187001Abn c2187001Abn3 = (C2187001Abn) obj2;
            if (c2187001Abn3.LIZJ() != this.b && !Intrinsics.areEqual(c2187001Abn3.LJFF(), Boolean.TRUE)) {
                arrayList3.add(obj2);
            }
        }
        int iMin2 = Math.min(arrayList3.size(), i2);
        Collections.shuffle(arrayList3);
        arrayList.addAll(arrayList3.subList(0, iMin2));
        return arrayList;
    }

    public final void gl1(C2187001Abn starterAvatar, int i) {
        Intrinsics.checkNotNullParameter(starterAvatar, "starterAvatar");
        setStateImmediate(new ALambdaS143S0101000_46(starterAvatar, i, 1));
    }
}
