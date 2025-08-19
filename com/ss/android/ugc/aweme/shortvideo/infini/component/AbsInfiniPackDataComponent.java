package com.ss.android.ugc.aweme.shortvideo.infini.component;

import X.InterfaceC383470Ety;
import com.bytedance.creationmodel.lite.DataComponent;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;

/* loaded from: classes24.dex */
public abstract class AbsInfiniPackDataComponent<T extends InterfaceC383470Ety> extends DataComponent<T, InfiniPackData> {
    public final Lazy d;

    public AbsInfiniPackDataComponent() {
        super(InfiniPackData.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29((AbsInfiniPackDataComponent) this, 676));
    }
}
