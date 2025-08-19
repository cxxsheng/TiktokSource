package com.ss.android.ugc.aweme.listen.utils;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ListenAwemeKVUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ListenAwemeKVUtils$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.listen.utils.ListenAwemeKVUtils$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "listen_video", 0);
        }
    });

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static Object LIZIZ(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj instanceof Boolean) {
            return Boolean.valueOf(LIZ().getBoolean(key, ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof String) {
            return LIZ().getString(key, (String) obj);
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(LIZ().getInt(key, ((Number) obj).intValue()));
        }
        if (obj instanceof Long) {
            return Long.valueOf(LIZ().getLong(key, ((Number) obj).longValue()));
        }
        if (obj instanceof Float) {
            return Float.valueOf(LIZ().getFloat(key, ((Number) obj).floatValue()));
        }
        if (obj instanceof List) {
            Keva kevaLIZ = LIZ();
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(it.next()));
            }
            String[] stringArray = kevaLIZ.getStringArray(key, (String[]) arrayList.toArray(new String[0]));
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            return ArraysKt___ArraysKt.toList(stringArray);
        }
        EnsureManager.ensureNotReachHere(new UnsupportedOperationException("Unsupported class"));
        return obj;
    }

    public static void LIZJ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof Boolean) {
            LIZ().storeBoolean(key, ((Boolean) value).booleanValue());
            return;
        }
        if (value instanceof String) {
            LIZ().storeString(key, (String) value);
            return;
        }
        if (value instanceof Integer) {
            LIZ().storeInt(key, ((Number) value).intValue());
            return;
        }
        if (value instanceof Long) {
            LIZ().storeLong(key, ((Number) value).longValue());
            return;
        }
        if (value instanceof Float) {
            LIZ().storeFloat(key, ((Number) value).floatValue());
            return;
        }
        if (value instanceof List) {
            Keva kevaLIZ = LIZ();
            Iterable iterable = (Iterable) value;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(it.next()));
            }
            kevaLIZ.storeStringArray(key, (String[]) arrayList.toArray(new String[0]));
            return;
        }
        EnsureManager.ensureNotReachHere(new UnsupportedOperationException("Unsupported value"));
    }
}
