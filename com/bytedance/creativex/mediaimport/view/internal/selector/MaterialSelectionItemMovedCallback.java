package com.bytedance.creativex.mediaimport.view.internal.selector;

import X.AbstractC1758160vkB;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MaterialSelectionItemMovedCallback {
    public final boolean LIZ;
    public final PublishSubject<AbstractC1758160vkB> LIZIZ;
    public final Function2<RecyclerView.ViewHolder, Long, ViewPropertyAnimator> LIZJ;
    public final Function2<RecyclerView.ViewHolder, Long, ViewPropertyAnimator> LIZLLL;
    public final Lazy LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public MaterialSelectionItemMovedCallback(boolean z, Function2<? super RecyclerView.ViewHolder, ? super Long, ? extends ViewPropertyAnimator> function2, Function2<? super RecyclerView.ViewHolder, ? super Long, ? extends ViewPropertyAnimator> function22) {
        this.LIZ = z;
        PublishSubject<AbstractC1758160vkB> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZIZ = publishSubjectCreate;
        this.LIZJ = function2 == null ? AFLambdaS414S0000000_1.get$arr$(6) : function2;
        this.LIZLLL = function22 == null ? AFLambdaS414S0000000_1.get$arr$(5) : function22;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 62));
    }
}
