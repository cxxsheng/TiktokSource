package com.ss.android.ugc.aweme.search.swipeback;

import X.C1163630gHG;
import X.C1167620gNh;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchSwipeBackViewModel extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public boolean c;
    public Float d;
    public Float e;
    public String f;
    public Boolean g;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(813));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(814));
    public DragScene h = DragScene.IDLE;

    public final boolean Yk1() {
        Integer num;
        Integer num2 = (Integer) ((LiveData) this.a.getValue()).getValue();
        if ((num2 != null && num2.intValue() == 1) || ((num = (Integer) ((LiveData) this.a.getValue()).getValue()) != null && num.intValue() == 2)) {
            return true;
        }
        return false;
    }

    public final void al1(C1163630gHG<Integer> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1167620gNh c1167620gNh = (C1167620gNh) this.a.getValue();
        c1167620gNh.getClass();
        Observer observer2 = (Observer) c1167620gNh.e.remove(observer);
        if (observer2 != null) {
            c1167620gNh.removeObserver(observer2);
        }
    }

    public final void Zk1(LifecycleOwner owner, C1163630gHG<Integer> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((C1167620gNh) this.a.getValue()).LIZ(owner, observer);
    }

    public final void bl1(int i2, DragScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.f != null) {
            scene = DragScene.PHOTO_OVER_SCROLL_LEFT;
        }
        this.h = scene;
        ((LiveData) this.a.getValue()).setValue(Integer.valueOf(i2));
    }
}
