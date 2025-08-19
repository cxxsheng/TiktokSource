package com.ss.android.ugc.aweme.effect;

import X.InterfaceC741440Svz;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.shortvideo.model.VEEffectSelectOp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class EditEffectVideoModel extends ViewModel {
    public InterfaceC741440Svz a;
    public boolean b;
    public boolean d;
    public boolean c = true;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(290));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(292));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(291));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(189));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(293));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(365));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(466));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(115));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9686m = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(289));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(288));

    public final InterfaceC741440Svz Yk1() {
        InterfaceC741440Svz interfaceC741440Svz = this.a;
        if (interfaceC741440Svz != null) {
            return interfaceC741440Svz;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataConfig");
        return null;
    }

    public final MutableLiveData<VEEffectSelectOp> Zk1() {
        return (MutableLiveData) this.j.getValue();
    }
}
