package com.bytedance.android.shopping.ligo.context;

import android.net.Uri;
import com.bytedance.android.shopping.api.ligo.api.ILigoComponentFactory;
import com.bytedance.android.shopping.api.ligo.api.ILigoComponentRegistry;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LigoComponentRegistry implements ILigoComponentRegistry {
    public static final Lazy<LigoComponentRegistry> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(31));
    public final HashMap<String, ILigoComponentFactory> LIZ = new HashMap<>();

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentRegistry
    public final ILigoComponentFactory getComponentFactory(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.LIZ.get(uri.toString());
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentRegistry
    public final void register(Uri uri, ILigoComponentFactory compose) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(compose, "compose");
        this.LIZ.put(uri.toString(), compose);
    }
}
