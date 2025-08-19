package com.bytedance.ies.ugc.aweme.commercialize.splash.init;

import com.bytedance.keva.Keva;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class MetaInfoCache<T> {
    public final Lazy LIZ;
    public volatile boolean LIZIZ;
    public final ConcurrentHashMap<String, T> LIZJ;
    public final Lazy LIZLLL;

    public abstract T LIZIZ(String[] strArr);

    public MetaInfoCache(final String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new Function0<Keva>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.init.MetaInfoCache$metaInfoKeva$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Keva invoke() {
                return Keva.getRepo(repoName);
            }
        });
        this.LIZJ = new ConcurrentHashMap<>();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ConcurrentHashMap<String, T>>(this) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.init.MetaInfoCache$entireMetaInfoMap$2
            public final /* synthetic */ MetaInfoCache<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                Map<String, ?> all = ((Keva) this.this$0.LIZ.getValue()).getAll();
                Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                MetaInfoCache<T> metaInfoCache = this.this$0;
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    concurrentHashMap.put(key, metaInfoCache.LIZIZ((String[]) value));
                }
                this.this$0.LIZIZ = true;
                return concurrentHashMap;
            }
        });
    }

    public final void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZIZ) {
            ((ConcurrentHashMap) this.LIZLLL.getValue()).remove(key);
        }
        this.LIZJ.remove(key);
        ((Keva) this.LIZ.getValue()).erase(key);
    }

    public final T LIZJ(String key) {
        T t2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZIZ && (t2 = (T) ((ConcurrentHashMap) this.LIZLLL.getValue()).get(key)) != null) {
            return t2;
        }
        T t3 = this.LIZJ.get(key);
        if (t3 != null) {
            return t3;
        }
        String[] stringArray = ((Keva) this.LIZ.getValue()).getStringArray(key, null);
        if (!(stringArray instanceof String[]) || stringArray == null || stringArray.length == 0) {
            return null;
        }
        T tLIZIZ = LIZIZ(stringArray);
        this.LIZJ.put(key, tLIZIZ);
        return tLIZIZ;
    }
}
