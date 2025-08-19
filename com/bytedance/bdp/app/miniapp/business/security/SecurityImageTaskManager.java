package com.bytedance.bdp.app.miniapp.business.security;

import X.C475210IdY;
import X.C475340Idl;
import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.base.utils.SimpleLruCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class SecurityImageTaskManager {
    public final SimpleLruCache<String, Bitmap> LIZ = new SimpleLruCache<>(6, true);
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(66));
    public final ConcurrentHashMap<String, C475340Idl> LIZJ = new ConcurrentHashMap<>();

    public final C475210IdY LIZ() {
        return (C475210IdY) this.LIZIZ.getValue();
    }
}
