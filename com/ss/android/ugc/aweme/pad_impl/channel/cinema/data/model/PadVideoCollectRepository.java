package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model;

import X.C192426109t;
import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.dux.tools.ContextExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes31.dex */
public final class PadVideoCollectRepository {
    public final Context LIZ;
    public Function0<Unit> LIZIZ;
    public volatile boolean LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1326));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1327));

    public PadVideoCollectRepository(Context context) {
        this.LIZ = context;
    }

    public final void LIZ(C192426109t holderData) {
        LifecycleCoroutineScope lifecycleScope;
        Intrinsics.checkNotNullParameter(holderData, "holderData");
        Context context = this.LIZ;
        if (context != null && !this.LIZJ) {
            this.LIZJ = true;
            LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
            if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new PadVideoCollectRepository$request$2$1(holderData, this, null), 3, null);
            }
            this.LIZJ = false;
        }
    }
}
