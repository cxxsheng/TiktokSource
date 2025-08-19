package com.bytedance.express.cache;

import X.InterfaceC719102kc;
import X.InterfaceC720802kt;
import android.util.LruCache;
import com.bytedance.express.ExprRunner;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final class CacheManager {
    public LruCache<String, List<InterfaceC719102kc>> LIZ;

    public CacheManager(int i) {
        if (i > 0) {
            this.LIZ = new LruCache<>(i);
        }
    }

    public final List<InterfaceC719102kc> LIZIZ(String str) {
        LruCache<String, List<InterfaceC719102kc>> lruCache = this.LIZ;
        if (lruCache != null) {
            return lruCache.get(StringsKt__StringsJVMKt.replace$default(str, " ", "", false, 4, (Object) null));
        }
        return null;
    }

    public final void LIZ(final String str, final List<? extends InterfaceC719102kc> list) {
        ExprRunner.LJFF.getClass();
        InterfaceC720802kt interfaceC720802kt = ExprRunner.LJ;
        if (interfaceC720802kt != null) {
            interfaceC720802kt.LIZ(new Function0<Unit>() { // from class: com.bytedance.express.cache.CacheManager$cache$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    LruCache<String, List<InterfaceC719102kc>> lruCache = this.this$0.LIZ;
                    if (lruCache != null) {
                        lruCache.put(StringsKt__StringsJVMKt.replace$default(str, " ", "", false, 4, (Object) null), list);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
