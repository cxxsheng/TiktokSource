package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter;

import android.view.View;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public abstract class InfoItemAnim<T> {
    public final Query LIZ;
    public final Query LIZIZ;
    public final float LIZJ;
    public T LIZLLL;

    public abstract void LIZ(T t2, Query query);

    public abstract boolean LIZIZ(T t2, T t3);

    public final void LIZJ(T t2) {
        T t3 = this.LIZLLL;
        if (t3 == null) {
            LIZ(t2, this.LIZ);
            this.LIZ.alpha(1.0f);
            this.LIZIZ.invisible();
            this.LIZLLL = t2;
            return;
        }
        if (!LIZIZ(t3, t2)) {
            LIZ(t2, this.LIZ);
            this.LIZ.alpha(1.0f);
            this.LIZIZ.invisible();
            this.LIZLLL = t2;
            return;
        }
        LIZ(this.LIZLLL, this.LIZ);
        LIZ(t2, this.LIZIZ);
        Query query = this.LIZIZ;
        query.visible();
        final View view = query.view();
        final ALambdaS576S0200000_51 aLambdaS576S0200000_51 = new ALambdaS576S0200000_51(this, (InfoItemAnim<int>) t2, 31);
        if (view.getHeight() > 0) {
            aLambdaS576S0200000_51.invoke();
        } else {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.07pJ
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    aLambdaS576S0200000_51.invoke();
                    view.removeOnLayoutChangeListener(this);
                }
            });
        }
    }

    public InfoItemAnim(Query queryHide, Query queryShow, float f) {
        Intrinsics.checkNotNullParameter(queryHide, "queryHide");
        Intrinsics.checkNotNullParameter(queryShow, "queryShow");
        this.LIZ = queryHide;
        this.LIZIZ = queryShow;
        this.LIZJ = f;
    }
}
