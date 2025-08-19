package kotlinx.serialization.internal;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* loaded from: classes17.dex */
public interface ParametrizedSerializerCache<T> {
    /* renamed from: get-gIAlu-s */
    Object mo3556getgIAlus(KClass<Object> kClass, List<? extends KType> list);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: get-gIAlu-s$default, reason: not valid java name */
        public static /* synthetic */ Object m3560getgIAlus$default(ParametrizedSerializerCache parametrizedSerializerCache, KClass kClass, List list, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    list = CollectionsKt__CollectionsKt.emptyList();
                }
                return parametrizedSerializerCache.mo3556getgIAlus(kClass, list);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get-gIAlu-s");
        }
    }
}
